package okhttp3.internal.cache;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.internal.platform.k;
import okio.o;
import okio.x;
import okio.y;

public final class d implements Closeable, Flushable {
    static final Pattern A = Pattern.compile("[a-z0-9_-]{1,120}");
    private static final String B = "CLEAN";
    private static final String C = "DIRTY";
    private static final String D = "REMOVE";
    private static final String E = "READ";
    static final /* synthetic */ boolean F = false;

    /* renamed from: u  reason: collision with root package name */
    static final String f93523u = "journal";

    /* renamed from: v  reason: collision with root package name */
    static final String f93524v = "journal.tmp";

    /* renamed from: w  reason: collision with root package name */
    static final String f93525w = "journal.bkp";

    /* renamed from: x  reason: collision with root package name */
    static final String f93526x = "libcore.io.DiskLruCache";

    /* renamed from: y  reason: collision with root package name */
    static final String f93527y = "1";

    /* renamed from: z  reason: collision with root package name */
    static final long f93528z = -1;

    /* renamed from: a  reason: collision with root package name */
    final okhttp3.internal.io.a f93529a;

    /* renamed from: b  reason: collision with root package name */
    final File f93530b;

    /* renamed from: c  reason: collision with root package name */
    private final File f93531c;

    /* renamed from: d  reason: collision with root package name */
    private final File f93532d;

    /* renamed from: e  reason: collision with root package name */
    private final File f93533e;

    /* renamed from: f  reason: collision with root package name */
    private final int f93534f;

    /* renamed from: g  reason: collision with root package name */
    private long f93535g;

    /* renamed from: h  reason: collision with root package name */
    final int f93536h;

    /* renamed from: i  reason: collision with root package name */
    private long f93537i = 0;

    /* renamed from: j  reason: collision with root package name */
    okio.d f93538j;

    /* renamed from: k  reason: collision with root package name */
    final LinkedHashMap<String, e> f93539k = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l  reason: collision with root package name */
    int f93540l;

    /* renamed from: m  reason: collision with root package name */
    boolean f93541m;

    /* renamed from: n  reason: collision with root package name */
    boolean f93542n;

    /* renamed from: o  reason: collision with root package name */
    boolean f93543o;

    /* renamed from: p  reason: collision with root package name */
    boolean f93544p;

    /* renamed from: q  reason: collision with root package name */
    boolean f93545q;

    /* renamed from: r  reason: collision with root package name */
    private long f93546r = 0;

    /* renamed from: s  reason: collision with root package name */
    private final Executor f93547s;

    /* renamed from: t  reason: collision with root package name */
    private final Runnable f93548t = new a();

