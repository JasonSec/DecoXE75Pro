package com.jcraft.jsch;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintStream;

public abstract class KeyExchange {
    static final int PROPOSAL_COMP_ALGS_CTOS = 6;
    static final int PROPOSAL_COMP_ALGS_STOC = 7;
    static final int PROPOSAL_ENC_ALGS_CTOS = 2;
    static final int PROPOSAL_ENC_ALGS_STOC = 3;
    static final int PROPOSAL_KEX_ALGS = 0;
    static final int PROPOSAL_LANG_CTOS = 8;
    static final int PROPOSAL_LANG_STOC = 9;
    static final int PROPOSAL_MAC_ALGS_CTOS = 4;
    static final int PROPOSAL_MAC_ALGS_STOC = 5;
    static final int PROPOSAL_MAX = 10;
    static final int PROPOSAL_SERVER_HOST_KEY_ALGS = 1;
    public static final int STATE_END = 0;
    static String enc_c2s = "blowfish-cbc";
    static String enc_s2c = "blowfish-cbc";
    static String kex = "diffie-hellman-group1-sha1";
    static String lang_c2s = "";
    static String lang_s2c = "";
    static String mac_c2s = "hmac-md5";
    static String mac_s2c = "hmac-md5";
    static String server_host_key = "ssh-rsa,ssh-dss";
    protected final int DSS = 1;
    protected final int ECDSA = 2;
    protected byte[] H = null;
    protected byte[] K = null;
    protected byte[] K_S = null;
    protected final int RSA = 0;
    private String key_alg_name = "";
    protected Session session = null;
    protected HASH sha = null;
    private int type = 0;

    protected static String[] guess(byte[] bArr, byte[] bArr2) {
        String[] strArr = new String[10];
        Buffer buffer = new Buffer(bArr);
        buffer.setOffSet(17);
        Buffer buffer2 = new Buffer(bArr2);
        buffer2.setOffSet(17);
        if (JSch.getLogger().isEnabled(1)) {
            for (int i10 = 0; i10 < 10; i10++) {
                JSch.getLogger().log(1, "kex: server: " + Util.byte2str(buffer.getString()));
            }
            for (int i11 = 0; i11 < 10; i11++) {
                JSch.getLogger().log(1, "kex: client: " + Util.byte2str(buffer2.getString()));
            }
            buffer.setOffSet(17);
            buffer2.setOffSet(17);
        }
        for (int i12 = 0; i12 < 10; i12++) {
            byte[] string = buffer.getString();
            byte[] string2 = buffer2.getString();
            int i13 = 0;
            int i14 = 0;
            while (true) {
                if (i13 >= string2.length) {
                    break;
                }
                while (i13 < string2.length && string2[i13] != 44) {
                    i13++;
                }
                if (i14 == i13) {
                    return null;
                }
                String byte2str = Util.byte2str(string2, i14, i13 - i14);
                int i15 = 0;
                int i16 = 0;
                while (i15 < string.length) {
                    while (i15 < string.length && string[i15] != 44) {
                        i15++;
                    }
                    if (i16 == i15) {
                        return null;
                    }
                    if (byte2str.equals(Util.byte2str(string, i16, i15 - i16))) {
                        strArr[i12] = byte2str;
                        break;
                    }
                    i16 = i15 + 1;
                    i15 = i16;
                }
                i14 = i13 + 1;
                i13 = i14;
            }
            if (i13 == 0) {
                strArr[i12] = "";
            } else if (strArr[i12] == null) {
                return null;
            }
        }
        if (JSch.getLogger().isEnabled(1)) {
            JSch.getLogger().log(1, "kex: server->client " + strArr[3] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + strArr[5] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + strArr[7]);
            JSch.getLogger().log(1, "kex: client->server " + strArr[2] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + strArr[4] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + strArr[6]);
        }
        return strArr;
    }

    public String getFingerPrint() {
        HASH hash;
        try {
            hash = (HASH) Class.forName(this.session.getConfig("md5")).newInstance();
        } catch (Exception e10) {
            PrintStream printStream = System.err;
            printStream.println("getFingerPrint: " + e10);
            hash = null;
        }
        return Util.getFingerPrint(hash, getHostKey());
    }

    /* access modifiers changed from: package-private */
    public byte[] getH() {
        return this.H;
    }

