package org.bouncycastle.jcajce.provider.keystore.bc;

import dp.e;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.generators.h0;
import org.bouncycastle.crypto.io.f;
import org.bouncycastle.crypto.macs.k;
import org.bouncycastle.crypto.n;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.p;

public class BcKeyStoreSpi extends KeyStoreSpi implements to.a {

    /* renamed from: e  reason: collision with root package name */
    private static final int f99163e = 2;

    /* renamed from: f  reason: collision with root package name */
    private static final int f99164f = 20;

    /* renamed from: g  reason: collision with root package name */
    private static final String f99165g = "PBEWithSHAAndTwofish-CBC";

    /* renamed from: h  reason: collision with root package name */
    private static final int f99166h = 20;

    /* renamed from: i  reason: collision with root package name */
    private static final int f99167i = 1024;

    /* renamed from: j  reason: collision with root package name */
    private static final String f99168j = "PBEWithSHAAnd3-KeyTripleDES-CBC";

    /* renamed from: k  reason: collision with root package name */
    static final int f99169k = 0;

    /* renamed from: l  reason: collision with root package name */
    static final int f99170l = 1;

    /* renamed from: m  reason: collision with root package name */
    static final int f99171m = 2;

    /* renamed from: n  reason: collision with root package name */
    static final int f99172n = 3;

    /* renamed from: o  reason: collision with root package name */
    static final int f99173o = 4;

    /* renamed from: p  reason: collision with root package name */
    static final int f99174p = 0;

    /* renamed from: q  reason: collision with root package name */
    static final int f99175q = 1;

    /* renamed from: r  reason: collision with root package name */
    static final int f99176r = 2;

    /* renamed from: a  reason: collision with root package name */
    protected Hashtable f99177a = new Hashtable();

    /* renamed from: b  reason: collision with root package name */
    protected SecureRandom f99178b = n.f();

    /* renamed from: c  reason: collision with root package name */
    protected int f99179c;

    /* renamed from: d  reason: collision with root package name */
    private final org.bouncycastle.jcajce.util.d f99180d = new org.bouncycastle.jcajce.util.b();

    private static class BCKeyStoreException extends KeyStoreException {
        private final Exception cause;

        public BCKeyStoreException(String str, Exception exc) {
            super(str);
            this.cause = exc;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    public static class a extends BcKeyStoreSpi {
        public a() {
            super(1);
        }

        public void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
            this.f99177a.clear();
            if (inputStream != null) {
                DataInputStream dataInputStream = new DataInputStream(inputStream);
                int readInt = dataInputStream.readInt();
                if (readInt == 2 || readInt == 0 || readInt == 1) {
                    int readInt2 = dataInputStream.readInt();
                    byte[] bArr = new byte[readInt2];
                    if (readInt2 == 20) {
                        dataInputStream.readFully(bArr);
                        int readInt3 = dataInputStream.readInt();
                        if (readInt3 < 0 || readInt3 > 65536) {
                            throw new IOException("Key store corrupted.");
                        }
                        org.bouncycastle.jcajce.io.a aVar = new org.bouncycastle.jcajce.io.a(dataInputStream, i(readInt == 0 ? "OldPBEWithSHAAndTwofish-CBC" : BcKeyStoreSpi.f99165g, 2, cArr, bArr, readInt3));
                        c0 c0Var = new c0();
                        h(new org.bouncycastle.crypto.io.c(aVar, c0Var));
                        byte[] bArr2 = new byte[c0Var.e()];
                        c0Var.doFinal(bArr2, 0);
                        byte[] bArr3 = new byte[c0Var.e()];
                        dp.c.g(aVar, bArr3);
                        if (!org.bouncycastle.util.a.I(bArr2, bArr3)) {
                            this.f99177a.clear();
                            throw new IOException("KeyStore integrity check failed.");
                        }
                        return;
                    }
                    throw new IOException("Key store corrupted.");
                }
                throw new IOException("Wrong version of key store.");
            }
        }

        public void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            byte[] bArr = new byte[20];
            int nextInt = (this.f99178b.nextInt() & org.apache.commons.net.bsd.a.A) + 1024;
            this.f99178b.nextBytes(bArr);
            dataOutputStream.writeInt(this.f99179c);
            dataOutputStream.writeInt(20);
            dataOutputStream.write(bArr);
            dataOutputStream.writeInt(nextInt);
            org.bouncycastle.jcajce.io.b bVar = new org.bouncycastle.jcajce.io.b(dataOutputStream, i(BcKeyStoreSpi.f99165g, 1, cArr, bArr, nextInt));
            org.bouncycastle.crypto.io.d dVar = new org.bouncycastle.crypto.io.d(new c0());
            j(new e(bVar, dVar));
            bVar.write(dVar.a());
            bVar.close();
        }
    }

