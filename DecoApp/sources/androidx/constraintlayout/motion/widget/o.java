package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.b;
import androidx.constraintlayout.core.motion.utils.x;
import androidx.constraintlayout.motion.utils.c;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.motion.utils.e;
import androidx.constraintlayout.motion.utils.f;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

public class o {
    public static final int N = 0;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 3;
    public static final int R = 4;
    public static final int S = 5;
    public static final int T = 0;
    public static final int U = 1;
    public static final int V = 2;
    public static final int W = 3;
    public static final int X = 4;
    public static final int Y = 5;
    public static final int Z = 6;

    /* renamed from: a0  reason: collision with root package name */
    public static final int f7188a0 = 1;

    /* renamed from: b0  reason: collision with root package name */
    public static final int f7189b0 = 2;

    /* renamed from: c0  reason: collision with root package name */
    private static final String f7190c0 = "MotionController";

    /* renamed from: d0  reason: collision with root package name */
    private static final boolean f7191d0 = false;

    /* renamed from: e0  reason: collision with root package name */
    private static final boolean f7192e0 = false;

    /* renamed from: f0  reason: collision with root package name */
    static final int f7193f0 = 0;

    /* renamed from: g0  reason: collision with root package name */
    static final int f7194g0 = 1;

    /* renamed from: h0  reason: collision with root package name */
    static final int f7195h0 = 2;

    /* renamed from: i0  reason: collision with root package name */
    static final int f7196i0 = 3;

    /* renamed from: j0  reason: collision with root package name */
    static final int f7197j0 = 4;

    /* renamed from: k0  reason: collision with root package name */
    static final int f7198k0 = 5;

    /* renamed from: l0  reason: collision with root package name */
    private static final int f7199l0 = -1;

    /* renamed from: m0  reason: collision with root package name */
    private static final int f7200m0 = -2;

    /* renamed from: n0  reason: collision with root package name */
    private static final int f7201n0 = -3;
    private ArrayList<f> A = new ArrayList<>();
    private HashMap<String, f> B;
    private HashMap<String, d> C;
    private HashMap<String, c> D;
    private m[] E;
    private int F;
    private int G;
    private View H;
    private int I;
    private float J;
    private Interpolator K;
    private boolean L;
    String[] M;

    /* renamed from: a  reason: collision with root package name */
    Rect f7202a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    View f7203b;

    /* renamed from: c  reason: collision with root package name */
    int f7204c;

    /* renamed from: d  reason: collision with root package name */
    boolean f7205d = false;

    /* renamed from: e  reason: collision with root package name */
    String f7206e;

    /* renamed from: f  reason: collision with root package name */
    private int f7207f = -1;

    /* renamed from: g  reason: collision with root package name */
    private r f7208g = new r();

    /* renamed from: h  reason: collision with root package name */
    private r f7209h = new r();

    /* renamed from: i  reason: collision with root package name */
    private n f7210i = new n();

    /* renamed from: j  reason: collision with root package name */
    private n f7211j = new n();

    /* renamed from: k  reason: collision with root package name */
    private b[] f7212k;

    /* renamed from: l  reason: collision with root package name */
    private b f7213l;

    /* renamed from: m  reason: collision with root package name */
    float f7214m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    float f7215n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    float f7216o = 1.0f;

    /* renamed from: p  reason: collision with root package name */
    float f7217p;

    /* renamed from: q  reason: collision with root package name */
    float f7218q;

    /* renamed from: r  reason: collision with root package name */
    private int[] f7219r;

    /* renamed from: s  reason: collision with root package name */
    private double[] f7220s;

    /* renamed from: t  reason: collision with root package name */
    private double[] f7221t;

    /* renamed from: u  reason: collision with root package name */
    private String[] f7222u;

    /* renamed from: v  reason: collision with root package name */
    private int[] f7223v;

    /* renamed from: w  reason: collision with root package name */
    private int f7224w = 4;

    /* renamed from: x  reason: collision with root package name */
    private float[] f7225x = new float[4];

    /* renamed from: y  reason: collision with root package name */
    private ArrayList<r> f7226y = new ArrayList<>();

    /* renamed from: z  reason: collision with root package name */
    private float[] f7227z = new float[1];

    class a implements Interpolator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.core.motion.utils.d f7228a;

        a(androidx.constraintlayout.core.motion.utils.d dVar) {
            this.f7228a = dVar;
        }

