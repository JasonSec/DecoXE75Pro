package androidx.emoji2.text;

import android.content.res.AssetManager;
import androidx.annotation.AnyThread;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.flatbuffer.o;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.z0;

@RequiresApi(19)
@AnyThread
@RestrictTo({RestrictTo.Scope.LIBRARY})
class m {

    /* renamed from: a  reason: collision with root package name */
    private static final int f11368a = 1164798569;

    /* renamed from: b  reason: collision with root package name */
    private static final int f11369b = 1701669481;

    /* renamed from: c  reason: collision with root package name */
    private static final int f11370c = 1835365473;

    private static class a implements d {
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        private final ByteBuffer f11371c;

        a(@NonNull ByteBuffer byteBuffer) {
            this.f11371c = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        public int a() throws IOException {
            return this.f11371c.getInt();
        }

        public void b(int i10) throws IOException {
            ByteBuffer byteBuffer = this.f11371c;
            byteBuffer.position(byteBuffer.position() + i10);
        }

        public long c() throws IOException {
            return m.e(this.f11371c.getInt());
        }

        public long getPosition() {
            return (long) this.f11371c.position();
        }

        public int readUnsignedShort() throws IOException {
            return m.f(this.f11371c.getShort());
        }
    }

    private static class b implements d {
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        private final byte[] f11372c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        private final ByteBuffer f11373d;
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        private final InputStream f11374e;

        /* renamed from: f  reason: collision with root package name */
        private long f11375f = 0;

        b(@NonNull InputStream inputStream) {
            this.f11374e = inputStream;
            byte[] bArr = new byte[4];
            this.f11372c = bArr;
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            this.f11373d = wrap;
            wrap.order(ByteOrder.BIG_ENDIAN);
        }

        private void d(@IntRange(from = 0, to = 4) int i10) throws IOException {
            if (this.f11374e.read(this.f11372c, 0, i10) == i10) {
                this.f11375f += (long) i10;
                return;
            }
            throw new IOException("read failed");
        }

        public int a() throws IOException {
            this.f11373d.position(0);
            d(4);
            return this.f11373d.getInt();
        }

        public void b(int i10) throws IOException {
            while (i10 > 0) {
                int skip = (int) this.f11374e.skip((long) i10);
                if (skip >= 1) {
                    i10 -= skip;
                    this.f11375f += (long) skip;
                } else {
                    throw new IOException("Skip didn't move at least 1 byte forward");
                }
            }
        }

        public long c() throws IOException {
            this.f11373d.position(0);
            d(4);
            return m.e(this.f11373d.getInt());
        }

        public long getPosition() {
            return this.f11375f;
        }

        public int readUnsignedShort() throws IOException {
            this.f11373d.position(0);
            d(2);
            return m.f(this.f11373d.getShort());
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        private final long f11376a;

        /* renamed from: b  reason: collision with root package name */
        private final long f11377b;

        c(long j10, long j11) {
            this.f11376a = j10;
            this.f11377b = j11;
        }

        /* access modifiers changed from: package-private */
        public long a() {
            return this.f11377b;
        }

        /* access modifiers changed from: package-private */
        public long b() {
            return this.f11376a;
        }
    }

    private interface d {

        /* renamed from: a  reason: collision with root package name */
        public static final int f11378a = 2;

        /* renamed from: b  reason: collision with root package name */
        public static final int f11379b = 4;

        int a() throws IOException;

        void b(int i10) throws IOException;

        long c() throws IOException;

        long getPosition();

        int readUnsignedShort() throws IOException;
    }

    private m() {
    }

    private static c a(d dVar) throws IOException {
        long j10;
        dVar.b(4);
        int readUnsignedShort = dVar.readUnsignedShort();
        if (readUnsignedShort <= 100) {
            dVar.b(6);
            int i10 = 0;
            while (true) {
                if (i10 >= readUnsignedShort) {
                    j10 = -1;
                    break;
                }
                int a10 = dVar.a();
                dVar.b(4);
                j10 = dVar.c();
                dVar.b(4);
                if (f11370c == a10) {
                    break;
                }
                i10++;
            }
            if (j10 != -1) {
                dVar.b((int) (j10 - dVar.getPosition()));
                dVar.b(12);
                long c10 = dVar.c();
                for (int i11 = 0; ((long) i11) < c10; i11++) {
                    int a11 = dVar.a();
                    long c11 = dVar.c();
                    long c12 = dVar.c();
                    if (f11368a == a11 || f11369b == a11) {
                        return new c(c11 + j10, c12);
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    static o b(AssetManager assetManager, String str) throws IOException {
        InputStream open = assetManager.open(str);
        try {
            o c10 = c(open);
            if (open != null) {
                open.close();
            }
            return c10;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    static o c(InputStream inputStream) throws IOException {
        b bVar = new b(inputStream);
        c a10 = a(bVar);
        bVar.b((int) (a10.b() - bVar.getPosition()));
        ByteBuffer allocate = ByteBuffer.allocate((int) a10.a());
        int read = inputStream.read(allocate.array());
        if (((long) read) == a10.a()) {
            return o.G(allocate);
        }
        throw new IOException("Needed " + a10.a() + " bytes, got " + read);
    }

    static o d(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position((int) a(new a(duplicate)).b());
        return o.G(duplicate);
    }

    static long e(int i10) {
        return ((long) i10) & 4294967295L;
    }

    static int f(short s10) {
        return s10 & z0.f92958d;
    }
}
