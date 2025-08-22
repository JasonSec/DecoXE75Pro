package com.amazon.identity.auth.device.utils;

public enum HashAlgorithm {
    MD5("MD5"),
    SHA_256("SHA-256");
    
    private String algorithmName;

    private HashAlgorithm(String str) {
        this.algorithmName = str;
    }

    public String getAlgorithmName() {
        return this.algorithmName;
    }
}
