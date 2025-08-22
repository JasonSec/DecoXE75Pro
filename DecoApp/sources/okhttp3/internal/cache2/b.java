package okhttp3.internal.cache2;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import okio.ByteString;
import okio.c;
import okio.y;
import okio.z;

final class b {

    /* renamed from: k  reason: collision with root package name */
    private static final int f93576k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static final int f93577l = 2;

    /* renamed from: m  reason: collision with root package name */
    static final ByteString f93578m = ByteString.encodeUtf8("OkHttp cache v1\n");

    /* renamed from: n  reason: collision with root package name */
    static final ByteString f93579n = ByteString.encodeUtf8("OkHttp DIRTY :(\n");

    /* renamed from: o  reason: collision with root package name */
    private static final long f93580o = 32;

    /* renamed from: a  reason: collision with root package name */
    RandomAccessFile f93581a;

    /* renamed from: b  reason: collision with root package name */
    Thread f93582b;

    /* renamed from: c  reason: collision with root package name */
    y f93583c;

    /* renamed from: d  reason: collision with root package name */
    final c f93584d = new c();

    /* renamed from: e  reason: collision with root package name */
    long f93585e;

    /* renamed from: f  reason: collision with root package name */
    boolean f93586f;

    /* renamed from: g  reason: collision with root package name */
    private final ByteString f93587g;

    /* renamed from: h  reason: collision with root package name */
    final c f93588h = new c();

    /* renamed from: i  reason: collision with root package name */
    final long f93589i;

    /* renamed from: j  reason: collision with root package name */
    int f93590j;

    class a implements y {

        /* renamed from: a  reason: collision with root package name */
        private final z f93591a = new z();

        /* renamed from: b  reason: collision with root package name */
        private a f93592b;

        /* renamed from: c  reason: collision with root package name */
        private long f93593c;

