package com.cognitech.spriongboot_apikey_demo.auth;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.List;

public class ApiKeyAuthentication extends AbstractAuthenticationToken
{
    private final String apiKey;
    private final String apiSecret;

    public ApiKeyAuthentication(String apiKey, String apiSecret, List<GrantedAuthority> authorities)
    {
        super(authorities);
        this.apiKey = apiKey;
        this.apiSecret = apiSecret;
        this.setAuthenticated(true);
    }

    //----------------------------------------------------------------------------------------------------------
    @Override
    public Object getCredentials()
    {
        return null;
    }

    //----------------------------------------------------------------------------------------------------------
    @Override
    public Object getPrincipal()
    {
        return this.apiKey + "|" + this.apiSecret;
    }
}
