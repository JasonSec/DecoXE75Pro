package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

class d {

    /* renamed from: e  reason: collision with root package name */
    static final int f25028e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static final int f25029f = 1500;

    /* renamed from: g  reason: collision with root package name */
    private static final int f25030g = 2750;

    /* renamed from: h  reason: collision with root package name */
    private static d f25031h;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Object f25032a = new Object();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Handler f25033b = new Handler(Looper.getMainLooper(), new a());
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private c f25034c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private c f25035d;

    class a implements Handler.Callback {
        a() {
        }

        public boolean handleMessage(@NonNull Message message) {
            if (message.what != 0) {
                return false;
            }
            d.this.d((c) message.obj);
            return true;
        }
    }

    interface b {
        void a();

        void b(int i10);
    }

    private static class c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<b> f25037a;

        /* renamed from: b  reason: collision with root package name */
        int f25038b;

        /* renamed from: c  reason: collision with root package name */
        boolean f25039c;

        c(int i10, b bVar) {
            this.f25037a = new WeakReference<>(bVar);
            this.f25038b = i10;
        }

        /* access modifiers changed from: package-private */
        public boolean a(@Nullable b bVar) {
            return bVar != null && this.f25037a.get() == bVar;
        }
    }

    private d() {
    }

    private boolean a(@NonNull c cVar, int i10) {
        b bVar = cVar.f25037a.get();
        if (bVar == null) {
            return false;
        }
        this.f25033b.removeCallbacksAndMessages(cVar);
        bVar.b(i10);
        return true;
    }

    static d c() {
        if (f25031h == null) {
            f25031h = new d();
        }
        return f25031h;
    }

    private boolean g(b bVar) {
        c cVar = this.f25034c;
        return cVar != null && cVar.a(bVar);
    }

    private boolean h(b bVar) {
        c cVar = this.f25035d;
        return cVar != null && cVar.a(bVar);
    }

    private void m(@NonNull c cVar) {
        int i10 = cVar.f25038b;
        if (i10 != -2) {
            if (i10 <= 0) {
                i10 = i10 == -1 ? 1500 : f25030g;
            }
            this.f25033b.removeCallbacksAndMessages(cVar);
            Handler handler = this.f25033b;
            handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), (long) i10);
        }
    }

    private void o() {
        c cVar = this.f25035d;
        if (cVar != null) {
            this.f25034c = cVar;
            this.f25035d = null;
            b bVar = cVar.f25037a.get();
            if (bVar != null) {
                bVar.a();
            } else {
                this.f25034c = null;
            }
        }
    }

    public void b(b bVar, int i10) {
        c cVar;
        synchronized (this.f25032a) {
            if (g(bVar)) {
                cVar = this.f25034c;
            } else if (h(bVar)) {
                cVar = this.f25035d;
            }
            a(cVar, i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull c cVar) {
        synchronized (this.f25032a) {
            if (this.f25034c == cVar || this.f25035d == cVar) {
                a(cVar, 2);
            }
        }
    }

    public boolean e(b bVar) {
        boolean g10;
        synchronized (this.f25032a) {
            g10 = g(bVar);
        }
        return g10;
    }

    public boolean f(b bVar) {
        boolean z10;
        synchronized (this.f25032a) {
            if (!g(bVar)) {
                if (!h(bVar)) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public void i(b bVar) {
        synchronized (this.f25032a) {
            if (g(bVar)) {
                this.f25034c = null;
                if (this.f25035d != null) {
                    o();
                }
            }
        }
    }

    public void j(b bVar) {
        synchronized (this.f25032a) {
            if (g(bVar)) {
                m(this.f25034c);
            }
        }
    }

    public void k(b bVar) {
        synchronized (this.f25032a) {
            if (g(bVar)) {
                c cVar = this.f25034c;
                if (!cVar.f25039c) {
                    cVar.f25039c = true;
                    this.f25033b.removeCallbacksAndMessages(cVar);
                }
            }
        }
    }

    public void l(b bVar) {
        synchronized (this.f25032a) {
            if (g(bVar)) {
                c cVar = this.f25034c;
                if (cVar.f25039c) {
                    cVar.f25039c = false;
                    m(cVar);
                }
            }
        }
    }

    public void n(int i10, b bVar) {
        synchronized (this.f25032a) {
            if (g(bVar)) {
                c cVar = this.f25034c;
                cVar.f25038b = i10;
                this.f25033b.removeCallbacksAndMessages(cVar);
                m(this.f25034c);
                return;
            }
            if (h(bVar)) {
                this.f25035d.f25038b = i10;
            } else {
                this.f25035d = new c(i10, bVar);
            }
            c cVar2 = this.f25034c;
            if (cVar2 == null || !a(cVar2, 4)) {
                this.f25034c = null;
                o();
            }
        }
    }
}
