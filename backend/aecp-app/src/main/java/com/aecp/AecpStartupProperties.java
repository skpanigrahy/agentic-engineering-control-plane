package com.aecp;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
@ConfigurationProperties(prefix = "aecp")
public class AecpStartupProperties implements InitializingBean {

    private String edition = "personal";
    private String environment = "local";
    private String database = "postgres";
    private Enterprise enterprise = new Enterprise();

    @Override
    public void afterPropertiesSet() {
        validateSelector("edition", edition, "personal", "enterprise");
        validateSelector("environment", environment, "local", "cloud", "corporate");
        validateSelector("database", database, "postgres", "oracle");

        if ("enterprise".equals(normalize(edition))) {
            requireEnterpriseInfrastructure("identity provider", enterprise.identityProvider);
            requireEnterpriseInfrastructure("secret provider", enterprise.secretProvider);
            requireEnterpriseInfrastructure("storage provider", enterprise.storageProvider);
        }
    }

    private void validateSelector(String name, String value, String... allowed) {
        String normalized = normalize(value);
        for (String candidate : allowed) {
            if (candidate.equals(normalized)) {
                return;
            }
        }
        throw new IllegalStateException("Invalid AECP " + name + " configuration");
    }

    private void requireEnterpriseInfrastructure(String name, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Enterprise mode requires an approved " + name + " configuration");
        }
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }

    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getDatabase() {
        return database;
    }

    public void setDatabase(String database) {
        this.database = database;
    }

    public Enterprise getEnterprise() {
        return enterprise;
    }

    public void setEnterprise(Enterprise enterprise) {
        this.enterprise = enterprise == null ? new Enterprise() : enterprise;
    }

    public static class Enterprise {
        private String identityProvider;
        private String secretProvider;
        private String storageProvider;

        public String getIdentityProvider() {
            return identityProvider;
        }

        public void setIdentityProvider(String identityProvider) {
            this.identityProvider = identityProvider;
        }

        public String getSecretProvider() {
            return secretProvider;
        }

        public void setSecretProvider(String secretProvider) {
            this.secretProvider = secretProvider;
        }

        public String getStorageProvider() {
            return storageProvider;
        }

        public void setStorageProvider(String storageProvider) {
            this.storageProvider = storageProvider;
        }
    }
}
