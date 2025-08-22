package com.jcraft.jsch;

import java.math.BigInteger;

public class KeyPairRSA extends KeyPair {
    private static final byte[] begin = Util.str2byte("-----BEGIN RSA PRIVATE KEY-----");
    private static final byte[] end = Util.str2byte("-----END RSA PRIVATE KEY-----");
    private static final byte[] sshrsa = Util.str2byte("ssh-rsa");
    private byte[] c_array;
    private byte[] ep_array;
    private byte[] eq_array;
    private int key_size;
    private byte[] n_array;
    private byte[] p_array;
    private byte[] prv_array;
    private byte[] pub_array;
    private byte[] q_array;

    public KeyPairRSA(JSch jSch) {
        this(jSch, (byte[]) null, (byte[]) null, (byte[]) null);
    }

    public KeyPairRSA(JSch jSch, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(jSch);
        this.key_size = 1024;
        this.n_array = bArr;
        this.pub_array = bArr2;
        this.prv_array = bArr3;
        if (bArr != null) {
            this.key_size = new BigInteger(bArr).bitLength();
        }
    }

    static KeyPair fromSSHAgent(JSch jSch, Buffer buffer) throws JSchException {
        byte[][] bytes = buffer.getBytes(8, "invalid key format");
        KeyPairRSA keyPairRSA = new KeyPairRSA(jSch, bytes[1], bytes[2], bytes[3]);
        keyPairRSA.c_array = bytes[4];
        keyPairRSA.p_array = bytes[5];
        keyPairRSA.q_array = bytes[6];
        keyPairRSA.publicKeyComment = new String(bytes[7]);
        keyPairRSA.vendor = 0;
        return keyPairRSA;
    }

    private byte[] getCArray() {
        if (this.c_array == null) {
            this.c_array = new BigInteger(this.q_array).modInverse(new BigInteger(this.p_array)).toByteArray();
        }
        return this.c_array;
    }

    private byte[] getEPArray() {
        if (this.ep_array == null) {
            this.ep_array = new BigInteger(this.prv_array).mod(new BigInteger(this.p_array).subtract(BigInteger.ONE)).toByteArray();
        }
        return this.ep_array;
    }

    private byte[] getEQArray() {
        if (this.eq_array == null) {
            this.eq_array = new BigInteger(this.prv_array).mod(new BigInteger(this.q_array).subtract(BigInteger.ONE)).toByteArray();
        }
        return this.eq_array;
    }

    public void dispose() {
        super.dispose();
        Util.bzero(this.prv_array);
    }

