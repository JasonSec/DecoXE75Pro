package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class m extends h {

    /* renamed from: b  reason: collision with root package name */
    private final MessageDigest f94313b;

    /* renamed from: c  reason: collision with root package name */
    private final Mac f94314c;

    private m(y yVar, String str) {
        super(yVar);
        try {
            this.f94313b = MessageDigest.getInstance(str);
            this.f94314c = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private m(y yVar, ByteString byteString, String str) {
        super(yVar);
        try {
            Mac instance = Mac.getInstance(str);
            this.f94314c = instance;
            instance.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.f94313b = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static m e(y yVar, ByteString byteString) {
        return new m(yVar, byteString, "HmacSHA1");
    }

    public static m g(y yVar, ByteString byteString) {
        return new m(yVar, byteString, "HmacSHA256");
    }

    public static m h(y yVar) {
        return new m(yVar, "MD5");
    }

    public static m j(y yVar) {
        return new m(yVar, "SHA-1");
    }

    public static m l(y yVar) {
        return new m(yVar, "SHA-256");
    }

    public long J3(c cVar, long j10) throws IOException {
        long J3 = super.J3(cVar, j10);
        if (J3 != -1) {
            long j11 = cVar.f94277b;
            long j12 = j11 - J3;
            v vVar = cVar.f94276a;
            while (j11 > j12) {
                vVar = vVar.f94364g;
                j11 -= (long) (vVar.f94360c - vVar.f94359b);
            }
            while (j11 < cVar.f94277b) {
                int i10 = (int) ((((long) vVar.f94359b) + j12) - j11);
                MessageDigest messageDigest = this.f94313b;
                if (messageDigest != null) {
                    messageDigest.update(vVar.f94358a, i10, vVar.f94360c - i10);
                } else {
                    this.f94314c.update(vVar.f94358a, i10, vVar.f94360c - i10);
                }
                j12 = ((long) (vVar.f94360c - vVar.f94359b)) + j11;
                vVar = vVar.f94363f;
                j11 = j12;
            }
        }
        return J3;
    }

    public final ByteString c() {
        MessageDigest messageDigest = this.f94313b;
        return ByteString.of(messageDigest != null ? messageDigest.digest() : this.f94314c.doFinal());
    }
}
