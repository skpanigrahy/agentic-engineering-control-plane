package com.aecp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AecpStartupPropertiesTest {

    @Test
    void acceptsValidPersonalConfiguration() {
        AecpStartupProperties properties = new AecpStartupProperties();
        assertDoesNotThrow(properties::afterPropertiesSet);
    }

    @Test
    void rejectsInvalidEdition() {
        AecpStartupProperties properties = new AecpStartupProperties();
        properties.setEdition("unapproved");
        assertThrows(IllegalStateException.class, properties::afterPropertiesSet);
    }

    @Test
    void rejectsInvalidDatabaseProvider() {
        AecpStartupProperties properties = new AecpStartupProperties();
        properties.setDatabase("mysql");
        assertThrows(IllegalStateException.class, properties::afterPropertiesSet);
    }

    @Test
    void enterpriseFailsClosedWithoutApprovedInfrastructure() {
        AecpStartupProperties properties = new AecpStartupProperties();
        properties.setEdition("enterprise");
        properties.setEnvironment("corporate");
        assertThrows(IllegalStateException.class, properties::afterPropertiesSet);
    }

    @Test
    void acceptsEnterpriseWithApprovedInfrastructureReferences() {
        AecpStartupProperties properties = new AecpStartupProperties();
        properties.setEdition("enterprise");
        properties.setEnvironment("corporate");

        AecpStartupProperties.Enterprise enterprise = new AecpStartupProperties.Enterprise();
        enterprise.setIdentityProvider("approved-identity");
        enterprise.setSecretProvider("approved-secrets");
        enterprise.setStorageProvider("approved-storage");
        properties.setEnterprise(enterprise);

        assertDoesNotThrow(properties::afterPropertiesSet);
    }
}
