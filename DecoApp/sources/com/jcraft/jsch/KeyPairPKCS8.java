package com.jcraft.jsch;

import com.jcraft.jsch.KeyPair;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.math.BigInteger;
import jcifs.internal.smb1.c;

public class KeyPairPKCS8 extends KeyPair {
    private static final byte[] aes128cbc = {96, -122, 72, 1, 101, 3, 4, 1, 2};
    private static final byte[] aes192cbc = {96, -122, 72, 1, 101, 3, 4, 1, BinaryMemcacheOpcodes.DECREMENTQ};
    private static final byte[] aes256cbc = {96, -122, 72, 1, 101, 3, 4, 1, c.f91085d1};
    private static final byte[] begin = Util.str2byte("-----BEGIN DSA PRIVATE KEY-----");
    private static final byte[] dsaEncryption = {c.f91085d1, -122, 72, -50, 56, 4, 1};
    private static final byte[] end = Util.str2byte("-----END DSA PRIVATE KEY-----");
    private static final byte[] pbeWithMD5AndDESCBC = {c.f91085d1, -122, 72, -122, -9, 13, 1, 5, 3};
    private static final byte[] pbes2 = {c.f91085d1, -122, 72, -122, -9, 13, 1, 5, 13};
    private static final byte[] pbkdf2 = {c.f91085d1, -122, 72, -122, -9, 13, 1, 5, 12};
    private static final byte[] rsaEncryption = {c.f91085d1, -122, 72, -122, -9, 13, 1, 1, 1};
    private KeyPair kpair = null;

    public KeyPairPKCS8(JSch jSch) {
        super(jSch);
    }

    public boolean decrypt(byte[] bArr) {
        byte[] bArr2;
        if (!isEncrypted()) {
            return true;
        }
        if (bArr == null) {
            return !isEncrypted();
        }
        try {
            KeyPair.ASN1[] contents = new KeyPair.ASN1(this, this.data).getContents();
            byte[] content = contents[1].getContent();
            KeyPair.ASN1[] contents2 = contents[0].getContents();
            byte[] content2 = contents2[0].getContent();
            KeyPair.ASN1 asn1 = contents2[1];
            if (Util.array_equals(content2, pbes2)) {
                KeyPair.ASN1[] contents3 = asn1.getContents();
                KeyPair.ASN1 asn12 = contents3[0];
                KeyPair.ASN1 asn13 = contents3[1];
                KeyPair.ASN1[] contents4 = asn12.getContents();
                contents4[0].getContent();
                KeyPair.ASN1[] contents5 = contents4[1].getContents();
                byte[] content3 = contents5[0].getContent();
                int parseInt = Integer.parseInt(new BigInteger(contents5[1].getContent()).toString());
                KeyPair.ASN1[] contents6 = asn13.getContents();
                byte[] content4 = contents6[0].getContent();
                byte[] content5 = contents6[1].getContent();
                Cipher cipher = getCipher(content4);
                if (cipher == null) {
                    return false;
                }
                try {
                    bArr2 = ((PBKDF) Class.forName(JSch.getConfig("pbkdf")).newInstance()).getKey(bArr, content3, parseInt, cipher.getBlockSize());
                } catch (Exception unused) {
                    bArr2 = null;
                }
                if (bArr2 == null) {
                    return false;
                }
                cipher.init(1, bArr2, content5);
                Util.bzero(bArr2);
                byte[] bArr3 = new byte[content.length];
                cipher.update(content, 0, content.length, bArr3, 0);
                if (parse(bArr3)) {
                    this.encrypted = false;
                    return true;
                }
            } else {
                Util.array_equals(content2, pbeWithMD5AndDESCBC);
            }
        } catch (KeyPair.ASN1Exception | Exception unused2) {
        }
        return false;
    }

    public byte[] forSSHAgent() throws JSchException {
        return this.kpair.forSSHAgent();
    }

    /* access modifiers changed from: package-private */
    public void generate(int i10) throws JSchException {
    }

