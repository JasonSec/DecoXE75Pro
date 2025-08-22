package com.amazon.identity.auth.device.utils;

import android.util.Base64;
import com.alibaba.android.arouter.utils.b;
import com.amazon.identity.auth.map.device.utils.a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import org.json.JSONException;
import org.json.JSONObject;

public class JWTDecoder {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17937a = "com.amazon.identity.auth.device.utils.JWTDecoder";

    /* renamed from: b  reason: collision with root package name */
    private static final String f17938b = "[.]";

    /* renamed from: c  reason: collision with root package name */
    private static final String f17939c = "Failed to decode: ";

    /* renamed from: d  reason: collision with root package name */
    private static final String f17940d = "UTF-8";

    /* renamed from: e  reason: collision with root package name */
    static final /* synthetic */ boolean f17941e = false;

    private enum JWT_SECTION {
        HEADER,
        PAYLOAD,
        SIGNATURE
    }

    private byte[] b(String str) throws UnsupportedEncodingException {
        return Base64.decode(str.trim().getBytes("UTF-8"), 0);
    }

    private String c(String str) throws UnsupportedEncodingException {
        return new String(b(str), "UTF-8");
    }

    private String[] d(String str) {
        String[] split = str.split(f17938b);
        if (split.length == 3) {
            return split;
        }
        throw new IllegalArgumentException("Invalid JWT format");
    }

    private void e(String[] strArr) throws InvalidKeyException, NoSuchProviderException, SignatureException, NoSuchAlgorithmException, CertificateException, IOException {
        if (f(b(strArr[JWT_SECTION.SIGNATURE.ordinal()]), (strArr[JWT_SECTION.HEADER.ordinal()].trim() + b.f17338h + strArr[JWT_SECTION.PAYLOAD.ordinal()].trim()).getBytes("UTF-8"), h.a())) {
            a.g(f17937a, "Signature match!");
            return;
        }
        throw new SecurityException("Decoding fails: signature mismatch!");
    }

    private boolean f(byte[] bArr, byte[] bArr2, Certificate certificate) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        Signature instance = Signature.getInstance("SHA256withRSA");
        instance.initVerify(certificate);
        instance.update(bArr2);
        return instance.verify(bArr);
    }

    public JSONObject a(String str) {
        StringBuilder sb2;
        String str2;
        if (str == null) {
            return null;
        }
        try {
            String[] d10 = d(str.trim());
            e(d10);
            return new JSONObject(c(d10[JWT_SECTION.PAYLOAD.ordinal()]));
        } catch (UnsupportedEncodingException e10) {
            e = e10;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        } catch (JSONException e11) {
            e = e11;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        } catch (InvalidKeyException e12) {
            e = e12;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        } catch (NoSuchProviderException e13) {
            e = e13;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        } catch (SignatureException e14) {
            e = e14;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        } catch (NoSuchAlgorithmException e15) {
            e = e15;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        } catch (CertificateException e16) {
            e = e16;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        } catch (IOException e17) {
            e = e17;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        } catch (SecurityException e18) {
            e = e18;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        } catch (IllegalArgumentException e19) {
            e = e19;
            str2 = f17937a;
            sb2 = new StringBuilder();
            sb2.append(f17939c);
            sb2.append(e.getMessage());
            a.q(str2, sb2.toString());
            return null;
        }
    }
}