    public static class b extends BcKeyStoreSpi {
        public b() {
            super(2);
        }
    }

    private class c {

        /* renamed from: a  reason: collision with root package name */
        int f99181a;

        /* renamed from: b  reason: collision with root package name */
        String f99182b;

        /* renamed from: c  reason: collision with root package name */
        Object f99183c;

        /* renamed from: d  reason: collision with root package name */
        Certificate[] f99184d;

        /* renamed from: e  reason: collision with root package name */
        Date f99185e;

        c(String str, Key key, char[] cArr, Certificate[] certificateArr) throws Exception {
            this.f99185e = new Date();
            this.f99181a = 4;
            this.f99182b = str;
            this.f99184d = certificateArr;
            byte[] bArr = new byte[20];
            BcKeyStoreSpi.this.f99178b.nextBytes(bArr);
            int nextInt = (BcKeyStoreSpi.this.f99178b.nextInt() & org.apache.commons.net.bsd.a.A) + 1024;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(20);
            dataOutputStream.write(bArr);
            dataOutputStream.writeInt(nextInt);
            DataOutputStream dataOutputStream2 = new DataOutputStream(new org.bouncycastle.jcajce.io.b(dataOutputStream, BcKeyStoreSpi.this.i(BcKeyStoreSpi.f99168j, 1, cArr, bArr, nextInt)));
            BcKeyStoreSpi.this.g(key, dataOutputStream2);
            dataOutputStream2.close();
            this.f99183c = byteArrayOutputStream.toByteArray();
        }

        c(String str, Certificate certificate) {
            this.f99185e = new Date();
            this.f99181a = 1;
            this.f99182b = str;
            this.f99183c = certificate;
            this.f99184d = null;
        }

        c(String str, Date date, int i10, Object obj) {
            new Date();
            this.f99182b = str;
            this.f99185e = date;
            this.f99181a = i10;
            this.f99183c = obj;
        }

        c(String str, Date date, int i10, Object obj, Certificate[] certificateArr) {
            new Date();
            this.f99182b = str;
            this.f99185e = date;
            this.f99181a = i10;
            this.f99183c = obj;
            this.f99184d = certificateArr;
        }

        c(String str, byte[] bArr, Certificate[] certificateArr) {
            this.f99185e = new Date();
            this.f99181a = 3;
            this.f99182b = str;
            this.f99183c = bArr;
            this.f99184d = certificateArr;
        }

        /* access modifiers changed from: package-private */
        public String a() {
            return this.f99182b;
        }

        /* access modifiers changed from: package-private */
        public Certificate[] b() {
            return this.f99184d;
        }

        /* access modifiers changed from: package-private */
        public Date c() {
            return this.f99185e;
        }

