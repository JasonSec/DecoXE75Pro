package com.jcraft.jsch;

import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import java.io.PrintStream;

public class HostKey {
    public static final int ECDSA256 = 3;
    public static final int ECDSA384 = 4;
    public static final int ECDSA521 = 5;
    protected static final int GUESS = 0;
    public static final int SSHDSS = 1;
    public static final int SSHRSA = 2;
    static final int UNKNOWN = 6;
    private static final byte[][] names = {Util.str2byte("ssh-dss"), Util.str2byte("ssh-rsa"), Util.str2byte("ecdsa-sha2-nistp256"), Util.str2byte("ecdsa-sha2-nistp384"), Util.str2byte("ecdsa-sha2-nistp521")};
    protected String comment;
    protected String host;
    protected byte[] key;
    protected String marker;
    protected int type;

    public HostKey(String str, int i10, byte[] bArr) throws JSchException {
        this(str, i10, bArr, (String) null);
    }

    public HostKey(String str, int i10, byte[] bArr, String str2) throws JSchException {
        this("", str, i10, bArr, str2);
    }

    public HostKey(String str, String str2, int i10, byte[] bArr, String str3) throws JSchException {
        int i11;
        this.marker = str;
        this.host = str2;
        if (i10 == 0) {
            byte b10 = bArr[8];
            if (b10 == 100) {
                i11 = 1;
            } else if (b10 == 114) {
                i11 = 2;
            } else if (b10 == 97 && bArr[20] == 50) {
                i11 = 3;
            } else if (b10 == 97 && bArr[20] == 51) {
                i11 = 4;
            } else if (b10 == 97 && bArr[20] == 53) {
                i11 = 5;
            } else {
                throw new JSchException("invalid key type");
            }
            this.type = i11;
        } else {
            this.type = i10;
        }
        this.key = bArr;
        this.comment = str3;
    }

    public HostKey(String str, byte[] bArr) throws JSchException {
        this(str, 0, bArr);
    }

    private boolean isIncluded(String str) {
        String str2 = this.host;
        int length = str2.length();
        int length2 = str.length();
        int i10 = 0;
        while (i10 < length) {
            int indexOf = str2.indexOf(44, i10);
            if (indexOf == -1) {
                if (length2 != length - i10) {
                    return false;
                }
                return str2.regionMatches(true, i10, str, 0, length2);
            } else if (length2 == indexOf - i10 && str2.regionMatches(true, i10, str, 0, length2)) {
                return true;
            } else {
                i10 = indexOf + 1;
            }
        }
        return false;
    }

    protected static int name2type(String str) {
        boolean equals;
        int i10 = 0;
        do {
            byte[][] bArr = names;
            if (i10 >= bArr.length) {
                return 6;
            }
            equals = Util.byte2str(bArr[i10]).equals(str);
            i10++;
        } while (!equals);
        return i10;
    }

    public String getComment() {
        return this.comment;
    }

    public String getFingerPrint(JSch jSch) {
        HASH hash;
        try {
            hash = (HASH) Class.forName(JSch.getConfig("md5")).newInstance();
        } catch (Exception e10) {
            PrintStream printStream = System.err;
            printStream.println("getFingerPrint: " + e10);
            hash = null;
        }
        return Util.getFingerPrint(hash, this.key);
    }

    public String getHost() {
        return this.host;
    }

    public String getKey() {
        byte[] bArr = this.key;
        return Util.byte2str(Util.toBase64(bArr, 0, bArr.length));
    }

    public String getMarker() {
        return this.marker;
    }

    public String getType() {
        int i10 = this.type;
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) ? Util.byte2str(names[i10 - 1]) : AntivirusInfoType.UNKNOWN;
    }

    /* access modifiers changed from: package-private */
    public boolean isMatched(String str) {
        return isIncluded(str);
    }
}
