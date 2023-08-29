package com.generix.legalreferential;

import com.generix.legalreferential.config.AsyncSyncConfiguration;
import com.generix.legalreferential.config.EmbeddedSQL;
import com.generix.legalreferential.config.TestRestTemplateConfiguration;
import com.generix.legalreferential.config.TestSecurityConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        LegalReferentialApp.class, AsyncSyncConfiguration.class, TestSecurityConfiguration.class, TestRestTemplateConfiguration.class,
    }
)
@EmbeddedSQL
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
public @interface IntegrationTest {
}
