package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

final class s {

    /* renamed from: a  reason: collision with root package name */
    private static final int f10750a = 1024;

    /* renamed from: b  reason: collision with root package name */
    private static final int f10751b = 16384;

    /* renamed from: c  reason: collision with root package name */
    private static final float f10752c = 0.5f;

    /* renamed from: d  reason: collision with root package name */
    private static final ThreadLocal<SoftReference<byte[]>> f10753d = new ThreadLocal<>();

    /* renamed from: e  reason: collision with root package name */
    private static final Class<?> f10754e;

    /* renamed from: f  reason: collision with root package name */
    private static final long f10755f;

    static {
        Class<?> f10 = f("java.io.FileOutputStream");
        f10754e = f10;
        f10755f = c(f10);
    }

    private s() {
    }

    static void a() {
        f10753d.set((Object) null);
    }

    private static byte[] b() {
        SoftReference softReference = f10753d.get();
        if (softReference == null) {
            return null;
        }
        return (byte[]) softReference.get();
    }

    private static long c(Class<?> cls) {
        if (cls == null) {
            return -1;
        }
        try {
            if (y3.S()) {
                return y3.W(cls.getDeclaredField("channel"));
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    private static byte[] d(int i10) {
        int max = Math.max(i10, 1024);
        byte[] b10 = b();
        if (b10 == null || e(max, b10.length)) {
            b10 = new byte[max];
            if (max <= 16384) {
                g(b10);
            }
        }
        return b10;
    }

    private static boolean e(int i10, int i11) {
        return i11 < i10 && ((float) i11) < ((float) i10) * 0.5f;
    }

    private static Class<?> f(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private static void g(byte[] bArr) {
        f10753d.set(new SoftReference(bArr));
    }

    static void h(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        int position = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!i(byteBuffer, outputStream)) {
                byte[] d10 = d(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int min = Math.min(byteBuffer.remaining(), d10.length);
                    byteBuffer.get(d10, 0, min);
                    outputStream.write(d10, 0, min);
                }
            }
        } finally {
            byteBuffer.position(position);
        }
    }

    private static boolean i(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        long j10 = f10755f;
        if (j10 < 0 || !f10754e.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (WritableByteChannel) y3.O(outputStream, j10);
        } catch (ClassCastException unused) {
            writableByteChannel = null;
        }
        if (writableByteChannel == null) {
            return false;
        }
        writableByteChannel.write(byteBuffer);
        return true;
    }
}
