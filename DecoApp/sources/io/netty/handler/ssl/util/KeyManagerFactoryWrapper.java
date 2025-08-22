package io.netty.handler.ssl.util;

import io.netty.util.internal.ObjectUtil;
import java.security.KeyStore;
import javax.net.ssl.KeyManager;
import javax.net.ssl.ManagerFactoryParameters;

public final class KeyManagerFactoryWrapper extends SimpleKeyManagerFactory {

    /* renamed from: km  reason: collision with root package name */
    private final KeyManager f87906km;

    public KeyManagerFactoryWrapper(KeyManager keyManager) {
        this.f87906km = (KeyManager) ObjectUtil.checkNotNull(keyManager, "km");
    }

    /* access modifiers changed from: protected */
    public KeyManager[] engineGetKeyManagers() {
        return new KeyManager[]{this.f87906km};
    }

    /* access modifiers changed from: protected */
    public void engineInit(KeyStore keyStore, char[] cArr) throws Exception {
    }

    /* access modifiers changed from: protected */
    public void engineInit(ManagerFactoryParameters managerFactoryParameters) throws Exception {
    }
}
