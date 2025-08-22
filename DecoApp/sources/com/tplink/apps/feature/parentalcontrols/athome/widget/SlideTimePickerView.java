package com.tplink.apps.feature.parentalcontrols.athome.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.talkback.c;
import com.tplink.apps.extensions.talkback.e;
import com.tplink.apps.extensions.talkback.f;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import pb.b;

public class SlideTimePickerView extends View {
    private boolean A;
    private TouchStatus B;
    private float C;
    private int D;
    private int E;
    private final Rect F;
    private final Rect G;
    protected c H;
    private final List<f> I;
    private float[] J;
    private float K;
    private boolean[] L;
    private boolean M;

    /* renamed from: a  reason: collision with root package name */
    private Context f37526a;

    /* renamed from: b  reason: collision with root package name */
    private b f37527b;

    /* renamed from: c  reason: collision with root package name */
    private final float f37528c;

    /* renamed from: d  reason: collision with root package name */
    private final float f37529d;

    /* renamed from: e  reason: collision with root package name */
    private Paint f37530e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f37531f;

    /* renamed from: g  reason: collision with root package name */
    private Paint f37532g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f37533h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f37534i;

    /* renamed from: j  reason: collision with root package name */
    private Paint f37535j;

    /* renamed from: k  reason: collision with root package name */
    private Paint f37536k;

    /* renamed from: l  reason: collision with root package name */
    private Paint f37537l;

    /* renamed from: m  reason: collision with root package name */
    private float f37538m;

    /* renamed from: n  reason: collision with root package name */
    private int f37539n;

    /* renamed from: o  reason: collision with root package name */
    private int f37540o;

    /* renamed from: p  reason: collision with root package name */
    private float f37541p;

    /* renamed from: q  reason: collision with root package name */
    private float f37542q;

    /* renamed from: r  reason: collision with root package name */
    private float f37543r;

    /* renamed from: s  reason: collision with root package name */
    private int f37544s;

    /* renamed from: t  reason: collision with root package name */
    private int f37545t;

    /* renamed from: u  reason: collision with root package name */
    private float f37546u;

    /* renamed from: v  reason: collision with root package name */
    private int f37547v;

    /* renamed from: w  reason: collision with root package name */
    private float f37548w;

    /* renamed from: x  reason: collision with root package name */
    private int f37549x;

    /* renamed from: y  reason: collision with root package name */
    private int f37550y;

    /* renamed from: z  reason: collision with root package name */
    private int f37551z;

