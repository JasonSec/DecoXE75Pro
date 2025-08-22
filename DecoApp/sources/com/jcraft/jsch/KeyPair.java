package com.jcraft.jsch;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Hashtable;
import java.util.Vector;

public abstract class KeyPair {
    public static final int DSA = 1;
    public static final int ECDSA = 3;
    public static final int ERROR = 0;
    public static final int RSA = 2;
    public static final int UNKNOWN = 4;
    static final int VENDOR_FSECURE = 1;
    static final int VENDOR_OPENSSH = 0;
    static final int VENDOR_PKCS8 = 3;
    static final int VENDOR_PUTTY = 2;
    private static final byte[] cr = Util.str2byte("\n");
    static byte[][] header = {Util.str2byte("Proc-Type: 4,ENCRYPTED"), Util.str2byte("DEK-Info: DES-EDE3-CBC,")};
    private static final String[] header1 = {"PuTTY-User-Key-File-2: ", "Encryption: ", "Comment: ", "Public-Lines: "};
    private static final String[] header2 = {"Private-Lines: "};
    private static final String[] header3 = {"Private-MAC: "};
    private static byte[] space = Util.str2byte(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    private Cipher cipher;
    protected byte[] data = null;
    protected boolean encrypted = false;
    private HASH hash;
    private byte[] iv = null;
    JSch jsch;
    private byte[] passphrase;
    protected String publicKeyComment = "no comment";
    private byte[] publickeyblob = null;
    private Random random;
    int vendor = 0;

    class ASN1 {
        byte[] buf;
        int length;
        int start;

        ASN1(KeyPair keyPair, byte[] bArr) throws ASN1Exception {
            this(bArr, 0, bArr.length);
        }

        ASN1(byte[] bArr, int i10, int i11) throws ASN1Exception {
            this.buf = bArr;
            this.start = i10;
            this.length = i11;
            if (i10 + i11 > bArr.length) {
                throw new ASN1Exception();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: byte} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: byte} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: byte} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private int getLength(int[] r7) {
            /*
                r6 = this;
                r0 = 0
                r1 = r7[r0]
                byte[] r2 = r6.buf
                int r3 = r1 + 1
                byte r1 = r2[r1]
                r1 = r1 & 255(0xff, float:3.57E-43)
                r2 = r1 & 128(0x80, float:1.794E-43)
                if (r2 == 0) goto L_0x0025
                r1 = r1 & 127(0x7f, float:1.78E-43)
                r2 = r0
            L_0x0012:
                int r4 = r1 + -1
                if (r1 <= 0) goto L_0x0024
                int r1 = r2 << 8
                byte[] r2 = r6.buf
                int r5 = r3 + 1
                byte r2 = r2[r3]
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r2 = r2 + r1
                r1 = r4
                r3 = r5
                goto L_0x0012
            L_0x0024:
                r1 = r2
            L_0x0025:
                r7[r0] = r3
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPair.ASN1.getLength(int[]):int");
        }

        /* access modifiers changed from: package-private */
        public byte[] getContent() {
            int[] iArr = {this.start + 1};
            int length2 = getLength(iArr);
            byte[] bArr = new byte[length2];
            System.arraycopy(this.buf, iArr[0], bArr, 0, length2);
            return bArr;
        }

        /* access modifiers changed from: package-private */
        public ASN1[] getContents() throws ASN1Exception {
            byte[] bArr = this.buf;
            int i10 = this.start;
            byte b10 = bArr[i10];
            int[] iArr = {i10 + 1};
            int length2 = getLength(iArr);
            if (b10 == 5) {
                return new ASN1[0];
            }
            int i11 = iArr[0];
            Vector vector = new Vector();
            while (length2 > 0) {
                int i12 = i11 + 1;
                iArr[0] = i12;
                int length3 = getLength(iArr);
                int i13 = iArr[0];
                int i14 = i13 - i12;
                vector.addElement(new ASN1(this.buf, i12 - 1, i14 + 1 + length3));
                i11 = i13 + length3;
                length2 = ((length2 - 1) - i14) - length3;
            }
            ASN1[] asn1Arr = new ASN1[vector.size()];
            for (int i15 = 0; i15 < vector.size(); i15++) {
                asn1Arr[i15] = (ASN1) vector.elementAt(i15);
            }
            return asn1Arr;
        }

        /* access modifiers changed from: package-private */
        public int getType() {
            return this.buf[this.start] & 255;
        }

        /* access modifiers changed from: package-private */
        public boolean isINTEGER() {
            return getType() == 2;
        }

        /* access modifiers changed from: package-private */
        public boolean isOBJECT() {
            return getType() == 6;
        }

        /* access modifiers changed from: package-private */
        public boolean isOCTETSTRING() {
            return getType() == 4;
        }

        /* access modifiers changed from: package-private */
        public boolean isSEQUENCE() {
            return getType() == 48;
        }
    }

    class ASN1Exception extends Exception {
        ASN1Exception() {
        }
    }

    public KeyPair(JSch jSch) {
        this.jsch = jSch;
    }

    private static byte a2b(byte b10) {
        return (byte) ((48 > b10 || b10 > 57) ? (b10 - 97) + 10 : b10 - 48);
    }

    private static byte b2a(byte b10) {
        return (byte) ((b10 < 0 || b10 > 9) ? (b10 - 10) + 65 : b10 + 48);
    }

    private byte[] decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            byte[] genKey = genKey(bArr2, bArr3);
            this.cipher.init(1, genKey, bArr3);
            Util.bzero(genKey);
            byte[] bArr4 = new byte[bArr.length];
            this.cipher.update(bArr, 0, bArr.length, bArr4, 0);
            return bArr4;
        } catch (Exception unused) {
            return null;
        }
    }

    private byte[] encrypt(byte[] bArr, byte[][] bArr2, byte[] bArr3) {
        if (bArr3 == null) {
            return bArr;
        }
        if (this.cipher == null) {
            this.cipher = genCipher();
        }
        int iVSize = this.cipher.getIVSize();
        byte[] bArr4 = new byte[iVSize];
        bArr2[0] = bArr4;
        if (this.random == null) {
            this.random = genRandom();
        }
        this.random.fill(bArr4, 0, iVSize);
        byte[] genKey = genKey(bArr3, bArr4);
        int iVSize2 = this.cipher.getIVSize();
        int length = ((bArr.length / iVSize2) + 1) * iVSize2;
        byte[] bArr5 = new byte[length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int length2 = iVSize2 - (bArr.length % iVSize2);
        for (int i10 = length - 1; length - length2 <= i10; i10--) {
            bArr5[i10] = (byte) length2;
        }
        try {
            this.cipher.init(0, genKey, bArr4);
            this.cipher.update(bArr5, 0, length, bArr5, 0);
        } catch (Exception unused) {
        }
        Util.bzero(genKey);
        return bArr5;
    }

    private Cipher genCipher() {
        try {
            this.cipher = (Cipher) Class.forName(JSch.getConfig("3des-cbc")).newInstance();
        } catch (Exception unused) {
        }
        return this.cipher;
    }

    private HASH genHash() {
        try {
            HASH hash2 = (HASH) Class.forName(JSch.getConfig("md5")).newInstance();
            this.hash = hash2;
            hash2.init();
        } catch (Exception unused) {
        }
        return this.hash;
    }

    public static KeyPair genKeyPair(JSch jSch, int i10) throws JSchException {
        return genKeyPair(jSch, i10, 1024);
    }

    public static KeyPair genKeyPair(JSch jSch, int i10, int i11) throws JSchException {
        KeyPair keyPairDSA = i10 == 1 ? new KeyPairDSA(jSch) : i10 == 2 ? new KeyPairRSA(jSch) : i10 == 3 ? new KeyPairECDSA(jSch) : null;
        if (keyPairDSA != null) {
            keyPairDSA.generate(i11);
        }
        return keyPairDSA;
    }

    private Random genRandom() {
        if (this.random == null) {
            try {
                this.random = (Random) Class.forName(JSch.getConfig("random")).newInstance();
            } catch (Exception e10) {
                PrintStream printStream = System.err;
                printStream.println("connect: random " + e10);
            }
        }
        return this.random;
    }

    public static KeyPair load(JSch jSch, String str) throws JSchException {
        String str2 = str + ".pub";
        if (!new File(str2).exists()) {
            str2 = null;
        }
        return load(jSch, str, str2);
    }

    public static KeyPair load(JSch jSch, String str, String str2) throws JSchException {
        String str3;
        byte[] bArr;
        try {
            byte[] fromFile = Util.fromFile(str);
            if (str2 == null) {
                str3 = str + ".pub";
            } else {
                str3 = str2;
            }
            try {
                bArr = Util.fromFile(str3);
            } catch (IOException e10) {
                if (str2 == null) {
                    bArr = null;
                } else {
                    throw new JSchException(e10.toString(), e10);
                }
            }
            try {
                return load(jSch, fromFile, bArr);
            } finally {
                Util.bzero(fromFile);
            }
        } catch (IOException e11) {
            throw new JSchException(e11.toString(), e11);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v4, resolved type: com.jcraft.jsch.Cipher} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v23, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v6, resolved type: com.jcraft.jsch.Cipher} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v33, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v9, resolved type: com.jcraft.jsch.Cipher} */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x01de, code lost:
        throw new com.jcraft.jsch.JSchException("invalid privatekey: " + r1);
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:329:0x0510 A[SYNTHETIC, Splitter:B:329:0x0510] */
    /* JADX WARNING: Removed duplicated region for block: B:506:0x06ac  */
    /* JADX WARNING: Removed duplicated region for block: B:509:0x06b4  */
    /* JADX WARNING: Removed duplicated region for block: B:510:0x06ba  */
    /* JADX WARNING: Removed duplicated region for block: B:520:0x06d8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.jcraft.jsch.KeyPair load(com.jcraft.jsch.JSch r20, byte[] r21, byte[] r22) throws com.jcraft.jsch.JSchException {
        /*
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = 8
            byte[] r4 = new byte[r3]
            r5 = 7
            r6 = 4
            r7 = 2
            r8 = 3
            r9 = 1
            r10 = 0
            if (r2 != 0) goto L_0x0096
            if (r1 == 0) goto L_0x0096
            int r11 = r1.length
            r12 = 11
            if (r11 <= r12) goto L_0x0096
            byte r11 = r1[r10]
            if (r11 != 0) goto L_0x0096
            byte r11 = r1[r9]
            if (r11 != 0) goto L_0x0096
            byte r11 = r1[r7]
            if (r11 != 0) goto L_0x0096
            byte r11 = r1[r8]
            if (r11 == r5) goto L_0x002d
            r12 = 19
            if (r11 != r12) goto L_0x0096
        L_0x002d:
            com.jcraft.jsch.Buffer r2 = new com.jcraft.jsch.Buffer
            r2.<init>((byte[]) r1)
            int r3 = r1.length
            r2.skip(r3)
            java.lang.String r3 = new java.lang.String
            byte[] r4 = r2.getString()
            r3.<init>(r4)
            r2.rewind()
            java.lang.String r4 = "ssh-rsa"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x004f
            com.jcraft.jsch.KeyPair r0 = com.jcraft.jsch.KeyPairRSA.fromSSHAgent(r0, r2)
            goto L_0x0095
        L_0x004f:
            java.lang.String r4 = "ssh-dss"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x005c
            com.jcraft.jsch.KeyPair r0 = com.jcraft.jsch.KeyPairDSA.fromSSHAgent(r0, r2)
            goto L_0x0095
        L_0x005c:
            java.lang.String r4 = "ecdsa-sha2-nistp256"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0091
            java.lang.String r4 = "ecdsa-sha2-nistp384"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x0091
            java.lang.String r4 = "ecdsa-sha2-nistp521"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0075
            goto L_0x0091
        L_0x0075:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "privatekey: invalid key "
            r2.append(r3)
            java.lang.String r3 = new java.lang.String
            r3.<init>(r1, r6, r5)
            r2.append(r3)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x0091:
            com.jcraft.jsch.KeyPair r0 = com.jcraft.jsch.KeyPairECDSA.fromSSHAgent(r0, r2)
        L_0x0095:
            return r0
        L_0x0096:
            if (r1 == 0) goto L_0x00a2
            com.jcraft.jsch.KeyPair r11 = loadPPK(r20, r21)     // Catch:{ Exception -> 0x009f }
            if (r11 == 0) goto L_0x00a2
            return r11
        L_0x009f:
            r0 = move-exception
            goto L_0x04f9
        L_0x00a2:
            if (r1 == 0) goto L_0x00a6
            int r11 = r1.length     // Catch:{ Exception -> 0x009f }
            goto L_0x00a7
        L_0x00a6:
            r11 = r10
        L_0x00a7:
            r12 = r10
        L_0x00a8:
            r13 = 45
            if (r12 >= r11) goto L_0x00ce
            byte r14 = r1[r12]     // Catch:{ Exception -> 0x009f }
            if (r14 != r13) goto L_0x00cb
            int r14 = r12 + 4
            if (r14 >= r11) goto L_0x00cb
            int r15 = r12 + 1
            byte r15 = r1[r15]     // Catch:{ Exception -> 0x009f }
            if (r15 != r13) goto L_0x00cb
            int r15 = r12 + 2
            byte r15 = r1[r15]     // Catch:{ Exception -> 0x009f }
            if (r15 != r13) goto L_0x00cb
            int r15 = r12 + 3
            byte r15 = r1[r15]     // Catch:{ Exception -> 0x009f }
            if (r15 != r13) goto L_0x00cb
            byte r14 = r1[r14]     // Catch:{ Exception -> 0x009f }
            if (r14 != r13) goto L_0x00cb
            goto L_0x00ce
        L_0x00cb:
            int r12 = r12 + 1
            goto L_0x00a8
        L_0x00ce:
            r16 = r9
            r14 = r10
            r15 = r14
            r17 = 0
        L_0x00d4:
            java.lang.String r3 = "invalid privatekey: "
            if (r12 >= r11) goto L_0x03f3
            byte r9 = r1[r12]     // Catch:{ Exception -> 0x009f }
            r10 = 66
            r5 = 65
            r6 = 83
            r13 = 69
            if (r9 != r10) goto L_0x01f4
            int r10 = r12 + 3
            if (r10 >= r11) goto L_0x01f4
            int r18 = r12 + 1
            byte r8 = r1[r18]     // Catch:{ Exception -> 0x009f }
            if (r8 != r13) goto L_0x01f4
            int r8 = r12 + 2
            byte r8 = r1[r8]     // Catch:{ Exception -> 0x009f }
            r7 = 71
            if (r8 != r7) goto L_0x01f4
            byte r7 = r1[r10]     // Catch:{ Exception -> 0x009f }
            r8 = 73
            if (r7 != r8) goto L_0x01f4
            int r12 = r12 + 6
            int r7 = r12 + 2
            if (r7 >= r11) goto L_0x01df
            byte r8 = r1[r12]     // Catch:{ Exception -> 0x009f }
            r9 = 68
            if (r8 != r9) goto L_0x0116
            int r9 = r12 + 1
            byte r9 = r1[r9]     // Catch:{ Exception -> 0x009f }
            if (r9 != r6) goto L_0x0116
            byte r9 = r1[r7]     // Catch:{ Exception -> 0x009f }
            if (r9 != r5) goto L_0x0116
            r3 = 3
            r15 = 1
            goto L_0x01c2
        L_0x0116:
            r9 = 82
            if (r8 != r9) goto L_0x0128
            int r9 = r12 + 1
            byte r9 = r1[r9]     // Catch:{ Exception -> 0x009f }
            if (r9 != r6) goto L_0x0128
            byte r9 = r1[r7]     // Catch:{ Exception -> 0x009f }
            if (r9 != r5) goto L_0x0128
            r3 = 3
            r15 = 2
            goto L_0x01c2
        L_0x0128:
            if (r8 != r13) goto L_0x0136
            int r9 = r12 + 1
            byte r9 = r1[r9]     // Catch:{ Exception -> 0x009f }
            r10 = 67
            if (r9 != r10) goto L_0x0136
            r3 = 3
            r15 = 3
            goto L_0x01c2
        L_0x0136:
            if (r8 != r6) goto L_0x0149
            int r9 = r12 + 1
            byte r9 = r1[r9]     // Catch:{ Exception -> 0x009f }
            if (r9 != r6) goto L_0x0149
            byte r6 = r1[r7]     // Catch:{ Exception -> 0x009f }
            r9 = 72
            if (r6 != r9) goto L_0x0149
            r3 = 3
            r14 = 1
        L_0x0146:
            r15 = 4
            goto L_0x01c2
        L_0x0149:
            int r6 = r12 + 6
            if (r6 >= r11) goto L_0x0180
            r9 = 80
            if (r8 != r9) goto L_0x0180
            int r9 = r12 + 1
            byte r9 = r1[r9]     // Catch:{ Exception -> 0x009f }
            r10 = 82
            if (r9 != r10) goto L_0x0180
            byte r9 = r1[r7]     // Catch:{ Exception -> 0x009f }
            r10 = 73
            if (r9 != r10) goto L_0x0180
            int r9 = r12 + 3
            byte r10 = r1[r9]     // Catch:{ Exception -> 0x009f }
            r14 = 86
            if (r10 != r14) goto L_0x0180
            int r10 = r12 + 4
            byte r10 = r1[r10]     // Catch:{ Exception -> 0x009f }
            if (r10 != r5) goto L_0x0180
            int r5 = r12 + 5
            byte r5 = r1[r5]     // Catch:{ Exception -> 0x009f }
            r10 = 84
            if (r5 != r10) goto L_0x0180
            byte r5 = r1[r6]     // Catch:{ Exception -> 0x009f }
            if (r5 != r13) goto L_0x0180
            r12 = r9
            r3 = 3
            r14 = 3
            r15 = 4
            r16 = 0
            goto L_0x01c2
        L_0x0180:
            int r5 = r12 + 8
            if (r5 >= r11) goto L_0x01ca
            if (r8 != r13) goto L_0x01ca
            int r8 = r12 + 1
            byte r8 = r1[r8]     // Catch:{ Exception -> 0x009f }
            r9 = 78
            if (r8 != r9) goto L_0x01ca
            byte r7 = r1[r7]     // Catch:{ Exception -> 0x009f }
            r8 = 67
            if (r7 != r8) goto L_0x01ca
            int r7 = r12 + 3
            byte r7 = r1[r7]     // Catch:{ Exception -> 0x009f }
            r8 = 82
            if (r7 != r8) goto L_0x01ca
            int r7 = r12 + 4
            byte r7 = r1[r7]     // Catch:{ Exception -> 0x009f }
            r8 = 89
            if (r7 != r8) goto L_0x01ca
            int r7 = r12 + 5
            byte r8 = r1[r7]     // Catch:{ Exception -> 0x009f }
            r9 = 80
            if (r8 != r9) goto L_0x01ca
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r8 = 84
            if (r6 != r8) goto L_0x01ca
            int r12 = r12 + 7
            byte r6 = r1[r12]     // Catch:{ Exception -> 0x009f }
            if (r6 != r13) goto L_0x01ca
            byte r5 = r1[r5]     // Catch:{ Exception -> 0x009f }
            r6 = 68
            if (r5 != r6) goto L_0x01ca
            r12 = r7
            r3 = 3
            r14 = 3
            goto L_0x0146
        L_0x01c2:
            int r12 = r12 + r3
            r8 = r3
            r3 = 8
            r6 = 4
            r7 = 2
            goto L_0x03ed
        L_0x01ca:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x009f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009f }
            r2.<init>()     // Catch:{ Exception -> 0x009f }
            r2.append(r3)     // Catch:{ Exception -> 0x009f }
            r2.append(r1)     // Catch:{ Exception -> 0x009f }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x009f }
            r0.<init>(r1)     // Catch:{ Exception -> 0x009f }
            throw r0     // Catch:{ Exception -> 0x009f }
        L_0x01df:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x009f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009f }
            r2.<init>()     // Catch:{ Exception -> 0x009f }
            r2.append(r3)     // Catch:{ Exception -> 0x009f }
            r2.append(r1)     // Catch:{ Exception -> 0x009f }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x009f }
            r0.<init>(r1)     // Catch:{ Exception -> 0x009f }
            throw r0     // Catch:{ Exception -> 0x009f }
        L_0x01f4:
            r7 = 50
            if (r9 != r5) goto L_0x026b
            int r8 = r12 + 7
            if (r8 >= r11) goto L_0x026b
            int r10 = r12 + 1
            byte r10 = r1[r10]     // Catch:{ Exception -> 0x009f }
            if (r10 != r13) goto L_0x026b
            int r10 = r12 + 2
            byte r10 = r1[r10]     // Catch:{ Exception -> 0x009f }
            if (r10 != r6) goto L_0x026b
            int r10 = r12 + 3
            byte r10 = r1[r10]     // Catch:{ Exception -> 0x009f }
            r6 = 45
            if (r10 != r6) goto L_0x026b
            int r6 = r12 + 4
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            if (r6 != r7) goto L_0x026b
            int r6 = r12 + 5
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r10 = 53
            if (r6 != r10) goto L_0x026b
            int r6 = r12 + 6
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r10 = 54
            if (r6 != r10) goto L_0x026b
            byte r6 = r1[r8]     // Catch:{ Exception -> 0x009f }
            r8 = 45
            if (r6 != r8) goto L_0x026b
            int r12 = r12 + 8
            java.lang.String r3 = "aes256-cbc"
            java.lang.String r3 = com.jcraft.jsch.JSch.getConfig(r3)     // Catch:{ Exception -> 0x009f }
            boolean r3 = com.jcraft.jsch.Session.checkCipher(r3)     // Catch:{ Exception -> 0x009f }
            if (r3 == 0) goto L_0x0254
            java.lang.String r3 = "aes256-cbc"
            java.lang.String r3 = com.jcraft.jsch.JSch.getConfig(r3)     // Catch:{ Exception -> 0x009f }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x009f }
            java.lang.Object r3 = r3.newInstance()     // Catch:{ Exception -> 0x009f }
            r17 = r3
            com.jcraft.jsch.Cipher r17 = (com.jcraft.jsch.Cipher) r17     // Catch:{ Exception -> 0x009f }
            int r3 = r17.getIVSize()     // Catch:{ Exception -> 0x009f }
        L_0x0250:
            byte[] r4 = new byte[r3]     // Catch:{ Exception -> 0x009f }
            goto L_0x03e8
        L_0x0254:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x009f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009f }
            r2.<init>()     // Catch:{ Exception -> 0x009f }
            java.lang.String r3 = "privatekey: aes256-cbc is not available "
            r2.append(r3)     // Catch:{ Exception -> 0x009f }
            r2.append(r1)     // Catch:{ Exception -> 0x009f }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x009f }
            r0.<init>(r1)     // Catch:{ Exception -> 0x009f }
            throw r0     // Catch:{ Exception -> 0x009f }
        L_0x026b:
            if (r9 != r5) goto L_0x02df
            int r6 = r12 + 7
            if (r6 >= r11) goto L_0x02df
            int r8 = r12 + 1
            byte r8 = r1[r8]     // Catch:{ Exception -> 0x009f }
            if (r8 != r13) goto L_0x02df
            int r8 = r12 + 2
            byte r8 = r1[r8]     // Catch:{ Exception -> 0x009f }
            r10 = 83
            if (r8 != r10) goto L_0x02df
            int r8 = r12 + 3
            byte r8 = r1[r8]     // Catch:{ Exception -> 0x009f }
            r10 = 45
            if (r8 != r10) goto L_0x02df
            int r8 = r12 + 4
            byte r8 = r1[r8]     // Catch:{ Exception -> 0x009f }
            r10 = 49
            if (r8 != r10) goto L_0x02df
            int r8 = r12 + 5
            byte r8 = r1[r8]     // Catch:{ Exception -> 0x009f }
            r10 = 57
            if (r8 != r10) goto L_0x02df
            int r8 = r12 + 6
            byte r8 = r1[r8]     // Catch:{ Exception -> 0x009f }
            if (r8 != r7) goto L_0x02df
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r8 = 45
            if (r6 != r8) goto L_0x02df
            int r12 = r12 + 8
            java.lang.String r3 = "aes192-cbc"
            java.lang.String r3 = com.jcraft.jsch.JSch.getConfig(r3)     // Catch:{ Exception -> 0x009f }
            boolean r3 = com.jcraft.jsch.Session.checkCipher(r3)     // Catch:{ Exception -> 0x009f }
            if (r3 == 0) goto L_0x02c8
            java.lang.String r3 = "aes192-cbc"
            java.lang.String r3 = com.jcraft.jsch.JSch.getConfig(r3)     // Catch:{ Exception -> 0x009f }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x009f }
            java.lang.Object r3 = r3.newInstance()     // Catch:{ Exception -> 0x009f }
            r17 = r3
            com.jcraft.jsch.Cipher r17 = (com.jcraft.jsch.Cipher) r17     // Catch:{ Exception -> 0x009f }
            int r3 = r17.getIVSize()     // Catch:{ Exception -> 0x009f }
            goto L_0x0250
        L_0x02c8:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x009f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009f }
            r2.<init>()     // Catch:{ Exception -> 0x009f }
            java.lang.String r3 = "privatekey: aes192-cbc is not available "
            r2.append(r3)     // Catch:{ Exception -> 0x009f }
            r2.append(r1)     // Catch:{ Exception -> 0x009f }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x009f }
            r0.<init>(r1)     // Catch:{ Exception -> 0x009f }
            throw r0     // Catch:{ Exception -> 0x009f }
        L_0x02df:
            if (r9 != r5) goto L_0x0354
            int r5 = r12 + 7
            if (r5 >= r11) goto L_0x0354
            int r6 = r12 + 1
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            if (r6 != r13) goto L_0x0354
            int r6 = r12 + 2
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r8 = 83
            if (r6 != r8) goto L_0x0354
            int r6 = r12 + 3
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r8 = 45
            if (r6 != r8) goto L_0x0354
            int r6 = r12 + 4
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r8 = 49
            if (r6 != r8) goto L_0x0354
            int r6 = r12 + 5
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            if (r6 != r7) goto L_0x0354
            int r6 = r12 + 6
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r7 = 56
            if (r6 != r7) goto L_0x0354
            byte r5 = r1[r5]     // Catch:{ Exception -> 0x009f }
            r6 = 45
            if (r5 != r6) goto L_0x0354
            int r12 = r12 + 8
            java.lang.String r3 = "aes128-cbc"
            java.lang.String r3 = com.jcraft.jsch.JSch.getConfig(r3)     // Catch:{ Exception -> 0x009f }
            boolean r3 = com.jcraft.jsch.Session.checkCipher(r3)     // Catch:{ Exception -> 0x009f }
            if (r3 == 0) goto L_0x033d
            java.lang.String r3 = "aes128-cbc"
            java.lang.String r3 = com.jcraft.jsch.JSch.getConfig(r3)     // Catch:{ Exception -> 0x009f }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ Exception -> 0x009f }
            java.lang.Object r3 = r3.newInstance()     // Catch:{ Exception -> 0x009f }
            r17 = r3
            com.jcraft.jsch.Cipher r17 = (com.jcraft.jsch.Cipher) r17     // Catch:{ Exception -> 0x009f }
            int r3 = r17.getIVSize()     // Catch:{ Exception -> 0x009f }
            goto L_0x0250
        L_0x033d:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x009f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009f }
            r2.<init>()     // Catch:{ Exception -> 0x009f }
            java.lang.String r3 = "privatekey: aes128-cbc is not available "
            r2.append(r3)     // Catch:{ Exception -> 0x009f }
            r2.append(r1)     // Catch:{ Exception -> 0x009f }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x009f }
            r0.<init>(r1)     // Catch:{ Exception -> 0x009f }
            throw r0     // Catch:{ Exception -> 0x009f }
        L_0x0354:
            r5 = 67
            if (r9 != r5) goto L_0x0395
            int r5 = r12 + 3
            if (r5 >= r11) goto L_0x0395
            int r6 = r12 + 1
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r7 = 66
            if (r6 != r7) goto L_0x0395
            int r6 = r12 + 2
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r7 = 67
            if (r6 != r7) goto L_0x0395
            byte r5 = r1[r5]     // Catch:{ Exception -> 0x009f }
            r6 = 44
            if (r5 != r6) goto L_0x0395
            int r12 = r12 + 4
            r3 = 0
        L_0x0375:
            int r5 = r4.length     // Catch:{ Exception -> 0x009f }
            if (r3 >= r5) goto L_0x03e8
            int r5 = r12 + 1
            byte r6 = r1[r12]     // Catch:{ Exception -> 0x009f }
            byte r6 = a2b(r6)     // Catch:{ Exception -> 0x009f }
            r7 = 4
            int r6 = r6 << r7
            r6 = r6 & 240(0xf0, float:3.36E-43)
            int r12 = r5 + 1
            byte r5 = r1[r5]     // Catch:{ Exception -> 0x009f }
            byte r5 = a2b(r5)     // Catch:{ Exception -> 0x009f }
            r5 = r5 & 15
            int r6 = r6 + r5
            byte r5 = (byte) r6     // Catch:{ Exception -> 0x009f }
            r4[r3] = r5     // Catch:{ Exception -> 0x009f }
            int r3 = r3 + 1
            goto L_0x0375
        L_0x0395:
            r5 = 13
            if (r9 != r5) goto L_0x03a6
            int r5 = r12 + 1
            int r6 = r1.length     // Catch:{ Exception -> 0x009f }
            if (r5 >= r6) goto L_0x03a6
            byte r6 = r1[r5]     // Catch:{ Exception -> 0x009f }
            r7 = 10
            if (r6 != r7) goto L_0x03a8
            r12 = r5
            goto L_0x03e8
        L_0x03a6:
            r7 = 10
        L_0x03a8:
            if (r9 != r7) goto L_0x03e6
            int r5 = r12 + 1
            int r6 = r1.length     // Catch:{ Exception -> 0x009f }
            if (r5 >= r6) goto L_0x03e6
            byte r6 = r1[r5]     // Catch:{ Exception -> 0x009f }
            if (r6 != r7) goto L_0x03b6
            int r12 = r12 + 2
            goto L_0x03f3
        L_0x03b6:
            r7 = 13
            if (r6 != r7) goto L_0x03c8
            int r6 = r12 + 2
            int r7 = r1.length     // Catch:{ Exception -> 0x009f }
            if (r6 >= r7) goto L_0x03c8
            byte r6 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r7 = 10
            if (r6 != r7) goto L_0x03c8
            int r12 = r12 + 3
            goto L_0x03f3
        L_0x03c8:
            r6 = r5
        L_0x03c9:
            int r7 = r1.length     // Catch:{ Exception -> 0x009f }
            if (r6 >= r7) goto L_0x03dc
            byte r7 = r1[r6]     // Catch:{ Exception -> 0x009f }
            r8 = 10
            if (r7 != r8) goto L_0x03d3
            goto L_0x03dc
        L_0x03d3:
            r8 = 58
            if (r7 != r8) goto L_0x03d9
            r6 = 1
            goto L_0x03dd
        L_0x03d9:
            int r6 = r6 + 1
            goto L_0x03c9
        L_0x03dc:
            r6 = 0
        L_0x03dd:
            if (r6 != 0) goto L_0x03e6
            r6 = 3
            r12 = r5
            if (r14 == r6) goto L_0x03f3
            r16 = 0
            goto L_0x03f3
        L_0x03e6:
            int r12 = r12 + 1
        L_0x03e8:
            r3 = 8
            r6 = 4
            r7 = 2
            r8 = 3
        L_0x03ed:
            r9 = 1
            r10 = 0
            r13 = 45
            goto L_0x00d4
        L_0x03f3:
            if (r1 == 0) goto L_0x0479
            if (r15 == 0) goto L_0x0464
            r5 = r12
        L_0x03f8:
            if (r5 >= r11) goto L_0x0404
            byte r6 = r1[r5]     // Catch:{ Exception -> 0x009f }
            r7 = 45
            if (r6 != r7) goto L_0x0401
            goto L_0x0404
        L_0x0401:
            int r5 = r5 + 1
            goto L_0x03f8
        L_0x0404:
            int r11 = r11 - r5
            if (r11 == 0) goto L_0x044f
            int r5 = r5 - r12
            if (r5 == 0) goto L_0x044f
            byte[] r6 = new byte[r5]     // Catch:{ Exception -> 0x009f }
            r7 = 0
            java.lang.System.arraycopy(r1, r12, r6, r7, r5)     // Catch:{ Exception -> 0x009f }
            r7 = 0
        L_0x0411:
            if (r7 >= r5) goto L_0x0441
            byte r8 = r6[r7]     // Catch:{ Exception -> 0x009f }
            r9 = 10
            if (r8 != r9) goto L_0x0439
            int r8 = r7 + -1
            byte r8 = r6[r8]     // Catch:{ Exception -> 0x009f }
            r9 = 13
            if (r8 != r9) goto L_0x0423
            r8 = 1
            goto L_0x0424
        L_0x0423:
            r8 = 0
        L_0x0424:
            int r9 = r7 + 1
            if (r8 == 0) goto L_0x042a
            r10 = 1
            goto L_0x042b
        L_0x042a:
            r10 = 0
        L_0x042b:
            int r10 = r7 - r10
            int r11 = r5 - r9
            java.lang.System.arraycopy(r6, r9, r6, r10, r11)     // Catch:{ Exception -> 0x009f }
            if (r8 == 0) goto L_0x0436
            int r5 = r5 + -1
        L_0x0436:
            int r5 = r5 + -1
            goto L_0x0411
        L_0x0439:
            r9 = 45
            if (r8 != r9) goto L_0x043e
            goto L_0x0441
        L_0x043e:
            int r7 = r7 + 1
            goto L_0x0411
        L_0x0441:
            r5 = 0
            int r7 = r7 - r5
            if (r7 <= 0) goto L_0x044a
            byte[] r7 = com.jcraft.jsch.Util.fromBase64(r6, r5, r7)     // Catch:{ Exception -> 0x009f }
            goto L_0x044b
        L_0x044a:
            r7 = 0
        L_0x044b:
            com.jcraft.jsch.Util.bzero(r6)     // Catch:{ Exception -> 0x009f }
            goto L_0x047a
        L_0x044f:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x009f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009f }
            r2.<init>()     // Catch:{ Exception -> 0x009f }
            r2.append(r3)     // Catch:{ Exception -> 0x009f }
            r2.append(r1)     // Catch:{ Exception -> 0x009f }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x009f }
            r0.<init>(r1)     // Catch:{ Exception -> 0x009f }
            throw r0     // Catch:{ Exception -> 0x009f }
        L_0x0464:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x009f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009f }
            r2.<init>()     // Catch:{ Exception -> 0x009f }
            r2.append(r3)     // Catch:{ Exception -> 0x009f }
            r2.append(r1)     // Catch:{ Exception -> 0x009f }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x009f }
            r0.<init>(r1)     // Catch:{ Exception -> 0x009f }
            throw r0     // Catch:{ Exception -> 0x009f }
        L_0x0479:
            r7 = 0
        L_0x047a:
            if (r7 == 0) goto L_0x050a
            int r5 = r7.length     // Catch:{ Exception -> 0x009f }
            r6 = 4
            if (r5 <= r6) goto L_0x050a
            r5 = 0
            byte r6 = r7[r5]     // Catch:{ Exception -> 0x009f }
            r5 = 63
            if (r6 != r5) goto L_0x050a
            r5 = 1
            byte r6 = r7[r5]     // Catch:{ Exception -> 0x009f }
            r5 = 111(0x6f, float:1.56E-43)
            if (r6 != r5) goto L_0x050a
            r5 = 2
            byte r6 = r7[r5]     // Catch:{ Exception -> 0x009f }
            r5 = -7
            if (r6 != r5) goto L_0x050a
            r5 = 3
            byte r6 = r7[r5]     // Catch:{ Exception -> 0x009f }
            r5 = -21
            if (r6 != r5) goto L_0x050a
            com.jcraft.jsch.Buffer r5 = new com.jcraft.jsch.Buffer     // Catch:{ Exception -> 0x009f }
            r5.<init>((byte[]) r7)     // Catch:{ Exception -> 0x009f }
            r5.getInt()     // Catch:{ Exception -> 0x009f }
            r5.getInt()     // Catch:{ Exception -> 0x009f }
            r5.getString()     // Catch:{ Exception -> 0x009f }
            byte[] r6 = r5.getString()     // Catch:{ Exception -> 0x009f }
            java.lang.String r6 = com.jcraft.jsch.Util.byte2str(r6)     // Catch:{ Exception -> 0x009f }
            java.lang.String r8 = "3des-cbc"
            boolean r8 = r6.equals(r8)     // Catch:{ Exception -> 0x009f }
            if (r8 != 0) goto L_0x04d4
            java.lang.String r8 = "none"
            boolean r6 = r6.equals(r8)     // Catch:{ Exception -> 0x009f }
            if (r6 == 0) goto L_0x050a
            r5.getInt()     // Catch:{ Exception -> 0x009f }
            r5.getInt()     // Catch:{ Exception -> 0x009f }
            int r6 = r7.length     // Catch:{ Exception -> 0x009f }
            int r7 = r5.getOffSet()     // Catch:{ Exception -> 0x009f }
            int r6 = r6 - r7
            byte[] r7 = new byte[r6]     // Catch:{ Exception -> 0x009f }
            r5.getByte((byte[]) r7)     // Catch:{ Exception -> 0x009f }
            r5 = 0
            goto L_0x050c
        L_0x04d4:
            r5.getInt()     // Catch:{ Exception -> 0x009f }
            int r0 = r7.length     // Catch:{ Exception -> 0x009f }
            int r2 = r5.getOffSet()     // Catch:{ Exception -> 0x009f }
            int r0 = r0 - r2
            byte[] r0 = new byte[r0]     // Catch:{ Exception -> 0x009f }
            r5.getByte((byte[]) r0)     // Catch:{ Exception -> 0x009f }
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException     // Catch:{ Exception -> 0x009f }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x009f }
            r2.<init>()     // Catch:{ Exception -> 0x009f }
            java.lang.String r3 = "unknown privatekey format: "
            r2.append(r3)     // Catch:{ Exception -> 0x009f }
            r2.append(r1)     // Catch:{ Exception -> 0x009f }
            java.lang.String r1 = r2.toString()     // Catch:{ Exception -> 0x009f }
            r0.<init>(r1)     // Catch:{ Exception -> 0x009f }
            throw r0     // Catch:{ Exception -> 0x009f }
        L_0x04f9:
            boolean r1 = r0 instanceof com.jcraft.jsch.JSchException
            if (r1 != 0) goto L_0x0507
            com.jcraft.jsch.JSchException r1 = new com.jcraft.jsch.JSchException
            java.lang.String r2 = r0.toString()
            r1.<init>(r2, r0)
            throw r1
        L_0x0507:
            com.jcraft.jsch.JSchException r0 = (com.jcraft.jsch.JSchException) r0
            throw r0
        L_0x050a:
            r5 = r16
        L_0x050c:
            java.lang.String r6 = ""
            if (r2 == 0) goto L_0x06ac
            int r8 = r2.length     // Catch:{ Exception -> 0x06a6 }
            int r9 = r2.length     // Catch:{ Exception -> 0x06a6 }
            r10 = 4
            if (r9 <= r10) goto L_0x05b0
            r9 = 0
            byte r10 = r2[r9]     // Catch:{ Exception -> 0x06a6 }
            r9 = 45
            if (r10 != r9) goto L_0x05b0
            r10 = 1
            byte r11 = r2[r10]     // Catch:{ Exception -> 0x06a6 }
            if (r11 != r9) goto L_0x05b0
            r10 = 2
            byte r11 = r2[r10]     // Catch:{ Exception -> 0x06a6 }
            if (r11 != r9) goto L_0x05b0
            r10 = 3
            byte r11 = r2[r10]     // Catch:{ Exception -> 0x06a6 }
            if (r11 != r9) goto L_0x05b0
            r9 = 0
        L_0x052c:
            r10 = 1
            int r9 = r9 + r10
            int r10 = r2.length     // Catch:{ Exception -> 0x06a6 }
            if (r10 <= r9) goto L_0x0537
            byte r10 = r2[r9]     // Catch:{ Exception -> 0x06a6 }
            r11 = 10
            if (r10 != r11) goto L_0x052c
        L_0x0537:
            int r10 = r2.length     // Catch:{ Exception -> 0x06a6 }
            if (r10 > r9) goto L_0x053c
            r10 = 0
            goto L_0x053d
        L_0x053c:
            r10 = 1
        L_0x053d:
            if (r10 == 0) goto L_0x056d
            byte r11 = r2[r9]     // Catch:{ Exception -> 0x06a6 }
            r12 = 10
            if (r11 != r12) goto L_0x0566
            int r11 = r9 + 1
            r12 = r11
        L_0x0548:
            int r13 = r2.length     // Catch:{ Exception -> 0x06a6 }
            if (r12 >= r13) goto L_0x055f
            byte r13 = r2[r12]     // Catch:{ Exception -> 0x06a6 }
            r16 = r6
            r6 = 10
            if (r13 != r6) goto L_0x0554
            goto L_0x0561
        L_0x0554:
            r6 = 58
            if (r13 != r6) goto L_0x055a
            r6 = 1
            goto L_0x0562
        L_0x055a:
            int r12 = r12 + 1
            r6 = r16
            goto L_0x0548
        L_0x055f:
            r16 = r6
        L_0x0561:
            r6 = 0
        L_0x0562:
            if (r6 != 0) goto L_0x0568
            r9 = r11
            goto L_0x056f
        L_0x0566:
            r16 = r6
        L_0x0568:
            int r9 = r9 + 1
            r6 = r16
            goto L_0x053d
        L_0x056d:
            r16 = r6
        L_0x056f:
            int r6 = r2.length     // Catch:{ Exception -> 0x06a8 }
            if (r6 > r9) goto L_0x0573
            r10 = 0
        L_0x0573:
            r6 = r9
        L_0x0574:
            if (r10 == 0) goto L_0x0592
            if (r6 >= r8) goto L_0x0592
            byte r11 = r2[r6]     // Catch:{ Exception -> 0x06a8 }
            r12 = 10
            if (r11 != r12) goto L_0x058a
            int r11 = r6 + 1
            int r12 = r8 - r6
            r13 = 1
            int r12 = r12 - r13
            java.lang.System.arraycopy(r2, r11, r2, r6, r12)     // Catch:{ Exception -> 0x06a8 }
            int r8 = r8 + -1
            goto L_0x0574
        L_0x058a:
            r12 = 45
            if (r11 != r12) goto L_0x058f
            goto L_0x0592
        L_0x058f:
            int r6 = r6 + 1
            goto L_0x0574
        L_0x0592:
            if (r10 == 0) goto L_0x06a8
            int r6 = r6 - r9
            byte[] r6 = com.jcraft.jsch.Util.fromBase64(r2, r9, r6)     // Catch:{ Exception -> 0x06a8 }
            if (r1 == 0) goto L_0x059e
            r8 = 4
            if (r15 != r8) goto L_0x06a9
        L_0x059e:
            r8 = 8
            byte r8 = r6[r8]     // Catch:{ Exception -> 0x06a9 }
            r9 = 100
            if (r8 != r9) goto L_0x05a9
            r15 = 1
            goto L_0x06a9
        L_0x05a9:
            r9 = 114(0x72, float:1.6E-43)
            if (r8 != r9) goto L_0x06a9
            r15 = 2
            goto L_0x06a9
        L_0x05b0:
            r16 = r6
            r6 = 0
            byte r9 = r2[r6]     // Catch:{ Exception -> 0x06a8 }
            r6 = 115(0x73, float:1.61E-43)
            r10 = 32
            if (r9 != r6) goto L_0x0638
            r11 = 1
            byte r12 = r2[r11]     // Catch:{ Exception -> 0x06a8 }
            if (r12 != r6) goto L_0x0638
            r11 = 2
            byte r12 = r2[r11]     // Catch:{ Exception -> 0x06a8 }
            r11 = 104(0x68, float:1.46E-43)
            if (r12 != r11) goto L_0x0638
            r11 = 3
            byte r12 = r2[r11]     // Catch:{ Exception -> 0x06a8 }
            r11 = 45
            if (r12 != r11) goto L_0x0638
            if (r1 != 0) goto L_0x05e2
            int r6 = r2.length     // Catch:{ Exception -> 0x06a8 }
            r9 = 7
            if (r6 <= r9) goto L_0x05e2
            r6 = 4
            byte r6 = r2[r6]     // Catch:{ Exception -> 0x06a8 }
            r9 = 100
            if (r6 != r9) goto L_0x05dd
            r15 = 1
            goto L_0x05e2
        L_0x05dd:
            r9 = 114(0x72, float:1.6E-43)
            if (r6 != r9) goto L_0x05e2
            r15 = 2
        L_0x05e2:
            r6 = 0
        L_0x05e3:
            if (r6 >= r8) goto L_0x05ed
            byte r9 = r2[r6]     // Catch:{ Exception -> 0x06a8 }
            if (r9 != r10) goto L_0x05ea
            goto L_0x05ed
        L_0x05ea:
            int r6 = r6 + 1
            goto L_0x05e3
        L_0x05ed:
            r9 = 1
            int r6 = r6 + r9
            if (r6 >= r8) goto L_0x0608
            r9 = r6
        L_0x05f2:
            if (r9 >= r8) goto L_0x05fc
            byte r11 = r2[r9]     // Catch:{ Exception -> 0x06a8 }
            if (r11 != r10) goto L_0x05f9
            goto L_0x05fc
        L_0x05f9:
            int r9 = r9 + 1
            goto L_0x05f2
        L_0x05fc:
            int r10 = r9 - r6
            byte[] r6 = com.jcraft.jsch.Util.fromBase64(r2, r6, r10)     // Catch:{ Exception -> 0x06a8 }
            r19 = r9
            r9 = r6
            r6 = r19
            goto L_0x0609
        L_0x0608:
            r9 = 0
        L_0x0609:
            int r10 = r6 + 1
            if (r6 >= r8) goto L_0x061a
            r6 = r10
        L_0x060e:
            if (r6 >= r8) goto L_0x061d
            byte r11 = r2[r6]     // Catch:{ Exception -> 0x061a }
            r12 = 10
            if (r11 != r12) goto L_0x0617
            goto L_0x061d
        L_0x0617:
            int r6 = r6 + 1
            goto L_0x060e
        L_0x061a:
            r6 = r9
            goto L_0x06a9
        L_0x061d:
            if (r6 <= 0) goto L_0x0629
            int r8 = r6 + -1
            byte r8 = r2[r8]     // Catch:{ Exception -> 0x061a }
            r11 = 13
            if (r8 != r11) goto L_0x0629
            int r6 = r6 + -1
        L_0x0629:
            if (r10 >= r6) goto L_0x0633
            java.lang.String r8 = new java.lang.String     // Catch:{ Exception -> 0x061a }
            int r6 = r6 - r10
            r8.<init>(r2, r10, r6)     // Catch:{ Exception -> 0x061a }
            r6 = r8
            goto L_0x0635
        L_0x0633:
            r6 = r16
        L_0x0635:
            r16 = r6
            goto L_0x061a
        L_0x0638:
            r11 = 101(0x65, float:1.42E-43)
            if (r9 != r11) goto L_0x06a8
            r9 = 1
            byte r11 = r2[r9]     // Catch:{ Exception -> 0x06a8 }
            r9 = 99
            if (r11 != r9) goto L_0x06a8
            r9 = 2
            byte r11 = r2[r9]     // Catch:{ Exception -> 0x06a8 }
            r9 = 100
            if (r11 != r9) goto L_0x06a8
            r9 = 3
            byte r11 = r2[r9]     // Catch:{ Exception -> 0x06a8 }
            if (r11 != r6) goto L_0x06a8
            if (r1 != 0) goto L_0x0656
            int r6 = r2.length     // Catch:{ Exception -> 0x06a8 }
            r9 = 7
            if (r6 <= r9) goto L_0x0656
            r15 = 3
        L_0x0656:
            r6 = 0
        L_0x0657:
            if (r6 >= r8) goto L_0x0661
            byte r9 = r2[r6]     // Catch:{ Exception -> 0x06a8 }
            if (r9 != r10) goto L_0x065e
            goto L_0x0661
        L_0x065e:
            int r6 = r6 + 1
            goto L_0x0657
        L_0x0661:
            r9 = 1
            int r6 = r6 + r9
            if (r6 >= r8) goto L_0x067c
            r9 = r6
        L_0x0666:
            if (r9 >= r8) goto L_0x0670
            byte r11 = r2[r9]     // Catch:{ Exception -> 0x06a8 }
            if (r11 != r10) goto L_0x066d
            goto L_0x0670
        L_0x066d:
            int r9 = r9 + 1
            goto L_0x0666
        L_0x0670:
            int r10 = r9 - r6
            byte[] r6 = com.jcraft.jsch.Util.fromBase64(r2, r6, r10)     // Catch:{ Exception -> 0x06a8 }
            r19 = r9
            r9 = r6
            r6 = r19
            goto L_0x067d
        L_0x067c:
            r9 = 0
        L_0x067d:
            int r10 = r6 + 1
            if (r6 >= r8) goto L_0x061a
            r6 = r10
        L_0x0682:
            if (r6 >= r8) goto L_0x068e
            byte r11 = r2[r6]     // Catch:{ Exception -> 0x061a }
            r12 = 10
            if (r11 != r12) goto L_0x068b
            goto L_0x068e
        L_0x068b:
            int r6 = r6 + 1
            goto L_0x0682
        L_0x068e:
            if (r6 <= 0) goto L_0x069a
            int r8 = r6 + -1
            byte r8 = r2[r8]     // Catch:{ Exception -> 0x061a }
            r11 = 13
            if (r8 != r11) goto L_0x069a
            int r6 = r6 + -1
        L_0x069a:
            if (r10 >= r6) goto L_0x061a
            java.lang.String r8 = new java.lang.String     // Catch:{ Exception -> 0x061a }
            int r6 = r6 - r10
            r8.<init>(r2, r10, r6)     // Catch:{ Exception -> 0x061a }
            r16 = r8
            goto L_0x061a
        L_0x06a6:
            r16 = r6
        L_0x06a8:
            r6 = 0
        L_0x06a9:
            r8 = r16
            goto L_0x06b1
        L_0x06ac:
            r16 = r6
            r8 = r16
            r6 = 0
        L_0x06b1:
            r9 = 1
            if (r15 != r9) goto L_0x06ba
            com.jcraft.jsch.KeyPairDSA r2 = new com.jcraft.jsch.KeyPairDSA
            r2.<init>(r0)
            goto L_0x06d6
        L_0x06ba:
            r9 = 2
            if (r15 != r9) goto L_0x06c3
            com.jcraft.jsch.KeyPairRSA r2 = new com.jcraft.jsch.KeyPairRSA
            r2.<init>(r0)
            goto L_0x06d6
        L_0x06c3:
            r9 = 3
            if (r15 != r9) goto L_0x06cd
            com.jcraft.jsch.KeyPairECDSA r9 = new com.jcraft.jsch.KeyPairECDSA
            r9.<init>(r0, r2)
            r2 = r9
            goto L_0x06d6
        L_0x06cd:
            if (r14 != r9) goto L_0x06d5
            com.jcraft.jsch.KeyPairPKCS8 r2 = new com.jcraft.jsch.KeyPairPKCS8
            r2.<init>(r0)
            goto L_0x06d6
        L_0x06d5:
            r2 = 0
        L_0x06d6:
            if (r2 == 0) goto L_0x070d
            r2.encrypted = r5
            r2.publickeyblob = r6
            r2.vendor = r14
            r2.publicKeyComment = r8
            r14 = r17
            r2.cipher = r14
            if (r5 == 0) goto L_0x06ee
            r0 = 1
            r2.encrypted = r0
            r2.iv = r4
            r2.data = r7
            goto L_0x070d
        L_0x06ee:
            boolean r0 = r2.parse(r7)
            if (r0 == 0) goto L_0x06f8
            r0 = 0
            r2.encrypted = r0
            return r2
        L_0x06f8:
            com.jcraft.jsch.JSchException r0 = new com.jcraft.jsch.JSchException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x070d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPair.load(com.jcraft.jsch.JSch, byte[], byte[]):com.jcraft.jsch.KeyPair");
    }

    /* JADX WARNING: type inference failed for: r1v9, types: [com.jcraft.jsch.KeyPairRSA] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static com.jcraft.jsch.KeyPair loadPPK(com.jcraft.jsch.JSch r10, byte[] r11) throws com.jcraft.jsch.JSchException {
        /*
            com.jcraft.jsch.Buffer r0 = new com.jcraft.jsch.Buffer
            r0.<init>((byte[]) r11)
            java.util.Hashtable r11 = new java.util.Hashtable
            r11.<init>()
        L_0x000a:
            boolean r1 = parseHeader(r0, r11)
            if (r1 != 0) goto L_0x000a
            java.lang.String r1 = "PuTTY-User-Key-File-2"
            java.lang.Object r1 = r11.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            r2 = 0
            if (r1 != 0) goto L_0x001c
            return r2
        L_0x001c:
            java.lang.String r3 = "Public-Lines"
            java.lang.Object r3 = r11.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = java.lang.Integer.parseInt(r3)
            byte[] r3 = parseLines(r0, r3)
        L_0x002c:
            boolean r4 = parseHeader(r0, r11)
            if (r4 != 0) goto L_0x002c
            java.lang.String r4 = "Private-Lines"
            java.lang.Object r4 = r11.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            int r4 = java.lang.Integer.parseInt(r4)
            byte[] r4 = parseLines(r0, r4)
        L_0x0042:
            boolean r5 = parseHeader(r0, r11)
            if (r5 != 0) goto L_0x0042
            int r0 = r4.length
            r5 = 0
            byte[] r0 = com.jcraft.jsch.Util.fromBase64(r4, r5, r0)
            int r4 = r3.length
            byte[] r3 = com.jcraft.jsch.Util.fromBase64(r3, r5, r4)
            java.lang.String r4 = "ssh-rsa"
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L_0x0085
            com.jcraft.jsch.Buffer r1 = new com.jcraft.jsch.Buffer
            r1.<init>((byte[]) r3)
            int r3 = r3.length
            r1.skip(r3)
            int r3 = r1.getInt()
            byte[] r3 = new byte[r3]
            r1.getByte((byte[]) r3)
            int r3 = r1.getInt()
            byte[] r3 = new byte[r3]
            r1.getByte((byte[]) r3)
            int r4 = r1.getInt()
            byte[] r4 = new byte[r4]
            r1.getByte((byte[]) r4)
            com.jcraft.jsch.KeyPairRSA r1 = new com.jcraft.jsch.KeyPairRSA
            r1.<init>(r10, r4, r3, r2)
            goto L_0x00cb
        L_0x0085:
            java.lang.String r4 = "ssh-dss"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x0127
            com.jcraft.jsch.Buffer r1 = new com.jcraft.jsch.Buffer
            r1.<init>((byte[]) r3)
            int r2 = r3.length
            r1.skip(r2)
            int r2 = r1.getInt()
            byte[] r2 = new byte[r2]
            r1.getByte((byte[]) r2)
            int r2 = r1.getInt()
            byte[] r5 = new byte[r2]
            r1.getByte((byte[]) r5)
            int r2 = r1.getInt()
            byte[] r6 = new byte[r2]
            r1.getByte((byte[]) r6)
            int r2 = r1.getInt()
            byte[] r7 = new byte[r2]
            r1.getByte((byte[]) r7)
            int r2 = r1.getInt()
            byte[] r8 = new byte[r2]
            r1.getByte((byte[]) r8)
            com.jcraft.jsch.KeyPairDSA r1 = new com.jcraft.jsch.KeyPairDSA
            r9 = 0
            r3 = r1
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9)
        L_0x00cb:
            java.lang.String r10 = "Encryption"
            java.lang.Object r10 = r11.get(r10)
            java.lang.String r2 = "none"
            boolean r10 = r10.equals(r2)
            r10 = r10 ^ 1
            r1.encrypted = r10
            r10 = 2
            r1.vendor = r10
            java.lang.String r10 = "Comment"
            java.lang.Object r10 = r11.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            r1.publicKeyComment = r10
            boolean r10 = r1.encrypted
            if (r10 == 0) goto L_0x0121
            java.lang.String r10 = "aes256-cbc"
            java.lang.String r11 = com.jcraft.jsch.JSch.getConfig(r10)
            boolean r11 = com.jcraft.jsch.Session.checkCipher(r11)
            java.lang.String r2 = "The cipher 'aes256-cbc' is required, but it is not available."
            if (r11 == 0) goto L_0x011b
            java.lang.String r10 = com.jcraft.jsch.JSch.getConfig(r10)     // Catch:{ Exception -> 0x0115 }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ Exception -> 0x0115 }
            java.lang.Object r10 = r10.newInstance()     // Catch:{ Exception -> 0x0115 }
            com.jcraft.jsch.Cipher r10 = (com.jcraft.jsch.Cipher) r10     // Catch:{ Exception -> 0x0115 }
            r1.cipher = r10     // Catch:{ Exception -> 0x0115 }
            int r10 = r10.getIVSize()     // Catch:{ Exception -> 0x0115 }
            byte[] r10 = new byte[r10]     // Catch:{ Exception -> 0x0115 }
            r1.iv = r10     // Catch:{ Exception -> 0x0115 }
            r1.data = r0
            goto L_0x0126
        L_0x0115:
            com.jcraft.jsch.JSchException r10 = new com.jcraft.jsch.JSchException
            r10.<init>(r2)
            throw r10
        L_0x011b:
            com.jcraft.jsch.JSchException r10 = new com.jcraft.jsch.JSchException
            r10.<init>(r2)
            throw r10
        L_0x0121:
            r1.data = r0
            r1.parse(r0)
        L_0x0126:
            return r1
        L_0x0127:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyPair.loadPPK(com.jcraft.jsch.JSch, byte[]):com.jcraft.jsch.KeyPair");
    }

    private static boolean parseHeader(Buffer buffer, Hashtable hashtable) {
        String str;
        String str2;
        byte b10;
        byte[] bArr = buffer.buffer;
        int i10 = buffer.index;
        int i11 = i10;
        while (true) {
            str = null;
            if (i11 >= bArr.length || (b10 = bArr[i11]) == 13) {
                str2 = null;
            } else if (b10 == 58) {
                str2 = new String(bArr, i10, i11 - i10);
                int i12 = i11 + 1;
                if (i12 < bArr.length && bArr[i12] == 32) {
                    i12++;
                }
                i10 = i12;
            } else {
                i11++;
            }
        }
        str2 = null;
        if (str2 == null) {
            return false;
        }
        int i13 = i10;
        while (true) {
            if (i13 >= bArr.length) {
                break;
            } else if (bArr[i13] == 13) {
                str = new String(bArr, i10, i13 - i10);
                int i14 = i13 + 1;
                if (i14 < bArr.length && bArr[i14] == 10) {
                    i14++;
                }
                i10 = i14;
            } else {
                i13++;
            }
        }
        if (str != null) {
            hashtable.put(str2, str);
            buffer.index = i10;
        }
        return str != null;
    }

    private static byte[] parseLines(Buffer buffer, int i10) {
        byte[] bArr;
        byte[] bArr2 = buffer.buffer;
        int i11 = buffer.index;
        byte[] bArr3 = null;
        while (true) {
            int i12 = i10 - 1;
            if (i10 <= 0) {
                break;
            }
            int i13 = i11;
            while (true) {
                if (bArr2.length <= i13) {
                    break;
                }
                int i14 = i13 + 1;
                if (bArr2[i13] == 13) {
                    if (bArr3 == null) {
                        int i15 = (i14 - i11) - 1;
                        bArr = new byte[i15];
                        System.arraycopy(bArr2, i11, bArr, 0, i15);
                    } else {
                        bArr = new byte[(((bArr3.length + i14) - i11) - 1)];
                        System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
                        System.arraycopy(bArr2, i11, bArr, bArr3.length, (i14 - i11) - 1);
                        for (int i16 = 0; i16 < bArr3.length; i16++) {
                            bArr3[i16] = 0;
                        }
                    }
                    i13 = i14;
                    bArr3 = bArr;
                } else {
                    i13 = i14;
                }
            }
            if (bArr2[i13] == 10) {
                i13++;
            }
            i11 = i13;
            i10 = i12;
        }
        if (bArr3 != null) {
            buffer.index = i11;
        }
        return bArr3;
    }

    /* access modifiers changed from: package-private */
    public void copy(KeyPair keyPair) {
        this.publickeyblob = keyPair.publickeyblob;
        this.vendor = keyPair.vendor;
        this.publicKeyComment = keyPair.publicKeyComment;
        this.cipher = keyPair.cipher;
    }

    /* access modifiers changed from: package-private */
    public int countLength(int i10) {
        int i11 = 1;
        if (i10 <= 127) {
            return 1;
        }
        while (i10 > 0) {
            i10 >>>= 8;
            i11++;
        }
        return i11;
    }

    public boolean decrypt(String str) {
        return (str == null || str.length() == 0) ? !this.encrypted : decrypt(Util.str2byte(str));
    }

    public boolean decrypt(byte[] bArr) {
        boolean z10 = this.encrypted;
        if (!z10) {
            return true;
        }
        if (bArr == null) {
            return !z10;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        byte[] decrypt = decrypt(this.data, bArr2, this.iv);
        Util.bzero(bArr2);
        if (parse(decrypt)) {
            this.encrypted = false;
        }
        return !this.encrypted;
    }

    public void dispose() {
        Util.bzero(this.passphrase);
    }

    public void finalize() {
        dispose();
    }

    public abstract byte[] forSSHAgent() throws JSchException;

    /* access modifiers changed from: package-private */
    public synchronized byte[] genKey(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        if (this.cipher == null) {
            this.cipher = genCipher();
        }
        if (this.hash == null) {
            this.hash = genHash();
        }
        int blockSize = this.cipher.getBlockSize();
        bArr3 = new byte[blockSize];
        int blockSize2 = this.hash.getBlockSize();
        int i10 = ((blockSize / blockSize2) * blockSize2) + (blockSize % blockSize2 == 0 ? 0 : blockSize2);
        byte[] bArr4 = new byte[i10];
        try {
            int i11 = this.vendor;
            byte[] bArr5 = null;
            if (i11 == 0) {
                int i12 = 0;
                while (i12 + blockSize2 <= i10) {
                    if (bArr5 != null) {
                        this.hash.update(bArr5, 0, bArr5.length);
                    }
                    this.hash.update(bArr, 0, bArr.length);
                    HASH hash2 = this.hash;
                    int i13 = 8;
                    if (bArr2.length <= 8) {
                        i13 = bArr2.length;
                    }
                    hash2.update(bArr2, 0, i13);
                    bArr5 = this.hash.digest();
                    System.arraycopy(bArr5, 0, bArr4, i12, bArr5.length);
                    i12 += bArr5.length;
                }
            } else if (i11 == 1) {
                int i14 = 0;
                while (i14 + blockSize2 <= i10) {
                    if (bArr5 != null) {
                        this.hash.update(bArr5, 0, bArr5.length);
                    }
                    this.hash.update(bArr, 0, bArr.length);
                    bArr5 = this.hash.digest();
                    System.arraycopy(bArr5, 0, bArr4, i14, bArr5.length);
                    i14 += bArr5.length;
                }
            } else if (i11 == 2) {
                HASH hash3 = (HASH) Class.forName(JSch.getConfig("sha-1")).newInstance();
                byte[] bArr6 = new byte[4];
                bArr3 = new byte[40];
                for (int i15 = 0; i15 < 2; i15++) {
                    hash3.init();
                    bArr6[3] = (byte) i15;
                    hash3.update(bArr6, 0, 4);
                    hash3.update(bArr, 0, bArr.length);
                    System.arraycopy(hash3.digest(), 0, bArr3, i15 * 20, 20);
                }
            }
            System.arraycopy(bArr4, 0, bArr3, 0, blockSize);
        } catch (Exception e10) {
            System.err.println(e10);
        }
        return bArr3;
    }

    /* access modifiers changed from: package-private */
    public abstract void generate(int i10) throws JSchException;

    /* access modifiers changed from: package-private */
    public abstract byte[] getBegin();

    /* access modifiers changed from: package-private */
    public abstract byte[] getEnd();

    public String getFingerPrint() {
        if (this.hash == null) {
            this.hash = genHash();
        }
        byte[] publicKeyBlob = getPublicKeyBlob();
        if (publicKeyBlob == null) {
            return null;
        }
        return Util.getFingerPrint(this.hash, publicKeyBlob);
    }

    /* access modifiers changed from: package-private */
    public abstract int getKeySize();

    public abstract int getKeyType();

    /* access modifiers changed from: package-private */
    public abstract byte[] getKeyTypeName();

    /* access modifiers changed from: package-private */
    public abstract byte[] getPrivateKey();

    public byte[] getPublicKeyBlob() {
        return this.publickeyblob;
    }

    public String getPublicKeyComment() {
        return this.publicKeyComment;
    }

    public abstract byte[] getSignature(byte[] bArr);

    public abstract Signature getVerifier();

    public boolean isEncrypted() {
        return this.encrypted;
    }

    /* access modifiers changed from: package-private */
    public abstract boolean parse(byte[] bArr);

    public void setPassphrase(String str) {
        if (str == null || str.length() == 0) {
            setPassphrase((byte[]) null);
        } else {
            setPassphrase(Util.str2byte(str));
        }
    }

    public void setPassphrase(byte[] bArr) {
        if (bArr != null && bArr.length == 0) {
            bArr = null;
        }
        this.passphrase = bArr;
    }

    public void setPublicKeyComment(String str) {
        this.publicKeyComment = str;
    }

    /* access modifiers changed from: package-private */
    public int writeDATA(byte[] bArr, byte b10, int i10, byte[] bArr2) {
        bArr[i10] = b10;
        int writeLength = writeLength(bArr, i10 + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, writeLength, bArr2.length);
        return writeLength + bArr2.length;
    }

    /* access modifiers changed from: package-private */
    public int writeINTEGER(byte[] bArr, int i10, byte[] bArr2) {
        bArr[i10] = 2;
        int writeLength = writeLength(bArr, i10 + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, writeLength, bArr2.length);
        return writeLength + bArr2.length;
    }

    /* access modifiers changed from: package-private */
    public int writeLength(byte[] bArr, int i10, int i11) {
        int countLength = countLength(i11) - 1;
        if (countLength == 0) {
            int i12 = i10 + 1;
            bArr[i10] = (byte) i11;
            return i12;
        }
        int i13 = i10 + 1;
        bArr[i10] = (byte) (countLength | 128);
        int i14 = i13 + countLength;
        while (countLength > 0) {
            bArr[(i13 + countLength) - 1] = (byte) (i11 & 255);
            i11 >>>= 8;
            countLength--;
        }
        return i14;
    }

    /* access modifiers changed from: package-private */
    public int writeOCTETSTRING(byte[] bArr, int i10, byte[] bArr2) {
        bArr[i10] = 4;
        int writeLength = writeLength(bArr, i10 + 1, bArr2.length);
        System.arraycopy(bArr2, 0, bArr, writeLength, bArr2.length);
        return writeLength + bArr2.length;
    }

    public void writePrivateKey(OutputStream outputStream) {
        writePrivateKey(outputStream, (byte[]) null);
    }

    public void writePrivateKey(OutputStream outputStream, byte[] bArr) {
        if (bArr == null) {
            bArr = this.passphrase;
        }
        byte[] privateKey = getPrivateKey();
        byte[][] bArr2 = new byte[1][];
        byte[] encrypt = encrypt(privateKey, bArr2, bArr);
        if (encrypt != privateKey) {
            Util.bzero(privateKey);
        }
        int i10 = 0;
        byte[] bArr3 = bArr2[0];
        byte[] base64 = Util.toBase64(encrypt, 0, encrypt.length);
        try {
            outputStream.write(getBegin());
            byte[] bArr4 = cr;
            outputStream.write(bArr4);
            if (bArr != null) {
                outputStream.write(header[0]);
                outputStream.write(bArr4);
                outputStream.write(header[1]);
                for (int i11 = 0; i11 < bArr3.length; i11++) {
                    outputStream.write(b2a((byte) ((bArr3[i11] >>> 4) & 15)));
                    outputStream.write(b2a((byte) (bArr3[i11] & BinaryMemcacheOpcodes.PREPEND)));
                }
                byte[] bArr5 = cr;
                outputStream.write(bArr5);
                outputStream.write(bArr5);
            }
            while (true) {
                if (i10 < base64.length) {
                    int i12 = i10 + 64;
                    if (i12 >= base64.length) {
                        outputStream.write(base64, i10, base64.length - i10);
                        outputStream.write(cr);
                        break;
                    }
                    outputStream.write(base64, i10, 64);
                    outputStream.write(cr);
                    i10 = i12;
                } else {
                    break;
                }
            }
            outputStream.write(getEnd());
            outputStream.write(cr);
        } catch (Exception unused) {
        }
    }

    public void writePrivateKey(String str) throws FileNotFoundException, IOException {
        writePrivateKey(str, (byte[]) null);
    }

    public void writePrivateKey(String str, byte[] bArr) throws FileNotFoundException, IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        writePrivateKey((OutputStream) fileOutputStream, bArr);
        fileOutputStream.close();
    }

    public void writePublicKey(OutputStream outputStream, String str) {
        byte[] publicKeyBlob = getPublicKeyBlob();
        byte[] base64 = Util.toBase64(publicKeyBlob, 0, publicKeyBlob.length);
        try {
            outputStream.write(getKeyTypeName());
            outputStream.write(space);
            outputStream.write(base64, 0, base64.length);
            outputStream.write(space);
            outputStream.write(Util.str2byte(str));
            outputStream.write(cr);
        } catch (Exception unused) {
        }
    }

    public void writePublicKey(String str, String str2) throws FileNotFoundException, IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        writePublicKey((OutputStream) fileOutputStream, str2);
        fileOutputStream.close();
    }

    public void writeSECSHPublicKey(OutputStream outputStream, String str) {
        byte[] publicKeyBlob = getPublicKeyBlob();
        int i10 = 0;
        byte[] base64 = Util.toBase64(publicKeyBlob, 0, publicKeyBlob.length);
        try {
            outputStream.write(Util.str2byte("---- BEGIN SSH2 PUBLIC KEY ----"));
            byte[] bArr = cr;
            outputStream.write(bArr);
            outputStream.write(Util.str2byte("Comment: \"" + str + "\""));
            outputStream.write(bArr);
            while (i10 < base64.length) {
                int i11 = 70;
                if (base64.length - i10 < 70) {
                    i11 = base64.length - i10;
                }
                outputStream.write(base64, i10, i11);
                outputStream.write(cr);
                i10 += i11;
            }
            outputStream.write(Util.str2byte("---- END SSH2 PUBLIC KEY ----"));
            outputStream.write(cr);
        } catch (Exception unused) {
        }
    }

    public void writeSECSHPublicKey(String str, String str2) throws FileNotFoundException, IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        writeSECSHPublicKey((OutputStream) fileOutputStream, str2);
        fileOutputStream.close();
    }

    /* access modifiers changed from: package-private */
    public int writeSEQUENCE(byte[] bArr, int i10, int i11) {
        bArr[i10] = 48;
        return writeLength(bArr, i10 + 1, i11);
    }
}
