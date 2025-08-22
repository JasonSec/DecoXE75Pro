package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

public class b {

    /* renamed from: c  reason: collision with root package name */
    public static final int f7713c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f7714d = 2;

    /* renamed from: e  reason: collision with root package name */
    public static final int f7715e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final int f7716f = 4;

    /* renamed from: g  reason: collision with root package name */
    public static final int f7717g = 5;

    /* renamed from: h  reason: collision with root package name */
    public static final int f7718h = 6;

    /* renamed from: i  reason: collision with root package name */
    public static final int f7719i = 7;

    /* renamed from: j  reason: collision with root package name */
    public static final int f7720j = -1;

    /* renamed from: k  reason: collision with root package name */
    public static final int f7721k = 0;

    /* renamed from: l  reason: collision with root package name */
    public static final int f7722l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f7723m = -2;

    /* renamed from: n  reason: collision with root package name */
    public static final int f7724n = 1;

    /* renamed from: o  reason: collision with root package name */
    public static final int f7725o = 0;

    /* renamed from: a  reason: collision with root package name */
    ConstraintLayout.b f7726a;

    /* renamed from: b  reason: collision with root package name */
    View f7727b;

    public b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.f7726a = (ConstraintLayout.b) layoutParams;
            this.f7727b = view;
            return;
        }
        throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
    }

    private String K(int i10) {
        switch (i10) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public b A(float f10) {
        this.f7726a.L = f10;
        return this;
    }

    public b B(int i10, int i11) {
        switch (i10) {
            case 1:
                this.f7726a.leftMargin = i11;
                break;
            case 2:
                this.f7726a.rightMargin = i11;
                break;
            case 3:
                this.f7726a.topMargin = i11;
                break;
            case 4:
                this.f7726a.bottomMargin = i11;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.f7726a.setMarginStart(i11);
                break;
            case 7:
                this.f7726a.setMarginEnd(i11);
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    public b C(int i10) {
        switch (i10) {
            case 1:
                ConstraintLayout.b bVar = this.f7726a;
                bVar.f7591f = -1;
                bVar.f7589e = -1;
                bVar.leftMargin = -1;
                bVar.f7625w = Integer.MIN_VALUE;
                break;
            case 2:
                ConstraintLayout.b bVar2 = this.f7726a;
                bVar2.f7595h = -1;
                bVar2.f7593g = -1;
                bVar2.rightMargin = -1;
                bVar2.f7628y = Integer.MIN_VALUE;
                break;
            case 3:
                ConstraintLayout.b bVar3 = this.f7726a;
                bVar3.f7599j = -1;
                bVar3.f7597i = -1;
                bVar3.topMargin = -1;
                bVar3.f7627x = Integer.MIN_VALUE;
                break;
            case 4:
                ConstraintLayout.b bVar4 = this.f7726a;
                bVar4.f7601k = -1;
                bVar4.f7603l = -1;
                bVar4.bottomMargin = -1;
                bVar4.f7629z = Integer.MIN_VALUE;
                break;
            case 5:
                this.f7726a.f7605m = -1;
                break;
            case 6:
                ConstraintLayout.b bVar5 = this.f7726a;
                bVar5.f7617s = -1;
                bVar5.f7619t = -1;
                bVar5.setMarginStart(-1);
                this.f7726a.A = Integer.MIN_VALUE;
                break;
            case 7:
                ConstraintLayout.b bVar6 = this.f7726a;
                bVar6.f7621u = -1;
                bVar6.f7623v = -1;
                bVar6.setMarginEnd(-1);
                this.f7726a.B = Integer.MIN_VALUE;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    public b D() {
        ConstraintLayout.b bVar = this.f7726a;
        int i10 = bVar.f7591f;
        int i11 = bVar.f7593g;
        if (i10 == -1 && i11 == -1) {
            int i12 = bVar.f7617s;
            int i13 = bVar.f7621u;
            if (!(i12 == -1 && i13 == -1)) {
                b bVar2 = new b(((ViewGroup) this.f7727b.getParent()).findViewById(i12));
                b bVar3 = new b(((ViewGroup) this.f7727b.getParent()).findViewById(i13));
                ConstraintLayout.b bVar4 = this.f7726a;
                if (i12 != -1 && i13 != -1) {
                    bVar2.m(7, i13, 6, 0);
                    bVar3.m(6, i10, 7, 0);
                } else if (!(i10 == -1 && i13 == -1)) {
                    int i14 = bVar4.f7595h;
                    if (i14 != -1) {
                        bVar2.m(7, i14, 7, 0);
                    } else {
                        int i15 = bVar4.f7589e;
                        if (i15 != -1) {
                            bVar3.m(6, i15, 6, 0);
                        }
                    }
                }
            }
            C(6);
            C(7);
        } else {
            b bVar5 = new b(((ViewGroup) this.f7727b.getParent()).findViewById(i10));
            b bVar6 = new b(((ViewGroup) this.f7727b.getParent()).findViewById(i11));
            ConstraintLayout.b bVar7 = this.f7726a;
            if (i10 != -1 && i11 != -1) {
                bVar5.m(2, i11, 1, 0);
                bVar6.m(1, i10, 2, 0);
            } else if (!(i10 == -1 && i11 == -1)) {
                int i16 = bVar7.f7595h;
                if (i16 != -1) {
                    bVar5.m(2, i16, 2, 0);
                } else {
                    int i17 = bVar7.f7589e;
                    if (i17 != -1) {
                        bVar6.m(1, i17, 1, 0);
                    }
                }
            }
            C(1);
            C(2);
        }
        return this;
    }

    public b E() {
        ConstraintLayout.b bVar = this.f7726a;
        int i10 = bVar.f7599j;
        int i11 = bVar.f7601k;
        if (!(i10 == -1 && i11 == -1)) {
            b bVar2 = new b(((ViewGroup) this.f7727b.getParent()).findViewById(i10));
            b bVar3 = new b(((ViewGroup) this.f7727b.getParent()).findViewById(i11));
            ConstraintLayout.b bVar4 = this.f7726a;
            if (i10 != -1 && i11 != -1) {
                bVar2.m(4, i11, 3, 0);
                bVar3.m(3, i10, 4, 0);
            } else if (!(i10 == -1 && i11 == -1)) {
                int i12 = bVar4.f7603l;
                if (i12 != -1) {
                    bVar2.m(4, i12, 4, 0);
                } else {
                    int i13 = bVar4.f7597i;
                    if (i13 != -1) {
                        bVar3.m(3, i13, 3, 0);
                    }
                }
            }
        }
        C(3);
        C(4);
        return this;
    }

    public b F(float f10) {
        this.f7727b.setRotation(f10);
        return this;
    }

    public b G(float f10) {
        this.f7727b.setRotationX(f10);
        return this;
    }

    public b H(float f10) {
        this.f7727b.setRotationY(f10);
        return this;
    }

    public b I(float f10) {
        this.f7727b.setScaleY(f10);
        return this;
    }

    public b J(float f10) {
        return this;
    }

    public b L(float f10, float f11) {
        this.f7727b.setPivotX(f10);
        this.f7727b.setPivotY(f11);
        return this;
    }

    public b M(float f10) {
        this.f7727b.setPivotX(f10);
        return this;
    }

    public b N(float f10) {
        this.f7727b.setPivotY(f10);
        return this;
    }

    public b O(float f10, float f11) {
        this.f7727b.setTranslationX(f10);
        this.f7727b.setTranslationY(f11);
        return this;
    }

    public b P(float f10) {
        this.f7727b.setTranslationX(f10);
        return this;
    }

    public b Q(float f10) {
        this.f7727b.setTranslationY(f10);
        return this;
    }

    public b R(float f10) {
        this.f7727b.setTranslationZ(f10);
        return this;
    }

    public b S(float f10) {
        this.f7726a.H = f10;
        return this;
    }

    public b T(int i10) {
        this.f7726a.O = i10;
        return this;
    }

    public b U(float f10) {
        this.f7726a.M = f10;
        return this;
    }

    public b V(int i10) {
        this.f7727b.setVisibility(i10);
        return this;
    }

    public b a(int i10, int i11) {
        m(1, i10, i10 == 0 ? 1 : 2, 0);
        m(2, i11, i11 == 0 ? 2 : 1, 0);
        if (i10 != 0) {
            new b(((ViewGroup) this.f7727b.getParent()).findViewById(i10)).m(2, this.f7727b.getId(), 1, 0);
        }
        if (i11 != 0) {
            new b(((ViewGroup) this.f7727b.getParent()).findViewById(i11)).m(1, this.f7727b.getId(), 2, 0);
        }
        return this;
    }

    public b b(int i10, int i11) {
        m(6, i10, i10 == 0 ? 6 : 7, 0);
        m(7, i11, i11 == 0 ? 7 : 6, 0);
        if (i10 != 0) {
            new b(((ViewGroup) this.f7727b.getParent()).findViewById(i10)).m(7, this.f7727b.getId(), 6, 0);
        }
        if (i11 != 0) {
            new b(((ViewGroup) this.f7727b.getParent()).findViewById(i11)).m(6, this.f7727b.getId(), 7, 0);
        }
        return this;
    }

    public b c(int i10, int i11) {
        m(3, i10, i10 == 0 ? 3 : 4, 0);
        m(4, i11, i11 == 0 ? 4 : 3, 0);
        if (i10 != 0) {
            new b(((ViewGroup) this.f7727b.getParent()).findViewById(i10)).m(4, this.f7727b.getId(), 3, 0);
        }
        if (i11 != 0) {
            new b(((ViewGroup) this.f7727b.getParent()).findViewById(i11)).m(3, this.f7727b.getId(), 4, 0);
        }
        return this;
    }

    public b d(float f10) {
        this.f7727b.setAlpha(f10);
        return this;
    }

    public void e() {
    }

    public b f(int i10, int i11, int i12, int i13, int i14, int i15, float f10) {
        if (i12 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (i15 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (f10 <= 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else {
            int i16 = 2;
            int i17 = 1;
            if (!(i11 == 1 || i11 == 2)) {
                i16 = 7;
                i17 = 6;
                if (!(i11 == 6 || i11 == 7)) {
                    m(3, i10, i11, i12);
                    m(4, i13, i14, i15);
                    this.f7726a.H = f10;
                    return this;
                }
            }
            m(i17, i10, i11, i12);
            m(i16, i13, i14, i15);
            this.f7726a.G = f10;
            return this;
        }
    }

    public b g(int i10) {
        float f10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        b bVar;
        if (i10 == 0) {
            i16 = 0;
            i15 = 1;
            i14 = 0;
            i13 = 0;
            i12 = 2;
            i11 = 0;
            f10 = 0.5f;
            bVar = this;
        } else {
            i15 = 2;
            i14 = 0;
            i12 = 1;
            i11 = 0;
            f10 = 0.5f;
            bVar = this;
            i16 = i10;
            i13 = i10;
        }
        bVar.f(i16, i15, i14, i13, i12, i11, f10);
        return this;
    }

    public b h(int i10, int i11, int i12, int i13, int i14, int i15, float f10) {
        m(1, i10, i11, i12);
        m(2, i13, i14, i15);
        this.f7726a.G = f10;
        return this;
    }

    public b i(int i10) {
        float f10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        b bVar;
        if (i10 == 0) {
            i16 = 0;
            i15 = 6;
            i14 = 0;
            i13 = 0;
            i12 = 7;
            i11 = 0;
            f10 = 0.5f;
            bVar = this;
        } else {
            i15 = 7;
            i14 = 0;
            i12 = 6;
            i11 = 0;
            f10 = 0.5f;
            bVar = this;
            i16 = i10;
            i13 = i10;
        }
        bVar.f(i16, i15, i14, i13, i12, i11, f10);
        return this;
    }

    public b j(int i10, int i11, int i12, int i13, int i14, int i15, float f10) {
        m(6, i10, i11, i12);
        m(7, i13, i14, i15);
        this.f7726a.G = f10;
        return this;
    }

    public b k(int i10) {
        float f10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        b bVar;
        if (i10 == 0) {
            i16 = 0;
            i15 = 3;
            i14 = 0;
            i13 = 0;
            i12 = 4;
            i11 = 0;
            f10 = 0.5f;
            bVar = this;
        } else {
            i15 = 4;
            i14 = 0;
            i12 = 3;
            i11 = 0;
            f10 = 0.5f;
            bVar = this;
            i16 = i10;
            i13 = i10;
        }
        bVar.f(i16, i15, i14, i13, i12, i11, f10);
        return this;
    }

    public b l(int i10, int i11, int i12, int i13, int i14, int i15, float f10) {
        m(3, i10, i11, i12);
        m(4, i13, i14, i15);
        this.f7726a.H = f10;
        return this;
    }

    public b m(int i10, int i11, int i12, int i13) {
        ConstraintLayout.b bVar;
        ConstraintLayout.b bVar2;
        ConstraintLayout.b bVar3;
        switch (i10) {
            case 1:
                if (i12 == 1) {
                    ConstraintLayout.b bVar4 = this.f7726a;
                    bVar4.f7589e = i11;
                    bVar4.f7591f = -1;
                } else if (i12 == 2) {
                    ConstraintLayout.b bVar5 = this.f7726a;
                    bVar5.f7591f = i11;
                    bVar5.f7589e = -1;
                } else {
                    throw new IllegalArgumentException("Left to " + K(i12) + " undefined");
                }
                this.f7726a.leftMargin = i13;
                break;
            case 2:
                if (i12 == 1) {
                    ConstraintLayout.b bVar6 = this.f7726a;
                    bVar6.f7593g = i11;
                    bVar6.f7595h = -1;
                } else if (i12 == 2) {
                    ConstraintLayout.b bVar7 = this.f7726a;
                    bVar7.f7595h = i11;
                    bVar7.f7593g = -1;
                } else {
                    throw new IllegalArgumentException("right to " + K(i12) + " undefined");
                }
                this.f7726a.rightMargin = i13;
                break;
            case 3:
                if (i12 == 3) {
                    bVar = this.f7726a;
                    bVar.f7597i = i11;
                    bVar.f7599j = -1;
                } else if (i12 == 4) {
                    bVar = this.f7726a;
                    bVar.f7599j = i11;
                    bVar.f7597i = -1;
                } else {
                    throw new IllegalArgumentException("right to " + K(i12) + " undefined");
                }
                bVar.f7605m = -1;
                bVar.f7607n = -1;
                bVar.f7609o = -1;
                this.f7726a.topMargin = i13;
                break;
            case 4:
                if (i12 == 4) {
                    bVar2 = this.f7726a;
                    bVar2.f7603l = i11;
                    bVar2.f7601k = -1;
                } else if (i12 == 3) {
                    bVar2 = this.f7726a;
                    bVar2.f7601k = i11;
                    bVar2.f7603l = -1;
                } else {
                    throw new IllegalArgumentException("right to " + K(i12) + " undefined");
                }
                bVar2.f7605m = -1;
                bVar2.f7607n = -1;
                bVar2.f7609o = -1;
                this.f7726a.bottomMargin = i13;
                break;
            case 5:
                if (i12 == 5) {
                    ConstraintLayout.b bVar8 = this.f7726a;
                    bVar8.f7605m = i11;
                    bVar8.f7603l = -1;
                    bVar8.f7601k = -1;
                    bVar8.f7597i = -1;
                    bVar8.f7599j = -1;
                }
                if (i12 == 3) {
                    bVar3 = this.f7726a;
                    bVar3.f7607n = i11;
                } else if (i12 == 4) {
                    bVar3 = this.f7726a;
                    bVar3.f7609o = i11;
                } else {
                    throw new IllegalArgumentException("right to " + K(i12) + " undefined");
                }
                bVar3.f7603l = -1;
                bVar3.f7601k = -1;
                bVar3.f7597i = -1;
                bVar3.f7599j = -1;
                this.f7726a.D = i13;
                break;
            case 6:
                if (i12 == 6) {
                    ConstraintLayout.b bVar9 = this.f7726a;
                    bVar9.f7619t = i11;
                    bVar9.f7617s = -1;
                } else if (i12 == 7) {
                    ConstraintLayout.b bVar10 = this.f7726a;
                    bVar10.f7617s = i11;
                    bVar10.f7619t = -1;
                } else {
                    throw new IllegalArgumentException("right to " + K(i12) + " undefined");
                }
                this.f7726a.setMarginStart(i13);
                break;
            case 7:
                if (i12 == 7) {
                    ConstraintLayout.b bVar11 = this.f7726a;
                    bVar11.f7623v = i11;
                    bVar11.f7621u = -1;
                } else if (i12 == 6) {
                    ConstraintLayout.b bVar12 = this.f7726a;
                    bVar12.f7621u = i11;
                    bVar12.f7623v = -1;
                } else {
                    throw new IllegalArgumentException("right to " + K(i12) + " undefined");
                }
                this.f7726a.setMarginEnd(i13);
                break;
            default:
                throw new IllegalArgumentException(K(i10) + " to " + K(i12) + " unknown");
        }
        return this;
    }

    public b n(int i10) {
        this.f7726a.Q = i10;
        return this;
    }

    public b o(int i10) {
        this.f7726a.P = i10;
        return this;
    }

    public b p(int i10) {
        this.f7726a.height = i10;
        return this;
    }

    public b q(int i10) {
        this.f7726a.U = i10;
        return this;
    }

    public b r(int i10) {
        this.f7726a.T = i10;
        return this;
    }

    public b s(int i10) {
        this.f7726a.S = i10;
        return this;
    }

    public b t(int i10) {
        this.f7726a.R = i10;
        return this;
    }

    public b u(int i10) {
        this.f7726a.width = i10;
        return this;
    }

    public b v(String str) {
        this.f7726a.I = str;
        return this;
    }

    public b w(float f10) {
        this.f7727b.setElevation(f10);
        return this;
    }

    public b x(int i10, int i11) {
        switch (i10) {
            case 1:
                this.f7726a.f7625w = i11;
                break;
            case 2:
                this.f7726a.f7628y = i11;
                break;
            case 3:
                this.f7726a.f7627x = i11;
                break;
            case 4:
                this.f7726a.f7629z = i11;
                break;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.f7726a.A = i11;
                break;
            case 7:
                this.f7726a.B = i11;
                break;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
        return this;
    }

    public b y(float f10) {
        this.f7726a.G = f10;
        return this;
    }

    public b z(int i10) {
        this.f7726a.N = i10;
        return this;
    }
}