    private enum TouchStatus {
        DOWN,
        MOVE,
        UP
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f37552a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView$TouchStatus[] r0 = com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView.TouchStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f37552a = r0
                com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView$TouchStatus r1 = com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView.TouchStatus.DOWN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f37552a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView$TouchStatus r1 = com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView.TouchStatus.MOVE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f37552a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView$TouchStatus r1 = com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView.TouchStatus.UP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView.a.<clinit>():void");
        }
    }

    public interface b {
        void a(boolean[] zArr);
    }

    public SlideTimePickerView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SlideTimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlideTimePickerView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f37550y = -1;
        this.f37551z = -1;
        this.A = true;
        this.B = TouchStatus.UP;
        this.C = 0.0f;
        this.D = -1;
        this.E = -1;
        this.F = new Rect();
        this.G = new Rect();
        this.H = null;
        this.I = new ArrayList();
        this.J = new float[4];
        this.L = new boolean[48];
        this.f37526a = context;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.j.SlideTimePickerView, i10, 0);
        this.f37538m = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_ampmTextSize, (float) r(16.0f));
        this.f37539n = obtainStyledAttributes.getColor(c.j.SlideTimePickerView_ampmTextColor, context.getResources().getColor(i(context.getTheme(), 16842806)));
        this.f37540o = obtainStyledAttributes.getColor(c.j.SlideTimePickerView_borderColor, context.getResources().getColor(i(context.getTheme(), 16842808)));
        this.f37541p = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_borderThick, (float) d(1.0f));
        this.f37542q = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_borderCornerRadius, (float) d(4.0f));
        this.f37543r = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_innerAreaHeight, (float) d(34.0f));
        this.f37544s = obtainStyledAttributes.getColor(c.j.SlideTimePickerView_selectedAreaColor, context.getResources().getColor(i(context.getTheme(), b.c.colorPrimary)));
        this.f37545t = obtainStyledAttributes.getColor(c.j.SlideTimePickerView_timeTextColor, context.getResources().getColor(i(context.getTheme(), 16842806)));
        this.f37546u = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_timeTextSize, (float) d(12.0f));
        this.f37547v = obtainStyledAttributes.getColor(c.j.SlideTimePickerView_bubbleBgColor, -16777216);
        this.f37548w = obtainStyledAttributes.getDimension(c.j.SlideTimePickerView_bubbleTextSize, (float) r(12.0f));
        this.f37549x = obtainStyledAttributes.getColor(c.j.SlideTimePickerView_bubbleTextColor, -1);
        obtainStyledAttributes.recycle();
        this.M = com.tplink.libtputility.platform.a.o(context);
        p();
        this.f37528c = (float) d(20.0f);
        this.f37529d = (float) d(10.0f);
        invalidate();
    }

    private void a(int i10, Rect rect, String str, boolean z10, boolean z11) {
        f fVar = new f(i10, rect, str);
        fVar.p(z10);
        fVar.n(z11);
        if (!e.b(this.I, fVar)) {
            Iterator<f> it2 = this.I.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                f next = it2.next();
                if (next.i() == i10) {
                    this.I.remove(next);
                    break;
                }
            }
            this.I.add(fVar);
        }
    }

    private boolean[] c(boolean[] zArr) {
        if (!this.M) {
            return zArr;
        }
        boolean[] zArr2 = new boolean[zArr.length];
        for (int i10 = 0; i10 < zArr.length; i10++) {
            zArr2[i10] = zArr[((((i10 / 12) + 1) * 12) - 1) - (i10 % 12)];
        }
        return zArr2;
    }

    private void e(Canvas canvas) {
        Canvas canvas2 = canvas;
        if (this.f37550y >= 0 && this.A) {
            int i10 = a.f37552a[this.B.ordinal()];
            if (i10 == 1 || i10 == 2) {
                this.C = 1.0f;
            } else if (i10 == 3) {
                this.C -= 0.05f;
            }
            if (this.C > 1.0f) {
                this.C = 1.0f;
            }
            if (this.C < 0.0f) {
                this.C = 0.0f;
            }
            String str = k(this.D) + "-" + k(this.E + 1);
            Paint.FontMetrics fontMetrics = this.f37537l.getFontMetrics();
            float f10 = this.f37528c + this.f37541p + ((((float) this.f37551z) + 0.5f) * this.K);
            float b10 = ((float) b(this.f37536k, str)) / 2.0f;
            float f11 = f10 - b10;
            float f12 = this.f37529d;
            float f13 = f11 - f12;
            float f14 = b10 + f10 + f12;
            float f15 = (fontMetrics.descent - fontMetrics.ascent) + f12;
            float d10 = (float) d(5.0f);
            this.f37535j.setAlpha((int) (((float) this.f37534i.getAlpha()) * this.C));
            this.f37537l.setAlpha((int) (((float) this.f37536k.getAlpha()) * this.C));
            float f16 = this.f37529d;
            float right = f13 - f16 < 0.0f ? (-f13) + f16 : f16 + f14 > ((float) getRight()) ? (((float) getRight()) - f14) - this.f37529d : 0.0f;
            RectF rectF = new RectF(f13 + right, ((this.J[this.f37550y] - d10) - ((float) d(3.0f))) - f15, f14 + right, (this.J[this.f37550y] - d10) - ((float) d(3.0f)));
            float f17 = this.f37542q;
            canvas2.drawRoundRect(rectF, f17, f17, this.f37535j);
            Path path = new Path();
            path.moveTo(f10, this.J[this.f37550y] - ((float) d(3.0f)));
            path.lineTo(f10 - ((float) d(4.0f)), (this.J[this.f37550y] - d10) - ((float) d(3.0f)));
            path.lineTo(f10 + ((float) d(4.0f)), (this.J[this.f37550y] - d10) - ((float) d(3.0f)));
            path.close();
            canvas2.drawPath(path, this.f37535j);
            float f18 = fontMetrics.descent;
            canvas2.drawText(str, f11 + right, ((((this.J[this.f37550y] - d10) - ((float) d(3.0f))) - (f15 / 2.0f)) + ((f18 - fontMetrics.ascent) / 2.0f)) - f18, this.f37537l);
            float f19 = this.C;
            if (f19 > 0.0f && f19 < 1.0f) {
                postInvalidateDelayed(20);
            } else if (f19 <= 0.0f) {
                q();
            }
        }
    }

    private float f(Canvas canvas, int i10, float f10, float f11) {
        float f12 = f11 + this.f37543r + (this.f37541p * 2.0f);
        float f13 = this.f37528c;
        float right = ((float) getRight()) - f13;
        boolean z10 = this.M;
        if (!z10) {
            f13 = right;
        }
        float f14 = this.f37541p / 2.0f;
        float f15 = z10 ? f14 + f13 : f10 + f14;
        float f16 = this.f37541p;
        float f17 = f11 + (f16 / 2.0f);
        float f18 = z10 ? f10 - (f16 / 2.0f) : f13 - (f16 / 2.0f);
        float f19 = f12 - (f16 / 2.0f);
        this.K = (Math.abs(f13 - f10) - (this.f37541p * 2.0f)) / 12.0f;
        float f20 = (f11 + f12) / 2.0f;
        g(canvas, i10);
        float f21 = this.f37542q;
        canvas.drawArc(new RectF(f15, f17, (f21 * 2.0f) + f15, (f21 * 2.0f) + f17), 180.0f, 90.0f, false, this.f37531f);
        float f22 = this.f37542q;
        Canvas canvas2 = canvas;
        canvas2.drawArc(new RectF(f18 - (f22 * 2.0f), f17, f18, (f22 * 2.0f) + f17), 270.0f, 90.0f, false, this.f37531f);
        float f23 = this.f37542q;
        canvas.drawArc(new RectF(f18 - (f23 * 2.0f), f19 - (f23 * 2.0f), f18, f19), 0.0f, 90.0f, false, this.f37531f);
        float f24 = this.f37542q;
        canvas2.drawArc(new RectF(f15, f19 - (f24 * 2.0f), (f24 * 2.0f) + f15, f19), 90.0f, 90.0f, false, this.f37531f);
        float f25 = this.f37542q;
        Canvas canvas3 = canvas;
        canvas3.drawLine(f15 + f25, f17, f18 - f25, f17, this.f37531f);
        float f26 = this.f37542q;
        canvas3.drawLine(f18, f17 + f26, f18, f19 - f26, this.f37531f);
        float f27 = this.f37542q;
        canvas3.drawLine(f18 - f27, f19, f15 + f27, f19, this.f37531f);
        float f28 = this.f37542q;
        canvas.drawLine(f15, f19 - f28, f15, f17 + f28, this.f37531f);
        Paint.FontMetrics fontMetrics = this.f37532g.getFontMetrics();
        for (int i11 = 0; i11 < 11; i11++) {
            boolean z11 = this.M;
            float f29 = this.f37541p;
            float f30 = (this.K * ((float) (i11 + 1))) + f29;
            float f31 = f29 / 2.0f;
            float f32 = f10 + (z11 ? -(f30 + f31) : f31 + f30);
            float f33 = this.f37541p;
            canvas.drawLine(f32, f12 - (f33 / 2.0f), f10 + (z11 ? -((this.K * ((float) (i11 + 1))) + f33 + (f33 / 2.0f)) : (this.K * ((float) (i11 + 1))) + f33 + (f33 / 2.0f)), f12 - ((float) d(5.0f)), this.f37531f);
            if (i11 % 2 == 0) {
                String l10 = l((i10 * 12) + i11);
                float d10 = this.M ? -(this.f37541p + (this.K * ((float) i11)) + ((float) d(2.0f))) : this.f37541p + (this.K * ((float) i11)) + ((float) d(2.0f));
                float f34 = fontMetrics.descent;
                canvas.drawText(l10, f10 + d10, (((f34 - fontMetrics.ascent) / 2.0f) + f20) - f34, this.f37532g);
            } else {
                Canvas canvas4 = canvas;
            }
        }
        return f12;
    }

    private void g(Canvas canvas, int i10) {
        Canvas canvas2 = canvas;
        int i11 = i10;
        float f10 = this.f37528c + this.f37541p;
        getRight();
        float f11 = this.f37542q - this.f37541p;
        for (int i12 = 0; i12 < 12; i12++) {
            int i13 = i12 % 12;
            float f12 = f10 + (this.K * ((float) i13));
            float f13 = this.J[i11] + this.f37541p;
            float f14 = f13 + this.f37543r;
            int i14 = (12 * i11) + i12;
            a(i14, new Rect((int) f12, (int) f13, (int) (this.K + f12), (int) f14), j(i12, i11), false, true);
            if (this.L[i14]) {
                float f15 = 2.0f * f11;
                RectF rectF = new RectF(f12, f13, f12 + f15, f14);
                Paint paint = this.f37533h;
                if (i13 == 0) {
                    canvas2.drawRoundRect(rectF, f11, f11, paint);
                } else {
                    canvas2.drawRect(rectF, paint);
                }
                canvas2.drawRect(new RectF(f12 + f11, f13, (this.K + f12) - f11, f14), this.f37533h);
                float f16 = this.K;
                RectF rectF2 = new RectF((f12 + f16) - f15, f13, f12 + f16, f14);
                if (i13 == 11) {
                    canvas2.drawRoundRect(rectF2, f11, f11, this.f37533h);
                } else {
                    rectF2.right += (float) d(1.0f);
                    canvas2.drawRect(rectF2, this.f37533h);
                }
            }
        }
    }

    private String h(int i10, int i11, String str) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10);
        instance.set(12, i11);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), str), Locale.getDefault()).format(instance.getTime());
    }

    private static int i(Resources.Theme theme, int i10) {
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    private String j(int i10, int i11) {
        int i12 = (i11 * 12) + i10;
        String l10 = l(i12);
        String l11 = l(i12 + 1);
        return getContext().getString(c.h.mp_hs_parent_control_slide_time_tip, new Object[]{l10, l11});
    }

    private String k(int i10) {
        if (this.M) {
            i10 = (((i10 / 12) + 1) * 12) - (i10 % 12);
        }
        return h(i10 / 2, i10 % 2 == 0 ? 0 : 30, "hh:mm a");
    }

    private String l(int i10) {
        if (i10 > 24) {
            i10 -= 24;
        } else if (i10 == 0) {
            i10 = 24;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10 / 2);
        sb2.append(":");
        sb2.append(i10 % 2 == 0 ? "00" : "30");
        return sb2.toString();
    }

    private int m(float f10, float f11) {
        int i10;
        int i11 = 0;
        while (true) {
            float[] fArr = this.J;
            int i12 = -1;
            if (i11 >= fArr.length) {
                return -1;
            }
            float f12 = fArr[i11];
            if (f11 < f12 || f11 > f12 + this.f37543r + (this.f37541p * 2.0f)) {
                i10 = -1;
            } else {
                for (int i13 = 0; i13 < 12; i13++) {
                    float f13 = this.f37528c;
                    float f14 = this.f37541p;
                    float f15 = this.K;
                    if (f10 >= f13 + f14 + (((float) i13) * f15) && f10 <= f13 + f14 + (f15 * ((float) (i13 + 1)))) {
                        i12 = i13;
                    }
                    if (i12 >= 0) {
                        break;
                    }
                }
                i10 = i12;
                i12 = i11;
            }
            if (i12 >= 0 && i10 >= 0) {
                return (i12 * 12) + i10;
            }
            i11++;
        }
    }

    private int n(float f10) {
        int i10 = -1;
        for (int i11 = 0; i11 < 12; i11++) {
            float f11 = this.f37528c;
            float f12 = this.f37541p;
            float f13 = this.K;
            if (f10 >= f11 + f12 + (((float) i11) * f13) && f10 <= f11 + f12 + (f13 * ((float) (i11 + 1)))) {
                i10 = i11;
            }
            if (i10 >= 0) {
                break;
            }
        }
        return i10;
    }

    private void o(int i10) {
        if (i10 >= 0 && i10 < 48) {
            int i11 = this.f37551z + (this.f37550y * 12);
            for (int min = Math.min(i11, i10); min <= Math.max(i11, i10); min++) {
                this.L[min] = this.A;
            }
            f x02 = this.H.x0(i10);
            if (x02 != null) {
                this.H.z0(x02, this.A);
                this.H.c0(x02.i());
            }
            b bVar = this.f37527b;
            if (bVar != null) {
                bVar.a(c(this.L));
            }
            if (this.A) {
                if (this.D == -1) {
                    this.D = i10;
                }
                this.D = Math.min(this.D, i10);
                if (this.E == -1) {
                    this.E = i10;
                }
                this.E = Math.max(this.E, i10);
            }
        }
    }

    private void p() {
        setLayerType(1, (Paint) null);
        Paint paint = new Paint();
        this.f37530e = paint;
        paint.setColor(this.f37539n);
        this.f37530e.setTextSize(this.f37538m);
        this.f37530e.setAntiAlias(true);
        this.f37530e.setTypeface(Typeface.DEFAULT_BOLD);
        if (this.M) {
            this.f37530e.setTextAlign(Paint.Align.RIGHT);
        }
        Paint paint2 = new Paint();
        this.f37531f = paint2;
        paint2.setColor(this.f37540o);
        this.f37531f.setStrokeWidth(this.f37541p);
        this.f37531f.setAntiAlias(true);
        this.f37531f.setStyle(Paint.Style.STROKE);
        Paint paint3 = new Paint();
        this.f37532g = paint3;
        paint3.setColor(this.f37545t);
        this.f37532g.setAntiAlias(true);
        this.f37532g.setTextSize(this.f37546u);
        if (this.M) {
            this.f37532g.setTextAlign(Paint.Align.RIGHT);
        }
        Paint paint4 = new Paint();
        this.f37533h = paint4;
        paint4.setColor(this.f37544s);
        this.f37533h.setAntiAlias(true);
        Paint paint5 = new Paint();
        this.f37534i = paint5;
        paint5.setColor(this.f37547v);
        this.f37534i.setAntiAlias(true);
        this.f37534i.setStyle(Paint.Style.FILL);
        Paint paint6 = new Paint();
        this.f37535j = paint6;
        paint6.setColor(this.f37547v);
        this.f37535j.setAntiAlias(true);
        this.f37535j.setStyle(Paint.Style.FILL);
        Paint paint7 = new Paint();
        this.f37536k = paint7;
        paint7.setColor(this.f37549x);
        this.f37536k.setAntiAlias(true);
        this.f37536k.setTextSize(this.f37548w);
        Paint paint8 = new Paint();
        this.f37537l = paint8;
        paint8.setColor(this.f37549x);
        this.f37537l.setAntiAlias(true);
        this.f37537l.setTextSize(this.f37548w);
    }

    private void q() {
        this.D = -1;
        this.E = -1;
        this.f37550y = -1;
        this.f37551z = -1;
    }

    public int b(Paint paint, String str) {
        return (int) paint.measureText(str);
    }

    public int d(float f10) {
        return (int) TypedValue.applyDimension(1, f10, this.f37526a.getResources().getDisplayMetrics());
    }

    /* access modifiers changed from: protected */
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        com.tplink.apps.extensions.talkback.c cVar;
        if (!e.c(getContext()) || (cVar = this.H) == null || !cVar.R(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            int m10 = m(x10, y10);
            if (m10 >= 0) {
                float f10 = this.C;
                if (f10 > 0.0f && f10 < 1.0f) {
                    q();
                }
                this.B = TouchStatus.DOWN;
                this.f37550y = m10 / 12;
                this.A = !this.L[m10];
                this.f37551z = m10 % 12;
                o(m10);
                getParent().requestDisallowInterceptTouchEvent(true);
            } else {
                q();
            }
        } else if (action == 1) {
            f w02 = this.H.w0(motionEvent.getX(), motionEvent.getY());
            if (w02 != null) {
                this.H.y0(this, w02, 1);
                this.H.c0(w02.i());
            }
            this.B = TouchStatus.UP;
        } else if (action == 2 && this.f37550y >= 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            if (n(x10) >= 0) {
                this.B = TouchStatus.MOVE;
                o((this.f37550y * 12) + n(x10));
            }
        }
        invalidate();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        float f10 = this.f37528c;
        float width = this.M ? ((float) getWidth()) - this.f37528c : f10;
        float f11 = this.f37530e.getFontMetrics().descent - this.f37530e.getFontMetrics().ascent;
        String h10 = h(0, 0, "a");
        float f12 = (f11 - this.f37530e.getFontMetrics().bottom) + f10;
        canvas2.drawText(h10, width, f12, this.f37530e);
        int i10 = ((int) width) - 15;
        float f13 = (float) 15;
        this.F.set(i10, (int) ((f12 - f11) - f13), (int) (this.f37530e.measureText(h10) + width + f13), (int) (f12 + f13));
        a(50, this.F, getContext().getString(c.k.common_unit_am), true, false);
        float[] fArr = this.J;
        float f14 = f10 + f11 + this.f37529d;
        fArr[0] = f14;
        fArr[1] = f(canvas2, 0, width, f14) + this.f37529d;
        float[] fArr2 = this.J;
        fArr2[2] = f(canvas2, 1, width, fArr2[1]) + this.f37528c;
        String h11 = h(12, 0, "a");
        canvas2.drawText(h11, width, this.J[2] - this.f37530e.getFontMetrics().ascent, this.f37530e);
        this.G.set(i10, (int) (((this.J[2] - this.f37530e.getFontMetrics().ascent) - f11) - f13), (int) (this.f37530e.measureText(h11) + width + f13), (int) ((this.J[2] - this.f37530e.getFontMetrics().ascent) + f13));
        a(51, this.G, getContext().getString(c.k.common_unit_pm), true, false);
        float[] fArr3 = this.J;
        float f15 = fArr3[2] + f11 + this.f37529d;
        fArr3[2] = f15;
        fArr3[3] = f(canvas2, 2, width, f15) + this.f37529d + (this.f37530e.getFontMetrics().ascent - this.f37530e.getFontMetrics().ascent);
        f(canvas2, 3, width, this.J[3]);
        this.H.A0(this.I);
        e(canvas);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.H == null) {
            com.tplink.apps.extensions.talkback.c cVar = new com.tplink.apps.extensions.talkback.c(this, true);
            this.H = cVar;
            ViewCompat.B1(this, cVar);
            ViewCompat.R1(this, 1);
        }
    }

    public int r(float f10) {
        return (int) TypedValue.applyDimension(2, f10, this.f37526a.getResources().getDisplayMetrics());
    }

    public void setOnTimeSelectListener(b bVar) {
        this.f37527b = bVar;
    }

    public void setSelectTime(boolean[] zArr) {
        this.L = c(zArr);
        invalidate();
    }

    public void setSelectedAreaColor(int i10) {
        this.f37544s = i10;
        Paint paint = new Paint();
        this.f37533h = paint;
        paint.setColor(i10);
        this.f37533h.setAntiAlias(true);
        postInvalidate();
    }
}
