package com.generix.legalreferential.repository;

import com.generix.legalreferential.domain.PermissionsMatrix;
import java.util.List;
import org.springframework.data.jpa.repository.*;

public interface PermissionsMatrixRepository extends JpaRepository<PermissionsMatrix, Long>, JpaSpecificationExecutor<PermissionsMatrix> {
    @Query(value = "SELECT p.* FROM permissions_matrix p ", nativeQuery = true)
    List<PermissionsMatrix> findAllPermissions();
}
