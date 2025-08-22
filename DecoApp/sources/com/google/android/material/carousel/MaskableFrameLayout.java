package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.android.material.shape.n;
import com.google.android.material.shape.o;
import com.google.android.material.shape.r;
import w2.a;

public class MaskableFrameLayout extends FrameLayout implements e, r {

    /* renamed from: a  reason: collision with root package name */
    private float f23102a;

    /* renamed from: b  reason: collision with root package name */
    private final RectF f23103b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private j f23104c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private n f23105d;

    /* renamed from: e  reason: collision with root package name */
    private final b f23106e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Boolean f23107f;

    private static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        boolean f23108a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        n f23109b;

        /* renamed from: c  reason: collision with root package name */
        RectF f23110c;

        /* renamed from: d  reason: collision with root package name */
        final Path f23111d;

        private b() {
            this.f23108a = false;
            this.f23110c = new RectF();
            this.f23111d = new Path();
        }

        private void h() {
            if (!this.f23110c.isEmpty() && this.f23109b != null) {
                o.k().d(this.f23109b, 1.0f, this.f23110c, this.f23111d);
            }
        }

        /* access modifiers changed from: package-private */
        public abstract void a(View view);

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f23108a;
        }

        /* access modifiers changed from: package-private */
        public void c(Canvas canvas, a.C0322a aVar) {
            if (!g() || this.f23111d.isEmpty()) {
                aVar.a(canvas);
                return;
            }
            canvas.save();
            canvas.clipPath(this.f23111d);
            aVar.a(canvas);
            canvas.restore();
        }

        /* access modifiers changed from: package-private */
        public void d(View view, RectF rectF) {
            this.f23110c = rectF;
            h();
            a(view);
        }

        /* access modifiers changed from: package-private */
        public void e(View view, @NonNull n nVar) {
            this.f23109b = nVar;
            h();
            a(view);
        }

        /* access modifiers changed from: package-private */
        public void f(View view, boolean z10) {
            if (z10 != this.f23108a) {
                this.f23108a = z10;
                a(view);
            }
        }

        /* access modifiers changed from: package-private */
        public abstract boolean g();
    }

    private static class c extends b {
        private c() {
            super();
        }

        /* access modifiers changed from: package-private */
        public void a(View view) {
            if (this.f23109b != null && !this.f23110c.isEmpty() && g()) {
                view.invalidate();
            }
        }

        /* access modifiers changed from: package-private */
        public boolean g() {
            return true;
        }
    }

    @RequiresApi(22)
    private static class d extends b {

        /* renamed from: e  reason: collision with root package name */
        private boolean f23112e = false;

        class a extends ViewOutlineProvider {
            a() {
            }

            public void getOutline(View view, Outline outline) {
                d dVar = d.this;
                if (dVar.f23109b != null && !dVar.f23110c.isEmpty()) {
                    d dVar2 = d.this;
                    RectF rectF = dVar2.f23110c;
                    outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, dVar2.j(dVar2.f23109b, rectF));
                }
            }
        }

        d(View view) {
            super();
            k(view);
        }

        /* access modifiers changed from: private */
        public float j(@NonNull n nVar, @NonNull RectF rectF) {
            return nVar.t().a(rectF);
        }

        @DoNotInline
        private void k(View view) {
            view.setOutlineProvider(new a());
        }

        private void l() {
            n nVar;
            if (!this.f23110c.isEmpty() && (nVar = this.f23109b) != null) {
                this.f23112e = nVar.u(this.f23110c);
            }
        }

        /* access modifiers changed from: package-private */
        public void a(View view) {
            l();
            view.setClipToOutline(!g());
            if (g()) {
                view.invalidate();
            } else {
                view.invalidateOutline();
            }
        }

        public boolean g() {
            return !this.f23112e || this.f23108a;
        }
    }

    @RequiresApi(33)
    private static class e extends b {

        class a extends ViewOutlineProvider {
            a() {
            }

            public void getOutline(View view, Outline outline) {
                if (!e.this.f23111d.isEmpty()) {
                    outline.setPath(e.this.f23111d);
                }
            }
        }

        e(View view) {
            super();
            i(view);
        }

        @DoNotInline
        private void i(View view) {
            view.setOutlineProvider(new a());
        }

        /* access modifiers changed from: package-private */
        public void a(View view) {
            view.setClipToOutline(!g());
            if (g()) {
                view.invalidate();
            } else {
                view.invalidateOutline();
            }
        }

        public boolean g() {
            return this.f23108a;
        }
    }

    public MaskableFrameLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public MaskableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskableFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f23102a = 0.0f;
        this.f23103b = new RectF();
        this.f23106e = c();
        this.f23107f = null;
        setShapeAppearanceModel(n.f(context, attributeSet, i10, 0, 0).m());
    }

    private b c() {
        return Build.VERSION.SDK_INT >= 33 ? new e(this) : new d(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ com.google.android.material.shape.d e(com.google.android.material.shape.d dVar) {
        return dVar instanceof com.google.android.material.shape.a ? com.google.android.material.shape.c.b((com.google.android.material.shape.a) dVar) : dVar;
    }

    private void f() {
        if (getWidth() != 0) {
            float b10 = com.google.android.material.animation.b.b(0.0f, ((float) getWidth()) / 2.0f, 0.0f, 1.0f, this.f23102a);
            this.f23103b.set(b10, 0.0f, ((float) getWidth()) - b10, (float) getHeight());
            this.f23106e.d(this, this.f23103b);
            j jVar = this.f23104c;
            if (jVar != null) {
                jVar.a(this.f23103b);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        this.f23106e.c(canvas, new f(this));
    }

    @NonNull
    public RectF getMaskRectF() {
        return this.f23103b;
    }

    public float getMaskXPercentage() {
        return this.f23102a;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return this.f23105d;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.f23107f;
        if (bool != null) {
            this.f23106e.f(this, bool.booleanValue());
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        this.f23107f = Boolean.valueOf(this.f23106e.b());
        this.f23106e.f(this, true);
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        f();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f23103b.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.f23103b.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setForceCompatClipping(boolean z10) {
        this.f23106e.f(this, z10);
    }

    public void setMaskXPercentage(float f10) {
        float d10 = x.a.d(f10, 0.0f, 1.0f);
        if (this.f23102a != d10) {
            this.f23102a = d10;
            f();
        }
    }

    public void setOnMaskChangedListener(@Nullable j jVar) {
        this.f23104c = jVar;
    }

    public void setShapeAppearanceModel(@NonNull n nVar) {
        n y10 = nVar.y(new g());
        this.f23105d = y10;
        this.f23106e.e(this, y10);
    }
}
