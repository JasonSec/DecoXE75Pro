package com.amazon.identity.auth.device.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.amazon.identity.auth.map.device.utils.a;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@SuppressLint({"PackageManagerGetSignatures"})
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17966a = "com.amazon.identity.auth.device.utils.f";

    /* renamed from: b  reason: collision with root package name */
    static final /* synthetic */ boolean f17967b = false;

    public static List<String> a(String str, HashAlgorithm hashAlgorithm, Context context) {
        String str2;
        ArrayList arrayList = new ArrayList();
        Signature[] b10 = b(str, context);
        if (b10 == null) {
            a.a(f17966a, " appSignature is null. pkg=" + str);
            return arrayList;
        }
        a.g(f17966a, "num sigs = " + b10.length);
        for (Signature d10 : b10) {
            try {
                str2 = d(d10, hashAlgorithm);
                try {
                    arrayList.add(str2.toLowerCase(Locale.US));
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Exception e11) {
                e = e11;
                str2 = null;
                a.d(f17966a, "Encountered error while finding signatures for " + str, e);
                a.l(f17966a, "Fingerprint checking", "fingerprint = " + str2);
            }
            a.l(f17966a, "Fingerprint checking", "fingerprint = " + str2);
        }
        return arrayList;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private static Signature[] b(String str, Context context) {
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo(str, 64);
            } catch (PackageManager.NameNotFoundException unused) {
                String str2 = f17966a;
                a.a(str2, "packageName not found for package " + str);
                packageInfo = null;
            }
            if (packageInfo != null) {
                return packageInfo.signatures;
            }
        }
        a.a(f17966a, "Can't find app signatures as pkgMgr is null ");
        return null;
    }

    private static byte[] c(HashAlgorithm hashAlgorithm, byte[] bArr) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance(hashAlgorithm.getAlgorithmName()).digest(bArr);
    }

    public static String d(Signature signature, HashAlgorithm hashAlgorithm) throws IOException, CertificateException, NoSuchAlgorithmException {
        return MAPUtils.o(c(hashAlgorithm, h.b(signature.toByteArray()).getEncoded()));
    }
}
