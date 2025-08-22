package com.tplink.libtputility.security;

import android.content.Context;
import androidx.annotation.RequiresPermission;
import com.tplink.libtputility.platform.PlatformUtils;
import java.io.IOException;
import java.io.StringReader;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.UUID;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.openssl.g;
import org.bouncycastle.openssl.i;
import wd.a;
import xd.b;

public class PlainEncryptKeyDelegate {

    /* renamed from: b  reason: collision with root package name */
    public static final String f57201b = "aria_sp";

    /* renamed from: c  reason: collision with root package name */
    public static final String f57202c = "ENCRYPT_UUID_KEY";

    /* renamed from: d  reason: collision with root package name */
    private static final String f57203d = "-----BEGIN PUBLIC KEY-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAviMEj2Kss5OZzWS1Qyfz\nErRbg9wjDRvLem1enx/cr8CvSETdMtEctRSQdwvdpOWVFEhGQXeNSbs5me55u8ZI\neE3ph2JOW5PU++PsnvUIqqf8AJB1h+j0DcE+7tlsLRquskpNK9p6L/ziB8s/MaeA\nr//Nkhvdo32ax16UyzpeaOuReaLspDEHPN6+C7q6GFRZ8v0ILkQAFfGAEy94DI6Q\nCeXwBA90zLDDwKnyFwfp6r1Yi/1pUWzyXQLKmxzZJoiYO/J16fvyR4ILqzt40fyY\ncPsg+hpZUeGotBEt3AqTToeWPHbHKPCTgjMmYYGI0eqwbnMKKYMdZ34fViEDHhUy\newIDAQAB\n-----END PUBLIC KEY-----\n";

    /* renamed from: e  reason: collision with root package name */
    private static volatile PlainEncryptKeyDelegate f57204e;

    /* renamed from: a  reason: collision with root package name */
    private a f57205a;

    static {
        System.loadLibrary("tpcommontool");
    }

    private PlainEncryptKeyDelegate(Context context) {
        this.f57205a = new a(context, f57201b);
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    @Deprecated
    public static String a(Context context) {
        String d10 = c(context).d();
        if (b.i(d10)) {
            d10 = PlatformUtils.b(context);
        }
        if (b.i(d10)) {
            d10 = UUID.randomUUID().toString();
        }
        if (!b.i(d10)) {
            c(context).h(d10);
        }
        return generateAccountKey(d10);
    }

    @Deprecated
    public static String b() {
        return generateEncryptKey();
    }

    private static PlainEncryptKeyDelegate c(Context context) {
        if (f57204e == null) {
            synchronized (PlainEncryptKeyDelegate.class) {
                if (f57204e == null) {
                    f57204e = new PlainEncryptKeyDelegate(context);
                }
            }
        }
        return f57204e;
    }

    private String d() {
        return this.f57205a.i(f57202c, (String) null);
    }

    public static PublicKey e() {
        return g(f57203d);
    }

    public static PrivateKey f(String str) {
        try {
            Object readObject = new i(new StringReader(str)).readObject();
            if (readObject instanceof u) {
                return new org.bouncycastle.openssl.jcajce.b().c((u) readObject);
            }
            if (readObject instanceof g) {
                return new org.bouncycastle.openssl.jcajce.b().b((g) readObject).getPrivate();
            }
            return null;
        } catch (IOException e10) {
            td.a.h(PlainEncryptKeyDelegate.class.getSimpleName(), e10, "readPrivateKey", new Object[0]);
            return null;
        }
    }

    public static PublicKey g(String str) {
        try {
            Object readObject = new i(new StringReader(str)).readObject();
            if (readObject instanceof c1) {
                return new org.bouncycastle.openssl.jcajce.b().d((c1) readObject);
            }
            if (readObject instanceof g) {
                return new org.bouncycastle.openssl.jcajce.b().b((g) readObject).getPublic();
            }
            return null;
        } catch (IOException e10) {
            td.a.h(PlainEncryptKeyDelegate.class.getSimpleName(), e10, "readPublicKey", new Object[0]);
            return null;
        }
    }

    private static native String generateAccountKey(String str);

    private static native String generateEncryptKey();

    private void h(String str) {
        this.f57205a.p(f57202c, str);
    }
}
