package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.k;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.i;
import com.bumptech.glide.request.h;
import com.bumptech.glide.request.transition.f;
import com.bumptech.glide.util.m;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

class g {

    /* renamed from: a  reason: collision with root package name */
    private final GifDecoder f19477a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f19478b;

    /* renamed from: c  reason: collision with root package name */
    private final List<b> f19479c;

    /* renamed from: d  reason: collision with root package name */
    final l f19480d;

    /* renamed from: e  reason: collision with root package name */
    private final e f19481e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f19482f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f19483g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f19484h;

    /* renamed from: i  reason: collision with root package name */
    private k<Bitmap> f19485i;

    /* renamed from: j  reason: collision with root package name */
    private a f19486j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f19487k;

    /* renamed from: l  reason: collision with root package name */
    private a f19488l;

    /* renamed from: m  reason: collision with root package name */
    private Bitmap f19489m;

    /* renamed from: n  reason: collision with root package name */
    private i<Bitmap> f19490n;

    /* renamed from: o  reason: collision with root package name */
    private a f19491o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private d f19492p;

    /* renamed from: q  reason: collision with root package name */
    private int f19493q;

    /* renamed from: r  reason: collision with root package name */
    private int f19494r;

    /* renamed from: s  reason: collision with root package name */
    private int f19495s;

    @VisibleForTesting
    static class a extends com.bumptech.glide.request.target.e<Bitmap> {

        /* renamed from: d  reason: collision with root package name */
        private final Handler f19496d;

        /* renamed from: e  reason: collision with root package name */
        final int f19497e;

        /* renamed from: f  reason: collision with root package name */
        private final long f19498f;

        /* renamed from: g  reason: collision with root package name */
        private Bitmap f19499g;

        a(Handler handler, int i10, long j10) {
            this.f19496d = handler;
            this.f19497e = i10;
            this.f19498f = j10;
        }

        /* access modifiers changed from: package-private */
        public Bitmap b() {
            return this.f19499g;
        }

        /* renamed from: c */
        public void k(@NonNull Bitmap bitmap, @Nullable f<? super Bitmap> fVar) {
            this.f19499g = bitmap;
            this.f19496d.sendMessageAtTime(this.f19496d.obtainMessage(1, this), this.f19498f);
        }

        public void j(@Nullable Drawable drawable) {
            this.f19499g = null;
        }
    }

    public interface b {
        void a();
    }

    private class c implements Handler.Callback {

        /* renamed from: b  reason: collision with root package name */
        static final int f19500b = 1;

        /* renamed from: c  reason: collision with root package name */
        static final int f19501c = 2;

