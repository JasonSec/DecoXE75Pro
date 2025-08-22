package org.apache.commons.net.smtp;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLContext;
import org.apache.commons.net.util.a;
import zl.c;

public class AuthenticatingSMTPClient extends f {

    public enum AUTH_METHOD {
        PLAIN,
        CRAM_MD5,
        LOGIN,
        XOAUTH;

        public static final String getAuthName(AUTH_METHOD auth_method) {
            if (auth_method.equals(PLAIN)) {
                return "PLAIN";
            }
            if (auth_method.equals(CRAM_MD5)) {
                return "CRAM-MD5";
            }
            if (auth_method.equals(LOGIN)) {
                return "LOGIN";
            }
            if (auth_method.equals(XOAUTH)) {
                return "XOAUTH";
            }
            return null;
        }
    }

    public AuthenticatingSMTPClient() {
    }

    public AuthenticatingSMTPClient(String str) {
        super(str);
    }

    public AuthenticatingSMTPClient(String str, String str2) {
        super(str, false, str2);
    }

    public AuthenticatingSMTPClient(String str, boolean z10) {
        super(str, z10);
    }

    public AuthenticatingSMTPClient(String str, boolean z10, String str2) {
        super(str, z10, str2);
    }

    public AuthenticatingSMTPClient(boolean z10, SSLContext sSLContext) {
        super(z10, sSLContext);
    }

    private String g1(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            byte b11 = b10 & 255;
            if (b11 <= 15) {
                sb2.append("0");
            }
            sb2.append(Integer.toHexString(b11));
        }
        return sb2.toString();
    }

    public boolean h1(AUTH_METHOD auth_method, String str, String str2) throws IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidKeySpecException {
        if (!e.d(u0(14, AUTH_METHOD.getAuthName(auth_method)))) {
            return false;
        }
        if (auth_method.equals(AUTH_METHOD.PLAIN)) {
            return e.c(v0(a.r(("\u0000" + str + "\u0000" + str2).getBytes(q()))));
        } else if (auth_method.equals(AUTH_METHOD.CRAM_MD5)) {
            byte[] f10 = a.f(g0().substring(4).trim());
            Mac instance = Mac.getInstance(c.f98605m);
            instance.init(new SecretKeySpec(str2.getBytes(q()), c.f98605m));
            byte[] bytes = g1(instance.doFinal(f10)).getBytes(q());
            byte[] bytes2 = str.getBytes(q());
            byte[] bArr = new byte[(bytes2.length + 1 + bytes.length)];
            System.arraycopy(bytes2, 0, bArr, 0, bytes2.length);
            bArr[bytes2.length] = 32;
            System.arraycopy(bytes, 0, bArr, bytes2.length + 1, bytes.length);
            return e.c(v0(a.r(bArr)));
        } else if (auth_method.equals(AUTH_METHOD.LOGIN)) {
            if (!e.d(v0(a.r(str.getBytes(q()))))) {
                return false;
            }
            return e.c(v0(a.r(str2.getBytes(q()))));
        } else if (auth_method.equals(AUTH_METHOD.XOAUTH)) {
            return e.d(v0(a.r(str.getBytes(q()))));
        } else {
            return false;
        }
    }

    public int i1(String str) throws IOException {
        return u0(15, str);
    }

    public boolean j1() throws IOException {
        String hostName = x().getHostName();
        if (hostName == null) {
            return false;
        }
        return e.c(i1(hostName));
    }

    public boolean k1(String str) throws IOException {
        return e.c(i1(str));
    }

    public int[] l1() {
        String substring = g0().substring(4);
        String[] split = substring.substring(0, substring.indexOf(32)).split("\\.");
        int[] iArr = new int[split.length];
        for (int i10 = 0; i10 < split.length; i10++) {
            iArr[i10] = Integer.parseInt(split[i10]);
        }
        return iArr;
    }
}
