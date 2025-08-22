package com.google.android.material.textfield;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;

class h extends MaterialShapeDrawable {
    @NonNull
    b E;

    private static final class b extends MaterialShapeDrawable.c {
        /* access modifiers changed from: private */
        @NonNull

        /* renamed from: w  reason: collision with root package name */
        public final RectF f25187w;

        private b(@NonNull n nVar, @NonNull RectF rectF) {
            super(nVar, (z2.a) null);
            this.f25187w = rectF;
        }

        private b(@NonNull b bVar) {
            super(bVar);
            this.f25187w = bVar.f25187w;
        }

        @NonNull
        public Drawable newDrawable() {
            h P0 = h.R0(this);
            P0.invalidateSelf();
            return P0;
        }
    }

    private static class c extends h {
        private Paint F;
        private int G;

        c(@NonNull b bVar) {
            super(bVar);
        }

        private Paint W0() {
            if (this.F == null) {
                Paint paint = new Paint(1);
                this.F = paint;
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                this.F.setColor(-1);
                this.F.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            return this.F;
        }

        private void X0(@NonNull Canvas canvas) {
            if (!a1(getCallback())) {
                canvas.restoreToCount(this.G);
            }
        }

        private void Y0(@NonNull Canvas canvas) {
            Drawable.Callback callback = getCallback();
            if (a1(callback)) {
                View view = (View) callback;
                if (view.getLayerType() != 2) {
                    view.setLayerType(2, (Paint) null);
                    return;
                }
                return;
            }
            Z0(canvas);
        }

        private void Z0(@NonNull Canvas canvas) {
            this.G = canvas.saveLayer(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight(), (Paint) null);
        }

        private boolean a1(Drawable.Callback callback) {
            return callback instanceof View;
        }

        public void draw(@NonNull Canvas canvas) {
            Y0(canvas);
            super.draw(canvas);
            X0(canvas);
        }

        /* access modifiers changed from: protected */
        public void s(@NonNull Canvas canvas) {
            super.s(canvas);
            canvas.drawRect(this.E.f25187w, W0());
        }
    }

    @TargetApi(18)
    private static class d extends h {
        d(@NonNull b bVar) {
            super(bVar);
        }

        /* access modifiers changed from: protected */
        public void s(@NonNull Canvas canvas) {
            if (this.E.f25187w.isEmpty()) {
                super.s(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                boolean unused = canvas.clipOutRect(this.E.f25187w);
            } else {
                canvas.clipRect(this.E.f25187w, Region.Op.DIFFERENCE);
            }
            super.s(canvas);
            canvas.restore();
        }
    }

    private h(@NonNull b bVar) {
        super((MaterialShapeDrawable.c) bVar);
        this.E = bVar;
    }

    static h Q0(@Nullable n nVar) {
        if (nVar == null) {
            nVar = new n();
        }
        return R0(new b(nVar, new RectF()));
    }

    /* access modifiers changed from: private */
    public static h R0(@NonNull b bVar) {
        return new d(bVar);
    }

    /* access modifiers changed from: package-private */
    public boolean S0() {
        return !this.E.f25187w.isEmpty();
    }

    /* access modifiers changed from: package-private */
    public void T0() {
        U0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* access modifiers changed from: package-private */
    public void U0(float f10, float f11, float f12, float f13) {
        if (f10 != this.E.f25187w.left || f11 != this.E.f25187w.top || f12 != this.E.f25187w.right || f13 != this.E.f25187w.bottom) {
            this.E.f25187w.set(f10, f11, f12, f13);
            invalidateSelf();
        }
    }

    /* access modifiers changed from: package-private */
    public void V0(@NonNull RectF rectF) {
        U0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @NonNull
    public Drawable mutate() {
        this.E = new b(this.E);
        return this;
    }
}
