package com.bumptech.glide.disklrucache;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class b implements Closeable {

    /* renamed from: o  reason: collision with root package name */
    static final String f18425o = "journal";

    /* renamed from: p  reason: collision with root package name */
    static final String f18426p = "journal.tmp";

    /* renamed from: q  reason: collision with root package name */
    static final String f18427q = "journal.bkp";

    /* renamed from: r  reason: collision with root package name */
    static final String f18428r = "libcore.io.DiskLruCache";

    /* renamed from: s  reason: collision with root package name */
    static final String f18429s = "1";

    /* renamed from: t  reason: collision with root package name */
    static final long f18430t = -1;

    /* renamed from: u  reason: collision with root package name */
    private static final String f18431u = "CLEAN";

    /* renamed from: v  reason: collision with root package name */
    private static final String f18432v = "DIRTY";

    /* renamed from: w  reason: collision with root package name */
    private static final String f18433w = "REMOVE";

    /* renamed from: x  reason: collision with root package name */
    private static final String f18434x = "READ";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final File f18435a;

    /* renamed from: b  reason: collision with root package name */
    private final File f18436b;

    /* renamed from: c  reason: collision with root package name */
    private final File f18437c;

    /* renamed from: d  reason: collision with root package name */
    private final File f18438d;

    /* renamed from: e  reason: collision with root package name */
    private final int f18439e;

    /* renamed from: f  reason: collision with root package name */
    private long f18440f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final int f18441g;

    /* renamed from: h  reason: collision with root package name */
    private long f18442h = 0;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Writer f18443i;

    /* renamed from: j  reason: collision with root package name */
    private final LinkedHashMap<String, d> f18444j = new LinkedHashMap<>(0, 0.75f, true);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f18445k;

    /* renamed from: l  reason: collision with root package name */
    private long f18446l = 0;

    /* renamed from: m  reason: collision with root package name */
    final ThreadPoolExecutor f18447m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C0205b((a) null));

    /* renamed from: n  reason: collision with root package name */
    private final Callable<Void> f18448n = new a();

    class a implements Callable<Void> {
        a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0027, code lost:
            return null;
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Void call() throws java.lang.Exception {
            /*
                r4 = this;
                com.bumptech.glide.disklrucache.b r0 = com.bumptech.glide.disklrucache.b.this
                monitor-enter(r0)
                com.bumptech.glide.disklrucache.b r1 = com.bumptech.glide.disklrucache.b.this     // Catch:{ all -> 0x0028 }
                java.io.Writer r1 = r1.f18443i     // Catch:{ all -> 0x0028 }
                r2 = 0
                if (r1 != 0) goto L_0x000e
                monitor-exit(r0)     // Catch:{ all -> 0x0028 }
                return r2
            L_0x000e:
                com.bumptech.glide.disklrucache.b r1 = com.bumptech.glide.disklrucache.b.this     // Catch:{ all -> 0x0028 }
                r1.L0()     // Catch:{ all -> 0x0028 }
                com.bumptech.glide.disklrucache.b r1 = com.bumptech.glide.disklrucache.b.this     // Catch:{ all -> 0x0028 }
                boolean r1 = r1.O()     // Catch:{ all -> 0x0028 }
                if (r1 == 0) goto L_0x0026
                com.bumptech.glide.disklrucache.b r1 = com.bumptech.glide.disklrucache.b.this     // Catch:{ all -> 0x0028 }
                r1.d0()     // Catch:{ all -> 0x0028 }
                com.bumptech.glide.disklrucache.b r1 = com.bumptech.glide.disklrucache.b.this     // Catch:{ all -> 0x0028 }
                r3 = 0
                int unused = r1.f18445k = r3     // Catch:{ all -> 0x0028 }
            L_0x0026:
                monitor-exit(r0)     // Catch:{ all -> 0x0028 }
                return r2
            L_0x0028:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0028 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.b.a.call():java.lang.Void");
        }
    }

    /* renamed from: com.bumptech.glide.disklrucache.b$b  reason: collision with other inner class name */
    private static final class C0205b implements ThreadFactory {
        private C0205b() {
        }

        /* synthetic */ C0205b(a aVar) {
            this();
        }

        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final d f18450a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final boolean[] f18451b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f18452c;

        private c(d dVar) {
            this.f18450a = dVar;
            this.f18451b = dVar.f18458e ? null : new boolean[b.this.f18441g];
        }

        /* synthetic */ c(b bVar, d dVar, a aVar) {
            this(dVar);
        }

        private InputStream h(int i10) throws IOException {
            synchronized (b.this) {
                if (this.f18450a.f18459f != this) {
                    throw new IllegalStateException();
                } else if (!this.f18450a.f18458e) {
                    return null;
                } else {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(this.f18450a.j(i10));
                        return fileInputStream;
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        public void a() throws IOException {
            b.this.z(this, false);
        }

        public void b() {
            if (!this.f18452c) {
                try {
                    a();
                } catch (IOException unused) {
                }
            }
        }

        public void e() throws IOException {
            b.this.z(this, true);
            this.f18452c = true;
        }

        public File f(int i10) throws IOException {
            File k10;
            synchronized (b.this) {
                if (this.f18450a.f18459f == this) {
                    if (!this.f18450a.f18458e) {
                        this.f18451b[i10] = true;
                    }
                    k10 = this.f18450a.k(i10);
                    b.this.f18435a.mkdirs();
                } else {
                    throw new IllegalStateException();
                }
            }
            return k10;
        }

        public String g(int i10) throws IOException {
            InputStream h10 = h(i10);
            if (h10 != null) {
                return b.N(h10);
            }
            return null;
        }

        public void i(int i10, String str) throws IOException {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(f(i10)), d.f18476b);
                try {
                    outputStreamWriter2.write(str);
                    d.a(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    d.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                d.a(outputStreamWriter);
                throw th;
            }
        }
    }

    private final class d {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final String f18454a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final long[] f18455b;

        /* renamed from: c  reason: collision with root package name */
        File[] f18456c;

        /* renamed from: d  reason: collision with root package name */
        File[] f18457d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f18458e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public c f18459f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public long f18460g;

        private d(String str) {
            this.f18454a = str;
            this.f18455b = new long[b.this.f18441g];
            this.f18456c = new File[b.this.f18441g];
            this.f18457d = new File[b.this.f18441g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < b.this.f18441g; i10++) {
                sb2.append(i10);
                this.f18456c[i10] = new File(b.this.f18435a, sb2.toString());
                sb2.append(".tmp");
                this.f18457d[i10] = new File(b.this.f18435a, sb2.toString());
                sb2.setLength(length);
            }
        }

        /* synthetic */ d(b bVar, String str, a aVar) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length == b.this.f18441g) {
                int i10 = 0;
                while (i10 < strArr.length) {
                    try {
                        this.f18455b[i10] = Long.parseLong(strArr[i10]);
                        i10++;
                    } catch (NumberFormatException unused) {
                        throw m(strArr);
                    }
                }
                return;
            }
            throw m(strArr);
        }

        public File j(int i10) {
            return this.f18456c[i10];
        }

        public File k(int i10) {
            return this.f18457d[i10];
        }

        public String l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long append : this.f18455b) {
                sb2.append(' ');
                sb2.append(append);
            }
            return sb2.toString();
        }
    }

    public final class e {

        /* renamed from: a  reason: collision with root package name */
        private final String f18462a;

        /* renamed from: b  reason: collision with root package name */
        private final long f18463b;

        /* renamed from: c  reason: collision with root package name */
        private final long[] f18464c;

        /* renamed from: d  reason: collision with root package name */
        private final File[] f18465d;

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f18462a = str;
            this.f18463b = j10;
            this.f18465d = fileArr;
            this.f18464c = jArr;
        }

        /* synthetic */ e(b bVar, String str, long j10, File[] fileArr, long[] jArr, a aVar) {
            this(str, j10, fileArr, jArr);
        }

        public c a() throws IOException {
            return b.this.C(this.f18462a, this.f18463b);
        }

        public File b(int i10) {
            return this.f18465d[i10];
        }

        public long c(int i10) {
            return this.f18464c[i10];
        }

        public String d(int i10) throws IOException {
            return b.N(new FileInputStream(this.f18465d[i10]));
        }
    }

    private b(File file, int i10, int i11, long j10) {
        File file2 = file;
        this.f18435a = file2;
        this.f18439e = i10;
        this.f18436b = new File(file2, f18425o);
        this.f18437c = new File(file2, f18426p);
        this.f18438d = new File(file2, f18427q);
        this.f18441g = i11;
        this.f18440f = j10;
    }

    private static void A(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized com.bumptech.glide.disklrucache.b.c C(java.lang.String r6, long r7) throws java.io.IOException {
        /*
            r5 = this;
            monitor-enter(r5)
            r5.x()     // Catch:{ all -> 0x005d }
            java.util.LinkedHashMap<java.lang.String, com.bumptech.glide.disklrucache.b$d> r0 = r5.f18444j     // Catch:{ all -> 0x005d }
            java.lang.Object r0 = r0.get(r6)     // Catch:{ all -> 0x005d }
            com.bumptech.glide.disklrucache.b$d r0 = (com.bumptech.glide.disklrucache.b.d) r0     // Catch:{ all -> 0x005d }
            r1 = -1
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r2 = 0
            if (r1 == 0) goto L_0x001f
            if (r0 == 0) goto L_0x001d
            long r3 = r0.f18460g     // Catch:{ all -> 0x005d }
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L_0x001f
        L_0x001d:
            monitor-exit(r5)
            return r2
        L_0x001f:
            if (r0 != 0) goto L_0x002c
            com.bumptech.glide.disklrucache.b$d r0 = new com.bumptech.glide.disklrucache.b$d     // Catch:{ all -> 0x005d }
            r0.<init>(r5, r6, r2)     // Catch:{ all -> 0x005d }
            java.util.LinkedHashMap<java.lang.String, com.bumptech.glide.disklrucache.b$d> r7 = r5.f18444j     // Catch:{ all -> 0x005d }
            r7.put(r6, r0)     // Catch:{ all -> 0x005d }
            goto L_0x0034
        L_0x002c:
            com.bumptech.glide.disklrucache.b$c r7 = r0.f18459f     // Catch:{ all -> 0x005d }
            if (r7 == 0) goto L_0x0034
            monitor-exit(r5)
            return r2
        L_0x0034:
            com.bumptech.glide.disklrucache.b$c r7 = new com.bumptech.glide.disklrucache.b$c     // Catch:{ all -> 0x005d }
            r7.<init>(r5, r0, r2)     // Catch:{ all -> 0x005d }
            com.bumptech.glide.disklrucache.b.c unused = r0.f18459f = r7     // Catch:{ all -> 0x005d }
            java.io.Writer r8 = r5.f18443i     // Catch:{ all -> 0x005d }
            java.lang.String r0 = "DIRTY"
            r8.append(r0)     // Catch:{ all -> 0x005d }
            java.io.Writer r8 = r5.f18443i     // Catch:{ all -> 0x005d }
            r0 = 32
            r8.append(r0)     // Catch:{ all -> 0x005d }
            java.io.Writer r8 = r5.f18443i     // Catch:{ all -> 0x005d }
            r8.append(r6)     // Catch:{ all -> 0x005d }
            java.io.Writer r6 = r5.f18443i     // Catch:{ all -> 0x005d }
            r8 = 10
            r6.append(r8)     // Catch:{ all -> 0x005d }
            java.io.Writer r6 = r5.f18443i     // Catch:{ all -> 0x005d }
            D(r6)     // Catch:{ all -> 0x005d }
            monitor-exit(r5)
            return r7
        L_0x005d:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.b.C(java.lang.String, long):com.bumptech.glide.disklrucache.b$c");
    }

    @TargetApi(26)
    private static void D(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* access modifiers changed from: private */
    public void L0() throws IOException {
        while (this.f18442h > this.f18440f) {
            l0((String) this.f18444j.entrySet().iterator().next().getKey());
        }
    }

    /* access modifiers changed from: private */
    public static String N(InputStream inputStream) throws IOException {
        return d.c(new InputStreamReader(inputStream, d.f18476b));
    }

    /* access modifiers changed from: private */
    public boolean O() {
        int i10 = this.f18445k;
        return i10 >= 2000 && i10 >= this.f18444j.size();
    }

    public static b P(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i11 > 0) {
            File file2 = new File(file, f18427q);
            if (file2.exists()) {
                File file3 = new File(file, f18425o);
                if (file3.exists()) {
                    file2.delete();
                } else {
                    x0(file2, file3, false);
                }
            }
            b bVar = new b(file, i10, i11, j10);
            if (bVar.f18436b.exists()) {
                try {
                    bVar.U();
                    bVar.R();
                    return bVar;
                } catch (IOException e10) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                    bVar.delete();
                }
            }
            file.mkdirs();
            b bVar2 = new b(file, i10, i11, j10);
            bVar2.d0();
            return bVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    private void R() throws IOException {
        A(this.f18437c);
        Iterator<d> it2 = this.f18444j.values().iterator();
        while (it2.hasNext()) {
            d next = it2.next();
            int i10 = 0;
            if (next.f18459f == null) {
                while (i10 < this.f18441g) {
                    this.f18442h += next.f18455b[i10];
                    i10++;
                }
            } else {
                c unused = next.f18459f = null;
                while (i10 < this.f18441g) {
                    A(next.j(i10));
                    A(next.k(i10));
                    i10++;
                }
                it2.remove();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:16|17|(1:19)(1:20)|21|22) */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r9.f18445k = r0 - r9.f18444j.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006c, code lost:
        if (r1.e() != false) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
        d0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0072, code lost:
        r9.f18443i = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(r9.f18436b, true), com.bumptech.glide.disklrucache.d.f18475a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x008b, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x005f */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:23:0x008c=Splitter:B:23:0x008c, B:16:0x005f=Splitter:B:16:0x005f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void U() throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r0 = ", "
            com.bumptech.glide.disklrucache.c r1 = new com.bumptech.glide.disklrucache.c
            java.io.FileInputStream r2 = new java.io.FileInputStream
            java.io.File r3 = r9.f18436b
            r2.<init>(r3)
            java.nio.charset.Charset r3 = com.bumptech.glide.disklrucache.d.f18475a
            r1.<init>(r2, r3)
            java.lang.String r2 = r1.g()     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r1.g()     // Catch:{ all -> 0x00bb }
            java.lang.String r4 = r1.g()     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = r1.g()     // Catch:{ all -> 0x00bb }
            java.lang.String r6 = r1.g()     // Catch:{ all -> 0x00bb }
            java.lang.String r7 = "libcore.io.DiskLruCache"
            boolean r7 = r7.equals(r2)     // Catch:{ all -> 0x00bb }
            if (r7 == 0) goto L_0x008c
            java.lang.String r7 = "1"
            boolean r7 = r7.equals(r3)     // Catch:{ all -> 0x00bb }
            if (r7 == 0) goto L_0x008c
            int r7 = r9.f18439e     // Catch:{ all -> 0x00bb }
            java.lang.String r7 = java.lang.Integer.toString(r7)     // Catch:{ all -> 0x00bb }
            boolean r4 = r7.equals(r4)     // Catch:{ all -> 0x00bb }
            if (r4 == 0) goto L_0x008c
            int r4 = r9.f18441g     // Catch:{ all -> 0x00bb }
            java.lang.String r4 = java.lang.Integer.toString(r4)     // Catch:{ all -> 0x00bb }
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x00bb }
            if (r4 == 0) goto L_0x008c
            java.lang.String r4 = ""
            boolean r4 = r4.equals(r6)     // Catch:{ all -> 0x00bb }
            if (r4 == 0) goto L_0x008c
            r0 = 0
        L_0x0055:
            java.lang.String r2 = r1.g()     // Catch:{ EOFException -> 0x005f }
            r9.b0(r2)     // Catch:{ EOFException -> 0x005f }
            int r0 = r0 + 1
            goto L_0x0055
        L_0x005f:
            java.util.LinkedHashMap<java.lang.String, com.bumptech.glide.disklrucache.b$d> r2 = r9.f18444j     // Catch:{ all -> 0x00bb }
            int r2 = r2.size()     // Catch:{ all -> 0x00bb }
            int r0 = r0 - r2
            r9.f18445k = r0     // Catch:{ all -> 0x00bb }
            boolean r0 = r1.e()     // Catch:{ all -> 0x00bb }
            if (r0 == 0) goto L_0x0072
            r9.d0()     // Catch:{ all -> 0x00bb }
            goto L_0x0088
        L_0x0072:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch:{ all -> 0x00bb }
            java.io.OutputStreamWriter r2 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x00bb }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x00bb }
            java.io.File r4 = r9.f18436b     // Catch:{ all -> 0x00bb }
            r5 = 1
            r3.<init>(r4, r5)     // Catch:{ all -> 0x00bb }
            java.nio.charset.Charset r4 = com.bumptech.glide.disklrucache.d.f18475a     // Catch:{ all -> 0x00bb }
            r2.<init>(r3, r4)     // Catch:{ all -> 0x00bb }
            r0.<init>(r2)     // Catch:{ all -> 0x00bb }
            r9.f18443i = r0     // Catch:{ all -> 0x00bb }
        L_0x0088:
            com.bumptech.glide.disklrucache.d.a(r1)
            return
        L_0x008c:
            java.io.IOException r4 = new java.io.IOException     // Catch:{ all -> 0x00bb }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00bb }
            r7.<init>()     // Catch:{ all -> 0x00bb }
            java.lang.String r8 = "unexpected journal header: ["
            r7.append(r8)     // Catch:{ all -> 0x00bb }
            r7.append(r2)     // Catch:{ all -> 0x00bb }
            r7.append(r0)     // Catch:{ all -> 0x00bb }
            r7.append(r3)     // Catch:{ all -> 0x00bb }
            r7.append(r0)     // Catch:{ all -> 0x00bb }
            r7.append(r5)     // Catch:{ all -> 0x00bb }
            r7.append(r0)     // Catch:{ all -> 0x00bb }
            r7.append(r6)     // Catch:{ all -> 0x00bb }
            java.lang.String r0 = "]"
            r7.append(r0)     // Catch:{ all -> 0x00bb }
            java.lang.String r0 = r7.toString()     // Catch:{ all -> 0x00bb }
            r4.<init>(r0)     // Catch:{ all -> 0x00bb }
            throw r4     // Catch:{ all -> 0x00bb }
        L_0x00bb:
            r0 = move-exception
            com.bumptech.glide.disklrucache.d.a(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.b.U():void");
    }

    private void b0(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i10 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i10);
            if (indexOf2 == -1) {
                str2 = str.substring(i10);
                if (indexOf == 6 && str.startsWith(f18433w)) {
                    this.f18444j.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i10, indexOf2);
            }
            d dVar = this.f18444j.get(str2);
            if (dVar == null) {
                dVar = new d(this, str2, (a) null);
                this.f18444j.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(f18431u)) {
                String[] split = str.substring(indexOf2 + 1).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                boolean unused = dVar.f18458e = true;
                c unused2 = dVar.f18459f = null;
                dVar.n(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(f18432v)) {
                c unused3 = dVar.f18459f = new c(this, dVar, (a) null);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(f18434x)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    public synchronized void d0() throws IOException {
        String str;
        Writer writer = this.f18443i;
        if (writer != null) {
            y(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f18437c), d.f18475a));
        try {
            bufferedWriter.write(f18428r);
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f18439e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f18441g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d next : this.f18444j.values()) {
                if (next.f18459f != null) {
                    str = "DIRTY " + next.f18454a + 10;
                } else {
                    str = "CLEAN " + next.f18454a + next.l() + 10;
                }
                bufferedWriter.write(str);
            }
            y(bufferedWriter);
            if (this.f18436b.exists()) {
                x0(this.f18436b, this.f18438d, true);
            }
            x0(this.f18437c, this.f18436b, false);
            this.f18438d.delete();
            this.f18443i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f18436b, true), d.f18475a));
        } catch (Throwable th2) {
            y(bufferedWriter);
            throw th2;
        }
    }

    private void x() {
        if (this.f18443i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private static void x0(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            A(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    private static void y(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0107, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void z(com.bumptech.glide.disklrucache.b.c r10, boolean r11) throws java.io.IOException {
        /*
            r9 = this;
            monitor-enter(r9)
            com.bumptech.glide.disklrucache.b$d r0 = r10.f18450a     // Catch:{ all -> 0x010e }
            com.bumptech.glide.disklrucache.b$c r1 = r0.f18459f     // Catch:{ all -> 0x010e }
            if (r1 != r10) goto L_0x0108
            r1 = 0
            if (r11 == 0) goto L_0x004d
            boolean r2 = r0.f18458e     // Catch:{ all -> 0x010e }
            if (r2 != 0) goto L_0x004d
            r2 = r1
        L_0x0015:
            int r3 = r9.f18441g     // Catch:{ all -> 0x010e }
            if (r2 >= r3) goto L_0x004d
            boolean[] r3 = r10.f18451b     // Catch:{ all -> 0x010e }
            boolean r3 = r3[r2]     // Catch:{ all -> 0x010e }
            if (r3 == 0) goto L_0x0033
            java.io.File r3 = r0.k(r2)     // Catch:{ all -> 0x010e }
            boolean r3 = r3.exists()     // Catch:{ all -> 0x010e }
            if (r3 != 0) goto L_0x0030
            r10.a()     // Catch:{ all -> 0x010e }
            monitor-exit(r9)
            return
        L_0x0030:
            int r2 = r2 + 1
            goto L_0x0015
        L_0x0033:
            r10.a()     // Catch:{ all -> 0x010e }
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x010e }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x010e }
            r11.<init>()     // Catch:{ all -> 0x010e }
            java.lang.String r0 = "Newly created entry didn't create value for index "
            r11.append(r0)     // Catch:{ all -> 0x010e }
            r11.append(r2)     // Catch:{ all -> 0x010e }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x010e }
            r10.<init>(r11)     // Catch:{ all -> 0x010e }
            throw r10     // Catch:{ all -> 0x010e }
        L_0x004d:
            int r10 = r9.f18441g     // Catch:{ all -> 0x010e }
            if (r1 >= r10) goto L_0x0081
            java.io.File r10 = r0.k(r1)     // Catch:{ all -> 0x010e }
            if (r11 == 0) goto L_0x007b
            boolean r2 = r10.exists()     // Catch:{ all -> 0x010e }
            if (r2 == 0) goto L_0x007e
            java.io.File r2 = r0.j(r1)     // Catch:{ all -> 0x010e }
            r10.renameTo(r2)     // Catch:{ all -> 0x010e }
            long[] r10 = r0.f18455b     // Catch:{ all -> 0x010e }
            r3 = r10[r1]     // Catch:{ all -> 0x010e }
            long r5 = r2.length()     // Catch:{ all -> 0x010e }
            long[] r10 = r0.f18455b     // Catch:{ all -> 0x010e }
            r10[r1] = r5     // Catch:{ all -> 0x010e }
            long r7 = r9.f18442h     // Catch:{ all -> 0x010e }
            long r7 = r7 - r3
            long r7 = r7 + r5
            r9.f18442h = r7     // Catch:{ all -> 0x010e }
            goto L_0x007e
        L_0x007b:
            A(r10)     // Catch:{ all -> 0x010e }
        L_0x007e:
            int r1 = r1 + 1
            goto L_0x004d
        L_0x0081:
            int r10 = r9.f18445k     // Catch:{ all -> 0x010e }
            r1 = 1
            int r10 = r10 + r1
            r9.f18445k = r10     // Catch:{ all -> 0x010e }
            r10 = 0
            com.bumptech.glide.disklrucache.b.c unused = r0.f18459f = r10     // Catch:{ all -> 0x010e }
            boolean r10 = r0.f18458e     // Catch:{ all -> 0x010e }
            r10 = r10 | r11
            r2 = 10
            r3 = 32
            if (r10 == 0) goto L_0x00c9
            boolean unused = r0.f18458e = r1     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            java.lang.String r1 = "CLEAN"
            r10.append(r1)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            r10.append(r3)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            java.lang.String r1 = r0.f18454a     // Catch:{ all -> 0x010e }
            r10.append(r1)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            java.lang.String r1 = r0.l()     // Catch:{ all -> 0x010e }
            r10.append(r1)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            r10.append(r2)     // Catch:{ all -> 0x010e }
            if (r11 == 0) goto L_0x00ec
            long r10 = r9.f18446l     // Catch:{ all -> 0x010e }
            r1 = 1
            long r1 = r1 + r10
            r9.f18446l = r1     // Catch:{ all -> 0x010e }
            long unused = r0.f18460g = r10     // Catch:{ all -> 0x010e }
            goto L_0x00ec
        L_0x00c9:
            java.util.LinkedHashMap<java.lang.String, com.bumptech.glide.disklrucache.b$d> r10 = r9.f18444j     // Catch:{ all -> 0x010e }
            java.lang.String r11 = r0.f18454a     // Catch:{ all -> 0x010e }
            r10.remove(r11)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            java.lang.String r11 = "REMOVE"
            r10.append(r11)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            r10.append(r3)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            java.lang.String r11 = r0.f18454a     // Catch:{ all -> 0x010e }
            r10.append(r11)     // Catch:{ all -> 0x010e }
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            r10.append(r2)     // Catch:{ all -> 0x010e }
        L_0x00ec:
            java.io.Writer r10 = r9.f18443i     // Catch:{ all -> 0x010e }
            D(r10)     // Catch:{ all -> 0x010e }
            long r10 = r9.f18442h     // Catch:{ all -> 0x010e }
            long r0 = r9.f18440f     // Catch:{ all -> 0x010e }
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 > 0) goto L_0x00ff
            boolean r10 = r9.O()     // Catch:{ all -> 0x010e }
            if (r10 == 0) goto L_0x0106
        L_0x00ff:
            java.util.concurrent.ThreadPoolExecutor r10 = r9.f18447m     // Catch:{ all -> 0x010e }
            java.util.concurrent.Callable<java.lang.Void> r11 = r9.f18448n     // Catch:{ all -> 0x010e }
            r10.submit(r11)     // Catch:{ all -> 0x010e }
        L_0x0106:
            monitor-exit(r9)
            return
        L_0x0108:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch:{ all -> 0x010e }
            r10.<init>()     // Catch:{ all -> 0x010e }
            throw r10     // Catch:{ all -> 0x010e }
        L_0x010e:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.b.z(com.bumptech.glide.disklrucache.b$c, boolean):void");
    }

    public c B(String str) throws IOException {
        return C(str, -1);
    }

    public synchronized void D0(long j10) {
        this.f18440f = j10;
        this.f18447m.submit(this.f18448n);
    }

    public synchronized long E0() {
        return this.f18442h;
    }

    public synchronized e F(String str) throws IOException {
        x();
        d dVar = this.f18444j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f18458e) {
            return null;
        }
        for (File exists : dVar.f18456c) {
            if (!exists.exists()) {
                return null;
            }
        }
        this.f18445k++;
        this.f18443i.append(f18434x);
        this.f18443i.append(' ');
        this.f18443i.append(str);
        this.f18443i.append(10);
        if (O()) {
            this.f18447m.submit(this.f18448n);
        }
        return new e(this, str, dVar.f18460g, dVar.f18456c, dVar.f18455b, (a) null);
    }

    public File I() {
        return this.f18435a;
    }

    public synchronized long M() {
        return this.f18440f;
    }

    public synchronized void close() throws IOException {
        if (this.f18443i != null) {
            Iterator it2 = new ArrayList(this.f18444j.values()).iterator();
            while (it2.hasNext()) {
                d dVar = (d) it2.next();
                if (dVar.f18459f != null) {
                    dVar.f18459f.a();
                }
            }
            L0();
            y(this.f18443i);
            this.f18443i = null;
        }
    }

    public void delete() throws IOException {
        close();
        d.b(this.f18435a);
    }

    public synchronized void flush() throws IOException {
        x();
        L0();
        D(this.f18443i);
    }

    public synchronized boolean isClosed() {
        return this.f18443i == null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x008c, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x008e, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean l0(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            monitor-enter(r7)
            r7.x()     // Catch:{ all -> 0x008f }
            java.util.LinkedHashMap<java.lang.String, com.bumptech.glide.disklrucache.b$d> r0 = r7.f18444j     // Catch:{ all -> 0x008f }
            java.lang.Object r0 = r0.get(r8)     // Catch:{ all -> 0x008f }
            com.bumptech.glide.disklrucache.b$d r0 = (com.bumptech.glide.disklrucache.b.d) r0     // Catch:{ all -> 0x008f }
            r1 = 0
            if (r0 == 0) goto L_0x008d
            com.bumptech.glide.disklrucache.b$c r2 = r0.f18459f     // Catch:{ all -> 0x008f }
            if (r2 == 0) goto L_0x0017
            goto L_0x008d
        L_0x0017:
            int r2 = r7.f18441g     // Catch:{ all -> 0x008f }
            if (r1 >= r2) goto L_0x0059
            java.io.File r2 = r0.j(r1)     // Catch:{ all -> 0x008f }
            boolean r3 = r2.exists()     // Catch:{ all -> 0x008f }
            if (r3 == 0) goto L_0x0043
            boolean r3 = r2.delete()     // Catch:{ all -> 0x008f }
            if (r3 == 0) goto L_0x002c
            goto L_0x0043
        L_0x002c:
            java.io.IOException r8 = new java.io.IOException     // Catch:{ all -> 0x008f }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x008f }
            r0.<init>()     // Catch:{ all -> 0x008f }
            java.lang.String r1 = "failed to delete "
            r0.append(r1)     // Catch:{ all -> 0x008f }
            r0.append(r2)     // Catch:{ all -> 0x008f }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x008f }
            r8.<init>(r0)     // Catch:{ all -> 0x008f }
            throw r8     // Catch:{ all -> 0x008f }
        L_0x0043:
            long r2 = r7.f18442h     // Catch:{ all -> 0x008f }
            long[] r4 = r0.f18455b     // Catch:{ all -> 0x008f }
            r5 = r4[r1]     // Catch:{ all -> 0x008f }
            long r2 = r2 - r5
            r7.f18442h = r2     // Catch:{ all -> 0x008f }
            long[] r2 = r0.f18455b     // Catch:{ all -> 0x008f }
            r3 = 0
            r2[r1] = r3     // Catch:{ all -> 0x008f }
            int r1 = r1 + 1
            goto L_0x0017
        L_0x0059:
            int r0 = r7.f18445k     // Catch:{ all -> 0x008f }
            r1 = 1
            int r0 = r0 + r1
            r7.f18445k = r0     // Catch:{ all -> 0x008f }
            java.io.Writer r0 = r7.f18443i     // Catch:{ all -> 0x008f }
            java.lang.String r2 = "REMOVE"
            r0.append(r2)     // Catch:{ all -> 0x008f }
            java.io.Writer r0 = r7.f18443i     // Catch:{ all -> 0x008f }
            r2 = 32
            r0.append(r2)     // Catch:{ all -> 0x008f }
            java.io.Writer r0 = r7.f18443i     // Catch:{ all -> 0x008f }
            r0.append(r8)     // Catch:{ all -> 0x008f }
            java.io.Writer r0 = r7.f18443i     // Catch:{ all -> 0x008f }
            r2 = 10
            r0.append(r2)     // Catch:{ all -> 0x008f }
            java.util.LinkedHashMap<java.lang.String, com.bumptech.glide.disklrucache.b$d> r0 = r7.f18444j     // Catch:{ all -> 0x008f }
            r0.remove(r8)     // Catch:{ all -> 0x008f }
            boolean r8 = r7.O()     // Catch:{ all -> 0x008f }
            if (r8 == 0) goto L_0x008b
            java.util.concurrent.ThreadPoolExecutor r8 = r7.f18447m     // Catch:{ all -> 0x008f }
            java.util.concurrent.Callable<java.lang.Void> r0 = r7.f18448n     // Catch:{ all -> 0x008f }
            r8.submit(r0)     // Catch:{ all -> 0x008f }
        L_0x008b:
            monitor-exit(r7)
            return r1
        L_0x008d:
            monitor-exit(r7)
            return r1
        L_0x008f:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.b.l0(java.lang.String):boolean");
    }
}