        public float getInterpolation(float f10) {
            return (float) this.f7228a.a((double) f10);
        }
    }

    o(View view) {
        int i10 = f.f7006f;
        this.F = i10;
        this.G = i10;
        this.H = null;
        this.I = i10;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        Z(view);
    }

    private float D() {
        char c10;
        float f10;
        float[] fArr = new float[2];
        float f11 = 1.0f / ((float) 99);
        double d10 = 0.0d;
        double d11 = 0.0d;
        float f12 = 0.0f;
        int i10 = 0;
        while (i10 < 100) {
            float f13 = ((float) i10) * f11;
            double d12 = (double) f13;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f7208g.f7236a;
            Iterator<r> it2 = this.f7226y.iterator();
            float f14 = Float.NaN;
            float f15 = 0.0f;
            while (it2.hasNext()) {
                r next = it2.next();
                androidx.constraintlayout.core.motion.utils.d dVar2 = next.f7236a;
                if (dVar2 != null) {
                    float f16 = next.f7238c;
                    if (f16 < f13) {
                        dVar = dVar2;
                        f15 = f16;
                    } else if (Float.isNaN(f14)) {
                        f14 = next.f7238c;
                    }
                }
            }
            if (dVar != null) {
                if (Float.isNaN(f14)) {
                    f14 = 1.0f;
                }
                float f17 = f14 - f15;
                d12 = (double) ((((float) dVar.a((double) ((f13 - f15) / f17))) * f17) + f15);
            }
            this.f7212k[0].d(d12, this.f7220s);
            float f18 = f12;
            int i11 = i10;
            this.f7208g.l(d12, this.f7219r, this.f7220s, fArr, 0);
            if (i11 > 0) {
                c10 = 0;
                f10 = (float) (((double) f18) + Math.hypot(d11 - ((double) fArr[1]), d10 - ((double) fArr[0])));
            } else {
                c10 = 0;
                f10 = f18;
            }
            d10 = (double) fArr[c10];
            i10 = i11 + 1;
            f12 = f10;
            d11 = (double) fArr[1];
        }
        return f12;
    }

    private void K(r rVar) {
        int binarySearch = Collections.binarySearch(this.f7226y, rVar);
        if (binarySearch == 0) {
            Log.e(f7190c0, " KeyPath position \"" + rVar.f7239d + "\" outside of range");
        }
        this.f7226y.add((-binarySearch) - 1, rVar);
    }

    private void O(r rVar) {
        rVar.y((float) ((int) this.f7203b.getX()), (float) ((int) this.f7203b.getY()), (float) this.f7203b.getWidth(), (float) this.f7203b.getHeight());
    }

    private float j(float f10, float[] fArr) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f13 = this.f7216o;
            if (((double) f13) != 1.0d) {
                float f14 = this.f7215n;
                if (f10 < f14) {
                    f10 = 0.0f;
                }
                if (f10 > f14 && ((double) f10) < 1.0d) {
                    f10 = Math.min((f10 - f14) * f13, 1.0f);
                }
            }
        }
        androidx.constraintlayout.core.motion.utils.d dVar = this.f7208g.f7236a;
        Iterator<r> it2 = this.f7226y.iterator();
        float f15 = Float.NaN;
        while (it2.hasNext()) {
            r next = it2.next();
            androidx.constraintlayout.core.motion.utils.d dVar2 = next.f7236a;
            if (dVar2 != null) {
                float f16 = next.f7238c;
                if (f16 < f10) {
                    dVar = dVar2;
                    f11 = f16;
                } else if (Float.isNaN(f15)) {
                    f15 = next.f7238c;
                }
            }
        }
        if (dVar != null) {
            if (!Float.isNaN(f15)) {
                f12 = f15;
            }
            float f17 = f12 - f11;
            double d10 = (double) ((f10 - f11) / f17);
            f10 = (((float) dVar.a(d10)) * f17) + f11;
            if (fArr != null) {
                fArr[0] = (float) dVar.b(d10);
            }
        }
        return f10;
    }

    private static Interpolator v(Context context, int i10, String str, int i11) {
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, i11);
        }
        if (i10 == -1) {
            return new a(androidx.constraintlayout.core.motion.utils.d.c(str));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    /* access modifiers changed from: package-private */
    public double[] A(double d10) {
        this.f7212k[0].d(d10, this.f7220s);
        b bVar = this.f7213l;
        if (bVar != null) {
            double[] dArr = this.f7220s;
            if (dArr.length > 0) {
                bVar.d(d10, dArr);
            }
        }
        return this.f7220s;
    }

    /* access modifiers changed from: package-private */
    public k B(int i10, int i11, float f10, float f11) {
        RectF rectF = new RectF();
        r rVar = this.f7208g;
        float f12 = rVar.f7240e;
        rectF.left = f12;
        float f13 = rVar.f7241f;
        rectF.top = f13;
        rectF.right = f12 + rVar.f7242g;
        rectF.bottom = f13 + rVar.f7243h;
        RectF rectF2 = new RectF();
        r rVar2 = this.f7209h;
        float f14 = rVar2.f7240e;
        rectF2.left = f14;
        float f15 = rVar2.f7241f;
        rectF2.top = f15;
        rectF2.right = f14 + rVar2.f7242g;
        rectF2.bottom = f15 + rVar2.f7243h;
        Iterator<f> it2 = this.A.iterator();
        while (it2.hasNext()) {
            f next = it2.next();
            if (next instanceof k) {
                k kVar = (k) next;
                if (kVar.r(i10, i11, rectF, rectF2, f10, f11)) {
                    return kVar;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void C(float f10, int i10, int i11, float f11, float f12, float[] fArr) {
        float j10 = j(f10, this.f7227z);
        HashMap<String, d> hashMap = this.C;
        c cVar = null;
        androidx.constraintlayout.core.motion.utils.o oVar = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, d> hashMap2 = this.C;
        androidx.constraintlayout.core.motion.utils.o oVar2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, d> hashMap3 = this.C;
        androidx.constraintlayout.core.motion.utils.o oVar3 = hashMap3 == null ? null : hashMap3.get(f.f7009i);
        HashMap<String, d> hashMap4 = this.C;
        androidx.constraintlayout.core.motion.utils.o oVar4 = hashMap4 == null ? null : hashMap4.get("scaleX");
        HashMap<String, d> hashMap5 = this.C;
        androidx.constraintlayout.core.motion.utils.o oVar5 = hashMap5 == null ? null : hashMap5.get("scaleY");
        HashMap<String, c> hashMap6 = this.D;
        c cVar2 = hashMap6 == null ? null : hashMap6.get("translationX");
        HashMap<String, c> hashMap7 = this.D;
        c cVar3 = hashMap7 == null ? null : hashMap7.get("translationY");
        HashMap<String, c> hashMap8 = this.D;
        c cVar4 = hashMap8 == null ? null : hashMap8.get(f.f7009i);
        HashMap<String, c> hashMap9 = this.D;
        c cVar5 = hashMap9 == null ? null : hashMap9.get("scaleX");
        HashMap<String, c> hashMap10 = this.D;
        if (hashMap10 != null) {
            cVar = hashMap10.get("scaleY");
        }
        x xVar = new x();
        xVar.b();
        xVar.d(oVar3, j10);
        xVar.h(oVar, oVar2, j10);
        xVar.f(oVar4, oVar5, j10);
        xVar.c(cVar4, j10);
        xVar.g(cVar2, cVar3, j10);
        xVar.e(cVar5, cVar, j10);
        b bVar = this.f7213l;
        if (bVar != null) {
            double[] dArr = this.f7220s;
            if (dArr.length > 0) {
                double d10 = (double) j10;
                bVar.d(d10, dArr);
                this.f7213l.g(d10, this.f7221t);
                this.f7208g.z(f11, f12, fArr, this.f7219r, this.f7221t, this.f7220s);
            }
            xVar.a(f11, f12, i10, i11, fArr);
            return;
        }
        int i12 = 0;
        if (this.f7212k != null) {
            double j11 = (double) j(j10, this.f7227z);
            this.f7212k[0].g(j11, this.f7221t);
            this.f7212k[0].d(j11, this.f7220s);
            float f13 = this.f7227z[0];
            while (true) {
                double[] dArr2 = this.f7221t;
                if (i12 < dArr2.length) {
                    dArr2[i12] = dArr2[i12] * ((double) f13);
                    i12++;
                } else {
                    float f14 = f11;
                    float f15 = f12;
                    this.f7208g.z(f14, f15, fArr, this.f7219r, dArr2, this.f7220s);
                    xVar.a(f14, f15, i10, i11, fArr);
                    return;
                }
            }
        } else {
            r rVar = this.f7209h;
            float f16 = rVar.f7240e;
            r rVar2 = this.f7208g;
            float f17 = f16 - rVar2.f7240e;
            float f18 = rVar.f7241f - rVar2.f7241f;
            c cVar6 = cVar5;
            float f19 = (rVar.f7243h - rVar2.f7243h) + f18;
            fArr[0] = (f17 * (1.0f - f11)) + (((rVar.f7242g - rVar2.f7242g) + f17) * f11);
            fArr[1] = (f18 * (1.0f - f12)) + (f19 * f12);
            xVar.b();
            xVar.d(oVar3, j10);
            xVar.h(oVar, oVar2, j10);
            xVar.f(oVar4, oVar5, j10);
            xVar.c(cVar4, j10);
            xVar.g(cVar2, cVar3, j10);
            xVar.e(cVar6, cVar, j10);
            xVar.a(f11, f12, i10, i11, fArr);
        }
    }

    public float E() {
        return this.f7208g.f7243h;
    }

    public float F() {
        return this.f7208g.f7242g;
    }

    public float G() {
        return this.f7208g.f7240e;
    }

    public float H() {
        return this.f7208g.f7241f;
    }

    public int I() {
        return this.G;
    }

    public View J() {
        return this.f7203b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v59, resolved type: androidx.constraintlayout.motion.utils.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: androidx.constraintlayout.motion.utils.f$d} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean L(android.view.View r21, float r22, long r23, androidx.constraintlayout.core.motion.utils.g r25) {
        /*
            r20 = this;
            r0 = r20
            r11 = r21
            r1 = 0
            r2 = r22
            float r2 = r0.j(r2, r1)
            int r3 = r0.I
            int r4 = androidx.constraintlayout.motion.widget.f.f7006f
            r13 = 1065353216(0x3f800000, float:1.0)
            if (r3 == r4) goto L_0x0042
            float r3 = (float) r3
            float r3 = r13 / r3
            float r4 = r2 / r3
            double r4 = (double) r4
            double r4 = java.lang.Math.floor(r4)
            float r4 = (float) r4
            float r4 = r4 * r3
            float r2 = r2 % r3
            float r2 = r2 / r3
            float r5 = r0.J
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L_0x002d
            float r5 = r0.J
            float r2 = r2 + r5
            float r2 = r2 % r13
        L_0x002d:
            android.view.animation.Interpolator r5 = r0.K
            if (r5 == 0) goto L_0x0036
            float r2 = r5.getInterpolation(r2)
            goto L_0x0040
        L_0x0036:
            double r5 = (double) r2
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x003f
            r2 = r13
            goto L_0x0040
        L_0x003f:
            r2 = 0
        L_0x0040:
            float r2 = r2 * r3
            float r2 = r2 + r4
        L_0x0042:
            r14 = r2
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r2 = r0.C
            if (r2 == 0) goto L_0x005f
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        L_0x004f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x005f
            java.lang.Object r3 = r2.next()
            androidx.constraintlayout.motion.utils.d r3 = (androidx.constraintlayout.motion.utils.d) r3
            r3.m(r11, r14)
            goto L_0x004f
        L_0x005f:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.f> r2 = r0.B
            r15 = 0
            if (r2 == 0) goto L_0x0093
            java.util.Collection r2 = r2.values()
            java.util.Iterator r7 = r2.iterator()
            r8 = r1
            r9 = r15
        L_0x006e:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L_0x008f
            java.lang.Object r1 = r7.next()
            androidx.constraintlayout.motion.utils.f r1 = (androidx.constraintlayout.motion.utils.f) r1
            boolean r2 = r1 instanceof androidx.constraintlayout.motion.utils.f.d
            if (r2 == 0) goto L_0x0082
            r8 = r1
            androidx.constraintlayout.motion.utils.f$d r8 = (androidx.constraintlayout.motion.utils.f.d) r8
            goto L_0x006e
        L_0x0082:
            r2 = r21
            r3 = r14
            r4 = r23
            r6 = r25
            boolean r1 = r1.j(r2, r3, r4, r6)
            r9 = r9 | r1
            goto L_0x006e
        L_0x008f:
            r16 = r9
            r9 = r8
            goto L_0x0096
        L_0x0093:
            r9 = r1
            r16 = r15
        L_0x0096:
            androidx.constraintlayout.core.motion.utils.b[] r1 = r0.f7212k
            r10 = 1
            if (r1 == 0) goto L_0x01ec
            r1 = r1[r15]
            double r7 = (double) r14
            double[] r2 = r0.f7220s
            r1.d(r7, r2)
            androidx.constraintlayout.core.motion.utils.b[] r1 = r0.f7212k
            r1 = r1[r15]
            double[] r2 = r0.f7221t
            r1.g(r7, r2)
            androidx.constraintlayout.core.motion.utils.b r1 = r0.f7213l
            if (r1 == 0) goto L_0x00bf
            double[] r2 = r0.f7220s
            int r3 = r2.length
            if (r3 <= 0) goto L_0x00bf
            r1.d(r7, r2)
            androidx.constraintlayout.core.motion.utils.b r1 = r0.f7213l
            double[] r2 = r0.f7221t
            r1.g(r7, r2)
        L_0x00bf:
            boolean r1 = r0.L
            if (r1 != 0) goto L_0x00df
            androidx.constraintlayout.motion.widget.r r1 = r0.f7208g
            int[] r4 = r0.f7219r
            double[] r5 = r0.f7220s
            double[] r6 = r0.f7221t
            r17 = 0
            boolean r3 = r0.f7205d
            r2 = r14
            r18 = r3
            r3 = r21
            r12 = r7
            r7 = r17
            r8 = r18
            r1.A(r2, r3, r4, r5, r6, r7, r8)
            r0.f7205d = r15
            goto L_0x00e0
        L_0x00df:
            r12 = r7
        L_0x00e0:
            int r1 = r0.G
            int r2 = androidx.constraintlayout.motion.widget.f.f7006f
            if (r1 == r2) goto L_0x0142
            android.view.View r1 = r0.H
            if (r1 != 0) goto L_0x00f8
            android.view.ViewParent r1 = r21.getParent()
            android.view.View r1 = (android.view.View) r1
            int r2 = r0.G
            android.view.View r1 = r1.findViewById(r2)
            r0.H = r1
        L_0x00f8:
            android.view.View r1 = r0.H
            if (r1 == 0) goto L_0x0142
            int r1 = r1.getTop()
            android.view.View r2 = r0.H
            int r2 = r2.getBottom()
            int r1 = r1 + r2
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            android.view.View r3 = r0.H
            int r3 = r3.getLeft()
            android.view.View r4 = r0.H
            int r4 = r4.getRight()
            int r3 = r3 + r4
            float r3 = (float) r3
            float r3 = r3 / r2
            int r2 = r21.getRight()
            int r4 = r21.getLeft()
            int r2 = r2 - r4
            if (r2 <= 0) goto L_0x0142
            int r2 = r21.getBottom()
            int r4 = r21.getTop()
            int r2 = r2 - r4
            if (r2 <= 0) goto L_0x0142
            int r2 = r21.getLeft()
            float r2 = (float) r2
            float r3 = r3 - r2
            int r2 = r21.getTop()
            float r2 = (float) r2
            float r1 = r1 - r2
            r11.setPivotX(r3)
            r11.setPivotY(r1)
        L_0x0142:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r1 = r0.C
            if (r1 == 0) goto L_0x0170
            java.util.Collection r1 = r1.values()
            java.util.Iterator r8 = r1.iterator()
        L_0x014e:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x0170
            java.lang.Object r1 = r8.next()
            androidx.constraintlayout.core.motion.utils.o r1 = (androidx.constraintlayout.core.motion.utils.o) r1
            boolean r2 = r1 instanceof androidx.constraintlayout.motion.utils.d.C0048d
            if (r2 == 0) goto L_0x014e
            double[] r2 = r0.f7221t
            int r3 = r2.length
            if (r3 <= r10) goto L_0x014e
            androidx.constraintlayout.motion.utils.d$d r1 = (androidx.constraintlayout.motion.utils.d.C0048d) r1
            r4 = r2[r15]
            r6 = r2[r10]
            r2 = r21
            r3 = r14
            r1.n(r2, r3, r4, r6)
            goto L_0x014e
        L_0x0170:
            if (r9 == 0) goto L_0x018d
            double[] r1 = r0.f7221t
            r7 = r1[r15]
            r17 = r1[r10]
            r1 = r9
            r2 = r21
            r3 = r25
            r4 = r14
            r5 = r23
            r19 = r10
            r9 = r17
            boolean r1 = r1.k(r2, r3, r4, r5, r7, r9)
            r1 = r16 | r1
            r16 = r1
            goto L_0x018f
        L_0x018d:
            r19 = r10
        L_0x018f:
            r10 = r19
        L_0x0191:
            androidx.constraintlayout.core.motion.utils.b[] r1 = r0.f7212k
            int r2 = r1.length
            if (r10 >= r2) goto L_0x01b5
            r1 = r1[r10]
            float[] r2 = r0.f7225x
            r1.e(r12, r2)
            androidx.constraintlayout.motion.widget.r r1 = r0.f7208g
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r1 = r1.f7250o
            java.lang.String[] r2 = r0.f7222u
            int r3 = r10 + -1
            r2 = r2[r3]
            java.lang.Object r1 = r1.get(r2)
            androidx.constraintlayout.widget.ConstraintAttribute r1 = (androidx.constraintlayout.widget.ConstraintAttribute) r1
            float[] r2 = r0.f7225x
            androidx.constraintlayout.motion.utils.a.b(r1, r11, r2)
            int r10 = r10 + 1
            goto L_0x0191
        L_0x01b5:
            androidx.constraintlayout.motion.widget.n r1 = r0.f7210i
            int r2 = r1.f7163b
            if (r2 != 0) goto L_0x01da
            r2 = 0
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x01c6
        L_0x01c0:
            int r1 = r1.f7164c
            r11.setVisibility(r1)
            goto L_0x01da
        L_0x01c6:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x01cf
            androidx.constraintlayout.motion.widget.n r1 = r0.f7211j
            goto L_0x01c0
        L_0x01cf:
            androidx.constraintlayout.motion.widget.n r2 = r0.f7211j
            int r2 = r2.f7164c
            int r1 = r1.f7164c
            if (r2 == r1) goto L_0x01da
            r11.setVisibility(r15)
        L_0x01da:
            androidx.constraintlayout.motion.widget.m[] r1 = r0.E
            if (r1 == 0) goto L_0x023c
            r1 = r15
        L_0x01df:
            androidx.constraintlayout.motion.widget.m[] r2 = r0.E
            int r3 = r2.length
            if (r1 >= r3) goto L_0x023c
            r2 = r2[r1]
            r2.A(r14, r11)
            int r1 = r1 + 1
            goto L_0x01df
        L_0x01ec:
            r19 = r10
            androidx.constraintlayout.motion.widget.r r1 = r0.f7208g
            float r2 = r1.f7240e
            androidx.constraintlayout.motion.widget.r r3 = r0.f7209h
            float r4 = r3.f7240e
            float r4 = r4 - r2
            float r4 = r4 * r14
            float r2 = r2 + r4
            float r4 = r1.f7241f
            float r5 = r3.f7241f
            float r5 = r5 - r4
            float r5 = r5 * r14
            float r4 = r4 + r5
            float r5 = r1.f7242g
            float r6 = r3.f7242g
            float r7 = r6 - r5
            float r7 = r7 * r14
            float r7 = r7 + r5
            float r1 = r1.f7243h
            float r3 = r3.f7243h
            float r8 = r3 - r1
            float r8 = r8 * r14
            float r8 = r8 + r1
            r9 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r9
            int r10 = (int) r2
            float r4 = r4 + r9
            int r9 = (int) r4
            float r2 = r2 + r7
            int r2 = (int) r2
            float r4 = r4 + r8
            int r4 = (int) r4
            int r7 = r2 - r10
            int r8 = r4 - r9
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x022a
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x022a
            boolean r1 = r0.f7205d
            if (r1 == 0) goto L_0x0239
        L_0x022a:
            r1 = 1073741824(0x40000000, float:2.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r1)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r1)
            r11.measure(r3, r1)
            r0.f7205d = r15
        L_0x0239:
            r11.layout(r10, r9, r2, r4)
        L_0x023c:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.c> r1 = r0.D
            if (r1 == 0) goto L_0x026b
            java.util.Collection r1 = r1.values()
            java.util.Iterator r8 = r1.iterator()
        L_0x0248:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x026b
            java.lang.Object r1 = r8.next()
            androidx.constraintlayout.motion.utils.c r1 = (androidx.constraintlayout.motion.utils.c) r1
            boolean r2 = r1 instanceof androidx.constraintlayout.motion.utils.c.d
            if (r2 == 0) goto L_0x0267
            androidx.constraintlayout.motion.utils.c$d r1 = (androidx.constraintlayout.motion.utils.c.d) r1
            double[] r2 = r0.f7221t
            r4 = r2[r15]
            r6 = r2[r19]
            r2 = r21
            r3 = r14
            r1.n(r2, r3, r4, r6)
            goto L_0x0248
        L_0x0267:
            r1.m(r11, r14)
            goto L_0x0248
        L_0x026b:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.o.L(android.view.View, float, long, androidx.constraintlayout.core.motion.utils.g):boolean");
    }

    /* access modifiers changed from: package-private */
    public String M() {
        return this.f7203b.getContext().getResources().getResourceEntryName(this.f7203b.getId());
    }

    /* access modifiers changed from: package-private */
    public void N(View view, k kVar, float f10, float f11, String[] strArr, float[] fArr) {
        RectF rectF = new RectF();
        r rVar = this.f7208g;
        float f12 = rVar.f7240e;
        rectF.left = f12;
        float f13 = rVar.f7241f;
        rectF.top = f13;
        rectF.right = f12 + rVar.f7242g;
        rectF.bottom = f13 + rVar.f7243h;
        RectF rectF2 = new RectF();
        r rVar2 = this.f7209h;
        float f14 = rVar2.f7240e;
        rectF2.left = f14;
        float f15 = rVar2.f7241f;
        rectF2.top = f15;
        rectF2.right = f14 + rVar2.f7242g;
        rectF2.bottom = f15 + rVar2.f7243h;
        kVar.s(view, rectF, rectF2, f10, f11, strArr, fArr);
    }

    public void P() {
        this.f7205d = true;
    }

    /* access modifiers changed from: package-private */
    public void Q(Rect rect, Rect rect2, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        if (i10 != 1) {
            if (i10 == 2) {
                i16 = rect.left + rect.right;
                i15 = rect.top;
                i17 = rect.bottom;
            } else if (i10 == 3) {
                i14 = rect.left + rect.right;
                i13 = ((rect.height() / 2) + rect.top) - (i14 / 2);
            } else if (i10 == 4) {
                i16 = rect.left + rect.right;
                i15 = rect.bottom;
                i17 = rect.top;
            } else {
                return;
            }
            rect2.left = i11 - (((i15 + i17) + rect.width()) / 2);
            rect2.top = (i16 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
        }
        i14 = rect.left + rect.right;
        i13 = ((rect.top + rect.bottom) - rect.width()) / 2;
        rect2.left = i13;
        rect2.top = i12 - ((i14 + rect.height()) / 2);
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    /* access modifiers changed from: package-private */
    public void R(View view) {
        r rVar = this.f7208g;
        rVar.f7238c = 0.0f;
        rVar.f7239d = 0.0f;
        this.L = true;
        rVar.y(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
        this.f7209h.y(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
        this.f7210i.u(view);
        this.f7211j.u(view);
    }

    public void S(int i10) {
        this.f7208g.f7237b = i10;
    }

    /* access modifiers changed from: package-private */
    public void T(Rect rect, androidx.constraintlayout.widget.c cVar, int i10, int i11) {
        int i12 = cVar.f7802d;
        if (i12 != 0) {
            Q(rect, this.f7202a, i12, i10, i11);
            rect = this.f7202a;
        }
        r rVar = this.f7209h;
        rVar.f7238c = 1.0f;
        rVar.f7239d = 1.0f;
        O(rVar);
        this.f7209h.y((float) rect.left, (float) rect.top, (float) rect.width(), (float) rect.height());
        this.f7209h.a(cVar.q0(this.f7204c));
        this.f7211j.t(rect, cVar, i12, this.f7204c);
    }

    public void U(int i10) {
        this.F = i10;
    }

    /* access modifiers changed from: package-private */
    public void V(View view) {
        r rVar = this.f7208g;
        rVar.f7238c = 0.0f;
        rVar.f7239d = 0.0f;
        rVar.y(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
        this.f7210i.u(view);
    }

    /* access modifiers changed from: package-private */
    public void W(Rect rect, androidx.constraintlayout.widget.c cVar, int i10, int i11) {
        int i12 = cVar.f7802d;
        if (i12 != 0) {
            Q(rect, this.f7202a, i12, i10, i11);
        }
        r rVar = this.f7208g;
        rVar.f7238c = 0.0f;
        rVar.f7239d = 0.0f;
        O(rVar);
        this.f7208g.y((float) rect.left, (float) rect.top, (float) rect.width(), (float) rect.height());
        c.a q02 = cVar.q0(this.f7204c);
        this.f7208g.a(q02);
        this.f7214m = q02.f7809d.f7926g;
        this.f7210i.t(rect, cVar, i12, this.f7204c);
        this.G = q02.f7811f.f7959i;
        c.C0052c cVar2 = q02.f7809d;
        this.I = cVar2.f7930k;
        this.J = cVar2.f7929j;
        Context context = this.f7203b.getContext();
        c.C0052c cVar3 = q02.f7809d;
        this.K = v(context, cVar3.f7932m, cVar3.f7931l, cVar3.f7933n);
    }

    public void X(e eVar, View view, int i10, int i11, int i12) {
        int i13;
        r rVar = this.f7208g;
        rVar.f7238c = 0.0f;
        rVar.f7239d = 0.0f;
        Rect rect = new Rect();
        if (i10 != 1) {
            if (i10 == 2) {
                int i14 = eVar.f6871b + eVar.f6873d;
                rect.left = i12 - (((eVar.f6872c + eVar.f6874e) + eVar.c()) / 2);
                i13 = (i14 - eVar.b()) / 2;
            }
            this.f7208g.y((float) rect.left, (float) rect.top, (float) rect.width(), (float) rect.height());
            this.f7210i.s(rect, view, i10, eVar.f6870a);
        }
        int i15 = eVar.f6871b + eVar.f6873d;
        rect.left = ((eVar.f6872c + eVar.f6874e) - eVar.c()) / 2;
        i13 = i11 - ((i15 + eVar.b()) / 2);
        rect.top = i13;
        rect.right = rect.left + eVar.c();
        rect.bottom = rect.top + eVar.b();
        this.f7208g.y((float) rect.left, (float) rect.top, (float) rect.width(), (float) rect.height());
        this.f7210i.s(rect, view, i10, eVar.f6870a);
    }

    public void Y(int i10) {
        this.G = i10;
        this.H = null;
    }

    public void Z(View view) {
        this.f7203b = view;
        this.f7204c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.f7206e = ((ConstraintLayout.b) layoutParams).a();
        }
    }

    public void a(f fVar) {
        this.A.add(fVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:61:0x014f, code lost:
        r11 = (java.lang.Integer) r4.get(r7);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a0(int r17, int r18, float r19, long r20) {
        /*
            r16 = this;
            r0 = r16
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            int r5 = r0.F
            int r6 = androidx.constraintlayout.motion.widget.f.f7006f
            if (r5 == r6) goto L_0x0025
            androidx.constraintlayout.motion.widget.r r6 = r0.f7208g
            r6.f7246k = r5
        L_0x0025:
            androidx.constraintlayout.motion.widget.n r5 = r0.f7210i
            androidx.constraintlayout.motion.widget.n r6 = r0.f7211j
            r5.j(r6, r2)
            java.util.ArrayList<androidx.constraintlayout.motion.widget.f> r5 = r0.A
            if (r5 == 0) goto L_0x008a
            java.util.Iterator r5 = r5.iterator()
            r7 = 0
        L_0x0035:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L_0x008b
            java.lang.Object r8 = r5.next()
            androidx.constraintlayout.motion.widget.f r8 = (androidx.constraintlayout.motion.widget.f) r8
            boolean r9 = r8 instanceof androidx.constraintlayout.motion.widget.j
            if (r9 == 0) goto L_0x0062
            androidx.constraintlayout.motion.widget.j r8 = (androidx.constraintlayout.motion.widget.j) r8
            androidx.constraintlayout.motion.widget.r r9 = new androidx.constraintlayout.motion.widget.r
            androidx.constraintlayout.motion.widget.r r14 = r0.f7208g
            androidx.constraintlayout.motion.widget.r r15 = r0.f7209h
            r10 = r9
            r11 = r17
            r12 = r18
            r13 = r8
            r10.<init>(r11, r12, r13, r14, r15)
            r0.K(r9)
            int r8 = r8.D
            int r9 = androidx.constraintlayout.motion.widget.f.f7006f
            if (r8 == r9) goto L_0x0035
            r0.f7207f = r8
            goto L_0x0035
        L_0x0062:
            boolean r9 = r8 instanceof androidx.constraintlayout.motion.widget.h
            if (r9 == 0) goto L_0x006a
            r8.d(r3)
            goto L_0x0035
        L_0x006a:
            boolean r9 = r8 instanceof androidx.constraintlayout.motion.widget.l
            if (r9 == 0) goto L_0x0072
            r8.d(r1)
            goto L_0x0035
        L_0x0072:
            boolean r9 = r8 instanceof androidx.constraintlayout.motion.widget.m
            if (r9 == 0) goto L_0x0083
            if (r7 != 0) goto L_0x007d
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x007d:
            androidx.constraintlayout.motion.widget.m r8 = (androidx.constraintlayout.motion.widget.m) r8
            r7.add(r8)
            goto L_0x0035
        L_0x0083:
            r8.i(r4)
            r8.d(r2)
            goto L_0x0035
        L_0x008a:
            r7 = 0
        L_0x008b:
            r5 = 0
            if (r7 == 0) goto L_0x0098
            androidx.constraintlayout.motion.widget.m[] r8 = new androidx.constraintlayout.motion.widget.m[r5]
            java.lang.Object[] r7 = r7.toArray(r8)
            androidx.constraintlayout.motion.widget.m[] r7 = (androidx.constraintlayout.motion.widget.m[]) r7
            r0.E = r7
        L_0x0098:
            boolean r7 = r2.isEmpty()
            java.lang.String r8 = ","
            java.lang.String r9 = "CUSTOM,"
            r10 = 1
            if (r7 != 0) goto L_0x016b
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r0.C = r7
            java.util.Iterator r7 = r2.iterator()
        L_0x00ae:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L_0x0105
            java.lang.Object r11 = r7.next()
            java.lang.String r11 = (java.lang.String) r11
            boolean r12 = r11.startsWith(r9)
            if (r12 == 0) goto L_0x00f5
            android.util.SparseArray r12 = new android.util.SparseArray
            r12.<init>()
            java.lang.String[] r13 = r11.split(r8)
            r13 = r13[r10]
            java.util.ArrayList<androidx.constraintlayout.motion.widget.f> r14 = r0.A
            java.util.Iterator r14 = r14.iterator()
        L_0x00d1:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L_0x00f0
            java.lang.Object r15 = r14.next()
            androidx.constraintlayout.motion.widget.f r15 = (androidx.constraintlayout.motion.widget.f) r15
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r6 = r15.f7031e
            if (r6 != 0) goto L_0x00e2
            goto L_0x00d1
        L_0x00e2:
            java.lang.Object r6 = r6.get(r13)
            androidx.constraintlayout.widget.ConstraintAttribute r6 = (androidx.constraintlayout.widget.ConstraintAttribute) r6
            if (r6 == 0) goto L_0x00d1
            int r15 = r15.f7027a
            r12.append(r15, r6)
            goto L_0x00d1
        L_0x00f0:
            androidx.constraintlayout.motion.utils.d r6 = androidx.constraintlayout.motion.utils.d.k(r11, r12)
            goto L_0x00f9
        L_0x00f5:
            androidx.constraintlayout.motion.utils.d r6 = androidx.constraintlayout.motion.utils.d.l(r11)
        L_0x00f9:
            if (r6 != 0) goto L_0x00fc
            goto L_0x00ae
        L_0x00fc:
            r6.i(r11)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r12 = r0.C
            r12.put(r11, r6)
            goto L_0x00ae
        L_0x0105:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.f> r6 = r0.A
            if (r6 == 0) goto L_0x0123
            java.util.Iterator r6 = r6.iterator()
        L_0x010d:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0123
            java.lang.Object r7 = r6.next()
            androidx.constraintlayout.motion.widget.f r7 = (androidx.constraintlayout.motion.widget.f) r7
            boolean r11 = r7 instanceof androidx.constraintlayout.motion.widget.g
            if (r11 == 0) goto L_0x010d
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r11 = r0.C
            r7.a(r11)
            goto L_0x010d
        L_0x0123:
            androidx.constraintlayout.motion.widget.n r6 = r0.f7210i
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r7 = r0.C
            r6.a(r7, r5)
            androidx.constraintlayout.motion.widget.n r6 = r0.f7211j
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r7 = r0.C
            r11 = 100
            r6.a(r7, r11)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r6 = r0.C
            java.util.Set r6 = r6.keySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x013d:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x016b
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r11 = r4.containsKey(r7)
            if (r11 == 0) goto L_0x015c
            java.lang.Object r11 = r4.get(r7)
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto L_0x015c
            int r11 = r11.intValue()
            goto L_0x015d
        L_0x015c:
            r11 = r5
        L_0x015d:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r12 = r0.C
            java.lang.Object r7 = r12.get(r7)
            androidx.constraintlayout.core.motion.utils.o r7 = (androidx.constraintlayout.core.motion.utils.o) r7
            if (r7 == 0) goto L_0x013d
            r7.j(r11)
            goto L_0x013d
        L_0x016b:
            boolean r6 = r1.isEmpty()
            if (r6 != 0) goto L_0x0238
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.f> r6 = r0.B
            if (r6 != 0) goto L_0x017c
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            r0.B = r6
        L_0x017c:
            java.util.Iterator r1 = r1.iterator()
        L_0x0180:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x01e4
            java.lang.Object r6 = r1.next()
            java.lang.String r6 = (java.lang.String) r6
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.f> r7 = r0.B
            boolean r7 = r7.containsKey(r6)
            if (r7 == 0) goto L_0x0195
            goto L_0x0180
        L_0x0195:
            boolean r7 = r6.startsWith(r9)
            if (r7 == 0) goto L_0x01d2
            android.util.SparseArray r7 = new android.util.SparseArray
            r7.<init>()
            java.lang.String[] r11 = r6.split(r8)
            r11 = r11[r10]
            java.util.ArrayList<androidx.constraintlayout.motion.widget.f> r12 = r0.A
            java.util.Iterator r12 = r12.iterator()
        L_0x01ac:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L_0x01cb
            java.lang.Object r13 = r12.next()
            androidx.constraintlayout.motion.widget.f r13 = (androidx.constraintlayout.motion.widget.f) r13
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r14 = r13.f7031e
            if (r14 != 0) goto L_0x01bd
            goto L_0x01ac
        L_0x01bd:
            java.lang.Object r14 = r14.get(r11)
            androidx.constraintlayout.widget.ConstraintAttribute r14 = (androidx.constraintlayout.widget.ConstraintAttribute) r14
            if (r14 == 0) goto L_0x01ac
            int r13 = r13.f7027a
            r7.append(r13, r14)
            goto L_0x01ac
        L_0x01cb:
            androidx.constraintlayout.motion.utils.f r7 = androidx.constraintlayout.motion.utils.f.h(r6, r7)
            r11 = r20
            goto L_0x01d8
        L_0x01d2:
            r11 = r20
            androidx.constraintlayout.motion.utils.f r7 = androidx.constraintlayout.motion.utils.f.i(r6, r11)
        L_0x01d8:
            if (r7 != 0) goto L_0x01db
            goto L_0x0180
        L_0x01db:
            r7.e(r6)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.f> r13 = r0.B
            r13.put(r6, r7)
            goto L_0x0180
        L_0x01e4:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.f> r1 = r0.A
            if (r1 == 0) goto L_0x0204
            java.util.Iterator r1 = r1.iterator()
        L_0x01ec:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x0204
            java.lang.Object r6 = r1.next()
            androidx.constraintlayout.motion.widget.f r6 = (androidx.constraintlayout.motion.widget.f) r6
            boolean r7 = r6 instanceof androidx.constraintlayout.motion.widget.l
            if (r7 == 0) goto L_0x01ec
            androidx.constraintlayout.motion.widget.l r6 = (androidx.constraintlayout.motion.widget.l) r6
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.f> r7 = r0.B
            r6.W(r7)
            goto L_0x01ec
        L_0x0204:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.f> r1 = r0.B
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x020e:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x0238
            java.lang.Object r6 = r1.next()
            java.lang.String r6 = (java.lang.String) r6
            boolean r7 = r4.containsKey(r6)
            if (r7 == 0) goto L_0x022b
            java.lang.Object r7 = r4.get(r6)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            goto L_0x022c
        L_0x022b:
            r7 = r5
        L_0x022c:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.f> r8 = r0.B
            java.lang.Object r6 = r8.get(r6)
            androidx.constraintlayout.motion.utils.f r6 = (androidx.constraintlayout.motion.utils.f) r6
            r6.f(r7)
            goto L_0x020e
        L_0x0238:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r> r1 = r0.f7226y
            int r1 = r1.size()
            r4 = 2
            int r1 = r1 + r4
            androidx.constraintlayout.motion.widget.r[] r6 = new androidx.constraintlayout.motion.widget.r[r1]
            androidx.constraintlayout.motion.widget.r r7 = r0.f7208g
            r6[r5] = r7
            int r7 = r1 + -1
            androidx.constraintlayout.motion.widget.r r8 = r0.f7209h
            r6[r7] = r8
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r> r7 = r0.f7226y
            int r7 = r7.size()
            if (r7 <= 0) goto L_0x025b
            int r7 = r0.f7207f
            r8 = -1
            if (r7 != r8) goto L_0x025b
            r0.f7207f = r5
        L_0x025b:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.r> r7 = r0.f7226y
            java.util.Iterator r7 = r7.iterator()
            r8 = r10
        L_0x0262:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L_0x0274
            java.lang.Object r11 = r7.next()
            androidx.constraintlayout.motion.widget.r r11 = (androidx.constraintlayout.motion.widget.r) r11
            int r12 = r8 + 1
            r6[r8] = r11
            r8 = r12
            goto L_0x0262
        L_0x0274:
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
            androidx.constraintlayout.motion.widget.r r8 = r0.f7209h
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r8 = r8.f7250o
            java.util.Set r8 = r8.keySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x0285:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto L_0x02b4
            java.lang.Object r11 = r8.next()
            java.lang.String r11 = (java.lang.String) r11
            androidx.constraintlayout.motion.widget.r r12 = r0.f7208g
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r12 = r12.f7250o
            boolean r12 = r12.containsKey(r11)
            if (r12 == 0) goto L_0x0285
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r9)
            r12.append(r11)
            java.lang.String r12 = r12.toString()
            boolean r12 = r2.contains(r12)
            if (r12 != 0) goto L_0x0285
            r7.add(r11)
            goto L_0x0285
        L_0x02b4:
            java.lang.String[] r2 = new java.lang.String[r5]
            java.lang.Object[] r2 = r7.toArray(r2)
            java.lang.String[] r2 = (java.lang.String[]) r2
            r0.f7222u = r2
            int r2 = r2.length
            int[] r2 = new int[r2]
            r0.f7223v = r2
            r2 = r5
        L_0x02c4:
            java.lang.String[] r7 = r0.f7222u
            int r8 = r7.length
            if (r2 >= r8) goto L_0x02fa
            r7 = r7[r2]
            int[] r8 = r0.f7223v
            r8[r2] = r5
            r8 = r5
        L_0x02d0:
            if (r8 >= r1) goto L_0x02f7
            r9 = r6[r8]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r9 = r9.f7250o
            boolean r9 = r9.containsKey(r7)
            if (r9 == 0) goto L_0x02f4
            r9 = r6[r8]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r9 = r9.f7250o
            java.lang.Object r9 = r9.get(r7)
            androidx.constraintlayout.widget.ConstraintAttribute r9 = (androidx.constraintlayout.widget.ConstraintAttribute) r9
            if (r9 == 0) goto L_0x02f4
            int[] r7 = r0.f7223v
            r8 = r7[r2]
            int r9 = r9.p()
            int r8 = r8 + r9
            r7[r2] = r8
            goto L_0x02f7
        L_0x02f4:
            int r8 = r8 + 1
            goto L_0x02d0
        L_0x02f7:
            int r2 = r2 + 1
            goto L_0x02c4
        L_0x02fa:
            r2 = r6[r5]
            int r2 = r2.f7246k
            int r8 = androidx.constraintlayout.motion.widget.f.f7006f
            if (r2 == r8) goto L_0x0304
            r2 = r10
            goto L_0x0305
        L_0x0304:
            r2 = r5
        L_0x0305:
            int r7 = r7.length
            r8 = 18
            int r8 = r8 + r7
            boolean[] r7 = new boolean[r8]
            r9 = r10
        L_0x030c:
            if (r9 >= r1) goto L_0x031c
            r11 = r6[r9]
            int r12 = r9 + -1
            r12 = r6[r12]
            java.lang.String[] r13 = r0.f7222u
            r11.h(r12, r7, r13, r2)
            int r9 = r9 + 1
            goto L_0x030c
        L_0x031c:
            r9 = r5
            r2 = r10
        L_0x031e:
            if (r2 >= r8) goto L_0x0329
            boolean r11 = r7[r2]
            if (r11 == 0) goto L_0x0326
            int r9 = r9 + 1
        L_0x0326:
            int r2 = r2 + 1
            goto L_0x031e
        L_0x0329:
            int[] r2 = new int[r9]
            r0.f7219r = r2
            int r2 = java.lang.Math.max(r4, r9)
            double[] r9 = new double[r2]
            r0.f7220s = r9
            double[] r2 = new double[r2]
            r0.f7221t = r2
            r9 = r5
            r2 = r10
        L_0x033b:
            if (r2 >= r8) goto L_0x034b
            boolean r11 = r7[r2]
            if (r11 == 0) goto L_0x0348
            int[] r11 = r0.f7219r
            int r12 = r9 + 1
            r11[r9] = r2
            r9 = r12
        L_0x0348:
            int r2 = r2 + 1
            goto L_0x033b
        L_0x034b:
            int[] r2 = r0.f7219r
            int r2 = r2.length
            int[] r7 = new int[r4]
            r7[r10] = r2
            r7[r5] = r1
            java.lang.Class r2 = java.lang.Double.TYPE
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r2, r7)
            double[][] r2 = (double[][]) r2
            double[] r7 = new double[r1]
            r8 = r5
        L_0x035f:
            if (r8 >= r1) goto L_0x0374
            r9 = r6[r8]
            r11 = r2[r8]
            int[] r12 = r0.f7219r
            r9.j(r11, r12)
            r9 = r6[r8]
            float r9 = r9.f7238c
            double r11 = (double) r9
            r7[r8] = r11
            int r8 = r8 + 1
            goto L_0x035f
        L_0x0374:
            r8 = r5
        L_0x0375:
            int[] r9 = r0.f7219r
            int r11 = r9.length
            if (r8 >= r11) goto L_0x03b6
            r9 = r9[r8]
            java.lang.String[] r11 = androidx.constraintlayout.motion.widget.r.F
            int r11 = r11.length
            if (r9 >= r11) goto L_0x03b3
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String[] r11 = androidx.constraintlayout.motion.widget.r.F
            int[] r12 = r0.f7219r
            r12 = r12[r8]
            r11 = r11[r12]
            r9.append(r11)
            java.lang.String r11 = " ["
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            r11 = r5
        L_0x039b:
            if (r11 >= r1) goto L_0x03b3
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r9)
            r9 = r2[r11]
            r13 = r9[r8]
            r12.append(r13)
            java.lang.String r9 = r12.toString()
            int r11 = r11 + 1
            goto L_0x039b
        L_0x03b3:
            int r8 = r8 + 1
            goto L_0x0375
        L_0x03b6:
            java.lang.String[] r8 = r0.f7222u
            int r8 = r8.length
            int r8 = r8 + r10
            androidx.constraintlayout.core.motion.utils.b[] r8 = new androidx.constraintlayout.core.motion.utils.b[r8]
            r0.f7212k = r8
            r8 = r5
        L_0x03bf:
            java.lang.String[] r9 = r0.f7222u
            int r11 = r9.length
            if (r8 >= r11) goto L_0x041b
            r9 = r9[r8]
            r11 = r5
            r13 = r11
            r12 = 0
            r14 = 0
        L_0x03ca:
            if (r11 >= r1) goto L_0x0401
            r15 = r6[r11]
            boolean r15 = r15.t(r9)
            if (r15 == 0) goto L_0x03fb
            if (r14 != 0) goto L_0x03ec
            double[] r12 = new double[r1]
            r14 = r6[r11]
            int r14 = r14.r(r9)
            int[] r15 = new int[r4]
            r15[r10] = r14
            r15[r5] = r1
            java.lang.Class r14 = java.lang.Double.TYPE
            java.lang.Object r14 = java.lang.reflect.Array.newInstance(r14, r15)
            double[][] r14 = (double[][]) r14
        L_0x03ec:
            r15 = r6[r11]
            float r10 = r15.f7238c
            double r4 = (double) r10
            r12[r13] = r4
            r4 = r14[r13]
            r5 = 0
            r15.q(r9, r4, r5)
            int r13 = r13 + 1
        L_0x03fb:
            int r11 = r11 + 1
            r4 = 2
            r5 = 0
            r10 = 1
            goto L_0x03ca
        L_0x0401:
            double[] r4 = java.util.Arrays.copyOf(r12, r13)
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r14, r13)
            double[][] r5 = (double[][]) r5
            androidx.constraintlayout.core.motion.utils.b[] r9 = r0.f7212k
            int r8 = r8 + 1
            int r10 = r0.f7207f
            androidx.constraintlayout.core.motion.utils.b r4 = androidx.constraintlayout.core.motion.utils.b.a(r10, r4, r5)
            r9[r8] = r4
            r4 = 2
            r5 = 0
            r10 = 1
            goto L_0x03bf
        L_0x041b:
            androidx.constraintlayout.core.motion.utils.b[] r4 = r0.f7212k
            int r5 = r0.f7207f
            androidx.constraintlayout.core.motion.utils.b r2 = androidx.constraintlayout.core.motion.utils.b.a(r5, r7, r2)
            r5 = 0
            r4[r5] = r2
            r2 = r6[r5]
            int r2 = r2.f7246k
            int r4 = androidx.constraintlayout.motion.widget.f.f7006f
            if (r2 == r4) goto L_0x0467
            int[] r2 = new int[r1]
            double[] r4 = new double[r1]
            r7 = 2
            int[] r8 = new int[r7]
            r9 = 1
            r8[r9] = r7
            r8[r5] = r1
            java.lang.Class r5 = java.lang.Double.TYPE
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r5, r8)
            double[][] r5 = (double[][]) r5
            r7 = 0
        L_0x0443:
            if (r7 >= r1) goto L_0x0461
            r8 = r6[r7]
            int r9 = r8.f7246k
            r2[r7] = r9
            float r9 = r8.f7238c
            double r9 = (double) r9
            r4[r7] = r9
            r9 = r5[r7]
            float r10 = r8.f7240e
            double r10 = (double) r10
            r12 = 0
            r9[r12] = r10
            float r8 = r8.f7241f
            double r10 = (double) r8
            r8 = 1
            r9[r8] = r10
            int r7 = r7 + 1
            goto L_0x0443
        L_0x0461:
            androidx.constraintlayout.core.motion.utils.b r1 = androidx.constraintlayout.core.motion.utils.b.b(r2, r4, r5)
            r0.f7213l = r1
        L_0x0467:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.D = r1
            java.util.ArrayList<androidx.constraintlayout.motion.widget.f> r1 = r0.A
            if (r1 == 0) goto L_0x04dc
            java.util.Iterator r1 = r3.iterator()
            r2 = 2143289344(0x7fc00000, float:NaN)
        L_0x0478:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x04a4
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            androidx.constraintlayout.motion.utils.c r4 = androidx.constraintlayout.motion.utils.c.l(r3)
            if (r4 != 0) goto L_0x048b
            goto L_0x0478
        L_0x048b:
            boolean r5 = r4.k()
            if (r5 == 0) goto L_0x049b
            boolean r5 = java.lang.Float.isNaN(r2)
            if (r5 == 0) goto L_0x049b
            float r2 = r16.D()
        L_0x049b:
            r4.i(r3)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.c> r5 = r0.D
            r5.put(r3, r4)
            goto L_0x0478
        L_0x04a4:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.f> r1 = r0.A
            java.util.Iterator r1 = r1.iterator()
        L_0x04aa:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x04c2
            java.lang.Object r3 = r1.next()
            androidx.constraintlayout.motion.widget.f r3 = (androidx.constraintlayout.motion.widget.f) r3
            boolean r4 = r3 instanceof androidx.constraintlayout.motion.widget.h
            if (r4 == 0) goto L_0x04aa
            androidx.constraintlayout.motion.widget.h r3 = (androidx.constraintlayout.motion.widget.h) r3
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.c> r4 = r0.D
            r3.a0(r4)
            goto L_0x04aa
        L_0x04c2:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.c> r1 = r0.D
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L_0x04cc:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x04dc
            java.lang.Object r3 = r1.next()
            androidx.constraintlayout.motion.utils.c r3 = (androidx.constraintlayout.motion.utils.c) r3
            r3.j(r2)
            goto L_0x04cc
        L_0x04dc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.o.a0(int, int, float, long):void");
    }

    /* access modifiers changed from: package-private */
    public void b(ArrayList<f> arrayList) {
        this.A.addAll(arrayList);
    }

    public void b0(o oVar) {
        this.f7208g.B(oVar, oVar.f7208g);
        this.f7209h.B(oVar, oVar.f7209h);
    }

    /* access modifiers changed from: package-private */
    public void c(float[] fArr, int i10) {
        int i11 = i10;
        float f10 = 1.0f / ((float) (i11 - 1));
        HashMap<String, d> hashMap = this.C;
        if (hashMap != null) {
            androidx.constraintlayout.core.motion.utils.o oVar = hashMap.get("translationX");
        }
        HashMap<String, d> hashMap2 = this.C;
        if (hashMap2 != null) {
            androidx.constraintlayout.core.motion.utils.o oVar2 = hashMap2.get("translationY");
        }
        HashMap<String, androidx.constraintlayout.motion.utils.c> hashMap3 = this.D;
        if (hashMap3 != null) {
            androidx.constraintlayout.motion.utils.c cVar = hashMap3.get("translationX");
        }
        HashMap<String, androidx.constraintlayout.motion.utils.c> hashMap4 = this.D;
        if (hashMap4 != null) {
            androidx.constraintlayout.motion.utils.c cVar2 = hashMap4.get("translationY");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            float f11 = ((float) i12) * f10;
            float f12 = this.f7216o;
            float f13 = 0.0f;
            if (f12 != 1.0f) {
                float f14 = this.f7215n;
                if (f11 < f14) {
                    f11 = 0.0f;
                }
                if (f11 > f14 && ((double) f11) < 1.0d) {
                    f11 = Math.min((f11 - f14) * f12, 1.0f);
                }
            }
            double d10 = (double) f11;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f7208g.f7236a;
            Iterator<r> it2 = this.f7226y.iterator();
            float f15 = Float.NaN;
            while (it2.hasNext()) {
                r next = it2.next();
                androidx.constraintlayout.core.motion.utils.d dVar2 = next.f7236a;
                if (dVar2 != null) {
                    float f16 = next.f7238c;
                    if (f16 < f11) {
                        dVar = dVar2;
                        f13 = f16;
                    } else if (Float.isNaN(f15)) {
                        f15 = next.f7238c;
                    }
                }
            }
            if (dVar != null) {
                if (Float.isNaN(f15)) {
                    f15 = 1.0f;
                }
                float f17 = f15 - f13;
                d10 = (double) ((((float) dVar.a((double) ((f11 - f13) / f17))) * f17) + f13);
            }
            this.f7212k[0].d(d10, this.f7220s);
            b bVar = this.f7213l;
            if (bVar != null) {
                double[] dArr = this.f7220s;
                if (dArr.length > 0) {
                    bVar.d(d10, dArr);
                }
            }
            this.f7208g.k(this.f7219r, this.f7220s, fArr, i12 * 2);
        }
    }

    /* access modifiers changed from: package-private */
    public int d(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] h10 = this.f7212k[0].h();
        if (iArr != null) {
            Iterator<r> it2 = this.f7226y.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                iArr[i10] = it2.next().f7251p;
                i10++;
            }
        }
        int i11 = 0;
        for (double d10 : h10) {
            this.f7212k[0].d(d10, this.f7220s);
            this.f7208g.k(this.f7219r, this.f7220s, fArr, i11);
            i11 += 2;
        }
        return i11 / 2;
    }

    /* access modifiers changed from: package-private */
    public int e(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] h10 = this.f7212k[0].h();
        if (iArr != null) {
            Iterator<r> it2 = this.f7226y.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                iArr[i10] = it2.next().f7251p;
                i10++;
            }
        }
        int i11 = 0;
        for (int i12 = 0; i12 < h10.length; i12++) {
            this.f7212k[0].d(h10[i12], this.f7220s);
            this.f7208g.l(h10[i12], this.f7219r, this.f7220s, fArr, i11);
            i11 += 2;
        }
        return i11 / 2;
    }

    /* access modifiers changed from: package-private */
    public void f(float[] fArr, int i10) {
        double d10;
        int i11 = i10;
        float f10 = 1.0f;
        float f11 = 1.0f / ((float) (i11 - 1));
        HashMap<String, d> hashMap = this.C;
        androidx.constraintlayout.motion.utils.c cVar = null;
        androidx.constraintlayout.core.motion.utils.o oVar = hashMap == null ? null : hashMap.get("translationX");
        HashMap<String, d> hashMap2 = this.C;
        androidx.constraintlayout.core.motion.utils.o oVar2 = hashMap2 == null ? null : hashMap2.get("translationY");
        HashMap<String, androidx.constraintlayout.motion.utils.c> hashMap3 = this.D;
        androidx.constraintlayout.motion.utils.c cVar2 = hashMap3 == null ? null : hashMap3.get("translationX");
        HashMap<String, androidx.constraintlayout.motion.utils.c> hashMap4 = this.D;
        if (hashMap4 != null) {
            cVar = hashMap4.get("translationY");
        }
        androidx.constraintlayout.motion.utils.c cVar3 = cVar;
        int i12 = 0;
        while (i12 < i11) {
            float f12 = ((float) i12) * f11;
            float f13 = this.f7216o;
            float f14 = 0.0f;
            if (f13 != f10) {
                float f15 = this.f7215n;
                if (f12 < f15) {
                    f12 = 0.0f;
                }
                if (f12 > f15 && ((double) f12) < 1.0d) {
                    f12 = Math.min((f12 - f15) * f13, f10);
                }
            }
            float f16 = f12;
            double d11 = (double) f16;
            androidx.constraintlayout.core.motion.utils.d dVar = this.f7208g.f7236a;
            Iterator<r> it2 = this.f7226y.iterator();
            float f17 = Float.NaN;
            while (it2.hasNext()) {
                r next = it2.next();
                androidx.constraintlayout.core.motion.utils.d dVar2 = next.f7236a;
                double d12 = d11;
                if (dVar2 != null) {
                    float f18 = next.f7238c;
                    if (f18 < f16) {
                        f14 = f18;
                        dVar = dVar2;
                    } else if (Float.isNaN(f17)) {
                        f17 = next.f7238c;
                    }
                }
                d11 = d12;
            }
            double d13 = d11;
            if (dVar != null) {
                if (Float.isNaN(f17)) {
                    f17 = 1.0f;
                }
                float f19 = f17 - f14;
                d10 = (double) ((((float) dVar.a((double) ((f16 - f14) / f19))) * f19) + f14);
            } else {
                d10 = d13;
            }
            this.f7212k[0].d(d10, this.f7220s);
            b bVar = this.f7213l;
            if (bVar != null) {
                double[] dArr = this.f7220s;
                if (dArr.length > 0) {
                    bVar.d(d10, dArr);
                }
            }
            int i13 = i12 * 2;
            float f20 = f16;
            int i14 = i12;
            this.f7208g.l(d10, this.f7219r, this.f7220s, fArr, i13);
            if (cVar2 != null) {
                fArr[i13] = fArr[i13] + cVar2.a(f20);
            } else if (oVar != null) {
                fArr[i13] = fArr[i13] + oVar.a(f20);
            }
            if (cVar3 != null) {
                int i15 = i13 + 1;
                fArr[i15] = fArr[i15] + cVar3.a(f20);
            } else if (oVar2 != null) {
                int i16 = i13 + 1;
                fArr[i16] = fArr[i16] + oVar2.a(f20);
            }
            i12 = i14 + 1;
            f10 = 1.0f;
        }
    }

    /* access modifiers changed from: package-private */
    public void g(float f10, float[] fArr, int i10) {
        this.f7212k[0].d((double) j(f10, (float[]) null), this.f7220s);
        this.f7208g.s(this.f7219r, this.f7220s, fArr, i10);
    }

    /* access modifiers changed from: package-private */
    public void h(float[] fArr, int i10) {
        float f10 = 1.0f / ((float) (i10 - 1));
        for (int i11 = 0; i11 < i10; i11++) {
            this.f7212k[0].d((double) j(((float) i11) * f10, (float[]) null), this.f7220s);
            this.f7208g.s(this.f7219r, this.f7220s, fArr, i11 * 8);
        }
    }

    /* access modifiers changed from: package-private */
    public void i(boolean z10) {
        if (a0.B.equals(c.k(this.f7203b)) && this.E != null) {
            int i10 = 0;
            while (true) {
                m[] mVarArr = this.E;
                if (i10 < mVarArr.length) {
                    mVarArr[i10].A(z10 ? -100.0f : 100.0f, this.f7203b);
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public int k() {
        return this.f7208g.f7247l;
    }

    /* access modifiers changed from: package-private */
    public int l(String str, float[] fArr, int i10) {
        androidx.constraintlayout.core.motion.utils.o oVar = this.C.get(str);
        if (oVar == null) {
            return -1;
        }
        for (int i11 = 0; i11 < fArr.length; i11++) {
            fArr[i11] = oVar.a((float) (i11 / (fArr.length - 1)));
        }
        return fArr.length;
    }

    public void m(double d10, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f7212k[0].d(d10, dArr);
        this.f7212k[0].g(d10, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f7208g.m(d10, this.f7219r, dArr, fArr, dArr2, fArr2);
    }

    public float n() {
        return this.f7217p;
    }

    public float o() {
        return this.f7218q;
    }

    /* access modifiers changed from: package-private */
    public void p(float f10, float f11, float f12, float[] fArr) {
        double[] dArr;
        float j10 = j(f10, this.f7227z);
        b[] bVarArr = this.f7212k;
        int i10 = 0;
        if (bVarArr != null) {
            double d10 = (double) j10;
            bVarArr[0].g(d10, this.f7221t);
            this.f7212k[0].d(d10, this.f7220s);
            float f13 = this.f7227z[0];
            while (true) {
                dArr = this.f7221t;
                if (i10 >= dArr.length) {
                    break;
                }
                dArr[i10] = dArr[i10] * ((double) f13);
                i10++;
            }
            b bVar = this.f7213l;
            if (bVar != null) {
                double[] dArr2 = this.f7220s;
                if (dArr2.length > 0) {
                    bVar.d(d10, dArr2);
                    this.f7213l.g(d10, this.f7221t);
                    this.f7208g.z(f11, f12, fArr, this.f7219r, this.f7221t, this.f7220s);
                    return;
                }
                return;
            }
            this.f7208g.z(f11, f12, fArr, this.f7219r, dArr, this.f7220s);
            return;
        }
        r rVar = this.f7209h;
        float f14 = rVar.f7240e;
        r rVar2 = this.f7208g;
        float f15 = f14 - rVar2.f7240e;
        float f16 = rVar.f7241f - rVar2.f7241f;
        float f17 = (rVar.f7242g - rVar2.f7242g) + f15;
        float f18 = (rVar.f7243h - rVar2.f7243h) + f16;
        fArr[0] = (f15 * (1.0f - f11)) + (f17 * f11);
        fArr[1] = (f16 * (1.0f - f12)) + (f18 * f12);
    }

    public int q() {
        int i10 = this.f7208g.f7237b;
        Iterator<r> it2 = this.f7226y.iterator();
        while (it2.hasNext()) {
            i10 = Math.max(i10, it2.next().f7237b);
        }
        return Math.max(i10, this.f7209h.f7237b);
    }

    public float r() {
        return this.f7209h.f7243h;
    }

    public float s() {
        return this.f7209h.f7242g;
    }

    public float t() {
        return this.f7209h.f7240e;
    }

    public String toString() {
        return " start: x: " + this.f7208g.f7240e + " y: " + this.f7208g.f7241f + " end: x: " + this.f7209h.f7240e + " y: " + this.f7209h.f7241f;
    }

    public float u() {
        return this.f7209h.f7241f;
    }

    /* access modifiers changed from: package-private */
    public r w(int i10) {
        return this.f7226y.get(i10);
    }

    public int x(int i10, int[] iArr) {
        int i11 = i10;
        float[] fArr = new float[2];
        Iterator<f> it2 = this.A.iterator();
        int i12 = 0;
        int i13 = 0;
        while (it2.hasNext()) {
            f next = it2.next();
            int i14 = next.f7030d;
            if (i14 == i11 || i11 != -1) {
                iArr[i13] = 0;
                int i15 = i13 + 1;
                iArr[i15] = i14;
                int i16 = i15 + 1;
                int i17 = next.f7027a;
                iArr[i16] = i17;
                double d10 = (double) (((float) i17) / 100.0f);
                this.f7212k[0].d(d10, this.f7220s);
                this.f7208g.l(d10, this.f7219r, this.f7220s, fArr, 0);
                int i18 = i16 + 1;
                iArr[i18] = Float.floatToIntBits(fArr[0]);
                int i19 = i18 + 1;
                iArr[i19] = Float.floatToIntBits(fArr[1]);
                if (next instanceof j) {
                    j jVar = (j) next;
                    int i20 = i19 + 1;
                    iArr[i20] = jVar.O;
                    int i21 = i20 + 1;
                    iArr[i21] = Float.floatToIntBits(jVar.K);
                    i19 = i21 + 1;
                    iArr[i19] = Float.floatToIntBits(jVar.L);
                }
                int i22 = i19 + 1;
                iArr[i13] = i22 - i13;
                i12++;
                i13 = i22;
            }
        }
        return i12;
    }

    /* access modifiers changed from: package-private */
    public float y(int i10, float f10, float f11) {
        r rVar = this.f7209h;
        float f12 = rVar.f7240e;
        r rVar2 = this.f7208g;
        float f13 = rVar2.f7240e;
        float f14 = f12 - f13;
        float f15 = rVar.f7241f;
        float f16 = rVar2.f7241f;
        float f17 = f15 - f16;
        float f18 = f13 + (rVar2.f7242g / 2.0f);
        float f19 = f16 + (rVar2.f7243h / 2.0f);
        float hypot = (float) Math.hypot((double) f14, (double) f17);
        if (((double) hypot) < 1.0E-7d) {
            return Float.NaN;
        }
        float f20 = f10 - f18;
        float f21 = f11 - f19;
        if (((float) Math.hypot((double) f20, (double) f21)) == 0.0f) {
            return 0.0f;
        }
        float f22 = (f20 * f14) + (f21 * f17);
        if (i10 == 0) {
            return f22 / hypot;
        }
        if (i10 == 1) {
            return (float) Math.sqrt((double) ((hypot * hypot) - (f22 * f22)));
        }
        if (i10 == 2) {
            return f20 / f14;
        }
        if (i10 == 3) {
            return f21 / f14;
        }
        if (i10 == 4) {
            return f20 / f17;
        }
        if (i10 != 5) {
            return 0.0f;
        }
        return f21 / f17;
    }

    public int z(int[] iArr, float[] fArr) {
        Iterator<f> it2 = this.A.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it2.hasNext()) {
            f next = it2.next();
            int i12 = next.f7027a;
            iArr[i10] = (next.f7030d * 1000) + i12;
            double d10 = (double) (((float) i12) / 100.0f);
            this.f7212k[0].d(d10, this.f7220s);
            this.f7208g.l(d10, this.f7219r, this.f7220s, fArr, i11);
            i11 += 2;
            i10++;
        }
        return i10;
    }
}
