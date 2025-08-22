package com.tplink.tls.codec.spake2p.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.wan.b;
import java.nio.charset.StandardCharsets;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.u;
import org.bouncycastle.util.encoders.c;
import org.bouncycastle.util.encoders.h;

public class Spake2pExtraCryptBean {
    private static final char[] BASE_64 = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();
    private static final int MD5_KEY_MAX = 30000;
    private static final int[][] MD5_PERM = {new int[]{0, 6, 12}, new int[]{1, 7, 13}, new int[]{2, 8, 14}, new int[]{3, 9, 15}, new int[]{4, 10, 5}};
    private static final int MD5_SALT_MAX = 8;
    private static final int SHA256_ROUNDS_DEFAULT = 5000;
    private static final int SHA256_ROUNDS_MAX = 999999999;
    private static final int SHA256_ROUNDS_MIN = 1000;
    private static final String SHA256_ROUNDS_PREFIX = "rounds=";
    private static final int SHA256_SALT_LEN_MAX = 16;
    private static final String SHA256_SALT_PREFIX = "$5$";
    private static final String TYPE_AUTH_KEY = "password_authkey";
    private static final String TYPE_SHADOW = "password_shadow";
    private static final String TYPE_SHA_SALT = "password_sha_with_salt";
    @SerializedName("params")
    private Spake2pCredentialShadow params;
    private String type;

    public static final class Spake2pCredentialShadow {
        @SerializedName("authkey_dictionary")
        private String authDictionary;
        @SerializedName("authkey_tmpkey")
        private String authTmpKey;
        @SerializedName("passwd_id")

        /* renamed from: id  reason: collision with root package name */
        private int f57687id;
        @SerializedName("passwd_prefix")
        private String prefix;
        @SerializedName("passwd_rounds")
        private int rounds;
        @SerializedName("passwd_salt")
        private String salt;
        @SerializedName("sha_name")
        private int shaName = -1;
        @SerializedName("sha_salt")
        private String shaSalt;

