package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;

class a extends ImageView {

    /* renamed from: c  reason: collision with root package name */
    private static final int f14414c = 503316480;

    /* renamed from: d  reason: collision with root package name */
    private static final int f14415d = 1023410176;

    /* renamed from: e  reason: collision with root package name */
    private static final float f14416e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    private static final float f14417f = 1.75f;

    /* renamed from: g  reason: collision with root package name */
    private static final float f14418g = 3.5f;

    /* renamed from: h  reason: collision with root package name */
    private static final int f14419h = 4;

    /* renamed from: a  reason: collision with root package name */
    private Animation.AnimationListener f14420a;

    /* renamed from: b  reason: collision with root package name */
    int f14421b;

    /* renamed from: androidx.swiperefreshlayout.widget.a$a  reason: collision with other inner class name */
    private class C0139a extends OvalShape {

        /* renamed from: a  reason: collision with root package name */
        private RadialGradient f14422a;

        /* renamed from: b  reason: collision with root package name */
        private Paint f14423b = new Paint();

        C0139a(int i10) {
            a.this.f14421b = i10;
            a((int) rect().width());
        }

        private void a(int i10) {
            float f10 = (float) (i10 / 2);
            RadialGradient radialGradient = new RadialGradient(f10, f10, (float) a.this.f14421b, new int[]{a.f14415d, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f14422a = radialGradient;
            this.f14423b.setShader(radialGradient);
        }

        public void draw(Canvas canvas, Paint paint) {
            int width = a.this.getWidth() / 2;
            float f10 = (float) width;
            float height = (float) (a.this.getHeight() / 2);
            canvas.drawCircle(f10, height, f10, this.f14423b);
            canvas.drawCircle(f10, height, (float) (width - a.this.f14421b), paint);
        }

        /* access modifiers changed from: protected */
        public void onResize(float f10, float f11) {
            super.onResize(f10, f11);
            a((int) f10);
        }
    }

    a(Context context, int i10) {
        super(context);
        ShapeDrawable shapeDrawable;
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i11 = (int) (f14417f * f10);
        int i12 = (int) (0.0f * f10);
        this.f14421b = (int) (f14418g * f10);
        if (a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            ViewCompat.N1(this, f10 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C0139a(this.f14421b));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer((float) this.f14421b, (float) i12, (float) i11, f14414c);
            int i13 = this.f14421b;
            setPadding(i13, i13, i13, i13);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(i10);
        ViewCompat.I1(this, shapeDrawable);
    }

    private boolean a() {
        return true;
    }

    public void b(Animation.AnimationListener animationListener) {
        this.f14420a = animationListener;
    }

    public void c(int i10) {
        setBackgroundColor(ContextCompat.getColor(getContext(), i10));
    }

    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f14420a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f14420a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!a()) {
            setMeasuredDimension(getMeasuredWidth() + (this.f14421b * 2), getMeasuredHeight() + (this.f14421b * 2));
        }
    }

    public void setBackgroundColor(int i10) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i10);
        }
    }
}
