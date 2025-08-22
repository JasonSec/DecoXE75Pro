package androidx.constraintlayout.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.f;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.widget.e;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class ConstraintLayout extends ViewGroup {
    private static final String A = "ConstraintLayout";
    private static final boolean B = true;
    private static final boolean C = false;
    private static final boolean D = false;
    private static final boolean E = false;
    private static final boolean F = false;
    public static final int G = 0;
    private static f H = null;

    /* renamed from: z  reason: collision with root package name */
    public static final String f7551z = "ConstraintLayout-2.1.4";

    /* renamed from: a  reason: collision with root package name */
    SparseArray<View> f7552a = new SparseArray<>();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<ConstraintHelper> f7553b = new ArrayList<>(4);
    /* access modifiers changed from: protected */

    /* renamed from: c  reason: collision with root package name */
    public d f7554c = new d();

    /* renamed from: d  reason: collision with root package name */
    private int f7555d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f7556e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f7557f = Integer.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    private int f7558g = Integer.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f7559h = true;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f7560i = 257;

    /* renamed from: j  reason: collision with root package name */
    private c f7561j = null;

    /* renamed from: k  reason: collision with root package name */
    protected a f7562k = null;

    /* renamed from: l  reason: collision with root package name */
    private int f7563l = -1;

    /* renamed from: m  reason: collision with root package name */
    private HashMap<String, Integer> f7564m = new HashMap<>();

    /* renamed from: n  reason: collision with root package name */
    private int f7565n = -1;

    /* renamed from: o  reason: collision with root package name */
    private int f7566o = -1;

    /* renamed from: p  reason: collision with root package name */
    int f7567p = -1;

    /* renamed from: q  reason: collision with root package name */
    int f7568q = -1;

    /* renamed from: r  reason: collision with root package name */
    int f7569r = 0;

    /* renamed from: s  reason: collision with root package name */
    int f7570s = 0;

    /* renamed from: t  reason: collision with root package name */
    private SparseArray<ConstraintWidget> f7571t = new SparseArray<>();

    /* renamed from: u  reason: collision with root package name */
    private d f7572u;

    /* renamed from: v  reason: collision with root package name */
    private f f7573v;

    /* renamed from: w  reason: collision with root package name */
    c f7574w = new c(this);

    /* renamed from: x  reason: collision with root package name */
    private int f7575x = 0;

    /* renamed from: y  reason: collision with root package name */
    private int f7576y = 0;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7577a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f7577a = r0
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f7577a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f7577a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f7577a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r1 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.a.<clinit>():void");
        }
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public static final int A0 = Integer.MIN_VALUE;
        public static final int B0 = 0;
        public static final int C0 = 1;
        public static final int D0 = 1;
        public static final int E0 = 2;
        public static final int F0 = 3;
        public static final int G0 = 4;
        public static final int H0 = 5;
        public static final int I0 = 6;
        public static final int J0 = 7;
        public static final int K0 = 8;
        public static final int L0 = 1;
        public static final int M0 = 0;
        public static final int N0 = 2;
        public static final int O0 = 0;
        public static final int P0 = 1;
        public static final int Q0 = 2;
        public static final int R0 = 0;
        public static final int S0 = 1;
        public static final int T0 = 2;
        public static final int U0 = 3;

        /* renamed from: x0  reason: collision with root package name */
        public static final int f7578x0 = 0;

        /* renamed from: y0  reason: collision with root package name */
        public static final int f7579y0 = 0;

        /* renamed from: z0  reason: collision with root package name */
        public static final int f7580z0 = -1;
        public int A = Integer.MIN_VALUE;
        public int B = Integer.MIN_VALUE;
        public int C = Integer.MIN_VALUE;
        public int D = 0;
        boolean E = true;
        boolean F = true;
        public float G = 0.5f;
        public float H = 0.5f;
        public String I = null;
        float J = 0.0f;
        int K = 1;
        public float L = -1.0f;
        public float M = -1.0f;
        public int N = 0;
        public int O = 0;
        public int P = 0;
        public int Q = 0;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = 0;
        public float V = 1.0f;
        public float W = 1.0f;
        public int X = -1;
        public int Y = -1;
        public int Z = -1;

        /* renamed from: a  reason: collision with root package name */
        public int f7581a = -1;

        /* renamed from: a0  reason: collision with root package name */
        public boolean f7582a0 = false;

        /* renamed from: b  reason: collision with root package name */
        public int f7583b = -1;

        /* renamed from: b0  reason: collision with root package name */
        public boolean f7584b0 = false;

        /* renamed from: c  reason: collision with root package name */
        public float f7585c = -1.0f;

        /* renamed from: c0  reason: collision with root package name */
        public String f7586c0 = null;

        /* renamed from: d  reason: collision with root package name */
        public boolean f7587d = true;

        /* renamed from: d0  reason: collision with root package name */
        public int f7588d0 = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f7589e = -1;

        /* renamed from: e0  reason: collision with root package name */
        boolean f7590e0 = true;

        /* renamed from: f  reason: collision with root package name */
        public int f7591f = -1;

        /* renamed from: f0  reason: collision with root package name */
        boolean f7592f0 = true;

        /* renamed from: g  reason: collision with root package name */
        public int f7593g = -1;

        /* renamed from: g0  reason: collision with root package name */
        boolean f7594g0 = false;

        /* renamed from: h  reason: collision with root package name */
        public int f7595h = -1;

        /* renamed from: h0  reason: collision with root package name */
        boolean f7596h0 = false;

        /* renamed from: i  reason: collision with root package name */
        public int f7597i = -1;

        /* renamed from: i0  reason: collision with root package name */
        boolean f7598i0 = false;

        /* renamed from: j  reason: collision with root package name */
        public int f7599j = -1;

        /* renamed from: j0  reason: collision with root package name */
        boolean f7600j0 = false;

        /* renamed from: k  reason: collision with root package name */
        public int f7601k = -1;

        /* renamed from: k0  reason: collision with root package name */
        boolean f7602k0 = false;

        /* renamed from: l  reason: collision with root package name */
        public int f7603l = -1;

        /* renamed from: l0  reason: collision with root package name */
        int f7604l0 = -1;

        /* renamed from: m  reason: collision with root package name */
        public int f7605m = -1;

        /* renamed from: m0  reason: collision with root package name */
        int f7606m0 = -1;

        /* renamed from: n  reason: collision with root package name */
        public int f7607n = -1;

        /* renamed from: n0  reason: collision with root package name */
        int f7608n0 = -1;

        /* renamed from: o  reason: collision with root package name */
        public int f7609o = -1;

        /* renamed from: o0  reason: collision with root package name */
        int f7610o0 = -1;

        /* renamed from: p  reason: collision with root package name */
        public int f7611p = -1;

        /* renamed from: p0  reason: collision with root package name */
        int f7612p0 = Integer.MIN_VALUE;

        /* renamed from: q  reason: collision with root package name */
        public int f7613q = 0;

        /* renamed from: q0  reason: collision with root package name */
        int f7614q0 = Integer.MIN_VALUE;

        /* renamed from: r  reason: collision with root package name */
        public float f7615r = 0.0f;

        /* renamed from: r0  reason: collision with root package name */
        float f7616r0 = 0.5f;

        /* renamed from: s  reason: collision with root package name */
        public int f7617s = -1;

        /* renamed from: s0  reason: collision with root package name */
        int f7618s0;

        /* renamed from: t  reason: collision with root package name */
        public int f7619t = -1;

        /* renamed from: t0  reason: collision with root package name */
        int f7620t0;

        /* renamed from: u  reason: collision with root package name */
        public int f7621u = -1;

        /* renamed from: u0  reason: collision with root package name */
        float f7622u0;

        /* renamed from: v  reason: collision with root package name */
        public int f7623v = -1;

        /* renamed from: v0  reason: collision with root package name */
        ConstraintWidget f7624v0 = new ConstraintWidget();

        /* renamed from: w  reason: collision with root package name */
        public int f7625w = Integer.MIN_VALUE;

        /* renamed from: w0  reason: collision with root package name */
        public boolean f7626w0 = false;

        /* renamed from: x  reason: collision with root package name */
        public int f7627x = Integer.MIN_VALUE;

        /* renamed from: y  reason: collision with root package name */
        public int f7628y = Integer.MIN_VALUE;

        /* renamed from: z  reason: collision with root package name */
        public int f7629z = Integer.MIN_VALUE;

        private static class a {
            public static final int A = 26;
            public static final int B = 27;
            public static final int C = 28;
            public static final int D = 29;
            public static final int E = 30;
            public static final int F = 31;
            public static final int G = 32;
            public static final int H = 33;
            public static final int I = 34;
            public static final int J = 35;
            public static final int K = 36;
            public static final int L = 37;
            public static final int M = 38;
            public static final int N = 39;
            public static final int O = 40;
            public static final int P = 41;
            public static final int Q = 42;
            public static final int R = 43;
            public static final int S = 44;
            public static final int T = 45;
            public static final int U = 46;
            public static final int V = 47;
            public static final int W = 48;
            public static final int X = 49;
            public static final int Y = 50;
            public static final int Z = 51;

            /* renamed from: a  reason: collision with root package name */
            public static final int f7630a = 0;

            /* renamed from: a0  reason: collision with root package name */
            public static final int f7631a0 = 52;

            /* renamed from: b  reason: collision with root package name */
            public static final int f7632b = 1;

            /* renamed from: b0  reason: collision with root package name */
            public static final int f7633b0 = 53;

            /* renamed from: c  reason: collision with root package name */
            public static final int f7634c = 2;

            /* renamed from: c0  reason: collision with root package name */
            public static final int f7635c0 = 54;

            /* renamed from: d  reason: collision with root package name */
            public static final int f7636d = 3;

            /* renamed from: d0  reason: collision with root package name */
            public static final int f7637d0 = 55;

            /* renamed from: e  reason: collision with root package name */
            public static final int f7638e = 4;

            /* renamed from: e0  reason: collision with root package name */
            public static final int f7639e0 = 64;

            /* renamed from: f  reason: collision with root package name */
            public static final int f7640f = 5;

            /* renamed from: f0  reason: collision with root package name */
            public static final int f7641f0 = 65;

            /* renamed from: g  reason: collision with root package name */
            public static final int f7642g = 6;

            /* renamed from: g0  reason: collision with root package name */
            public static final int f7643g0 = 66;

            /* renamed from: h  reason: collision with root package name */
            public static final int f7644h = 7;

            /* renamed from: h0  reason: collision with root package name */
            public static final int f7645h0 = 67;

            /* renamed from: i  reason: collision with root package name */
            public static final int f7646i = 8;

            /* renamed from: i0  reason: collision with root package name */
            public static final SparseIntArray f7647i0;

            /* renamed from: j  reason: collision with root package name */
            public static final int f7648j = 9;

            /* renamed from: k  reason: collision with root package name */
            public static final int f7649k = 10;

            /* renamed from: l  reason: collision with root package name */
            public static final int f7650l = 11;

            /* renamed from: m  reason: collision with root package name */
            public static final int f7651m = 12;

            /* renamed from: n  reason: collision with root package name */
            public static final int f7652n = 13;

            /* renamed from: o  reason: collision with root package name */
            public static final int f7653o = 14;

            /* renamed from: p  reason: collision with root package name */
            public static final int f7654p = 15;

            /* renamed from: q  reason: collision with root package name */
            public static final int f7655q = 16;

            /* renamed from: r  reason: collision with root package name */
            public static final int f7656r = 17;

            /* renamed from: s  reason: collision with root package name */
            public static final int f7657s = 18;

            /* renamed from: t  reason: collision with root package name */
            public static final int f7658t = 19;

            /* renamed from: u  reason: collision with root package name */
            public static final int f7659u = 20;

            /* renamed from: v  reason: collision with root package name */
            public static final int f7660v = 21;

            /* renamed from: w  reason: collision with root package name */
            public static final int f7661w = 22;

            /* renamed from: x  reason: collision with root package name */
            public static final int f7662x = 23;

            /* renamed from: y  reason: collision with root package name */
            public static final int f7663y = 24;

            /* renamed from: z  reason: collision with root package name */
            public static final int f7664z = 25;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f7647i0 = sparseIntArray;
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_guidelineUseRtl, 67);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(e.m.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }

            private a() {
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x01fb, code lost:
            android.util.Log.e(androidx.constraintlayout.widget.ConstraintLayout.A, r5);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public b(android.content.Context r11, android.util.AttributeSet r12) {
            /*
                r10 = this;
                r10.<init>(r11, r12)
                r0 = -1
                r10.f7581a = r0
                r10.f7583b = r0
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                r10.f7585c = r1
                r2 = 1
                r10.f7587d = r2
                r10.f7589e = r0
                r10.f7591f = r0
                r10.f7593g = r0
                r10.f7595h = r0
                r10.f7597i = r0
                r10.f7599j = r0
                r10.f7601k = r0
                r10.f7603l = r0
                r10.f7605m = r0
                r10.f7607n = r0
                r10.f7609o = r0
                r10.f7611p = r0
                r3 = 0
                r10.f7613q = r3
                r4 = 0
                r10.f7615r = r4
                r10.f7617s = r0
                r10.f7619t = r0
                r10.f7621u = r0
                r10.f7623v = r0
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r10.f7625w = r5
                r10.f7627x = r5
                r10.f7628y = r5
                r10.f7629z = r5
                r10.A = r5
                r10.B = r5
                r10.C = r5
                r10.D = r3
                r10.E = r2
                r10.F = r2
                r6 = 1056964608(0x3f000000, float:0.5)
                r10.G = r6
                r10.H = r6
                r7 = 0
                r10.I = r7
                r10.J = r4
                r10.K = r2
                r10.L = r1
                r10.M = r1
                r10.N = r3
                r10.O = r3
                r10.P = r3
                r10.Q = r3
                r10.R = r3
                r10.S = r3
                r10.T = r3
                r10.U = r3
                r1 = 1065353216(0x3f800000, float:1.0)
                r10.V = r1
                r10.W = r1
                r10.X = r0
                r10.Y = r0
                r10.Z = r0
                r10.f7582a0 = r3
                r10.f7584b0 = r3
                r10.f7586c0 = r7
                r10.f7588d0 = r3
                r10.f7590e0 = r2
                r10.f7592f0 = r2
                r10.f7594g0 = r3
                r10.f7596h0 = r3
                r10.f7598i0 = r3
                r10.f7600j0 = r3
                r10.f7602k0 = r3
                r10.f7604l0 = r0
                r10.f7606m0 = r0
                r10.f7608n0 = r0
                r10.f7610o0 = r0
                r10.f7612p0 = r5
                r10.f7614q0 = r5
                r10.f7616r0 = r6
                androidx.constraintlayout.core.widgets.ConstraintWidget r1 = new androidx.constraintlayout.core.widgets.ConstraintWidget
                r1.<init>()
                r10.f7624v0 = r1
                r10.f7626w0 = r3
                int[] r1 = androidx.constraintlayout.widget.e.m.ConstraintLayout_Layout
                android.content.res.TypedArray r11 = r11.obtainStyledAttributes(r12, r1)
                int r12 = r11.getIndexCount()
                r1 = r3
            L_0x00b0:
                if (r1 >= r12) goto L_0x03a2
                int r5 = r11.getIndex(r1)
                android.util.SparseIntArray r6 = androidx.constraintlayout.widget.ConstraintLayout.b.a.f7647i0
                int r6 = r6.get(r5)
                java.lang.String r7 = "ConstraintLayout"
                r8 = 2
                r9 = -2
                switch(r6) {
                    case 1: goto L_0x0396;
                    case 2: goto L_0x0385;
                    case 3: goto L_0x037c;
                    case 4: goto L_0x0367;
                    case 5: goto L_0x035e;
                    case 6: goto L_0x0355;
                    case 7: goto L_0x034c;
                    case 8: goto L_0x033b;
                    case 9: goto L_0x032a;
                    case 10: goto L_0x0318;
                    case 11: goto L_0x0306;
                    case 12: goto L_0x02f4;
                    case 13: goto L_0x02e2;
                    case 14: goto L_0x02d0;
                    case 15: goto L_0x02be;
                    case 16: goto L_0x02ac;
                    case 17: goto L_0x029a;
                    case 18: goto L_0x0288;
                    case 19: goto L_0x0276;
                    case 20: goto L_0x0264;
                    case 21: goto L_0x025a;
                    case 22: goto L_0x0250;
                    case 23: goto L_0x0246;
                    case 24: goto L_0x023c;
                    case 25: goto L_0x0232;
                    case 26: goto L_0x0228;
                    case 27: goto L_0x021e;
                    case 28: goto L_0x0214;
                    case 29: goto L_0x020a;
                    case 30: goto L_0x0200;
                    case 31: goto L_0x01f1;
                    case 32: goto L_0x01e6;
                    case 33: goto L_0x01d0;
                    case 34: goto L_0x01ba;
                    case 35: goto L_0x01aa;
                    case 36: goto L_0x0194;
                    case 37: goto L_0x017e;
                    case 38: goto L_0x016e;
                    default: goto L_0x00c3;
                }
            L_0x00c3:
                switch(r6) {
                    case 44: goto L_0x0165;
                    case 45: goto L_0x015b;
                    case 46: goto L_0x0151;
                    case 47: goto L_0x0149;
                    case 48: goto L_0x0141;
                    case 49: goto L_0x0137;
                    case 50: goto L_0x012d;
                    case 51: goto L_0x0125;
                    case 52: goto L_0x0113;
                    case 53: goto L_0x0101;
                    case 54: goto L_0x00f7;
                    case 55: goto L_0x00ed;
                    default: goto L_0x00c6;
                }
            L_0x00c6:
                switch(r6) {
                    case 64: goto L_0x00e6;
                    case 65: goto L_0x00df;
                    case 66: goto L_0x00d5;
                    case 67: goto L_0x00cb;
                    default: goto L_0x00c9;
                }
            L_0x00c9:
                goto L_0x039e
            L_0x00cb:
                boolean r6 = r10.f7587d
                boolean r5 = r11.getBoolean(r5, r6)
                r10.f7587d = r5
                goto L_0x039e
            L_0x00d5:
                int r6 = r10.f7588d0
                int r5 = r11.getInt(r5, r6)
                r10.f7588d0 = r5
                goto L_0x039e
            L_0x00df:
                androidx.constraintlayout.widget.c.A0(r10, r11, r5, r2)
                r10.F = r2
                goto L_0x039e
            L_0x00e6:
                androidx.constraintlayout.widget.c.A0(r10, r11, r5, r3)
                r10.E = r2
                goto L_0x039e
            L_0x00ed:
                int r6 = r10.C
                int r5 = r11.getDimensionPixelSize(r5, r6)
                r10.C = r5
                goto L_0x039e
            L_0x00f7:
                int r6 = r10.D
                int r5 = r11.getDimensionPixelSize(r5, r6)
                r10.D = r5
                goto L_0x039e
            L_0x0101:
                int r6 = r10.f7609o
                int r6 = r11.getResourceId(r5, r6)
                r10.f7609o = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7609o = r5
                goto L_0x039e
            L_0x0113:
                int r6 = r10.f7607n
                int r6 = r11.getResourceId(r5, r6)
                r10.f7607n = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7607n = r5
                goto L_0x039e
            L_0x0125:
                java.lang.String r5 = r11.getString(r5)
                r10.f7586c0 = r5
                goto L_0x039e
            L_0x012d:
                int r6 = r10.Y
                int r5 = r11.getDimensionPixelOffset(r5, r6)
                r10.Y = r5
                goto L_0x039e
            L_0x0137:
                int r6 = r10.X
                int r5 = r11.getDimensionPixelOffset(r5, r6)
                r10.X = r5
                goto L_0x039e
            L_0x0141:
                int r5 = r11.getInt(r5, r3)
                r10.O = r5
                goto L_0x039e
            L_0x0149:
                int r5 = r11.getInt(r5, r3)
                r10.N = r5
                goto L_0x039e
            L_0x0151:
                float r6 = r10.M
                float r5 = r11.getFloat(r5, r6)
                r10.M = r5
                goto L_0x039e
            L_0x015b:
                float r6 = r10.L
                float r5 = r11.getFloat(r5, r6)
                r10.L = r5
                goto L_0x039e
            L_0x0165:
                java.lang.String r5 = r11.getString(r5)
                androidx.constraintlayout.widget.c.C0(r10, r5)
                goto L_0x039e
            L_0x016e:
                float r6 = r10.W
                float r5 = r11.getFloat(r5, r6)
                float r5 = java.lang.Math.max(r4, r5)
                r10.W = r5
                r10.Q = r8
                goto L_0x039e
            L_0x017e:
                int r6 = r10.U     // Catch:{ Exception -> 0x0188 }
                int r6 = r11.getDimensionPixelSize(r5, r6)     // Catch:{ Exception -> 0x0188 }
                r10.U = r6     // Catch:{ Exception -> 0x0188 }
                goto L_0x039e
            L_0x0188:
                int r6 = r10.U
                int r5 = r11.getInt(r5, r6)
                if (r5 != r9) goto L_0x039e
                r10.U = r9
                goto L_0x039e
            L_0x0194:
                int r6 = r10.S     // Catch:{ Exception -> 0x019e }
                int r6 = r11.getDimensionPixelSize(r5, r6)     // Catch:{ Exception -> 0x019e }
                r10.S = r6     // Catch:{ Exception -> 0x019e }
                goto L_0x039e
            L_0x019e:
                int r6 = r10.S
                int r5 = r11.getInt(r5, r6)
                if (r5 != r9) goto L_0x039e
                r10.S = r9
                goto L_0x039e
            L_0x01aa:
                float r6 = r10.V
                float r5 = r11.getFloat(r5, r6)
                float r5 = java.lang.Math.max(r4, r5)
                r10.V = r5
                r10.P = r8
                goto L_0x039e
            L_0x01ba:
                int r6 = r10.T     // Catch:{ Exception -> 0x01c4 }
                int r6 = r11.getDimensionPixelSize(r5, r6)     // Catch:{ Exception -> 0x01c4 }
                r10.T = r6     // Catch:{ Exception -> 0x01c4 }
                goto L_0x039e
            L_0x01c4:
                int r6 = r10.T
                int r5 = r11.getInt(r5, r6)
                if (r5 != r9) goto L_0x039e
                r10.T = r9
                goto L_0x039e
            L_0x01d0:
                int r6 = r10.R     // Catch:{ Exception -> 0x01da }
                int r6 = r11.getDimensionPixelSize(r5, r6)     // Catch:{ Exception -> 0x01da }
                r10.R = r6     // Catch:{ Exception -> 0x01da }
                goto L_0x039e
            L_0x01da:
                int r6 = r10.R
                int r5 = r11.getInt(r5, r6)
                if (r5 != r9) goto L_0x039e
                r10.R = r9
                goto L_0x039e
            L_0x01e6:
                int r5 = r11.getInt(r5, r3)
                r10.Q = r5
                if (r5 != r2) goto L_0x039e
                java.lang.String r5 = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead."
                goto L_0x01fb
            L_0x01f1:
                int r5 = r11.getInt(r5, r3)
                r10.P = r5
                if (r5 != r2) goto L_0x039e
                java.lang.String r5 = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead."
            L_0x01fb:
                android.util.Log.e(r7, r5)
                goto L_0x039e
            L_0x0200:
                float r6 = r10.H
                float r5 = r11.getFloat(r5, r6)
                r10.H = r5
                goto L_0x039e
            L_0x020a:
                float r6 = r10.G
                float r5 = r11.getFloat(r5, r6)
                r10.G = r5
                goto L_0x039e
            L_0x0214:
                boolean r6 = r10.f7584b0
                boolean r5 = r11.getBoolean(r5, r6)
                r10.f7584b0 = r5
                goto L_0x039e
            L_0x021e:
                boolean r6 = r10.f7582a0
                boolean r5 = r11.getBoolean(r5, r6)
                r10.f7582a0 = r5
                goto L_0x039e
            L_0x0228:
                int r6 = r10.B
                int r5 = r11.getDimensionPixelSize(r5, r6)
                r10.B = r5
                goto L_0x039e
            L_0x0232:
                int r6 = r10.A
                int r5 = r11.getDimensionPixelSize(r5, r6)
                r10.A = r5
                goto L_0x039e
            L_0x023c:
                int r6 = r10.f7629z
                int r5 = r11.getDimensionPixelSize(r5, r6)
                r10.f7629z = r5
                goto L_0x039e
            L_0x0246:
                int r6 = r10.f7628y
                int r5 = r11.getDimensionPixelSize(r5, r6)
                r10.f7628y = r5
                goto L_0x039e
            L_0x0250:
                int r6 = r10.f7627x
                int r5 = r11.getDimensionPixelSize(r5, r6)
                r10.f7627x = r5
                goto L_0x039e
            L_0x025a:
                int r6 = r10.f7625w
                int r5 = r11.getDimensionPixelSize(r5, r6)
                r10.f7625w = r5
                goto L_0x039e
            L_0x0264:
                int r6 = r10.f7623v
                int r6 = r11.getResourceId(r5, r6)
                r10.f7623v = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7623v = r5
                goto L_0x039e
            L_0x0276:
                int r6 = r10.f7621u
                int r6 = r11.getResourceId(r5, r6)
                r10.f7621u = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7621u = r5
                goto L_0x039e
            L_0x0288:
                int r6 = r10.f7619t
                int r6 = r11.getResourceId(r5, r6)
                r10.f7619t = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7619t = r5
                goto L_0x039e
            L_0x029a:
                int r6 = r10.f7617s
                int r6 = r11.getResourceId(r5, r6)
                r10.f7617s = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7617s = r5
                goto L_0x039e
            L_0x02ac:
                int r6 = r10.f7605m
                int r6 = r11.getResourceId(r5, r6)
                r10.f7605m = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7605m = r5
                goto L_0x039e
            L_0x02be:
                int r6 = r10.f7603l
                int r6 = r11.getResourceId(r5, r6)
                r10.f7603l = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7603l = r5
                goto L_0x039e
            L_0x02d0:
                int r6 = r10.f7601k
                int r6 = r11.getResourceId(r5, r6)
                r10.f7601k = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7601k = r5
                goto L_0x039e
            L_0x02e2:
                int r6 = r10.f7599j
                int r6 = r11.getResourceId(r5, r6)
                r10.f7599j = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7599j = r5
                goto L_0x039e
            L_0x02f4:
                int r6 = r10.f7597i
                int r6 = r11.getResourceId(r5, r6)
                r10.f7597i = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7597i = r5
                goto L_0x039e
            L_0x0306:
                int r6 = r10.f7595h
                int r6 = r11.getResourceId(r5, r6)
                r10.f7595h = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7595h = r5
                goto L_0x039e
            L_0x0318:
                int r6 = r10.f7593g
                int r6 = r11.getResourceId(r5, r6)
                r10.f7593g = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7593g = r5
                goto L_0x039e
            L_0x032a:
                int r6 = r10.f7591f
                int r6 = r11.getResourceId(r5, r6)
                r10.f7591f = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7591f = r5
                goto L_0x039e
            L_0x033b:
                int r6 = r10.f7589e
                int r6 = r11.getResourceId(r5, r6)
                r10.f7589e = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7589e = r5
                goto L_0x039e
            L_0x034c:
                float r6 = r10.f7585c
                float r5 = r11.getFloat(r5, r6)
                r10.f7585c = r5
                goto L_0x039e
            L_0x0355:
                int r6 = r10.f7583b
                int r5 = r11.getDimensionPixelOffset(r5, r6)
                r10.f7583b = r5
                goto L_0x039e
            L_0x035e:
                int r6 = r10.f7581a
                int r5 = r11.getDimensionPixelOffset(r5, r6)
                r10.f7581a = r5
                goto L_0x039e
            L_0x0367:
                float r6 = r10.f7615r
                float r5 = r11.getFloat(r5, r6)
                r6 = 1135869952(0x43b40000, float:360.0)
                float r5 = r5 % r6
                r10.f7615r = r5
                int r7 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
                if (r7 >= 0) goto L_0x039e
                float r5 = r6 - r5
                float r5 = r5 % r6
                r10.f7615r = r5
                goto L_0x039e
            L_0x037c:
                int r6 = r10.f7613q
                int r5 = r11.getDimensionPixelSize(r5, r6)
                r10.f7613q = r5
                goto L_0x039e
            L_0x0385:
                int r6 = r10.f7611p
                int r6 = r11.getResourceId(r5, r6)
                r10.f7611p = r6
                if (r6 != r0) goto L_0x039e
                int r5 = r11.getInt(r5, r0)
                r10.f7611p = r5
                goto L_0x039e
            L_0x0396:
                int r6 = r10.Z
                int r5 = r11.getInt(r5, r6)
                r10.Z = r5
            L_0x039e:
                int r1 = r1 + 1
                goto L_0x00b0
            L_0x03a2:
                r11.recycle()
                r10.e()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.<init>(android.content.Context, android.util.AttributeSet):void");
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public b(b bVar) {
            super(bVar);
            this.f7581a = bVar.f7581a;
            this.f7583b = bVar.f7583b;
            this.f7585c = bVar.f7585c;
            this.f7587d = bVar.f7587d;
            this.f7589e = bVar.f7589e;
            this.f7591f = bVar.f7591f;
            this.f7593g = bVar.f7593g;
            this.f7595h = bVar.f7595h;
            this.f7597i = bVar.f7597i;
            this.f7599j = bVar.f7599j;
            this.f7601k = bVar.f7601k;
            this.f7603l = bVar.f7603l;
            this.f7605m = bVar.f7605m;
            this.f7607n = bVar.f7607n;
            this.f7609o = bVar.f7609o;
            this.f7611p = bVar.f7611p;
            this.f7613q = bVar.f7613q;
            this.f7615r = bVar.f7615r;
            this.f7617s = bVar.f7617s;
            this.f7619t = bVar.f7619t;
            this.f7621u = bVar.f7621u;
            this.f7623v = bVar.f7623v;
            this.f7625w = bVar.f7625w;
            this.f7627x = bVar.f7627x;
            this.f7628y = bVar.f7628y;
            this.f7629z = bVar.f7629z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.f7582a0 = bVar.f7582a0;
            this.f7584b0 = bVar.f7584b0;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.T = bVar.T;
            this.S = bVar.S;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f7590e0 = bVar.f7590e0;
            this.f7592f0 = bVar.f7592f0;
            this.f7594g0 = bVar.f7594g0;
            this.f7596h0 = bVar.f7596h0;
            this.f7604l0 = bVar.f7604l0;
            this.f7606m0 = bVar.f7606m0;
            this.f7608n0 = bVar.f7608n0;
            this.f7610o0 = bVar.f7610o0;
            this.f7612p0 = bVar.f7612p0;
            this.f7614q0 = bVar.f7614q0;
            this.f7616r0 = bVar.f7616r0;
            this.f7586c0 = bVar.f7586c0;
            this.f7588d0 = bVar.f7588d0;
            this.f7624v0 = bVar.f7624v0;
            this.E = bVar.E;
            this.F = bVar.F;
        }

        public String a() {
            return this.f7586c0;
        }

        public ConstraintWidget b() {
            return this.f7624v0;
        }

        public void c() {
            ConstraintWidget constraintWidget = this.f7624v0;
            if (constraintWidget != null) {
                constraintWidget.R0();
            }
        }

        public void d(String str) {
            this.f7624v0.j1(str);
        }

        public void e() {
            this.f7596h0 = false;
            this.f7590e0 = true;
            this.f7592f0 = true;
            int i10 = this.width;
            if (i10 == -2 && this.f7582a0) {
                this.f7590e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i11 = this.height;
            if (i11 == -2 && this.f7584b0) {
                this.f7592f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f7590e0 = false;
                if (i10 == 0 && this.P == 1) {
                    this.width = -2;
                    this.f7582a0 = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f7592f0 = false;
                if (i11 == 0 && this.Q == 1) {
                    this.height = -2;
                    this.f7584b0 = true;
                }
            }
            if (this.f7585c != -1.0f || this.f7581a != -1 || this.f7583b != -1) {
                this.f7596h0 = true;
                this.f7590e0 = true;
                this.f7592f0 = true;
                if (!(this.f7624v0 instanceof androidx.constraintlayout.core.widgets.f)) {
                    this.f7624v0 = new androidx.constraintlayout.core.widgets.f();
                }
                ((androidx.constraintlayout.core.widgets.f) this.f7624v0).B2(this.Z);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:72:0x00d0, code lost:
            if (r1 > 0) goto L_0x00d2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x00df, code lost:
            if (r1 > 0) goto L_0x00d2;
         */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0058  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x005e  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0064  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x007a  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x0082  */
        /* JADX WARNING: Removed duplicated region for block: B:81:0x00e6  */
        /* JADX WARNING: Removed duplicated region for block: B:85:0x00f1  */
        @android.annotation.TargetApi(17)
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void resolveLayoutDirection(int r11) {
            /*
                r10 = this;
                int r0 = r10.leftMargin
                int r1 = r10.rightMargin
                super.resolveLayoutDirection(r11)
                int r11 = r10.getLayoutDirection()
                r2 = 0
                r3 = 1
                if (r3 != r11) goto L_0x0011
                r11 = r3
                goto L_0x0012
            L_0x0011:
                r11 = r2
            L_0x0012:
                r4 = -1
                r10.f7608n0 = r4
                r10.f7610o0 = r4
                r10.f7604l0 = r4
                r10.f7606m0 = r4
                int r5 = r10.f7625w
                r10.f7612p0 = r5
                int r5 = r10.f7628y
                r10.f7614q0 = r5
                float r5 = r10.G
                r10.f7616r0 = r5
                int r6 = r10.f7581a
                r10.f7618s0 = r6
                int r7 = r10.f7583b
                r10.f7620t0 = r7
                float r8 = r10.f7585c
                r10.f7622u0 = r8
                r9 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r11 == 0) goto L_0x0092
                int r11 = r10.f7617s
                if (r11 == r4) goto L_0x003f
                r10.f7608n0 = r11
            L_0x003d:
                r2 = r3
                goto L_0x0046
            L_0x003f:
                int r11 = r10.f7619t
                if (r11 == r4) goto L_0x0046
                r10.f7610o0 = r11
                goto L_0x003d
            L_0x0046:
                int r11 = r10.f7621u
                if (r11 == r4) goto L_0x004d
                r10.f7606m0 = r11
                r2 = r3
            L_0x004d:
                int r11 = r10.f7623v
                if (r11 == r4) goto L_0x0054
                r10.f7604l0 = r11
                r2 = r3
            L_0x0054:
                int r11 = r10.A
                if (r11 == r9) goto L_0x005a
                r10.f7614q0 = r11
            L_0x005a:
                int r11 = r10.B
                if (r11 == r9) goto L_0x0060
                r10.f7612p0 = r11
            L_0x0060:
                r11 = 1065353216(0x3f800000, float:1.0)
                if (r2 == 0) goto L_0x0068
                float r2 = r11 - r5
                r10.f7616r0 = r2
            L_0x0068:
                boolean r2 = r10.f7596h0
                if (r2 == 0) goto L_0x00b6
                int r2 = r10.Z
                if (r2 != r3) goto L_0x00b6
                boolean r2 = r10.f7587d
                if (r2 == 0) goto L_0x00b6
                r2 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r3 == 0) goto L_0x0082
                float r11 = r11 - r8
                r10.f7622u0 = r11
                r10.f7618s0 = r4
                r10.f7620t0 = r4
                goto L_0x00b6
            L_0x0082:
                if (r6 == r4) goto L_0x008b
                r10.f7620t0 = r6
                r10.f7618s0 = r4
            L_0x0088:
                r10.f7622u0 = r2
                goto L_0x00b6
            L_0x008b:
                if (r7 == r4) goto L_0x00b6
                r10.f7618s0 = r7
                r10.f7620t0 = r4
                goto L_0x0088
            L_0x0092:
                int r11 = r10.f7617s
                if (r11 == r4) goto L_0x0098
                r10.f7606m0 = r11
            L_0x0098:
                int r11 = r10.f7619t
                if (r11 == r4) goto L_0x009e
                r10.f7604l0 = r11
            L_0x009e:
                int r11 = r10.f7621u
                if (r11 == r4) goto L_0x00a4
                r10.f7608n0 = r11
            L_0x00a4:
                int r11 = r10.f7623v
                if (r11 == r4) goto L_0x00aa
                r10.f7610o0 = r11
            L_0x00aa:
                int r11 = r10.A
                if (r11 == r9) goto L_0x00b0
                r10.f7612p0 = r11
            L_0x00b0:
                int r11 = r10.B
                if (r11 == r9) goto L_0x00b6
                r10.f7614q0 = r11
            L_0x00b6:
                int r11 = r10.f7621u
                if (r11 != r4) goto L_0x00fe
                int r11 = r10.f7623v
                if (r11 != r4) goto L_0x00fe
                int r11 = r10.f7619t
                if (r11 != r4) goto L_0x00fe
                int r11 = r10.f7617s
                if (r11 != r4) goto L_0x00fe
                int r11 = r10.f7593g
                if (r11 == r4) goto L_0x00d5
                r10.f7608n0 = r11
                int r11 = r10.rightMargin
                if (r11 > 0) goto L_0x00e2
                if (r1 <= 0) goto L_0x00e2
            L_0x00d2:
                r10.rightMargin = r1
                goto L_0x00e2
            L_0x00d5:
                int r11 = r10.f7595h
                if (r11 == r4) goto L_0x00e2
                r10.f7610o0 = r11
                int r11 = r10.rightMargin
                if (r11 > 0) goto L_0x00e2
                if (r1 <= 0) goto L_0x00e2
                goto L_0x00d2
            L_0x00e2:
                int r11 = r10.f7589e
                if (r11 == r4) goto L_0x00f1
                r10.f7604l0 = r11
                int r11 = r10.leftMargin
                if (r11 > 0) goto L_0x00fe
                if (r0 <= 0) goto L_0x00fe
            L_0x00ee:
                r10.leftMargin = r0
                goto L_0x00fe
            L_0x00f1:
                int r11 = r10.f7591f
                if (r11 == r4) goto L_0x00fe
                r10.f7606m0 = r11
                int r11 = r10.leftMargin
                if (r11 > 0) goto L_0x00fe
                if (r0 <= 0) goto L_0x00fe
                goto L_0x00ee
            L_0x00fe:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.resolveLayoutDirection(int):void");
        }
    }

    class c implements b.C0044b {

        /* renamed from: a  reason: collision with root package name */
        ConstraintLayout f7665a;

        /* renamed from: b  reason: collision with root package name */
        int f7666b;

        /* renamed from: c  reason: collision with root package name */
        int f7667c;

        /* renamed from: d  reason: collision with root package name */
        int f7668d;

        /* renamed from: e  reason: collision with root package name */
        int f7669e;

        /* renamed from: f  reason: collision with root package name */
        int f7670f;

        /* renamed from: g  reason: collision with root package name */
        int f7671g;

        public c(ConstraintLayout constraintLayout) {
            this.f7665a = constraintLayout;
        }

        private boolean d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }

        public final void a() {
            int childCount = this.f7665a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f7665a.getChildAt(i10);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).b(this.f7665a);
                }
            }
            int size = this.f7665a.f7553b.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((ConstraintHelper) this.f7665a.f7553b.get(i11)).E(this.f7665a);
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:104:0x0187  */
        /* JADX WARNING: Removed duplicated region for block: B:105:0x0189  */
        /* JADX WARNING: Removed duplicated region for block: B:107:0x018c  */
        /* JADX WARNING: Removed duplicated region for block: B:111:0x01a3  */
        /* JADX WARNING: Removed duplicated region for block: B:112:0x01a5  */
        /* JADX WARNING: Removed duplicated region for block: B:114:0x01a8  */
        /* JADX WARNING: Removed duplicated region for block: B:115:0x01aa  */
        /* JADX WARNING: Removed duplicated region for block: B:120:0x01b4  */
        /* JADX WARNING: Removed duplicated region for block: B:121:0x01b6  */
        /* JADX WARNING: Removed duplicated region for block: B:125:0x01be  */
        /* JADX WARNING: Removed duplicated region for block: B:126:0x01c0  */
        /* JADX WARNING: Removed duplicated region for block: B:131:0x01ca  */
        /* JADX WARNING: Removed duplicated region for block: B:132:0x01cc  */
        /* JADX WARNING: Removed duplicated region for block: B:136:0x01d5  */
        /* JADX WARNING: Removed duplicated region for block: B:137:0x01d7  */
        /* JADX WARNING: Removed duplicated region for block: B:139:0x01da A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:140:0x01db  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x00b6  */
        @android.annotation.SuppressLint({"WrongCall"})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(androidx.constraintlayout.core.widgets.ConstraintWidget r18, androidx.constraintlayout.core.widgets.analyzer.b.a r19) {
            /*
                r17 = this;
                r0 = r17
                r1 = r18
                r2 = r19
                if (r1 != 0) goto L_0x0009
                return
            L_0x0009:
                int r3 = r18.l0()
                r4 = 8
                r5 = 0
                if (r3 != r4) goto L_0x001f
                boolean r3 = r18.C0()
                if (r3 != 0) goto L_0x001f
                r2.f6620e = r5
                r2.f6621f = r5
                r2.f6622g = r5
                return
            L_0x001f:
                androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r18.U()
                if (r3 != 0) goto L_0x0026
                return
            L_0x0026:
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = r2.f6616a
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = r2.f6617b
                int r6 = r2.f6618c
                int r7 = r2.f6619d
                int r8 = r0.f7666b
                int r9 = r0.f7667c
                int r8 = r8 + r9
                int r9 = r0.f7668d
                java.lang.Object r10 = r18.w()
                android.view.View r10 = (android.view.View) r10
                int[] r11 = androidx.constraintlayout.widget.ConstraintLayout.a.f7577a
                int r12 = r3.ordinal()
                r12 = r11[r12]
                r13 = 4
                r14 = 3
                r15 = 2
                r5 = 1
                if (r12 == r5) goto L_0x00a8
                if (r12 == r15) goto L_0x00a0
                if (r12 == r14) goto L_0x0097
                if (r12 == r13) goto L_0x0051
                r6 = 0
                goto L_0x00ae
            L_0x0051:
                int r6 = r0.f7670f
                r12 = -2
                int r6 = android.view.ViewGroup.getChildMeasureSpec(r6, r9, r12)
                int r9 = r1.f6569w
                if (r9 != r5) goto L_0x005e
                r9 = r5
                goto L_0x005f
            L_0x005e:
                r9 = 0
            L_0x005f:
                int r12 = r2.f6625j
                int r13 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6614l
                if (r12 == r13) goto L_0x0069
                int r13 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6615m
                if (r12 != r13) goto L_0x00ae
            L_0x0069:
                int r12 = r10.getMeasuredHeight()
                int r13 = r18.D()
                if (r12 != r13) goto L_0x0075
                r12 = r5
                goto L_0x0076
            L_0x0075:
                r12 = 0
            L_0x0076:
                int r13 = r2.f6625j
                int r14 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6615m
                if (r13 == r14) goto L_0x008f
                if (r9 == 0) goto L_0x008f
                if (r9 == 0) goto L_0x0082
                if (r12 != 0) goto L_0x008f
            L_0x0082:
                boolean r9 = r10 instanceof androidx.constraintlayout.widget.Placeholder
                if (r9 != 0) goto L_0x008f
                boolean r9 = r18.G0()
                if (r9 == 0) goto L_0x008d
                goto L_0x008f
            L_0x008d:
                r9 = 0
                goto L_0x0090
            L_0x008f:
                r9 = r5
            L_0x0090:
                if (r9 == 0) goto L_0x00ae
                int r6 = r18.m0()
                goto L_0x00a8
            L_0x0097:
                int r6 = r0.f7670f
                int r12 = r18.I()
                int r9 = r9 + r12
                r12 = -1
                goto L_0x00a3
            L_0x00a0:
                int r6 = r0.f7670f
                r12 = -2
            L_0x00a3:
                int r6 = android.view.ViewGroup.getChildMeasureSpec(r6, r9, r12)
                goto L_0x00ae
            L_0x00a8:
                r9 = 1073741824(0x40000000, float:2.0)
                int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r9)
            L_0x00ae:
                int r9 = r4.ordinal()
                r9 = r11[r9]
                if (r9 == r5) goto L_0x0117
                if (r9 == r15) goto L_0x010f
                r7 = 3
                if (r9 == r7) goto L_0x0106
                r7 = 4
                if (r9 == r7) goto L_0x00c0
                r7 = 0
                goto L_0x011d
            L_0x00c0:
                int r7 = r0.f7671g
                r9 = -2
                int r7 = android.view.ViewGroup.getChildMeasureSpec(r7, r8, r9)
                int r8 = r1.f6571x
                if (r8 != r5) goto L_0x00cd
                r8 = r5
                goto L_0x00ce
            L_0x00cd:
                r8 = 0
            L_0x00ce:
                int r9 = r2.f6625j
                int r11 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6614l
                if (r9 == r11) goto L_0x00d8
                int r11 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6615m
                if (r9 != r11) goto L_0x011d
            L_0x00d8:
                int r9 = r10.getMeasuredWidth()
                int r11 = r18.m0()
                if (r9 != r11) goto L_0x00e4
                r9 = r5
                goto L_0x00e5
            L_0x00e4:
                r9 = 0
            L_0x00e5:
                int r11 = r2.f6625j
                int r12 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6615m
                if (r11 == r12) goto L_0x00fe
                if (r8 == 0) goto L_0x00fe
                if (r8 == 0) goto L_0x00f1
                if (r9 != 0) goto L_0x00fe
            L_0x00f1:
                boolean r8 = r10 instanceof androidx.constraintlayout.widget.Placeholder
                if (r8 != 0) goto L_0x00fe
                boolean r8 = r18.H0()
                if (r8 == 0) goto L_0x00fc
                goto L_0x00fe
            L_0x00fc:
                r8 = 0
                goto L_0x00ff
            L_0x00fe:
                r8 = r5
            L_0x00ff:
                if (r8 == 0) goto L_0x011d
                int r7 = r18.D()
                goto L_0x0117
            L_0x0106:
                int r7 = r0.f7671g
                int r9 = r18.k0()
                int r8 = r8 + r9
                r9 = -1
                goto L_0x0112
            L_0x010f:
                int r7 = r0.f7671g
                r9 = -2
            L_0x0112:
                int r7 = android.view.ViewGroup.getChildMeasureSpec(r7, r8, r9)
                goto L_0x011d
            L_0x0117:
                r8 = 1073741824(0x40000000, float:2.0)
                int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r8)
            L_0x011d:
                androidx.constraintlayout.core.widgets.ConstraintWidget r8 = r18.U()
                androidx.constraintlayout.core.widgets.d r8 = (androidx.constraintlayout.core.widgets.d) r8
                if (r8 == 0) goto L_0x019f
                androidx.constraintlayout.widget.ConstraintLayout r9 = androidx.constraintlayout.widget.ConstraintLayout.this
                int r9 = r9.f7560i
                r11 = 256(0x100, float:3.59E-43)
                boolean r9 = androidx.constraintlayout.core.widgets.i.b(r9, r11)
                if (r9 == 0) goto L_0x019f
                int r9 = r10.getMeasuredWidth()
                int r11 = r18.m0()
                if (r9 != r11) goto L_0x019f
                int r9 = r10.getMeasuredWidth()
                int r11 = r8.m0()
                if (r9 >= r11) goto L_0x019f
                int r9 = r10.getMeasuredHeight()
                int r11 = r18.D()
                if (r9 != r11) goto L_0x019f
                int r9 = r10.getMeasuredHeight()
                int r8 = r8.D()
                if (r9 >= r8) goto L_0x019f
                int r8 = r10.getBaseline()
                int r9 = r18.t()
                if (r8 != r9) goto L_0x019f
                boolean r8 = r18.F0()
                if (r8 != 0) goto L_0x019f
                int r8 = r18.J()
                int r9 = r18.m0()
                boolean r8 = r0.d(r8, r6, r9)
                if (r8 == 0) goto L_0x0189
                int r8 = r18.K()
                int r9 = r18.D()
                boolean r8 = r0.d(r8, r7, r9)
                if (r8 == 0) goto L_0x0189
                r8 = r5
                goto L_0x018a
            L_0x0189:
                r8 = 0
            L_0x018a:
                if (r8 == 0) goto L_0x019f
                int r3 = r18.m0()
                r2.f6620e = r3
                int r3 = r18.D()
                r2.f6621f = r3
                int r1 = r18.t()
                r2.f6622g = r1
                return
            L_0x019f:
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r8 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                if (r3 != r8) goto L_0x01a5
                r9 = r5
                goto L_0x01a6
            L_0x01a5:
                r9 = 0
            L_0x01a6:
                if (r4 != r8) goto L_0x01aa
                r8 = r5
                goto L_0x01ab
            L_0x01aa:
                r8 = 0
            L_0x01ab:
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
                if (r4 == r11) goto L_0x01b6
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r12 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
                if (r4 != r12) goto L_0x01b4
                goto L_0x01b6
            L_0x01b4:
                r4 = 0
                goto L_0x01b7
            L_0x01b6:
                r4 = r5
            L_0x01b7:
                if (r3 == r11) goto L_0x01c0
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r11 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
                if (r3 != r11) goto L_0x01be
                goto L_0x01c0
            L_0x01be:
                r3 = 0
                goto L_0x01c1
            L_0x01c0:
                r3 = r5
            L_0x01c1:
                r11 = 0
                if (r9 == 0) goto L_0x01cc
                float r12 = r1.f6536f0
                int r12 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
                if (r12 <= 0) goto L_0x01cc
                r12 = r5
                goto L_0x01cd
            L_0x01cc:
                r12 = 0
            L_0x01cd:
                if (r8 == 0) goto L_0x01d7
                float r13 = r1.f6536f0
                int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r11 <= 0) goto L_0x01d7
                r11 = r5
                goto L_0x01d8
            L_0x01d7:
                r11 = 0
            L_0x01d8:
                if (r10 != 0) goto L_0x01db
                return
            L_0x01db:
                android.view.ViewGroup$LayoutParams r13 = r10.getLayoutParams()
                androidx.constraintlayout.widget.ConstraintLayout$b r13 = (androidx.constraintlayout.widget.ConstraintLayout.b) r13
                int r14 = r2.f6625j
                int r15 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6614l
                if (r14 == r15) goto L_0x01fe
                int r15 = androidx.constraintlayout.core.widgets.analyzer.b.a.f6615m
                if (r14 == r15) goto L_0x01fe
                if (r9 == 0) goto L_0x01fe
                int r9 = r1.f6569w
                if (r9 != 0) goto L_0x01fe
                if (r8 == 0) goto L_0x01fe
                int r8 = r1.f6571x
                if (r8 == 0) goto L_0x01f8
                goto L_0x01fe
            L_0x01f8:
                r0 = -1
                r5 = 0
                r14 = 0
                r15 = 0
                goto L_0x0299
            L_0x01fe:
                boolean r8 = r10 instanceof androidx.constraintlayout.widget.VirtualLayout
                if (r8 == 0) goto L_0x0210
                boolean r8 = r1 instanceof androidx.constraintlayout.core.widgets.l
                if (r8 == 0) goto L_0x0210
                r8 = r1
                androidx.constraintlayout.core.widgets.l r8 = (androidx.constraintlayout.core.widgets.l) r8
                r9 = r10
                androidx.constraintlayout.widget.VirtualLayout r9 = (androidx.constraintlayout.widget.VirtualLayout) r9
                r9.J(r8, r6, r7)
                goto L_0x0213
            L_0x0210:
                r10.measure(r6, r7)
            L_0x0213:
                r1.J1(r6, r7)
                int r8 = r10.getMeasuredWidth()
                int r9 = r10.getMeasuredHeight()
                int r14 = r10.getBaseline()
                int r15 = r1.f6575z
                if (r15 <= 0) goto L_0x022b
                int r15 = java.lang.Math.max(r15, r8)
                goto L_0x022c
            L_0x022b:
                r15 = r8
            L_0x022c:
                int r5 = r1.A
                if (r5 <= 0) goto L_0x0234
                int r15 = java.lang.Math.min(r5, r15)
            L_0x0234:
                int r5 = r1.C
                if (r5 <= 0) goto L_0x023f
                int r5 = java.lang.Math.max(r5, r9)
                r16 = r6
                goto L_0x0242
            L_0x023f:
                r16 = r6
                r5 = r9
            L_0x0242:
                int r6 = r1.D
                if (r6 <= 0) goto L_0x024a
                int r5 = java.lang.Math.min(r6, r5)
            L_0x024a:
                androidx.constraintlayout.widget.ConstraintLayout r6 = androidx.constraintlayout.widget.ConstraintLayout.this
                int r6 = r6.f7560i
                r0 = 1
                boolean r6 = androidx.constraintlayout.core.widgets.i.b(r6, r0)
                if (r6 != 0) goto L_0x026e
                r0 = 1056964608(0x3f000000, float:0.5)
                if (r12 == 0) goto L_0x0264
                if (r4 == 0) goto L_0x0264
                float r3 = r1.f6536f0
                float r4 = (float) r5
                float r4 = r4 * r3
                float r4 = r4 + r0
                int r15 = (int) r4
                goto L_0x026e
            L_0x0264:
                if (r11 == 0) goto L_0x026e
                if (r3 == 0) goto L_0x026e
                float r3 = r1.f6536f0
                float r4 = (float) r15
                float r4 = r4 / r3
                float r4 = r4 + r0
                int r5 = (int) r4
            L_0x026e:
                if (r8 != r15) goto L_0x0275
                if (r9 == r5) goto L_0x0273
                goto L_0x0275
            L_0x0273:
                r0 = -1
                goto L_0x0299
            L_0x0275:
                r0 = 1073741824(0x40000000, float:2.0)
                if (r8 == r15) goto L_0x027e
                int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r0)
                goto L_0x0280
            L_0x027e:
                r6 = r16
            L_0x0280:
                if (r9 == r5) goto L_0x0286
                int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r0)
            L_0x0286:
                r10.measure(r6, r7)
                r1.J1(r6, r7)
                int r15 = r10.getMeasuredWidth()
                int r5 = r10.getMeasuredHeight()
                int r14 = r10.getBaseline()
                goto L_0x0273
            L_0x0299:
                if (r14 == r0) goto L_0x029d
                r0 = 1
                goto L_0x029e
            L_0x029d:
                r0 = 0
            L_0x029e:
                int r3 = r2.f6618c
                if (r15 != r3) goto L_0x02a9
                int r3 = r2.f6619d
                if (r5 == r3) goto L_0x02a7
                goto L_0x02a9
            L_0x02a7:
                r3 = 0
                goto L_0x02aa
            L_0x02a9:
                r3 = 1
            L_0x02aa:
                r2.f6624i = r3
                boolean r3 = r13.f7594g0
                if (r3 == 0) goto L_0x02b1
                r0 = 1
            L_0x02b1:
                if (r0 == 0) goto L_0x02bf
                r3 = -1
                if (r14 == r3) goto L_0x02bf
                int r1 = r18.t()
                if (r1 == r14) goto L_0x02bf
                r1 = 1
                r2.f6624i = r1
            L_0x02bf:
                r2.f6620e = r15
                r2.f6621f = r5
                r2.f6623h = r0
                r2.f6622g = r14
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.c.b(androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.analyzer.b$a):void");
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f7666b = i12;
            this.f7667c = i13;
            this.f7668d = i14;
            this.f7669e = i15;
            this.f7670f = i10;
            this.f7671g = i11;
        }
    }

    public ConstraintLayout(@NonNull Context context) {
        super(context);
        s((AttributeSet) null, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        s(attributeSet, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        s(attributeSet, i10, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        s(attributeSet, i10, i11);
    }

    private void B() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ConstraintWidget q10 = q(getChildAt(i10));
            if (q10 != null) {
                q10.R0();
            }
        }
        if (isInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    o(childAt.getId()).j1(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f7563l != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.f7563l && (childAt2 instanceof Constraints)) {
                    this.f7561j = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        c cVar = this.f7561j;
        if (cVar != null) {
            cVar.t(this, true);
        }
        this.f7554c.p2();
        int size = this.f7553b.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.f7553b.get(i13).H(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).c(this);
            }
        }
        this.f7571t.clear();
        this.f7571t.put(0, this.f7554c);
        this.f7571t.put(getId(), this.f7554c);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.f7571t.put(childAt4.getId(), q(childAt4));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt5 = getChildAt(i16);
            ConstraintWidget q11 = q(childAt5);
            if (q11 != null) {
                this.f7554c.a(q11);
                j(isInEditMode, childAt5, q11, (b) childAt5.getLayoutParams(), this.f7571t);
            }
        }
    }

    private void D(ConstraintWidget constraintWidget, b bVar, SparseArray<ConstraintWidget> sparseArray, int i10, ConstraintAnchor.Type type) {
        View view = this.f7552a.get(i10);
        ConstraintWidget constraintWidget2 = sparseArray.get(i10);
        if (constraintWidget2 != null && view != null && (view.getLayoutParams() instanceof b)) {
            bVar.f7594g0 = true;
            ConstraintAnchor.Type type2 = ConstraintAnchor.Type.BASELINE;
            if (type == type2) {
                b bVar2 = (b) view.getLayoutParams();
                bVar2.f7594g0 = true;
                bVar2.f7624v0.x1(true);
            }
            constraintWidget.r(type2).b(constraintWidget2.r(type), bVar.D, bVar.C, true);
            constraintWidget.x1(true);
            constraintWidget.r(ConstraintAnchor.Type.TOP).x();
            constraintWidget.r(ConstraintAnchor.Type.BOTTOM).x();
        }
    }

    private boolean E() {
        int childCount = getChildCount();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            } else if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            } else {
                i10++;
            }
        }
        if (z10) {
            B();
        }
        return z10;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return max2 > 0 ? max2 : max;
    }

    public static f getSharedValues() {
        if (H == null) {
            H = new f();
        }
        return H;
    }

    private final ConstraintWidget o(int i10) {
        if (i10 == 0) {
            return this.f7554c;
        }
        View view = this.f7552a.get(i10);
        if (view == null && (view = findViewById(i10)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f7554c;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f7624v0;
    }

    private void s(AttributeSet attributeSet, int i10, int i11) {
        this.f7554c.h1(this);
        this.f7554c.U2(this.f7574w);
        this.f7552a.put(getId(), this);
        this.f7561j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.ConstraintLayout_Layout, i10, i11);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = obtainStyledAttributes.getIndex(i12);
                if (index == e.m.ConstraintLayout_Layout_android_minWidth) {
                    this.f7555d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7555d);
                } else if (index == e.m.ConstraintLayout_Layout_android_minHeight) {
                    this.f7556e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7556e);
                } else if (index == e.m.ConstraintLayout_Layout_android_maxWidth) {
                    this.f7557f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7557f);
                } else if (index == e.m.ConstraintLayout_Layout_android_maxHeight) {
                    this.f7558g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7558g);
                } else if (index == e.m.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.f7560i = obtainStyledAttributes.getInt(index, this.f7560i);
                } else if (index == e.m.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            y(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f7562k = null;
                        }
                    }
                } else if (index == e.m.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        c cVar = new c();
                        this.f7561j = cVar;
                        cVar.w0(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f7561j = null;
                    }
                    this.f7563l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f7554c.V2(this.f7560i);
    }

    private void x() {
        this.f7559h = true;
        this.f7565n = -1;
        this.f7566o = -1;
        this.f7567p = -1;
        this.f7568q = -1;
        this.f7569r = 0;
        this.f7570s = 0;
    }

    /* access modifiers changed from: protected */
    public void A(d dVar, int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i13 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f7574w.c(i11, i12, max, max2, paddingWidth, i13);
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        int max5 = (max3 > 0 || max4 > 0) ? v() ? max4 : max3 : Math.max(0, getPaddingLeft());
        int i14 = size - paddingWidth;
        int i15 = size2 - i13;
        C(dVar, mode, i14, mode2, i15);
        dVar.Q2(i10, mode, i14, mode2, i15, this.f7565n, this.f7566o, max5, max);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002a, code lost:
        if (r3 == 0) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0044, code lost:
        if (r3 == 0) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0049, code lost:
        if (r3 == 0) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
        if (r3 == 0) goto L_0x002c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void C(androidx.constraintlayout.core.widgets.d r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            androidx.constraintlayout.widget.ConstraintLayout$c r0 = r7.f7574w
            int r1 = r0.f7669e
            int r0 = r0.f7668d
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            int r3 = r7.getChildCount()
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 0
            if (r9 == r5) goto L_0x0028
            if (r9 == 0) goto L_0x0023
            if (r9 == r4) goto L_0x001a
            r9 = r2
        L_0x0018:
            r10 = r6
            goto L_0x0032
        L_0x001a:
            int r9 = r7.f7557f
            int r9 = r9 - r0
            int r10 = java.lang.Math.min(r9, r10)
            r9 = r2
            goto L_0x0032
        L_0x0023:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L_0x0018
            goto L_0x002c
        L_0x0028:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L_0x0032
        L_0x002c:
            int r10 = r7.f7555d
            int r10 = java.lang.Math.max(r6, r10)
        L_0x0032:
            if (r11 == r5) goto L_0x0047
            if (r11 == 0) goto L_0x0042
            if (r11 == r4) goto L_0x003a
        L_0x0038:
            r12 = r6
            goto L_0x0051
        L_0x003a:
            int r11 = r7.f7558g
            int r11 = r11 - r1
            int r12 = java.lang.Math.min(r11, r12)
            goto L_0x0051
        L_0x0042:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L_0x0038
            goto L_0x004b
        L_0x0047:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r3 != 0) goto L_0x0051
        L_0x004b:
            int r11 = r7.f7556e
            int r12 = java.lang.Math.max(r6, r11)
        L_0x0051:
            int r11 = r8.m0()
            if (r10 != r11) goto L_0x005d
            int r11 = r8.D()
            if (r12 == r11) goto L_0x0060
        L_0x005d:
            r8.M2()
        L_0x0060:
            r8.f2(r6)
            r8.g2(r6)
            int r11 = r7.f7557f
            int r11 = r11 - r0
            r8.M1(r11)
            int r11 = r7.f7558g
            int r11 = r11 - r1
            r8.L1(r11)
            r8.P1(r6)
            r8.O1(r6)
            r8.D1(r9)
            r8.c2(r10)
            r8.Y1(r2)
            r8.y1(r12)
            int r9 = r7.f7555d
            int r9 = r9 - r0
            r8.P1(r9)
            int r9 = r7.f7556e
            int r9 = r9 - r1
            r8.O1(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.C(androidx.constraintlayout.core.widgets.d, int, int, int, int):void");
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.f7553b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.f7553b.get(i10).F(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = (float) getWidth();
            float height = (float) getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(AppInfo.f17638o);
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i12 = (int) ((((float) parseInt) / 1080.0f) * width);
                        int i13 = (int) ((((float) parseInt2) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(v.a.f16446c);
                        float f10 = (float) i12;
                        float f11 = (float) i13;
                        float f12 = (float) (i12 + ((int) ((((float) parseInt3) / 1080.0f) * width)));
                        Canvas canvas2 = canvas;
                        float f13 = f11;
                        float f14 = f11;
                        float f15 = f12;
                        float f16 = f10;
                        Paint paint2 = paint;
                        canvas2.drawLine(f10, f13, f15, f14, paint);
                        float parseInt4 = (float) (i13 + ((int) ((((float) Integer.parseInt(split[3])) / 1920.0f) * height)));
                        float f17 = f12;
                        float f18 = parseInt4;
                        canvas2.drawLine(f17, f14, f15, f18, paint);
                        float f19 = parseInt4;
                        float f20 = f16;
                        canvas2.drawLine(f17, f19, f20, f18, paint);
                        float f21 = f16;
                        canvas2.drawLine(f21, f19, f20, f14, paint);
                        paint.setColor(-16711936);
                        float f22 = f12;
                        Paint paint3 = paint;
                        canvas2.drawLine(f21, f14, f22, parseInt4, paint);
                        canvas2.drawLine(f21, parseInt4, f22, f14, paint);
                    }
                }
            }
        }
    }

    public void forceLayout() {
        x();
        super.forceLayout();
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public int getMaxHeight() {
        return this.f7558g;
    }

    public int getMaxWidth() {
        return this.f7557f;
    }

    public int getMinHeight() {
        return this.f7556e;
    }

    public int getMinWidth() {
        return this.f7555d;
    }

    public int getOptimizationLevel() {
        return this.f7554c.H2();
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        if (this.f7554c.f6553o == null) {
            int id3 = getId();
            if (id3 != -1) {
                this.f7554c.f6553o = getContext().getResources().getResourceEntryName(id3);
            } else {
                this.f7554c.f6553o = "parent";
            }
        }
        if (this.f7554c.y() == null) {
            d dVar = this.f7554c;
            dVar.j1(dVar.f6553o);
            Log.v(A, " setDebugName " + this.f7554c.y());
        }
        Iterator<ConstraintWidget> it2 = this.f7554c.l2().iterator();
        while (it2.hasNext()) {
            ConstraintWidget next = it2.next();
            View view = (View) next.w();
            if (view != null) {
                if (next.f6553o == null && (id2 = view.getId()) != -1) {
                    next.f6553o = getContext().getResources().getResourceEntryName(id2);
                }
                if (next.y() == null) {
                    next.j1(next.f6553o);
                    Log.v(A, " setDebugName " + next.y());
                }
            }
        }
        this.f7554c.b0(sb2);
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0166  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(boolean r17, android.view.View r18, androidx.constraintlayout.core.widgets.ConstraintWidget r19, androidx.constraintlayout.widget.ConstraintLayout.b r20, android.util.SparseArray<androidx.constraintlayout.core.widgets.ConstraintWidget> r21) {
        /*
            r16 = this;
            r0 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r20.e()
            r9 = 0
            r7.f7626w0 = r9
            int r1 = r18.getVisibility()
            r6.b2(r1)
            boolean r1 = r7.f7600j0
            if (r1 == 0) goto L_0x0022
            r1 = 1
            r6.H1(r1)
            r1 = 8
            r6.b2(r1)
        L_0x0022:
            r6.h1(r0)
            boolean r1 = r0 instanceof androidx.constraintlayout.widget.ConstraintHelper
            if (r1 == 0) goto L_0x0037
            androidx.constraintlayout.widget.ConstraintHelper r0 = (androidx.constraintlayout.widget.ConstraintHelper) r0
            r10 = r16
            androidx.constraintlayout.core.widgets.d r1 = r10.f7554c
            boolean r1 = r1.O2()
            r0.B(r6, r1)
            goto L_0x0039
        L_0x0037:
            r10 = r16
        L_0x0039:
            boolean r0 = r7.f7596h0
            r11 = -1
            if (r0 == 0) goto L_0x0060
            r0 = r6
            androidx.constraintlayout.core.widgets.f r0 = (androidx.constraintlayout.core.widgets.f) r0
            int r1 = r7.f7618s0
            int r2 = r7.f7620t0
            float r3 = r7.f7622u0
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x0052
            r0.y2(r3)
            goto L_0x0237
        L_0x0052:
            if (r1 == r11) goto L_0x0059
            r0.w2(r1)
            goto L_0x0237
        L_0x0059:
            if (r2 == r11) goto L_0x0237
            r0.x2(r2)
            goto L_0x0237
        L_0x0060:
            int r0 = r7.f7604l0
            int r1 = r7.f7606m0
            int r12 = r7.f7608n0
            int r13 = r7.f7610o0
            int r5 = r7.f7612p0
            int r14 = r7.f7614q0
            float r15 = r7.f7616r0
            int r2 = r7.f7611p
            if (r2 == r11) goto L_0x0083
            java.lang.Object r0 = r8.get(r2)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r0
            if (r0 == 0) goto L_0x0169
            float r1 = r7.f7615r
            int r2 = r7.f7613q
            r6.m(r0, r1, r2)
            goto L_0x0169
        L_0x0083:
            if (r0 == r11) goto L_0x0096
            java.lang.Object r0 = r8.get(r0)
            r2 = r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            if (r2 == 0) goto L_0x00ac
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            int r4 = r7.leftMargin
            r0 = r19
            r1 = r3
            goto L_0x00a9
        L_0x0096:
            if (r1 == r11) goto L_0x00ac
            java.lang.Object r0 = r8.get(r1)
            r2 = r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            if (r2 == 0) goto L_0x00ac
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            int r4 = r7.leftMargin
            r0 = r19
        L_0x00a9:
            r0.v0(r1, r2, r3, r4, r5)
        L_0x00ac:
            if (r12 == r11) goto L_0x00c0
            java.lang.Object r0 = r8.get(r12)
            r2 = r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            if (r2 == 0) goto L_0x00d6
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            int r4 = r7.rightMargin
            r0 = r19
            goto L_0x00d2
        L_0x00c0:
            if (r13 == r11) goto L_0x00d6
            java.lang.Object r0 = r8.get(r13)
            r2 = r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            if (r2 == 0) goto L_0x00d6
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            int r4 = r7.rightMargin
            r0 = r19
            r1 = r3
        L_0x00d2:
            r5 = r14
            r0.v0(r1, r2, r3, r4, r5)
        L_0x00d6:
            int r0 = r7.f7597i
            if (r0 == r11) goto L_0x00ed
            java.lang.Object r0 = r8.get(r0)
            r2 = r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            if (r2 == 0) goto L_0x0107
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            int r4 = r7.topMargin
            int r5 = r7.f7627x
            r0 = r19
            r1 = r3
            goto L_0x0104
        L_0x00ed:
            int r0 = r7.f7599j
            if (r0 == r11) goto L_0x0107
            java.lang.Object r0 = r8.get(r0)
            r2 = r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            if (r2 == 0) goto L_0x0107
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            int r4 = r7.topMargin
            int r5 = r7.f7627x
            r0 = r19
        L_0x0104:
            r0.v0(r1, r2, r3, r4, r5)
        L_0x0107:
            int r0 = r7.f7601k
            if (r0 == r11) goto L_0x011f
            java.lang.Object r0 = r8.get(r0)
            r2 = r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            if (r2 == 0) goto L_0x0138
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            int r4 = r7.bottomMargin
            int r5 = r7.f7629z
            r0 = r19
            goto L_0x0135
        L_0x011f:
            int r0 = r7.f7603l
            if (r0 == r11) goto L_0x0138
            java.lang.Object r0 = r8.get(r0)
            r2 = r0
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = (androidx.constraintlayout.core.widgets.ConstraintWidget) r2
            if (r2 == 0) goto L_0x0138
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            int r4 = r7.bottomMargin
            int r5 = r7.f7629z
            r0 = r19
            r1 = r3
        L_0x0135:
            r0.v0(r1, r2, r3, r4, r5)
        L_0x0138:
            int r4 = r7.f7605m
            if (r4 == r11) goto L_0x014a
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE
        L_0x013e:
            r0 = r16
            r1 = r19
            r2 = r20
            r3 = r21
            r0.D(r1, r2, r3, r4, r5)
            goto L_0x0158
        L_0x014a:
            int r4 = r7.f7607n
            if (r4 == r11) goto L_0x0151
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            goto L_0x013e
        L_0x0151:
            int r4 = r7.f7609o
            if (r4 == r11) goto L_0x0158
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            goto L_0x013e
        L_0x0158:
            r0 = 0
            int r1 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r1 < 0) goto L_0x0160
            r6.A1(r15)
        L_0x0160:
            float r1 = r7.H
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L_0x0169
            r6.V1(r1)
        L_0x0169:
            if (r17 == 0) goto L_0x0178
            int r0 = r7.X
            if (r0 != r11) goto L_0x0173
            int r1 = r7.Y
            if (r1 == r11) goto L_0x0178
        L_0x0173:
            int r1 = r7.Y
            r6.R1(r0, r1)
        L_0x0178:
            boolean r0 = r7.f7590e0
            r1 = -2
            if (r0 != 0) goto L_0x01ab
            int r0 = r7.width
            if (r0 != r11) goto L_0x01a2
            boolean r0 = r7.f7582a0
            if (r0 == 0) goto L_0x0188
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            goto L_0x018a
        L_0x0188:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
        L_0x018a:
            r6.D1(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r6.r(r0)
            int r2 = r7.leftMargin
            r0.f6495g = r2
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r6.r(r0)
            int r2 = r7.rightMargin
            r0.f6495g = r2
            goto L_0x01be
        L_0x01a2:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            r6.D1(r0)
            r6.c2(r9)
            goto L_0x01be
        L_0x01ab:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r6.D1(r0)
            int r0 = r7.width
            r6.c2(r0)
            int r0 = r7.width
            if (r0 != r1) goto L_0x01be
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            r6.D1(r0)
        L_0x01be:
            boolean r0 = r7.f7592f0
            if (r0 != 0) goto L_0x01f0
            int r0 = r7.height
            if (r0 != r11) goto L_0x01e7
            boolean r0 = r7.f7584b0
            if (r0 == 0) goto L_0x01cd
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            goto L_0x01cf
        L_0x01cd:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT
        L_0x01cf:
            r6.Y1(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r6.r(r0)
            int r1 = r7.topMargin
            r0.f6495g = r1
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r6.r(r0)
            int r1 = r7.bottomMargin
            r0.f6495g = r1
            goto L_0x0203
        L_0x01e7:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            r6.Y1(r0)
            r6.y1(r9)
            goto L_0x0203
        L_0x01f0:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED
            r6.Y1(r0)
            int r0 = r7.height
            r6.y1(r0)
            int r0 = r7.height
            if (r0 != r1) goto L_0x0203
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            r6.Y1(r0)
        L_0x0203:
            java.lang.String r0 = r7.I
            r6.n1(r0)
            float r0 = r7.L
            r6.F1(r0)
            float r0 = r7.M
            r6.a2(r0)
            int r0 = r7.N
            r6.B1(r0)
            int r0 = r7.O
            r6.W1(r0)
            int r0 = r7.f7588d0
            r6.e2(r0)
            int r0 = r7.P
            int r1 = r7.R
            int r2 = r7.T
            float r3 = r7.V
            r6.E1(r0, r1, r2, r3)
            int r0 = r7.Q
            int r1 = r7.S
            int r2 = r7.U
            float r3 = r7.W
            r6.Z1(r0, r1, r2, r3)
        L_0x0237:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.j(boolean, android.view.View, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.widget.ConstraintLayout$b, android.util.SparseArray):void");
    }

    public void k(f fVar) {
        this.f7573v = fVar;
        this.f7554c.E2(fVar);
    }

    /* access modifiers changed from: protected */
    /* renamed from: l */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    /* renamed from: m */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public Object n(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.f7564m;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f7564m.get(str);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = bVar.f7624v0;
            if ((childAt.getVisibility() != 8 || bVar.f7596h0 || bVar.f7598i0 || bVar.f7602k0 || isInEditMode) && !bVar.f7600j0) {
                int o02 = constraintWidget.o0();
                int p02 = constraintWidget.p0();
                int m02 = constraintWidget.m0() + o02;
                int D2 = constraintWidget.D() + p02;
                childAt.layout(o02, p02, m02, D2);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(o02, p02, m02, D2);
                }
            }
        }
        int size = this.f7553b.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.f7553b.get(i15).D(this);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        if (this.f7575x == i10) {
            int i12 = this.f7576y;
        }
        if (!this.f7559h) {
            int childCount = getChildCount();
            int i13 = 0;
            while (true) {
                if (i13 >= childCount) {
                    break;
                } else if (getChildAt(i13).isLayoutRequested()) {
                    this.f7559h = true;
                    break;
                } else {
                    i13++;
                }
            }
        }
        boolean z10 = this.f7559h;
        this.f7575x = i10;
        this.f7576y = i11;
        this.f7554c.Y2(v());
        if (this.f7559h) {
            this.f7559h = false;
            if (E()) {
                this.f7554c.a3();
            }
        }
        A(this.f7554c, this.f7560i, i10, i11);
        z(i10, i11, this.f7554c.m0(), this.f7554c.D(), this.f7554c.P2(), this.f7554c.N2());
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        ConstraintWidget q10 = q(view);
        if ((view instanceof Guideline) && !(q10 instanceof androidx.constraintlayout.core.widgets.f)) {
            b bVar = (b) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.f fVar = new androidx.constraintlayout.core.widgets.f();
            bVar.f7624v0 = fVar;
            bVar.f7596h0 = true;
            fVar.B2(bVar.Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.I();
            ((b) view.getLayoutParams()).f7598i0 = true;
            if (!this.f7553b.contains(constraintHelper)) {
                this.f7553b.add(constraintHelper);
            }
        }
        this.f7552a.put(view.getId(), view);
        this.f7559h = true;
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f7552a.remove(view.getId());
        this.f7554c.o2(q(view));
        this.f7553b.remove(view);
        this.f7559h = true;
    }

    public View p(int i10) {
        return this.f7552a.get(i10);
    }

    public final ConstraintWidget q(View view) {
        if (view == this) {
            return this.f7554c;
        }
        if (view == null) {
            return null;
        }
        if (!(view.getLayoutParams() instanceof b)) {
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (!(view.getLayoutParams() instanceof b)) {
                return null;
            }
        }
        return ((b) view.getLayoutParams()).f7624v0;
    }

    public void requestLayout() {
        x();
        super.requestLayout();
    }

    public void setConstraintSet(c cVar) {
        this.f7561j = cVar;
    }

    public void setDesignInformation(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f7564m == null) {
                this.f7564m = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf(com.tplink.tpm5.component.more.wan.b.K);
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f7564m.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public void setId(int i10) {
        this.f7552a.remove(getId());
        super.setId(i10);
        this.f7552a.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 != this.f7558g) {
            this.f7558g = i10;
            requestLayout();
        }
    }

    public void setMaxWidth(int i10) {
        if (i10 != this.f7557f) {
            this.f7557f = i10;
            requestLayout();
        }
    }

    public void setMinHeight(int i10) {
        if (i10 != this.f7556e) {
            this.f7556e = i10;
            requestLayout();
        }
    }

    public void setMinWidth(int i10) {
        if (i10 != this.f7555d) {
            this.f7555d = i10;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(d dVar) {
        this.f7572u = dVar;
        a aVar = this.f7562k;
        if (aVar != null) {
            aVar.d(dVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f7560i = i10;
        this.f7554c.V2(i10);
    }

    public void setState(int i10, int i11, int i12) {
        a aVar = this.f7562k;
        if (aVar != null) {
            aVar.e(i10, (float) i11, (float) i12);
        }
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean v() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    public void w(int i10) {
        if (i10 != 0) {
            try {
                this.f7562k = new a(getContext(), this, i10);
                return;
            } catch (Resources.NotFoundException unused) {
            }
        }
        this.f7562k = null;
    }

    /* access modifiers changed from: protected */
    public void y(int i10) {
        this.f7562k = new a(getContext(), this, i10);
    }

    /* access modifiers changed from: protected */
    public void z(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.f7574w;
        int i14 = cVar.f7669e;
        int resolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f7668d, i10, 0);
        int min = Math.min(this.f7557f, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f7558g, View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215);
        if (z10) {
            min |= 16777216;
        }
        if (z11) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.f7565n = min;
        this.f7566o = min2;
    }
}
