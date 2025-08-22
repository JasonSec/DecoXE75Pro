package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.motion.widget.c;
import androidx.constraintlayout.motion.widget.e;
import androidx.constraintlayout.widget.e;
import androidx.core.view.d0;
import d.a;

public class MotionLabel extends View implements e {
    static String V1 = "MotionLabel";

    /* renamed from: b2  reason: collision with root package name */
    private static final int f7479b2 = 1;

    /* renamed from: i2  reason: collision with root package name */
    private static final int f7480i2 = 2;

    /* renamed from: v2  reason: collision with root package name */
    private static final int f7481v2 = 3;
    private boolean A = false;
    private float B;
    private float C;
    private float D;
    private Drawable E;
    Matrix F;
    private Bitmap G;
    private BitmapShader H;
    private Matrix I;
    private float J = Float.NaN;
    private float K = Float.NaN;
    private float L = 0.0f;
    private float M = 0.0f;
    Paint P = new Paint();
    private int Q = 0;
    Rect S;
    Paint W;

    /* renamed from: a  reason: collision with root package name */
    TextPaint f7482a = new TextPaint();

    /* renamed from: b  reason: collision with root package name */
    Path f7483b = new Path();

    /* renamed from: b1  reason: collision with root package name */
    float f7484b1;

    /* renamed from: c  reason: collision with root package name */
    private int f7485c = 65535;

    /* renamed from: d  reason: collision with root package name */
    private int f7486d = 65535;

    /* renamed from: e  reason: collision with root package name */
    private boolean f7487e = false;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public float f7488f = 0.0f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public float f7489g = Float.NaN;

    /* renamed from: h  reason: collision with root package name */
    ViewOutlineProvider f7490h;

    /* renamed from: i  reason: collision with root package name */
    RectF f7491i;

    /* renamed from: i1  reason: collision with root package name */
    float f7492i1 = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    private float f7493j = 48.0f;

    /* renamed from: k  reason: collision with root package name */
    private float f7494k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    private int f7495l;

    /* renamed from: m  reason: collision with root package name */
    private int f7496m;

    /* renamed from: n  reason: collision with root package name */
    private float f7497n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    private String f7498o = "Hello World";

    /* renamed from: p  reason: collision with root package name */
    boolean f7499p = true;

    /* renamed from: q  reason: collision with root package name */
    private Rect f7500q = new Rect();

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f7501r;

    /* renamed from: s  reason: collision with root package name */
    private int f7502s = 1;

    /* renamed from: t  reason: collision with root package name */
    private int f7503t = 1;

    /* renamed from: u  reason: collision with root package name */
    private int f7504u = 1;

    /* renamed from: v  reason: collision with root package name */
    private int f7505v = 1;

    /* renamed from: v1  reason: collision with root package name */
    float f7506v1 = Float.NaN;

    /* renamed from: w  reason: collision with root package name */
    private String f7507w;

    /* renamed from: x  reason: collision with root package name */
    private Layout f7508x;

    /* renamed from: x1  reason: collision with root package name */
    float f7509x1 = Float.NaN;

    /* renamed from: y  reason: collision with root package name */
    private int f7510y = 8388659;

    /* renamed from: y1  reason: collision with root package name */
    float f7511y1 = Float.NaN;

    /* renamed from: z  reason: collision with root package name */
    private int f7512z = 0;

    class a extends ViewOutlineProvider {
        a() {
        }