        /* access modifiers changed from: package-private */
        public Object d() {
            return this.f99183c;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Can't wrap try/catch for region: R(6:15|16|17|18|19|(2:23|24)(2:25|26)) */
        /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
            r2 = new java.io.DataInputStream(new java.io.ByteArrayInputStream((byte[]) r10.f99183c));
            r1 = new byte[r2.readInt()];
            r2.readFully(r1);
            r9 = r2.readInt();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
            r2 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.c(r10.f99186f, new java.io.DataInputStream(new org.bouncycastle.jcajce.io.a(r2, r10.f99186f.i("BrokenPBEWithSHAAnd3-KeyTripleDES-CBC", 2, r11, r1, r9))));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0080, code lost:
            r7 = r1;
            r8 = r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
            r2 = new java.io.DataInputStream(new java.io.ByteArrayInputStream((byte[]) r10.f99183c));
            r1 = new byte[r2.readInt()];
            r2.readFully(r1);
            r9 = r2.readInt();
            r2 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.c(r10.f99186f, new java.io.DataInputStream(new org.bouncycastle.jcajce.io.a(r2, r10.f99186f.i("OldPBEWithSHAAnd3-KeyTripleDES-CBC", 2, r11, r1, r9))));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x00bb, code lost:
            if (r2 != null) goto L_0x00bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x00bd, code lost:
            r1 = new java.io.ByteArrayOutputStream();
            r9 = new java.io.DataOutputStream(r1);
            r9.writeInt(r7.length);
            r9.write(r7);
            r9.writeInt(r8);
            r11 = new java.io.DataOutputStream(new org.bouncycastle.jcajce.io.b(r9, r10.f99186f.i(org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.f99168j, 1, r11, r7, r8)));
            org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.b(r10.f99186f, r2, r11);
            r11.close();
            r10.f99183c = r1.toByteArray();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x00f3, code lost:
            return r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x00f9, code lost:
            throw new java.security.UnrecoverableKeyException("no match");
         */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0083 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Object e(char[] r11) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException {
            /*
                r10 = this;
                java.lang.String r0 = "no match"
                if (r11 == 0) goto L_0x0007
                int r1 = r11.length
                if (r1 != 0) goto L_0x000e
            L_0x0007:
                java.lang.Object r1 = r10.f99183c
                boolean r2 = r1 instanceof java.security.Key
                if (r2 == 0) goto L_0x000e
                return r1
            L_0x000e:
                int r1 = r10.f99181a
                r2 = 4
                if (r1 != r2) goto L_0x0100
                java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
                java.lang.Object r2 = r10.f99183c
                byte[] r2 = (byte[]) r2
                r1.<init>(r2)
                java.io.DataInputStream r2 = new java.io.DataInputStream
                r2.<init>(r1)
                int r1 = r2.readInt()     // Catch:{ Exception -> 0x00fa }
                byte[] r7 = new byte[r1]     // Catch:{ Exception -> 0x00fa }
                r2.readFully(r7)     // Catch:{ Exception -> 0x00fa }
                int r8 = r2.readInt()     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this     // Catch:{ Exception -> 0x00fa }
                java.lang.String r4 = "PBEWithSHAAnd3-KeyTripleDES-CBC"
                r5 = 2
                r6 = r11
                javax.crypto.Cipher r1 = r3.i(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.io.a r3 = new org.bouncycastle.jcajce.io.a     // Catch:{ Exception -> 0x00fa }
                r3.<init>(r2, r1)     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi r1 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this     // Catch:{ Exception -> 0x0049 }
                java.io.DataInputStream r2 = new java.io.DataInputStream     // Catch:{ Exception -> 0x0049 }
                r2.<init>(r3)     // Catch:{ Exception -> 0x0049 }
                java.security.Key r11 = r1.e(r2)     // Catch:{ Exception -> 0x0049 }
                return r11
            L_0x0049:
                java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x00fa }
                java.lang.Object r2 = r10.f99183c     // Catch:{ Exception -> 0x00fa }
                byte[] r2 = (byte[]) r2     // Catch:{ Exception -> 0x00fa }
                r1.<init>(r2)     // Catch:{ Exception -> 0x00fa }
                java.io.DataInputStream r2 = new java.io.DataInputStream     // Catch:{ Exception -> 0x00fa }
                r2.<init>(r1)     // Catch:{ Exception -> 0x00fa }
                int r1 = r2.readInt()     // Catch:{ Exception -> 0x00fa }
                byte[] r1 = new byte[r1]     // Catch:{ Exception -> 0x00fa }
                r2.readFully(r1)     // Catch:{ Exception -> 0x00fa }
                int r9 = r2.readInt()     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this     // Catch:{ Exception -> 0x00fa }
                java.lang.String r4 = "BrokenPBEWithSHAAnd3-KeyTripleDES-CBC"
                r5 = 2
                r6 = r11
                r7 = r1
                r8 = r9
                javax.crypto.Cipher r3 = r3.i(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.io.a r4 = new org.bouncycastle.jcajce.io.a     // Catch:{ Exception -> 0x00fa }
                r4.<init>(r2, r3)     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi r2 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this     // Catch:{ Exception -> 0x0083 }
                java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch:{ Exception -> 0x0083 }
                r3.<init>(r4)     // Catch:{ Exception -> 0x0083 }
                java.security.Key r2 = r2.e(r3)     // Catch:{ Exception -> 0x0083 }
            L_0x0080:
                r7 = r1
                r8 = r9
                goto L_0x00bb
            L_0x0083:
                java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x00fa }
                java.lang.Object r2 = r10.f99183c     // Catch:{ Exception -> 0x00fa }
                byte[] r2 = (byte[]) r2     // Catch:{ Exception -> 0x00fa }
                r1.<init>(r2)     // Catch:{ Exception -> 0x00fa }
                java.io.DataInputStream r2 = new java.io.DataInputStream     // Catch:{ Exception -> 0x00fa }
                r2.<init>(r1)     // Catch:{ Exception -> 0x00fa }
                int r1 = r2.readInt()     // Catch:{ Exception -> 0x00fa }
                byte[] r1 = new byte[r1]     // Catch:{ Exception -> 0x00fa }
                r2.readFully(r1)     // Catch:{ Exception -> 0x00fa }
                int r9 = r2.readInt()     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this     // Catch:{ Exception -> 0x00fa }
                java.lang.String r4 = "OldPBEWithSHAAnd3-KeyTripleDES-CBC"
                r5 = 2
                r6 = r11
                r7 = r1
                r8 = r9
                javax.crypto.Cipher r3 = r3.i(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.io.a r4 = new org.bouncycastle.jcajce.io.a     // Catch:{ Exception -> 0x00fa }
                r4.<init>(r2, r3)     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi r2 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this     // Catch:{ Exception -> 0x00fa }
                java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch:{ Exception -> 0x00fa }
                r3.<init>(r4)     // Catch:{ Exception -> 0x00fa }
                java.security.Key r2 = r2.e(r3)     // Catch:{ Exception -> 0x00fa }
                goto L_0x0080
            L_0x00bb:
                if (r2 == 0) goto L_0x00f4
                java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x00fa }
                r1.<init>()     // Catch:{ Exception -> 0x00fa }
                java.io.DataOutputStream r9 = new java.io.DataOutputStream     // Catch:{ Exception -> 0x00fa }
                r9.<init>(r1)     // Catch:{ Exception -> 0x00fa }
                int r3 = r7.length     // Catch:{ Exception -> 0x00fa }
                r9.writeInt(r3)     // Catch:{ Exception -> 0x00fa }
                r9.write(r7)     // Catch:{ Exception -> 0x00fa }
                r9.writeInt(r8)     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this     // Catch:{ Exception -> 0x00fa }
                java.lang.String r4 = "PBEWithSHAAnd3-KeyTripleDES-CBC"
                r5 = 1
                r6 = r11
                javax.crypto.Cipher r11 = r3.i(r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.io.b r3 = new org.bouncycastle.jcajce.io.b     // Catch:{ Exception -> 0x00fa }
                r3.<init>(r9, r11)     // Catch:{ Exception -> 0x00fa }
                java.io.DataOutputStream r11 = new java.io.DataOutputStream     // Catch:{ Exception -> 0x00fa }
                r11.<init>(r3)     // Catch:{ Exception -> 0x00fa }
                org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi r3 = org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.this     // Catch:{ Exception -> 0x00fa }
                r3.g(r2, r11)     // Catch:{ Exception -> 0x00fa }
                r11.close()     // Catch:{ Exception -> 0x00fa }
                byte[] r11 = r1.toByteArray()     // Catch:{ Exception -> 0x00fa }
                r10.f99183c = r11     // Catch:{ Exception -> 0x00fa }
                return r2
            L_0x00f4:
                java.security.UnrecoverableKeyException r11 = new java.security.UnrecoverableKeyException     // Catch:{ Exception -> 0x00fa }
                r11.<init>(r0)     // Catch:{ Exception -> 0x00fa }
                throw r11     // Catch:{ Exception -> 0x00fa }
            L_0x00fa:
                java.security.UnrecoverableKeyException r11 = new java.security.UnrecoverableKeyException
                r11.<init>(r0)
                throw r11
            L_0x0100:
                java.lang.RuntimeException r11 = new java.lang.RuntimeException
                java.lang.String r0 = "forget something!"
                r11.<init>(r0)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.bc.BcKeyStoreSpi.c.e(char[]):java.lang.Object");
        }

        /* access modifiers changed from: package-private */
        public int f() {
            return this.f99181a;
        }
    }

    public static class d extends BcKeyStoreSpi {
        public d() {
            super(1);
            if (!p.d("org.bouncycastle.bks.enable_v1")) {
                throw new IllegalStateException("BKS-V1 not enabled");
            }
        }
    }

    public BcKeyStoreSpi(int i10) {
        this.f99179c = i10;
    }

    private Certificate d(DataInputStream dataInputStream) throws IOException {
        String readUTF = dataInputStream.readUTF();
        byte[] bArr = new byte[dataInputStream.readInt()];
        dataInputStream.readFully(bArr);
        try {
            return this.f99180d.l(readUTF).generateCertificate(new ByteArrayInputStream(bArr));
        } catch (NoSuchProviderException e10) {
            throw new IOException(e10.toString());
        } catch (CertificateException e11) {
            throw new IOException(e11.toString());
        }
    }

    /* access modifiers changed from: private */
    public Key e(DataInputStream dataInputStream) throws IOException {
        KeySpec keySpec;
        int read = dataInputStream.read();
        String readUTF = dataInputStream.readUTF();
        String readUTF2 = dataInputStream.readUTF();
        byte[] bArr = new byte[dataInputStream.readInt()];
        dataInputStream.readFully(bArr);
        if (readUTF.equals("PKCS#8") || readUTF.equals("PKCS8")) {
            keySpec = new PKCS8EncodedKeySpec(bArr);
        } else if (readUTF.equals("X.509") || readUTF.equals("X509")) {
            keySpec = new X509EncodedKeySpec(bArr);
        } else if (readUTF.equals("RAW")) {
            return new SecretKeySpec(bArr, readUTF2);
        } else {
            throw new IOException("Key format " + readUTF + " not recognised!");
        }
        if (read == 0) {
            return BouncyCastleProvider.getPrivateKey(u.K(bArr));
        }
        if (read == 1) {
            return BouncyCastleProvider.getPublicKey(c1.L(bArr));
        }
        if (read == 2) {
            try {
                return this.f99180d.m(readUTF2).generateSecret(keySpec);
            } catch (Exception e10) {
                throw new IOException("Exception creating key: " + e10.toString());
            }
        } else {
            throw new IOException("Key type " + read + " not recognised!");
        }
    }

    private void f(Certificate certificate, DataOutputStream dataOutputStream) throws IOException {
        try {
            byte[] encoded = certificate.getEncoded();
            dataOutputStream.writeUTF(certificate.getType());
            dataOutputStream.writeInt(encoded.length);
            dataOutputStream.write(encoded);
        } catch (CertificateEncodingException e10) {
            throw new IOException(e10.toString());
        }
    }

    /* access modifiers changed from: private */
    public void g(Key key, DataOutputStream dataOutputStream) throws IOException {
        byte[] encoded = key.getEncoded();
        if (encoded != null) {
            dataOutputStream.write(key instanceof PrivateKey ? 0 : key instanceof PublicKey ? 1 : 2);
            dataOutputStream.writeUTF(key.getFormat());
            dataOutputStream.writeUTF(key.getAlgorithm());
            dataOutputStream.writeInt(encoded.length);
            dataOutputStream.write(encoded);
            return;
        }
        throw new IOException("unable to store encoding of protected key");
    }

    public void a(SecureRandom secureRandom) {
        this.f99178b = secureRandom;
    }

    public Enumeration engineAliases() {
        return this.f99177a.keys();
    }

    public boolean engineContainsAlias(String str) {
        return this.f99177a.get(str) != null;
    }

    public void engineDeleteEntry(String str) throws KeyStoreException {
        if (this.f99177a.get(str) != null) {
            this.f99177a.remove(str);
        }
    }

    public Certificate engineGetCertificate(String str) {
        c cVar = (c) this.f99177a.get(str);
        if (cVar == null) {
            return null;
        }
        if (cVar.f() == 1) {
            return (Certificate) cVar.d();
        }
        Certificate[] b10 = cVar.b();
        if (b10 != null) {
            return b10[0];
        }
        return null;
    }

    public String engineGetCertificateAlias(Certificate certificate) {
        Enumeration elements = this.f99177a.elements();
        while (elements.hasMoreElements()) {
            c cVar = (c) elements.nextElement();
            if (!(cVar.d() instanceof Certificate)) {
                Certificate[] b10 = cVar.b();
                if (b10 != null && b10[0].equals(certificate)) {
                    return cVar.a();
                }
            } else if (((Certificate) cVar.d()).equals(certificate)) {
                return cVar.a();
            }
        }
        return null;
    }

    public Certificate[] engineGetCertificateChain(String str) {
        c cVar = (c) this.f99177a.get(str);
        if (cVar != null) {
            return cVar.b();
        }
        return null;
    }

    public Date engineGetCreationDate(String str) {
        c cVar = (c) this.f99177a.get(str);
        if (cVar != null) {
            return cVar.c();
        }
        return null;
    }

    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        c cVar = (c) this.f99177a.get(str);
        if (cVar == null || cVar.f() == 1) {
            return null;
        }
        return (Key) cVar.e(cArr);
    }

