package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SuppressJava6Requirement;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

final class WebSocketUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final FastThreadLocal<MessageDigest> MD5 = new FastThreadLocal<MessageDigest>() {
        /* access modifiers changed from: protected */
        public MessageDigest initialValue() throws Exception {
            try {
                return MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
                throw new InternalError("MD5 not supported on this platform - Outdated?");
            }
        }
    };
    private static final FastThreadLocal<MessageDigest> SHA1 = new FastThreadLocal<MessageDigest>() {
        /* access modifiers changed from: protected */
        public MessageDigest initialValue() throws Exception {
            try {
                return MessageDigest.getInstance("SHA1");
            } catch (NoSuchAlgorithmException unused) {
                throw new InternalError("SHA-1 not supported on this platform - Outdated?");
            }
        }
    };

    private WebSocketUtil() {
    }

    @SuppressJava6Requirement(reason = "Guarded with java version check")
    static String base64(byte[] bArr) {
        if (PlatformDependent.javaVersion() >= 8) {
            return Base64.getEncoder().encodeToString(bArr);
        }
        ByteBuf wrappedBuffer = Unpooled.wrappedBuffer(bArr);
        try {
            wrappedBuffer = io.netty.handler.codec.base64.Base64.encode(wrappedBuffer);
            return wrappedBuffer.toString(CharsetUtil.UTF_8);
        } catch (Throwable th2) {
            throw th2;
        } finally {
            wrappedBuffer.release();
        }
    }

    static int byteAtIndex(int i10, int i11) {
        return (i10 >> ((3 - i11) * 8)) & 255;
    }

    private static byte[] digest(FastThreadLocal<MessageDigest> fastThreadLocal, byte[] bArr) {
        MessageDigest messageDigest = fastThreadLocal.get();
        messageDigest.reset();
        return messageDigest.digest(bArr);
    }

    static byte[] md5(byte[] bArr) {
        return digest(MD5, bArr);
    }

    static byte[] randomBytes(int i10) {
        byte[] bArr = new byte[i10];
        PlatformDependent.threadLocalRandom().nextBytes(bArr);
        return bArr;
    }

    static int randomNumber(int i10, int i11) {
        return (int) (((double) i10) + (PlatformDependent.threadLocalRandom().nextDouble() * ((double) (i11 - i10))));
    }

    static byte[] sha1(byte[] bArr) {
        return digest(SHA1, bArr);
    }
}
