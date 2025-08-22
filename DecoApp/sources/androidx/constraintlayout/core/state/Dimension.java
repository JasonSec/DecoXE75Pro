package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

public class Dimension {

    /* renamed from: i  reason: collision with root package name */
    public static final Object f6382i = new Object();

    /* renamed from: j  reason: collision with root package name */
    public static final Object f6383j = new Object();

    /* renamed from: k  reason: collision with root package name */
    public static final Object f6384k = new Object();

    /* renamed from: l  reason: collision with root package name */
    public static final Object f6385l = new Object();

    /* renamed from: m  reason: collision with root package name */
    public static final Object f6386m = new Object();

    /* renamed from: n  reason: collision with root package name */
    public static final Object f6387n = new Object();

    /* renamed from: a  reason: collision with root package name */
    private final int f6388a;

    /* renamed from: b  reason: collision with root package name */
    int f6389b;

    /* renamed from: c  reason: collision with root package name */
    int f6390c;

    /* renamed from: d  reason: collision with root package name */
    float f6391d;

    /* renamed from: e  reason: collision with root package name */
    int f6392e;

    /* renamed from: f  reason: collision with root package name */
    String f6393f;

    /* renamed from: g  reason: collision with root package name */
    Object f6394g;

    /* renamed from: h  reason: collision with root package name */
    boolean f6395h;

    public enum Type {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    private Dimension() {
        this.f6388a = -2;
        this.f6389b = 0;
        this.f6390c = Integer.MAX_VALUE;
        this.f6391d = 1.0f;
        this.f6392e = 0;
        this.f6393f = null;
        this.f6394g = f6383j;
        this.f6395h = false;
    }

    private Dimension(Object obj) {
        this.f6388a = -2;
        this.f6389b = 0;
        this.f6390c = Integer.MAX_VALUE;
        this.f6391d = 1.0f;
        this.f6392e = 0;
        this.f6393f = null;
        this.f6395h = false;
        this.f6394g = obj;
    }

    public static Dimension a(int i10) {
        Dimension dimension = new Dimension(f6382i);
        dimension.l(i10);
        return dimension;
    }

    public static Dimension b(Object obj) {
        Dimension dimension = new Dimension(f6382i);
        dimension.m(obj);
        return dimension;
    }

    public static Dimension c() {
        return new Dimension(f6385l);
    }

    public static Dimension d(Object obj, float f10) {
        Dimension dimension = new Dimension(f6386m);
        dimension.s(obj, f10);
        return dimension;
    }

    public static Dimension e(String str) {
        Dimension dimension = new Dimension(f6387n);
        dimension.t(str);
        return dimension;
    }

    public static Dimension f() {
        return new Dimension(f6384k);
    }

    public static Dimension g(int i10) {
        Dimension dimension = new Dimension();
        dimension.v(i10);
        return dimension;
    }

    public static Dimension h(Object obj) {
        Dimension dimension = new Dimension();
        dimension.w(obj);
        return dimension;
    }

    public static Dimension i() {
        return new Dimension(f6383j);
    }

    public void j(State state, ConstraintWidget constraintWidget, int i10) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        String str = this.f6393f;
        if (str != null) {
            constraintWidget.n1(str);
        }
        int i11 = 2;
        if (i10 == 0) {
            if (this.f6395h) {
                constraintWidget.D1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                Object obj = this.f6394g;
                if (obj == f6383j) {
                    i11 = 1;
                } else if (obj != f6386m) {
                    i11 = 0;
                }
                constraintWidget.E1(i11, this.f6389b, this.f6390c, this.f6391d);
                return;
            }
            int i12 = this.f6389b;
            if (i12 > 0) {
                constraintWidget.P1(i12);
            }
            int i13 = this.f6390c;
            if (i13 < Integer.MAX_VALUE) {
                constraintWidget.M1(i13);
            }
            Object obj2 = this.f6394g;
            if (obj2 == f6383j) {
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            } else if (obj2 == f6385l) {
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            } else if (obj2 == null) {
                constraintWidget.D1(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidget.c2(this.f6392e);
                return;
            } else {
                return;
            }
            constraintWidget.D1(dimensionBehaviour2);
        } else if (this.f6395h) {
            constraintWidget.Y1(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
            Object obj3 = this.f6394g;
            if (obj3 == f6383j) {
                i11 = 1;
            } else if (obj3 != f6386m) {
                i11 = 0;
            }
            constraintWidget.Z1(i11, this.f6389b, this.f6390c, this.f6391d);
        } else {
            int i14 = this.f6389b;
            if (i14 > 0) {
                constraintWidget.O1(i14);
            }
            int i15 = this.f6390c;
            if (i15 < Integer.MAX_VALUE) {
                constraintWidget.L1(i15);
            }
            Object obj4 = this.f6394g;
            if (obj4 == f6383j) {
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            } else if (obj4 == f6385l) {
                dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            } else if (obj4 == null) {
                constraintWidget.Y1(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidget.y1(this.f6392e);
                return;
            } else {
                return;
            }
            constraintWidget.Y1(dimensionBehaviour);
        }
    }

    public boolean k(int i10) {
        return this.f6394g == null && this.f6392e == i10;
    }

    public Dimension l(int i10) {
        this.f6394g = null;
        this.f6392e = i10;
        return this;
    }

    public Dimension m(Object obj) {
        this.f6394g = obj;
        if (obj instanceof Integer) {
            this.f6392e = ((Integer) obj).intValue();
            this.f6394g = null;
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public int n() {
        return this.f6392e;
    }

    public Dimension o(int i10) {
        if (this.f6390c >= 0) {
            this.f6390c = i10;
        }
        return this;
    }

    public Dimension p(Object obj) {
        Object obj2 = f6383j;
        if (obj == obj2 && this.f6395h) {
            this.f6394g = obj2;
            this.f6390c = Integer.MAX_VALUE;
        }
        return this;
    }

    public Dimension q(int i10) {
        if (i10 >= 0) {
            this.f6389b = i10;
        }
        return this;
    }

    public Dimension r(Object obj) {
        if (obj == f6383j) {
            this.f6389b = -2;
        }
        return this;
    }

    public Dimension s(Object obj, float f10) {
        this.f6391d = f10;
        return this;
    }

    public Dimension t(String str) {
        this.f6393f = str;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void u(int i10) {
        this.f6395h = false;
        this.f6394g = null;
        this.f6392e = i10;
    }

    public Dimension v(int i10) {
        this.f6395h = true;
        if (i10 >= 0) {
            this.f6390c = i10;
        }
        return this;
    }

    public Dimension w(Object obj) {
        this.f6394g = obj;
        this.f6395h = true;
        return this;
    }
}
