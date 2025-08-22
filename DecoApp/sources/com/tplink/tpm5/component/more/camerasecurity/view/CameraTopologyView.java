package com.tplink.tpm5.component.more.camerasecurity.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import e.a;
import ik.b;

public class CameraTopologyView extends View {

    /* renamed from: l  reason: collision with root package name */
    private static final int f61574l = Color.parseColor("#FF1FE066");

    /* renamed from: m  reason: collision with root package name */
    private static final int f61575m = Color.parseColor("#CFEFFF");

    /* renamed from: n  reason: collision with root package name */
    private static final int f61576n = Color.parseColor("#0053DEFF");

    /* renamed from: o  reason: collision with root package name */
    private static final int f61577o = Color.parseColor("#FFD8DBDF");

    /* renamed from: a  reason: collision with root package name */
    private boolean f61578a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f61579b;

    /* renamed from: c  reason: collision with root package name */
    private final Paint f61580c;

    /* renamed from: d  reason: collision with root package name */
    private int f61581d;

    /* renamed from: e  reason: collision with root package name */
    private int f61582e;

    /* renamed from: f  reason: collision with root package name */
    private float f61583f;

    /* renamed from: g  reason: collision with root package name */
    private final Drawable f61584g;

    /* renamed from: h  reason: collision with root package name */
    private final Drawable f61585h;

    /* renamed from: i  reason: collision with root package name */
    private final Drawable f61586i;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f61587j;

    /* renamed from: k  reason: collision with root package name */
    private int f61588k;

    public CameraTopologyView(Context context) {
        this(context, (AttributeSet) null);
    }

    public CameraTopologyView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CameraTopologyView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f61579b = new Paint();
        this.f61580c = new Paint();
        this.f61581d = 300;
        this.f61582e = 60;
        this.f61583f = 0.0f;
        this.f61584g = a.b(getContext(), R.drawable.svg_camera);
        this.f61585h = a.b(getContext(), R.drawable.svg_wall);
        this.f61586i = b.e(getContext(), R.mipmap.ic_network);
        this.f61588k = com.tplink.libtputility.platform.a.b(getContext(), 50.0f);
        d();
    }

    private void a(Canvas canvas, Drawable drawable, int i10) {
        drawable.setBounds(i10, com.tplink.libtputility.platform.a.b(getContext(), 10.0f) * -1, ((drawable.getIntrinsicWidth() * this.f61588k) / drawable.getIntrinsicHeight()) + i10, this.f61588k);
        drawable.draw(canvas);
    }

    private void b(Canvas canvas, Drawable drawable, int i10) {
        drawable.setBounds(i10, 0, drawable.getIntrinsicWidth() + i10, drawable.getIntrinsicHeight());
        drawable.draw(canvas);
    }

    private void c(Canvas canvas, float f10, float f11, float f12, float f13) {
        float f14 = f11;
        float f15 = f13;
        this.f61579b.setColor(f61575m);
        canvas.drawLine(f10, f12, f11, f13, this.f61579b);
        float f16 = this.f61583f;
        if (f16 <= 1.0f) {
            float f17 = f14 - f10;
            float f18 = f10 + (f17 * f16);
            float f19 = f15 - f12;
            float f20 = f12 + (f16 * f19);
            float f21 = (f17 * 0.6f) + f18;
            float f22 = (f19 * 0.6f) + f20;
            float f23 = f18;
            float f24 = f20;
            float max = f10 > f14 ? Math.max(f21, f14) : Math.min(f21, f14);
            float max2 = f12 > f15 ? Math.max(f22, f15) : Math.min(f22, f15);
            this.f61580c.setShader(new LinearGradient(f23, f24, max, max2, new int[]{f61574l, f61576n}, (float[]) null, Shader.TileMode.MIRROR));
            canvas.drawLine(f23, f24, max, max2, this.f61580c);
        }
    }

    private void d() {
        this.f61579b.setStrokeWidth(8.0f);
        this.f61580c.setStrokeWidth(5.0f);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Drawable drawable = this.f61584g;
        if (drawable != null) {
            c(canvas, ((float) drawable.getIntrinsicWidth()) / 2.0f, ((float) getWidth()) / 2.0f, ((float) getHeight()) / 2.0f, ((float) getHeight()) / 2.0f);
            b(canvas, this.f61584g, 0);
            if (this.f61578a) {
                c(canvas, ((float) getWidth()) / 2.0f, ((float) getWidth()) - (((float) this.f61584g.getIntrinsicWidth()) / 2.0f), ((float) getHeight()) / 2.0f, ((float) getHeight()) / 2.0f);
                b(canvas, this.f61584g, 0);
            } else {
                this.f61579b.setColor(f61577o);
                if (this.f61585h != null) {
                    int width = ((getWidth() * 3) / 4) - (this.f61585h.getIntrinsicWidth() / 2);
                    canvas.drawLine(((float) getWidth()) / 2.0f, ((float) getHeight()) / 2.0f, ((float) width) + (((float) this.f61585h.getIntrinsicWidth()) / 2.0f), ((float) getHeight()) / 2.0f, this.f61579b);
                    b(canvas, this.f61585h, width);
                } else {
                    return;
                }
            }
            Drawable drawable2 = this.f61587j;
            if (drawable2 != null) {
                a(canvas, drawable2, (getWidth() / 2) - (((this.f61587j.getIntrinsicWidth() * this.f61588k) / this.f61587j.getIntrinsicHeight()) / 2));
                b(canvas, this.f61586i, getWidth() - this.f61586i.getIntrinsicWidth());
                float f10 = this.f61583f + 0.01f;
                this.f61583f = f10;
                if (f10 > 1.05f) {
                    this.f61583f = 0.0f;
                }
                postInvalidate();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            size = this.f61581d;
        } else if (mode == Integer.MIN_VALUE) {
            this.f61582e = size2;
            size = this.f61581d;
            setMeasuredDimension(size, size2);
        } else if (mode2 == Integer.MIN_VALUE) {
            this.f61581d = size;
        } else {
            return;
        }
        size2 = this.f61582e;
        setMeasuredDimension(size, size2);
    }

    public void setAccessInternetEnable(boolean z10) {
        this.f61578a = z10;
        invalidate();
    }

    public void setMeshDevice(GenericDevice genericDevice) {
        this.f61587j = genericDevice == null ? a.b(getContext(), OnboardingDeviceModel.X55.getDeviceLargeImageResource()) : a.b(getContext(), OnboardingDeviceModel.fromCloudModelOrDefault(genericDevice.getDeviceModel()).getDeviceLargeImageResource());
    }
}