    public boolean engineIsCertificateEntry(String str) {
        c cVar = (c) this.f99177a.get(str);
        return cVar != null && cVar.f() == 1;
    }

    public boolean engineIsKeyEntry(String str) {
        c cVar = (c) this.f99177a.get(str);
        return (cVar == null || cVar.f() == 1) ? false : true;
    }

    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        this.f99177a.clear();
        if (inputStream != null) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            int readInt = dataInputStream.readInt();
            if (readInt == 2 || readInt == 0 || readInt == 1) {
                int readInt2 = dataInputStream.readInt();
                if (readInt2 > 0) {
                    byte[] bArr = new byte[readInt2];
                    dataInputStream.readFully(bArr);
                    int readInt3 = dataInputStream.readInt();
                    k kVar = new k(new c0());
                    if (cArr == null || cArr.length == 0) {
                        h(dataInputStream);
                        dataInputStream.readFully(new byte[kVar.c()]);
                        return;
                    }
                    byte[] a10 = org.bouncycastle.crypto.c0.a(cArr);
                    h0 h0Var = new h0(new c0());
                    h0Var.j(a10, bArr, readInt3);
                    org.bouncycastle.crypto.k d10 = h0Var.d(readInt != 2 ? kVar.c() : kVar.c() * 8);
                    org.bouncycastle.util.a.d0(a10, (byte) 0);
                    kVar.a(d10);
                    h(new org.bouncycastle.crypto.io.e(dataInputStream, kVar));
                    byte[] bArr2 = new byte[kVar.c()];
                    kVar.doFinal(bArr2, 0);
                    byte[] bArr3 = new byte[kVar.c()];
                    dataInputStream.readFully(bArr3);
                    if (!org.bouncycastle.util.a.I(bArr2, bArr3)) {
                        this.f99177a.clear();
                        throw new IOException("KeyStore integrity check failed.");
                    }
                    return;
                }
                throw new IOException("Invalid salt detected");
            }
            throw new IOException("Wrong version of key store.");
        }
    }

    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        c cVar = (c) this.f99177a.get(str);
        if (cVar == null || cVar.f() == 1) {
            this.f99177a.put(str, new c(str, certificate));
            return;
        }
        throw new KeyStoreException("key store already has a key entry with alias " + str);
    }

    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        if (key instanceof PrivateKey) {
            if (certificateArr == null) {
                throw new KeyStoreException("no certificate chain for private key");
            } else if (key.getEncoded() == null) {
                this.f99177a.put(str, new c(str, new Date(), 2, key, certificateArr));
                return;
            }
        }
        try {
            this.f99177a.put(str, new c(str, key, cArr, certificateArr));
        } catch (Exception e10) {
            throw new BCKeyStoreException(e10.toString(), e10);
        }
    }

    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        this.f99177a.put(str, new c(str, bArr, certificateArr));
    }

    public int engineSize() {
        return this.f99177a.size();
    }

    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        byte[] bArr = new byte[20];
        int nextInt = (this.f99178b.nextInt() & org.apache.commons.net.bsd.a.A) + 1024;
        this.f99178b.nextBytes(bArr);
        dataOutputStream.writeInt(this.f99179c);
        dataOutputStream.writeInt(20);
        dataOutputStream.write(bArr);
        dataOutputStream.writeInt(nextInt);
        k kVar = new k(new c0());
        f fVar = new f(kVar);
        h0 h0Var = new h0(new c0());
        byte[] a10 = org.bouncycastle.crypto.c0.a(cArr);
        h0Var.j(a10, bArr, nextInt);
        kVar.a(h0Var.d(this.f99179c < 2 ? kVar.c() : kVar.c() * 8));
        for (int i10 = 0; i10 != a10.length; i10++) {
            a10[i10] = 0;
        }
        j(new e(dataOutputStream, fVar));
        byte[] bArr2 = new byte[kVar.c()];
        kVar.doFinal(bArr2, 0);
        dataOutputStream.write(bArr2);
        dataOutputStream.close();
    }

    /* access modifiers changed from: protected */
    public void h(InputStream inputStream) throws IOException {
        Certificate[] certificateArr;
        c cVar;
        Hashtable hashtable;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        for (int read = dataInputStream.read(); read > 0; read = dataInputStream.read()) {
            String readUTF = dataInputStream.readUTF();
            Date date = new Date(dataInputStream.readLong());
            int readInt = dataInputStream.readInt();
            if (readInt != 0) {
                Certificate[] certificateArr2 = new Certificate[readInt];
                for (int i10 = 0; i10 != readInt; i10++) {
                    certificateArr2[i10] = d(dataInputStream);
                }
                certificateArr = certificateArr2;
            } else {
                certificateArr = null;
            }
            if (read == 1) {
                Certificate d10 = d(dataInputStream);
                hashtable = this.f99177a;
                cVar = new c(readUTF, date, 1, (Object) d10);
            } else if (read == 2) {
                Key e10 = e(dataInputStream);
                hashtable = this.f99177a;
                cVar = new c(readUTF, date, 2, e10, certificateArr);
            } else if (read == 3 || read == 4) {
                byte[] bArr = new byte[dataInputStream.readInt()];
                dataInputStream.readFully(bArr);
                this.f99177a.put(readUTF, new c(readUTF, date, read, bArr, certificateArr));
            } else {
                throw new IOException("Unknown object type in store.");
            }
            hashtable.put(readUTF, cVar);
        }
    }

    /* access modifiers changed from: protected */
    public Cipher i(String str, int i10, char[] cArr, byte[] bArr, int i11) throws IOException {
        try {
            PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr);
            SecretKeyFactory m10 = this.f99180d.m(str);
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i11);
            Cipher e10 = this.f99180d.e(str);
            e10.init(i10, m10.generateSecret(pBEKeySpec), pBEParameterSpec);
            return e10;
        } catch (Exception e11) {
            throw new IOException("Error initialising store of key store: " + e11);
        }
    }

    /* access modifiers changed from: protected */
    public void j(OutputStream outputStream) throws IOException {
        Enumeration elements = this.f99177a.elements();
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        while (true) {
            if (elements.hasMoreElements()) {
                c cVar = (c) elements.nextElement();
                dataOutputStream.write(cVar.f());
                dataOutputStream.writeUTF(cVar.a());
                dataOutputStream.writeLong(cVar.c().getTime());
                Certificate[] b10 = cVar.b();
                if (b10 == null) {
                    dataOutputStream.writeInt(0);
                } else {
                    dataOutputStream.writeInt(b10.length);
                    for (int i10 = 0; i10 != b10.length; i10++) {
                        f(b10[i10], dataOutputStream);
                    }
                }
                int f10 = cVar.f();
                if (f10 == 1) {
                    f((Certificate) cVar.d(), dataOutputStream);
                } else if (f10 == 2) {
                    g((Key) cVar.d(), dataOutputStream);
                } else if (f10 == 3 || f10 == 4) {
                    byte[] bArr = (byte[]) cVar.d();
                    dataOutputStream.writeInt(bArr.length);
                    dataOutputStream.write(bArr);
                } else {
                    throw new IOException("Unknown object type in store.");
                }
            } else {
                dataOutputStream.write(0);
                return;
            }
        }
    }
}
