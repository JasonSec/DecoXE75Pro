package org.apache.commons.net.imap;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLContext;
import org.apache.commons.net.imap.IMAP;
import zl.c;

public class AuthenticatingIMAPClient extends b {

    public enum AUTH_METHOD {
        PLAIN("PLAIN"),
        CRAM_MD5("CRAM-MD5"),
        LOGIN("LOGIN"),
        XOAUTH("XOAUTH");
        
        private final String authName;

        private AUTH_METHOD(String str) {
            this.authName = str;
        }

        public final String getAuthName() {
            return this.authName;
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f95012a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                org.apache.commons.net.imap.AuthenticatingIMAPClient$AUTH_METHOD[] r0 = org.apache.commons.net.imap.AuthenticatingIMAPClient.AUTH_METHOD.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f95012a = r0
                org.apache.commons.net.imap.AuthenticatingIMAPClient$AUTH_METHOD r1 = org.apache.commons.net.imap.AuthenticatingIMAPClient.AUTH_METHOD.PLAIN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f95012a     // Catch:{ NoSuchFieldError -> 0x001d }
                org.apache.commons.net.imap.AuthenticatingIMAPClient$AUTH_METHOD r1 = org.apache.commons.net.imap.AuthenticatingIMAPClient.AUTH_METHOD.CRAM_MD5     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f95012a     // Catch:{ NoSuchFieldError -> 0x0028 }
                org.apache.commons.net.imap.AuthenticatingIMAPClient$AUTH_METHOD r1 = org.apache.commons.net.imap.AuthenticatingIMAPClient.AUTH_METHOD.LOGIN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f95012a     // Catch:{ NoSuchFieldError -> 0x0033 }
                org.apache.commons.net.imap.AuthenticatingIMAPClient$AUTH_METHOD r1 = org.apache.commons.net.imap.AuthenticatingIMAPClient.AUTH_METHOD.XOAUTH     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.imap.AuthenticatingIMAPClient.a.<clinit>():void");
        }
    }

    public AuthenticatingIMAPClient() {
        this("TLS", false);
    }

    public AuthenticatingIMAPClient(String str) {
        this(str, false);
    }

    public AuthenticatingIMAPClient(String str, boolean z10) {
        this(str, z10, (SSLContext) null);
    }

    public AuthenticatingIMAPClient(String str, boolean z10, SSLContext sSLContext) {
        super(str, z10, sSLContext);
    }

    public AuthenticatingIMAPClient(SSLContext sSLContext) {
        this(false, sSLContext);
    }

    public AuthenticatingIMAPClient(boolean z10) {
        this("TLS", z10);
    }

    public AuthenticatingIMAPClient(boolean z10, SSLContext sSLContext) {
        this("TLS", z10, sSLContext);
    }

    private String e1(byte[] bArr) {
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

    public boolean f1(AUTH_METHOD auth_method, String str, String str2) throws IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidKeySpecException {
        if (!a.d(k0(IMAPCommand.AUTHENTICATE, auth_method.getAuthName()))) {
            return false;
        }
        int i10 = a.f95012a[auth_method.ordinal()];
        if (i10 == 1) {
            int m02 = m0(org.apache.commons.net.util.a.r(("\u0000" + str + "\u0000" + str2).getBytes(q())));
            if (m02 == 0) {
                o0(IMAP.IMAPState.AUTH_STATE);
            }
            return m02 == 0;
        } else if (i10 == 2) {
            byte[] f10 = org.apache.commons.net.util.a.f(e0().substring(2).trim());
            Mac instance = Mac.getInstance(c.f98605m);
            instance.init(new SecretKeySpec(str2.getBytes(q()), c.f98605m));
            byte[] bytes = e1(instance.doFinal(f10)).getBytes(q());
            byte[] bytes2 = str.getBytes(q());
            byte[] bArr = new byte[(bytes2.length + 1 + bytes.length)];
            System.arraycopy(bytes2, 0, bArr, 0, bytes2.length);
            bArr[bytes2.length] = 32;
            System.arraycopy(bytes, 0, bArr, bytes2.length + 1, bytes.length);
            int m03 = m0(org.apache.commons.net.util.a.r(bArr));
            if (m03 == 0) {
                o0(IMAP.IMAPState.AUTH_STATE);
            }
            return m03 == 0;
        } else if (i10 != 3) {
            if (i10 != 4) {
                return false;
            }
            int m04 = m0(str);
            if (m04 == 0) {
                o0(IMAP.IMAPState.AUTH_STATE);
            }
            return m04 == 0;
        } else if (m0(org.apache.commons.net.util.a.r(str.getBytes(q()))) != 3) {
            return false;
        } else {
            int m05 = m0(org.apache.commons.net.util.a.r(str2.getBytes(q())));
            if (m05 == 0) {
                o0(IMAP.IMAPState.AUTH_STATE);
            }
            return m05 == 0;
        }
    }

    public boolean g1(AUTH_METHOD auth_method, String str, String str2) throws IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidKeySpecException {
        return f1(auth_method, str, str2);
    }
}
