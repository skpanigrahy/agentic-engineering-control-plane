package com.aecp;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(packages = "com.aecp")
class ArchitectureRulesTest {

    @ArchTest
    static final ArchRule featureModulesDoNotDependOnCompositionRoot =
            noClasses()
                    .that()
                    .resideOutsideOfPackage("com.aecp.app..")
                    .should()
                    .dependOnClassesThat()
                    .haveFullyQualifiedName(AecpApplication.class.getName());
}
