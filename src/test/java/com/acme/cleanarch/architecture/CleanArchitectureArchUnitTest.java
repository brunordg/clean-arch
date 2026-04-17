package com.acme.cleanarch.architecture;

import com.acme.cleanarch.core.enums.StatusAgendamento;
import com.acme.cleanarch.infrastructure.persistence.entity.AgendamentoEntity;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

@AnalyzeClasses(packages = "com.acme.cleanarch")
class CleanArchitectureArchUnitTest {

    @ArchTest
    static final ArchRule core_nao_deve_depender_de_infrastructure =
            noClasses().that().resideInAPackage("..core..")
                    .should().dependOnClassesThat().resideInAPackage("..infrastructure..");

    @ArchTest
    static final ArchRule usecases_nao_devem_depender_de_presentation_ou_persistence =
            noClasses().that().resideInAPackage("..core.usecases..")
                    .should().dependOnClassesThat().resideInAnyPackage(
                            "..infrastructure.presentation..",
                            "..infrastructure.persistence..");

    @ArchTest
    static final ArchRule adapters_de_persistence_nao_devem_depender_de_usecases =
            noClasses().that().resideInAPackage("..infrastructure.persistence..")
                    .should().dependOnClassesThat().resideInAPackage("..core.usecases..");

    @ArchTest
    static final ArchRule gateway_nao_deve_depender_de_core_enums =
            noClasses().that().resideInAPackage("..infrastructure.gateway..")
                    .should().dependOnClassesThat().resideInAPackage("..core.enums..");

    @ArchTest
    static final ArchRule gateway_nao_deve_chamar_setStatus_em_entidade =
            noClasses().that().resideInAPackage("..infrastructure.gateway..")
                    .should().callMethod(AgendamentoEntity.class, "setStatus", StatusAgendamento.class);
}

