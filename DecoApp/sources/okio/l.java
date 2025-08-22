package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class l extends g {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final MessageDigest f94311b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Mac f94312c;

    private l(x xVar, String str) {
        super(xVar);
        try {
            this.f94311b = MessageDigest.getInstance(str);
            this.f94312c = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private l(x xVar, ByteString byteString, String str) {
        super(xVar);
        try {
            Mac instance = Mac.getInstance(str);
            this.f94312c = instance;
            instance.init(new SecretKeySpec(byteString.toByteArray(), str));
            this.f94311b = null;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static l e(x xVar, ByteString byteString) {
        return new l(xVar, byteString, "HmacSHA1");
    }

    public static l g(x xVar, ByteString byteString) {
        return new l(xVar, byteString, "HmacSHA256");
    }

    public static l h(x xVar, ByteString byteString) {
        return new l(xVar, byteString, "HmacSHA512");
    }

    public static l j(x xVar) {
        return new l(xVar, "MD5");
    }

    public static l l(x xVar) {
        return new l(xVar, "SHA-1");
    }

    public static l m(x xVar) {
        return new l(xVar, "SHA-256");
    }

    public static l q(x xVar) {
        return new l(xVar, "SHA-512");
    }

    public void R0(c cVar, long j10) throws IOException {
        b0.b(cVar.f94277b, 0, j10);
        v vVar = cVar.f94276a;
        long j11 = 0;
        while (j11 < j10) {
            int min = (int) Math.min(j10 - j11, (long) (vVar.f94360c - vVar.f94359b));
            MessageDigest messageDigest = this.f94311b;
            if (messageDigest != null) {
                messageDigest.update(vVar.f94358a, vVar.f94359b, min);
            } else {
                this.f94312c.update(vVar.f94358a, vVar.f94359b, min);
            }
            j11 += (long) min;
            vVar = vVar.f94363f;
        }
        super.R0(cVar, j10);
    }

    public final ByteString c() {
        MessageDigest messageDigest = this.f94311b;
        return ByteString.of(messageDigest != null ? messageDigest.digest() : this.f94312c.doFinal());
    }
}
