package com.tplink.libtputility.security;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

public class c {

    /* renamed from: i  reason: collision with root package name */
    private static final String f57222i = "RSA";

    /* renamed from: j  reason: collision with root package name */
    private static final String f57223j = "RSA/ECB/PKCS1Padding";

    /* renamed from: a  reason: collision with root package name */
    private int f57224a;

    /* renamed from: b  reason: collision with root package name */
    private int f57225b;

    /* renamed from: c  reason: collision with root package name */
    private int f57226c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public PrivateKey f57227d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public PublicKey f57228e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f57229f;

    /* renamed from: g  reason: collision with root package name */
    private Cipher f57230g;

    /* renamed from: h  reason: collision with root package name */
    private Cipher f57231h;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private c f57232a = new c();

        public c a() {
            this.f57232a.e();
            return this.f57232a;
        }

        public b b(String str) {
            String unused = this.f57232a.f57229f = str;
            return this;
        }

        public b c(PrivateKey privateKey) {
            PrivateKey unused = this.f57232a.f57227d = privateKey;
            return this;
        }

        public b d(PublicKey publicKey) {
            PublicKey unused = this.f57232a.f57228e = publicKey;
            return this;
        }
    }

    private c() {
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006e, code lost:
        if (r0[2].equals("NoPadding") != false) goto L_0x007c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0088 A[Catch:{ InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException -> 0x00cb }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009c A[Catch:{ InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException -> 0x00cb }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e() {
        /*
            r5 = this;
            java.security.PublicKey r0 = r5.f57228e
            if (r0 == 0) goto L_0x0007
            java.security.interfaces.RSAPublicKey r0 = (java.security.interfaces.RSAPublicKey) r0
            goto L_0x000b
        L_0x0007:
            java.security.PrivateKey r0 = r5.f57227d
            java.security.interfaces.RSAPrivateKey r0 = (java.security.interfaces.RSAPrivateKey) r0
        L_0x000b:
            java.math.BigInteger r0 = r0.getModulus()
            int r0 = r0.bitLength()
            r5.f57224a = r0
            int r0 = r5.f57224a
            int r0 = r0 / 8
            r5.f57226c = r0
            java.lang.String r0 = r5.f57229f
            r1 = 2
            if (r0 == 0) goto L_0x0078
            java.lang.String r2 = ""
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0029
            goto L_0x0078
        L_0x0029:
            java.lang.String r0 = r5.f57229f
            java.lang.String r2 = "/"
            java.lang.String[] r0 = r0.split(r2)
            int r2 = r0.length
            r3 = 3
            if (r2 != r3) goto L_0x0084
            r2 = r0[r1]
            java.lang.String r3 = "PKCS1Padding"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0040
        L_0x003f:
            goto L_0x007c
        L_0x0040:
            r2 = r0[r1]
            java.lang.String r3 = "OAEPPadding"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0071
            r2 = r0[r1]
            java.lang.String r3 = "OAEPWithSHA-1AndMGF1Padding"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0055
            goto L_0x0071
        L_0x0055:
            r2 = r0[r1]
            java.lang.String r3 = "OAEPWithSHA-256AndMGF1Padding"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0066
            int r0 = r5.f57224a
            int r0 = r0 / 8
            int r0 = r0 + -66
            goto L_0x0082
        L_0x0066:
            r0 = r0[r1]
            java.lang.String r2 = "NoPadding"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0084
            goto L_0x003f
        L_0x0071:
            int r0 = r5.f57224a
            int r0 = r0 / 8
            int r0 = r0 + -42
            goto L_0x0082
        L_0x0078:
            java.lang.String r0 = "RSA/ECB/PKCS1Padding"
            r5.f57229f = r0
        L_0x007c:
            int r0 = r5.f57224a
            int r0 = r0 / 8
            int r0 = r0 + -11
        L_0x0082:
            r5.f57225b = r0
        L_0x0084:
            java.security.PublicKey r0 = r5.f57228e     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            if (r0 == 0) goto L_0x0098
            java.lang.String r0 = r5.f57229f     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            r5.f57230g = r0     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            java.lang.String r2 = r5.f57229f     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            java.security.PublicKey r3 = r5.f57228e     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            r4 = 1
            r5.l(r0, r4, r2, r3)     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
        L_0x0098:
            java.security.PrivateKey r0 = r5.f57227d     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            if (r0 == 0) goto L_0x00de
            java.lang.String r0 = r5.f57229f     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            java.lang.String r2 = "RSA/ECB/NoPadding"
            boolean r0 = r0.equals(r2)     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            if (r0 != 0) goto L_0x00ba
            java.lang.String r0 = r5.f57229f     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            java.lang.String r2 = "RSA/NONE/NoPadding"
            boolean r0 = r0.equals(r2)     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            if (r0 == 0) goto L_0x00b1
            goto L_0x00ba
        L_0x00b1:
            java.lang.String r0 = r5.f57229f     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
        L_0x00b7:
            r5.f57231h = r0     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            goto L_0x00c1
        L_0x00ba:
            java.lang.String r0 = "RSA"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            goto L_0x00b7
        L_0x00c1:
            javax.crypto.Cipher r0 = r5.f57231h     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            java.lang.String r2 = r5.f57229f     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            java.security.PrivateKey r3 = r5.f57227d     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            r5.l(r0, r1, r2, r3)     // Catch:{ NoSuchAlgorithmException -> 0x00d1, NoSuchPaddingException -> 0x00cf, InvalidAlgorithmParameterException -> 0x00cd, InvalidKeyException -> 0x00cb }
            goto L_0x00de
        L_0x00cb:
            r0 = move-exception
            goto L_0x00d2
        L_0x00cd:
            r0 = move-exception
            goto L_0x00d2
        L_0x00cf:
            r0 = move-exception
            goto L_0x00d2
        L_0x00d1:
            r0 = move-exception
        L_0x00d2:
            java.lang.Class<com.tplink.libtputility.security.c> r1 = com.tplink.libtputility.security.c.class
            java.lang.String r1 = r1.getSimpleName()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            td.a.i(r0, r1, r2)
        L_0x00de:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtputility.security.c.e():void");
    }

    private void l(Cipher cipher, int i10, String str, Key key) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (!str.equals(f57223j) && !str.equals("RSA/ECB/OAEPPadding") && !str.equals("RSA/ECB/NoPadding") && !str.equals("RSA/NONE/PKCS1Padding") && !str.equals("RSA/NONE/OAEPPadding") && !str.equals("RSA/NONE/NoPadding")) {
            if (str.equals("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") || str.equals("RSA/NONE/OAEPWithSHA-256AndMGF1Padding")) {
                cipher.init(i10, key, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
                return;
            } else if (!str.equals("RSA/ECB/OAEPWithSHA-1AndMGF1Padding") && !str.equals("RSA/NONE/OAEPWithSHA-1AndMGF1Padding")) {
                return;
            }
        }
        cipher.init(i10, key);
    }

    public synchronized byte[] f(String str) throws Exception {
        byte[] c10 = xd.a.c(str);
        if (c10 == null) {
            return null;
        }
        return g(c10);
    }

    public synchronized byte[] g(byte[] bArr) throws Exception {
        byte[] bArr2;
        int i10 = this.f57226c;
        int length = bArr.length;
        ArrayList<Byte> arrayList = new ArrayList<>(1024);
        if (length <= i10) {
            return this.f57231h.doFinal(bArr);
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - i12;
            if (i13 > 0) {
                if (i13 > i10) {
                    bArr2 = new byte[i10];
                    System.arraycopy(bArr, i12, bArr2, 0, i10);
                } else {
                    byte[] bArr3 = new byte[i13];
                    System.arraycopy(bArr, i12, bArr3, 0, i13);
                    bArr2 = bArr3;
                }
                for (byte valueOf : this.f57231h.doFinal(bArr2)) {
                    arrayList.add(Byte.valueOf(valueOf));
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

    public synchronized String h(String str) throws Exception {
        byte[] f10 = f(str);
        if (f10 == null) {
            return null;
        }
        return new String(f10);
    }

    public synchronized byte[] i(String str) throws Exception {
        return j(str.getBytes("UTF8"));
    }

    public synchronized byte[] j(byte[] bArr) throws Exception {
        byte[] bArr2;
        int length = bArr.length;
        if (length <= this.f57225b) {
            return this.f57230g.doFinal(bArr);
        }
        ArrayList<Byte> arrayList = new ArrayList<>(2048);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = length - i11;
            if (i12 <= 0) {
                break;
            }
            int i13 = this.f57225b;
            if (i12 > i13) {
                bArr2 = new byte[i13];
                System.arraycopy(bArr, i11, bArr2, 0, i13);
            } else {
                byte[] bArr3 = new byte[i12];
                System.arraycopy(bArr, i11, bArr3, 0, i12);
                bArr2 = bArr3;
            }
            for (byte valueOf : this.f57230g.doFinal(bArr2)) {
                arrayList.add(Byte.valueOf(valueOf));
            }
            i11 += this.f57225b;
        }
        byte[] bArr4 = new byte[arrayList.size()];
        for (Byte byteValue : arrayList) {
            int i14 = i10 + 1;
            bArr4[i10] = byteValue.byteValue();
            i10 = i14;
        }
        return bArr4;
    }

    public synchronized String k(String str) throws Exception {
        return xd.a.f(i(str));
    }
}
