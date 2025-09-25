package com.cognitech.spriongboot_apikey_demo.auth;

import com.cognitech.spriongboot_apikey_demo.config.VaultConfig;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

@Component
public class AuthenticationService
{
    private static final String AUTH_API_KEY = "API-KEY";
    private static final String AUTH_API_SECRET = "API-SECRET";

    private final VaultConfig vaultConfig;

    public AuthenticationService(VaultConfig vaultConfig)
    {
        this.vaultConfig = vaultConfig;
    }

    public Authentication getAuthentication(HttpServletRequest request)
    {
        String apiKey = request.getHeader(AUTH_API_KEY);
        if (ObjectUtils.isEmpty(apiKey) || !this.vaultConfig.getApiKey().equals(apiKey))
        {
            throw new BadCredentialsException("API Key is invalid");
        }
        String apiSecret = request.getHeader(AUTH_API_SECRET);
        if (ObjectUtils.isEmpty(apiSecret) || !this.vaultConfig.getApiSecret().equals(apiSecret))
        {
            throw new BadCredentialsException("API Secret is invalid");
        }
        return new ApiKeyAuthentication(apiKey, apiSecret, AuthorityUtils.NO_AUTHORITIES);
    }
}
