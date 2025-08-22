package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.d;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.widget.e;
import java.util.HashMap;

public class j extends k {
    private static final String R = "KeyPosition";
    static final String S = "KeyPosition";
    public static final int T = 2;
    public static final int U = 1;
    public static final int V = 0;
    public static final String W = "transitionEasing";
    public static final String X = "drawPath";
    public static final String Y = "percentWidth";
    public static final String Z = "percentHeight";

    /* renamed from: a0  reason: collision with root package name */
    public static final String f7090a0 = "sizePercent";

    /* renamed from: b0  reason: collision with root package name */
    public static final String f7091b0 = "percentX";

    /* renamed from: c0  reason: collision with root package name */
    public static final String f7092c0 = "percentY";

    /* renamed from: d0  reason: collision with root package name */
    static final int f7093d0 = 2;
    String F = null;
    int G = f.f7006f;
    int H = 0;
    float I = Float.NaN;
    float J = Float.NaN;
    float K = Float.NaN;
    float L = Float.NaN;
    float M = Float.NaN;
    float N = Float.NaN;
    int O = 0;
    private float P = Float.NaN;
    private float Q = Float.NaN;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f7094a = 1;

        /* renamed from: b  reason: collision with root package name */
        private static final int f7095b = 2;

        /* renamed from: c  reason: collision with root package name */
        private static final int f7096c = 3;

        /* renamed from: d  reason: collision with root package name */
        private static final int f7097d = 4;

        /* renamed from: e  reason: collision with root package name */
        private static final int f7098e = 5;

        /* renamed from: f  reason: collision with root package name */
        private static final int f7099f = 6;

        /* renamed from: g  reason: collision with root package name */
        private static final int f7100g = 7;

        /* renamed from: h  reason: collision with root package name */
        private static final int f7101h = 8;

        /* renamed from: i  reason: collision with root package name */
        private static final int f7102i = 9;

        /* renamed from: j  reason: collision with root package name */
        private static final int f7103j = 10;

        /* renamed from: k  reason: collision with root package name */
        private static final int f7104k = 11;

        /* renamed from: l  reason: collision with root package name */
        private static final int f7105l = 12;

