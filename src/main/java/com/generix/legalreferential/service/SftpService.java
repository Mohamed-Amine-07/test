package com.generix.legalreferential.service;

import com.generix.legalreferential.config.ApplicationProperties;
import java.io.File;
import java.io.IOException;
import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.SFTPClient;
import net.schmizz.sshj.transport.verification.PromiscuousVerifier;
import net.schmizz.sshj.xfer.FileSystemFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SftpService {

    private final Logger log = LoggerFactory.getLogger(SftpService.class);
    private final ApplicationProperties applicationProperties;

    public SftpService(ApplicationProperties applicationProperties) {
        this.applicationProperties = applicationProperties;
    }

    public String transferFile(File file) {
        log.info("Starting transfer for file: {}", file.getName());

        if (!isSftpConfigured()) {
            log.warn("SFTP not configured. Moving file to local OUT folder.");
            return moveFile(file, new File(getLocalOutDirectory()));
        }

        if (sendFileViaSftp(file)) {
            log.info("SFTP transfer successful for file: {}", file.getName());
            return moveFile(file, new File(getLocalOutDirectory()));
        } else {
            log.error("SFTP connection error. Moving file to local ERROR folder.");
            return moveFile(file, new File(getLocalErrorDirectory()));
        }
    }

    private boolean isSftpConfigured() {
        return getSftpHost() != null && !getSftpHost().isEmpty();
    }

    private boolean sendFileViaSftp(File file) {
        SSHClient sshClient = new SSHClient();
        try {
            log.debug("Connecting to SFTP host: {} on port {}", getSftpHost(), getSftpPort());
            sshClient.addHostKeyVerifier(new PromiscuousVerifier());
            sshClient.connect(getSftpHost(), getSftpPort());
            sshClient.authPassword(getSftpUsername(), getSftpPassword());
            log.info("SFTP connection successful.");

            try (SFTPClient sftpClient = sshClient.newSFTPClient()) {
                log.debug("Starting file transfer: {} to remote directory: {}", file.getName(), getRemoteDirectory());
                sftpClient.put(new FileSystemFile(file), getRemoteDirectory() + "/" + file.getName());
            }

            return true;
        } catch (IOException e) {
            log.error("Error during SFTP transfer for file: {}", file.getName(), e);
            return false;
        } finally {
            try {
                sshClient.disconnect();
                log.info("Disconnected from SFTP server.");
            } catch (IOException e) {
                log.warn("Error during SFTP server disconnection.", e);
            }
        }
    }

    private String moveFile(File sourceFile, File targetDirectory) {
        if (!targetDirectory.exists()) {
            targetDirectory.mkdirs();
            log.debug("Created directory: {}", targetDirectory.getAbsolutePath());
        }

        File targetFile = new File(targetDirectory, sourceFile.getName());
        boolean moved = sourceFile.renameTo(targetFile);

        if (moved) {
            log.info("File successfully moved to: {}", targetFile.getAbsolutePath());
            return targetFile.getAbsolutePath();
        } else {
            log.error("Failed to move file to: {}", targetFile.getAbsolutePath());
            return null;
        }
    }

    // Helper methods to access properties
    private String getSftpHost() {
        return applicationProperties.getSftpHost();
    }

    private int getSftpPort() {
        return applicationProperties.getSftpPort();
    }

    private String getSftpUsername() {
        return applicationProperties.getSftpUsername();
    }

    private String getSftpPassword() {
        return applicationProperties.getSftpPassword();
    }

    private String getRemoteDirectory() {
        return applicationProperties.getSftpRemoteDirectory();
    }

    private String getLocalOutDirectory() {
        return applicationProperties.getLocalOutDirectory();
    }

    private String getLocalErrorDirectory() {
        return applicationProperties.getLocalErrorDirectory();
    }
}
