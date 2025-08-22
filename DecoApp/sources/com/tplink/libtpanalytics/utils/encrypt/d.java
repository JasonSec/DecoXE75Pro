package com.tplink.libtpanalytics.utils.encrypt;

import android.util.Base64;
import android.util.Log;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import xc.c;

public class d implements c {
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final String f55285i = "d";

    /* renamed from: j  reason: collision with root package name */
    private static final String f55286j = "RSA";

    /* renamed from: k  reason: collision with root package name */
    private static final String f55287k = "RSA/ECB/PKCS1Padding";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f55288a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f55289b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f55290c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public PrivateKey f55291d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public PublicKey f55292e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f55293f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public Cipher f55294g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Cipher f55295h;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private PublicKey f55296a;

        /* renamed from: b  reason: collision with root package name */
        private PrivateKey f55297b;

        /* renamed from: c  reason: collision with root package name */
        private String f55298c;

        /* renamed from: d  reason: collision with root package name */
        private int f55299d;

        /* renamed from: e  reason: collision with root package name */
        private int f55300e;

        /* renamed from: f  reason: collision with root package name */
        private int f55301f;

        private int b(PrivateKey privateKey) {
            int i10 = 1024;
            try {
                i10 = ((RSAPrivateKey) privateKey).getModulus().bitLength();
                String m10 = d.f55285i;
                Log.d(m10, "From private keylength is:" + i10);
                return i10;
            } catch (Exception e10) {
                e10.printStackTrace();
                return i10;
            }
        }

        private int c(PublicKey publicKey) {
            int i10 = 1024;
            try {
                i10 = ((RSAPublicKey) publicKey).getModulus().bitLength();
                String m10 = d.f55285i;
                Log.d(m10, "keylength is:" + i10);
                return i10;
            } catch (Exception e10) {
                e10.printStackTrace();
                return i10;
            }
        }