        public String getAuthDictionary() {
            return this.authDictionary;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
            r1 = r2.authDictionary;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.String getAuthKey(java.lang.String r3) {
            /*
                r2 = this;
                java.lang.String r0 = r2.authTmpKey
                if (r0 == 0) goto L_0x000d
                java.lang.String r1 = r2.authDictionary
                if (r1 != 0) goto L_0x0009
                goto L_0x000d
            L_0x0009:
                java.lang.String r3 = com.tplink.tls.codec.spake2p.bo.Spake2pExtraCryptBean.authKey(r3, r0, r1)
            L_0x000d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tls.codec.spake2p.bo.Spake2pExtraCryptBean.Spake2pCredentialShadow.getAuthKey(java.lang.String):java.lang.String");
        }

        public String getAuthTmpKey() {
            return this.authTmpKey;
        }

        public int getId() {
            return this.f57687id;
        }

        public String getPrefix() {
            return this.prefix;
        }

        public int getRounds() {
            return this.rounds;
        }

        public String getSalt() {
            return this.salt;
        }

        public int getShaName() {
            return this.shaName;
        }

        public String getShaSalt() {
            return this.shaSalt;
        }

        public String getShaSalt(String str) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.shaName == 0 ? "admin" : "user");
            sb2.append(new String(c.c(this.shaSalt)));
            sb2.append(str);
            byte[] bytes = sb2.toString().getBytes(StandardCharsets.UTF_8);
            e0 e0Var = new e0();
            e0Var.update(bytes, 0, bytes.length);
            byte[] bArr = new byte[32];
            e0Var.doFinal(bArr, 0);
            return h.j(bArr);
        }

        public String getShadow(String str) {
            return isShadowMd5() ? Spake2pExtraCryptBean.md5Shadow(str, this.prefix) : isShadowSha256() ? Spake2pExtraCryptBean.sha256Shadow(str, this.prefix) : str;
        }

        public boolean isShadowMd5() {
            return this.f57687id == 1;
        }

        public boolean isShadowSha256() {
            return this.f57687id == 5;
        }

        public void setAuthDictionary(String str) {
            this.authDictionary = str;
        }

        public void setAuthTmpKey(String str) {
            this.authTmpKey = str;
        }

        public void setId(int i10) {
            this.f57687id = i10;
        }

        public void setPrefix(String str) {
            this.prefix = str;
        }

        public void setRounds(int i10) {
            this.rounds = i10;
        }

        public void setSalt(String str) {
            this.salt = str;
        }

        public void setShaName(int i10) {
            this.shaName = i10;
        }

        public void setShaSalt(String str) {
            this.shaSalt = str;
        }
    }

    /* access modifiers changed from: private */
    public static String authKey(String str, String str2, String str3) {
        char c10;
        int length = str2.length();
        int length2 = str.length();
        int length3 = str3.length();
        int max = Math.max(length, length2);
        StringBuilder sb2 = new StringBuilder(max);
        for (int i10 = 0; i10 < max; i10++) {
            char c11 = 187;
            if (i10 >= length) {
                c10 = str.charAt(i10);
            } else if (i10 >= length2) {
                c10 = 187;
                c11 = str2.charAt(i10);
            } else {
                c11 = str.charAt(i10);
                c10 = str2.charAt(i10);
            }
            sb2.append(str3.charAt((c11 ^ c10) % length3));
        }
        return sb2.toString();
    }

    private static String b64From24Bit(byte b10, byte b11, byte b12, int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = ((b10 & 255) << 16) | ((b11 & 255) << 8) | (b12 & 255);
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(BASE_64[i11 & 63]);
            i11 >>= 6;
        }
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    public static String md5Shadow(String str, String str2) {
        u uVar = new u();
        byte[] bArr = new byte[16];
        int length = str.length();
        if (length > 30000 || !str2.startsWith("$1$")) {
            return null;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        String substring = str2.substring(3);
        int indexOf = substring.indexOf(36);
        if (indexOf < 0) {
            indexOf = substring.length();
        }
        int min = Math.min(8, indexOf);
        byte[] bytes2 = substring.substring(0, min).getBytes(StandardCharsets.UTF_8);
        byte[] bytes3 = str2.substring(0, min + 3).getBytes(StandardCharsets.UTF_8);
        uVar.update(bytes, 0, bytes.length);
        uVar.update(bytes2, 0, bytes2.length);
        uVar.update(bytes, 0, bytes.length);
        uVar.doFinal(bArr, 0);
        uVar.reset();
        uVar.update(bytes, 0, bytes.length);
        uVar.update(bytes3, 0, bytes3.length);
        int i10 = length;
        while (i10 > 16) {
            uVar.update(bArr, 0, 16);
            i10 -= 16;
        }
        uVar.update(bArr, 0, i10);
        bArr[0] = 0;
        while (length > 0) {
            if ((length & 1) == 1) {
                uVar.update(bArr, 0, 1);
            } else {
                uVar.update(bytes, 0, 1);
            }
            length >>= 1;
        }
        uVar.doFinal(bArr, 0);
        for (int i11 = 0; i11 < 1000; i11++) {
            uVar.reset();
            int i12 = i11 % 2;
            if (i12 != 0) {
                uVar.update(bytes, 0, bytes.length);
            } else {
                uVar.update(bArr, 0, 16);
            }
            if (i11 % 3 != 0) {
                uVar.update(bytes2, 0, bytes2.length);
            }
            if (i11 % 7 != 0) {
                uVar.update(bytes, 0, bytes.length);
            }
            if (i12 != 0) {
                uVar.update(bArr, 0, 16);
            } else {
                uVar.update(bytes, 0, bytes.length);
            }
            uVar.doFinal(bArr, 0);
        }
        StringBuilder sb2 = new StringBuilder(new String(bytes3));
        sb2.append('$');
        for (int i13 = 0; i13 < 5; i13++) {
            int[] iArr = MD5_PERM[i13];
            sb2.append(to64((bArr[iArr[2]] & 255) | ((bArr[iArr[0]] & 255) << 16) | ((bArr[iArr[1]] & 255) << 8), 4));
        }
        sb2.append(to64(bArr[11] & 255, 2));
        return sb2.toString();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0094 A[LOOP:0: B:13:0x0092->B:14:0x0094, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c0 A[LOOP:2: B:23:0x00ba->B:25:0x00c0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00da A[LOOP:3: B:27:0x00d4->B:29:0x00da, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00fb A[LOOP:4: B:31:0x00f2->B:33:0x00fb, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0113 A[LOOP:5: B:35:0x010d->B:37:0x0113, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0163  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String sha256Shadow(java.lang.String r19, java.lang.String r20) {
        /*
            r0 = r20
            java.lang.String r1 = "$5$"
            boolean r2 = r0.startsWith(r1)
            r3 = 3
            if (r2 == 0) goto L_0x000f
            java.lang.String r0 = r0.substring(r3)
        L_0x000f:
            java.lang.String r2 = "rounds="
            boolean r4 = r0.startsWith(r2)
            r5 = 7
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L_0x0043
            java.lang.String r4 = "\\$"
            java.lang.String[] r4 = r0.split(r4)
            int r8 = r4.length
            if (r8 <= r6) goto L_0x0043
            r0 = r4[r7]
            java.lang.String r0 = r0.substring(r5)
            int r0 = java.lang.Integer.parseInt(r0)
            r8 = 999999999(0x3b9ac9ff, float:0.004723787)
            int r0 = java.lang.Math.min(r0, r8)
            r8 = 1000(0x3e8, float:1.401E-42)
            int r0 = java.lang.Math.max(r8, r0)
            r4 = r4[r6]
            r8 = r6
            r18 = r4
            r4 = r0
            r0 = r18
            goto L_0x0046
        L_0x0043:
            r4 = 5000(0x1388, float:7.006E-42)
            r8 = r7
        L_0x0046:
            r9 = 36
            int r9 = r0.indexOf(r9)
            if (r9 <= 0) goto L_0x004f
            goto L_0x0053
        L_0x004f:
            int r9 = r0.length()
        L_0x0053:
            r10 = 16
            int r9 = java.lang.Math.min(r9, r10)
            java.lang.String r0 = r0.substring(r7, r9)
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.UTF_8
            r11 = r19
            byte[] r9 = r11.getBytes(r9)
            java.nio.charset.Charset r12 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r12 = r0.getBytes(r12)
            org.bouncycastle.crypto.digests.e0 r13 = new org.bouncycastle.crypto.digests.e0
            r13.<init>()
            int r14 = r9.length
            r13.update(r9, r7, r14)
            int r14 = r12.length
            r13.update(r12, r7, r14)
            int r14 = r9.length
            r13.update(r9, r7, r14)
            r14 = 32
            byte[] r15 = new byte[r14]
            r13.doFinal(r15, r7)
            r13.reset()
            int r5 = r9.length
            r13.update(r9, r7, r5)
            int r5 = r12.length
            r13.update(r12, r7, r5)
            int r5 = r19.length()
        L_0x0092:
            if (r5 <= r14) goto L_0x009a
            r13.update(r15, r7, r14)
            int r5 = r5 + -32
            goto L_0x0092
        L_0x009a:
            r13.update(r15, r7, r5)
            int r5 = r19.length()
        L_0x00a1:
            if (r5 <= 0) goto L_0x00b3
            r16 = r5 & 1
            if (r16 == 0) goto L_0x00ab
            r13.update(r15, r7, r14)
            goto L_0x00af
        L_0x00ab:
            int r3 = r9.length
            r13.update(r9, r7, r3)
        L_0x00af:
            int r5 = r5 >> 1
            r3 = 3
            goto L_0x00a1
        L_0x00b3:
            r13.doFinal(r15, r7)
            r13.reset()
            r3 = r7
        L_0x00ba:
            int r5 = r19.length()
            if (r3 >= r5) goto L_0x00c7
            int r5 = r9.length
            r13.update(r9, r7, r5)
            int r3 = r3 + 1
            goto L_0x00ba
        L_0x00c7:
            byte[] r3 = new byte[r14]
            r13.doFinal(r3, r7)
            int r5 = r19.length()
            byte[] r9 = new byte[r5]
            r6 = r7
            r10 = r6
        L_0x00d4:
            int r7 = r19.length()
            if (r6 >= r7) goto L_0x00ed
            int r7 = r19.length()
            int r7 = r7 - r6
            int r7 = java.lang.Math.min(r14, r7)
            r11 = 0
            java.lang.System.arraycopy(r3, r11, r9, r10, r7)
            int r10 = r10 + r14
            int r6 = r6 + 32
            r11 = r19
            goto L_0x00d4
        L_0x00ed:
            r11 = 0
            r13.reset()
            r6 = r11
        L_0x00f2:
            byte r7 = r15[r11]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r10 = 16
            int r7 = r7 + r10
            if (r6 >= r7) goto L_0x0102
            int r7 = r12.length
            r13.update(r12, r11, r7)
            int r6 = r6 + 1
            goto L_0x00f2
        L_0x0102:
            r13.doFinal(r3, r11)
            int r6 = r0.length()
            byte[] r7 = new byte[r6]
            r10 = r11
            r12 = r10
        L_0x010d:
            int r11 = r0.length()
            if (r10 >= r11) goto L_0x0128
            int r11 = r0.length()
            int r11 = r11 - r10
            int r11 = java.lang.Math.min(r14, r11)
            r17 = r0
            r0 = 0
            java.lang.System.arraycopy(r3, r0, r7, r12, r11)
            int r12 = r12 + r14
            int r10 = r10 + 32
            r0 = r17
            goto L_0x010d
        L_0x0128:
            r17 = r0
            r0 = 0
            r3 = r0
        L_0x012c:
            if (r3 >= r4) goto L_0x015a
            r13.reset()
            r10 = r3 & 1
            if (r10 == 0) goto L_0x0139
            r13.update(r9, r0, r5)
            goto L_0x013c
        L_0x0139:
            r13.update(r15, r0, r14)
        L_0x013c:
            int r11 = r3 % 3
            if (r11 == 0) goto L_0x0143
            r13.update(r7, r0, r6)
        L_0x0143:
            int r11 = r3 % 7
            if (r11 == 0) goto L_0x014a
            r13.update(r9, r0, r5)
        L_0x014a:
            if (r10 == 0) goto L_0x0150
            r13.update(r15, r0, r14)
            goto L_0x0153
        L_0x0150:
            r13.update(r9, r0, r5)
        L_0x0153:
            r13.doFinal(r15, r0)
            int r3 = r3 + 1
            r0 = 0
            goto L_0x012c
        L_0x015a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            java.lang.String r1 = "$"
            if (r8 == 0) goto L_0x016c
            r0.append(r2)
            r0.append(r4)
            r0.append(r1)
        L_0x016c:
            r2 = r17
            r0.append(r2)
            r0.append(r1)
            r1 = 0
            byte r2 = r15[r1]
            r1 = 10
            byte r1 = r15[r1]
            r3 = 20
            byte r3 = r15[r3]
            r4 = 4
            java.lang.String r1 = b64From24Bit(r2, r1, r3, r4)
            r0.append(r1)
            r1 = 21
            byte r1 = r15[r1]
            r2 = 1
            byte r2 = r15[r2]
            r3 = 11
            byte r3 = r15[r3]
            java.lang.String r1 = b64From24Bit(r1, r2, r3, r4)
            r0.append(r1)
            r1 = 12
            byte r1 = r15[r1]
            r2 = 22
            byte r2 = r15[r2]
            r3 = 2
            byte r3 = r15[r3]
            java.lang.String r1 = b64From24Bit(r1, r2, r3, r4)
            r0.append(r1)
            r1 = 3
            byte r2 = r15[r1]
            r1 = 13
            byte r1 = r15[r1]
            r3 = 23
            byte r3 = r15[r3]
            java.lang.String r1 = b64From24Bit(r2, r1, r3, r4)
            r0.append(r1)
            r1 = 24
            byte r1 = r15[r1]
            byte r2 = r15[r4]
            r3 = 14
            byte r3 = r15[r3]
            java.lang.String r1 = b64From24Bit(r1, r2, r3, r4)
            r0.append(r1)
            r1 = 15
            byte r1 = r15[r1]
            r2 = 25
            byte r2 = r15[r2]
            r3 = 5
            byte r3 = r15[r3]
            java.lang.String r1 = b64From24Bit(r1, r2, r3, r4)
            r0.append(r1)
            r1 = 6
            byte r1 = r15[r1]
            r2 = 16
            byte r2 = r15[r2]
            r3 = 26
            byte r3 = r15[r3]
            java.lang.String r1 = b64From24Bit(r1, r2, r3, r4)
            r0.append(r1)
            r1 = 27
            byte r1 = r15[r1]
            r2 = 7
            byte r2 = r15[r2]
            r3 = 17
            byte r3 = r15[r3]
            java.lang.String r1 = b64From24Bit(r1, r2, r3, r4)
            r0.append(r1)
            r1 = 18
            byte r1 = r15[r1]
            r2 = 28
            byte r2 = r15[r2]
            r3 = 8
            byte r3 = r15[r3]
            java.lang.String r1 = b64From24Bit(r1, r2, r3, r4)
            r0.append(r1)
            r1 = 9
            byte r1 = r15[r1]
            r2 = 19
            byte r2 = r15[r2]
            r3 = 29
            byte r3 = r15[r3]
            java.lang.String r1 = b64From24Bit(r1, r2, r3, r4)
            r0.append(r1)
            r1 = 31
            byte r1 = r15[r1]
            r2 = 30
            byte r2 = r15[r2]
            r3 = 3
            r4 = 0
            java.lang.String r1 = b64From24Bit(r4, r1, r2, r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tls.codec.spake2p.bo.Spake2pExtraCryptBean.sha256Shadow(java.lang.String, java.lang.String):java.lang.String");
    }

    private static String to64(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                return sb2.toString();
            }
            sb2.append(BASE_64[i10 % 64]);
            i10 /= 64;
            i11 = i12;
        }
    }

    public String buildShadow(String str, String str2) {
        if (this.params != null) {
            if (TYPE_SHADOW.equalsIgnoreCase(this.type)) {
                return this.params.getShadow(str2);
            }
            if (TYPE_AUTH_KEY.equalsIgnoreCase(this.type)) {
                return this.params.getAuthKey(str2);
            }
            if (TYPE_SHA_SALT.equalsIgnoreCase(this.type)) {
                return this.params.getShaSalt(str2);
            }
        }
        if (str == null) {
            return str2;
        }
        return str + b.K + str2;
    }

    public Spake2pCredentialShadow getParams() {
        return this.params;
    }

    public String getType() {
        return this.type;
    }

    public void setParams(Spake2pCredentialShadow spake2pCredentialShadow) {
        this.params = spake2pCredentialShadow;
    }

    public void setType(String str) {
        this.type = str;
    }
}