        c() {
        }

        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.o((a) message.obj);
                return true;
            } else if (i10 != 2) {
                return false;
            } else {
                g.this.f19480d.z((a) message.obj);
                return false;
            }
        }
    }

    @VisibleForTesting
    interface d {
        void a();
    }

    g(com.bumptech.glide.c cVar, GifDecoder gifDecoder, int i10, int i11, i<Bitmap> iVar, Bitmap bitmap) {
        this(cVar.h(), com.bumptech.glide.c.E(cVar.j()), gifDecoder, (Handler) null, k(com.bumptech.glide.c.E(cVar.j()), i10, i11), iVar, bitmap);
    }

    g(e eVar, l lVar, GifDecoder gifDecoder, Handler handler, k<Bitmap> kVar, i<Bitmap> iVar, Bitmap bitmap) {
        this.f19479c = new ArrayList();
        this.f19480d = lVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f19481e = eVar;
        this.f19478b = handler;
        this.f19485i = kVar;
        this.f19477a = gifDecoder;
        q(iVar, bitmap);
    }

    private static com.bumptech.glide.load.c g() {
        return new com.bumptech.glide.signature.e(Double.valueOf(Math.random()));
    }

    private static k<Bitmap> k(l lVar, int i10, int i11) {
        return lVar.u().a(((h) ((h) h.d1(com.bumptech.glide.load.engine.h.f18948b).W0(true)).M0(true)).A0(i10, i11));
    }

    private void n() {
        if (this.f19482f && !this.f19483g) {
            if (this.f19484h) {
                m.a(this.f19491o == null, "Pending target must be null when starting from the first frame");
                this.f19477a.j();
                this.f19484h = false;
            }
            a aVar = this.f19491o;
            if (aVar != null) {
                this.f19491o = null;
                o(aVar);
                return;
            }
            this.f19483g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + ((long) this.f19477a.i());
            this.f19477a.b();
            this.f19488l = new a(this.f19478b, this.f19477a.l(), uptimeMillis);
            this.f19485i.a(h.x1(g())).o(this.f19477a).r1(this.f19488l);
        }
    }

    private void p() {
        Bitmap bitmap = this.f19489m;
        if (bitmap != null) {
            this.f19481e.d(bitmap);
            this.f19489m = null;
        }
    }

    private void t() {
        if (!this.f19482f) {
            this.f19482f = true;
            this.f19487k = false;
            n();
        }
    }

    private void u() {
        this.f19482f = false;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.f19479c.clear();
        p();
        u();
        a aVar = this.f19486j;
        if (aVar != null) {
            this.f19480d.z(aVar);
            this.f19486j = null;
        }
        a aVar2 = this.f19488l;
        if (aVar2 != null) {
            this.f19480d.z(aVar2);
            this.f19488l = null;
        }
        a aVar3 = this.f19491o;
        if (aVar3 != null) {
            this.f19480d.z(aVar3);
            this.f19491o = null;
        }
        this.f19477a.clear();
        this.f19487k = true;
    }

    /* access modifiers changed from: package-private */
    public ByteBuffer b() {
        return this.f19477a.getData().asReadOnlyBuffer();
    }

    /* access modifiers changed from: package-private */
    public Bitmap c() {
        a aVar = this.f19486j;
        return aVar != null ? aVar.b() : this.f19489m;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        a aVar = this.f19486j;
        if (aVar != null) {
            return aVar.f19497e;
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public Bitmap e() {
        return this.f19489m;
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f19477a.c();
    }

    /* access modifiers changed from: package-private */
    public i<Bitmap> h() {
        return this.f19490n;
    }

    /* access modifiers changed from: package-private */
    public int i() {
        return this.f19495s;
    }

    /* access modifiers changed from: package-private */
    public int j() {
        return this.f19477a.f();
    }

    /* access modifiers changed from: package-private */
    public int l() {
        return this.f19477a.o() + this.f19493q;
    }

    /* access modifiers changed from: package-private */
    public int m() {
        return this.f19494r;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void o(a aVar) {
        d dVar = this.f19492p;
        if (dVar != null) {
            dVar.a();
        }
        this.f19483g = false;
        if (this.f19487k) {
            this.f19478b.obtainMessage(2, aVar).sendToTarget();
        } else if (this.f19482f) {
            if (aVar.b() != null) {
                p();
                a aVar2 = this.f19486j;
                this.f19486j = aVar;
                for (int size = this.f19479c.size() - 1; size >= 0; size--) {
                    this.f19479c.get(size).a();
                }
                if (aVar2 != null) {
                    this.f19478b.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            n();
        } else if (this.f19484h) {
            this.f19478b.obtainMessage(2, aVar).sendToTarget();
        } else {
            this.f19491o = aVar;
        }
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Object, com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void q(com.bumptech.glide.load.i<android.graphics.Bitmap> r3, android.graphics.Bitmap r4) {
        /*
            r2 = this;
            java.lang.Object r0 = com.bumptech.glide.util.m.d(r3)
            com.bumptech.glide.load.i r0 = (com.bumptech.glide.load.i) r0
            r2.f19490n = r0
            java.lang.Object r0 = com.bumptech.glide.util.m.d(r4)
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r2.f19489m = r0
            com.bumptech.glide.k<android.graphics.Bitmap> r0 = r2.f19485i
            com.bumptech.glide.request.h r1 = new com.bumptech.glide.request.h
            r1.<init>()
            com.bumptech.glide.request.a r3 = r1.P0(r3)
            com.bumptech.glide.k r3 = r0.a(r3)
            r2.f19485i = r3
            int r3 = com.bumptech.glide.util.n.h(r4)
            r2.f19493q = r3
            int r3 = r4.getWidth()
            r2.f19494r = r3
            int r3 = r4.getHeight()
            r2.f19495s = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.gif.g.q(com.bumptech.glide.load.i, android.graphics.Bitmap):void");
    }

    /* access modifiers changed from: package-private */
    public void r() {
        m.a(!this.f19482f, "Can't restart a running animation");
        this.f19484h = true;
        a aVar = this.f19491o;
        if (aVar != null) {
            this.f19480d.z(aVar);
            this.f19491o = null;
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void s(@Nullable d dVar) {
        this.f19492p = dVar;
    }

    /* access modifiers changed from: package-private */
    public void v(b bVar) {
        if (this.f19487k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        } else if (!this.f19479c.contains(bVar)) {
            boolean isEmpty = this.f19479c.isEmpty();
            this.f19479c.add(bVar);
            if (isEmpty) {
                t();
            }
        } else {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
    }

    /* access modifiers changed from: package-private */
    public void w(b bVar) {
        this.f19479c.remove(bVar);
        if (this.f19479c.isEmpty()) {
            u();
        }
    }
}