    class a implements Runnable {
        a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
            r1 = r6.f93549a;
            r1.f93545q = true;
            r1.f93538j = okio.o.c(okio.o.b());
         */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x002f */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r6 = this;
                okhttp3.internal.cache.d r0 = okhttp3.internal.cache.d.this
                monitor-enter(r0)
                okhttp3.internal.cache.d r1 = okhttp3.internal.cache.d.this     // Catch:{ all -> 0x003f }
                boolean r2 = r1.f93542n     // Catch:{ all -> 0x003f }
                r3 = 0
                r4 = 1
                if (r2 != 0) goto L_0x000d
                r2 = r4
                goto L_0x000e
            L_0x000d:
                r2 = r3
            L_0x000e:
                boolean r5 = r1.f93543o     // Catch:{ all -> 0x003f }
                r2 = r2 | r5
                if (r2 == 0) goto L_0x0015
                monitor-exit(r0)     // Catch:{ all -> 0x003f }
                return
            L_0x0015:
                r1.O()     // Catch:{ IOException -> 0x0019 }
                goto L_0x001d
            L_0x0019:
                okhttp3.internal.cache.d r1 = okhttp3.internal.cache.d.this     // Catch:{ all -> 0x003f }
                r1.f93544p = r4     // Catch:{ all -> 0x003f }
            L_0x001d:
                okhttp3.internal.cache.d r1 = okhttp3.internal.cache.d.this     // Catch:{ IOException -> 0x002f }
                boolean r1 = r1.x()     // Catch:{ IOException -> 0x002f }
                if (r1 == 0) goto L_0x003d
                okhttp3.internal.cache.d r1 = okhttp3.internal.cache.d.this     // Catch:{ IOException -> 0x002f }
                r1.C()     // Catch:{ IOException -> 0x002f }
                okhttp3.internal.cache.d r1 = okhttp3.internal.cache.d.this     // Catch:{ IOException -> 0x002f }
                r1.f93540l = r3     // Catch:{ IOException -> 0x002f }
                goto L_0x003d
            L_0x002f:
                okhttp3.internal.cache.d r1 = okhttp3.internal.cache.d.this     // Catch:{ all -> 0x003f }
                r1.f93545q = r4     // Catch:{ all -> 0x003f }
                okio.x r2 = okio.o.b()     // Catch:{ all -> 0x003f }
                okio.d r2 = okio.o.c(r2)     // Catch:{ all -> 0x003f }
                r1.f93538j = r2     // Catch:{ all -> 0x003f }
            L_0x003d:
                monitor-exit(r0)     // Catch:{ all -> 0x003f }
                return
            L_0x003f:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x003f }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.d.a.run():void");
        }
    }

    class b extends e {

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ boolean f93550d = false;

        b(x xVar) {
            super(xVar);
        }

        /* access modifiers changed from: protected */
        public void c(IOException iOException) {
            d.this.f93541m = true;
        }
    }

    class c implements Iterator<f> {

        /* renamed from: a  reason: collision with root package name */
        final Iterator<e> f93552a;

        /* renamed from: b  reason: collision with root package name */
        f f93553b;

        /* renamed from: c  reason: collision with root package name */
        f f93554c;

        c() {
            this.f93552a = new ArrayList(d.this.f93539k.values()).iterator();
        }

        /* renamed from: a */
        public f next() {
            if (hasNext()) {
                f fVar = this.f93553b;
                this.f93554c = fVar;
                this.f93553b = null;
                return fVar;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            if (this.f93553b != null) {
                return true;
            }
            synchronized (d.this) {
                if (d.this.f93543o) {
                    return false;
                }
                while (this.f93552a.hasNext()) {
                    e next = this.f93552a.next();
                    if (next.f93565e) {
                        f c10 = next.c();
                        if (c10 != null) {
                            this.f93553b = c10;
                            return true;
                        }
                    }
                }
                return false;
            }
        }

        public void remove() {
            f fVar = this.f93554c;
            if (fVar != null) {
                try {
                    d.this.D(fVar.f93569a);
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    this.f93554c = null;
                    throw th2;
                }
                this.f93554c = null;
                return;
            }
            throw new IllegalStateException("remove() before next()");
        }
    }

    /* renamed from: okhttp3.internal.cache.d$d  reason: collision with other inner class name */
    public final class C0592d {

        /* renamed from: a  reason: collision with root package name */
        final e f93556a;

        /* renamed from: b  reason: collision with root package name */
        final boolean[] f93557b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f93558c;

        /* renamed from: okhttp3.internal.cache.d$d$a */
        class a extends e {
            a(x xVar) {
                super(xVar);
            }

            /* access modifiers changed from: protected */
            public void c(IOException iOException) {
                synchronized (d.this) {
                    C0592d.this.d();
                }
            }
        }

        C0592d(e eVar) {
            this.f93556a = eVar;
            this.f93557b = eVar.f93565e ? null : new boolean[d.this.f93536h];
        }

        public void a() throws IOException {
            synchronized (d.this) {
                if (!this.f93558c) {
                    if (this.f93556a.f93566f == this) {
                        d.this.c(this, false);
                    }
                    this.f93558c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(5:2|3|(2:7|8)|9|10) */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0013 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b() {
            /*
                r3 = this;
                okhttp3.internal.cache.d r0 = okhttp3.internal.cache.d.this
                monitor-enter(r0)
                boolean r1 = r3.f93558c     // Catch:{ all -> 0x0015 }
                if (r1 != 0) goto L_0x0013
                okhttp3.internal.cache.d$e r1 = r3.f93556a     // Catch:{ all -> 0x0015 }
                okhttp3.internal.cache.d$d r1 = r1.f93566f     // Catch:{ all -> 0x0015 }
                if (r1 != r3) goto L_0x0013
                okhttp3.internal.cache.d r1 = okhttp3.internal.cache.d.this     // Catch:{ IOException -> 0x0013 }
                r2 = 0
                r1.c(r3, r2)     // Catch:{ IOException -> 0x0013 }
            L_0x0013:
                monitor-exit(r0)     // Catch:{ all -> 0x0015 }
                return
            L_0x0015:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0015 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.d.C0592d.b():void");
        }

        public void c() throws IOException {
            synchronized (d.this) {
                if (!this.f93558c) {
                    if (this.f93556a.f93566f == this) {
                        d.this.c(this, true);
                    }
                    this.f93558c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            if (this.f93556a.f93566f == this) {
                int i10 = 0;
                while (true) {
                    d dVar = d.this;
                    if (i10 < dVar.f93536h) {
                        try {
                            dVar.f93529a.h(this.f93556a.f93564d[i10]);
                        } catch (IOException unused) {
                        }
                        i10++;
                    } else {
                        this.f93556a.f93566f = null;
                        return;
                    }
                }
            }
        }

        public x e(int i10) {
            synchronized (d.this) {
                if (!this.f93558c) {
                    e eVar = this.f93556a;
                    if (eVar.f93566f != this) {
                        x b10 = o.b();
                        return b10;
                    }
                    if (!eVar.f93565e) {
                        this.f93557b[i10] = true;
                    }
                    try {
                        a aVar = new a(d.this.f93529a.f(eVar.f93564d[i10]));
                        return aVar;
                    } catch (FileNotFoundException unused) {
                        return o.b();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0024, code lost:
            return null;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public okio.y f(int r5) {
            /*
                r4 = this;
                okhttp3.internal.cache.d r0 = okhttp3.internal.cache.d.this
                monitor-enter(r0)
                boolean r1 = r4.f93558c     // Catch:{ all -> 0x002b }
                if (r1 != 0) goto L_0x0025
                okhttp3.internal.cache.d$e r1 = r4.f93556a     // Catch:{ all -> 0x002b }
                boolean r2 = r1.f93565e     // Catch:{ all -> 0x002b }
                r3 = 0
                if (r2 == 0) goto L_0x0023
                okhttp3.internal.cache.d$d r2 = r1.f93566f     // Catch:{ all -> 0x002b }
                if (r2 == r4) goto L_0x0013
                goto L_0x0023
            L_0x0013:
                okhttp3.internal.cache.d r2 = okhttp3.internal.cache.d.this     // Catch:{ FileNotFoundException -> 0x0021 }
                okhttp3.internal.io.a r2 = r2.f93529a     // Catch:{ FileNotFoundException -> 0x0021 }
                java.io.File[] r1 = r1.f93563c     // Catch:{ FileNotFoundException -> 0x0021 }
                r5 = r1[r5]     // Catch:{ FileNotFoundException -> 0x0021 }
                okio.y r5 = r2.e(r5)     // Catch:{ FileNotFoundException -> 0x0021 }
                monitor-exit(r0)     // Catch:{ all -> 0x002b }
                return r5
            L_0x0021:
                monitor-exit(r0)     // Catch:{ all -> 0x002b }
                return r3
            L_0x0023:
                monitor-exit(r0)     // Catch:{ all -> 0x002b }
                return r3
            L_0x0025:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002b }
                r5.<init>()     // Catch:{ all -> 0x002b }
                throw r5     // Catch:{ all -> 0x002b }
            L_0x002b:
                r5 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x002b }
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.d.C0592d.f(int):okio.y");
        }
    }

    private final class e {

        /* renamed from: a  reason: collision with root package name */
        final String f93561a;

        /* renamed from: b  reason: collision with root package name */
        final long[] f93562b;

        /* renamed from: c  reason: collision with root package name */
        final File[] f93563c;

        /* renamed from: d  reason: collision with root package name */
        final File[] f93564d;

        /* renamed from: e  reason: collision with root package name */
        boolean f93565e;

        /* renamed from: f  reason: collision with root package name */
        C0592d f93566f;

        /* renamed from: g  reason: collision with root package name */
        long f93567g;

        e(String str) {
            this.f93561a = str;
            int i10 = d.this.f93536h;
            this.f93562b = new long[i10];
            this.f93563c = new File[i10];
            this.f93564d = new File[i10];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i11 = 0; i11 < d.this.f93536h; i11++) {
                sb2.append(i11);
                this.f93563c[i11] = new File(d.this.f93530b, sb2.toString());
                sb2.append(".tmp");
                this.f93564d[i11] = new File(d.this.f93530b, sb2.toString());
                sb2.setLength(length);
            }
        }

        private IOException a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* access modifiers changed from: package-private */
        public void b(String[] strArr) throws IOException {
            if (strArr.length == d.this.f93536h) {
                int i10 = 0;
                while (i10 < strArr.length) {
                    try {
                        this.f93562b[i10] = Long.parseLong(strArr[i10]);
                        i10++;
                    } catch (NumberFormatException unused) {
                        throw a(strArr);
                    }
                }
                return;
            }
            throw a(strArr);
        }

        /* access modifiers changed from: package-private */
        public f c() {
            y yVar;
            if (Thread.holdsLock(d.this)) {
                y[] yVarArr = new y[d.this.f93536h];
                long[] jArr = (long[]) this.f93562b.clone();
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    try {
                        d dVar = d.this;
                        if (i11 >= dVar.f93536h) {
                            return new f(this.f93561a, this.f93567g, yVarArr, jArr);
                        }
                        yVarArr[i11] = dVar.f93529a.e(this.f93563c[i11]);
                        i11++;
                    } catch (FileNotFoundException unused) {
                        while (true) {
                            d dVar2 = d.this;
                            if (i10 >= dVar2.f93536h || (yVar = yVarArr[i10]) == null) {
                                try {
                                    dVar2.F(this);
                                    return null;
                                } catch (IOException unused2) {
                                    return null;
                                }
                            } else {
                                okhttp3.internal.c.g(yVar);
                                i10++;
                            }
                        }
                    }
                }
            } else {
                throw new AssertionError();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(okio.d dVar) throws IOException {
            for (long K1 : this.f93562b) {
                dVar.writeByte(32).K1(K1);
            }
        }
    }

    public final class f implements Closeable {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final String f93569a;

        /* renamed from: b  reason: collision with root package name */
        private final long f93570b;

        /* renamed from: c  reason: collision with root package name */
        private final y[] f93571c;

        /* renamed from: d  reason: collision with root package name */
        private final long[] f93572d;

        f(String str, long j10, y[] yVarArr, long[] jArr) {
            this.f93569a = str;
            this.f93570b = j10;
            this.f93571c = yVarArr;
            this.f93572d = jArr;
        }

        @Nullable
        public C0592d c() throws IOException {
            return d.this.h(this.f93569a, this.f93570b);
        }

        public void close() {
            for (y g10 : this.f93571c) {
                okhttp3.internal.c.g(g10);
            }
        }

        public long e(int i10) {
            return this.f93572d[i10];
        }

        public y g(int i10) {
            return this.f93571c[i10];
        }

        public String h() {
            return this.f93569a;
        }
    }

    d(okhttp3.internal.io.a aVar, File file, int i10, int i11, long j10, Executor executor) {
        this.f93529a = aVar;
        this.f93530b = file;
        this.f93534f = i10;
        this.f93531c = new File(file, f93523u);
        this.f93532d = new File(file, f93524v);
        this.f93533e = new File(file, f93525w);
        this.f93536h = i11;
        this.f93535g = j10;
        this.f93547s = executor;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:16|17|(1:19)(1:20)|21|22) */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r9.f93540l = r0 - r9.f93539k.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006a, code lost:
        if (r1.v2() == false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006c, code lost:
        C();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0070, code lost:
        r9.f93538j = y();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0079, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x005d */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:23:0x007a=Splitter:B:23:0x007a, B:16:0x005d=Splitter:B:16:0x005d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A() throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = ", "
            okhttp3.internal.io.a r1 = r9.f93529a
            java.io.File r2 = r9.f93531c
            okio.y r1 = r1.e(r2)
            okio.e r1 = okio.o.d(r1)
            java.lang.String r2 = r1.f1()     // Catch:{ all -> 0x00a8 }
            java.lang.String r3 = r1.f1()     // Catch:{ all -> 0x00a8 }
            java.lang.String r4 = r1.f1()     // Catch:{ all -> 0x00a8 }
            java.lang.String r5 = r1.f1()     // Catch:{ all -> 0x00a8 }
            java.lang.String r6 = r1.f1()     // Catch:{ all -> 0x00a8 }
            java.lang.String r7 = "libcore.io.DiskLruCache"
            boolean r7 = r7.equals(r2)     // Catch:{ all -> 0x00a8 }
            if (r7 == 0) goto L_0x007a
            java.lang.String r7 = "1"
            boolean r7 = r7.equals(r3)     // Catch:{ all -> 0x00a8 }
            if (r7 == 0) goto L_0x007a
            int r7 = r9.f93534f     // Catch:{ all -> 0x00a8 }
            java.lang.String r7 = java.lang.Integer.toString(r7)     // Catch:{ all -> 0x00a8 }
            boolean r4 = r7.equals(r4)     // Catch:{ all -> 0x00a8 }
            if (r4 == 0) goto L_0x007a
            int r4 = r9.f93536h     // Catch:{ all -> 0x00a8 }
            java.lang.String r4 = java.lang.Integer.toString(r4)     // Catch:{ all -> 0x00a8 }
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x00a8 }
            if (r4 == 0) goto L_0x007a
            java.lang.String r4 = ""
            boolean r4 = r4.equals(r6)     // Catch:{ all -> 0x00a8 }
            if (r4 == 0) goto L_0x007a
            r0 = 0
        L_0x0053:
            java.lang.String r2 = r1.f1()     // Catch:{ EOFException -> 0x005d }
            r9.B(r2)     // Catch:{ EOFException -> 0x005d }
            int r0 = r0 + 1
            goto L_0x0053
        L_0x005d:
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.d$e> r2 = r9.f93539k     // Catch:{ all -> 0x00a8 }
            int r2 = r2.size()     // Catch:{ all -> 0x00a8 }
            int r0 = r0 - r2
            r9.f93540l = r0     // Catch:{ all -> 0x00a8 }
            boolean r0 = r1.v2()     // Catch:{ all -> 0x00a8 }
            if (r0 != 0) goto L_0x0070
            r9.C()     // Catch:{ all -> 0x00a8 }
            goto L_0x0076
        L_0x0070:
            okio.d r0 = r9.y()     // Catch:{ all -> 0x00a8 }
            r9.f93538j = r0     // Catch:{ all -> 0x00a8 }
        L_0x0076:
            okhttp3.internal.c.g(r1)
            return
        L_0x007a:
            java.io.IOException r4 = new java.io.IOException     // Catch:{ all -> 0x00a8 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a8 }
            r7.<init>()     // Catch:{ all -> 0x00a8 }
            java.lang.String r8 = "unexpected journal header: ["
            r7.append(r8)     // Catch:{ all -> 0x00a8 }
            r7.append(r2)     // Catch:{ all -> 0x00a8 }
            r7.append(r0)     // Catch:{ all -> 0x00a8 }
            r7.append(r3)     // Catch:{ all -> 0x00a8 }
            r7.append(r0)     // Catch:{ all -> 0x00a8 }
            r7.append(r5)     // Catch:{ all -> 0x00a8 }
            r7.append(r0)     // Catch:{ all -> 0x00a8 }
            r7.append(r6)     // Catch:{ all -> 0x00a8 }
            java.lang.String r0 = "]"
            r7.append(r0)     // Catch:{ all -> 0x00a8 }
            java.lang.String r0 = r7.toString()     // Catch:{ all -> 0x00a8 }
            r4.<init>(r0)     // Catch:{ all -> 0x00a8 }
            throw r4     // Catch:{ all -> 0x00a8 }
        L_0x00a8:
            r0 = move-exception
            okhttp3.internal.c.g(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.d.A():void");
    }

    private void B(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i10 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i10);
            if (indexOf2 == -1) {
                str2 = str.substring(i10);
                if (indexOf == 6 && str.startsWith(D)) {
                    this.f93539k.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i10, indexOf2);
            }
            e eVar = this.f93539k.get(str2);
            if (eVar == null) {
                eVar = new e(str2);
                this.f93539k.put(str2, eVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(B)) {
                String[] split = str.substring(indexOf2 + 1).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                eVar.f93565e = true;
                eVar.f93566f = null;
                eVar.b(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(C)) {
                eVar.f93566f = new C0592d(eVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(E)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    private void P(String str) {
        if (!A.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    private synchronized void a() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public static d e(okhttp3.internal.io.a aVar, File file, int i10, int i11, long j10) {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i11 > 0) {
            return new d(aVar, file, i10, i11, j10, new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), okhttp3.internal.c.H("OkHttp DiskLruCache", true)));
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    private okio.d y() throws FileNotFoundException {
        return o.c(new b(this.f93529a.c(this.f93531c)));
    }

    private void z() throws IOException {
        this.f93529a.h(this.f93532d);
        Iterator<e> it2 = this.f93539k.values().iterator();
        while (it2.hasNext()) {
            e next = it2.next();
            int i10 = 0;
            if (next.f93566f == null) {
                while (i10 < this.f93536h) {
                    this.f93537i += next.f93562b[i10];
                    i10++;
                }
            } else {
                next.f93566f = null;
                while (i10 < this.f93536h) {
                    this.f93529a.h(next.f93563c[i10]);
                    this.f93529a.h(next.f93564d[i10]);
                    i10++;
                }
                it2.remove();
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public synchronized void C() throws IOException {
        okio.d dVar = this.f93538j;
        if (dVar != null) {
            dVar.close();
        }
        okio.d c10 = o.c(this.f93529a.f(this.f93532d));
        try {
            c10.M0(f93526x).writeByte(10);
            c10.M0("1").writeByte(10);
            c10.K1((long) this.f93534f).writeByte(10);
            c10.K1((long) this.f93536h).writeByte(10);
            c10.writeByte(10);
            for (e next : this.f93539k.values()) {
                if (next.f93566f != null) {
                    c10.M0(C).writeByte(32);
                    c10.M0(next.f93561a);
                } else {
                    c10.M0(B).writeByte(32);
                    c10.M0(next.f93561a);
                    next.d(c10);
                }
                c10.writeByte(10);
            }
            c10.close();
            if (this.f93529a.b(this.f93531c)) {
                this.f93529a.g(this.f93531c, this.f93533e);
            }
            this.f93529a.g(this.f93532d, this.f93531c);
            this.f93529a.h(this.f93533e);
            this.f93538j = y();
            this.f93541m = false;
            this.f93545q = false;
        } catch (Throwable th2) {
            c10.close();
            throw th2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0028, code lost:
        return r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean D(java.lang.String r6) throws java.io.IOException {
        /*
            r5 = this;
            monitor-enter(r5)
            r5.r()     // Catch:{ all -> 0x0029 }
            r5.a()     // Catch:{ all -> 0x0029 }
            r5.P(r6)     // Catch:{ all -> 0x0029 }
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.d$e> r0 = r5.f93539k     // Catch:{ all -> 0x0029 }
            java.lang.Object r6 = r0.get(r6)     // Catch:{ all -> 0x0029 }
            okhttp3.internal.cache.d$e r6 = (okhttp3.internal.cache.d.e) r6     // Catch:{ all -> 0x0029 }
            r0 = 0
            if (r6 != 0) goto L_0x0017
            monitor-exit(r5)
            return r0
        L_0x0017:
            boolean r6 = r5.F(r6)     // Catch:{ all -> 0x0029 }
            if (r6 == 0) goto L_0x0027
            long r1 = r5.f93537i     // Catch:{ all -> 0x0029 }
            long r3 = r5.f93535g     // Catch:{ all -> 0x0029 }
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x0027
            r5.f93544p = r0     // Catch:{ all -> 0x0029 }
        L_0x0027:
            monitor-exit(r5)
            return r6
        L_0x0029:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.d.D(java.lang.String):boolean");
    }

    /* access modifiers changed from: package-private */
    public boolean F(e eVar) throws IOException {
        C0592d dVar = eVar.f93566f;
        if (dVar != null) {
            dVar.d();
        }
        for (int i10 = 0; i10 < this.f93536h; i10++) {
            this.f93529a.h(eVar.f93563c[i10]);
            long j10 = this.f93537i;
            long[] jArr = eVar.f93562b;
            this.f93537i = j10 - jArr[i10];
            jArr[i10] = 0;
        }
        this.f93540l++;
        this.f93538j.M0(D).writeByte(32).M0(eVar.f93561a).writeByte(10);
        this.f93539k.remove(eVar.f93561a);
        if (x()) {
            this.f93547s.execute(this.f93548t);
        }
        return true;
    }

    public synchronized void I(long j10) {
        this.f93535g = j10;
        if (this.f93542n) {
            this.f93547s.execute(this.f93548t);
        }
    }

    public synchronized long M() throws IOException {
        r();
        return this.f93537i;
    }

    public synchronized Iterator<f> N() throws IOException {
        r();
        return new c();
    }

    /* access modifiers changed from: package-private */
    public void O() throws IOException {
        while (this.f93537i > this.f93535g) {
            F(this.f93539k.values().iterator().next());
        }
        this.f93544p = false;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f4, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void c(okhttp3.internal.cache.d.C0592d r10, boolean r11) throws java.io.IOException {
        /*
            r9 = this;
            monitor-enter(r9)
            okhttp3.internal.cache.d$e r0 = r10.f93556a     // Catch:{ all -> 0x00fb }
            okhttp3.internal.cache.d$d r1 = r0.f93566f     // Catch:{ all -> 0x00fb }
            if (r1 != r10) goto L_0x00f5
            r1 = 0
            if (r11 == 0) goto L_0x0047
            boolean r2 = r0.f93565e     // Catch:{ all -> 0x00fb }
            if (r2 != 0) goto L_0x0047
            r2 = r1
        L_0x000f:
            int r3 = r9.f93536h     // Catch:{ all -> 0x00fb }
            if (r2 >= r3) goto L_0x0047
            boolean[] r3 = r10.f93557b     // Catch:{ all -> 0x00fb }
            boolean r3 = r3[r2]     // Catch:{ all -> 0x00fb }
            if (r3 == 0) goto L_0x002d
            okhttp3.internal.io.a r3 = r9.f93529a     // Catch:{ all -> 0x00fb }
            java.io.File[] r4 = r0.f93564d     // Catch:{ all -> 0x00fb }
            r4 = r4[r2]     // Catch:{ all -> 0x00fb }
            boolean r3 = r3.b(r4)     // Catch:{ all -> 0x00fb }
            if (r3 != 0) goto L_0x002a
            r10.a()     // Catch:{ all -> 0x00fb }
            monitor-exit(r9)
            return
        L_0x002a:
            int r2 = r2 + 1
            goto L_0x000f
        L_0x002d:
            r10.a()     // Catch:{ all -> 0x00fb }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00fb }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x00fb }
            r11.<init>()     // Catch:{ all -> 0x00fb }
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.append(r0)     // Catch:{ all -> 0x00fb }
            r11.append(r2)     // Catch:{ all -> 0x00fb }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x00fb }
            r10.<init>(r11)     // Catch:{ all -> 0x00fb }
            throw r10     // Catch:{ all -> 0x00fb }
        L_0x0047:
            int r10 = r9.f93536h     // Catch:{ all -> 0x00fb }
            if (r1 >= r10) goto L_0x007f
            java.io.File[] r10 = r0.f93564d     // Catch:{ all -> 0x00fb }
            r10 = r10[r1]     // Catch:{ all -> 0x00fb }
            if (r11 == 0) goto L_0x0077
            okhttp3.internal.io.a r2 = r9.f93529a     // Catch:{ all -> 0x00fb }
            boolean r2 = r2.b(r10)     // Catch:{ all -> 0x00fb }
            if (r2 == 0) goto L_0x007c
            java.io.File[] r2 = r0.f93563c     // Catch:{ all -> 0x00fb }
            r2 = r2[r1]     // Catch:{ all -> 0x00fb }
            okhttp3.internal.io.a r3 = r9.f93529a     // Catch:{ all -> 0x00fb }
            r3.g(r10, r2)     // Catch:{ all -> 0x00fb }
            long[] r10 = r0.f93562b     // Catch:{ all -> 0x00fb }
            r3 = r10[r1]     // Catch:{ all -> 0x00fb }
            okhttp3.internal.io.a r10 = r9.f93529a     // Catch:{ all -> 0x00fb }
            long r5 = r10.d(r2)     // Catch:{ all -> 0x00fb }
            long[] r10 = r0.f93562b     // Catch:{ all -> 0x00fb }
            r10[r1] = r5     // Catch:{ all -> 0x00fb }
            long r7 = r9.f93537i     // Catch:{ all -> 0x00fb }
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.f93537i = r7     // Catch:{ all -> 0x00fb }
            goto L_0x007c
        L_0x0077:
            okhttp3.internal.io.a r2 = r9.f93529a     // Catch:{ all -> 0x00fb }
            r2.h(r10)     // Catch:{ all -> 0x00fb }
        L_0x007c:
            int r1 = r1 + 1
            goto L_0x0047
        L_0x007f:
            int r10 = r9.f93540l     // Catch:{ all -> 0x00fb }
            r1 = 1
            int r10 = r10 + r1
            r9.f93540l = r10     // Catch:{ all -> 0x00fb }
            r10 = 0
            r0.f93566f = r10     // Catch:{ all -> 0x00fb }
            boolean r10 = r0.f93565e     // Catch:{ all -> 0x00fb }
            r10 = r10 | r11
            r2 = 10
            r3 = 32
            if (r10 == 0) goto L_0x00bb
            r0.f93565e = r1     // Catch:{ all -> 0x00fb }
            okio.d r10 = r9.f93538j     // Catch:{ all -> 0x00fb }
            java.lang.String r1 = "CLEAN"
            okio.d r10 = r10.M0(r1)     // Catch:{ all -> 0x00fb }
            r10.writeByte(r3)     // Catch:{ all -> 0x00fb }
            okio.d r10 = r9.f93538j     // Catch:{ all -> 0x00fb }
            java.lang.String r1 = r0.f93561a     // Catch:{ all -> 0x00fb }
            r10.M0(r1)     // Catch:{ all -> 0x00fb }
            okio.d r10 = r9.f93538j     // Catch:{ all -> 0x00fb }
            r0.d(r10)     // Catch:{ all -> 0x00fb }
            okio.d r10 = r9.f93538j     // Catch:{ all -> 0x00fb }
            r10.writeByte(r2)     // Catch:{ all -> 0x00fb }
            if (r11 == 0) goto L_0x00d9
            long r10 = r9.f93546r     // Catch:{ all -> 0x00fb }
            r1 = 1
            long r1 = r1 + r10
            r9.f93546r = r1     // Catch:{ all -> 0x00fb }
            r0.f93567g = r10     // Catch:{ all -> 0x00fb }
            goto L_0x00d9
        L_0x00bb:
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.d$e> r10 = r9.f93539k     // Catch:{ all -> 0x00fb }
            java.lang.String r11 = r0.f93561a     // Catch:{ all -> 0x00fb }
            r10.remove(r11)     // Catch:{ all -> 0x00fb }
            okio.d r10 = r9.f93538j     // Catch:{ all -> 0x00fb }
            java.lang.String r11 = "REMOVE"
            okio.d r10 = r10.M0(r11)     // Catch:{ all -> 0x00fb }
            r10.writeByte(r3)     // Catch:{ all -> 0x00fb }
            okio.d r10 = r9.f93538j     // Catch:{ all -> 0x00fb }
            java.lang.String r11 = r0.f93561a     // Catch:{ all -> 0x00fb }
            r10.M0(r11)     // Catch:{ all -> 0x00fb }
            okio.d r10 = r9.f93538j     // Catch:{ all -> 0x00fb }
            r10.writeByte(r2)     // Catch:{ all -> 0x00fb }
        L_0x00d9:
            okio.d r10 = r9.f93538j     // Catch:{ all -> 0x00fb }
            r10.flush()     // Catch:{ all -> 0x00fb }
            long r10 = r9.f93537i     // Catch:{ all -> 0x00fb }
            long r0 = r9.f93535g     // Catch:{ all -> 0x00fb }
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 > 0) goto L_0x00ec
            boolean r10 = r9.x()     // Catch:{ all -> 0x00fb }
            if (r10 == 0) goto L_0x00f3
        L_0x00ec:
            java.util.concurrent.Executor r10 = r9.f93547s     // Catch:{ all -> 0x00fb }
            java.lang.Runnable r11 = r9.f93548t     // Catch:{ all -> 0x00fb }
            r10.execute(r11)     // Catch:{ all -> 0x00fb }
        L_0x00f3:
            monitor-exit(r9)
            return
        L_0x00f5:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00fb }
            r10.<init>()     // Catch:{ all -> 0x00fb }
            throw r10     // Catch:{ all -> 0x00fb }
        L_0x00fb:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.d.c(okhttp3.internal.cache.d$d, boolean):void");
    }

    public synchronized void close() throws IOException {
        if (this.f93542n) {
            if (!this.f93543o) {
                for (e eVar : (e[]) this.f93539k.values().toArray(new e[this.f93539k.size()])) {
                    C0592d dVar = eVar.f93566f;
                    if (dVar != null) {
                        dVar.a();
                    }
                }
                O();
                this.f93538j.close();
                this.f93538j = null;
                this.f93543o = true;
                return;
            }
        }
        this.f93543o = true;
    }

    public void delete() throws IOException {
        close();
        this.f93529a.a(this.f93530b);
    }

    public synchronized void flush() throws IOException {
        if (this.f93542n) {
            a();
            O();
            this.f93538j.flush();
        }
    }

    @Nullable
    public C0592d g(String str) throws IOException {
        return h(str, -1);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0022, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized okhttp3.internal.cache.d.C0592d h(java.lang.String r6, long r7) throws java.io.IOException {
        /*
            r5 = this;
            monitor-enter(r5)
            r5.r()     // Catch:{ all -> 0x0074 }
            r5.a()     // Catch:{ all -> 0x0074 }
            r5.P(r6)     // Catch:{ all -> 0x0074 }
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.d$e> r0 = r5.f93539k     // Catch:{ all -> 0x0074 }
            java.lang.Object r0 = r0.get(r6)     // Catch:{ all -> 0x0074 }
            okhttp3.internal.cache.d$e r0 = (okhttp3.internal.cache.d.e) r0     // Catch:{ all -> 0x0074 }
            r1 = -1
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r2 = 0
            if (r1 == 0) goto L_0x0023
            if (r0 == 0) goto L_0x0021
            long r3 = r0.f93567g     // Catch:{ all -> 0x0074 }
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L_0x0023
        L_0x0021:
            monitor-exit(r5)
            return r2
        L_0x0023:
            if (r0 == 0) goto L_0x002b
            okhttp3.internal.cache.d$d r7 = r0.f93566f     // Catch:{ all -> 0x0074 }
            if (r7 == 0) goto L_0x002b
            monitor-exit(r5)
            return r2
        L_0x002b:
            boolean r7 = r5.f93544p     // Catch:{ all -> 0x0074 }
            if (r7 != 0) goto L_0x006b
            boolean r7 = r5.f93545q     // Catch:{ all -> 0x0074 }
            if (r7 == 0) goto L_0x0034
            goto L_0x006b
        L_0x0034:
            okio.d r7 = r5.f93538j     // Catch:{ all -> 0x0074 }
            java.lang.String r8 = "DIRTY"
            okio.d r7 = r7.M0(r8)     // Catch:{ all -> 0x0074 }
            r8 = 32
            okio.d r7 = r7.writeByte(r8)     // Catch:{ all -> 0x0074 }
            okio.d r7 = r7.M0(r6)     // Catch:{ all -> 0x0074 }
            r8 = 10
            r7.writeByte(r8)     // Catch:{ all -> 0x0074 }
            okio.d r7 = r5.f93538j     // Catch:{ all -> 0x0074 }
            r7.flush()     // Catch:{ all -> 0x0074 }
            boolean r7 = r5.f93541m     // Catch:{ all -> 0x0074 }
            if (r7 == 0) goto L_0x0056
            monitor-exit(r5)
            return r2
        L_0x0056:
            if (r0 != 0) goto L_0x0062
            okhttp3.internal.cache.d$e r0 = new okhttp3.internal.cache.d$e     // Catch:{ all -> 0x0074 }
            r0.<init>(r6)     // Catch:{ all -> 0x0074 }
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.d$e> r7 = r5.f93539k     // Catch:{ all -> 0x0074 }
            r7.put(r6, r0)     // Catch:{ all -> 0x0074 }
        L_0x0062:
            okhttp3.internal.cache.d$d r6 = new okhttp3.internal.cache.d$d     // Catch:{ all -> 0x0074 }
            r6.<init>(r0)     // Catch:{ all -> 0x0074 }
            r0.f93566f = r6     // Catch:{ all -> 0x0074 }
            monitor-exit(r5)
            return r6
        L_0x006b:
            java.util.concurrent.Executor r6 = r5.f93547s     // Catch:{ all -> 0x0074 }
            java.lang.Runnable r7 = r5.f93548t     // Catch:{ all -> 0x0074 }
            r6.execute(r7)     // Catch:{ all -> 0x0074 }
            monitor-exit(r5)
            return r2
        L_0x0074:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.d.h(java.lang.String, long):okhttp3.internal.cache.d$d");
    }

    public synchronized boolean isClosed() {
        return this.f93543o;
    }

    public synchronized void j() throws IOException {
        r();
        for (e F2 : (e[]) this.f93539k.values().toArray(new e[this.f93539k.size()])) {
            F(F2);
        }
        this.f93544p = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004d, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004f, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized okhttp3.internal.cache.d.f l(java.lang.String r4) throws java.io.IOException {
        /*
            r3 = this;
            monitor-enter(r3)
            r3.r()     // Catch:{ all -> 0x0050 }
            r3.a()     // Catch:{ all -> 0x0050 }
            r3.P(r4)     // Catch:{ all -> 0x0050 }
            java.util.LinkedHashMap<java.lang.String, okhttp3.internal.cache.d$e> r0 = r3.f93539k     // Catch:{ all -> 0x0050 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0050 }
            okhttp3.internal.cache.d$e r0 = (okhttp3.internal.cache.d.e) r0     // Catch:{ all -> 0x0050 }
            r1 = 0
            if (r0 == 0) goto L_0x004e
            boolean r2 = r0.f93565e     // Catch:{ all -> 0x0050 }
            if (r2 != 0) goto L_0x001a
            goto L_0x004e
        L_0x001a:
            okhttp3.internal.cache.d$f r0 = r0.c()     // Catch:{ all -> 0x0050 }
            if (r0 != 0) goto L_0x0022
            monitor-exit(r3)
            return r1
        L_0x0022:
            int r1 = r3.f93540l     // Catch:{ all -> 0x0050 }
            int r1 = r1 + 1
            r3.f93540l = r1     // Catch:{ all -> 0x0050 }
            okio.d r1 = r3.f93538j     // Catch:{ all -> 0x0050 }
            java.lang.String r2 = "READ"
            okio.d r1 = r1.M0(r2)     // Catch:{ all -> 0x0050 }
            r2 = 32
            okio.d r1 = r1.writeByte(r2)     // Catch:{ all -> 0x0050 }
            okio.d r4 = r1.M0(r4)     // Catch:{ all -> 0x0050 }
            r1 = 10
            r4.writeByte(r1)     // Catch:{ all -> 0x0050 }
            boolean r4 = r3.x()     // Catch:{ all -> 0x0050 }
            if (r4 == 0) goto L_0x004c
            java.util.concurrent.Executor r4 = r3.f93547s     // Catch:{ all -> 0x0050 }
            java.lang.Runnable r1 = r3.f93548t     // Catch:{ all -> 0x0050 }
            r4.execute(r1)     // Catch:{ all -> 0x0050 }
        L_0x004c:
            monitor-exit(r3)
            return r0
        L_0x004e:
            monitor-exit(r3)
            return r1
        L_0x0050:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.d.l(java.lang.String):okhttp3.internal.cache.d$f");
    }

    public File m() {
        return this.f93530b;
    }

    public synchronized long q() {
        return this.f93535g;
    }

    public synchronized void r() throws IOException {
        if (!this.f93542n) {
            if (this.f93529a.b(this.f93533e)) {
                if (this.f93529a.b(this.f93531c)) {
                    this.f93529a.h(this.f93533e);
                } else {
                    this.f93529a.g(this.f93533e, this.f93531c);
                }
            }
            if (this.f93529a.b(this.f93531c)) {
                try {
                    A();
                    z();
                    this.f93542n = true;
                    return;
                } catch (IOException e10) {
                    k m10 = k.m();
                    m10.u(5, "DiskLruCache " + this.f93530b + " is corrupt: " + e10.getMessage() + ", removing", e10);
                    delete();
                    this.f93543o = false;
                } catch (Throwable th2) {
                    this.f93543o = false;
                    throw th2;
                }
            }
            C();
            this.f93542n = true;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        int i10 = this.f93540l;
        return i10 >= 2000 && i10 >= this.f93539k.size();
    }
}
