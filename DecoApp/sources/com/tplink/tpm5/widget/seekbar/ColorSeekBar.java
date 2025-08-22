package com.tplink.tpm5.widget.seekbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

public class ColorSeekBar extends View {

    /* renamed from: a  reason: collision with root package name */
    private final String f79907a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f79908b;

    /* renamed from: c  reason: collision with root package name */
    private final Path f79909c;

    /* renamed from: d  reason: collision with root package name */
    private float f79910d;

    /* renamed from: e  reason: collision with root package name */
    private float f79911e;

    /* renamed from: f  reason: collision with root package name */
    private float f79912f;

    /* renamed from: g  reason: collision with root package name */
    private float f79913g;

    /* renamed from: h  reason: collision with root package name */
    private RectF f79914h;

    /* renamed from: i  reason: collision with root package name */
    private float f79915i;

    /* renamed from: j  reason: collision with root package name */
    private float f79916j;

    /* renamed from: k  reason: collision with root package name */
    private float f79917k;

    /* renamed from: l  reason: collision with root package name */
    private float f79918l;

    /* renamed from: m  reason: collision with root package name */
    private float f79919m;

    /* renamed from: n  reason: collision with root package name */
    private String f79920n;

    /* renamed from: o  reason: collision with root package name */
    private a f79921o;

    /* renamed from: p  reason: collision with root package name */
    private int f79922p;

    /* renamed from: q  reason: collision with root package name */
    private int f79923q;

    /* renamed from: r  reason: collision with root package name */
    private String f79924r;

    /* renamed from: s  reason: collision with root package name */
    private int f79925s;

    /* renamed from: t  reason: collision with root package name */
    private int f79926t;

    /* renamed from: u  reason: collision with root package name */
    private final int[] f79927u;

    public interface a {
        void a(String str);

        void b(String str);
    }

    public ColorSeekBar(Context context) {
        this(context, (AttributeSet) null);
    }

    public ColorSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f79907a = "ColorSeekBar";
        this.f79908b = new Paint();
        this.f79909c = new Path();
        this.f79914h = new RectF();
        this.f79919m = 0.5f;
        this.f79920n = "FFFFFFFF";
        this.f79922p = 0;
        this.f79923q = -1;
        this.f79924r = "FFFFFF";
        this.f79925s = -1;
        this.f79926t = -1;
        this.f79927u = new int[]{0, -1};
        setLayerType(1, (Paint) null);
    }

    private void a(Canvas canvas) {
        LinearGradient linearGradient = new LinearGradient(this.f79910d, this.f79911e, this.f79915i, this.f79916j, this.f79927u, (float[]) null, Shader.TileMode.REPEAT);
        this.f79908b.setAntiAlias(true);
        this.f79908b.setStyle(Paint.Style.FILL);
        this.f79908b.setShader(linearGradient);
        canvas.drawPath(this.f79909c, this.f79908b);
    }

    private void b(Canvas canvas) {
        Paint paint = new Paint();
        float max = Math.max(this.f79917k, this.f79918l / 2.0f);
        this.f79917k = max;
        this.f79917k = Math.min(max, this.f79915i - (this.f79918l / 2.0f));
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f79925s);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        float f10 = this.f79917k;
        float f11 = this.f79918l;
        canvas.drawCircle(f10, f11 / 2.0f, f11 / 2.0f, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(this.f79926t);
        paint.setStrokeWidth(4.0f);
        float f12 = this.f79917k;
        float f13 = this.f79918l;
        canvas.drawCircle(f12, f13 / 2.0f, f13 / 2.0f, paint);
    }

    public String getCurrentColor() {
        return this.f79920n;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
        b(canvas);
        this.f79908b.reset();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11 * 2));
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        float f10 = (float) i11;
        this.f79918l = f10;
        float f11 = (float) i10;
        this.f79917k = this.f79919m * f11;
        this.f79910d = 0.0f;
        float f12 = 0.25f * f10;
        this.f79911e = f12;
        this.f79912f = f11;
        float f13 = f10 * 0.75f;
        this.f79913g = f13;
        this.f79915i = f11 - 0.0f;
        this.f79916j = f13 - f12;
        this.f79914h.set(0.0f, f12, f13, f13);
        this.f79909c.arcTo(this.f79914h, 90.0f, 180.0f);
        RectF rectF = this.f79914h;
        float f14 = this.f79912f;
        rectF.left = f14 - this.f79913g;
        rectF.right = f14;
        this.f79909c.arcTo(rectF, 270.0f, 180.0f);
        this.f79909c.close();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        float x10 = motionEvent.getX();
        this.f79917k = x10;
        float f10 = this.f79918l;
        float f11 = ((x10 - f10) / (this.f79915i - (f10 * 2.0f))) * 100.0f;
        this.f79919m = f11;
        if (f11 > 100.0f) {
            this.f79919m = 100.0f;
        }
        if (this.f79919m < 0.0f) {
            this.f79919m = 0.0f;
        }
        String hexString = Integer.toHexString(Math.round(((this.f79919m * 255.0f) * 1.0f) / 100.0f));
        if (hexString.length() < 2) {
            hexString = "0" + hexString;
        }
        this.f79920n = hexString + this.f79924r;
        this.f79925s = Color.parseColor("#" + this.f79920n);
        getParent().requestDisallowInterceptTouchEvent(true);
        int action = motionEvent.getAction();
        if (action == 0) {
            performClick();
            Log.i("ColorSeekBar", "onTouchEvent: x: " + this.f79917k + " max : " + motionEvent.getSize() + "  " + this.f79915i);
        } else if (action == 1) {
            a aVar2 = this.f79921o;
            if (aVar2 != null) {
                aVar2.b(this.f79920n);
            }
        } else if (action == 2 && (aVar = this.f79921o) != null) {
            aVar.a(this.f79920n);
        }
        invalidate();
        return true;
    }

    public void setColor(String str) {
        if (str.length() == 8) {
            String substring = str.substring(0, 2);
            String substring2 = str.substring(2);
            this.f79924r = substring2;
            this.f79922p = Color.parseColor("#00" + substring2);
            int parseColor = Color.parseColor("#FF" + substring2);
            this.f79923q = parseColor;
            this.f79925s = parseColor;
            int[] iArr = this.f79927u;
            iArr[0] = this.f79922p;
            iArr[1] = parseColor;
            this.f79919m = ((float) Integer.parseInt(substring, 16)) / 255.0f;
            if (getWidth() != 0) {
                this.f79917k = ((float) getWidth()) * this.f79919m;
            }
            this.f79920n = str;
            this.f79925s = Color.parseColor("#" + this.f79920n);
        }
        postInvalidate();
    }

    public void setOnStateChangeListener(a aVar) {
        this.f79921o = aVar;
    }
}