    /* access modifiers changed from: package-private */
    public byte[] getBegin() {
        return begin;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.jcraft.jsch.Cipher getCipher(byte[] r6) {
        /*
            r5 = this;
            r0 = 0
            byte[] r1 = aes128cbc     // Catch:{ Exception -> 0x0033 }
            boolean r1 = com.jcraft.jsch.Util.array_equals(r6, r1)     // Catch:{ Exception -> 0x0033 }
            if (r1 == 0) goto L_0x000c
            java.lang.String r1 = "aes128-cbc"
            goto L_0x0023
        L_0x000c:
            byte[] r1 = aes192cbc     // Catch:{ Exception -> 0x0033 }
            boolean r1 = com.jcraft.jsch.Util.array_equals(r6, r1)     // Catch:{ Exception -> 0x0033 }
            if (r1 == 0) goto L_0x0017
            java.lang.String r1 = "aes192-cbc"
            goto L_0x0023
        L_0x0017:
            byte[] r1 = aes256cbc     // Catch:{ Exception -> 0x0033 }
            boolean r1 = com.jcraft.jsch.Util.array_equals(r6, r1)     // Catch:{ Exception -> 0x0033 }
            if (r1 == 0) goto L_0x0022
            java.lang.String r1 = "aes256-cbc"
            goto L_0x0023
        L_0x0022:
            r1 = r0
        L_0x0023:
            java.lang.String r2 = com.jcraft.jsch.JSch.getConfig(r1)     // Catch:{ Exception -> 0x0034 }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ Exception -> 0x0034 }
            java.lang.Object r2 = r2.newInstance()     // Catch:{ Exception -> 0x0034 }
            com.jcraft.jsch.Cipher r2 = (com.jcraft.jsch.Cipher) r2     // Catch:{ Exception -> 0x0034 }
            r0 = r2
            goto L_0x0085
        L_0x0033:
            r1 = r0
        L_0x0034:
            com.jcraft.jsch.Logger r2 = com.jcraft.jsch.JSch.getLogger()
            r3 = 4
            boolean r2 = r2.isEnabled(r3)
            if (r2 == 0) goto L_0x0085
            if (r1 != 0) goto L_0x0057
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "unknown oid: "
            r1.append(r2)
            java.lang.String r6 = com.jcraft.jsch.Util.toHex(r6)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            goto L_0x006d
        L_0x0057:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r2 = "function "
            r6.append(r2)
            r6.append(r1)
            java.lang.String r1 = " is not supported"
            r6.append(r1)
            java.lang.String r6 = r6.toString()
        L_0x006d:
            com.jcraft.jsch.Logger r1 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "PKCS8: "
            r2.append(r4)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r1.log(r3, r6)
        L_0x0085:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPairPKCS8.getCipher(byte[]):com.jcraft.jsch.Cipher");
    }

    /* access modifiers changed from: package-private */
    public byte[] getEnd() {
        return end;
    }

    public int getKeySize() {
        return this.kpair.getKeySize();
    }

    public int getKeyType() {
        return this.kpair.getKeyType();
    }

    /* access modifiers changed from: package-private */
    public byte[] getKeyTypeName() {
        return this.kpair.getKeyTypeName();
    }

    /* access modifiers changed from: package-private */
    public byte[] getPrivateKey() {
        return null;
    }

    public byte[] getPublicKeyBlob() {
        return this.kpair.getPublicKeyBlob();
    }

    public byte[] getSignature(byte[] bArr) {
        return this.kpair.getSignature(bArr);
    }

    public Signature getVerifier() {
        return this.kpair.getVerifier();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0052, code lost:
        if (r1.parse(r13) != false) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00e4, code lost:
        if (r1.parse(r13) != false) goto L_0x0054;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean parse(byte[] r13) {
        /*
            r12 = this;
            r0 = 0
            java.util.Vector r1 = new java.util.Vector     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r1.<init>()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.KeyPair$ASN1 r2 = new com.jcraft.jsch.KeyPair$ASN1     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r2.<init>(r12, r13)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.KeyPair$ASN1[] r13 = r2.getContents()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r2 = 1
            r3 = r13[r2]     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r4 = 2
            r13 = r13[r4]     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.KeyPair$ASN1[] r3 = r3.getContents()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r5 = r3[r0]     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            byte[] r5 = r5.getContent()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r3 = r3[r2]     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.KeyPair$ASN1[] r3 = r3.getContents()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            int r6 = r3.length     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            if (r6 <= 0) goto L_0x0038
            r6 = r0
        L_0x0029:
            int r7 = r3.length     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            if (r6 >= r7) goto L_0x0038
            r7 = r3[r6]     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            byte[] r7 = r7.getContent()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r1.addElement(r7)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            int r6 = r6 + 1
            goto L_0x0029
        L_0x0038:
            byte[] r13 = r13.getContent()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            byte[] r3 = rsaEncryption     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            boolean r3 = com.jcraft.jsch.Util.array_equals(r5, r3)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            if (r3 == 0) goto L_0x0058
            com.jcraft.jsch.KeyPairRSA r1 = new com.jcraft.jsch.KeyPairRSA     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.JSch r3 = r12.jsch     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r1.<init>(r3)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r1.copy(r12)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            boolean r13 = r1.parse(r13)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            if (r13 == 0) goto L_0x00e8
        L_0x0054:
            r12.kpair = r1     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            goto L_0x00e8
        L_0x0058:
            byte[] r3 = dsaEncryption     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            boolean r3 = com.jcraft.jsch.Util.array_equals(r5, r3)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            if (r3 == 0) goto L_0x00e8
            com.jcraft.jsch.KeyPair$ASN1 r3 = new com.jcraft.jsch.KeyPair$ASN1     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r3.<init>(r12, r13)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            int r13 = r1.size()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            if (r13 != 0) goto L_0x008f
            com.jcraft.jsch.KeyPair$ASN1[] r13 = r3.getContents()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r3 = r13[r2]     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            byte[] r3 = r3.getContent()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r13 = r13[r0]     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.KeyPair$ASN1[] r13 = r13.getContents()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r5 = r0
        L_0x007c:
            int r6 = r13.length     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            if (r5 >= r6) goto L_0x008b
            r6 = r13[r5]     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            byte[] r6 = r6.getContent()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r1.addElement(r6)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            int r5 = r5 + 1
            goto L_0x007c
        L_0x008b:
            r1.addElement(r3)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            goto L_0x0096
        L_0x008f:
            byte[] r13 = r3.getContent()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r1.addElement(r13)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
        L_0x0096:
            java.lang.Object r13 = r1.elementAt(r0)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r7 = r13
            byte[] r7 = (byte[]) r7     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            java.lang.Object r13 = r1.elementAt(r2)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r8 = r13
            byte[] r8 = (byte[]) r8     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            java.lang.Object r13 = r1.elementAt(r4)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r9 = r13
            byte[] r9 = (byte[]) r9     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r13 = 3
            java.lang.Object r13 = r1.elementAt(r13)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r11 = r13
            byte[] r11 = (byte[]) r11     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            java.math.BigInteger r13 = new java.math.BigInteger     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r13.<init>(r9)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            java.math.BigInteger r1 = new java.math.BigInteger     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r1.<init>(r11)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            java.math.BigInteger r3 = new java.math.BigInteger     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r3.<init>(r7)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            java.math.BigInteger r13 = r13.modPow(r1, r3)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            byte[] r10 = r13.toByteArray()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.KeyPairDSA r13 = new com.jcraft.jsch.KeyPairDSA     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.JSch r6 = r12.jsch     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            byte[] r13 = r13.getPrivateKey()     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.KeyPairDSA r1 = new com.jcraft.jsch.KeyPairDSA     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            com.jcraft.jsch.JSch r3 = r12.jsch     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r1.<init>(r3)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            r1.copy(r12)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            boolean r13 = r1.parse(r13)     // Catch:{ ASN1Exception | Exception -> 0x00ed }
            if (r13 == 0) goto L_0x00e8
            goto L_0x0054
        L_0x00e8:
            com.jcraft.jsch.KeyPair r13 = r12.kpair
            if (r13 == 0) goto L_0x00ed
            r0 = r2
        L_0x00ed:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPairPKCS8.parse(byte[]):boolean");
    }
}
