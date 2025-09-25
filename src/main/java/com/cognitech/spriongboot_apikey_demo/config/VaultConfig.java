package com.cognitech.spriongboot_apikey_demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VaultConfig
{
    @Value("${api-key}")
    private String apiKey;

    @Value("${api-secret}")
    private String apiSecret;

    public VaultConfig()
    {
        System.out.println("Vault config initialized......");
    }

    //----------------------------------------------------------------------------------------------------------
    public String getApiSecret()
    {
        return this.apiSecret;
    }

    //----------------------------------------------------------------------------------------------------------
    public String getApiKey()
    {
        return apiKey;
    }
}
