package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

public class c {

    /* renamed from: a  reason: collision with root package name */
    protected ConstraintWidget f6681a;

    /* renamed from: b  reason: collision with root package name */
    protected ConstraintWidget f6682b;

    /* renamed from: c  reason: collision with root package name */
    protected ConstraintWidget f6683c;

    /* renamed from: d  reason: collision with root package name */
    protected ConstraintWidget f6684d;

    /* renamed from: e  reason: collision with root package name */
    protected ConstraintWidget f6685e;

    /* renamed from: f  reason: collision with root package name */
    protected ConstraintWidget f6686f;

    /* renamed from: g  reason: collision with root package name */
    protected ConstraintWidget f6687g;

    /* renamed from: h  reason: collision with root package name */
    protected ArrayList<ConstraintWidget> f6688h;

    /* renamed from: i  reason: collision with root package name */
    protected int f6689i;

    /* renamed from: j  reason: collision with root package name */
    protected int f6690j;

    /* renamed from: k  reason: collision with root package name */
    protected float f6691k = 0.0f;

    /* renamed from: l  reason: collision with root package name */
    int f6692l;

    /* renamed from: m  reason: collision with root package name */
    int f6693m;

    /* renamed from: n  reason: collision with root package name */
    int f6694n;

    /* renamed from: o  reason: collision with root package name */
    boolean f6695o;

    /* renamed from: p  reason: collision with root package name */
    private int f6696p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f6697q;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f6698r;

    /* renamed from: s  reason: collision with root package name */
    protected boolean f6699s;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f6700t;

    /* renamed from: u  reason: collision with root package name */
    protected boolean f6701u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f6702v;

    public c(ConstraintWidget constraintWidget, int i10, boolean z10) {
        this.f6681a = constraintWidget;
        this.f6696p = i10;
        this.f6697q = z10;
    }

    private void b() {
        int i10 = this.f6696p * 2;
        ConstraintWidget constraintWidget = this.f6681a;
        boolean z10 = true;
        this.f6695o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z11 = false;
        while (!z11) {
            this.f6689i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget.P0;
            int i11 = this.f6696p;
            ConstraintWidget constraintWidget3 = null;
            constraintWidgetArr[i11] = null;
            constraintWidget.O0[i11] = null;
            if (constraintWidget.l0() != 8) {
                this.f6692l++;
                ConstraintWidget.DimensionBehaviour z12 = constraintWidget.z(this.f6696p);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (z12 != dimensionBehaviour) {
                    this.f6693m += constraintWidget.M(this.f6696p);
                }
                int g10 = this.f6693m + constraintWidget.Y[i10].g();
                this.f6693m = g10;
                int i12 = i10 + 1;
                this.f6693m = g10 + constraintWidget.Y[i12].g();
                int g11 = this.f6694n + constraintWidget.Y[i10].g();
                this.f6694n = g11;
                this.f6694n = g11 + constraintWidget.Y[i12].g();
                if (this.f6682b == null) {
                    this.f6682b = constraintWidget;
                }
                this.f6684d = constraintWidget;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f6528b0;
                int i13 = this.f6696p;
                if (dimensionBehaviourArr[i13] == dimensionBehaviour) {
                    int i14 = constraintWidget.f6573y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f6690j++;
                        float f10 = constraintWidget.N0[i13];
                        if (f10 > 0.0f) {
                            this.f6691k += f10;
                        }
                        if (k(constraintWidget, i13)) {
                            if (f10 < 0.0f) {
                                this.f6698r = true;
                            } else {
                                this.f6699s = true;
                            }
                            if (this.f6688h == null) {
                                this.f6688h = new ArrayList<>();
                            }
                            this.f6688h.add(constraintWidget);
                        }
                        if (this.f6686f == null) {
                            this.f6686f = constraintWidget;
                        }
                        ConstraintWidget constraintWidget4 = this.f6687g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.O0[this.f6696p] = constraintWidget;
                        }
                        this.f6687g = constraintWidget;
                    }
                    if (this.f6696p != 0 ? !(constraintWidget.f6571x == 0 && constraintWidget.C == 0 && constraintWidget.D == 0) : !(constraintWidget.f6569w == 0 && constraintWidget.f6575z == 0 && constraintWidget.A == 0)) {
                        this.f6695o = false;
                    }
                    if (constraintWidget.f6536f0 != 0.0f) {
                        this.f6695o = false;
                        this.f6701u = true;
                    }
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.P0[this.f6696p] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.Y[i10 + 1].f6494f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f6492d;
                ConstraintAnchor constraintAnchor2 = constraintWidget5.Y[i10].f6494f;
                if (constraintAnchor2 != null && constraintAnchor2.f6492d == constraintWidget) {
                    constraintWidget3 = constraintWidget5;
                }
            }
            if (constraintWidget3 == null) {
                constraintWidget3 = constraintWidget;
                z11 = true;
            }
            constraintWidget2 = constraintWidget;
            constraintWidget = constraintWidget3;
        }
        ConstraintWidget constraintWidget6 = this.f6682b;
        if (constraintWidget6 != null) {
            this.f6693m -= constraintWidget6.Y[i10].g();
        }
        ConstraintWidget constraintWidget7 = this.f6684d;
        if (constraintWidget7 != null) {
            this.f6693m -= constraintWidget7.Y[i10 + 1].g();
        }
        this.f6683c = constraintWidget;
        if (this.f6696p != 0 || !this.f6697q) {
            this.f6685e = this.f6681a;
        } else {
            this.f6685e = constraintWidget;
        }
        if (!this.f6699s || !this.f6698r) {
            z10 = false;
        }
        this.f6700t = z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r2 = r2.f6573y[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean k(androidx.constraintlayout.core.widgets.ConstraintWidget r2, int r3) {
        /*
            int r0 = r2.l0()
            r1 = 8
            if (r0 == r1) goto L_0x001b
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r2.f6528b0
            r0 = r0[r3]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r0 != r1) goto L_0x001b
            int[] r2 = r2.f6573y
            r2 = r2[r3]
            if (r2 == 0) goto L_0x0019
            r3 = 3
            if (r2 != r3) goto L_0x001b
        L_0x0019:
            r2 = 1
            goto L_0x001c
        L_0x001b:
            r2 = 0
        L_0x001c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.c.k(androidx.constraintlayout.core.widgets.ConstraintWidget, int):boolean");
    }

    public void a() {
        if (!this.f6702v) {
            b();
        }
        this.f6702v = true;
    }

    public ConstraintWidget c() {
        return this.f6681a;
    }

    public ConstraintWidget d() {
        return this.f6686f;
    }

    public ConstraintWidget e() {
        return this.f6682b;
    }

    public ConstraintWidget f() {
        return this.f6685e;
    }

    public ConstraintWidget g() {
        return this.f6683c;
    }

    public ConstraintWidget h() {
        return this.f6687g;
    }

    public ConstraintWidget i() {
        return this.f6684d;
    }

    public float j() {
        return this.f6691k;
    }
}
