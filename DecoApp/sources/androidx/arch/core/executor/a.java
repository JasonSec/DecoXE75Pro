package androidx.arch.core.executor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class a extends d {

    /* renamed from: c  reason: collision with root package name */
    private static volatile a f2293c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private static final Executor f2294d = new C0019a();
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private static final Executor f2295e = new b();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private d f2296a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private d f2297b;

    /* renamed from: androidx.arch.core.executor.a$a  reason: collision with other inner class name */
    static class C0019a implements Executor {
        C0019a() {
        }

        public void execute(Runnable runnable) {
            a.f().d(runnable);
        }
    }

    static class b implements Executor {
        b() {
        }

        public void execute(Runnable runnable) {
            a.f().a(runnable);
        }
    }

    private a() {
        c cVar = new c();
        this.f2297b = cVar;
        this.f2296a = cVar;
    }

    @NonNull
    public static Executor e() {
        return f2295e;
    }

    @NonNull
    public static a f() {
        if (f2293c != null) {
            return f2293c;
        }
        synchronized (a.class) {
            if (f2293c == null) {
                f2293c = new a();
            }
        }
        return f2293c;
    }

    @NonNull
    public static Executor g() {
        return f2294d;
    }

    public void a(Runnable runnable) {
        this.f2296a.a(runnable);
    }

    public boolean c() {
        return this.f2296a.c();
    }

    public void d(Runnable runnable) {
        this.f2296a.d(runnable);
    }

    public void h(@Nullable d dVar) {
        if (dVar == null) {
            dVar = this.f2297b;
        }
        this.f2296a = dVar;
    }
}
