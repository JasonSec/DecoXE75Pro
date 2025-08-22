package org.apache.commons.net.util;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

public class d {
    private d() {
    }

    public static SSLContext a(String str, KeyManager keyManager, TrustManager trustManager) throws IOException {
        TrustManager[] trustManagerArr = null;
        KeyManager[] keyManagerArr = keyManager == null ? null : new KeyManager[]{keyManager};
        if (trustManager != null) {
            trustManagerArr = new TrustManager[]{trustManager};
        }
        return b(str, keyManagerArr, trustManagerArr);
    }

    public static SSLContext b(String str, KeyManager[] keyManagerArr, TrustManager[] trustManagerArr) throws IOException {
        try {
            SSLContext instance = SSLContext.getInstance(str);
            instance.init(keyManagerArr, trustManagerArr, (SecureRandom) null);
            return instance;
        } catch (GeneralSecurityException e10) {
            IOException iOException = new IOException("Could not initialize SSL context");
            iOException.initCause(e10);
            throw iOException;
        }
    }
}
