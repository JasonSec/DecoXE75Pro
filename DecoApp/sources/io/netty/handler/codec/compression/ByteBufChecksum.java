package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

abstract class ByteBufChecksum implements Checksum {
    private final ByteProcessor updateProcessor = new ByteProcessor() {
        public boolean process(byte b10) throws Exception {
            ByteBufChecksum.this.update(b10);
            return true;
        }
    };

    private static final class ReflectiveByteBufChecksum extends SlowByteBufChecksum {
        private final Method method;

        ReflectiveByteBufChecksum(Checksum checksum, Method method2) {
            super(checksum);
            this.method = method2;
        }

        public void update(ByteBuf byteBuf, int i10, int i11) {
            if (byteBuf.hasArray()) {
                update(byteBuf.array(), byteBuf.arrayOffset() + i10, i11);
                return;
            }
            try {
                this.method.invoke(this.checksum, new Object[]{CompressionUtil.safeNioBuffer(byteBuf, i10, i11)});
            } catch (Throwable unused) {
                throw new Error();
            }
        }
    }

    private static class SlowByteBufChecksum extends ByteBufChecksum {
        protected final Checksum checksum;

        SlowByteBufChecksum(Checksum checksum2) {
            this.checksum = checksum2;
        }

        public long getValue() {
            return this.checksum.getValue();
        }

        public void reset() {
            this.checksum.reset();
        }

        public void update(int i10) {
            this.checksum.update(i10);
        }

        public void update(byte[] bArr, int i10, int i11) {
            this.checksum.update(bArr, i10, i11);
        }
    }

    private static class ZlibChecksumMethods {
        /* access modifiers changed from: private */
        public static final Method ADLER32_UPDATE_METHOD = ByteBufChecksum.updateByteBuffer(new Adler32());
        /* access modifiers changed from: private */
        public static final Method CRC32_UPDATE_METHOD = ByteBufChecksum.updateByteBuffer(new CRC32());

        private ZlibChecksumMethods() {
        }
    }

    ByteBufChecksum() {
    }

    /* access modifiers changed from: private */
    public static Method updateByteBuffer(Checksum checksum) {
        if (PlatformDependent.javaVersion() >= 8) {
            try {
                Method declaredMethod = checksum.getClass().getDeclaredMethod("update", new Class[]{ByteBuffer.class});
                declaredMethod.invoke(checksum, new Object[]{ByteBuffer.allocate(1)});
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    static ByteBufChecksum wrapChecksum(Checksum checksum) {
        ObjectUtil.checkNotNull(checksum, "checksum");
        return checksum instanceof ByteBufChecksum ? (ByteBufChecksum) checksum : (!(checksum instanceof Adler32) || ZlibChecksumMethods.ADLER32_UPDATE_METHOD == null) ? (!(checksum instanceof CRC32) || ZlibChecksumMethods.CRC32_UPDATE_METHOD == null) ? new SlowByteBufChecksum(checksum) : new ReflectiveByteBufChecksum(checksum, ZlibChecksumMethods.CRC32_UPDATE_METHOD) : new ReflectiveByteBufChecksum(checksum, ZlibChecksumMethods.ADLER32_UPDATE_METHOD);
    }

    public void update(ByteBuf byteBuf, int i10, int i11) {
        if (byteBuf.hasArray()) {
            update(byteBuf.array(), byteBuf.arrayOffset() + i10, i11);
        } else {
            byteBuf.forEachByte(i10, i11, this.updateProcessor);
        }
    }
}