        private void d(d dVar) {
            Cipher k10;
            PrivateKey privateKey;
            PublicKey publicKey = this.f55296a;
            this.f55299d = publicKey != null ? c(publicKey) : b(this.f55297b);
            String str = this.f55298c;
            if (str == null || str.equals("")) {
                this.f55298c = d.f55287k;
                this.f55300e = (this.f55299d / 8) - 11;
            } else {
                h(this.f55298c);
            }
            this.f55301f = this.f55299d / 8;
            PublicKey unused = dVar.f55292e = this.f55296a;
            PrivateKey unused2 = dVar.f55291d = this.f55297b;
            int unused3 = dVar.f55288a = this.f55299d;
            int unused4 = dVar.f55289b = this.f55300e;
            int unused5 = dVar.f55290c = this.f55301f;
            String unused6 = dVar.f55293f = this.f55298c;
            try {
                PublicKey publicKey2 = this.f55296a;
                if (publicKey2 != null) {
                    if (!publicKey2.equals("")) {
                        Cipher unused7 = dVar.f55294g = Cipher.getInstance(this.f55298c);
                        f(dVar.f55294g, this.f55296a);
                    }
                }
                PrivateKey privateKey2 = this.f55297b;
                if (privateKey2 == null) {
                    return;
                }
                if (!privateKey2.equals("")) {
                    if (!this.f55298c.equals("RSA/ECB/NoPadding")) {
                        if (!this.f55298c.equals("RSA/NONE/NoPadding")) {
                            Cipher unused8 = dVar.f55295h = Cipher.getInstance(this.f55298c);
                            k10 = dVar.f55295h;
                            privateKey = this.f55297b;
                            e(k10, privateKey);
                        }
                    }
                    Cipher unused9 = dVar.f55295h = Cipher.getInstance(d.f55286j);
                    k10 = dVar.f55295h;
                    privateKey = this.f55297b;
                    e(k10, privateKey);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        private void e(Cipher cipher, PrivateKey privateKey) throws Exception {
            if (!this.f55298c.equals(d.f55287k) && !this.f55298c.equals("RSA/ECB/OAEPPadding") && !this.f55298c.equals("RSA/ECB/NoPadding") && !this.f55298c.equals("RSA/NONE/PKCS1Padding") && !this.f55298c.equals("RSA/NONE/OAEPPadding") && !this.f55298c.equals("RSA/NONE/NoPadding")) {
                if (this.f55298c.equals("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") || this.f55298c.equals("RSA/NONE/OAEPWithSHA-256AndMGF1Padding")) {
                    cipher.init(2, privateKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
                    return;
                } else if (!this.f55298c.equals("RSA/ECB/OAEPWithSHA-1AndMGF1Padding") && !this.f55298c.equals("RSA/NONE/OAEPWithSHA-1AndMGF1Padding")) {
                    return;
                }
            }
            cipher.init(2, privateKey);
        }

        private void f(Cipher cipher, PublicKey publicKey) throws Exception {
            if (!this.f55298c.equals(d.f55287k) && !this.f55298c.equals("RSA/ECB/OAEPPadding") && !this.f55298c.equals("RSA/ECB/NoPadding") && !this.f55298c.equals("RSA/NONE/PKCS1Padding") && !this.f55298c.equals("RSA/NONE/OAEPPadding") && !this.f55298c.equals("RSA/NONE/NoPadding")) {
                if (this.f55298c.equals("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") || this.f55298c.equals("RSA/NONE/OAEPWithSHA-256AndMGF1Padding")) {
                    cipher.init(1, publicKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
                    return;
                } else if (!this.f55298c.equals("RSA/ECB/OAEPWithSHA-1AndMGF1Padding") && !this.f55298c.equals("RSA/NONE/OAEPWithSHA-1AndMGF1Padding")) {
                    return;
                }
            }
            cipher.init(1, publicKey);
        }

        private PublicKey g(String str) throws Exception {
            try {
                return (RSAPublicKey) KeyFactory.getInstance(d.f55286j).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
            } catch (NoSuchAlgorithmException unused) {
                throw new Exception("无此算法");
            } catch (InvalidKeySpecException unused2) {
                throw new Exception("公钥非法");
            } catch (NullPointerException unused3) {
                throw new Exception("公钥数据为空");
            }
        }

        private void h(String str) {
            int i10;
            String[] split = str.split(com.tplink.tpm5.component.more.wan.b.K);
            if (split.length == 3) {
                if (!split[2].equals("PKCS1Padding")) {
                    if (split[2].equals("OAEPPadding") || split[2].equals("OAEPWithSHA-1AndMGF1Padding")) {
                        i10 = (this.f55299d / 8) - 42;
                        this.f55300e = i10;
                    } else if (split[2].equals("OAEPWithSHA-256AndMGF1Padding")) {
                        i10 = (this.f55299d / 8) - 66;
                        this.f55300e = i10;
                    } else if (!split[2].equals("NoPadding")) {
                        return;
                    }
                }
                i10 = (this.f55299d / 8) - 11;
                this.f55300e = i10;
            }
        }

        public d a() {
            d dVar = new d();
            d(dVar);
            return dVar;
        }

        public b i(String str) {
            this.f55298c = str;
            return this;
        }

        public b j(PrivateKey privateKey) {
            this.f55297b = privateKey;
            return this;
        }

        public b k(PublicKey publicKey) {
            this.f55296a = publicKey;
            return this;
        }
    }

    private d() {
    }

    private byte[] n(byte[] bArr, Cipher cipher) throws Exception {
        return cipher.doFinal(bArr);
    }

    private byte[] r(byte[] bArr, Cipher cipher) throws Exception {
        return cipher.doFinal(bArr);
    }

    public String a(String str) {
        try {
            return u(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String b(String str) {
        try {
            return q(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public synchronized byte[] o(String str) throws Exception {
        byte[] decode = Base64.decode(str, 2);
        int i10 = this.f55290c;
        int length = decode.length;
        ArrayList<Byte> arrayList = new ArrayList<>(1024);
        if (length <= i10) {
            return n(decode, this.f55295h);
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - i12;
            if (i13 > 0) {
                if (i13 > i10) {
                    byte[] bArr = new byte[i10];
                    System.arraycopy(decode, i12, bArr, 0, i10);
                    for (byte valueOf : n(bArr, this.f55295h)) {
                        arrayList.add(Byte.valueOf(valueOf));
                    }
                } else {
                    byte[] bArr2 = new byte[i13];
                    System.arraycopy(decode, i12, bArr2, 0, i13);
                    for (byte valueOf2 : n(bArr2, this.f55295h)) {
                        arrayList.add(Byte.valueOf(valueOf2));
                    }
                }
                i12 += i10;
            } else {
                byte[] bArr3 = new byte[arrayList.size()];
                for (Byte byteValue : arrayList) {
                    int i14 = i11 + 1;
                    bArr3[i11] = byteValue.byteValue();
                    i11 = i14;
                }
                return bArr3;
            }
        }
    }

    public synchronized byte[] p(byte[] bArr) throws Exception {
        int i10 = this.f55290c;
        int length = bArr.length;
        ArrayList<Byte> arrayList = new ArrayList<>(1024);
        if (length <= i10) {
            return n(bArr, this.f55295h);
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - i12;
            if (i13 > 0) {
                if (i13 > i10) {
                    byte[] bArr2 = new byte[i10];
                    System.arraycopy(bArr, i12, bArr2, 0, i10);
                    for (byte valueOf : n(bArr2, this.f55295h)) {
                        arrayList.add(Byte.valueOf(valueOf));
                    }
                } else {
                    byte[] bArr3 = new byte[i13];
                    System.arraycopy(bArr, i12, bArr3, 0, i13);
                    for (byte valueOf2 : n(bArr3, this.f55295h)) {
                        arrayList.add(Byte.valueOf(valueOf2));
                    }
                }
                i12 += i10;
            } else {
                byte[] bArr4 = new byte[arrayList.size()];
                for (Byte byteValue : arrayList) {
                    int i14 = i11 + 1;
                    bArr4[i11] = byteValue.byteValue();
                    i11 = i14;
                }
                return bArr4;
            }
        }
    }

    public synchronized String q(String str) throws Exception {
        byte[] decode = Base64.decode(str, 2);
        int i10 = this.f55290c;
        int length = decode.length;
        ArrayList<Byte> arrayList = new ArrayList<>(1024);
        if (length <= i10) {
            return new String(n(decode, this.f55295h), "UTF8");
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - i12;
            if (i13 > 0) {
                if (i13 > i10) {
                    byte[] bArr = new byte[i10];
                    System.arraycopy(decode, i12, bArr, 0, i10);
                    for (byte valueOf : n(bArr, this.f55295h)) {
                        arrayList.add(Byte.valueOf(valueOf));
                    }
                } else {
                    byte[] bArr2 = new byte[i13];
                    System.arraycopy(decode, i12, bArr2, 0, i13);
                    for (byte valueOf2 : n(bArr2, this.f55295h)) {
                        arrayList.add(Byte.valueOf(valueOf2));
                    }
                }
                i12 += i10;
            } else {
                byte[] bArr3 = new byte[arrayList.size()];
                for (Byte byteValue : arrayList) {
                    bArr3[i11] = byteValue.byteValue();
                    i11++;
                }
                return new String(bArr3, "UTF8");
            }
        }
    }

    public synchronized byte[] s(String str) throws Exception {
        byte[] bytes = str.getBytes("UTF8");
        int length = bytes.length;
        if (length <= this.f55289b) {
            return r(bytes, this.f55294g);
        }
        ArrayList<Byte> arrayList = new ArrayList<>(2048);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = length - i11;
            if (i12 <= 0) {
                break;
            }
            int i13 = this.f55289b;
            if (i12 > i13) {
                byte[] bArr = new byte[i13];
                System.arraycopy(bytes, i11, bArr, 0, i13);
                for (byte valueOf : r(bArr, this.f55294g)) {
                    arrayList.add(Byte.valueOf(valueOf));
                }
            } else {
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bytes, i11, bArr2, 0, i12);
                for (byte valueOf2 : r(bArr2, this.f55294g)) {
                    arrayList.add(Byte.valueOf(valueOf2));
                }
            }
            i11 += this.f55289b;
        }
        byte[] bArr3 = new byte[arrayList.size()];
        for (Byte byteValue : arrayList) {
            int i14 = i10 + 1;
            bArr3[i10] = byteValue.byteValue();
            i10 = i14;
        }
        return bArr3;
    }

    public synchronized byte[] t(byte[] bArr) throws Exception {
        int length = bArr.length;
        if (length <= this.f55289b) {
            return r(bArr, this.f55294g);
        }
        ArrayList<Byte> arrayList = new ArrayList<>(2048);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = length - i11;
            if (i12 <= 0) {
                break;
            }
            int i13 = this.f55289b;
            if (i12 > i13) {
                byte[] bArr2 = new byte[i13];
                System.arraycopy(bArr, i11, bArr2, 0, i13);
                for (byte valueOf : r(bArr2, this.f55294g)) {
                    arrayList.add(Byte.valueOf(valueOf));
                }
            } else {
                byte[] bArr3 = new byte[i12];
                System.arraycopy(bArr, i11, bArr3, 0, i12);
                for (byte valueOf2 : r(bArr3, this.f55294g)) {
                    arrayList.add(Byte.valueOf(valueOf2));
                }
            }
            i11 += this.f55289b;
        }
        byte[] bArr4 = new byte[arrayList.size()];
        for (Byte byteValue : arrayList) {
            int i14 = i10 + 1;
            bArr4[i10] = byteValue.byteValue();
            i10 = i14;
        }
        return bArr4;
    }

    public synchronized String u(String str) throws Exception {
        byte[] bytes = str.getBytes("UTF8");
        int length = bytes.length;
        if (length <= this.f55289b) {
            return Base64.encodeToString(r(bytes, this.f55294g), 2);
        }
        ArrayList<Byte> arrayList = new ArrayList<>(2048);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = length - i11;
            if (i12 <= 0) {
                break;
            }
            int i13 = this.f55289b;
            if (i12 > i13) {
                byte[] bArr = new byte[i13];
                System.arraycopy(bytes, i11, bArr, 0, i13);
                for (byte valueOf : r(bArr, this.f55294g)) {
                    arrayList.add(Byte.valueOf(valueOf));
                }
            } else {
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bytes, i11, bArr2, 0, i12);
                for (byte valueOf2 : r(bArr2, this.f55294g)) {
                    arrayList.add(Byte.valueOf(valueOf2));
                }
            }
            i11 += this.f55289b;
        }
        byte[] bArr3 = new byte[arrayList.size()];
        for (Byte byteValue : arrayList) {
            bArr3[i10] = byteValue.byteValue();
            i10++;
        }
        return Base64.encodeToString(bArr3, 2);
    }
}
