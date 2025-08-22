package com.scwang.smart.refresh.header.material;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.ImageView;
import androidx.annotation.ColorInt;

@SuppressLint({"ViewConstructor", "AppCompatCustomView"})
public class CircleImageView extends ImageView {

    /* renamed from: b  reason: collision with root package name */
    protected static final int f27833b = 503316480;

    /* renamed from: c  reason: collision with root package name */
    protected static final int f27834c = 1023410176;

    /* renamed from: d  reason: collision with root package name */
    protected static final float f27835d = 0.0f;

    /* renamed from: e  reason: collision with root package name */
    protected static final float f27836e = 1.75f;

    /* renamed from: f  reason: collision with root package name */
    protected static final float f27837f = 3.5f;

    /* renamed from: g  reason: collision with root package name */
    protected static final int f27838g = 4;

    /* renamed from: a  reason: collision with root package name */
    int f27839a;

    private class a extends OvalShape {

        /* renamed from: a  reason: collision with root package name */
        private RadialGradient f27840a;

        /* renamed from: b  reason: collision with root package name */
        private Paint f27841b = new Paint();

        a(int i10) {
            CircleImageView.this.f27839a = i10;
            a((int) super.rect().width());
        }

        private void a(int i10) {
            float f10 = ((float) i10) / 2.0f;
            RadialGradient radialGradient = new RadialGradient(f10, f10, (float) CircleImageView.this.f27839a, new int[]{CircleImageView.f27834c, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f27840a = radialGradient;
            this.f27841b.setShader(radialGradient);
        }

        public void draw(Canvas canvas, Paint paint) {
            CircleImageView circleImageView = CircleImageView.this;
            float width = ((float) circleImageView.getWidth()) / 2.0f;
            float height = ((float) circleImageView.getHeight()) / 2.0f;
            canvas.drawCircle(width, height, width, this.f27841b);
            canvas.drawCircle(width, height, width - ((float) CircleImageView.this.f27839a), paint);
        }

        /* access modifiers changed from: protected */
        public void onResize(float f10, float f11) {
            super.onResize(f10, f11);
            a((int) f10);
        }
    }

    public CircleImageView(Context context, int i10) {
        super(context);
        float f10 = getResources().getDisplayMetrics().density;
        this.f27839a = (int) (f27837f * f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        setElevation(f10 * 4.0f);
        shapeDrawable.getPaint().setColor(i10);
        setBackground(shapeDrawable);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    public void setBackgroundColor(@ColorInt int i10) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i10);
        }
    }
}
