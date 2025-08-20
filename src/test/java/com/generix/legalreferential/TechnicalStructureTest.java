package com.generix.legalreferential;

import static com.tngtech.archunit.base.DescribedPredicate.alwaysTrue;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.belongToAnyOf;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

import com.generix.legalreferential.shared.Constants;
import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packagesOf = LegalReferentialApp.class, importOptions = DoNotIncludeTests.class)
class TechnicalStructureTest {

  // prettier-ignore
  @ArchTest
  static final ArchRule respectsTechnicalArchitectureLayers = layeredArchitecture()
      .consideringAllDependencies()
      .layer("Config").definedBy("..config..")
      .layer("Shared").definedBy("..shared..")
      .layer("Client").definedBy("..client..")
      .layer("Web").definedBy("..web..")
      .optionalLayer("Service").definedBy("..service..")
      .optionalLayer("Servicev2").definedBy("..servicev2..")
      .optionalLayer("Dtov2").definedBy("..dtov2..")
      .layer("Security").definedBy("..security..")
      .layer("Persistence").definedBy("..repository..")
      .layer("Domain").definedBy("..domain..")
      .layer("Logging").definedBy("..aop..")

      .whereLayer("Config").mayNotBeAccessedByAnyLayer()
      .whereLayer("Shared")
      .mayOnlyBeAccessedByLayers("Web", "Service", "Servicev2", "Dtov2", "Security", "Persistence", "Domain", "Config")
      .whereLayer("Web").mayOnlyBeAccessedByLayers("Config", "Servicev2", "Dtov2")
      .whereLayer("Service").mayOnlyBeAccessedByLayers("Web", "Config", "Servicev2")
      .whereLayer("Servicev2").mayOnlyBeAccessedByLayers("Web", "Config", "Service")
      .whereLayer("Dtov2").mayOnlyBeAccessedByLayers("Web", "Service", "Servicev2", "Domain", "Config")
      .whereLayer("Security")
      .mayOnlyBeAccessedByLayers("Config", "Client", "Service", "Servicev2", "Web", "Domain", "Logging")
      .whereLayer("Persistence").mayOnlyBeAccessedByLayers("Service", "Servicev2", "Security", "Web", "Config")
      .whereLayer("Domain")
      .mayOnlyBeAccessedByLayers("Persistence", "Service", "Servicev2", "Security", "Web", "Config")

      .ignoreDependency(belongToAnyOf(LegalReferentialApp.class), alwaysTrue())
      .ignoreDependency(alwaysTrue(), belongToAnyOf(
          Constants.class,
          com.generix.legalreferential.config.ApplicationProperties.class
      ));
}
