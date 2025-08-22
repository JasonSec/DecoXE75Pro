package com.tplink.tls.session;

import com.google.gson.Gson;
import com.google.gson.d;
import com.tplink.security.exception.SecException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import org.bouncycastle.util.encoders.c;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final Gson f57743a = new d().e().d();

    /* renamed from: b  reason: collision with root package name */
    public static final String f57744b = "login";

    /* renamed from: c  reason: collision with root package name */
    public static final String f57745c = "pake_register";

    /* renamed from: d  reason: collision with root package name */
    public static final String f57746d = "pake_share";

    /* renamed from: e  reason: collision with root package name */
    public static final String f57747e = "discover";

    /* renamed from: f  reason: collision with root package name */
    public static final String f57748f = "noc_kex";

    /* renamed from: g  reason: collision with root package name */
    public static final String f57749g = "noc_proof";

    /* renamed from: h  reason: collision with root package name */
    public static final String f57750h = "default_userpw";

    /* renamed from: i  reason: collision with root package name */
    public static final String f57751i = "userpw";

    /* renamed from: j  reason: collision with root package name */
    public static final String f57752j = "shared_token";

    /* renamed from: k  reason: collision with root package name */
    public static final String f57753k = "ait";

    /* renamed from: l  reason: collision with root package name */
    private static final int f57754l = 32;

    public static String a() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        return c.i(bArr);
    }

    public static Certificate b(String str) {
        ep.e eVar;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            eVar = new ep.e(new StringReader(str));
            Certificate generateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(eVar.c().b()));
            eVar.close();
            return generateCertificate;
        } catch (IOException | CertificateException e10) {
            throw new SecException(-3004, e10);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    public static PrivateKey c(String str) {
        ep.e eVar;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            eVar = new ep.e(new StringReader(str));
            PrivateKey generatePrivate = KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(eVar.c().b()));
            eVar.close();
            return generatePrivate;
        } catch (IOException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
            throw new SecException((int) SecException.ERR_CODE_SEC_KEY_INVALID, e10);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }
}
