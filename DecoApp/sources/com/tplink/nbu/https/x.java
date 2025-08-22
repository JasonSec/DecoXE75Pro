package com.tplink.nbu.https;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.security.KeyStore;
import javax.net.ssl.KeyManagerFactory;

public class x {
    private x() {
    }

    public static KeyManagerFactory a(@NonNull Context context) {
        InputStream open;
        try {
            open = context.getAssets().open("tether_client.p12");
            KeyStore instance = KeyStore.getInstance("PKCS12");
            instance.load(open, "TPLINKtether2018!".toCharArray());
            KeyManagerFactory instance2 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            instance2.init(instance, "TPLINKtether2018!".toCharArray());
            if (open != null) {
                open.close();
            }
            return instance2;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }
}
