package org.bouncycastle.jcajce.util;

import java.security.Provider;
import java.security.Security;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class b extends i {

    /* renamed from: b  reason: collision with root package name */
    private static volatile Provider f99521b;

    public b() {
        super(w());
    }

    private static synchronized Provider w() {
        synchronized (b.class) {
            Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
            if (provider instanceof BouncyCastleProvider) {
                return provider;
            }
            if (f99521b != null) {
                Provider provider2 = f99521b;
                return provider2;
            }
            f99521b = new BouncyCastleProvider();
            Provider provider3 = f99521b;
            return provider3;
        }
    }
}
