package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.b;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.resource.gif.g;
import com.bumptech.glide.util.m;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class c extends Drawable implements g.b, Animatable, b {

    /* renamed from: l  reason: collision with root package name */
    public static final int f19460l = -1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f19461m = 0;

    /* renamed from: n  reason: collision with root package name */
    private static final int f19462n = 119;

    /* renamed from: a  reason: collision with root package name */
    private final a f19463a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f19464b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f19465c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f19466d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f19467e;

    /* renamed from: f  reason: collision with root package name */
    private int f19468f;

    /* renamed from: g  reason: collision with root package name */
    private int f19469g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f19470h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f19471i;

    /* renamed from: j  reason: collision with root package name */
    private Rect f19472j;

    /* renamed from: k  reason: collision with root package name */
    private List<b.a> f19473k;

    static final class a extends Drawable.ConstantState {
        @VisibleForTesting

        /* renamed from: a  reason: collision with root package name */
        final g f19474a;

        a(g gVar) {
            this.f19474a = gVar;
        }

        public int getChangingConfigurations() {
            return 0;
        }

        @NonNull
        public Drawable newDrawable() {
            return new c(this);
        }

        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    @Deprecated
    public c(Context context, GifDecoder gifDecoder, e eVar, i<Bitmap> iVar, int i10, int i11, Bitmap bitmap) {
        this(context, gifDecoder, iVar, i10, i11, bitmap);
    }

    public c(Context context, GifDecoder gifDecoder, i<Bitmap> iVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.c.e(context), gifDecoder, i10, i11, iVar, bitmap)));
    }

    c(a aVar) {
        this.f19467e = true;
        this.f19469g = -1;
        this.f19463a = (a) m.d(aVar);
    }

    @VisibleForTesting
    c(g gVar, Paint paint) {
        this(new a(gVar));
        this.f19471i = paint;
    }

    private Drawable.Callback e() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect g() {
        if (this.f19472j == null) {
            this.f19472j = new Rect();
        }
        return this.f19472j;
    }

    private Paint l() {
        if (this.f19471i == null) {
            this.f19471i = new Paint(2);
        }
        return this.f19471i;
    }

    private void o() {
        List<b.a> list = this.f19473k;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f19473k.get(i10).b(this);
            }
        }
    }

    private void q() {
        this.f19468f = 0;
    }

    private void v() {
        m.a(!this.f19466d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f19463a.f19474a.f() != 1) {
            if (!this.f19464b) {
                this.f19464b = true;
                this.f19463a.f19474a.v(this);
            } else {
                return;
            }
        }
        invalidateSelf();
    }

    private void w() {
        this.f19464b = false;
        this.f19463a.f19474a.w(this);
    }

    public void a() {
        if (e() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (j() == i() - 1) {
            this.f19468f++;
        }
        int i10 = this.f19469g;
        if (i10 != -1 && this.f19468f >= i10) {
            o();
            stop();
        }
    }

    public void b(@NonNull b.a aVar) {
        if (aVar != null) {
            if (this.f19473k == null) {
                this.f19473k = new ArrayList();
            }
            this.f19473k.add(aVar);
        }
    }

    public void c() {
        List<b.a> list = this.f19473k;
        if (list != null) {
            list.clear();
        }
    }

    public boolean d(@NonNull b.a aVar) {
        List<b.a> list = this.f19473k;
        if (list == null || aVar == null) {
            return false;
        }
        return list.remove(aVar);
    }

    public void draw(@NonNull Canvas canvas) {
        if (!this.f19466d) {
            if (this.f19470h) {
                Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), g());
                this.f19470h = false;
            }
            canvas.drawBitmap(this.f19463a.f19474a.c(), (Rect) null, g(), l());
        }
    }

    public ByteBuffer f() {
        return this.f19463a.f19474a.b();
    }

    public Drawable.ConstantState getConstantState() {
        return this.f19463a;
    }

    public int getIntrinsicHeight() {
        return this.f19463a.f19474a.i();
    }

    public int getIntrinsicWidth() {
        return this.f19463a.f19474a.m();
    }

    public int getOpacity() {
        return -2;
    }

    public Bitmap h() {
        return this.f19463a.f19474a.e();
    }

    public int i() {
        return this.f19463a.f19474a.f();
    }

    public boolean isRunning() {
        return this.f19464b;
    }

    public int j() {
        return this.f19463a.f19474a.d();
    }

    public i<Bitmap> k() {
        return this.f19463a.f19474a.h();
    }

    public int m() {
        return this.f19463a.f19474a.l();
    }

    /* access modifiers changed from: package-private */
    public boolean n() {
        return this.f19466d;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f19470h = true;
    }

    public void p() {
        this.f19466d = true;
        this.f19463a.f19474a.a();
    }

    public void r(i<Bitmap> iVar, Bitmap bitmap) {
        this.f19463a.f19474a.q(iVar, bitmap);
    }

    /* access modifiers changed from: package-private */
    public void s(boolean z10) {
        this.f19464b = z10;
    }

    public void setAlpha(int i10) {
        l().setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        l().setColorFilter(colorFilter);
    }

    public boolean setVisible(boolean z10, boolean z11) {
        m.a(!this.f19466d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f19467e = z10;
        if (!z10) {
            w();
        } else if (this.f19465c) {
            v();
        }
        return super.setVisible(z10, z11);
    }

    public void start() {
        this.f19465c = true;
        q();
        if (this.f19467e) {
            v();
        }
    }

    public void stop() {
        this.f19465c = false;
        w();
    }

    public void t(int i10) {
        int i11 = -1;
        if (i10 <= 0 && i10 != -1 && i10 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        } else if (i10 == 0) {
            int j10 = this.f19463a.f19474a.j();
            if (j10 != 0) {
                i11 = j10;
            }
            this.f19469g = i11;
        } else {
            this.f19469g = i10;
        }
    }

    public void u() {
        m.a(!this.f19464b, "You cannot restart a currently running animation.");
        this.f19463a.f19474a.r();
        start();
    }
}
