package com.amazon.identity.auth.device.datastore;

public class EncryptionException extends Exception {
    public EncryptionException(String str) {
        super(str);
    }

    public EncryptionException(Throwable th2) {
        super(th2);
    }
}