        a() {
            this.f93592b = new a(b.this.f93581a.getChannel());
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:0x002f, code lost:
            r0 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0031, code lost:
            r11 = r7 - r0.f93588h.x1();
            r13 = r1.f93593c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x003d, code lost:
            if (r13 >= r11) goto L_0x00fc;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0040, code lost:
            r0 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
            r2 = java.lang.Math.min(r2, r7 - r13);
            r1.f93594d.f93588h.l(r22, r1.f93593c - r11, r2);
            r1.f93593c += r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x0116, code lost:
            return r2;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long J3(okio.c r22, long r23) throws java.io.IOException {
            /*
                r21 = this;
                r1 = r21
                r2 = r23
                okhttp3.internal.cache2.a r0 = r1.f93592b
                if (r0 == 0) goto L_0x011a
                okhttp3.internal.cache2.b r4 = okhttp3.internal.cache2.b.this
                monitor-enter(r4)
            L_0x000b:
                long r5 = r1.f93593c     // Catch:{ all -> 0x0117 }
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x0117 }
                long r7 = r0.f93585e     // Catch:{ all -> 0x0117 }
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                r6 = 2
                r9 = -1
                if (r5 != 0) goto L_0x0031
                boolean r5 = r0.f93586f     // Catch:{ all -> 0x0117 }
                if (r5 == 0) goto L_0x001e
                monitor-exit(r4)     // Catch:{ all -> 0x0117 }
                return r9
            L_0x001e:
                java.lang.Thread r5 = r0.f93582b     // Catch:{ all -> 0x0117 }
                if (r5 == 0) goto L_0x0028
                okio.z r5 = r1.f93591a     // Catch:{ all -> 0x0117 }
                r5.k(r0)     // Catch:{ all -> 0x0117 }
                goto L_0x000b
            L_0x0028:
                java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0117 }
                r0.f93582b = r5     // Catch:{ all -> 0x0117 }
                monitor-exit(r4)     // Catch:{ all -> 0x0117 }
                r0 = 1
                goto L_0x0041
            L_0x0031:
                okio.c r0 = r0.f93588h     // Catch:{ all -> 0x0117 }
                long r11 = r0.x1()     // Catch:{ all -> 0x0117 }
                long r11 = r7 - r11
                long r13 = r1.f93593c     // Catch:{ all -> 0x0117 }
                int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r0 >= 0) goto L_0x00fc
                monitor-exit(r4)     // Catch:{ all -> 0x0117 }
                r0 = r6
            L_0x0041:
                r4 = 32
                if (r0 != r6) goto L_0x005e
                long r9 = r1.f93593c
                long r7 = r7 - r9
                long r2 = java.lang.Math.min(r2, r7)
                okhttp3.internal.cache2.a r9 = r1.f93592b
                long r6 = r1.f93593c
                long r10 = r6 + r4
                r12 = r22
                r13 = r2
                r9.a(r10, r12, r13)
                long r4 = r1.f93593c
                long r4 = r4 + r2
                r1.f93593c = r4
                return r2
            L_0x005e:
                r6 = 0
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00ec }
                okio.y r11 = r0.f93583c     // Catch:{ all -> 0x00ec }
                okio.c r12 = r0.f93584d     // Catch:{ all -> 0x00ec }
                long r13 = r0.f93589i     // Catch:{ all -> 0x00ec }
                long r11 = r11.J3(r12, r13)     // Catch:{ all -> 0x00ec }
                int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r0 != 0) goto L_0x0083
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00ec }
                r0.a(r7)     // Catch:{ all -> 0x00ec }
                okhttp3.internal.cache2.b r2 = okhttp3.internal.cache2.b.this
                monitor-enter(r2)
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x0080 }
                r0.f93582b = r6     // Catch:{ all -> 0x0080 }
                r0.notifyAll()     // Catch:{ all -> 0x0080 }
                monitor-exit(r2)     // Catch:{ all -> 0x0080 }
                return r9
            L_0x0080:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0080 }
                throw r0
            L_0x0083:
                long r2 = java.lang.Math.min(r11, r2)     // Catch:{ all -> 0x00ec }
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00ec }
                okio.c r13 = r0.f93584d     // Catch:{ all -> 0x00ec }
                r15 = 0
                r14 = r22
                r17 = r2
                r13.l(r14, r15, r17)     // Catch:{ all -> 0x00ec }
                long r9 = r1.f93593c     // Catch:{ all -> 0x00ec }
                long r9 = r9 + r2
                r1.f93593c = r9     // Catch:{ all -> 0x00ec }
                okhttp3.internal.cache2.a r15 = r1.f93592b     // Catch:{ all -> 0x00ec }
                long r16 = r7 + r4
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00ec }
                okio.c r0 = r0.f93584d     // Catch:{ all -> 0x00ec }
                okio.c r18 = r0.clone()     // Catch:{ all -> 0x00ec }
                r19 = r11
                r15.b(r16, r18, r19)     // Catch:{ all -> 0x00ec }
                okhttp3.internal.cache2.b r4 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00ec }
                monitor-enter(r4)     // Catch:{ all -> 0x00ec }
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00e9 }
                okio.c r5 = r0.f93588h     // Catch:{ all -> 0x00e9 }
                okio.c r0 = r0.f93584d     // Catch:{ all -> 0x00e9 }
                r5.R0(r0, r11)     // Catch:{ all -> 0x00e9 }
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00e9 }
                okio.c r0 = r0.f93588h     // Catch:{ all -> 0x00e9 }
                long r7 = r0.x1()     // Catch:{ all -> 0x00e9 }
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00e9 }
                long r9 = r0.f93589i     // Catch:{ all -> 0x00e9 }
                int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r5 <= 0) goto L_0x00d4
                okio.c r0 = r0.f93588h     // Catch:{ all -> 0x00e9 }
                long r7 = r0.x1()     // Catch:{ all -> 0x00e9 }
                okhttp3.internal.cache2.b r5 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00e9 }
                long r9 = r5.f93589i     // Catch:{ all -> 0x00e9 }
                long r7 = r7 - r9
                r0.skip(r7)     // Catch:{ all -> 0x00e9 }
            L_0x00d4:
                okhttp3.internal.cache2.b r5 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00e9 }
                long r7 = r5.f93585e     // Catch:{ all -> 0x00e9 }
                long r7 = r7 + r11
                r5.f93585e = r7     // Catch:{ all -> 0x00e9 }
                monitor-exit(r4)     // Catch:{ all -> 0x00e9 }
                monitor-enter(r5)
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00e6 }
                r0.f93582b = r6     // Catch:{ all -> 0x00e6 }
                r0.notifyAll()     // Catch:{ all -> 0x00e6 }
                monitor-exit(r5)     // Catch:{ all -> 0x00e6 }
                return r2
            L_0x00e6:
                r0 = move-exception
                monitor-exit(r5)     // Catch:{ all -> 0x00e6 }
                throw r0
            L_0x00e9:
                r0 = move-exception
                monitor-exit(r4)     // Catch:{ all -> 0x00e9 }
                throw r0     // Catch:{ all -> 0x00ec }
            L_0x00ec:
                r0 = move-exception
                okhttp3.internal.cache2.b r2 = okhttp3.internal.cache2.b.this
                monitor-enter(r2)
                okhttp3.internal.cache2.b r3 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x00f9 }
                r3.f93582b = r6     // Catch:{ all -> 0x00f9 }
                r3.notifyAll()     // Catch:{ all -> 0x00f9 }
                monitor-exit(r2)     // Catch:{ all -> 0x00f9 }
                throw r0
            L_0x00f9:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x00f9 }
                throw r0
            L_0x00fc:
                long r7 = r7 - r13
                long r2 = java.lang.Math.min(r2, r7)     // Catch:{ all -> 0x0117 }
                okhttp3.internal.cache2.b r0 = okhttp3.internal.cache2.b.this     // Catch:{ all -> 0x0117 }
                okio.c r13 = r0.f93588h     // Catch:{ all -> 0x0117 }
                long r5 = r1.f93593c     // Catch:{ all -> 0x0117 }
                long r15 = r5 - r11
                r14 = r22
                r17 = r2
                r13.l(r14, r15, r17)     // Catch:{ all -> 0x0117 }
                long r5 = r1.f93593c     // Catch:{ all -> 0x0117 }
                long r5 = r5 + r2
                r1.f93593c = r5     // Catch:{ all -> 0x0117 }
                monitor-exit(r4)     // Catch:{ all -> 0x0117 }
                return r2
            L_0x0117:
                r0 = move-exception
                monitor-exit(r4)     // Catch:{ all -> 0x0117 }
                throw r0
            L_0x011a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "closed"
                r0.<init>(r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.b.a.J3(okio.c, long):long");
        }

        public void close() throws IOException {
            if (this.f93592b != null) {
                RandomAccessFile randomAccessFile = null;
                this.f93592b = null;
                synchronized (b.this) {
                    b bVar = b.this;
                    int i10 = bVar.f93590j - 1;
                    bVar.f93590j = i10;
                    if (i10 == 0) {
                        RandomAccessFile randomAccessFile2 = bVar.f93581a;
                        bVar.f93581a = null;
                        randomAccessFile = randomAccessFile2;
                    }
                }
                if (randomAccessFile != null) {
                    okhttp3.internal.c.g(randomAccessFile);
                }
            }
        }

        public z timeout() {
            return this.f93591a;
        }
    }

    private b(RandomAccessFile randomAccessFile, y yVar, long j10, ByteString byteString, long j11) {
        this.f93581a = randomAccessFile;
        this.f93583c = yVar;
        this.f93586f = yVar == null;
        this.f93585e = j10;
        this.f93587g = byteString;
        this.f93589i = j11;
    }

    public static b b(File file, y yVar, ByteString byteString, long j10) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        b bVar = new b(randomAccessFile, yVar, 0, byteString, j10);
        randomAccessFile.setLength(0);
        bVar.g(f93579n, -1, -1);
        return bVar;
    }

    public static b f(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        a aVar = new a(randomAccessFile.getChannel());
        c cVar = new c();
        aVar.a(0, cVar, 32);
        ByteString byteString = f93578m;
        if (cVar.a2((long) byteString.size()).equals(byteString)) {
            long readLong = cVar.readLong();
            long readLong2 = cVar.readLong();
            c cVar2 = new c();
            aVar.a(readLong + 32, cVar2, readLong2);
            return new b(randomAccessFile, (y) null, readLong, cVar2.a3(), 0);
        }
        throw new IOException("unreadable cache file");
    }

    private void g(ByteString byteString, long j10, long j11) throws IOException {
        c cVar = new c();
        cVar.D3(byteString);
        cVar.writeLong(j10);
        cVar.writeLong(j11);
        if (cVar.x1() == 32) {
            new a(this.f93581a.getChannel()).b(0, cVar, 32);
            return;
        }
        throw new IllegalArgumentException();
    }

    private void h(long j10) throws IOException {
        c cVar = new c();
        cVar.D3(this.f93587g);
        new a(this.f93581a.getChannel()).b(32 + j10, cVar, (long) this.f93587g.size());
    }

    /* access modifiers changed from: package-private */
    public void a(long j10) throws IOException {
        h(j10);
        this.f93581a.getChannel().force(false);
        g(f93578m, j10, (long) this.f93587g.size());
        this.f93581a.getChannel().force(false);
        synchronized (this) {
            this.f93586f = true;
        }
        okhttp3.internal.c.g(this.f93583c);
        this.f93583c = null;
    }

    /* access modifiers changed from: package-private */
    public boolean c() {
        return this.f93581a == null;
    }

    public ByteString d() {
        return this.f93587g;
    }

    public y e() {
        synchronized (this) {
            if (this.f93581a == null) {
                return null;
            }
            this.f93590j++;
            return new a();
        }
    }
}