        /* renamed from: m  reason: collision with root package name */
        private static SparseIntArray f7106m;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7106m = sparseIntArray;
            sparseIntArray.append(e.m.KeyPosition_motionTarget, 1);
            f7106m.append(e.m.KeyPosition_framePosition, 2);
            f7106m.append(e.m.KeyPosition_transitionEasing, 3);
            f7106m.append(e.m.KeyPosition_curveFit, 4);
            f7106m.append(e.m.KeyPosition_drawPath, 5);
            f7106m.append(e.m.KeyPosition_percentX, 6);
            f7106m.append(e.m.KeyPosition_percentY, 7);
            f7106m.append(e.m.KeyPosition_keyPositionType, 9);
            f7106m.append(e.m.KeyPosition_sizePercent, 8);
            f7106m.append(e.m.KeyPosition_percentWidth, 11);
            f7106m.append(e.m.KeyPosition_percentHeight, 12);
            f7106m.append(e.m.KeyPosition_pathMotionArc, 10);
        }

        private a() {
        }

        /* access modifiers changed from: private */
        public static void b(j jVar, TypedArray typedArray) {
            float f10;
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f7106m.get(index)) {
                    case 1:
                        if (MotionLayout.f6887be) {
                            int resourceId = typedArray.getResourceId(index, jVar.f7028b);
                            jVar.f7028b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                        } else if (typedArray.peekValue(index).type != 3) {
                            jVar.f7028b = typedArray.getResourceId(index, jVar.f7028b);
                            continue;
                        }
                        jVar.f7029c = typedArray.getString(index);
                        break;
                    case 2:
                        jVar.f7027a = typedArray.getInt(index, jVar.f7027a);
                        continue;
                    case 3:
                        jVar.F = typedArray.peekValue(index).type == 3 ? typedArray.getString(index) : d.f5923o[typedArray.getInteger(index, 0)];
                        continue;
                    case 4:
                        jVar.D = typedArray.getInteger(index, jVar.D);
                        continue;
                    case 5:
                        jVar.H = typedArray.getInt(index, jVar.H);
                        continue;
                    case 6:
                        jVar.K = typedArray.getFloat(index, jVar.K);
                        continue;
                    case 7:
                        jVar.L = typedArray.getFloat(index, jVar.L);
                        continue;
                    case 8:
                        f10 = typedArray.getFloat(index, jVar.J);
                        jVar.I = f10;
                        break;
                    case 9:
                        jVar.O = typedArray.getInt(index, jVar.O);
                        continue;
                    case 10:
                        jVar.G = typedArray.getInt(index, jVar.G);
                        continue;
                    case 11:
                        jVar.I = typedArray.getFloat(index, jVar.I);
                        continue;
                    case 12:
                        f10 = typedArray.getFloat(index, jVar.J);
                        break;
                    default:
                        Log.e(v.g.f6246a, "unused attribute 0x" + Integer.toHexString(index) + "   " + f7106m.get(index));
                        continue;
                }
                jVar.J = f10;
            }
            if (jVar.f7027a == -1) {
                Log.e(v.g.f6246a, "no frame position");
            }
        }
    }

    public j() {
        this.f7030d = 2;
    }

    private void t(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float f16 = 0.0f;
        float f17 = Float.isNaN(this.K) ? 0.0f : this.K;
        float f18 = Float.isNaN(this.N) ? 0.0f : this.N;
        float f19 = Float.isNaN(this.L) ? 0.0f : this.L;
        if (!Float.isNaN(this.M)) {
            f16 = this.M;
        }
        this.P = (float) ((int) (f10 + (f17 * f14) + (f16 * f15)));
        this.Q = (float) ((int) (f11 + (f14 * f18) + (f15 * f19)));
    }

    private void u(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float f16 = this.K;
        float f17 = this.L;
        this.P = f10 + (f14 * f16) + ((-f15) * f17);
        this.Q = f11 + (f15 * f16) + (f14 * f17);
    }

    private void v(int i10, int i11) {
        float f10 = this.K;
        float f11 = (float) 0;
        this.P = (((float) (i10 - 0)) * f10) + f11;
        this.Q = (((float) (i11 - 0)) * f10) + f11;
    }

    public void a(HashMap<String, androidx.constraintlayout.motion.utils.d> hashMap) {
    }

    /* renamed from: b */
    public f clone() {
        return new j().c(this);
    }

    public f c(f fVar) {
        super.c(fVar);
        j jVar = (j) fVar;
        this.F = jVar.F;
        this.G = jVar.G;
        this.H = jVar.H;
        this.I = jVar.I;
        this.J = Float.NaN;
        this.K = jVar.K;
        this.L = jVar.L;
        this.M = jVar.M;
        this.N = jVar.N;
        this.P = jVar.P;
        this.Q = jVar.Q;
        return this;
    }

    public void f(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, e.m.KeyPosition));
    }

    public void j(String str, Object obj) {
        float f10;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1127236479:
                if (str.equals("percentWidth")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1017587252:
                if (str.equals("percentHeight")) {
                    c10 = 2;
                    break;
                }
                break;
            case -827014263:
                if (str.equals("drawPath")) {
                    c10 = 3;
                    break;
                }
                break;
            case -200259324:
                if (str.equals("sizePercent")) {
                    c10 = 4;
                    break;
                }
                break;
            case 428090547:
                if (str.equals("percentX")) {
                    c10 = 5;
                    break;
                }
                break;
            case 428090548:
                if (str.equals("percentY")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.F = obj.toString();
                return;
            case 1:
                this.I = m(obj);
                return;
            case 2:
                f10 = m(obj);
                break;
            case 3:
                this.H = n(obj);
                return;
            case 4:
                f10 = m(obj);
                this.I = f10;
                break;
            case 5:
                this.K = m(obj);
                return;
            case 6:
                this.L = m(obj);
                return;
            default:
                return;
        }
        this.J = f10;
    }

    /* access modifiers changed from: package-private */
    public void o(int i10, int i11, float f10, float f11, float f12, float f13) {
        int i12 = this.O;
        if (i12 == 1) {
            u(f10, f11, f12, f13);
        } else if (i12 != 2) {
            t(f10, f11, f12, f13);
        } else {
            v(i10, i11);
        }
    }

    /* access modifiers changed from: package-private */
    public float p() {
        return this.P;
    }

    /* access modifiers changed from: package-private */
    public float q() {
        return this.Q;
    }

    public boolean r(int i10, int i11, RectF rectF, RectF rectF2, float f10, float f11) {
        o(i10, i11, rectF.centerX(), rectF.centerY(), rectF2.centerX(), rectF2.centerY());
        return Math.abs(f10 - this.P) < 20.0f && Math.abs(f11 - this.Q) < 20.0f;
    }

    public void s(View view, RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr) {
        int i10 = this.O;
        if (i10 == 1) {
            x(rectF, rectF2, f10, f11, strArr, fArr);
        } else if (i10 != 2) {
            w(rectF, rectF2, f10, f11, strArr, fArr);
        } else {
            y(view, rectF, rectF2, f10, f11, strArr, fArr);
        }
    }

    /* access modifiers changed from: package-private */
    public void w(RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr) {
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float centerX2 = rectF2.centerX() - centerX;
        float centerY2 = rectF2.centerY() - centerY;
        String str = strArr[0];
        if (str != null) {
            float f12 = (f10 - centerX) / centerX2;
            if ("percentX".equals(str)) {
                fArr[0] = f12;
                fArr[1] = (f11 - centerY) / centerY2;
                return;
            }
            fArr[1] = f12;
            fArr[0] = (f11 - centerY) / centerY2;
            return;
        }
        strArr[0] = "percentX";
        fArr[0] = (f10 - centerX) / centerX2;
        strArr[1] = "percentY";
        fArr[1] = (f11 - centerY) / centerY2;
    }

    /* access modifiers changed from: package-private */
    public void x(RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr) {
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float centerX2 = rectF2.centerX() - centerX;
        float centerY2 = rectF2.centerY() - centerY;
        float hypot = (float) Math.hypot((double) centerX2, (double) centerY2);
        if (((double) hypot) < 1.0E-4d) {
            System.out.println("distance ~ 0");
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            return;
        }
        float f12 = centerX2 / hypot;
        float f13 = centerY2 / hypot;
        float f14 = f11 - centerY;
        float f15 = f10 - centerX;
        float f16 = ((f12 * f14) - (f15 * f13)) / hypot;
        float f17 = ((f12 * f15) + (f13 * f14)) / hypot;
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            strArr[1] = "percentY";
            fArr[0] = f17;
            fArr[1] = f16;
        } else if ("percentX".equals(str)) {
            fArr[0] = f17;
            fArr[1] = f16;
        }
    }

    /* access modifiers changed from: package-private */
    public void y(View view, RectF rectF, RectF rectF2, float f10, float f11, String[] strArr, float[] fArr) {
        rectF.centerX();
        rectF.centerY();
        rectF2.centerX();
        rectF2.centerY();
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        String str = strArr[0];
        if (str != null) {
            float f12 = f10 / ((float) width);
            if ("percentX".equals(str)) {
                fArr[0] = f12;
                fArr[1] = f11 / ((float) height);
                return;
            }
            fArr[1] = f12;
            fArr[0] = f11 / ((float) height);
            return;
        }
        strArr[0] = "percentX";
        fArr[0] = f10 / ((float) width);
        strArr[1] = "percentY";
        fArr[1] = f11 / ((float) height);
    }

    public void z(int i10) {
        this.O = i10;
    }
}
