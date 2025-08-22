package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.core.provider.FontsContractCompat;
import androidx.core.provider.f;
import androidx.core.util.r;
import androidx.emoji2.text.EmojiCompat;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

public class j extends EmojiCompat.c {

    /* renamed from: j  reason: collision with root package name */
    private static final b f11350j = new b();

    public static class a extends d {

        /* renamed from: a  reason: collision with root package name */
        private final long f11351a;

        /* renamed from: b  reason: collision with root package name */
        private long f11352b;

        public a(long j10) {
            this.f11351a = j10;
        }

        public long a() {
            if (this.f11352b == 0) {
                this.f11352b = SystemClock.uptimeMillis();
                return 0;
            }
            long uptimeMillis = SystemClock.uptimeMillis() - this.f11352b;
            if (uptimeMillis > this.f11351a) {
                return -1;
            }
            return Math.min(Math.max(uptimeMillis, 1000), this.f11351a - uptimeMillis);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class b {
        @Nullable
        public Typeface a(@NonNull Context context, @NonNull FontsContractCompat.c cVar) throws PackageManager.NameNotFoundException {
            return FontsContractCompat.a(context, (CancellationSignal) null, new FontsContractCompat.c[]{cVar});
        }

        @NonNull
        public FontsContractCompat.b b(@NonNull Context context, @NonNull f fVar) throws PackageManager.NameNotFoundException {
            return FontsContractCompat.b(context, (CancellationSignal) null, fVar);
        }

        public void c(@NonNull Context context, @NonNull Uri uri, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        public void d(@NonNull Context context, @NonNull ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    private static class c implements EmojiCompat.g {

        /* renamed from: l  reason: collision with root package name */
        private static final String f11353l = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface";
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f11354a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final f f11355b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        private final b f11356c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        private final Object f11357d = new Object();
        @GuardedBy("mLock")
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private Handler f11358e;
        @GuardedBy("mLock")
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private Executor f11359f;
        @GuardedBy("mLock")
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private ThreadPoolExecutor f11360g;
        @GuardedBy("mLock")
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private d f11361h;
        @GuardedBy("mLock")
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        EmojiCompat.h f11362i;
        @GuardedBy("mLock")
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private ContentObserver f11363j;
        @GuardedBy("mLock")
        @Nullable

        /* renamed from: k  reason: collision with root package name */
        private Runnable f11364k;

        class a extends ContentObserver {
            a(Handler handler) {
                super(handler);
            }

            public void onChange(boolean z10, Uri uri) {
                c.this.d();
            }
        }

        c(@NonNull Context context, @NonNull f fVar, @NonNull b bVar) {
            r.m(context, "Context cannot be null");
            r.m(fVar, "FontRequest cannot be null");
            this.f11354a = context.getApplicationContext();
            this.f11355b = fVar;
            this.f11356c = bVar;
        }

        private void b() {
            synchronized (this.f11357d) {
                this.f11362i = null;
                ContentObserver contentObserver = this.f11363j;
                if (contentObserver != null) {
                    this.f11356c.d(this.f11354a, contentObserver);
                    this.f11363j = null;
                }
                Handler handler = this.f11358e;
                if (handler != null) {
                    handler.removeCallbacks(this.f11364k);
                }
                this.f11358e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f11360g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f11359f = null;
                this.f11360g = null;
            }
        }

        @WorkerThread
        private FontsContractCompat.c e() {
            try {
                FontsContractCompat.b b10 = this.f11356c.b(this.f11354a, this.f11355b);
                if (b10.c() == 0) {
                    FontsContractCompat.c[] b11 = b10.b();
                    if (b11 != null && b11.length != 0) {
                        return b11[0];
                    }
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                throw new RuntimeException("fetchFonts failed (" + b10.c() + ")");
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }

        @RequiresApi(19)
        @WorkerThread
        private void f(Uri uri, long j10) {
            synchronized (this.f11357d) {
                Handler handler = this.f11358e;
                if (handler == null) {
                    handler = c.e();
                    this.f11358e = handler;
                }
                if (this.f11363j == null) {
                    a aVar = new a(handler);
                    this.f11363j = aVar;
                    this.f11356c.c(this.f11354a, uri, aVar);
                }
                if (this.f11364k == null) {
                    this.f11364k = new l(this);
                }
                handler.postDelayed(this.f11364k, j10);
            }
        }

        @RequiresApi(19)
        public void a(@NonNull EmojiCompat.h hVar) {
            r.m(hVar, "LoaderCallback cannot be null");
            synchronized (this.f11357d) {
                this.f11362i = hVar;
            }
            d();
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0013, code lost:
            if (r1 != 2) goto L_0x0034;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0015, code lost:
            r2 = r7.f11357d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0017, code lost:
            monitor-enter(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
            r3 = r7.f11361h;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x001a, code lost:
            if (r3 == null) goto L_0x002f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x001c, code lost:
            r3 = r3.a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0024, code lost:
            if (r3 < 0) goto L_0x002f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0026, code lost:
            f(r0.d(), r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x002d, code lost:
            monitor-exit(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x002e, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x002f, code lost:
            monitor-exit(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0034, code lost:
            if (r1 != 0) goto L_0x0078;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
            androidx.core.os.b0.b(f11353l);
            r1 = r7.f11356c.a(r7.f11354a, r0);
            r0 = androidx.core.graphics.j3.f(r7.f11354a, (android.os.CancellationSignal) null, r0.d());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x004e, code lost:
            if (r0 == null) goto L_0x006b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0050, code lost:
            if (r1 == null) goto L_0x006b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x0052, code lost:
            r0 = androidx.emoji2.text.n.e(r1, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
            androidx.core.os.b0.d();
            r1 = r7.f11357d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x005b, code lost:
            monitor-enter(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
            r2 = r7.f11362i;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x005e, code lost:
            if (r2 == null) goto L_0x0063;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x0060, code lost:
            r2.b(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x0063, code lost:
            monitor-exit(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
            b();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x0072, code lost:
            throw new java.lang.RuntimeException("Unable to open file.");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0073, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
            androidx.core.os.b0.d();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x0077, code lost:
            throw r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:0x0093, code lost:
            throw new java.lang.RuntimeException("fetchFonts result is not OK. (" + r1 + ")");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x0094, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:0x0097, code lost:
            monitor-enter(r7.f11357d);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
            r2 = r7.f11362i;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:63:0x009a, code lost:
            if (r2 != null) goto L_0x009c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:64:0x009c, code lost:
            r2.a(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:66:0x00a0, code lost:
            b();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:83:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:84:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
            r0 = e();
            r1 = r0.b();
         */
        @androidx.annotation.RequiresApi(19)
        @androidx.annotation.WorkerThread
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c() {
            /*
                r7 = this;
                java.lang.Object r0 = r7.f11357d
                monitor-enter(r0)
                androidx.emoji2.text.EmojiCompat$h r1 = r7.f11362i     // Catch:{ all -> 0x00a7 }
                if (r1 != 0) goto L_0x0009
                monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
                return
            L_0x0009:
                monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
                androidx.core.provider.FontsContractCompat$c r0 = r7.e()     // Catch:{ all -> 0x0094 }
                int r1 = r0.b()     // Catch:{ all -> 0x0094 }
                r2 = 2
                if (r1 != r2) goto L_0x0034
                java.lang.Object r2 = r7.f11357d     // Catch:{ all -> 0x0094 }
                monitor-enter(r2)     // Catch:{ all -> 0x0094 }
                androidx.emoji2.text.j$d r3 = r7.f11361h     // Catch:{ all -> 0x0031 }
                if (r3 == 0) goto L_0x002f
                long r3 = r3.a()     // Catch:{ all -> 0x0031 }
                r5 = 0
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 < 0) goto L_0x002f
                android.net.Uri r0 = r0.d()     // Catch:{ all -> 0x0031 }
                r7.f(r0, r3)     // Catch:{ all -> 0x0031 }
                monitor-exit(r2)     // Catch:{ all -> 0x0031 }
                return
            L_0x002f:
                monitor-exit(r2)     // Catch:{ all -> 0x0031 }
                goto L_0x0034
            L_0x0031:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0031 }
                throw r0     // Catch:{ all -> 0x0094 }
            L_0x0034:
                if (r1 != 0) goto L_0x0078
                java.lang.String r1 = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"
                androidx.core.os.b0.b(r1)     // Catch:{ all -> 0x0073 }
                androidx.emoji2.text.j$b r1 = r7.f11356c     // Catch:{ all -> 0x0073 }
                android.content.Context r2 = r7.f11354a     // Catch:{ all -> 0x0073 }
                android.graphics.Typeface r1 = r1.a(r2, r0)     // Catch:{ all -> 0x0073 }
                android.content.Context r2 = r7.f11354a     // Catch:{ all -> 0x0073 }
                android.net.Uri r0 = r0.d()     // Catch:{ all -> 0x0073 }
                r3 = 0
                java.nio.ByteBuffer r0 = androidx.core.graphics.j3.f(r2, r3, r0)     // Catch:{ all -> 0x0073 }
                if (r0 == 0) goto L_0x006b
                if (r1 == 0) goto L_0x006b
                androidx.emoji2.text.n r0 = androidx.emoji2.text.n.e(r1, r0)     // Catch:{ all -> 0x0073 }
                androidx.core.os.b0.d()     // Catch:{ all -> 0x0094 }
                java.lang.Object r1 = r7.f11357d     // Catch:{ all -> 0x0094 }
                monitor-enter(r1)     // Catch:{ all -> 0x0094 }
                androidx.emoji2.text.EmojiCompat$h r2 = r7.f11362i     // Catch:{ all -> 0x0068 }
                if (r2 == 0) goto L_0x0063
                r2.b(r0)     // Catch:{ all -> 0x0068 }
            L_0x0063:
                monitor-exit(r1)     // Catch:{ all -> 0x0068 }
                r7.b()     // Catch:{ all -> 0x0094 }
                goto L_0x00a3
            L_0x0068:
                r0 = move-exception
                monitor-exit(r1)     // Catch:{ all -> 0x0068 }
                throw r0     // Catch:{ all -> 0x0094 }
            L_0x006b:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x0073 }
                java.lang.String r1 = "Unable to open file."
                r0.<init>(r1)     // Catch:{ all -> 0x0073 }
                throw r0     // Catch:{ all -> 0x0073 }
            L_0x0073:
                r0 = move-exception
                androidx.core.os.b0.d()     // Catch:{ all -> 0x0094 }
                throw r0     // Catch:{ all -> 0x0094 }
            L_0x0078:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x0094 }
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0094 }
                r2.<init>()     // Catch:{ all -> 0x0094 }
                java.lang.String r3 = "fetchFonts result is not OK. ("
                r2.append(r3)     // Catch:{ all -> 0x0094 }
                r2.append(r1)     // Catch:{ all -> 0x0094 }
                java.lang.String r1 = ")"
                r2.append(r1)     // Catch:{ all -> 0x0094 }
                java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0094 }
                r0.<init>(r1)     // Catch:{ all -> 0x0094 }
                throw r0     // Catch:{ all -> 0x0094 }
            L_0x0094:
                r0 = move-exception
                java.lang.Object r1 = r7.f11357d
                monitor-enter(r1)
                androidx.emoji2.text.EmojiCompat$h r2 = r7.f11362i     // Catch:{ all -> 0x00a4 }
                if (r2 == 0) goto L_0x009f
                r2.a(r0)     // Catch:{ all -> 0x00a4 }
            L_0x009f:
                monitor-exit(r1)     // Catch:{ all -> 0x00a4 }
                r7.b()
            L_0x00a3:
                return
            L_0x00a4:
                r0 = move-exception
                monitor-exit(r1)     // Catch:{ all -> 0x00a4 }
                throw r0
            L_0x00a7:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.j.c.c():void");
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(19)
        public void d() {
            synchronized (this.f11357d) {
                if (this.f11362i != null) {
                    if (this.f11359f == null) {
                        ThreadPoolExecutor c10 = c.c("emojiCompat");
                        this.f11360g = c10;
                        this.f11359f = c10;
                    }
                    this.f11359f.execute(new k(this));
                }
            }
        }

        public void g(@NonNull Executor executor) {
            synchronized (this.f11357d) {
                this.f11359f = executor;
            }
        }

        public void h(@Nullable d dVar) {
            synchronized (this.f11357d) {
                this.f11361h = dVar;
            }
        }
    }

    public static abstract class d {
        public abstract long a();
    }

    public j(@NonNull Context context, @NonNull f fVar) {
        super(new c(context, fVar, f11350j));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public j(@NonNull Context context, @NonNull f fVar, @NonNull b bVar) {
        super(new c(context, fVar, bVar));
    }

    @NonNull
    @Deprecated
    public j k(@Nullable Handler handler) {
        if (handler == null) {
            return this;
        }
        l(c.b(handler));
        return this;
    }

    @NonNull
    public j l(@NonNull Executor executor) {
        ((c) a()).g(executor);
        return this;
    }

    @NonNull
    public j m(@Nullable d dVar) {
        ((c) a()).h(dVar);
        return this;
    }
}
