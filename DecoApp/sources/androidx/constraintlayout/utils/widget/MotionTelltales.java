package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.e;

public class MotionTelltales extends MockView {

    /* renamed from: s  reason: collision with root package name */
    private static final String f7515s = "MotionTelltales";

    /* renamed from: l  reason: collision with root package name */
    private Paint f7516l = new Paint();

    /* renamed from: m  reason: collision with root package name */
    MotionLayout f7517m;

    /* renamed from: n  reason: collision with root package name */
    float[] f7518n = new float[2];

    /* renamed from: o  reason: collision with root package name */
    Matrix f7519o = new Matrix();

    /* renamed from: p  reason: collision with root package name */
    int f7520p = 0;

    /* renamed from: q  reason: collision with root package name */
    int f7521q = -65281;

    /* renamed from: r  reason: collision with root package name */
    float f7522r = 0.25f;

    public MotionTelltales(Context context) {
        super(context);
        a(context, (AttributeSet) null);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.MotionTelltales);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.MotionTelltales_telltales_tailColor) {
                    this.f7521q = obtainStyledAttributes.getColor(index, this.f7521q);
                } else if (index == e.m.MotionTelltales_telltales_velocityMode) {
                    this.f7520p = obtainStyledAttributes.getInt(index, this.f7520p);
                } else if (index == e.m.MotionTelltales_telltales_tailScale) {
                    this.f7522r = obtainStyledAttributes.getFloat(index, this.f7522r);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f7516l.setColor(this.f7521q);
        this.f7516l.setStrokeWidth(5.0f);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.f7519o);
        if (this.f7517m == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.f7517m = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i10 = 0; i10 < 5; i10++) {
            float f10 = fArr[i10];
            for (int i11 = 0; i11 < 5; i11++) {
                float f11 = fArr[i11];
                this.f7517m.G0(this, f11, f10, this.f7518n, this.f7520p);
                this.f7519o.mapVectors(this.f7518n);
                float f12 = ((float) width) * f11;
                float f13 = ((float) height) * f10;
                float[] fArr2 = this.f7518n;
                float f14 = fArr2[0];
                float f15 = this.f7522r;
                float f16 = f13 - (fArr2[1] * f15);
                this.f7519o.mapVectors(fArr2);
                canvas.drawLine(f12, f13, f12 - (f14 * f15), f16, this.f7516l);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f7466f = charSequence.toString();
        requestLayout();
    }
}