    public byte[] forSSHAgent() throws JSchException {
        if (!isEncrypted()) {
            Buffer buffer = new Buffer();
            buffer.putString(sshrsa);
            buffer.putString(this.n_array);
            buffer.putString(this.pub_array);
            buffer.putString(this.prv_array);
            buffer.putString(getCArray());
            buffer.putString(this.p_array);
            buffer.putString(this.q_array);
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
            KeyPairGenRSA keyPairGenRSA = (KeyPairGenRSA) Class.forName(JSch.getConfig("keypairgen.rsa")).newInstance();
            keyPairGenRSA.init(i10);
            this.pub_array = keyPairGenRSA.getE();
            this.prv_array = keyPairGenRSA.getD();
            this.n_array = keyPairGenRSA.getN();
            this.p_array = keyPairGenRSA.getP();
            this.q_array = keyPairGenRSA.getQ();
            this.ep_array = keyPairGenRSA.getEP();
            this.eq_array = keyPairGenRSA.getEQ();
            this.c_array = keyPairGenRSA.getC();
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
        return 2;
    }

    /* access modifiers changed from: package-private */
    public byte[] getKeyTypeName() {
        return sshrsa;
    }

    /* access modifiers changed from: package-private */
    public byte[] getPrivateKey() {
        int countLength = countLength(1) + 1 + 1 + 1 + countLength(this.n_array.length) + this.n_array.length + 1 + countLength(this.pub_array.length) + this.pub_array.length + 1 + countLength(this.prv_array.length) + this.prv_array.length + 1 + countLength(this.p_array.length) + this.p_array.length + 1 + countLength(this.q_array.length) + this.q_array.length + 1 + countLength(this.ep_array.length) + this.ep_array.length + 1 + countLength(this.eq_array.length) + this.eq_array.length + 1 + countLength(this.c_array.length) + this.c_array.length;
        byte[] bArr = new byte[(countLength(countLength) + 1 + countLength)];
        writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeINTEGER(bArr, writeSEQUENCE(bArr, 0, countLength), new byte[1]), this.n_array), this.pub_array), this.prv_array), this.p_array), this.q_array), this.ep_array), this.eq_array), this.c_array);
        return bArr;
    }

    public byte[] getPublicKeyBlob() {
        byte[] publicKeyBlob = super.getPublicKeyBlob();
        if (publicKeyBlob != null) {
            return publicKeyBlob;
        }
        byte[] bArr = this.pub_array;
        if (bArr == null) {
            return null;
        }
        return Buffer.fromBytes(new byte[][]{sshrsa, bArr, this.n_array}).buffer;
    }

    public byte[] getSignature(byte[] bArr) {
        try {
            SignatureRSA signatureRSA = (SignatureRSA) Class.forName(JSch.getConfig("signature.rsa")).newInstance();
            signatureRSA.init();
            signatureRSA.setPrvKey(this.prv_array, this.n_array);
            signatureRSA.update(bArr);
            return Buffer.fromBytes(new byte[][]{sshrsa, signatureRSA.sign()}).buffer;
        } catch (Exception unused) {
            return null;
        }
    }

    public Signature getVerifier() {
        try {
            SignatureRSA signatureRSA = (SignatureRSA) Class.forName(JSch.getConfig("signature.rsa")).newInstance();
            signatureRSA.init();
            if (this.pub_array == null && this.n_array == null && getPublicKeyBlob() != null) {
                Buffer buffer = new Buffer(getPublicKeyBlob());
                buffer.getString();
                this.pub_array = buffer.getString();
                this.n_array = buffer.getString();
            }
            signatureRSA.setPubKey(this.pub_array, this.n_array);
            return signatureRSA;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v72, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v56, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v57, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v73, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v74, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v76, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v59, resolved type: byte} */
    /* JADX WARNING: type inference failed for: r5v9, types: [int] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean parse(byte[] r8) {
        /*
            r7 = this;
            r0 = 0
            int r1 = r7.vendor     // Catch:{ Exception -> 0x0215 }
            r2 = 2
            r3 = 1
            if (r1 != r2) goto L_0x0030
            com.jcraft.jsch.Buffer r1 = new com.jcraft.jsch.Buffer     // Catch:{ Exception -> 0x0215 }
            r1.<init>((byte[]) r8)     // Catch:{ Exception -> 0x0215 }
            int r8 = r8.length     // Catch:{ Exception -> 0x0215 }
            r1.skip(r8)     // Catch:{ Exception -> 0x0215 }
            java.lang.String r8 = ""
            r4 = 4
            byte[][] r8 = r1.getBytes(r4, r8)     // Catch:{ JSchException -> 0x002f }
            r1 = r8[r0]     // Catch:{ JSchException -> 0x002f }
            r7.prv_array = r1     // Catch:{ JSchException -> 0x002f }
            r1 = r8[r3]     // Catch:{ JSchException -> 0x002f }
            r7.p_array = r1     // Catch:{ JSchException -> 0x002f }
            r1 = r8[r2]     // Catch:{ JSchException -> 0x002f }
            r7.q_array = r1     // Catch:{ JSchException -> 0x002f }
            r1 = 3
            r8 = r8[r1]     // Catch:{ JSchException -> 0x002f }
            r7.c_array = r8     // Catch:{ JSchException -> 0x002f }
            r7.getEPArray()     // Catch:{ Exception -> 0x0215 }
            r7.getEQArray()     // Catch:{ Exception -> 0x0215 }
            return r3
        L_0x002f:
            return r0
        L_0x0030:
            if (r1 != r3) goto L_0x007a
            byte r1 = r8[r0]     // Catch:{ Exception -> 0x0215 }
            r2 = 48
            if (r1 == r2) goto L_0x0079
            com.jcraft.jsch.Buffer r1 = new com.jcraft.jsch.Buffer     // Catch:{ Exception -> 0x0215 }
            r1.<init>((byte[]) r8)     // Catch:{ Exception -> 0x0215 }
            byte[] r8 = r1.getMPIntBits()     // Catch:{ Exception -> 0x0215 }
            r7.pub_array = r8     // Catch:{ Exception -> 0x0215 }
            byte[] r8 = r1.getMPIntBits()     // Catch:{ Exception -> 0x0215 }
            r7.prv_array = r8     // Catch:{ Exception -> 0x0215 }
            byte[] r8 = r1.getMPIntBits()     // Catch:{ Exception -> 0x0215 }
            r7.n_array = r8     // Catch:{ Exception -> 0x0215 }
            r1.getMPIntBits()     // Catch:{ Exception -> 0x0215 }
            byte[] r8 = r1.getMPIntBits()     // Catch:{ Exception -> 0x0215 }
            r7.p_array = r8     // Catch:{ Exception -> 0x0215 }
            byte[] r8 = r1.getMPIntBits()     // Catch:{ Exception -> 0x0215 }
            r7.q_array = r8     // Catch:{ Exception -> 0x0215 }
            byte[] r8 = r7.n_array     // Catch:{ Exception -> 0x0215 }
            if (r8 == 0) goto L_0x006f
            java.math.BigInteger r8 = new java.math.BigInteger     // Catch:{ Exception -> 0x0215 }
            byte[] r1 = r7.n_array     // Catch:{ Exception -> 0x0215 }
            r8.<init>(r1)     // Catch:{ Exception -> 0x0215 }
            int r8 = r8.bitLength()     // Catch:{ Exception -> 0x0215 }
            r7.key_size = r8     // Catch:{ Exception -> 0x0215 }
        L_0x006f:
            r7.getEPArray()     // Catch:{ Exception -> 0x0215 }
            r7.getEQArray()     // Catch:{ Exception -> 0x0215 }
            r7.getCArray()     // Catch:{ Exception -> 0x0215 }
            return r3
        L_0x0079:
            return r0
        L_0x007a:
            byte r1 = r8[r3]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            r4 = r1 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x0090
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r4 = r2
        L_0x0085:
            int r5 = r1 + -1
            if (r1 <= 0) goto L_0x0091
            int r1 = r4 + 1
            byte r4 = r8[r4]     // Catch:{ Exception -> 0x0215 }
            r4 = r1
            r1 = r5
            goto L_0x0085
        L_0x0090:
            r4 = r2
        L_0x0091:
            byte r1 = r8[r4]     // Catch:{ Exception -> 0x0215 }
            if (r1 == r2) goto L_0x0096
            return r0
        L_0x0096:
            int r4 = r4 + r3
            int r1 = r4 + 1
            byte r2 = r8[r4]     // Catch:{ Exception -> 0x0215 }
            r2 = r2 & 255(0xff, float:3.57E-43)
            r4 = r2 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x00b7
            r2 = r2 & 127(0x7f, float:1.78E-43)
            r4 = r0
        L_0x00a4:
            int r5 = r2 + -1
            if (r2 <= 0) goto L_0x00b6
            int r2 = r4 << 8
            int r4 = r1 + 1
            byte r1 = r8[r1]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r2
            r2 = r5
            r6 = r4
            r4 = r1
            r1 = r6
            goto L_0x00a4
        L_0x00b6:
            r2 = r4
        L_0x00b7:
            int r1 = r1 + r2
            int r1 = r1 + r3
            int r2 = r1 + 1
            byte r1 = r8[r1]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            r4 = r1 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x00da
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r4 = r2
            r2 = r0
        L_0x00c7:
            int r5 = r1 + -1
            if (r1 <= 0) goto L_0x00d8
            int r1 = r2 << 8
            int r2 = r4 + 1
            byte r4 = r8[r4]     // Catch:{ Exception -> 0x0215 }
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r4
            r4 = r2
            r2 = r1
            r1 = r5
            goto L_0x00c7
        L_0x00d8:
            r1 = r2
            r2 = r4
        L_0x00da:
            byte[] r4 = new byte[r1]     // Catch:{ Exception -> 0x0215 }
            r7.n_array = r4     // Catch:{ Exception -> 0x0215 }
            java.lang.System.arraycopy(r8, r2, r4, r0, r1)     // Catch:{ Exception -> 0x0215 }
            int r2 = r2 + r1
            int r2 = r2 + r3
            int r1 = r2 + 1
            byte r2 = r8[r2]     // Catch:{ Exception -> 0x0215 }
            r2 = r2 & 255(0xff, float:3.57E-43)
            r4 = r2 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x0103
            r2 = r2 & 127(0x7f, float:1.78E-43)
            r4 = r0
        L_0x00f0:
            int r5 = r2 + -1
            if (r2 <= 0) goto L_0x0102
            int r2 = r4 << 8
            int r4 = r1 + 1
            byte r1 = r8[r1]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r2
            r2 = r5
            r6 = r4
            r4 = r1
            r1 = r6
            goto L_0x00f0
        L_0x0102:
            r2 = r4
        L_0x0103:
            byte[] r4 = new byte[r2]     // Catch:{ Exception -> 0x0215 }
            r7.pub_array = r4     // Catch:{ Exception -> 0x0215 }
            java.lang.System.arraycopy(r8, r1, r4, r0, r2)     // Catch:{ Exception -> 0x0215 }
            int r1 = r1 + r2
            int r1 = r1 + r3
            int r2 = r1 + 1
            byte r1 = r8[r1]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            r4 = r1 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x012d
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r4 = r2
            r2 = r0
        L_0x011a:
            int r5 = r1 + -1
            if (r1 <= 0) goto L_0x012b
            int r1 = r2 << 8
            int r2 = r4 + 1
            byte r4 = r8[r4]     // Catch:{ Exception -> 0x0215 }
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r4
            r4 = r2
            r2 = r1
            r1 = r5
            goto L_0x011a
        L_0x012b:
            r1 = r2
            r2 = r4
        L_0x012d:
            byte[] r4 = new byte[r1]     // Catch:{ Exception -> 0x0215 }
            r7.prv_array = r4     // Catch:{ Exception -> 0x0215 }
            java.lang.System.arraycopy(r8, r2, r4, r0, r1)     // Catch:{ Exception -> 0x0215 }
            int r2 = r2 + r1
            int r2 = r2 + r3
            int r1 = r2 + 1
            byte r2 = r8[r2]     // Catch:{ Exception -> 0x0215 }
            r2 = r2 & 255(0xff, float:3.57E-43)
            r4 = r2 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x0156
            r2 = r2 & 127(0x7f, float:1.78E-43)
            r4 = r0
        L_0x0143:
            int r5 = r2 + -1
            if (r2 <= 0) goto L_0x0155
            int r2 = r4 << 8
            int r4 = r1 + 1
            byte r1 = r8[r1]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r2
            r2 = r5
            r6 = r4
            r4 = r1
            r1 = r6
            goto L_0x0143
        L_0x0155:
            r2 = r4
        L_0x0156:
            byte[] r4 = new byte[r2]     // Catch:{ Exception -> 0x0215 }
            r7.p_array = r4     // Catch:{ Exception -> 0x0215 }
            java.lang.System.arraycopy(r8, r1, r4, r0, r2)     // Catch:{ Exception -> 0x0215 }
            int r1 = r1 + r2
            int r1 = r1 + r3
            int r2 = r1 + 1
            byte r1 = r8[r1]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            r4 = r1 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x0180
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r4 = r2
            r2 = r0
        L_0x016d:
            int r5 = r1 + -1
            if (r1 <= 0) goto L_0x017e
            int r1 = r2 << 8
            int r2 = r4 + 1
            byte r4 = r8[r4]     // Catch:{ Exception -> 0x0215 }
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r4
            r4 = r2
            r2 = r1
            r1 = r5
            goto L_0x016d
        L_0x017e:
            r1 = r2
            r2 = r4
        L_0x0180:
            byte[] r4 = new byte[r1]     // Catch:{ Exception -> 0x0215 }
            r7.q_array = r4     // Catch:{ Exception -> 0x0215 }
            java.lang.System.arraycopy(r8, r2, r4, r0, r1)     // Catch:{ Exception -> 0x0215 }
            int r2 = r2 + r1
            int r2 = r2 + r3
            int r1 = r2 + 1
            byte r2 = r8[r2]     // Catch:{ Exception -> 0x0215 }
            r2 = r2 & 255(0xff, float:3.57E-43)
            r4 = r2 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x01a9
            r2 = r2 & 127(0x7f, float:1.78E-43)
            r4 = r0
        L_0x0196:
            int r5 = r2 + -1
            if (r2 <= 0) goto L_0x01a8
            int r2 = r4 << 8
            int r4 = r1 + 1
            byte r1 = r8[r1]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r2
            r2 = r5
            r6 = r4
            r4 = r1
            r1 = r6
            goto L_0x0196
        L_0x01a8:
            r2 = r4
        L_0x01a9:
            byte[] r4 = new byte[r2]     // Catch:{ Exception -> 0x0215 }
            r7.ep_array = r4     // Catch:{ Exception -> 0x0215 }
            java.lang.System.arraycopy(r8, r1, r4, r0, r2)     // Catch:{ Exception -> 0x0215 }
            int r1 = r1 + r2
            int r1 = r1 + r3
            int r2 = r1 + 1
            byte r1 = r8[r1]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            r4 = r1 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x01d3
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r4 = r2
            r2 = r0
        L_0x01c0:
            int r5 = r1 + -1
            if (r1 <= 0) goto L_0x01d1
            int r1 = r2 << 8
            int r2 = r4 + 1
            byte r4 = r8[r4]     // Catch:{ Exception -> 0x0215 }
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r4
            r4 = r2
            r2 = r1
            r1 = r5
            goto L_0x01c0
        L_0x01d1:
            r1 = r2
            r2 = r4
        L_0x01d3:
            byte[] r4 = new byte[r1]     // Catch:{ Exception -> 0x0215 }
            r7.eq_array = r4     // Catch:{ Exception -> 0x0215 }
            java.lang.System.arraycopy(r8, r2, r4, r0, r1)     // Catch:{ Exception -> 0x0215 }
            int r2 = r2 + r1
            int r2 = r2 + r3
            int r1 = r2 + 1
            byte r2 = r8[r2]     // Catch:{ Exception -> 0x0215 }
            r2 = r2 & 255(0xff, float:3.57E-43)
            r4 = r2 & 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x01fc
            r2 = r2 & 127(0x7f, float:1.78E-43)
            r4 = r0
        L_0x01e9:
            int r5 = r2 + -1
            if (r2 <= 0) goto L_0x01fb
            int r2 = r4 << 8
            int r4 = r1 + 1
            byte r1 = r8[r1]     // Catch:{ Exception -> 0x0215 }
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r2
            r2 = r5
            r6 = r4
            r4 = r1
            r1 = r6
            goto L_0x01e9
        L_0x01fb:
            r2 = r4
        L_0x01fc:
            byte[] r4 = new byte[r2]     // Catch:{ Exception -> 0x0215 }
            r7.c_array = r4     // Catch:{ Exception -> 0x0215 }
            java.lang.System.arraycopy(r8, r1, r4, r0, r2)     // Catch:{ Exception -> 0x0215 }
            byte[] r8 = r7.n_array     // Catch:{ Exception -> 0x0215 }
            if (r8 == 0) goto L_0x0214
            java.math.BigInteger r8 = new java.math.BigInteger     // Catch:{ Exception -> 0x0215 }
            byte[] r1 = r7.n_array     // Catch:{ Exception -> 0x0215 }
            r8.<init>(r1)     // Catch:{ Exception -> 0x0215 }
            int r8 = r8.bitLength()     // Catch:{ Exception -> 0x0215 }
            r7.key_size = r8     // Catch:{ Exception -> 0x0215 }
        L_0x0214:
            return r3
        L_0x0215:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPairRSA.parse(byte[]):boolean");
    }
}
