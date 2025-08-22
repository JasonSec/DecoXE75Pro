package com.jcraft.jsch;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheResponse;
import jcifs.internal.smb1.c;

public class KeyPairECDSA extends KeyPair {
    private static final byte[] begin = Util.str2byte("-----BEGIN EC PRIVATE KEY-----");
    private static final byte[] end = Util.str2byte("-----END EC PRIVATE KEY-----");
    private static String[] names = {"nistp256", "nistp384", "nistp521"};
    private static byte[][] oids = {new byte[]{6, 8, c.f91085d1, -122, 72, -50, HttpConstants.EQUALS, 3, 1, 7}, new byte[]{6, 5, c.f91086e1, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 4, 0, 34}, new byte[]{6, 5, c.f91086e1, DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE, 4, 0, 35}};
    private int key_size;
    private byte[] name;
    private byte[] prv_array;
    private byte[] r_array;
    private byte[] s_array;

    public KeyPairECDSA(JSch jSch) {
        this(jSch, (byte[]) null, (byte[]) null, (byte[]) null, (byte[]) null);
    }

    public KeyPairECDSA(JSch jSch, byte[] bArr) {
        this(jSch, (byte[]) null, (byte[]) null, (byte[]) null, (byte[]) null);
        if (bArr != null) {
            byte[] bArr2 = new byte[8];
            System.arraycopy(bArr, 11, bArr2, 0, 8);
            if (Util.array_equals(bArr2, Util.str2byte("nistp384"))) {
                this.key_size = 384;
                this.name = bArr2;
            }
            if (Util.array_equals(bArr2, Util.str2byte("nistp521"))) {
                this.key_size = 521;
                this.name = bArr2;
            }
        }
    }

    public KeyPairECDSA(JSch jSch, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(jSch);
        this.name = Util.str2byte(names[0]);
        int i10 = 256;
        this.key_size = 256;
        if (bArr != null) {
            this.name = bArr;
        }
        this.r_array = bArr2;
        this.s_array = bArr3;
        this.prv_array = bArr4;
        if (bArr4 != null) {
            if (bArr4.length >= 64) {
                i10 = 521;
            } else if (bArr4.length >= 48) {
                i10 = 384;
            }
            this.key_size = i10;
        }
    }

