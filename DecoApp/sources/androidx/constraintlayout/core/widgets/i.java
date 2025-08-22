package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.e;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

public class i {

    /* renamed from: a  reason: collision with root package name */
    public static final int f6758a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f6759b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f6760c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f6761d = 4;

    /* renamed from: e  reason: collision with root package name */
    public static final int f6762e = 8;

    /* renamed from: f  reason: collision with root package name */
    public static final int f6763f = 16;

    /* renamed from: g  reason: collision with root package name */
    public static final int f6764g = 32;

    /* renamed from: h  reason: collision with root package name */
    public static final int f6765h = 64;

    /* renamed from: i  reason: collision with root package name */
    public static final int f6766i = 128;

    /* renamed from: j  reason: collision with root package name */
    public static final int f6767j = 256;

    /* renamed from: k  reason: collision with root package name */
    public static final int f6768k = 512;

    /* renamed from: l  reason: collision with root package name */
    public static final int f6769l = 1024;

    /* renamed from: m  reason: collision with root package name */
    public static final int f6770m = 257;

    /* renamed from: n  reason: collision with root package name */
    static boolean[] f6771n = new boolean[3];

    /* renamed from: o  reason: collision with root package name */
    static final int f6772o = 0;

    /* renamed from: p  reason: collision with root package name */
    static final int f6773p = 1;

    /* renamed from: q  reason: collision with root package name */
    static final int f6774q = 2;

    static void a(d dVar, e eVar, ConstraintWidget constraintWidget) {
        constraintWidget.f6563t = -1;
        constraintWidget.f6565u = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dVar.f6528b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.f6528b0[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i10 = constraintWidget.Q.f6495g;
            int m02 = dVar.m0() - constraintWidget.S.f6495g;
            ConstraintAnchor constraintAnchor = constraintWidget.Q;
            constraintAnchor.f6497i = eVar.u(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.S;
            constraintAnchor2.f6497i = eVar.u(constraintAnchor2);
            eVar.f(constraintWidget.Q.f6497i, i10);
            eVar.f(constraintWidget.S.f6497i, m02);
            constraintWidget.f6563t = 2;
            constraintWidget.C1(i10, m02);
        }
        if (dVar.f6528b0[1] != dimensionBehaviour2 && constraintWidget.f6528b0[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i11 = constraintWidget.R.f6495g;
            int D = dVar.D() - constraintWidget.T.f6495g;
            ConstraintAnchor constraintAnchor3 = constraintWidget.R;
            constraintAnchor3.f6497i = eVar.u(constraintAnchor3);
            ConstraintAnchor constraintAnchor4 = constraintWidget.T;
            constraintAnchor4.f6497i = eVar.u(constraintAnchor4);
            eVar.f(constraintWidget.R.f6497i, i11);
            eVar.f(constraintWidget.T.f6497i, D);
            if (constraintWidget.f6552n0 > 0 || constraintWidget.l0() == 8) {
                ConstraintAnchor constraintAnchor5 = constraintWidget.U;
                constraintAnchor5.f6497i = eVar.u(constraintAnchor5);
                eVar.f(constraintWidget.U.f6497i, constraintWidget.f6552n0 + i11);
            }
            constraintWidget.f6565u = 2;
            constraintWidget.X1(i11, D);
        }
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
