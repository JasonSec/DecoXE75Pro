package androidx.appsearch.localstorage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.appsearch.app.c;
import androidx.appsearch.app.j;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.appsearch.localstorage.stats.InitializeStats;
import androidx.appsearch.localstorage.stats.a;
import androidx.core.util.r;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class m {

    /* renamed from: b  reason: collision with root package name */
    private static final String f2030b = "AppSearchLocalStorage";

    /* renamed from: c  reason: collision with root package name */
    private static final String f2031c = "appsearch";

    /* renamed from: d  reason: collision with root package name */
    static final Executor f2032d = Executors.newCachedThreadPool();

    /* renamed from: e  reason: collision with root package name */
    private static volatile m f2033e;

    /* renamed from: a  reason: collision with root package name */
    private final b f2034a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final Context f2035a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f2036b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        final c f2037c;

        /* renamed from: androidx.appsearch.localstorage.m$a$a  reason: collision with other inner class name */
        public static final class C0017a {

            /* renamed from: a  reason: collision with root package name */
            private final Context f2038a;

            /* renamed from: b  reason: collision with root package name */
            private Executor f2039b;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private c f2040c;

            public C0017a(@NonNull Context context) {
                this.f2038a = (Context) r.l(context);
            }

            @NonNull
            public a a() {
                if (this.f2039b == null) {
                    this.f2039b = m.f2032d;
                }
                return new a(this.f2038a, this.f2039b, this.f2040c);
            }

            @NonNull
            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            public C0017a b(@NonNull c cVar) {
                this.f2040c = (c) r.l(cVar);
                return this;
            }

            @NonNull
            public C0017a c(@NonNull Executor executor) {
                r.l(executor);
                this.f2039b = executor;
                return this;
            }
        }

        a(@NonNull Context context, @NonNull Executor executor, @Nullable c cVar) {
            this.f2035a = (Context) r.l(context);
            this.f2036b = (Executor) r.l(executor);
            this.f2037c = cVar;
        }

        @NonNull
        public Executor a() {
            return this.f2036b;
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        final Context f2041a;

        /* renamed from: b  reason: collision with root package name */
        final String f2042b;

        /* renamed from: c  reason: collision with root package name */
        final Executor f2043c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        final c f2044d;

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final Context f2045a;

            /* renamed from: b  reason: collision with root package name */
            private final String f2046b;

            /* renamed from: c  reason: collision with root package name */
            private Executor f2047c;
            @Nullable

            /* renamed from: d  reason: collision with root package name */
            private c f2048d;

            public a(@NonNull Context context, @NonNull String str) {
                this.f2045a = (Context) r.l(context);
                r.l(str);
                if (!str.contains(com.tplink.tpm5.component.more.wan.b.K)) {
                    this.f2046b = str;
                    return;
                }
                throw new IllegalArgumentException("Database name cannot contain '/'");
            }

            @NonNull
            public b a() {
                if (this.f2047c == null) {
                    this.f2047c = m.f2032d;
                }
                return new b(this.f2045a, this.f2046b, this.f2047c, this.f2048d);
            }

            @NonNull
            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            public a b(@NonNull c cVar) {
                this.f2048d = (c) r.l(cVar);
                return this;
            }

            @NonNull
            public a c(@NonNull Executor executor) {
                this.f2047c = (Executor) r.l(executor);
                return this;
            }
        }

        b(@NonNull Context context, @NonNull String str, @NonNull Executor executor, @Nullable c cVar) {
            this.f2041a = (Context) r.l(context);
            this.f2042b = (String) r.l(str);
            this.f2043c = (Executor) r.l(executor);
            this.f2044d = cVar;
        }

        @NonNull
        public String a() {
            return this.f2042b;
        }

        @NonNull
        public Executor b() {
            return this.f2043c;
        }
    }

    @WorkerThread
    private m(@NonNull Context context, @NonNull Executor executor, @Nullable c cVar) throws AppSearchException {
        r.l(context);
        File file = new File(context.getFilesDir(), f2031c);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        InitializeStats.a aVar = cVar != null ? new InitializeStats.a() : null;
        this.f2034a = b.z(file, new g0(), aVar, new h());
        if (cVar != null) {
            aVar.r((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
            cVar.d(aVar.a());
        }
        executor.execute(new l(this, cVar));
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static e3.a<j> d(@NonNull a aVar) {
        r.l(aVar);
        return i.b.b(aVar.f2036b, new j(aVar));
    }

    @NonNull
    public static e3.a<c> e(@NonNull b bVar) {
        r.l(bVar);
        return i.b.b(bVar.f2043c, new k(bVar));
    }

    /* access modifiers changed from: private */
    @NonNull
    public j f(@NonNull a aVar) {
        return new g(this.f2034a, aVar.f2036b, new a(), aVar.f2035a, aVar.f2037c);
    }

    /* access modifiers changed from: private */
    @NonNull
    public c g(@NonNull b bVar) {
        return new f0(this.f2034a, bVar.f2043c, new a(), bVar.f2041a.getPackageName(), bVar.f2042b, bVar.f2044d);
    }

    @WorkerThread
    @VisibleForTesting
    @NonNull
    static m h(@NonNull Context context, @NonNull Executor executor, @Nullable c cVar) throws AppSearchException {
        r.l(context);
        if (f2033e == null) {
            synchronized (m.class) {
                if (f2033e == null) {
                    f2033e = new m(context, executor, cVar);
                }
            }
        }
        return f2033e;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(c cVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        a.C0018a aVar = null;
        if (cVar != null) {
            try {
                aVar = new a.C0018a();
            } catch (AppSearchException e10) {
                Log.w(f2030b, "Error occurred when check for optimize", e10);
                if (aVar != null) {
                    androidx.appsearch.localstorage.stats.a a10 = aVar.l((int) (SystemClock.elapsedRealtime() - elapsedRealtime)).a();
                    if (cVar == null || a10.f() <= 0) {
                        return;
                    }
                } else {
                    return;
                }
            } catch (Throwable th2) {
                if (aVar != null) {
                    androidx.appsearch.localstorage.stats.a a11 = aVar.l((int) (SystemClock.elapsedRealtime() - elapsedRealtime)).a();
                    if (cVar != null && a11.f() > 0) {
                        cVar.f(aVar.a());
                    }
                }
                throw th2;
            }
        }
        this.f2034a.q(aVar);
        if (aVar != null) {
            androidx.appsearch.localstorage.stats.a a12 = aVar.l((int) (SystemClock.elapsedRealtime() - elapsedRealtime)).a();
            if (cVar == null || a12.f() <= 0) {
                return;
            }
            cVar.f(aVar.a());
        }
    }
}