    /* access modifiers changed from: package-private */
    public HASH getHash() {
        return this.sha;
    }

    /* access modifiers changed from: package-private */
    public byte[] getHostKey() {
        return this.K_S;
    }

    /* access modifiers changed from: package-private */
    public byte[] getK() {
        return this.K;
    }

    public String getKeyAlgorithName() {
        return this.key_alg_name;
    }

    public String getKeyType() {
        int i10 = this.type;
        return i10 == 1 ? "DSA" : i10 == 0 ? "RSA" : "ECDSA";
    }

    public abstract int getState();

    public abstract void init(Session session2, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception;

    public abstract boolean next(Buffer buffer) throws Exception;

    /* access modifiers changed from: protected */
    public byte[] normalize(byte[] bArr) {
        if (bArr.length <= 1 || bArr[0] != 0 || (bArr[1] & 128) != 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        return normalize(bArr2);
    }

    /* JADX WARNING: type inference failed for: r10v37, types: [com.jcraft.jsch.Signature, com.jcraft.jsch.SignatureDSA] */
    /* JADX WARNING: type inference failed for: r10v42 */
    /* JADX WARNING: type inference failed for: r10v47, types: [com.jcraft.jsch.Signature, com.jcraft.jsch.SignatureDSA] */
    /* JADX WARNING: type inference failed for: r10v63, types: [com.jcraft.jsch.Signature, com.jcraft.jsch.SignatureRSA] */
    /* JADX WARNING: type inference failed for: r10v68 */
    /* JADX WARNING: type inference failed for: r10v73, types: [com.jcraft.jsch.Signature, com.jcraft.jsch.SignatureRSA] */
    /* JADX WARNING: type inference failed for: r10v74 */
    /* JADX WARNING: type inference failed for: r10v75 */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 4 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean verify(java.lang.String r10, byte[] r11, int r12, byte[] r13) throws java.lang.Exception {
        /*
            r9 = this;
            java.lang.String r0 = "ssh-rsa"
            boolean r0 = r10.equals(r0)
            r1 = 0
            r2 = 65280(0xff00, float:9.1477E-41)
            r3 = 16711680(0xff0000, float:2.3418052E-38)
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r5 = 1
            r6 = 0
            if (r0 == 0) goto L_0x00ad
            r9.type = r6
            r9.key_alg_name = r10
            int r10 = r12 + 1
            byte r12 = r11[r12]
            int r12 = r12 << 24
            r12 = r12 & r4
            int r0 = r10 + 1
            byte r10 = r11[r10]
            int r10 = r10 << 16
            r10 = r10 & r3
            r10 = r10 | r12
            int r12 = r0 + 1
            byte r0 = r11[r0]
            int r0 = r0 << 8
            r0 = r0 & r2
            r10 = r10 | r0
            int r0 = r12 + 1
            byte r12 = r11[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r10 = r10 | r12
            byte[] r12 = new byte[r10]
            java.lang.System.arraycopy(r11, r0, r12, r6, r10)
            int r0 = r0 + r10
            int r10 = r0 + 1
            byte r0 = r11[r0]
            int r0 = r0 << 24
            r0 = r0 & r4
            int r4 = r10 + 1
            byte r10 = r11[r10]
            int r10 = r10 << 16
            r10 = r10 & r3
            r10 = r10 | r0
            int r0 = r4 + 1
            byte r3 = r11[r4]
            int r3 = r3 << 8
            r2 = r2 & r3
            r10 = r10 | r2
            int r2 = r0 + 1
            byte r0 = r11[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r10 = r10 | r0
            byte[] r0 = new byte[r10]
            java.lang.System.arraycopy(r11, r2, r0, r6, r10)
            com.jcraft.jsch.Session r10 = r9.session     // Catch:{ Exception -> 0x0076 }
            java.lang.String r11 = "signature.rsa"
            java.lang.String r10 = r10.getConfig(r11)     // Catch:{ Exception -> 0x0076 }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ Exception -> 0x0076 }
            java.lang.Object r10 = r10.newInstance()     // Catch:{ Exception -> 0x0076 }
            com.jcraft.jsch.SignatureRSA r10 = (com.jcraft.jsch.SignatureRSA) r10     // Catch:{ Exception -> 0x0076 }
            r10.init()     // Catch:{ Exception -> 0x0073 }
            goto L_0x007d
        L_0x0073:
            r11 = move-exception
            r1 = r10
            goto L_0x0077
        L_0x0076:
            r11 = move-exception
        L_0x0077:
            java.io.PrintStream r10 = java.lang.System.err
            r10.println(r11)
            r10 = r1
        L_0x007d:
            r10.setPubKey(r12, r0)
            byte[] r11 = r9.H
            r10.update(r11)
            boolean r6 = r10.verify(r13)
            com.jcraft.jsch.Logger r10 = com.jcraft.jsch.JSch.getLogger()
            boolean r10 = r10.isEnabled(r5)
            if (r10 == 0) goto L_0x022c
            com.jcraft.jsch.Logger r10 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "ssh_rsa_verify: signature "
        L_0x009e:
            r11.append(r12)
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            r10.log(r5, r11)
            goto L_0x022c
        L_0x00ad:
            java.lang.String r0 = "ssh-dss"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L_0x018b
            r9.type = r5
            r9.key_alg_name = r10
            int r10 = r12 + 1
            byte r12 = r11[r12]
            int r12 = r12 << 24
            r12 = r12 & r4
            int r0 = r10 + 1
            byte r10 = r11[r10]
            int r10 = r10 << 16
            r10 = r10 & r3
            r10 = r10 | r12
            int r12 = r0 + 1
            byte r0 = r11[r0]
            int r0 = r0 << 8
            r0 = r0 & r2
            r10 = r10 | r0
            int r0 = r12 + 1
            byte r12 = r11[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r10 = r10 | r12
            byte[] r12 = new byte[r10]
            java.lang.System.arraycopy(r11, r0, r12, r6, r10)
            int r0 = r0 + r10
            int r10 = r0 + 1
            byte r0 = r11[r0]
            int r0 = r0 << 24
            r0 = r0 & r4
            int r7 = r10 + 1
            byte r10 = r11[r10]
            int r10 = r10 << 16
            r10 = r10 & r3
            r10 = r10 | r0
            int r0 = r7 + 1
            byte r7 = r11[r7]
            int r7 = r7 << 8
            r7 = r7 & r2
            r10 = r10 | r7
            int r7 = r0 + 1
            byte r0 = r11[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r10 = r10 | r0
            byte[] r0 = new byte[r10]
            java.lang.System.arraycopy(r11, r7, r0, r6, r10)
            int r7 = r7 + r10
            int r10 = r7 + 1
            byte r7 = r11[r7]
            int r7 = r7 << 24
            r7 = r7 & r4
            int r8 = r10 + 1
            byte r10 = r11[r10]
            int r10 = r10 << 16
            r10 = r10 & r3
            r10 = r10 | r7
            int r7 = r8 + 1
            byte r8 = r11[r8]
            int r8 = r8 << 8
            r8 = r8 & r2
            r10 = r10 | r8
            int r8 = r7 + 1
            byte r7 = r11[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r10 = r10 | r7
            byte[] r7 = new byte[r10]
            java.lang.System.arraycopy(r11, r8, r7, r6, r10)
            int r8 = r8 + r10
            int r10 = r8 + 1
            byte r8 = r11[r8]
            int r8 = r8 << 24
            r4 = r4 & r8
            int r8 = r10 + 1
            byte r10 = r11[r10]
            int r10 = r10 << 16
            r10 = r10 & r3
            r10 = r10 | r4
            int r3 = r8 + 1
            byte r4 = r11[r8]
            int r4 = r4 << 8
            r2 = r2 & r4
            r10 = r10 | r2
            int r2 = r3 + 1
            byte r3 = r11[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r10 = r10 | r3
            byte[] r3 = new byte[r10]
            java.lang.System.arraycopy(r11, r2, r3, r6, r10)
            com.jcraft.jsch.Session r10 = r9.session     // Catch:{ Exception -> 0x0161 }
            java.lang.String r11 = "signature.dss"
            java.lang.String r10 = r10.getConfig(r11)     // Catch:{ Exception -> 0x0161 }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ Exception -> 0x0161 }
            java.lang.Object r10 = r10.newInstance()     // Catch:{ Exception -> 0x0161 }
            com.jcraft.jsch.SignatureDSA r10 = (com.jcraft.jsch.SignatureDSA) r10     // Catch:{ Exception -> 0x0161 }
            r10.init()     // Catch:{ Exception -> 0x015e }
            goto L_0x0168
        L_0x015e:
            r11 = move-exception
            r1 = r10
            goto L_0x0162
        L_0x0161:
            r11 = move-exception
        L_0x0162:
            java.io.PrintStream r10 = java.lang.System.err
            r10.println(r11)
            r10 = r1
        L_0x0168:
            r10.setPubKey(r3, r12, r0, r7)
            byte[] r11 = r9.H
            r10.update(r11)
            boolean r6 = r10.verify(r13)
            com.jcraft.jsch.Logger r10 = com.jcraft.jsch.JSch.getLogger()
            boolean r10 = r10.isEnabled(r5)
            if (r10 == 0) goto L_0x022c
            com.jcraft.jsch.Logger r10 = com.jcraft.jsch.JSch.getLogger()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "ssh_dss_verify: signature "
            goto L_0x009e
        L_0x018b:
            java.lang.String r0 = "ecdsa-sha2-nistp256"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x01ad
            java.lang.String r0 = "ecdsa-sha2-nistp384"
            boolean r0 = r10.equals(r0)
            if (r0 != 0) goto L_0x01ad
            java.lang.String r0 = "ecdsa-sha2-nistp521"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L_0x01a4
            goto L_0x01ad
        L_0x01a4:
            java.io.PrintStream r10 = java.lang.System.err
            java.lang.String r11 = "unknown alg"
            r10.println(r11)
            goto L_0x022c
        L_0x01ad:
            r0 = 2
            r9.type = r0
            r9.key_alg_name = r10
            int r7 = r12 + 1
            byte r12 = r11[r12]
            int r12 = r12 << 24
            r12 = r12 & r4
            int r8 = r7 + 1
            byte r7 = r11[r7]
            int r7 = r7 << 16
            r7 = r7 & r3
            r12 = r12 | r7
            int r7 = r8 + 1
            byte r8 = r11[r8]
            int r8 = r8 << 8
            r8 = r8 & r2
            r12 = r12 | r8
            int r8 = r7 + 1
            byte r7 = r11[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r12 = r12 | r7
            byte[] r7 = new byte[r12]
            java.lang.System.arraycopy(r11, r8, r7, r6, r12)
            int r8 = r8 + r12
            int r12 = r8 + 1
            byte r7 = r11[r8]
            int r7 = r7 << 24
            r4 = r4 & r7
            int r7 = r12 + 1
            byte r12 = r11[r12]
            int r12 = r12 << 16
            r12 = r12 & r3
            r12 = r12 | r4
            int r3 = r7 + 1
            byte r4 = r11[r7]
            int r4 = r4 << 8
            r2 = r2 & r4
            r12 = r12 | r2
            int r2 = r3 + 1
            byte r3 = r11[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r12 = r12 | r3
            int r2 = r2 + r5
            int r12 = r12 - r5
            int r12 = r12 / r0
            byte[] r0 = new byte[r12]
            java.lang.System.arraycopy(r11, r2, r0, r6, r12)
            int r2 = r2 + r12
            byte[] r3 = new byte[r12]
            java.lang.System.arraycopy(r11, r2, r3, r6, r12)
            com.jcraft.jsch.Session r11 = r9.session     // Catch:{ Exception -> 0x0219 }
            java.lang.String r10 = r11.getConfig(r10)     // Catch:{ Exception -> 0x0219 }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ Exception -> 0x0219 }
            java.lang.Object r10 = r10.newInstance()     // Catch:{ Exception -> 0x0219 }
            com.jcraft.jsch.SignatureECDSA r10 = (com.jcraft.jsch.SignatureECDSA) r10     // Catch:{ Exception -> 0x0219 }
            r10.init()     // Catch:{ Exception -> 0x0216 }
            goto L_0x0220
        L_0x0216:
            r11 = move-exception
            r1 = r10
            goto L_0x021a
        L_0x0219:
            r11 = move-exception
        L_0x021a:
            java.io.PrintStream r10 = java.lang.System.err
            r10.println(r11)
            r10 = r1
        L_0x0220:
            r10.setPubKey(r0, r3)
            byte[] r11 = r9.H
            r10.update(r11)
            boolean r6 = r10.verify(r13)
        L_0x022c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.KeyExchange.verify(java.lang.String, byte[], int, byte[]):boolean");
    }
}
