package org.apache.commons.net.pop3;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import zl.c;

public class ExtendedPOP3Client extends f {

    public enum AUTH_METHOD {
        PLAIN("PLAIN"),
        CRAM_MD5("CRAM-MD5");
        
        private final String methodName;

        private AUTH_METHOD(String str) {
            this.methodName = str;
        }

        public final String getAuthName() {
            return this.methodName;
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f95188a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                org.apache.commons.net.pop3.ExtendedPOP3Client$AUTH_METHOD[] r0 = org.apache.commons.net.pop3.ExtendedPOP3Client.AUTH_METHOD.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f95188a = r0
                org.apache.commons.net.pop3.ExtendedPOP3Client$AUTH_METHOD r1 = org.apache.commons.net.pop3.ExtendedPOP3Client.AUTH_METHOD.PLAIN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f95188a     // Catch:{ NoSuchFieldError -> 0x001d }
                org.apache.commons.net.pop3.ExtendedPOP3Client$AUTH_METHOD r1 = org.apache.commons.net.pop3.ExtendedPOP3Client.AUTH_METHOD.CRAM_MD5     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.pop3.ExtendedPOP3Client.a.<clinit>():void");
        }
    }

    private String P0(byte[] bArr) {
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

    public boolean Q0(AUTH_METHOD auth_method, String str, String str2) throws IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidKeySpecException {
        if (g0(13, auth_method.getAuthName()) != 2) {
            return false;
        }
        int i10 = a.f95188a[auth_method.ordinal()];
        if (i10 == 1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\u0000");
            sb2.append(str);
            sb2.append("\u0000");
            sb2.append(str2);
            return h0(new String(org.apache.commons.net.util.a.k(sb2.toString().getBytes(q())), q())) == 0;
        } else if (i10 != 2) {
            return false;
        } else {
            byte[] f10 = org.apache.commons.net.util.a.f(b0().substring(2).trim());
            Mac instance = Mac.getInstance(c.f98605m);
            instance.init(new SecretKeySpec(str2.getBytes(q()), c.f98605m));
            byte[] bytes = P0(instance.doFinal(f10)).getBytes(q());
            byte[] bytes2 = str.getBytes(q());
            byte[] bArr = new byte[(bytes2.length + 1 + bytes.length)];
            System.arraycopy(bytes2, 0, bArr, 0, bytes2.length);
            bArr[bytes2.length] = 32;
            System.arraycopy(bytes, 0, bArr, bytes2.length + 1, bytes.length);
            return h0(org.apache.commons.net.util.a.r(bArr)) == 0;
        }
    }
}
