package androidx.dynamicanimation.animation;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import androidx.collection.l;
import java.util.ArrayList;

class a {

    /* renamed from: g  reason: collision with root package name */
    private static final long f11058g = 10;

    /* renamed from: h  reason: collision with root package name */
    public static final ThreadLocal<a> f11059h = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final l<b, Long> f11060a = new l<>();

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<b> f11061b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final C0092a f11062c = new C0092a();

    /* renamed from: d  reason: collision with root package name */
    private c f11063d;

    /* renamed from: e  reason: collision with root package name */
    long f11064e = 0;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11065f = false;

    /* renamed from: androidx.dynamicanimation.animation.a$a  reason: collision with other inner class name */
    class C0092a {
        C0092a() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            a.this.f11064e = SystemClock.uptimeMillis();
            a aVar = a.this;
            aVar.c(aVar.f11064e);
            if (a.this.f11061b.size() > 0) {
                a.this.f().a();
            }
        }
    }

    interface b {
        boolean a(long j10);
    }

    static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final C0092a f11067a;

        c(C0092a aVar) {
            this.f11067a = aVar;
        }

        /* access modifiers changed from: package-private */
        public abstract void a();
    }

    private static class d extends c {

        /* renamed from: b  reason: collision with root package name */
        private final Runnable f11068b = new C0093a();

        /* renamed from: c  reason: collision with root package name */
        private final Handler f11069c = new Handler(Looper.myLooper());

        /* renamed from: d  reason: collision with root package name */
        long f11070d = -1;

        /* renamed from: androidx.dynamicanimation.animation.a$d$a  reason: collision with other inner class name */
        class C0093a implements Runnable {
            C0093a() {
            }

            public void run() {
                d.this.f11070d = SystemClock.uptimeMillis();
                d.this.f11067a.a();
            }
        }

        d(C0092a aVar) {
            super(aVar);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f11069c.postDelayed(this.f11068b, Math.max(a.f11058g - (SystemClock.uptimeMillis() - this.f11070d), 0));
        }
    }

    @RequiresApi(16)
    private static class e extends c {

        /* renamed from: b  reason: collision with root package name */
        private final Choreographer f11072b = Choreographer.getInstance();

        /* renamed from: c  reason: collision with root package name */
        private final Choreographer.FrameCallback f11073c = new C0094a();

        /* renamed from: androidx.dynamicanimation.animation.a$e$a  reason: collision with other inner class name */
        class C0094a implements Choreographer.FrameCallback {
            C0094a() {
            }

            public void doFrame(long j10) {
                e.this.f11067a.a();
            }
        }

        e(C0092a aVar) {
            super(aVar);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f11072b.postFrameCallback(this.f11073c);
        }
    }

    a() {
    }

    private void b() {
        if (this.f11065f) {
            for (int size = this.f11061b.size() - 1; size >= 0; size--) {
                if (this.f11061b.get(size) == null) {
                    this.f11061b.remove(size);
                }
            }
            this.f11065f = false;
        }
    }

    public static long d() {
        ThreadLocal<a> threadLocal = f11059h;
        if (threadLocal.get() == null) {
            return 0;
        }
        return threadLocal.get().f11064e;
    }

    public static a e() {
        ThreadLocal<a> threadLocal = f11059h;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        return threadLocal.get();
    }

    private boolean g(b bVar, long j10) {
        Long l10 = this.f11060a.get(bVar);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f11060a.remove(bVar);
        return true;
    }

    public void a(b bVar, long j10) {
        if (this.f11061b.size() == 0) {
            f().a();
        }
        if (!this.f11061b.contains(bVar)) {
            this.f11061b.add(bVar);
        }
        if (j10 > 0) {
            this.f11060a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    /* access modifiers changed from: package-private */
    public void c(long j10) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f11061b.size(); i10++) {
            b bVar = this.f11061b.get(i10);
            if (bVar != null && g(bVar, uptimeMillis)) {
                bVar.a(j10);
            }
        }
        b();
    }

    /* access modifiers changed from: package-private */
    public c f() {
        if (this.f11063d == null) {
            this.f11063d = new e(this.f11062c);
        }
        return this.f11063d;
    }

    public void h(b bVar) {
        this.f11060a.remove(bVar);
        int indexOf = this.f11061b.indexOf(bVar);
        if (indexOf >= 0) {
            this.f11061b.set(indexOf, (Object) null);
            this.f11065f = true;
        }
    }

    public void i(c cVar) {
        this.f11063d = cVar;
    }
}