    static byte[][] fromPoint(byte[] bArr) {
        int i10 = 0;
        while (bArr[i10] != 4) {
            i10++;
        }
        int i11 = i10 + 1;
        int length = (bArr.length - i11) / 2;
        byte[] bArr2 = new byte[length];
        int length2 = (bArr.length - i11) / 2;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr, i11, bArr2, 0, length);
        System.arraycopy(bArr, i11 + length, bArr3, 0, length2);
        return new byte[][]{bArr2, bArr3};
    }

    static KeyPair fromSSHAgent(JSch jSch, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(5, "invalid key format");
        byte[] bArr = bytes[1];
        byte[][] fromPoint = fromPoint(bytes[2]);
        KeyPairECDSA keyPairECDSA = new KeyPairECDSA(jSch, bArr, fromPoint[0], fromPoint[1], bytes[3]);
        keyPairECDSA.publicKeyComment = new String(bytes[4]);
        keyPairECDSA.vendor = 0;
        return keyPairECDSA;
    }

    static byte[] toPoint(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[(bArr.length + 1 + bArr2.length)];
        bArr3[0] = 4;
        System.arraycopy(bArr, 0, bArr3, 1, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length + 1, bArr2.length);
        return bArr3;
    }

    public void dispose() {
        super.dispose();
        Util.bzero(this.prv_array);
    }

    public byte[] forSSHAgent() throws JSchException {
        if (!isEncrypted()) {
            Buffer buffer = new Buffer();
            buffer.putString(Util.str2byte("ecdsa-sha2-" + new String(this.name)));
            buffer.putString(this.name);
            buffer.putString(toPoint(this.r_array, this.s_array));
            buffer.putString(this.prv_array);
            buffer.putString(Util.str2byte(this.publicKeyComment));
            int length = buffer.getLength();
            byte[] bArr = new byte[length];
            buffer.getByte(bArr, 0, length);
            return bArr;
        }
        throw new JSchException("key is encrypted.");
    }

    /* access modifiers changed from: package-private */
    public void generate(int i10) throws JSchException {
        this.key_size = i10;
        try {
            KeyPairGenECDSA keyPairGenECDSA = (KeyPairGenECDSA) Class.forName(JSch.getConfig("keypairgen.ecdsa")).newInstance();
            keyPairGenECDSA.init(i10);
            this.prv_array = keyPairGenECDSA.getD();
            this.r_array = keyPairGenECDSA.getR();
            this.s_array = keyPairGenECDSA.getS();
            String[] strArr = names;
            byte[] bArr = this.prv_array;
            this.name = Util.str2byte(strArr[bArr.length >= 64 ? 2 : bArr.length >= 48 ? (char) 1 : 0]);
        } catch (Exception e10) {
            throw new JSchException(e10.toString(), e10);
        }
    }

    /* access modifiers changed from: package-private */
    public byte[] getBegin() {
        return begin;
    }

    /* access modifiers changed from: package-private */
    public byte[] getEnd() {
        return end;
    }

    public int getKeySize() {
        return this.key_size;
    }

    public int getKeyType() {
        return 3;
    }

    /* access modifiers changed from: package-private */
    public byte[] getKeyTypeName() {
        return Util.str2byte("ecdsa-sha2-" + new String(this.name));
    }

    /* access modifiers changed from: package-private */
    public byte[] getPrivateKey() {
        byte[] bArr = {1};
        byte[][] bArr2 = oids;
        byte[] bArr3 = this.r_array;
        byte[] bArr4 = bArr2[bArr3.length >= 64 ? 2 : bArr3.length >= 48 ? (char) 1 : 0];
        byte[] point = toPoint(bArr3, this.s_array);
        int i10 = ((point.length + 1) & 128) == 0 ? 3 : 4;
        int length = point.length + i10;
        byte[] bArr5 = new byte[length];
        System.arraycopy(point, 0, bArr5, i10, point.length);
        bArr5[0] = 3;
        if (i10 == 3) {
            bArr5[1] = (byte) (point.length + 1);
        } else {
            bArr5[1] = DefaultBinaryMemcacheResponse.RESPONSE_MAGIC_BYTE;
            bArr5[2] = (byte) (point.length + 1);
        }
        int countLength = countLength(1) + 1 + 1 + 1 + countLength(this.prv_array.length) + this.prv_array.length + 1 + countLength(bArr4.length) + bArr4.length + 1 + countLength(length) + length;
        byte[] bArr6 = new byte[(countLength(countLength) + 1 + countLength)];
        writeDATA(bArr6, c.f91099r1, writeDATA(bArr6, c.f91097p1, writeOCTETSTRING(bArr6, writeINTEGER(bArr6, writeSEQUENCE(bArr6, 0, countLength), bArr), this.prv_array), bArr4), bArr5);
        return bArr6;
    }

    public byte[] getPublicKeyBlob() {
        byte[] publicKeyBlob = super.getPublicKeyBlob();
        if (publicKeyBlob != null) {
            return publicKeyBlob;
        }
        if (this.r_array == null) {
            return null;
        }
        byte[] bArr = this.r_array;
        byte[] bArr2 = new byte[(bArr.length + 1 + this.s_array.length)];
        byte[][] bArr3 = {Util.str2byte("ecdsa-sha2-" + new String(this.name)), this.name, bArr2};
        bArr2[0] = 4;
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        byte[] bArr4 = this.s_array;
        System.arraycopy(bArr4, 0, bArr3[2], this.r_array.length + 1, bArr4.length);
        return Buffer.fromBytes(bArr3).buffer;
    }

    public byte[] getSignature(byte[] bArr) {
        try {
            SignatureECDSA signatureECDSA = (SignatureECDSA) Class.forName(JSch.getConfig("ecdsa-sha2-" + new String(this.name))).newInstance();
            signatureECDSA.init();
            signatureECDSA.setPrvKey(this.prv_array);
            signatureECDSA.update(bArr);
            byte[] sign = signatureECDSA.sign();
            return Buffer.fromBytes(new byte[][]{Util.str2byte("ecdsa-sha2-" + new String(this.name)), sign}).buffer;
        } catch (Exception unused) {
            return null;
        }
    }

    public Signature getVerifier() {
        try {
            SignatureECDSA signatureECDSA = (SignatureECDSA) Class.forName(JSch.getConfig("ecdsa-sha2-" + new String(this.name))).newInstance();
            signatureECDSA.init();
            if (this.r_array == null && this.s_array == null && getPublicKeyBlob() != null) {
                Buffer buffer = new Buffer(getPublicKeyBlob());
                buffer.getString();
                buffer.getString();
                byte[][] fromPoint = fromPoint(buffer.getString());
                this.r_array = fromPoint[0];
                this.s_array = fromPoint[1];
            }
            signatureECDSA.setPubKey(this.r_array, this.s_array);
            return signatureECDSA;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v34, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v25, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v26, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v35, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v36, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v38, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v28, resolved type: byte} */
    /* JADX WARNING: type inference failed for: r6v7, types: [int] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean parse(byte[] r10) {
        /*
            r9 = this;
            r0 = 0
            int r1 = r9.vendor     // Catch:{ Exception -> 0x0107 }
            r2 = 1
            if (r1 != r2) goto L_0x0007
            return r0
        L_0x0007:
            r3 = 2
            if (r1 != r3) goto L_0x000b
            return r0
        L_0x000b:
            byte r1 = r10[r0]     // Catch:{ Exception -> 0x0107 }
            r4 = 48
            if (r1 == r4) goto L_0x0012
            return r0
        L_0x0012:
            byte r1 = r10[r2]     // Catch:{ Exception -> 0x0107 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            r5 = r1 & 128(0x80, float:1.794E-43)
            if (r5 == 0) goto L_0x0028
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r5 = r3
        L_0x001d:
            int r6 = r1 + -1
            if (r1 <= 0) goto L_0x0029
            int r1 = r5 + 1
            byte r5 = r10[r5]     // Catch:{ Exception -> 0x0107 }
            r5 = r1
            r1 = r6
            goto L_0x001d
        L_0x0028:
            r5 = r3
        L_0x0029:
            byte r1 = r10[r5]     // Catch:{ Exception -> 0x0107 }
            if (r1 == r3) goto L_0x002e
            return r0
        L_0x002e:
            int r5 = r5 + r2
            int r1 = r5 + 1
            byte r3 = r10[r5]     // Catch:{ Exception -> 0x0107 }
            r3 = r3 & 255(0xff, float:3.57E-43)
            r5 = r3 & 128(0x80, float:1.794E-43)
            if (r5 == 0) goto L_0x004f
            r3 = r3 & 127(0x7f, float:1.78E-43)
            r5 = r0
        L_0x003c:
            int r6 = r3 + -1
            if (r3 <= 0) goto L_0x004e
            int r3 = r5 << 8
            int r5 = r1 + 1
            byte r1 = r10[r1]     // Catch:{ Exception -> 0x0107 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r3
            r3 = r6
            r8 = r5
            r5 = r1
            r1 = r8
            goto L_0x003c
        L_0x004e:
            r3 = r5
        L_0x004f:
            int r1 = r1 + r3
            int r1 = r1 + r2
            int r3 = r1 + 1
            byte r1 = r10[r1]     // Catch:{ Exception -> 0x0107 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            r5 = r1 & 128(0x80, float:1.794E-43)
            if (r5 == 0) goto L_0x0072
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r5 = r3
            r3 = r0
        L_0x005f:
            int r6 = r1 + -1
            if (r1 <= 0) goto L_0x0070
            int r1 = r3 << 8
            int r3 = r5 + 1
            byte r5 = r10[r5]     // Catch:{ Exception -> 0x0107 }
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r5
            r5 = r3
            r3 = r1
            r1 = r6
            goto L_0x005f
        L_0x0070:
            r1 = r3
            r3 = r5
        L_0x0072:
            byte[] r5 = new byte[r1]     // Catch:{ Exception -> 0x0107 }
            r9.prv_array = r5     // Catch:{ Exception -> 0x0107 }
            java.lang.System.arraycopy(r10, r3, r5, r0, r1)     // Catch:{ Exception -> 0x0107 }
            int r3 = r3 + r1
            int r3 = r3 + r2
            int r1 = r3 + 1
            byte r3 = r10[r3]     // Catch:{ Exception -> 0x0107 }
            r3 = r3 & 255(0xff, float:3.57E-43)
            r5 = r3 & 128(0x80, float:1.794E-43)
            if (r5 == 0) goto L_0x009b
            r3 = r3 & 127(0x7f, float:1.78E-43)
            r5 = r0
        L_0x0088:
            int r6 = r3 + -1
            if (r3 <= 0) goto L_0x009a
            int r3 = r5 << 8
            int r5 = r1 + 1
            byte r1 = r10[r1]     // Catch:{ Exception -> 0x0107 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r3
            r3 = r6
            r8 = r5
            r5 = r1
            r1 = r8
            goto L_0x0088
        L_0x009a:
            r3 = r5
        L_0x009b:
            byte[] r5 = new byte[r3]     // Catch:{ Exception -> 0x0107 }
            java.lang.System.arraycopy(r10, r1, r5, r0, r3)     // Catch:{ Exception -> 0x0107 }
            int r1 = r1 + r3
            r3 = r0
        L_0x00a2:
            byte[][] r6 = oids     // Catch:{ Exception -> 0x0107 }
            int r7 = r6.length     // Catch:{ Exception -> 0x0107 }
            if (r3 >= r7) goto L_0x00bd
            r6 = r6[r3]     // Catch:{ Exception -> 0x0107 }
            boolean r6 = com.jcraft.jsch.Util.array_equals(r6, r5)     // Catch:{ Exception -> 0x0107 }
            if (r6 == 0) goto L_0x00ba
            java.lang.String[] r5 = names     // Catch:{ Exception -> 0x0107 }
            r3 = r5[r3]     // Catch:{ Exception -> 0x0107 }
            byte[] r3 = com.jcraft.jsch.Util.str2byte(r3)     // Catch:{ Exception -> 0x0107 }
            r9.name = r3     // Catch:{ Exception -> 0x0107 }
            goto L_0x00bd
        L_0x00ba:
            int r3 = r3 + 1
            goto L_0x00a2
        L_0x00bd:
            int r1 = r1 + r2
            int r3 = r1 + 1
            byte r1 = r10[r1]     // Catch:{ Exception -> 0x0107 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            r5 = r1 & 128(0x80, float:1.794E-43)
            if (r5 == 0) goto L_0x00df
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r5 = r3
            r3 = r0
        L_0x00cc:
            int r6 = r1 + -1
            if (r1 <= 0) goto L_0x00dd
            int r1 = r3 << 8
            int r3 = r5 + 1
            byte r5 = r10[r5]     // Catch:{ Exception -> 0x0107 }
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r5
            r5 = r3
            r3 = r1
            r1 = r6
            goto L_0x00cc
        L_0x00dd:
            r1 = r3
            r3 = r5
        L_0x00df:
            byte[] r5 = new byte[r1]     // Catch:{ Exception -> 0x0107 }
            java.lang.System.arraycopy(r10, r3, r5, r0, r1)     // Catch:{ Exception -> 0x0107 }
            byte[][] r10 = fromPoint(r5)     // Catch:{ Exception -> 0x0107 }
            r1 = r10[r0]     // Catch:{ Exception -> 0x0107 }
            r9.r_array = r1     // Catch:{ Exception -> 0x0107 }
            r10 = r10[r2]     // Catch:{ Exception -> 0x0107 }
            r9.s_array = r10     // Catch:{ Exception -> 0x0107 }
            byte[] r10 = r9.prv_array     // Catch:{ Exception -> 0x0107 }
            if (r10 == 0) goto L_0x0106
            int r1 = r10.length     // Catch:{ Exception -> 0x0107 }
            r3 = 64
            if (r1 < r3) goto L_0x00fc
            r10 = 521(0x209, float:7.3E-43)
            goto L_0x0104
        L_0x00fc:
            int r10 = r10.length     // Catch:{ Exception -> 0x0107 }
            if (r10 < r4) goto L_0x0102
            r10 = 384(0x180, float:5.38E-43)
            goto L_0x0104
        L_0x0102:
            r10 = 256(0x100, float:3.59E-43)
        L_0x0104:
            r9.key_size = r10     // Catch:{ Exception -> 0x0107 }
        L_0x0106:
            return r2
        L_0x0107:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPairECDSA.parse(byte[]):boolean");
    }
}
