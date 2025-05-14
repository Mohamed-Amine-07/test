package com.generix.legalreferential;

import com.generix.legalreferential.config.AsyncSyncConfiguration;
import com.generix.legalreferential.config.EmbeddedSQL;
import com.generix.legalreferential.config.JacksonConfiguration;
import com.generix.legalreferential.config.TestSecurityConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = { LegalReferentialApp.class, JacksonConfiguration.class, AsyncSyncConfiguration.class, TestSecurityConfiguration.class }
)
@EmbeddedSQL
public @interface IntegrationTest {
}