        public void getOutline(View view, Outline outline) {
            int width = MotionLabel.this.getWidth();
            int height = MotionLabel.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (((float) Math.min(width, height)) * MotionLabel.this.f7488f) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.f7489g);
        }
    }

    public MotionLabel(Context context) {
        super(context);
        g(context, (AttributeSet) null);
    }

    public MotionLabel(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        g(context, attributeSet);
    }

    public MotionLabel(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        g(context, attributeSet);
    }

    private void d(float f10, float f11, float f12, float f13) {
        if (this.I != null) {
            this.C = f12 - f10;
            this.D = f13 - f11;
            l();
        }
    }

    private void g(Context context, AttributeSet attributeSet) {
        i(context, attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.MotionLabel);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.MotionLabel_android_text) {
                    setText(obtainStyledAttributes.getText(index));
                } else if (index == e.m.MotionLabel_android_fontFamily) {
                    this.f7507w = obtainStyledAttributes.getString(index);
                } else if (index == e.m.MotionLabel_scaleFromTextSize) {
                    this.f7494k = (float) obtainStyledAttributes.getDimensionPixelSize(index, (int) this.f7494k);
                } else if (index == e.m.MotionLabel_android_textSize) {
                    this.f7493j = (float) obtainStyledAttributes.getDimensionPixelSize(index, (int) this.f7493j);
                } else if (index == e.m.MotionLabel_android_textStyle) {
                    this.f7495l = obtainStyledAttributes.getInt(index, this.f7495l);
                } else if (index == e.m.MotionLabel_android_typeface) {
                    this.f7496m = obtainStyledAttributes.getInt(index, this.f7496m);
                } else if (index == e.m.MotionLabel_android_textColor) {
                    this.f7485c = obtainStyledAttributes.getColor(index, this.f7485c);
                } else if (index == e.m.MotionLabel_borderRound) {
                    float dimension = obtainStyledAttributes.getDimension(index, this.f7489g);
                    this.f7489g = dimension;
                    setRound(dimension);
                } else if (index == e.m.MotionLabel_borderRoundPercent) {
                    float f10 = obtainStyledAttributes.getFloat(index, this.f7488f);
                    this.f7488f = f10;
                    setRoundPercent(f10);
                } else if (index == e.m.MotionLabel_android_gravity) {
                    setGravity(obtainStyledAttributes.getInt(index, -1));
                } else if (index == e.m.MotionLabel_android_autoSizeTextType) {
                    this.f7512z = obtainStyledAttributes.getInt(index, 0);
                } else {
                    if (index == e.m.MotionLabel_textOutlineColor) {
                        this.f7486d = obtainStyledAttributes.getInt(index, this.f7486d);
                    } else if (index == e.m.MotionLabel_textOutlineThickness) {
                        this.f7497n = obtainStyledAttributes.getDimension(index, this.f7497n);
                    } else if (index == e.m.MotionLabel_textBackground) {
                        this.E = obtainStyledAttributes.getDrawable(index);
                    } else if (index == e.m.MotionLabel_textBackgroundPanX) {
                        this.f7492i1 = obtainStyledAttributes.getFloat(index, this.f7492i1);
                    } else if (index == e.m.MotionLabel_textBackgroundPanY) {
                        this.f7506v1 = obtainStyledAttributes.getFloat(index, this.f7506v1);
                    } else if (index == e.m.MotionLabel_textPanX) {
                        this.L = obtainStyledAttributes.getFloat(index, this.L);
                    } else if (index == e.m.MotionLabel_textPanY) {
                        this.M = obtainStyledAttributes.getFloat(index, this.M);
                    } else if (index == e.m.MotionLabel_textBackgroundRotate) {
                        this.f7511y1 = obtainStyledAttributes.getFloat(index, this.f7511y1);
                    } else if (index == e.m.MotionLabel_textBackgroundZoom) {
                        this.f7509x1 = obtainStyledAttributes.getFloat(index, this.f7509x1);
                    } else if (index == e.m.MotionLabel_textureHeight) {
                        this.J = obtainStyledAttributes.getDimension(index, this.J);
                    } else if (index == e.m.MotionLabel_textureWidth) {
                        this.K = obtainStyledAttributes.getDimension(index, this.K);
                    } else if (index == e.m.MotionLabel_textureEffect) {
                        this.Q = obtainStyledAttributes.getInt(index, this.Q);
                    }
                    this.f7487e = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
        k();
        j();
    }

    private float getHorizontalOffset() {
        float f10 = Float.isNaN(this.f7494k) ? 1.0f : this.f7493j / this.f7494k;
        TextPaint textPaint = this.f7482a;
        String str = this.f7498o;
        return (((((Float.isNaN(this.C) ? (float) getMeasuredWidth() : this.C) - ((float) getPaddingLeft())) - ((float) getPaddingRight())) - (f10 * textPaint.measureText(str, 0, str.length()))) * (this.L + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f10 = Float.isNaN(this.f7494k) ? 1.0f : this.f7493j / this.f7494k;
        Paint.FontMetrics fontMetrics = this.f7482a.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.D) ? (float) getMeasuredHeight() : this.D) - ((float) getPaddingTop())) - ((float) getPaddingBottom());
        float f11 = fontMetrics.descent;
        float f12 = fontMetrics.ascent;
        return (((measuredHeight - ((f11 - f12) * f10)) * (1.0f - this.M)) / 2.0f) - (f10 * f12);
    }

    private void h(String str, int i10, int i11) {
        Typeface typeface;
        if (str != null) {
            typeface = Typeface.create(str, i11);
            if (typeface != null) {
                setTypeface(typeface);
                return;
            }
        } else {
            typeface = null;
        }
        boolean z10 = true;
        if (i10 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i10 == 2) {
            typeface = Typeface.SERIF;
        } else if (i10 == 3) {
            typeface = Typeface.MONOSPACE;
        }
        float f10 = 0.0f;
        if (i11 > 0) {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i11) : Typeface.create(typeface, i11);
            setTypeface(defaultFromStyle);
            int i12 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i11;
            TextPaint textPaint = this.f7482a;
            if ((i12 & 1) == 0) {
                z10 = false;
            }
            textPaint.setFakeBoldText(z10);
            TextPaint textPaint2 = this.f7482a;
            if ((i12 & 2) != 0) {
                f10 = -0.25f;
            }
            textPaint2.setTextSkewX(f10);
            return;
        }
        this.f7482a.setFakeBoldText(false);
        this.f7482a.setTextSkewX(0.0f);
        setTypeface(typeface);
    }

    private void i(Context context, @Nullable AttributeSet attributeSet) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.b.colorPrimary, typedValue, true);
        TextPaint textPaint = this.f7482a;
        int i10 = typedValue.data;
        this.f7485c = i10;
        textPaint.setColor(i10);
    }

    private void k() {
        if (this.E != null) {
            this.I = new Matrix();
            int intrinsicWidth = this.E.getIntrinsicWidth();
            int intrinsicHeight = this.E.getIntrinsicHeight();
            int i10 = 128;
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.K) ? 128 : (int) this.K;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                if (!Float.isNaN(this.J)) {
                    i10 = (int) this.J;
                }
                intrinsicHeight = i10;
            }
            if (this.Q != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.G = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.G);
            this.E.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.E.setFilterBitmap(true);
            this.E.draw(canvas);
            if (this.Q != 0) {
                this.G = e(this.G, 4);
            }
            Bitmap bitmap = this.G;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.H = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    private void l() {
        float f10 = 0.0f;
        float f11 = Float.isNaN(this.f7492i1) ? 0.0f : this.f7492i1;
        float f12 = Float.isNaN(this.f7506v1) ? 0.0f : this.f7506v1;
        float f13 = Float.isNaN(this.f7509x1) ? 1.0f : this.f7509x1;
        if (!Float.isNaN(this.f7511y1)) {
            f10 = this.f7511y1;
        }
        this.I.reset();
        float width = (float) this.G.getWidth();
        float height = (float) this.G.getHeight();
        float f14 = Float.isNaN(this.K) ? this.C : this.K;
        float f15 = Float.isNaN(this.J) ? this.D : this.J;
        float f16 = f13 * (width * f15 < height * f14 ? f14 / width : f15 / height);
        this.I.postScale(f16, f16);
        float f17 = width * f16;
        float f18 = f14 - f17;
        float f19 = f16 * height;
        float f20 = f15 - f19;
        if (!Float.isNaN(this.J)) {
            f20 = this.J / 2.0f;
        }
        if (!Float.isNaN(this.K)) {
            f18 = this.K / 2.0f;
        }
        this.I.postTranslate((((f11 * f18) + f14) - f17) * 0.5f, (((f12 * f20) + f15) - f19) * 0.5f);
        this.I.postRotate(f10, f14 / 2.0f, f15 / 2.0f);
        this.H.setLocalMatrix(this.I);
    }

    public void a(float f10, float f11, float f12, float f13) {
        int i10 = (int) (f10 + 0.5f);
        this.B = f10 - ((float) i10);
        int i11 = (int) (f12 + 0.5f);
        int i12 = i11 - i10;
        int i13 = (int) (f13 + 0.5f);
        int i14 = (int) (0.5f + f11);
        int i15 = i13 - i14;
        float f14 = f12 - f10;
        this.C = f14;
        float f15 = f13 - f11;
        this.D = f15;
        d(f10, f11, f12, f13);
        if (!(getMeasuredHeight() == i15 && getMeasuredWidth() == i12)) {
            measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
        }
        super.layout(i10, i14, i11, i13);
        if (this.A) {
            if (this.S == null) {
                this.W = new Paint();
                this.S = new Rect();
                this.W.set(this.f7482a);
                this.f7484b1 = this.W.getTextSize();
            }
            this.C = f14;
            this.D = f15;
            Paint paint = this.W;
            String str = this.f7498o;
            paint.getTextBounds(str, 0, str.length(), this.S);
            int width = this.S.width();
            float height = ((float) this.S.height()) * 1.3f;
            float f16 = (f14 - ((float) this.f7503t)) - ((float) this.f7502s);
            float f17 = (f15 - ((float) this.f7505v)) - ((float) this.f7504u);
            float f18 = (float) width;
            if (f18 * f17 > height * f16) {
                this.f7482a.setTextSize((this.f7484b1 * f16) / f18);
            } else {
                this.f7482a.setTextSize((this.f7484b1 * f17) / height);
            }
            if (this.f7487e || !Float.isNaN(this.f7494k)) {
                f(Float.isNaN(this.f7494k) ? 1.0f : this.f7493j / this.f7494k);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public Bitmap e(Bitmap bitmap, int i10) {
        System.nanoTime();
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        for (int i11 = 0; i11 < i10 && width >= 32 && height >= 32; i11++) {
            width /= 2;
            height /= 2;
            createScaledBitmap = Bitmap.createScaledBitmap(createScaledBitmap, width, height, true);
        }
        return createScaledBitmap;
    }

    /* access modifiers changed from: package-private */
    public void f(float f10) {
        if (this.f7487e || f10 != 1.0f) {
            this.f7483b.reset();
            String str = this.f7498o;
            int length = str.length();
            this.f7482a.getTextBounds(str, 0, length, this.f7500q);
            this.f7482a.getTextPath(str, 0, length, 0.0f, 0.0f, this.f7483b);
            if (f10 != 1.0f) {
                Log.v(V1, c.f() + " scale " + f10);
                Matrix matrix = new Matrix();
                matrix.postScale(f10, f10);
                this.f7483b.transform(matrix);
            }
            Rect rect = this.f7500q;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = (float) getHeight();
            rectF.right = (float) getWidth();
            this.f7499p = false;
        }
    }

    public float getRound() {
        return this.f7489g;
    }

    public float getRoundPercent() {
        return this.f7488f;
    }

    public float getScaleFromTextSize() {
        return this.f7494k;
    }

    public float getTextBackgroundPanX() {
        return this.f7492i1;
    }

    public float getTextBackgroundPanY() {
        return this.f7506v1;
    }

    public float getTextBackgroundRotate() {
        return this.f7511y1;
    }

    public float getTextBackgroundZoom() {
        return this.f7509x1;
    }

    public int getTextOutlineColor() {
        return this.f7486d;
    }

    public float getTextPanX() {
        return this.L;
    }

    public float getTextPanY() {
        return this.M;
    }

    public float getTextureHeight() {
        return this.J;
    }

    public float getTextureWidth() {
        return this.K;
    }

    public Typeface getTypeface() {
        return this.f7482a.getTypeface();
    }

    /* access modifiers changed from: package-private */
    public void j() {
        this.f7502s = getPaddingLeft();
        this.f7503t = getPaddingRight();
        this.f7504u = getPaddingTop();
        this.f7505v = getPaddingBottom();
        h(this.f7507w, this.f7496m, this.f7495l);
        this.f7482a.setColor(this.f7485c);
        this.f7482a.setStrokeWidth(this.f7497n);
        this.f7482a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f7482a.setFlags(128);
        setTextSize(this.f7493j);
        this.f7482a.setAntiAlias(true);
    }

    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        boolean isNaN = Float.isNaN(this.f7494k);
        float f10 = isNaN ? 1.0f : this.f7493j / this.f7494k;
        this.C = (float) (i12 - i10);
        this.D = (float) (i13 - i11);
        if (this.A) {
            if (this.S == null) {
                this.W = new Paint();
                this.S = new Rect();
                this.W.set(this.f7482a);
                this.f7484b1 = this.W.getTextSize();
            }
            Paint paint = this.W;
            String str = this.f7498o;
            paint.getTextBounds(str, 0, str.length(), this.S);
            int width = this.S.width();
            int height = (int) (((float) this.S.height()) * 1.3f);
            float f11 = (this.C - ((float) this.f7503t)) - ((float) this.f7502s);
            float f12 = (this.D - ((float) this.f7505v)) - ((float) this.f7504u);
            if (isNaN) {
                float f13 = (float) width;
                float f14 = (float) height;
                if (f13 * f12 > f14 * f11) {
                    this.f7482a.setTextSize((this.f7484b1 * f11) / f13);
                } else {
                    this.f7482a.setTextSize((this.f7484b1 * f12) / f14);
                }
            } else {
                float f15 = (float) width;
                float f16 = (float) height;
                f10 = f15 * f12 > f16 * f11 ? f11 / f15 : f12 / f16;
            }
        }
        if (this.f7487e || !isNaN) {
            d((float) i10, (float) i11, (float) i12, (float) i13);
            f(f10);
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        float f10 = Float.isNaN(this.f7494k) ? 1.0f : this.f7493j / this.f7494k;
        super.onDraw(canvas);
        if (this.f7487e || f10 != 1.0f) {
            if (this.f7499p) {
                f(f10);
            }
            if (this.F == null) {
                this.F = new Matrix();
            }
            if (this.f7487e) {
                this.P.set(this.f7482a);
                this.F.reset();
                float horizontalOffset = ((float) this.f7502s) + getHorizontalOffset();
                float verticalOffset = ((float) this.f7504u) + getVerticalOffset();
                this.F.postTranslate(horizontalOffset, verticalOffset);
                this.F.preScale(f10, f10);
                this.f7483b.transform(this.F);
                if (this.H != null) {
                    this.f7482a.setFilterBitmap(true);
                    this.f7482a.setShader(this.H);
                } else {
                    this.f7482a.setColor(this.f7485c);
                }
                this.f7482a.setStyle(Paint.Style.FILL);
                this.f7482a.setStrokeWidth(this.f7497n);
                canvas.drawPath(this.f7483b, this.f7482a);
                if (this.H != null) {
                    this.f7482a.setShader((Shader) null);
                }
                this.f7482a.setColor(this.f7486d);
                this.f7482a.setStyle(Paint.Style.STROKE);
                this.f7482a.setStrokeWidth(this.f7497n);
                canvas.drawPath(this.f7483b, this.f7482a);
                this.F.reset();
                this.F.postTranslate(-horizontalOffset, -verticalOffset);
                this.f7483b.transform(this.F);
                this.f7482a.set(this.P);
                return;
            }
            float horizontalOffset2 = ((float) this.f7502s) + getHorizontalOffset();
            float verticalOffset2 = ((float) this.f7504u) + getVerticalOffset();
            this.F.reset();
            this.F.preTranslate(horizontalOffset2, verticalOffset2);
            this.f7483b.transform(this.F);
            this.f7482a.setColor(this.f7485c);
            this.f7482a.setStyle(Paint.Style.FILL_AND_STROKE);
            this.f7482a.setStrokeWidth(this.f7497n);
            canvas.drawPath(this.f7483b, this.f7482a);
            this.F.reset();
            this.F.preTranslate(-horizontalOffset2, -verticalOffset2);
            this.f7483b.transform(this.F);
            return;
        }
        canvas.drawText(this.f7498o, this.B + ((float) this.f7502s) + getHorizontalOffset(), ((float) this.f7504u) + getVerticalOffset(), this.f7482a);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        this.A = false;
        this.f7502s = getPaddingLeft();
        this.f7503t = getPaddingRight();
        this.f7504u = getPaddingTop();
        this.f7505v = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.f7482a;
            String str = this.f7498o;
            textPaint.getTextBounds(str, 0, str.length(), this.f7500q);
            if (mode != 1073741824) {
                size = (int) (((float) this.f7500q.width()) + 0.99999f);
            }
            size += this.f7502s + this.f7503t;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (((float) this.f7482a.getFontMetricsInt((Paint.FontMetricsInt) null)) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.f7504u + this.f7505v + fontMetricsInt;
            }
        } else if (this.f7512z != 0) {
            this.A = true;
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i10) {
        if ((i10 & d0.f9816d) == 0) {
            i10 |= d0.f9814b;
        }
        if ((i10 & 112) == 0) {
            i10 |= 48;
        }
        if (i10 != this.f7510y) {
            invalidate();
        }
        this.f7510y = i10;
        int i11 = i10 & 112;
        if (i11 == 48) {
            this.M = -1.0f;
        } else if (i11 != 80) {
            this.M = 0.0f;
        } else {
            this.M = 1.0f;
        }
        int i12 = i10 & d0.f9816d;
        if (i12 != 3) {
            if (i12 != 5) {
                if (i12 != 8388611) {
                    if (i12 != 8388613) {
                        this.L = 0.0f;
                        return;
                    }
                }
            }
            this.L = 1.0f;
            return;
        }
        this.L = -1.0f;
    }

    @RequiresApi(21)
    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f7489g = f10;
            float f11 = this.f7488f;
            this.f7488f = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f7489g != f10;
        this.f7489g = f10;
        if (f10 != 0.0f) {
            if (this.f7483b == null) {
                this.f7483b = new Path();
            }
            if (this.f7491i == null) {
                this.f7491i = new RectF();
            }
            if (this.f7490h == null) {
                b bVar = new b();
                this.f7490h = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f7491i.set(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
            this.f7483b.reset();
            Path path = this.f7483b;
            RectF rectF = this.f7491i;
            float f12 = this.f7489g;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    @RequiresApi(21)
    public void setRoundPercent(float f10) {
        boolean z10 = this.f7488f != f10;
        this.f7488f = f10;
        if (f10 != 0.0f) {
            if (this.f7483b == null) {
                this.f7483b = new Path();
            }
            if (this.f7491i == null) {
                this.f7491i = new RectF();
            }
            if (this.f7490h == null) {
                a aVar = new a();
                this.f7490h = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (((float) Math.min(width, height)) * this.f7488f) / 2.0f;
            this.f7491i.set(0.0f, 0.0f, (float) width, (float) height);
            this.f7483b.reset();
            this.f7483b.addRoundRect(this.f7491i, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f10) {
        this.f7494k = f10;
    }

    public void setText(CharSequence charSequence) {
        this.f7498o = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f10) {
        this.f7492i1 = f10;
        l();
        invalidate();
    }

    public void setTextBackgroundPanY(float f10) {
        this.f7506v1 = f10;
        l();
        invalidate();
    }

    public void setTextBackgroundRotate(float f10) {
        this.f7511y1 = f10;
        l();
        invalidate();
    }

    public void setTextBackgroundZoom(float f10) {
        this.f7509x1 = f10;
        l();
        invalidate();
    }

    public void setTextFillColor(int i10) {
        this.f7485c = i10;
        invalidate();
    }

    public void setTextOutlineColor(int i10) {
        this.f7486d = i10;
        this.f7487e = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f10) {
        this.f7497n = f10;
        this.f7487e = true;
        if (Float.isNaN(f10)) {
            this.f7497n = 1.0f;
            this.f7487e = false;
        }
        invalidate();
    }

    public void setTextPanX(float f10) {
        this.L = f10;
        invalidate();
    }

    public void setTextPanY(float f10) {
        this.M = f10;
        invalidate();
    }

    public void setTextSize(float f10) {
        this.f7493j = f10;
        String str = V1;
        Log.v(str, c.f() + "  " + f10 + " / " + this.f7494k);
        TextPaint textPaint = this.f7482a;
        if (!Float.isNaN(this.f7494k)) {
            f10 = this.f7494k;
        }
        textPaint.setTextSize(f10);
        f(Float.isNaN(this.f7494k) ? 1.0f : this.f7493j / this.f7494k);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f10) {
        this.J = f10;
        l();
        invalidate();
    }

    public void setTextureWidth(float f10) {
        this.K = f10;
        l();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (this.f7482a.getTypeface() != typeface) {
            this.f7482a.setTypeface(typeface);
            if (this.f7508x != null) {
                this.f7508x = null;
                requestLayout();
                invalidate();
            }
        }
    }
}
