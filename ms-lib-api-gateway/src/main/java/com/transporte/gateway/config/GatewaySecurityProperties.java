package com.transporte.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

@ConfigurationProperties(prefix = "security.gateway")
public class GatewaySecurityProperties {

    private IpWhitelist ipWhitelist = new IpWhitelist();

    public IpWhitelist getIpWhitelist() {
        return ipWhitelist;
    }

    public void setIpWhitelist(IpWhitelist ipWhitelist) {
        this.ipWhitelist = ipWhitelist;
    }

    public static class IpWhitelist {
        private boolean enabled = false;
        private List<String> allowed = new ArrayList<>();

        public boolean isEnabled() {
            return enabled;
        }

        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public List<String> getAllowed() {
            return allowed;
        }

        public void setAllowed(List<String> allowed) {
            this.allowed = allowed;
        }
    }
}
