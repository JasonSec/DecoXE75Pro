package io.netty.handler.ssl.util;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SuppressJava6Requirement;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.Provider;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.KeyManagerFactorySpi;
import javax.net.ssl.ManagerFactoryParameters;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509KeyManager;

public abstract class SimpleKeyManagerFactory extends KeyManagerFactory {
    private static final FastThreadLocal<SimpleKeyManagerFactorySpi> CURRENT_SPI = new FastThreadLocal<SimpleKeyManagerFactorySpi>() {
        /* access modifiers changed from: protected */
        public SimpleKeyManagerFactorySpi initialValue() {
            return new SimpleKeyManagerFactorySpi();
        }
    };
    private static final Provider PROVIDER = new Provider("", 0.0d, "") {
        private static final long serialVersionUID = -2680540247105807895L;
    };

    private static final class SimpleKeyManagerFactorySpi extends KeyManagerFactorySpi {
        private volatile KeyManager[] keyManagers;
        private SimpleKeyManagerFactory parent;

        private SimpleKeyManagerFactorySpi() {
        }

        @SuppressJava6Requirement(reason = "Usage guarded by java version check")
        private static void wrapIfNeeded(KeyManager[] keyManagerArr) {
            for (int i10 = 0; i10 < keyManagerArr.length; i10++) {
                X509KeyManager x509KeyManager = keyManagerArr[i10];
                if ((x509KeyManager instanceof X509KeyManager) && !(x509KeyManager instanceof X509ExtendedKeyManager)) {
                    keyManagerArr[i10] = new X509KeyManagerWrapper(x509KeyManager);
                }
            }
        }

        /* access modifiers changed from: protected */
        public KeyManager[] engineGetKeyManagers() {
            KeyManager[] keyManagerArr = this.keyManagers;
            if (keyManagerArr == null) {
                keyManagerArr = this.parent.engineGetKeyManagers();
                if (PlatformDependent.javaVersion() >= 7) {
                    wrapIfNeeded(keyManagerArr);
                }
                this.keyManagers = keyManagerArr;
            }
            return (KeyManager[]) keyManagerArr.clone();
        }

        /* access modifiers changed from: protected */
        public void engineInit(KeyStore keyStore, char[] cArr) throws KeyStoreException {
            try {
                this.parent.engineInit(keyStore, cArr);
            } catch (KeyStoreException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new KeyStoreException(e11);
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(ManagerFactoryParameters managerFactoryParameters) throws InvalidAlgorithmParameterException {
            try {
                this.parent.engineInit(managerFactoryParameters);
            } catch (InvalidAlgorithmParameterException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new InvalidAlgorithmParameterException(e11);
            }
        }

        /* access modifiers changed from: package-private */
        public void init(SimpleKeyManagerFactory simpleKeyManagerFactory) {
            this.parent = simpleKeyManagerFactory;
        }
    }

    protected SimpleKeyManagerFactory() {
        this("");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected SimpleKeyManagerFactory(java.lang.String r5) {
        /*
            r4 = this;
            io.netty.util.concurrent.FastThreadLocal<io.netty.handler.ssl.util.SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi> r0 = CURRENT_SPI
            java.lang.Object r1 = r0.get()
            javax.net.ssl.KeyManagerFactorySpi r1 = (javax.net.ssl.KeyManagerFactorySpi) r1
            java.security.Provider r2 = PROVIDER
            java.lang.String r3 = "name"
            java.lang.Object r5 = io.netty.util.internal.ObjectUtil.checkNotNull(r5, r3)
            java.lang.String r5 = (java.lang.String) r5
            r4.<init>(r1, r2, r5)
            java.lang.Object r5 = r0.get()
            io.netty.handler.ssl.util.SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi r5 = (io.netty.handler.ssl.util.SimpleKeyManagerFactory.SimpleKeyManagerFactorySpi) r5
            r5.init(r4)
            r0.remove()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.ssl.util.SimpleKeyManagerFactory.<init>(java.lang.String):void");
    }

    /* access modifiers changed from: protected */
    public abstract KeyManager[] engineGetKeyManagers();

    /* access modifiers changed from: protected */
    public abstract void engineInit(KeyStore keyStore, char[] cArr) throws Exception;

    /* access modifiers changed from: protected */
    public abstract void engineInit(ManagerFactoryParameters managerFactoryParameters) throws Exception;
}
