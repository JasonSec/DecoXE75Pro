package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.e;
import androidx.constraintlayout.core.state.o;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.c;
import androidx.constraintlayout.core.widgets.analyzer.k;
import androidx.constraintlayout.core.widgets.analyzer.m;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class ConstraintWidget {
    private static final boolean U0 = false;
    protected static final int V0 = 1;
    protected static final int W0 = 2;
    private static final boolean X0 = false;
    public static final int Y0 = 0;
    public static final int Z0 = 1;

    /* renamed from: a1  reason: collision with root package name */
    public static final int f6499a1 = 2;

    /* renamed from: b1  reason: collision with root package name */
    public static final int f6500b1 = 3;

    /* renamed from: c1  reason: collision with root package name */
    public static final int f6501c1 = 4;

    /* renamed from: d1  reason: collision with root package name */
    public static final int f6502d1 = -1;

    /* renamed from: e1  reason: collision with root package name */
    public static final int f6503e1 = 0;

    /* renamed from: f1  reason: collision with root package name */
    public static final int f6504f1 = 1;

    /* renamed from: g1  reason: collision with root package name */
    public static final int f6505g1 = 2;

    /* renamed from: h1  reason: collision with root package name */
    public static final int f6506h1 = 0;

    /* renamed from: i1  reason: collision with root package name */
    public static final int f6507i1 = 4;

    /* renamed from: j1  reason: collision with root package name */
    public static final int f6508j1 = 8;

    /* renamed from: k1  reason: collision with root package name */
    public static final int f6509k1 = 0;

    /* renamed from: l1  reason: collision with root package name */
    public static final int f6510l1 = 1;

    /* renamed from: m1  reason: collision with root package name */
    public static final int f6511m1 = 2;

    /* renamed from: n1  reason: collision with root package name */
    public static final int f6512n1 = 0;

    /* renamed from: o1  reason: collision with root package name */
    public static final int f6513o1 = 1;

    /* renamed from: p1  reason: collision with root package name */
    public static final int f6514p1 = 2;

    /* renamed from: q1  reason: collision with root package name */
    public static final int f6515q1 = 3;

    /* renamed from: r1  reason: collision with root package name */
    private static final int f6516r1 = -2;

    /* renamed from: s1  reason: collision with root package name */
    public static final int f6517s1 = 0;

    /* renamed from: t1  reason: collision with root package name */
    public static final int f6518t1 = 1;

    /* renamed from: u1  reason: collision with root package name */
    public static final int f6519u1 = 2;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f6520v1 = 3;

    /* renamed from: w1  reason: collision with root package name */
    public static final int f6521w1 = 4;

    /* renamed from: x1  reason: collision with root package name */
    static final int f6522x1 = 0;

    /* renamed from: y1  reason: collision with root package name */
    static final int f6523y1 = 1;

    /* renamed from: z1  reason: collision with root package name */
    public static float f6524z1 = 0.5f;
    public int A;
    int A0;
    public float B;
    int B0;
    public int C;
    boolean C0;
    public int D;
    boolean D0;
    public float E;
    boolean E0;
    public boolean F;
    boolean F0;
    public boolean G;
    boolean G0;
    int H;
    boolean H0;
    float I;
    boolean I0;
    private int[] J;
    int J0;
    private float K;
    int K0;
    private boolean L;
    boolean L0;
    private boolean M;
    boolean M0;
    private boolean N;
    public float[] N0;
    private int O;
    protected ConstraintWidget[] O0;
    private int P;
    protected ConstraintWidget[] P0;
    public ConstraintAnchor Q;
    ConstraintWidget Q0;
    public ConstraintAnchor R;
    ConstraintWidget R0;
    public ConstraintAnchor S;
    public int S0;
    public ConstraintAnchor T;
    public int T0;
    public ConstraintAnchor U;
    ConstraintAnchor V;
    ConstraintAnchor W;
    public ConstraintAnchor X;
    public ConstraintAnchor[] Y;
    protected ArrayList<ConstraintAnchor> Z;

    /* renamed from: a  reason: collision with root package name */
    public boolean f6525a;

    /* renamed from: a0  reason: collision with root package name */
    private boolean[] f6526a0;

    /* renamed from: b  reason: collision with root package name */
    public WidgetRun[] f6527b;

    /* renamed from: b0  reason: collision with root package name */
    public DimensionBehaviour[] f6528b0;

    /* renamed from: c  reason: collision with root package name */
    public c f6529c;

    /* renamed from: c0  reason: collision with root package name */
    public ConstraintWidget f6530c0;

    /* renamed from: d  reason: collision with root package name */
    public c f6531d;

    /* renamed from: d0  reason: collision with root package name */
    int f6532d0;

    /* renamed from: e  reason: collision with root package name */
    public k f6533e;

    /* renamed from: e0  reason: collision with root package name */
    int f6534e0;

    /* renamed from: f  reason: collision with root package name */
    public m f6535f;

    /* renamed from: f0  reason: collision with root package name */
    public float f6536f0;

    /* renamed from: g  reason: collision with root package name */
    public boolean[] f6537g;

    /* renamed from: g0  reason: collision with root package name */
    protected int f6538g0;

    /* renamed from: h  reason: collision with root package name */
    boolean f6539h;

    /* renamed from: h0  reason: collision with root package name */
    protected int f6540h0;

    /* renamed from: i  reason: collision with root package name */
    private boolean f6541i;

    /* renamed from: i0  reason: collision with root package name */
    protected int f6542i0;

    /* renamed from: j  reason: collision with root package name */
    private boolean f6543j;

    /* renamed from: j0  reason: collision with root package name */
    int f6544j0;

    /* renamed from: k  reason: collision with root package name */
    private boolean f6545k;

    /* renamed from: k0  reason: collision with root package name */
    int f6546k0;

    /* renamed from: l  reason: collision with root package name */
    private int f6547l;

    /* renamed from: l0  reason: collision with root package name */
    protected int f6548l0;

    /* renamed from: m  reason: collision with root package name */
    private int f6549m;

    /* renamed from: m0  reason: collision with root package name */
    protected int f6550m0;

    /* renamed from: n  reason: collision with root package name */
    public o f6551n;

    /* renamed from: n0  reason: collision with root package name */
    int f6552n0;

    /* renamed from: o  reason: collision with root package name */
    public String f6553o;

    /* renamed from: o0  reason: collision with root package name */
    protected int f6554o0;

    /* renamed from: p  reason: collision with root package name */
    private boolean f6555p;

    /* renamed from: p0  reason: collision with root package name */
    protected int f6556p0;

    /* renamed from: q  reason: collision with root package name */
    private boolean f6557q;

    /* renamed from: q0  reason: collision with root package name */
    float f6558q0;

    /* renamed from: r  reason: collision with root package name */
    private boolean f6559r;

    /* renamed from: r0  reason: collision with root package name */
    float f6560r0;

    /* renamed from: s  reason: collision with root package name */
    private boolean f6561s;

    /* renamed from: s0  reason: collision with root package name */
    private Object f6562s0;

    /* renamed from: t  reason: collision with root package name */
    public int f6563t;

    /* renamed from: t0  reason: collision with root package name */
    private int f6564t0;

    /* renamed from: u  reason: collision with root package name */
    public int f6565u;

    /* renamed from: u0  reason: collision with root package name */
    private int f6566u0;

    /* renamed from: v  reason: collision with root package name */
    private int f6567v;

    /* renamed from: v0  reason: collision with root package name */
    private boolean f6568v0;

    /* renamed from: w  reason: collision with root package name */
    public int f6569w;

    /* renamed from: w0  reason: collision with root package name */
    private String f6570w0;

    /* renamed from: x  reason: collision with root package name */
    public int f6571x;

    /* renamed from: x0  reason: collision with root package name */
    private String f6572x0;

    /* renamed from: y  reason: collision with root package name */
    public int[] f6573y;

    /* renamed from: y0  reason: collision with root package name */
    int f6574y0;

    /* renamed from: z  reason: collision with root package name */
    public int f6575z;

    /* renamed from: z0  reason: collision with root package name */
    int f6576z0;

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6577a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f6578b;

        /* JADX WARNING: Can't wrap try/catch for region: R(29:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0083 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x008f */
        static {
            /*
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6578b = r0
                r1 = 1
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r2 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.FIXED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f6578b     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f6578b     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r4 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_PARENT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f6578b     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r5 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type[] r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f6577a = r4
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = f6577a     // Catch:{ NoSuchFieldError -> 0x004e }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f6577a     // Catch:{ NoSuchFieldError -> 0x0058 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = f6577a     // Catch:{ NoSuchFieldError -> 0x0062 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r0 = f6577a     // Catch:{ NoSuchFieldError -> 0x006d }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f6577a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f6577a     // Catch:{ NoSuchFieldError -> 0x0083 }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER_X     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                int[] r0 = f6577a     // Catch:{ NoSuchFieldError -> 0x008f }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER_Y     // Catch:{ NoSuchFieldError -> 0x008f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008f }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008f }
            L_0x008f:
                int[] r0 = f6577a     // Catch:{ NoSuchFieldError -> 0x009b }
                androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.NONE     // Catch:{ NoSuchFieldError -> 0x009b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009b }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009b }
            L_0x009b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.a.<clinit>():void");
        }
    }

    public ConstraintWidget() {
        this.f6525a = false;
        this.f6527b = new WidgetRun[2];
        this.f6533e = null;
        this.f6535f = null;
        this.f6537g = new boolean[]{true, true};
        this.f6539h = false;
        this.f6541i = true;
        this.f6543j = false;
        this.f6545k = true;
        this.f6547l = -1;
        this.f6549m = -1;
        this.f6551n = new o(this);
        this.f6555p = false;
        this.f6557q = false;
        this.f6559r = false;
        this.f6561s = false;
        this.f6563t = -1;
        this.f6565u = -1;
        this.f6567v = 0;
        this.f6569w = 0;
        this.f6571x = 0;
        this.f6573y = new int[2];
        this.f6575z = 0;
        this.A = 0;
        this.B = 1.0f;
        this.C = 0;
        this.D = 0;
        this.E = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.K = 0.0f;
        this.L = false;
        this.N = false;
        this.O = 0;
        this.P = 0;
        this.Q = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.R = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.S = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.T = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.U = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.V = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.W = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.X = constraintAnchor;
        this.Y = new ConstraintAnchor[]{this.Q, this.S, this.R, this.T, this.U, constraintAnchor};
        this.Z = new ArrayList<>();
        this.f6526a0 = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f6528b0 = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f6530c0 = null;
        this.f6532d0 = 0;
        this.f6534e0 = 0;
        this.f6536f0 = 0.0f;
        this.f6538g0 = -1;
        this.f6540h0 = 0;
        this.f6542i0 = 0;
        this.f6544j0 = 0;
        this.f6546k0 = 0;
        this.f6548l0 = 0;
        this.f6550m0 = 0;
        this.f6552n0 = 0;
        float f10 = f6524z1;
        this.f6558q0 = f10;
        this.f6560r0 = f10;
        this.f6564t0 = 0;
        this.f6566u0 = 0;
        this.f6568v0 = false;
        this.f6570w0 = null;
        this.f6572x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new ConstraintWidget[]{null, null};
        this.P0 = new ConstraintWidget[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        d();
    }

    public ConstraintWidget(int i10, int i11) {
        this(0, 0, i10, i11);
    }

    public ConstraintWidget(int i10, int i11, int i12, int i13) {
        this.f6525a = false;
        this.f6527b = new WidgetRun[2];
        this.f6533e = null;
        this.f6535f = null;
        this.f6537g = new boolean[]{true, true};
        this.f6539h = false;
        this.f6541i = true;
        this.f6543j = false;
        this.f6545k = true;
        this.f6547l = -1;
        this.f6549m = -1;
        this.f6551n = new o(this);
        this.f6555p = false;
        this.f6557q = false;
        this.f6559r = false;
        this.f6561s = false;
        this.f6563t = -1;
        this.f6565u = -1;
        this.f6567v = 0;
        this.f6569w = 0;
        this.f6571x = 0;
        this.f6573y = new int[2];
        this.f6575z = 0;
        this.A = 0;
        this.B = 1.0f;
        this.C = 0;
        this.D = 0;
        this.E = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.K = 0.0f;
        this.L = false;
        this.N = false;
        this.O = 0;
        this.P = 0;
        this.Q = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.R = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.S = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.T = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.U = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.V = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.W = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.X = constraintAnchor;
        this.Y = new ConstraintAnchor[]{this.Q, this.S, this.R, this.T, this.U, constraintAnchor};
        this.Z = new ArrayList<>();
        this.f6526a0 = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f6528b0 = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f6530c0 = null;
        this.f6536f0 = 0.0f;
        this.f6538g0 = -1;
        this.f6544j0 = 0;
        this.f6546k0 = 0;
        this.f6548l0 = 0;
        this.f6550m0 = 0;
        this.f6552n0 = 0;
        float f10 = f6524z1;
        this.f6558q0 = f10;
        this.f6560r0 = f10;
        this.f6564t0 = 0;
        this.f6566u0 = 0;
        this.f6568v0 = false;
        this.f6570w0 = null;
        this.f6572x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new ConstraintWidget[]{null, null};
        this.P0 = new ConstraintWidget[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        this.f6540h0 = i10;
        this.f6542i0 = i11;
        this.f6532d0 = i12;
        this.f6534e0 = i13;
        d();
    }

    public ConstraintWidget(String str) {
        this.f6525a = false;
        this.f6527b = new WidgetRun[2];
        this.f6533e = null;
        this.f6535f = null;
        this.f6537g = new boolean[]{true, true};
        this.f6539h = false;
        this.f6541i = true;
        this.f6543j = false;
        this.f6545k = true;
        this.f6547l = -1;
        this.f6549m = -1;
        this.f6551n = new o(this);
        this.f6555p = false;
        this.f6557q = false;
        this.f6559r = false;
        this.f6561s = false;
        this.f6563t = -1;
        this.f6565u = -1;
        this.f6567v = 0;
        this.f6569w = 0;
        this.f6571x = 0;
        this.f6573y = new int[2];
        this.f6575z = 0;
        this.A = 0;
        this.B = 1.0f;
        this.C = 0;
        this.D = 0;
        this.E = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.K = 0.0f;
        this.L = false;
        this.N = false;
        this.O = 0;
        this.P = 0;
        this.Q = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.R = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.S = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.T = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.U = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.V = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.W = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.X = constraintAnchor;
        this.Y = new ConstraintAnchor[]{this.Q, this.S, this.R, this.T, this.U, constraintAnchor};
        this.Z = new ArrayList<>();
        this.f6526a0 = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f6528b0 = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f6530c0 = null;
        this.f6532d0 = 0;
        this.f6534e0 = 0;
        this.f6536f0 = 0.0f;
        this.f6538g0 = -1;
        this.f6540h0 = 0;
        this.f6542i0 = 0;
        this.f6544j0 = 0;
        this.f6546k0 = 0;
        this.f6548l0 = 0;
        this.f6550m0 = 0;
        this.f6552n0 = 0;
        float f10 = f6524z1;
        this.f6558q0 = f10;
        this.f6560r0 = f10;
        this.f6564t0 = 0;
        this.f6566u0 = 0;
        this.f6568v0 = false;
        this.f6570w0 = null;
        this.f6572x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new ConstraintWidget[]{null, null};
        this.P0 = new ConstraintWidget[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        d();
        j1(str);
    }

    public ConstraintWidget(String str, int i10, int i11) {
        this(i10, i11);
        j1(str);
    }

    public ConstraintWidget(String str, int i10, int i11, int i12, int i13) {
        this(i10, i11, i12, i13);
        j1(str);
    }

    private void Z0(StringBuilder sb2, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.f6494f != null) {
            sb2.append(str);
            sb2.append(" : [ '");
            sb2.append(constraintAnchor.f6494f);
            sb2.append("',");
            sb2.append(constraintAnchor.f6495g);
            sb2.append(AppInfo.f17638o);
            sb2.append(constraintAnchor.f6496h);
            sb2.append(AppInfo.f17638o);
            sb2.append(" ] ,\n");
        }
    }

    private void a1(StringBuilder sb2, String str, float f10, float f11) {
        if (f10 != f11) {
            sb2.append(str);
            sb2.append(" :   ");
            sb2.append(f10);
            sb2.append(",\n");
        }
    }

    private void b1(StringBuilder sb2, String str, int i10, int i11) {
        if (i10 != i11) {
            sb2.append(str);
            sb2.append(" :   ");
            sb2.append(i10);
            sb2.append(",\n");
        }
    }

    private void c0(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11) {
        sb2.append(str);
        sb2.append(" :  {\n");
        b1(sb2, "      size", i10, 0);
        b1(sb2, "      min", i11, 0);
        b1(sb2, "      max", i12, Integer.MAX_VALUE);
        b1(sb2, "      matchMin", i14, 0);
        b1(sb2, "      matchDef", i15, 0);
        a1(sb2, "      matchPercent", f10, 1.0f);
        sb2.append("    },\n");
    }

    private void c1(StringBuilder sb2, ConstraintAnchor constraintAnchor, float f10) {
        if (constraintAnchor.f6494f != null) {
            sb2.append("circle : [ '");
            sb2.append(constraintAnchor.f6494f);
            sb2.append("',");
            sb2.append(constraintAnchor.f6495g);
            sb2.append(AppInfo.f17638o);
            sb2.append(f10);
            sb2.append(AppInfo.f17638o);
            sb2.append(" ] ,\n");
        }
    }

    private void d() {
        this.Z.add(this.Q);
        this.Z.add(this.R);
        this.Z.add(this.S);
        this.Z.add(this.T);
        this.Z.add(this.V);
        this.Z.add(this.W);
        this.Z.add(this.X);
        this.Z.add(this.U);
    }

    private void d0(StringBuilder sb2, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.f6494f != null) {
            sb2.append("    ");
            sb2.append(str);
            sb2.append(" : [ '");
            sb2.append(constraintAnchor.f6494f);
            sb2.append("'");
            if (!(constraintAnchor.f6496h == Integer.MIN_VALUE && constraintAnchor.f6495g == 0)) {
                sb2.append(AppInfo.f17638o);
                sb2.append(constraintAnchor.f6495g);
                if (constraintAnchor.f6496h != Integer.MIN_VALUE) {
                    sb2.append(AppInfo.f17638o);
                    sb2.append(constraintAnchor.f6496h);
                    sb2.append(AppInfo.f17638o);
                }
            }
            sb2.append(" ] ,\n");
        }
    }

    private void d1(StringBuilder sb2, String str, float f10, int i10) {
        if (f10 != 0.0f) {
            sb2.append(str);
            sb2.append(" :  [");
            sb2.append(f10);
            sb2.append(AppInfo.f17638o);
            sb2.append(i10);
            sb2.append("");
            sb2.append("],\n");
        }
    }

    private void e1(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11) {
        sb2.append(str);
        sb2.append(" :  {\n");
        b1(sb2, "size", i10, Integer.MIN_VALUE);
        b1(sb2, "min", i11, 0);
        b1(sb2, "max", i12, Integer.MAX_VALUE);
        b1(sb2, "matchMin", i14, 0);
        b1(sb2, "matchDef", i15, 0);
        b1(sb2, "matchPercent", i15, 1);
        sb2.append("},\n");
    }

    /* JADX WARNING: Removed duplicated region for block: B:109:0x01dc  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x039f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:234:0x03ac  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x03f0  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x0406 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x0407  */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x0449 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:301:0x0493  */
    /* JADX WARNING: Removed duplicated region for block: B:321:0x04cb A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:338:0x04fb  */
    /* JADX WARNING: Removed duplicated region for block: B:369:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i(androidx.constraintlayout.core.e r32, boolean r33, boolean r34, boolean r35, boolean r36, androidx.constraintlayout.core.SolverVariable r37, androidx.constraintlayout.core.SolverVariable r38, androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour r39, boolean r40, androidx.constraintlayout.core.widgets.ConstraintAnchor r41, androidx.constraintlayout.core.widgets.ConstraintAnchor r42, int r43, int r44, int r45, int r46, float r47, boolean r48, boolean r49, boolean r50, boolean r51, boolean r52, int r53, int r54, int r55, int r56, float r57, boolean r58) {
        /*
            r31 = this;
            r0 = r31
            r10 = r32
            r11 = r37
            r12 = r38
            r13 = r41
            r14 = r42
            r15 = r45
            r1 = r46
            r2 = r54
            r3 = r55
            r4 = r56
            androidx.constraintlayout.core.SolverVariable r9 = r10.u(r13)
            androidx.constraintlayout.core.SolverVariable r8 = r10.u(r14)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r41.k()
            androidx.constraintlayout.core.SolverVariable r7 = r10.u(r5)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r42.k()
            androidx.constraintlayout.core.SolverVariable r6 = r10.u(r5)
            androidx.constraintlayout.core.f r5 = androidx.constraintlayout.core.e.L()
            if (r5 == 0) goto L_0x0040
            androidx.constraintlayout.core.f r5 = androidx.constraintlayout.core.e.L()
            long r11 = r5.H
            r16 = 1
            long r11 = r11 + r16
            r5.H = r11
        L_0x0040:
            boolean r11 = r41.p()
            boolean r12 = r42.p()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r5 = r0.X
            boolean r16 = r5.p()
            if (r12 == 0) goto L_0x0053
            int r5 = r11 + 1
            goto L_0x0054
        L_0x0053:
            r5 = r11
        L_0x0054:
            if (r16 == 0) goto L_0x0058
            int r5 = r5 + 1
        L_0x0058:
            if (r48 == 0) goto L_0x005d
            r18 = 3
            goto L_0x005f
        L_0x005d:
            r18 = r53
        L_0x005f:
            int[] r17 = androidx.constraintlayout.core.widgets.ConstraintWidget.a.f6578b
            int r19 = r39.ordinal()
            r2 = r17[r19]
            r14 = 1
            if (r2 == r14) goto L_0x0073
            r14 = 2
            if (r2 == r14) goto L_0x0073
            r14 = 3
            if (r2 == r14) goto L_0x0073
            r14 = 4
            if (r2 == r14) goto L_0x0078
        L_0x0073:
            r2 = r18
        L_0x0075:
            r18 = 0
            goto L_0x007e
        L_0x0078:
            r2 = r18
            if (r2 == r14) goto L_0x0075
            r18 = 1
        L_0x007e:
            int r14 = r0.f6547l
            r13 = -1
            if (r14 == r13) goto L_0x008c
            if (r33 == 0) goto L_0x008c
            r0.f6547l = r13
            r21 = r6
            r18 = 0
            goto L_0x0090
        L_0x008c:
            r14 = r44
            r21 = r6
        L_0x0090:
            int r6 = r0.f6549m
            if (r6 == r13) goto L_0x009b
            if (r33 != 0) goto L_0x009b
            r0.f6549m = r13
            r14 = r6
            r18 = 0
        L_0x009b:
            int r6 = r0.f6566u0
            r13 = 8
            if (r6 != r13) goto L_0x00a4
            r14 = 0
            r18 = 0
        L_0x00a4:
            if (r58 == 0) goto L_0x00bd
            if (r11 != 0) goto L_0x00b2
            if (r12 != 0) goto L_0x00b2
            if (r16 != 0) goto L_0x00b2
            r6 = r43
            r10.f(r9, r6)
            goto L_0x00bd
        L_0x00b2:
            if (r11 == 0) goto L_0x00bd
            if (r12 != 0) goto L_0x00bd
            int r6 = r41.g()
            r10.e(r9, r7, r6, r13)
        L_0x00bd:
            if (r18 != 0) goto L_0x00ea
            if (r40 == 0) goto L_0x00d6
            r6 = 3
            r13 = 0
            r10.e(r8, r9, r13, r6)
            r6 = 8
            if (r15 <= 0) goto L_0x00cd
            r10.i(r8, r9, r15, r6)
        L_0x00cd:
            r14 = 2147483647(0x7fffffff, float:NaN)
            if (r1 >= r14) goto L_0x00db
            r10.k(r8, r9, r1, r6)
            goto L_0x00db
        L_0x00d6:
            r6 = r13
            r13 = 0
            r10.e(r8, r9, r14, r6)
        L_0x00db:
            r1 = r4
            r40 = r5
            r13 = r7
            r15 = r8
            r23 = r18
            r14 = r21
            r18 = r36
            r21 = r3
            goto L_0x01da
        L_0x00ea:
            r1 = 2
            r13 = 0
            if (r5 == r1) goto L_0x0113
            if (r48 != 0) goto L_0x0113
            r1 = 1
            if (r2 == r1) goto L_0x00f5
            if (r2 != 0) goto L_0x0113
        L_0x00f5:
            int r1 = java.lang.Math.max(r3, r14)
            if (r4 <= 0) goto L_0x00ff
            int r1 = java.lang.Math.min(r4, r1)
        L_0x00ff:
            r6 = 8
            r10.e(r8, r9, r1, r6)
            r18 = r36
            r1 = r4
            r40 = r5
            r15 = r8
            r23 = r13
            r14 = r21
            r21 = r3
            r13 = r7
            goto L_0x01da
        L_0x0113:
            r1 = -2
            if (r3 != r1) goto L_0x0118
            r6 = r14
            goto L_0x0119
        L_0x0118:
            r6 = r3
        L_0x0119:
            if (r4 != r1) goto L_0x011d
            r1 = r14
            goto L_0x011e
        L_0x011d:
            r1 = r4
        L_0x011e:
            if (r14 <= 0) goto L_0x0124
            r3 = 1
            if (r2 == r3) goto L_0x0124
            r14 = r13
        L_0x0124:
            if (r6 <= 0) goto L_0x012f
            r3 = 8
            r10.i(r8, r9, r6, r3)
            int r14 = java.lang.Math.max(r14, r6)
        L_0x012f:
            if (r1 <= 0) goto L_0x0148
            if (r34 == 0) goto L_0x0138
            r3 = 1
            if (r2 != r3) goto L_0x0138
            r3 = r13
            goto L_0x0139
        L_0x0138:
            r3 = 1
        L_0x0139:
            if (r3 == 0) goto L_0x0141
            r3 = 8
            r10.k(r8, r9, r1, r3)
            goto L_0x0143
        L_0x0141:
            r3 = 8
        L_0x0143:
            int r14 = java.lang.Math.min(r14, r1)
            goto L_0x014a
        L_0x0148:
            r3 = 8
        L_0x014a:
            r4 = 1
            if (r2 != r4) goto L_0x0169
            if (r34 == 0) goto L_0x0154
            r10.e(r8, r9, r14, r3)
            r4 = 5
            goto L_0x015b
        L_0x0154:
            r4 = 5
            r10.e(r8, r9, r14, r4)
            r10.k(r8, r9, r14, r3)
        L_0x015b:
            r40 = r5
            r13 = r7
            r15 = r8
            r23 = r18
            r14 = r21
            r18 = r36
            r21 = r6
            goto L_0x01da
        L_0x0169:
            r4 = 5
            r14 = 2
            if (r2 != r14) goto L_0x01ce
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = r41.l()
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            if (r3 == r4) goto L_0x018f
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = r41.l()
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r13 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            if (r3 != r13) goto L_0x017e
            goto L_0x018f
        L_0x017e:
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6530c0
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.r(r4)
            androidx.constraintlayout.core.SolverVariable r3 = r10.u(r3)
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r0.f6530c0
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r13 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            goto L_0x019d
        L_0x018f:
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6530c0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r3.r(r4)
            androidx.constraintlayout.core.SolverVariable r3 = r10.u(r3)
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r0.f6530c0
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r13 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
        L_0x019d:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r4.r(r13)
            androidx.constraintlayout.core.SolverVariable r4 = r10.u(r4)
            r23 = r3
            r13 = r4
            androidx.constraintlayout.core.b r3 = r32.v()
            r24 = 5
            r4 = r8
            r14 = r5
            r5 = r9
            r40 = r14
            r14 = r21
            r21 = r6
            r6 = r13
            r13 = r7
            r7 = r23
            r15 = r8
            r8 = r57
            androidx.constraintlayout.core.b r3 = r3.n(r4, r5, r6, r7, r8)
            r10.d(r3)
            if (r34 == 0) goto L_0x01c9
            r18 = 0
        L_0x01c9:
            r23 = r18
            r18 = r36
            goto L_0x01da
        L_0x01ce:
            r40 = r5
            r13 = r7
            r15 = r8
            r14 = r21
            r21 = r6
            r23 = r18
            r18 = 1
        L_0x01da:
            if (r58 == 0) goto L_0x04fb
            if (r50 == 0) goto L_0x01ea
            r1 = r37
            r4 = r38
            r5 = r40
            r2 = r15
            r3 = 0
            r6 = 2
            r15 = r9
            goto L_0x0505
        L_0x01ea:
            if (r11 != 0) goto L_0x01f5
            if (r12 != 0) goto L_0x01f5
            if (r16 != 0) goto L_0x01f5
            r2 = r15
            r1 = 5
            r3 = 0
            goto L_0x04c6
        L_0x01f5:
            if (r11 == 0) goto L_0x0211
            if (r12 != 0) goto L_0x0211
            r7 = r41
            r8 = 0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r7.f6494f
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r1.f6492d
            if (r34 == 0) goto L_0x0209
            boolean r1 = r1 instanceof androidx.constraintlayout.core.widgets.a
            if (r1 == 0) goto L_0x0209
            r13 = 8
            goto L_0x020a
        L_0x0209:
            r13 = 5
        L_0x020a:
            r22 = r34
            r3 = r8
            r6 = r13
            r2 = r15
            goto L_0x04c9
        L_0x0211:
            r7 = r41
            r8 = 0
            if (r11 != 0) goto L_0x0248
            if (r12 == 0) goto L_0x0248
            int r1 = r42.g()
            int r1 = -r1
            r2 = 8
            r10.e(r15, r14, r1, r2)
            if (r34 == 0) goto L_0x04c3
            boolean r1 = r0.f6543j
            if (r1 == 0) goto L_0x023e
            boolean r1 = r9.f5539g
            if (r1 == 0) goto L_0x023e
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r0.f6530c0
            if (r1 == 0) goto L_0x023e
            androidx.constraintlayout.core.widgets.d r1 = (androidx.constraintlayout.core.widgets.d) r1
            if (r33 == 0) goto L_0x0239
            r1.u2(r7)
            goto L_0x04c3
        L_0x0239:
            r1.z2(r7)
            goto L_0x04c3
        L_0x023e:
            r6 = r37
            r1 = 5
            r10.i(r9, r6, r8, r1)
            r3 = r8
            r2 = r15
            goto L_0x04c6
        L_0x0248:
            r6 = r37
            if (r11 == 0) goto L_0x04c3
            if (r12 == 0) goto L_0x04c3
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r7.f6494f
            androidx.constraintlayout.core.widgets.ConstraintWidget r11 = r3.f6492d
            r12 = r42
            r3 = 2
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r12.f6494f
            androidx.constraintlayout.core.widgets.ConstraintWidget r5 = r4.f6492d
            androidx.constraintlayout.core.widgets.ConstraintWidget r4 = r31.U()
            r16 = 6
            if (r23 == 0) goto L_0x0352
            if (r2 != 0) goto L_0x02b7
            if (r1 != 0) goto L_0x028c
            if (r21 != 0) goto L_0x028c
            boolean r1 = r13.f5539g
            if (r1 == 0) goto L_0x0281
            boolean r1 = r14.f5539g
            if (r1 == 0) goto L_0x0281
            int r1 = r41.g()
            r2 = 8
            r10.e(r9, r13, r1, r2)
            int r1 = r42.g()
            int r1 = -r1
            r10.e(r15, r14, r1, r2)
            return
        L_0x0281:
            r19 = r8
            r24 = r19
            r1 = 8
            r3 = 8
            r22 = 1
            goto L_0x0294
        L_0x028c:
            r22 = r8
            r1 = 5
            r3 = 5
            r19 = 1
            r24 = 1
        L_0x0294:
            boolean r8 = r11 instanceof androidx.constraintlayout.core.widgets.a
            if (r8 != 0) goto L_0x02aa
            boolean r8 = r5 instanceof androidx.constraintlayout.core.widgets.a
            if (r8 == 0) goto L_0x029d
            goto L_0x02aa
        L_0x029d:
            r8 = r38
            r25 = r22
            r22 = r19
            r19 = r3
        L_0x02a5:
            r3 = r1
            r1 = r16
            goto L_0x039d
        L_0x02aa:
            r8 = r38
            r3 = r1
            r1 = r16
            r25 = r22
            r22 = r19
            r19 = 4
            goto L_0x039d
        L_0x02b7:
            if (r2 != r3) goto L_0x02cf
            boolean r1 = r11 instanceof androidx.constraintlayout.core.widgets.a
            if (r1 != 0) goto L_0x02cb
            boolean r1 = r5 instanceof androidx.constraintlayout.core.widgets.a
            if (r1 == 0) goto L_0x02c2
            goto L_0x02cb
        L_0x02c2:
            r8 = r38
            r1 = r16
            r3 = 5
            r19 = 5
            goto L_0x0397
        L_0x02cb:
            r8 = r38
            goto L_0x0392
        L_0x02cf:
            r8 = 1
            if (r2 != r8) goto L_0x02da
            r8 = r38
            r1 = r16
            r3 = 8
            goto L_0x0395
        L_0x02da:
            r8 = 3
            if (r2 != r8) goto L_0x0346
            int r8 = r0.H
            r3 = -1
            if (r8 != r3) goto L_0x02fa
            r8 = r38
            if (r51 == 0) goto L_0x02ec
            if (r34 == 0) goto L_0x02ea
            r1 = 5
            goto L_0x02ee
        L_0x02ea:
            r1 = 4
            goto L_0x02ee
        L_0x02ec:
            r1 = 8
        L_0x02ee:
            r3 = 8
        L_0x02f0:
            r19 = 5
        L_0x02f2:
            r22 = 1
            r24 = 1
            r25 = 1
            goto L_0x039d
        L_0x02fa:
            if (r48 == 0) goto L_0x031b
            r3 = r54
            r8 = 2
            if (r3 == r8) goto L_0x0307
            r1 = 1
            if (r3 != r1) goto L_0x0305
            goto L_0x0307
        L_0x0305:
            r1 = 0
            goto L_0x0308
        L_0x0307:
            r1 = 1
        L_0x0308:
            if (r1 != 0) goto L_0x030e
            r1 = 8
            r3 = 5
            goto L_0x0310
        L_0x030e:
            r1 = 5
            r3 = 4
        L_0x0310:
            r8 = r38
            r19 = r3
            r22 = 1
            r24 = 1
            r25 = 1
            goto L_0x02a5
        L_0x031b:
            if (r1 <= 0) goto L_0x0323
            r8 = r38
            r1 = r16
            r3 = 5
            goto L_0x02f0
        L_0x0323:
            if (r1 != 0) goto L_0x033e
            if (r21 != 0) goto L_0x033e
            if (r51 != 0) goto L_0x0331
            r8 = r38
            r1 = r16
            r3 = 5
            r19 = 8
            goto L_0x02f2
        L_0x0331:
            if (r11 == r4) goto L_0x0337
            if (r5 == r4) goto L_0x0337
            r1 = 4
            goto L_0x0338
        L_0x0337:
            r1 = 5
        L_0x0338:
            r8 = r38
            r3 = r1
            r1 = r16
            goto L_0x0343
        L_0x033e:
            r8 = r38
            r1 = r16
            r3 = 5
        L_0x0343:
            r19 = 4
            goto L_0x02f2
        L_0x0346:
            r8 = r38
            r1 = r16
            r3 = 5
            r19 = 4
            r22 = 0
            r24 = 0
            goto L_0x039b
        L_0x0352:
            boolean r1 = r13.f5539g
            if (r1 == 0) goto L_0x02cb
            boolean r1 = r14.f5539g
            if (r1 == 0) goto L_0x02cb
            int r1 = r41.g()
            int r2 = r42.g()
            r3 = 8
            r48 = r32
            r49 = r9
            r50 = r13
            r51 = r1
            r52 = r47
            r53 = r14
            r54 = r15
            r55 = r2
            r56 = r3
            r48.c(r49, r50, r51, r52, r53, r54, r55, r56)
            if (r34 == 0) goto L_0x0391
            if (r18 == 0) goto L_0x0391
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r12.f6494f
            if (r1 == 0) goto L_0x0388
            int r13 = r42.g()
            r8 = r38
            goto L_0x038b
        L_0x0388:
            r8 = r38
            r13 = 0
        L_0x038b:
            if (r14 == r8) goto L_0x0391
            r1 = 5
            r10.i(r8, r15, r13, r1)
        L_0x0391:
            return
        L_0x0392:
            r1 = r16
            r3 = 5
        L_0x0395:
            r19 = 4
        L_0x0397:
            r22 = 1
            r24 = 1
        L_0x039b:
            r25 = 0
        L_0x039d:
            if (r24 == 0) goto L_0x03a8
            if (r13 != r14) goto L_0x03a8
            if (r11 == r4) goto L_0x03a8
            r24 = 0
            r26 = 0
            goto L_0x03aa
        L_0x03a8:
            r26 = 1
        L_0x03aa:
            if (r22 == 0) goto L_0x03f0
            if (r23 != 0) goto L_0x03bf
            if (r49 != 0) goto L_0x03bf
            if (r51 != 0) goto L_0x03bf
            if (r13 != r6) goto L_0x03bf
            if (r14 != r8) goto L_0x03bf
            r22 = 0
            r26 = 8
            r27 = 8
            r28 = 0
            goto L_0x03c7
        L_0x03bf:
            r22 = r34
            r27 = r1
            r28 = r26
            r26 = r3
        L_0x03c7:
            int r29 = r41.g()
            int r30 = r42.g()
            r1 = r32
            r3 = r2
            r2 = r9
            r12 = r3
            r3 = r13
            r39 = r12
            r12 = r4
            r4 = r29
            r29 = r12
            r12 = r5
            r5 = r47
            r6 = r14
            r7 = r15
            r8 = r30
            r20 = r15
            r15 = r9
            r9 = r27
            r1.c(r2, r3, r4, r5, r6, r7, r8, r9)
            r3 = r26
            r26 = r28
            goto L_0x03fa
        L_0x03f0:
            r39 = r2
            r29 = r4
            r12 = r5
            r20 = r15
            r15 = r9
            r22 = r34
        L_0x03fa:
            int r1 = r0.f6566u0
            r2 = 8
            if (r1 != r2) goto L_0x0407
            boolean r1 = r42.n()
            if (r1 != 0) goto L_0x0407
            return
        L_0x0407:
            if (r24 == 0) goto L_0x042b
            if (r22 == 0) goto L_0x0419
            if (r13 == r14) goto L_0x0419
            if (r23 != 0) goto L_0x0419
            boolean r1 = r11 instanceof androidx.constraintlayout.core.widgets.a
            if (r1 != 0) goto L_0x0417
            boolean r1 = r12 instanceof androidx.constraintlayout.core.widgets.a
            if (r1 == 0) goto L_0x0419
        L_0x0417:
            r3 = r16
        L_0x0419:
            int r1 = r41.g()
            r10.i(r15, r13, r1, r3)
            int r1 = r42.g()
            int r1 = -r1
            r2 = r20
            r10.k(r2, r14, r1, r3)
            goto L_0x042d
        L_0x042b:
            r2 = r20
        L_0x042d:
            if (r22 == 0) goto L_0x0443
            if (r52 == 0) goto L_0x0443
            boolean r1 = r11 instanceof androidx.constraintlayout.core.widgets.a
            if (r1 != 0) goto L_0x0443
            boolean r1 = r12 instanceof androidx.constraintlayout.core.widgets.a
            if (r1 != 0) goto L_0x0443
            r1 = r29
            if (r12 == r1) goto L_0x0445
            r3 = r16
            r4 = r3
            r26 = 1
            goto L_0x0447
        L_0x0443:
            r1 = r29
        L_0x0445:
            r4 = r19
        L_0x0447:
            if (r26 == 0) goto L_0x0491
            if (r25 == 0) goto L_0x0471
            if (r51 == 0) goto L_0x044f
            if (r35 == 0) goto L_0x0471
        L_0x044f:
            if (r11 == r1) goto L_0x0456
            if (r12 != r1) goto L_0x0454
            goto L_0x0456
        L_0x0454:
            r6 = r4
            goto L_0x0458
        L_0x0456:
            r6 = r16
        L_0x0458:
            boolean r5 = r11 instanceof androidx.constraintlayout.core.widgets.f
            if (r5 != 0) goto L_0x0460
            boolean r5 = r12 instanceof androidx.constraintlayout.core.widgets.f
            if (r5 == 0) goto L_0x0461
        L_0x0460:
            r6 = 5
        L_0x0461:
            boolean r5 = r11 instanceof androidx.constraintlayout.core.widgets.a
            if (r5 != 0) goto L_0x0469
            boolean r5 = r12 instanceof androidx.constraintlayout.core.widgets.a
            if (r5 == 0) goto L_0x046a
        L_0x0469:
            r6 = 5
        L_0x046a:
            if (r51 == 0) goto L_0x046d
            r6 = 5
        L_0x046d:
            int r4 = java.lang.Math.max(r6, r4)
        L_0x0471:
            if (r22 == 0) goto L_0x0482
            int r3 = java.lang.Math.min(r3, r4)
            if (r48 == 0) goto L_0x0481
            if (r51 != 0) goto L_0x0481
            if (r11 == r1) goto L_0x047f
            if (r12 != r1) goto L_0x0481
        L_0x047f:
            r4 = 4
            goto L_0x0482
        L_0x0481:
            r4 = r3
        L_0x0482:
            int r1 = r41.g()
            r10.e(r15, r13, r1, r4)
            int r1 = r42.g()
            int r1 = -r1
            r10.e(r2, r14, r1, r4)
        L_0x0491:
            if (r22 == 0) goto L_0x04a3
            r1 = r37
            if (r1 != r13) goto L_0x049c
            int r3 = r41.g()
            goto L_0x049d
        L_0x049c:
            r3 = 0
        L_0x049d:
            if (r13 == r1) goto L_0x04a3
            r4 = 5
            r10.i(r15, r1, r3, r4)
        L_0x04a3:
            if (r22 == 0) goto L_0x04c0
            if (r23 == 0) goto L_0x04c0
            if (r45 != 0) goto L_0x04c0
            if (r21 != 0) goto L_0x04c0
            if (r23 == 0) goto L_0x04ba
            r1 = r39
            r3 = 3
            if (r1 != r3) goto L_0x04ba
            r1 = 8
            r3 = 0
            r10.i(r2, r15, r3, r1)
            r1 = 5
            goto L_0x04c8
        L_0x04ba:
            r3 = 0
            r1 = 5
            r10.i(r2, r15, r3, r1)
            goto L_0x04c8
        L_0x04c0:
            r1 = 5
            r3 = 0
            goto L_0x04c8
        L_0x04c3:
            r3 = r8
            r2 = r15
            r1 = 5
        L_0x04c6:
            r22 = r34
        L_0x04c8:
            r6 = r1
        L_0x04c9:
            if (r22 == 0) goto L_0x04fa
            if (r18 == 0) goto L_0x04fa
            r1 = r42
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r1.f6494f
            if (r4 == 0) goto L_0x04da
            int r13 = r42.g()
            r4 = r38
            goto L_0x04dd
        L_0x04da:
            r4 = r38
            r13 = r3
        L_0x04dd:
            if (r14 == r4) goto L_0x04fa
            boolean r3 = r0.f6543j
            if (r3 == 0) goto L_0x04f7
            boolean r3 = r2.f5539g
            if (r3 == 0) goto L_0x04f7
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6530c0
            if (r3 == 0) goto L_0x04f7
            androidx.constraintlayout.core.widgets.d r3 = (androidx.constraintlayout.core.widgets.d) r3
            if (r33 == 0) goto L_0x04f3
            r3.t2(r1)
            goto L_0x04f6
        L_0x04f3:
            r3.y2(r1)
        L_0x04f6:
            return
        L_0x04f7:
            r10.i(r4, r2, r13, r6)
        L_0x04fa:
            return
        L_0x04fb:
            r1 = r37
            r4 = r38
            r2 = r15
            r3 = 0
            r15 = r9
            r5 = r40
            r6 = 2
        L_0x0505:
            if (r5 >= r6) goto L_0x0546
            if (r34 == 0) goto L_0x0546
            if (r18 == 0) goto L_0x0546
            r5 = 8
            r10.i(r15, r1, r3, r5)
            if (r33 != 0) goto L_0x051b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r0.U
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r1.f6494f
            if (r1 != 0) goto L_0x0519
            goto L_0x051b
        L_0x0519:
            r13 = r3
            goto L_0x051c
        L_0x051b:
            r13 = 1
        L_0x051c:
            if (r33 != 0) goto L_0x053e
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r0.U
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r1.f6494f
            if (r1 == 0) goto L_0x053e
            androidx.constraintlayout.core.widgets.ConstraintWidget r1 = r1.f6492d
            float r5 = r1.f6536f0
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 == 0) goto L_0x053c
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r1 = r1.f6528b0
            r5 = r1[r3]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r5 != r6) goto L_0x053c
            r5 = 1
            r1 = r1[r5]
            if (r1 != r6) goto L_0x053c
            r14 = r5
            goto L_0x053f
        L_0x053c:
            r14 = r3
            goto L_0x053f
        L_0x053e:
            r14 = r13
        L_0x053f:
            if (r14 == 0) goto L_0x0546
            r1 = 8
            r10.i(r4, r2, r3, r1)
        L_0x0546:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.i(androidx.constraintlayout.core.e, boolean, boolean, boolean, boolean, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.SolverVariable, androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.core.widgets.ConstraintAnchor, androidx.constraintlayout.core.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
        r4 = r0[r4 + 1];
        r0 = r4.f6494f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean x0(int r4) {
        /*
            r3 = this;
            int r4 = r4 * 2
            androidx.constraintlayout.core.widgets.ConstraintAnchor[] r0 = r3.Y
            r1 = r0[r4]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r1.f6494f
            if (r2 == 0) goto L_0x001b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.f6494f
            if (r2 == r1) goto L_0x001b
            r1 = 1
            int r4 = r4 + r1
            r4 = r0[r4]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r4.f6494f
            if (r0 == 0) goto L_0x001b
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.f6494f
            if (r0 != r4) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r1 = 0
        L_0x001c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.x0(int):boolean");
    }

    public float A() {
        return this.f6536f0;
    }

    public boolean A0(int i10) {
        return this.f6526a0[i10];
    }

    public void A1(float f10) {
        this.f6558q0 = f10;
    }

    public int B() {
        return this.f6538g0;
    }

    public boolean B0() {
        ConstraintAnchor constraintAnchor = this.Q;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f6494f;
        if (constraintAnchor2 != null && constraintAnchor2.f6494f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.S;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f6494f;
        return constraintAnchor4 != null && constraintAnchor4.f6494f == constraintAnchor3;
    }

    public void B1(int i10) {
        this.J0 = i10;
    }

    public boolean C() {
        return this.L;
    }

    public boolean C0() {
        return this.M;
    }

    public void C1(int i10, int i11) {
        this.f6540h0 = i10;
        int i12 = i11 - i10;
        this.f6532d0 = i12;
        int i13 = this.f6554o0;
        if (i12 < i13) {
            this.f6532d0 = i13;
        }
    }

    public int D() {
        if (this.f6566u0 == 8) {
            return 0;
        }
        return this.f6534e0;
    }

    public boolean D0() {
        ConstraintAnchor constraintAnchor = this.R;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f6494f;
        if (constraintAnchor2 != null && constraintAnchor2.f6494f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.T;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f6494f;
        return constraintAnchor4 != null && constraintAnchor4.f6494f == constraintAnchor3;
    }

    public void D1(DimensionBehaviour dimensionBehaviour) {
        this.f6528b0[0] = dimensionBehaviour;
    }

    public float E() {
        return this.f6558q0;
    }

    public boolean E0() {
        return this.N;
    }

    public void E1(int i10, int i11, int i12, float f10) {
        this.f6569w = i10;
        this.f6575z = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.A = i12;
        this.B = f10;
        if (f10 > 0.0f && f10 < 1.0f && i10 == 0) {
            this.f6569w = 2;
        }
    }

    public ConstraintWidget F() {
        if (!B0()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor r10 = constraintWidget.r(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor k10 = r10 == null ? null : r10.k();
            ConstraintWidget i10 = k10 == null ? null : k10.i();
            if (i10 == U()) {
                return constraintWidget;
            }
            ConstraintAnchor k11 = i10 == null ? null : i10.r(ConstraintAnchor.Type.RIGHT).k();
            if (k11 == null || k11.i() == constraintWidget) {
                constraintWidget = i10;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public boolean F0() {
        return this.f6541i && this.f6566u0 != 8;
    }

    public void F1(float f10) {
        this.N0[0] = f10;
    }

    public int G() {
        return this.J0;
    }

    public boolean G0() {
        return this.f6555p || (this.Q.o() && this.S.o());
    }

    /* access modifiers changed from: protected */
    public void G1(int i10, boolean z10) {
        this.f6526a0[i10] = z10;
    }

    public DimensionBehaviour H() {
        return this.f6528b0[0];
    }

    public boolean H0() {
        return this.f6557q || (this.R.o() && this.T.o());
    }

    public void H1(boolean z10) {
        this.M = z10;
    }

    public int I() {
        ConstraintAnchor constraintAnchor = this.Q;
        int i10 = 0;
        if (constraintAnchor != null) {
            i10 = 0 + constraintAnchor.f6495g;
        }
        ConstraintAnchor constraintAnchor2 = this.S;
        return constraintAnchor2 != null ? i10 + constraintAnchor2.f6495g : i10;
    }

    public boolean I0() {
        return this.f6530c0 == null;
    }

    public void I1(boolean z10) {
        this.N = z10;
    }

    public int J() {
        return this.O;
    }

    public boolean J0() {
        return this.f6571x == 0 && this.f6536f0 == 0.0f && this.C == 0 && this.D == 0 && this.f6528b0[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public void J1(int i10, int i11) {
        this.O = i10;
        this.P = i11;
        N1(false);
    }

    public int K() {
        return this.P;
    }

    public boolean K0() {
        return this.f6569w == 0 && this.f6536f0 == 0.0f && this.f6575z == 0 && this.A == 0 && this.f6528b0[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public void K1(int i10, int i11) {
        if (i11 == 0) {
            c2(i10);
        } else if (i11 == 1) {
            y1(i10);
        }
    }

    public int L() {
        return o0();
    }

    public boolean L0() {
        return this.f6561s;
    }

    public void L1(int i10) {
        this.J[1] = i10;
    }

    public int M(int i10) {
        if (i10 == 0) {
            return m0();
        }
        if (i10 == 1) {
            return D();
        }
        return 0;
    }

    public boolean M0() {
        return this.F;
    }

    public void M1(int i10) {
        this.J[0] = i10;
    }

    public int N() {
        return this.J[1];
    }

    public void N0() {
        this.f6559r = true;
    }

    public void N1(boolean z10) {
        this.f6541i = z10;
    }

    public int O() {
        return this.J[0];
    }

    public void O0() {
        this.f6561s = true;
    }

    public void O1(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f6556p0 = i10;
    }

    public int P() {
        return this.f6556p0;
    }

    public boolean P0(int i10) {
        char c10 = i10 == 0 ? (char) 1 : 0;
        DimensionBehaviour[] dimensionBehaviourArr = this.f6528b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[i10];
        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[c10];
        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3;
    }

    public void P1(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f6554o0 = i10;
    }

    public int Q() {
        return this.f6554o0;
    }

    public boolean Q0() {
        DimensionBehaviour[] dimensionBehaviourArr = this.f6528b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    public void Q1(int i10, int i11) {
        this.f6548l0 = i10;
        this.f6550m0 = i11;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        r3 = r2.T;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.constraintlayout.core.widgets.ConstraintWidget R(int r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x000f
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r2.S
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r3.f6494f
            if (r0 == 0) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r0.f6494f
            if (r1 != r3) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6492d
            return r3
        L_0x000f:
            r0 = 1
            if (r3 != r0) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r2.T
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r3.f6494f
            if (r0 == 0) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r0.f6494f
            if (r1 != r3) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6492d
            return r3
        L_0x001f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.R(int):androidx.constraintlayout.core.widgets.ConstraintWidget");
    }

    public void R0() {
        this.Q.x();
        this.R.x();
        this.S.x();
        this.T.x();
        this.U.x();
        this.V.x();
        this.W.x();
        this.X.x();
        this.f6530c0 = null;
        this.K = 0.0f;
        this.f6532d0 = 0;
        this.f6534e0 = 0;
        this.f6536f0 = 0.0f;
        this.f6538g0 = -1;
        this.f6540h0 = 0;
        this.f6542i0 = 0;
        this.f6548l0 = 0;
        this.f6550m0 = 0;
        this.f6552n0 = 0;
        this.f6554o0 = 0;
        this.f6556p0 = 0;
        float f10 = f6524z1;
        this.f6558q0 = f10;
        this.f6560r0 = f10;
        DimensionBehaviour[] dimensionBehaviourArr = this.f6528b0;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f6562s0 = null;
        this.f6564t0 = 0;
        this.f6566u0 = 0;
        this.f6572x0 = null;
        this.G0 = false;
        this.H0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        float[] fArr = this.N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f6563t = -1;
        this.f6565u = -1;
        int[] iArr = this.J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f6569w = 0;
        this.f6571x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.f6575z = 0;
        this.C = 0;
        this.f6539h = false;
        this.H = -1;
        this.I = 1.0f;
        this.I0 = false;
        boolean[] zArr = this.f6537g;
        zArr[0] = true;
        zArr[1] = true;
        this.N = false;
        boolean[] zArr2 = this.f6526a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f6541i = true;
        int[] iArr2 = this.f6573y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f6547l = -1;
        this.f6549m = -1;
    }

    public void R1(int i10, int i11) {
        this.f6540h0 = i10;
        this.f6542i0 = i11;
    }

    public int S() {
        int i10;
        int i11 = this.f6534e0;
        if (this.f6528b0[1] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i11;
        }
        if (this.f6571x == 1) {
            i10 = Math.max(this.C, i11);
        } else {
            i10 = this.C;
            if (i10 > 0) {
                this.f6534e0 = i10;
            } else {
                i10 = 0;
            }
        }
        int i12 = this.D;
        return (i12 <= 0 || i12 >= i10) ? i10 : i12;
    }

    public void S0() {
        U0();
        V1(f6524z1);
        A1(f6524z1);
    }

    public void S1(ConstraintWidget constraintWidget) {
        this.f6530c0 = constraintWidget;
    }

    public int T() {
        int i10;
        int i11 = this.f6532d0;
        if (this.f6528b0[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i11;
        }
        if (this.f6569w == 1) {
            i10 = Math.max(this.f6575z, i11);
        } else {
            i10 = this.f6575z;
            if (i10 > 0) {
                this.f6532d0 = i10;
            } else {
                i10 = 0;
            }
        }
        int i12 = this.A;
        return (i12 <= 0 || i12 >= i10) ? i10 : i12;
    }

    public void T0(ConstraintAnchor constraintAnchor) {
        if (U() == null || !(U() instanceof d) || !((d) U()).K2()) {
            ConstraintAnchor r10 = r(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor r11 = r(ConstraintAnchor.Type.RIGHT);
            ConstraintAnchor r12 = r(ConstraintAnchor.Type.TOP);
            ConstraintAnchor r13 = r(ConstraintAnchor.Type.BOTTOM);
            ConstraintAnchor r14 = r(ConstraintAnchor.Type.CENTER);
            ConstraintAnchor r15 = r(ConstraintAnchor.Type.CENTER_X);
            ConstraintAnchor r16 = r(ConstraintAnchor.Type.CENTER_Y);
            if (constraintAnchor == r14) {
                if (r10.p() && r11.p() && r10.k() == r11.k()) {
                    r10.x();
                    r11.x();
                }
                if (r12.p() && r13.p() && r12.k() == r13.k()) {
                    r12.x();
                    r13.x();
                }
                this.f6558q0 = 0.5f;
            } else {
                if (constraintAnchor == r15) {
                    if (r10.p() && r11.p() && r10.k().i() == r11.k().i()) {
                        r10.x();
                        r11.x();
                    }
                    this.f6558q0 = 0.5f;
                } else if (constraintAnchor == r16) {
                    if (r12.p() && r13.p() && r12.k().i() == r13.k().i()) {
                        r12.x();
                        r13.x();
                    }
                } else if (constraintAnchor == r10 || constraintAnchor == r11 ? !(!r10.p() || r10.k() != r11.k()) : (constraintAnchor == r12 || constraintAnchor == r13) && r12.p() && r12.k() == r13.k()) {
                    r14.x();
                }
                constraintAnchor.x();
            }
            this.f6560r0 = 0.5f;
            constraintAnchor.x();
        }
    }

    /* access modifiers changed from: package-private */
    public void T1(int i10, int i11) {
        if (i11 == 0) {
            this.f6544j0 = i10;
        } else if (i11 == 1) {
            this.f6546k0 = i10;
        }
    }

    public ConstraintWidget U() {
        return this.f6530c0;
    }

    public void U0() {
        ConstraintWidget U2 = U();
        if (U2 == null || !(U2 instanceof d) || !((d) U()).K2()) {
            int size = this.Z.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.Z.get(i10).x();
            }
        }
    }

    public void U1(String str) {
        this.f6572x0 = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        r3 = r2.R;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.constraintlayout.core.widgets.ConstraintWidget V(int r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x000f
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r2.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r3.f6494f
            if (r0 == 0) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r0.f6494f
            if (r1 != r3) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6492d
            return r3
        L_0x000f:
            r0 = 1
            if (r3 != r0) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r2.R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r3.f6494f
            if (r0 == 0) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r0.f6494f
            if (r1 != r3) goto L_0x001f
            androidx.constraintlayout.core.widgets.ConstraintWidget r3 = r0.f6492d
            return r3
        L_0x001f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.V(int):androidx.constraintlayout.core.widgets.ConstraintWidget");
    }

    public void V0() {
        this.f6555p = false;
        this.f6557q = false;
        this.f6559r = false;
        this.f6561s = false;
        int size = this.Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.Z.get(i10).y();
        }
    }

    public void V1(float f10) {
        this.f6560r0 = f10;
    }

    /* access modifiers changed from: package-private */
    public int W(int i10) {
        if (i10 == 0) {
            return this.f6544j0;
        }
        if (i10 == 1) {
            return this.f6546k0;
        }
        return 0;
    }

    public void W0(androidx.constraintlayout.core.c cVar) {
        this.Q.z(cVar);
        this.R.z(cVar);
        this.S.z(cVar);
        this.T.z(cVar);
        this.U.z(cVar);
        this.X.z(cVar);
        this.V.z(cVar);
        this.W.z(cVar);
    }

    public void W1(int i10) {
        this.K0 = i10;
    }

    public int X() {
        return o0() + this.f6532d0;
    }

    public void X0() {
        this.f6559r = false;
        this.f6561s = false;
    }

    public void X1(int i10, int i11) {
        this.f6542i0 = i10;
        int i12 = i11 - i10;
        this.f6534e0 = i12;
        int i13 = this.f6556p0;
        if (i12 < i13) {
            this.f6534e0 = i13;
        }
    }

    /* access modifiers changed from: protected */
    public int Y() {
        return this.f6540h0 + this.f6548l0;
    }

    public StringBuilder Y0(StringBuilder sb2) {
        sb2.append("{\n");
        Z0(sb2, "left", this.Q);
        Z0(sb2, "top", this.R);
        Z0(sb2, "right", this.S);
        Z0(sb2, "bottom", this.T);
        Z0(sb2, "baseline", this.U);
        Z0(sb2, "centerX", this.V);
        Z0(sb2, "centerY", this.W);
        c1(sb2, this.X, this.K);
        e1(sb2, "width", this.f6532d0, this.f6554o0, this.J[0], this.f6547l, this.f6575z, this.f6569w, this.B, this.N0[0]);
        e1(sb2, "height", this.f6534e0, this.f6556p0, this.J[1], this.f6549m, this.C, this.f6571x, this.E, this.N0[1]);
        d1(sb2, "dimensionRatio", this.f6536f0, this.f6538g0);
        a1(sb2, "horizontalBias", this.f6558q0, f6524z1);
        a1(sb2, "verticalBias", this.f6560r0, f6524z1);
        sb2.append("}\n");
        return sb2;
    }

    public void Y1(DimensionBehaviour dimensionBehaviour) {
        this.f6528b0[1] = dimensionBehaviour;
    }

    /* access modifiers changed from: protected */
    public int Z() {
        return this.f6542i0 + this.f6550m0;
    }

    public void Z1(int i10, int i11, int i12, float f10) {
        this.f6571x = i10;
        this.C = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.D = i12;
        this.E = f10;
        if (f10 > 0.0f && f10 < 1.0f && i10 == 0) {
            this.f6571x = 2;
        }
    }

    public WidgetRun a0(int i10) {
        if (i10 == 0) {
            return this.f6533e;
        }
        if (i10 == 1) {
            return this.f6535f;
        }
        return null;
    }

    public void a2(float f10) {
        this.N0[1] = f10;
    }

    public void b0(StringBuilder sb2) {
        sb2.append("  " + this.f6553o + ":{\n");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("    actualWidth:");
        sb3.append(this.f6532d0);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.f6534e0);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.f6540h0);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.f6542i0);
        sb2.append("\n");
        d0(sb2, "left", this.Q);
        d0(sb2, "top", this.R);
        d0(sb2, "right", this.S);
        d0(sb2, "bottom", this.T);
        d0(sb2, "baseline", this.U);
        d0(sb2, "centerX", this.V);
        d0(sb2, "centerY", this.W);
        c0(sb2, "    width", this.f6532d0, this.f6554o0, this.J[0], this.f6547l, this.f6575z, this.f6569w, this.B, this.N0[0]);
        c0(sb2, "    height", this.f6534e0, this.f6556p0, this.J[1], this.f6549m, this.C, this.f6571x, this.E, this.N0[1]);
        d1(sb2, "    dimensionRatio", this.f6536f0, this.f6538g0);
        a1(sb2, "    horizontalBias", this.f6558q0, f6524z1);
        a1(sb2, "    verticalBias", this.f6560r0, f6524z1);
        b1(sb2, "    horizontalChainStyle", this.J0, 0);
        b1(sb2, "    verticalChainStyle", this.K0, 0);
        sb2.append("  }");
    }

    public void b2(int i10) {
        this.f6566u0 = i10;
    }

    public void c2(int i10) {
        this.f6532d0 = i10;
        int i11 = this.f6554o0;
        if (i10 < i11) {
            this.f6532d0 = i11;
        }
    }

    public void d2(boolean z10) {
        this.F = z10;
    }

    public void e(d dVar, e eVar, HashSet<ConstraintWidget> hashSet, int i10, boolean z10) {
        if (z10) {
            if (hashSet.contains(this)) {
                i.a(dVar, eVar, this);
                hashSet.remove(this);
                g(eVar, dVar.S2(64));
            } else {
                return;
            }
        }
        if (i10 == 0) {
            HashSet<ConstraintAnchor> e10 = this.Q.e();
            if (e10 != null) {
                Iterator<ConstraintAnchor> it2 = e10.iterator();
                while (it2.hasNext()) {
                    it2.next().f6492d.e(dVar, eVar, hashSet, i10, true);
                }
            }
            HashSet<ConstraintAnchor> e11 = this.S.e();
            if (e11 != null) {
                Iterator<ConstraintAnchor> it3 = e11.iterator();
                while (it3.hasNext()) {
                    it3.next().f6492d.e(dVar, eVar, hashSet, i10, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> e12 = this.R.e();
        if (e12 != null) {
            Iterator<ConstraintAnchor> it4 = e12.iterator();
            while (it4.hasNext()) {
                it4.next().f6492d.e(dVar, eVar, hashSet, i10, true);
            }
        }
        HashSet<ConstraintAnchor> e13 = this.T.e();
        if (e13 != null) {
            Iterator<ConstraintAnchor> it5 = e13.iterator();
            while (it5.hasNext()) {
                it5.next().f6492d.e(dVar, eVar, hashSet, i10, true);
            }
        }
        HashSet<ConstraintAnchor> e14 = this.U.e();
        if (e14 != null) {
            Iterator<ConstraintAnchor> it6 = e14.iterator();
            while (it6.hasNext()) {
                it6.next().f6492d.e(dVar, eVar, hashSet, i10, true);
            }
        }
    }

    public int e0() {
        return p0();
    }

    public void e2(int i10) {
        if (i10 >= 0 && i10 <= 3) {
            this.f6567v = i10;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return (this instanceof l) || (this instanceof f);
    }

    public String f0() {
        return this.f6572x0;
    }

    public void f1(boolean z10) {
        this.f6568v0 = z10;
    }

    public void f2(int i10) {
        this.f6540h0 = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v12, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: int} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x02d8  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x02e2  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x02e7  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x0300  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x0302  */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x0305  */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x0308  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x033a  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0384  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x0447  */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x04ab  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x04bf  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x04c1  */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x04c8  */
    /* JADX WARNING: Removed duplicated region for block: B:302:0x055c  */
    /* JADX WARNING: Removed duplicated region for block: B:303:0x055f  */
    /* JADX WARNING: Removed duplicated region for block: B:305:0x059f  */
    /* JADX WARNING: Removed duplicated region for block: B:307:0x05a5  */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x05cb  */
    /* JADX WARNING: Removed duplicated region for block: B:315:0x05d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g(androidx.constraintlayout.core.e r54, boolean r55) {
        /*
            r53 = this;
            r15 = r53
            r14 = r54
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.Q
            androidx.constraintlayout.core.SolverVariable r13 = r14.u(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.S
            androidx.constraintlayout.core.SolverVariable r12 = r14.u(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.R
            androidx.constraintlayout.core.SolverVariable r11 = r14.u(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.T
            androidx.constraintlayout.core.SolverVariable r10 = r14.u(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.U
            androidx.constraintlayout.core.SolverVariable r9 = r14.u(r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            r8 = 2
            r1 = 3
            r7 = 1
            r6 = 0
            if (r0 == 0) goto L_0x0055
            if (r0 == 0) goto L_0x0036
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r2 = r0.f6528b0
            r2 = r2[r6]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r2 != r3) goto L_0x0036
            r2 = r7
            goto L_0x0037
        L_0x0036:
            r2 = r6
        L_0x0037:
            if (r0 == 0) goto L_0x0043
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r0.f6528b0
            r0 = r0[r7]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r3 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r0 != r3) goto L_0x0043
            r0 = r7
            goto L_0x0044
        L_0x0043:
            r0 = r6
        L_0x0044:
            int r3 = r15.f6567v
            if (r3 == r7) goto L_0x0052
            if (r3 == r8) goto L_0x004f
            if (r3 == r1) goto L_0x0055
            r5 = r0
            r4 = r2
            goto L_0x0057
        L_0x004f:
            r5 = r0
            r4 = r6
            goto L_0x0057
        L_0x0052:
            r4 = r2
            r5 = r6
            goto L_0x0057
        L_0x0055:
            r4 = r6
            r5 = r4
        L_0x0057:
            int r0 = r15.f6566u0
            r3 = 8
            if (r0 != r3) goto L_0x0072
            boolean r0 = r15.f6568v0
            if (r0 != 0) goto L_0x0072
            boolean r0 = r53.s0()
            if (r0 != 0) goto L_0x0072
            boolean[] r0 = r15.f6526a0
            boolean r2 = r0[r6]
            if (r2 != 0) goto L_0x0072
            boolean r0 = r0[r7]
            if (r0 != 0) goto L_0x0072
            return
        L_0x0072:
            boolean r0 = r15.f6555p
            r2 = 5
            if (r0 != 0) goto L_0x007b
            boolean r8 = r15.f6557q
            if (r8 == 0) goto L_0x00f8
        L_0x007b:
            if (r0 == 0) goto L_0x00aa
            int r0 = r15.f6540h0
            r14.f(r13, r0)
            int r0 = r15.f6540h0
            int r8 = r15.f6532d0
            int r0 = r0 + r8
            r14.f(r12, r0)
            if (r4 == 0) goto L_0x00aa
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x00aa
            boolean r8 = r15.f6545k
            if (r8 == 0) goto L_0x00a1
            androidx.constraintlayout.core.widgets.d r0 = (androidx.constraintlayout.core.widgets.d) r0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r15.Q
            r0.u2(r8)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r15.S
            r0.t2(r8)
            goto L_0x00aa
        L_0x00a1:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.S
            androidx.constraintlayout.core.SolverVariable r0 = r14.u(r0)
            r14.i(r0, r12, r6, r2)
        L_0x00aa:
            boolean r0 = r15.f6557q
            if (r0 == 0) goto L_0x00eb
            int r0 = r15.f6542i0
            r14.f(r11, r0)
            int r0 = r15.f6542i0
            int r8 = r15.f6534e0
            int r0 = r0 + r8
            r14.f(r10, r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.U
            boolean r0 = r0.n()
            if (r0 == 0) goto L_0x00cb
            int r0 = r15.f6542i0
            int r8 = r15.f6552n0
            int r0 = r0 + r8
            r14.f(r9, r0)
        L_0x00cb:
            if (r5 == 0) goto L_0x00eb
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x00eb
            boolean r8 = r15.f6545k
            if (r8 == 0) goto L_0x00e2
            androidx.constraintlayout.core.widgets.d r0 = (androidx.constraintlayout.core.widgets.d) r0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r15.R
            r0.z2(r8)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r15.T
            r0.y2(r8)
            goto L_0x00eb
        L_0x00e2:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.T
            androidx.constraintlayout.core.SolverVariable r0 = r14.u(r0)
            r14.i(r0, r10, r6, r2)
        L_0x00eb:
            boolean r0 = r15.f6555p
            if (r0 == 0) goto L_0x00f8
            boolean r0 = r15.f6557q
            if (r0 == 0) goto L_0x00f8
            r15.f6555p = r6
            r15.f6557q = r6
            return
        L_0x00f8:
            androidx.constraintlayout.core.f r0 = androidx.constraintlayout.core.e.C
            r17 = 1
            if (r0 == 0) goto L_0x0104
            long r1 = r0.K
            long r1 = r1 + r17
            r0.K = r1
        L_0x0104:
            if (r55 == 0) goto L_0x0193
            androidx.constraintlayout.core.widgets.analyzer.k r1 = r15.f6533e
            if (r1 == 0) goto L_0x0193
            androidx.constraintlayout.core.widgets.analyzer.m r2 = r15.f6535f
            if (r2 == 0) goto L_0x0193
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r8 = r1.f6598h
            boolean r7 = r8.f6588j
            if (r7 == 0) goto L_0x0193
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r1.f6599i
            boolean r1 = r1.f6588j
            if (r1 == 0) goto L_0x0193
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r2.f6598h
            boolean r1 = r1.f6588j
            if (r1 == 0) goto L_0x0193
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r2.f6599i
            boolean r1 = r1.f6588j
            if (r1 == 0) goto L_0x0193
            if (r0 == 0) goto L_0x012e
            long r1 = r0.f5627w
            long r1 = r1 + r17
            r0.f5627w = r1
        L_0x012e:
            int r0 = r8.f6585g
            r14.f(r13, r0)
            androidx.constraintlayout.core.widgets.analyzer.k r0 = r15.f6533e
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6599i
            int r0 = r0.f6585g
            r14.f(r12, r0)
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r15.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6598h
            int r0 = r0.f6585g
            r14.f(r11, r0)
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r15.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6599i
            int r0 = r0.f6585g
            r14.f(r10, r0)
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r15.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6660k
            int r0 = r0.f6585g
            r14.f(r9, r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x018e
            if (r4 == 0) goto L_0x0174
            boolean[] r0 = r15.f6537g
            boolean r0 = r0[r6]
            if (r0 == 0) goto L_0x0174
            boolean r0 = r53.B0()
            if (r0 != 0) goto L_0x0174
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.S
            androidx.constraintlayout.core.SolverVariable r0 = r14.u(r0)
            r14.i(r0, r12, r6, r3)
        L_0x0174:
            if (r5 == 0) goto L_0x018e
            boolean[] r0 = r15.f6537g
            r1 = 1
            boolean r0 = r0[r1]
            if (r0 == 0) goto L_0x018e
            boolean r0 = r53.D0()
            if (r0 != 0) goto L_0x018e
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.T
            androidx.constraintlayout.core.SolverVariable r0 = r14.u(r0)
            r14.i(r0, r10, r6, r3)
        L_0x018e:
            r15.f6555p = r6
            r15.f6557q = r6
            return
        L_0x0193:
            if (r0 == 0) goto L_0x019b
            long r1 = r0.f5628x
            long r1 = r1 + r17
            r0.f5628x = r1
        L_0x019b:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x020f
            boolean r0 = r15.x0(r6)
            if (r0 == 0) goto L_0x01ae
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            androidx.constraintlayout.core.widgets.d r0 = (androidx.constraintlayout.core.widgets.d) r0
            r0.q2(r15, r6)
            r0 = 1
            goto L_0x01b2
        L_0x01ae:
            boolean r0 = r53.B0()
        L_0x01b2:
            r1 = 1
            boolean r2 = r15.x0(r1)
            if (r2 == 0) goto L_0x01c2
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r15.f6530c0
            androidx.constraintlayout.core.widgets.d r2 = (androidx.constraintlayout.core.widgets.d) r2
            r2.q2(r15, r1)
            r1 = 1
            goto L_0x01c6
        L_0x01c2:
            boolean r1 = r53.D0()
        L_0x01c6:
            if (r0 != 0) goto L_0x01e6
            if (r4 == 0) goto L_0x01e6
            int r2 = r15.f6566u0
            if (r2 == r3) goto L_0x01e6
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r15.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.f6494f
            if (r2 != 0) goto L_0x01e6
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r15.S
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.f6494f
            if (r2 != 0) goto L_0x01e6
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r15.f6530c0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.S
            androidx.constraintlayout.core.SolverVariable r2 = r14.u(r2)
            r7 = 1
            r14.i(r2, r12, r6, r7)
        L_0x01e6:
            if (r1 != 0) goto L_0x020a
            if (r5 == 0) goto L_0x020a
            int r2 = r15.f6566u0
            if (r2 == r3) goto L_0x020a
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r15.R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.f6494f
            if (r2 != 0) goto L_0x020a
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r15.T
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.f6494f
            if (r2 != 0) goto L_0x020a
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r15.U
            if (r2 != 0) goto L_0x020a
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r15.f6530c0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r2.T
            androidx.constraintlayout.core.SolverVariable r2 = r14.u(r2)
            r7 = 1
            r14.i(r2, r10, r6, r7)
        L_0x020a:
            r29 = r0
            r28 = r1
            goto L_0x0213
        L_0x020f:
            r28 = r6
            r29 = r28
        L_0x0213:
            int r0 = r15.f6532d0
            int r1 = r15.f6554o0
            if (r0 >= r1) goto L_0x021a
            goto L_0x021b
        L_0x021a:
            r1 = r0
        L_0x021b:
            int r2 = r15.f6534e0
            int r7 = r15.f6556p0
            if (r2 >= r7) goto L_0x0222
            goto L_0x0223
        L_0x0222:
            r7 = r2
        L_0x0223:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r8 = r15.f6528b0
            r3 = r8[r6]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r6 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            r22 = r1
            if (r3 == r6) goto L_0x022f
            r1 = 1
            goto L_0x0230
        L_0x022f:
            r1 = 0
        L_0x0230:
            r21 = 1
            r8 = r8[r21]
            r23 = r7
            r27 = r9
            if (r8 == r6) goto L_0x023c
            r7 = 1
            goto L_0x023d
        L_0x023c:
            r7 = 0
        L_0x023d:
            int r9 = r15.f6538g0
            r15.H = r9
            r30 = r10
            float r10 = r15.f6536f0
            r15.I = r10
            r31 = r11
            int r11 = r15.f6569w
            r32 = r12
            int r12 = r15.f6571x
            r24 = 0
            int r24 = (r10 > r24 ? 1 : (r10 == r24 ? 0 : -1))
            r33 = r13
            if (r24 <= 0) goto L_0x02c3
            int r13 = r15.f6566u0
            r14 = 8
            if (r13 == r14) goto L_0x02c3
            if (r3 != r6) goto L_0x0262
            if (r11 != 0) goto L_0x0262
            r11 = 3
        L_0x0262:
            if (r8 != r6) goto L_0x0267
            if (r12 != 0) goto L_0x0267
            r12 = 3
        L_0x0267:
            if (r3 != r6) goto L_0x0274
            if (r8 != r6) goto L_0x0274
            r13 = 3
            if (r11 != r13) goto L_0x0275
            if (r12 != r13) goto L_0x0275
            r15.h2(r4, r5, r1, r7)
            goto L_0x02b9
        L_0x0274:
            r13 = 3
        L_0x0275:
            r1 = 4
            if (r3 != r6) goto L_0x0291
            if (r11 != r13) goto L_0x0291
            r7 = 0
            r15.H = r7
            float r0 = (float) r2
            float r10 = r10 * r0
            int r0 = (int) r10
            if (r8 == r6) goto L_0x028b
            r36 = r1
            r35 = r12
            r34 = r23
            r14 = 0
            r1 = r0
            goto L_0x02cc
        L_0x028b:
            r1 = r0
            r36 = r11
            r35 = r12
            goto L_0x02bf
        L_0x0291:
            if (r8 != r6) goto L_0x02b9
            if (r12 != r13) goto L_0x02b9
            r2 = 1
            r15.H = r2
            r2 = -1
            if (r9 != r2) goto L_0x02a0
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 / r10
            r15.I = r2
        L_0x02a0:
            float r2 = r15.I
            float r0 = (float) r0
            float r2 = r2 * r0
            int r7 = (int) r2
            if (r3 == r6) goto L_0x02b0
            r35 = r1
            r34 = r7
            r36 = r11
            r1 = r22
            goto L_0x02cb
        L_0x02b0:
            r34 = r7
            r36 = r11
            r35 = r12
            r1 = r22
            goto L_0x02c1
        L_0x02b9:
            r36 = r11
            r35 = r12
            r1 = r22
        L_0x02bf:
            r34 = r23
        L_0x02c1:
            r14 = 1
            goto L_0x02cc
        L_0x02c3:
            r36 = r11
            r35 = r12
            r1 = r22
            r34 = r23
        L_0x02cb:
            r14 = 0
        L_0x02cc:
            int[] r0 = r15.f6573y
            r2 = 0
            r0[r2] = r36
            r2 = 1
            r0[r2] = r35
            r15.f6539h = r14
            if (r14 == 0) goto L_0x02e2
            int r0 = r15.H
            r2 = -1
            if (r0 == 0) goto L_0x02df
            if (r0 != r2) goto L_0x02e3
        L_0x02df:
            r20 = 1
            goto L_0x02e5
        L_0x02e2:
            r2 = -1
        L_0x02e3:
            r20 = 0
        L_0x02e5:
            if (r14 == 0) goto L_0x02f1
            int r0 = r15.H
            r3 = 1
            if (r0 == r3) goto L_0x02ee
            if (r0 != r2) goto L_0x02f1
        L_0x02ee:
            r37 = 1
            goto L_0x02f3
        L_0x02f1:
            r37 = 0
        L_0x02f3:
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r15.f6528b0
            r2 = 0
            r0 = r0[r2]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour r13 = androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            if (r0 != r13) goto L_0x0302
            boolean r0 = r15 instanceof androidx.constraintlayout.core.widgets.d
            if (r0 == 0) goto L_0x0302
            r9 = 1
            goto L_0x0303
        L_0x0302:
            r9 = 0
        L_0x0303:
            if (r9 == 0) goto L_0x0308
            r22 = 0
            goto L_0x030a
        L_0x0308:
            r22 = r1
        L_0x030a:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.X
            boolean r0 = r0.p()
            r1 = 1
            r38 = r0 ^ 1
            boolean[] r0 = r15.f6526a0
            r2 = 0
            boolean r23 = r0[r2]
            boolean r39 = r0[r1]
            int r0 = r15.f6563t
            r40 = 0
            r8 = 2
            if (r0 == r8) goto L_0x0431
            boolean r0 = r15.f6555p
            if (r0 != 0) goto L_0x0431
            if (r55 == 0) goto L_0x0388
            androidx.constraintlayout.core.widgets.analyzer.k r0 = r15.f6533e
            if (r0 == 0) goto L_0x0388
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r0.f6598h
            boolean r2 = r1.f6588j
            if (r2 == 0) goto L_0x0388
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6599i
            boolean r0 = r0.f6588j
            if (r0 != 0) goto L_0x0338
            goto L_0x0388
        L_0x0338:
            if (r55 == 0) goto L_0x0384
            int r0 = r1.f6585g
            r12 = r54
            r11 = r33
            r12.f(r11, r0)
            androidx.constraintlayout.core.widgets.analyzer.k r0 = r15.f6533e
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6599i
            int r0 = r0.f6585g
            r10 = r32
            r12.f(r10, r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x036e
            if (r4 == 0) goto L_0x036e
            boolean[] r0 = r15.f6537g
            r1 = 0
            boolean r0 = r0[r1]
            if (r0 == 0) goto L_0x036e
            boolean r0 = r53.B0()
            if (r0 != 0) goto L_0x036e
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.S
            androidx.constraintlayout.core.SolverVariable r0 = r12.u(r0)
            r3 = 8
            r12.i(r0, r10, r1, r3)
        L_0x036e:
            r43 = r4
            r47 = r5
            r48 = r6
            r52 = r13
            r32 = r14
            r49 = r27
            r50 = r30
            r51 = r31
            r30 = r10
            r31 = r11
            goto L_0x0445
        L_0x0384:
            r12 = r54
            goto L_0x0431
        L_0x0388:
            r12 = r54
            r10 = r32
            r11 = r33
            r3 = 8
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x039c
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.S
            androidx.constraintlayout.core.SolverVariable r0 = r12.u(r0)
            r7 = r0
            goto L_0x039e
        L_0x039c:
            r7 = r40
        L_0x039e:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x03ab
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.Q
            androidx.constraintlayout.core.SolverVariable r0 = r12.u(r0)
            r16 = r0
            goto L_0x03ad
        L_0x03ab:
            r16 = r40
        L_0x03ad:
            boolean[] r0 = r15.f6537g
            r17 = 0
            boolean r18 = r0[r17]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r15.f6528b0
            r32 = r0[r17]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r15.Q
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r15.S
            r41 = r2
            int r2 = r15.f6540h0
            r42 = r2
            int r2 = r15.f6554o0
            int[] r3 = r15.J
            r44 = r3[r17]
            float r3 = r15.f6558q0
            r21 = 1
            r0 = r0[r21]
            if (r0 != r6) goto L_0x03d2
            r45 = r21
            goto L_0x03d4
        L_0x03d2:
            r45 = r17
        L_0x03d4:
            int r0 = r15.f6575z
            r24 = r0
            int r0 = r15.A
            r25 = r0
            float r0 = r15.B
            r26 = r0
            r0 = r53
            r46 = r1
            r1 = r54
            r19 = r41
            r33 = r42
            r41 = r2
            r2 = 1
            r42 = r3
            r3 = r4
            r43 = r4
            r4 = r5
            r47 = r5
            r5 = r18
            r48 = r6
            r6 = r16
            r8 = r32
            r49 = r27
            r16 = r10
            r50 = r30
            r10 = r46
            r17 = r11
            r51 = r31
            r11 = r19
            r30 = r16
            r12 = r33
            r52 = r13
            r31 = r17
            r13 = r22
            r32 = r14
            r14 = r41
            r15 = r44
            r16 = r42
            r17 = r20
            r18 = r45
            r19 = r29
            r20 = r28
            r21 = r23
            r22 = r36
            r23 = r35
            r27 = r38
            r0.i(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            goto L_0x0445
        L_0x0431:
            r43 = r4
            r47 = r5
            r48 = r6
            r52 = r13
            r49 = r27
            r50 = r30
            r51 = r31
            r30 = r32
            r31 = r33
            r32 = r14
        L_0x0445:
            if (r55 == 0) goto L_0x04ab
            r15 = r53
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r15.f6535f
            if (r0 == 0) goto L_0x049e
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r1 = r0.f6598h
            boolean r2 = r1.f6588j
            if (r2 == 0) goto L_0x049e
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6599i
            boolean r0 = r0.f6588j
            if (r0 == 0) goto L_0x049e
            int r0 = r1.f6585g
            r14 = r54
            r13 = r51
            r14.f(r13, r0)
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r15.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6599i
            int r0 = r0.f6585g
            r12 = r50
            r14.f(r12, r0)
            androidx.constraintlayout.core.widgets.analyzer.m r0 = r15.f6535f
            androidx.constraintlayout.core.widgets.analyzer.DependencyNode r0 = r0.f6660k
            int r0 = r0.f6585g
            r1 = r49
            r14.f(r1, r0)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x0498
            if (r28 != 0) goto L_0x0498
            if (r47 == 0) goto L_0x0498
            boolean[] r2 = r15.f6537g
            r11 = 1
            boolean r2 = r2[r11]
            if (r2 == 0) goto L_0x0494
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.T
            androidx.constraintlayout.core.SolverVariable r0 = r14.u(r0)
            r2 = 8
            r10 = 0
            r14.i(r0, r12, r10, r2)
            goto L_0x049c
        L_0x0494:
            r2 = 8
            r10 = 0
            goto L_0x049c
        L_0x0498:
            r2 = 8
            r10 = 0
            r11 = 1
        L_0x049c:
            r7 = r10
            goto L_0x04ba
        L_0x049e:
            r14 = r54
            r1 = r49
            r12 = r50
            r13 = r51
            r2 = 8
            r10 = 0
            r11 = 1
            goto L_0x04b9
        L_0x04ab:
            r2 = 8
            r10 = 0
            r11 = 1
            r15 = r53
            r14 = r54
            r1 = r49
            r12 = r50
            r13 = r51
        L_0x04b9:
            r7 = r11
        L_0x04ba:
            int r0 = r15.f6565u
            r3 = 2
            if (r0 != r3) goto L_0x04c1
            r6 = r10
            goto L_0x04c2
        L_0x04c1:
            r6 = r7
        L_0x04c2:
            if (r6 == 0) goto L_0x059f
            boolean r0 = r15.f6557q
            if (r0 != 0) goto L_0x059f
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r15.f6528b0
            r0 = r0[r11]
            r3 = r52
            if (r0 != r3) goto L_0x04d6
            boolean r0 = r15 instanceof androidx.constraintlayout.core.widgets.d
            if (r0 == 0) goto L_0x04d6
            r9 = r11
            goto L_0x04d7
        L_0x04d6:
            r9 = r10
        L_0x04d7:
            if (r9 == 0) goto L_0x04db
            r34 = r10
        L_0x04db:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x04e7
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.T
            androidx.constraintlayout.core.SolverVariable r0 = r14.u(r0)
            r7 = r0
            goto L_0x04e9
        L_0x04e7:
            r7 = r40
        L_0x04e9:
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r15.f6530c0
            if (r0 == 0) goto L_0x04f5
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.R
            androidx.constraintlayout.core.SolverVariable r0 = r14.u(r0)
            r6 = r0
            goto L_0x04f7
        L_0x04f5:
            r6 = r40
        L_0x04f7:
            int r0 = r15.f6552n0
            if (r0 > 0) goto L_0x04ff
            int r0 = r15.f6566u0
            if (r0 != r2) goto L_0x053c
        L_0x04ff:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.U
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r0.f6494f
            if (r3 == 0) goto L_0x052c
            int r0 = r53.t()
            r14.e(r1, r13, r0, r2)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.U
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.f6494f
            androidx.constraintlayout.core.SolverVariable r0 = r14.u(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r15.U
            int r3 = r3.g()
            r14.e(r1, r0, r3, r2)
            if (r47 == 0) goto L_0x0529
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r15.T
            androidx.constraintlayout.core.SolverVariable r0 = r14.u(r0)
            r1 = 5
            r14.i(r7, r0, r10, r1)
        L_0x0529:
            r27 = r10
            goto L_0x053e
        L_0x052c:
            int r3 = r15.f6566u0
            if (r3 != r2) goto L_0x0535
            int r0 = r0.g()
            goto L_0x0539
        L_0x0535:
            int r0 = r53.t()
        L_0x0539:
            r14.e(r1, r13, r0, r2)
        L_0x053c:
            r27 = r38
        L_0x053e:
            boolean[] r0 = r15.f6537g
            boolean r5 = r0[r11]
            androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour[] r0 = r15.f6528b0
            r8 = r0[r11]
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r15.R
            androidx.constraintlayout.core.widgets.ConstraintAnchor r3 = r15.T
            int r1 = r15.f6542i0
            int r2 = r15.f6556p0
            int[] r10 = r15.J
            r16 = r10[r11]
            float r10 = r15.f6560r0
            r17 = 0
            r0 = r0[r17]
            r11 = r48
            if (r0 != r11) goto L_0x055f
            r18 = 1
            goto L_0x0561
        L_0x055f:
            r18 = r17
        L_0x0561:
            int r0 = r15.C
            r24 = r0
            int r0 = r15.D
            r25 = r0
            float r0 = r15.E
            r26 = r0
            r0 = r53
            r19 = r1
            r1 = r54
            r20 = r2
            r2 = 0
            r11 = r3
            r3 = r47
            r21 = r4
            r4 = r43
            r17 = r10
            r10 = r21
            r33 = r12
            r12 = r19
            r38 = r13
            r13 = r34
            r14 = r20
            r15 = r16
            r16 = r17
            r17 = r37
            r19 = r28
            r20 = r29
            r21 = r39
            r22 = r35
            r23 = r36
            r0.i(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            goto L_0x05a3
        L_0x059f:
            r33 = r12
            r38 = r13
        L_0x05a3:
            if (r32 == 0) goto L_0x05cb
            r6 = 8
            r7 = r53
            int r0 = r7.H
            r1 = 1
            float r5 = r7.I
            if (r0 != r1) goto L_0x05bb
            r0 = r54
            r1 = r33
            r2 = r38
            r3 = r30
            r4 = r31
            goto L_0x05c7
        L_0x05bb:
            r6 = 8
            r0 = r54
            r1 = r30
            r2 = r31
            r3 = r33
            r4 = r38
        L_0x05c7:
            r0.l(r1, r2, r3, r4, r5, r6)
            goto L_0x05cd
        L_0x05cb:
            r7 = r53
        L_0x05cd:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r7.X
            boolean r0 = r0.p()
            if (r0 == 0) goto L_0x05f5
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r7.X
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r0.k()
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r0.i()
            float r1 = r7.K
            r2 = 1119092736(0x42b40000, float:90.0)
            float r1 = r1 + r2
            double r1 = (double) r1
            double r1 = java.lang.Math.toRadians(r1)
            float r1 = (float) r1
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r7.X
            int r2 = r2.g()
            r3 = r54
            r3.b(r7, r0, r1, r2)
        L_0x05f5:
            r0 = 0
            r7.f6555p = r0
            r7.f6557q = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.g(androidx.constraintlayout.core.e, boolean):void");
    }

    public float g0() {
        return this.f6560r0;
    }

    public void g1(int i10) {
        this.f6552n0 = i10;
        this.L = i10 > 0;
    }

    public void g2(int i10) {
        this.f6542i0 = i10;
    }

    public boolean h() {
        return this.f6566u0 != 8;
    }

    public ConstraintWidget h0() {
        if (!D0()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor r10 = constraintWidget.r(ConstraintAnchor.Type.TOP);
            ConstraintAnchor k10 = r10 == null ? null : r10.k();
            ConstraintWidget i10 = k10 == null ? null : k10.i();
            if (i10 == U()) {
                return constraintWidget;
            }
            ConstraintAnchor k11 = i10 == null ? null : i10.r(ConstraintAnchor.Type.BOTTOM).k();
            if (k11 == null || k11.i() == constraintWidget) {
                constraintWidget = i10;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public void h1(Object obj) {
        this.f6562s0 = obj;
    }

    public void h2(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.H == -1) {
            if (z12 && !z13) {
                this.H = 0;
            } else if (!z12 && z13) {
                this.H = 1;
                if (this.f6538g0 == -1) {
                    this.I = 1.0f / this.I;
                }
            }
        }
        if (this.H == 0 && (!this.R.p() || !this.T.p())) {
            this.H = 1;
        } else if (this.H == 1 && (!this.Q.p() || !this.S.p())) {
            this.H = 0;
        }
        if (this.H == -1 && (!this.R.p() || !this.T.p() || !this.Q.p() || !this.S.p())) {
            if (this.R.p() && this.T.p()) {
                this.H = 0;
            } else if (this.Q.p() && this.S.p()) {
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
        if (this.H == -1) {
            int i10 = this.f6575z;
            if (i10 > 0 && this.C == 0) {
                this.H = 0;
            } else if (i10 == 0 && this.C > 0) {
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
    }

    public int i0() {
        return this.K0;
    }

    public void i1(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f6564t0 = i10;
    }

    public void i2(boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean m10 = z10 & this.f6533e.m();
        boolean m11 = z11 & this.f6535f.m();
        k kVar = this.f6533e;
        int i12 = kVar.f6598h.f6585g;
        m mVar = this.f6535f;
        int i13 = mVar.f6598h.f6585g;
        int i14 = kVar.f6599i.f6585g;
        int i15 = mVar.f6599i.f6585g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (m10) {
            this.f6540h0 = i12;
        }
        if (m11) {
            this.f6542i0 = i13;
        }
        if (this.f6566u0 == 8) {
            this.f6532d0 = 0;
            this.f6534e0 = 0;
            return;
        }
        if (m10) {
            if (this.f6528b0[0] == DimensionBehaviour.FIXED && i17 < (i11 = this.f6532d0)) {
                i17 = i11;
            }
            this.f6532d0 = i17;
            int i19 = this.f6554o0;
            if (i17 < i19) {
                this.f6532d0 = i19;
            }
        }
        if (m11) {
            if (this.f6528b0[1] == DimensionBehaviour.FIXED && i18 < (i10 = this.f6534e0)) {
                i18 = i10;
            }
            this.f6534e0 = i18;
            int i20 = this.f6556p0;
            if (i18 < i20) {
                this.f6534e0 = i20;
            }
        }
    }

    public void j(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        k(type, constraintWidget, type2, 0);
    }

    public DimensionBehaviour j0() {
        return this.f6528b0[1];
    }

    public void j1(String str) {
        this.f6570w0 = str;
    }

    public void j2(e eVar, boolean z10) {
        m mVar;
        k kVar;
        int O2 = eVar.O(this.Q);
        int O3 = eVar.O(this.R);
        int O4 = eVar.O(this.S);
        int O5 = eVar.O(this.T);
        if (z10 && (kVar = this.f6533e) != null) {
            DependencyNode dependencyNode = kVar.f6598h;
            if (dependencyNode.f6588j) {
                DependencyNode dependencyNode2 = kVar.f6599i;
                if (dependencyNode2.f6588j) {
                    O2 = dependencyNode.f6585g;
                    O4 = dependencyNode2.f6585g;
                }
            }
        }
        if (z10 && (mVar = this.f6535f) != null) {
            DependencyNode dependencyNode3 = mVar.f6598h;
            if (dependencyNode3.f6588j) {
                DependencyNode dependencyNode4 = mVar.f6599i;
                if (dependencyNode4.f6588j) {
                    O3 = dependencyNode3.f6585g;
                    O5 = dependencyNode4.f6585g;
                }
            }
        }
        int i10 = O5 - O3;
        if (O4 - O2 < 0 || i10 < 0 || O2 == Integer.MIN_VALUE || O2 == Integer.MAX_VALUE || O3 == Integer.MIN_VALUE || O3 == Integer.MAX_VALUE || O4 == Integer.MIN_VALUE || O4 == Integer.MAX_VALUE || O5 == Integer.MIN_VALUE || O5 == Integer.MAX_VALUE) {
            O2 = 0;
            O5 = 0;
            O3 = 0;
            O4 = 0;
        }
        v1(O2, O3, O4, O5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0156, code lost:
        if (r11 != null) goto L_0x018c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0187, code lost:
        if (r11.p() != false) goto L_0x0189;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01b6, code lost:
        if (r11.p() != false) goto L_0x0189;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void k(androidx.constraintlayout.core.widgets.ConstraintAnchor.Type r9, androidx.constraintlayout.core.widgets.ConstraintWidget r10, androidx.constraintlayout.core.widgets.ConstraintAnchor.Type r11, int r12) {
        /*
            r8 = this;
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER
            r1 = 0
            if (r9 != r0) goto L_0x009a
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            if (r11 != r0) goto L_0x0074
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r12 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r2 = r8.r(r12)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r4 = r8.r(r3)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r6 = r8.r(r5)
            r7 = 1
            if (r11 == 0) goto L_0x0028
            boolean r11 = r11.p()
            if (r11 != 0) goto L_0x0030
        L_0x0028:
            if (r2 == 0) goto L_0x0032
            boolean r11 = r2.p()
            if (r11 == 0) goto L_0x0032
        L_0x0030:
            r9 = r1
            goto L_0x0039
        L_0x0032:
            r8.k(r9, r10, r9, r1)
            r8.k(r12, r10, r12, r1)
            r9 = r7
        L_0x0039:
            if (r4 == 0) goto L_0x0041
            boolean r11 = r4.p()
            if (r11 != 0) goto L_0x0049
        L_0x0041:
            if (r6 == 0) goto L_0x004b
            boolean r11 = r6.p()
            if (r11 == 0) goto L_0x004b
        L_0x0049:
            r7 = r1
            goto L_0x0051
        L_0x004b:
            r8.k(r3, r10, r3, r1)
            r8.k(r5, r10, r5, r1)
        L_0x0051:
            if (r9 == 0) goto L_0x005e
            if (r7 == 0) goto L_0x005e
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r8.r(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r10.r(r0)
            goto L_0x00be
        L_0x005e:
            if (r9 == 0) goto L_0x006f
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER_X
        L_0x0062:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.r(r9)
            r11.a(r9, r1)
            goto L_0x01bc
        L_0x006f:
            if (r7 == 0) goto L_0x01bc
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER_Y
            goto L_0x0062
        L_0x0074:
            if (r11 == r9) goto L_0x0089
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r12 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            if (r11 != r12) goto L_0x007b
            goto L_0x0089
        L_0x007b:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            if (r11 == r9) goto L_0x0083
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r12 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            if (r11 != r12) goto L_0x01bc
        L_0x0083:
            r8.k(r9, r10, r11, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            goto L_0x008e
        L_0x0089:
            r8.k(r9, r10, r11, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
        L_0x008e:
            r8.k(r9, r10, r11, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r8.r(r0)
        L_0x0095:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r10.r(r11)
            goto L_0x00be
        L_0x009a:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER_X
            if (r9 != r2) goto L_0x00c3
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            if (r11 == r3) goto L_0x00a6
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            if (r11 != r4) goto L_0x00c3
        L_0x00a6:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r8.r(r3)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r10.r(r11)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r11 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r8.r(r11)
            r9.a(r10, r1)
            r11.a(r10, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r8.r(r2)
        L_0x00be:
            r9.a(r10, r1)
            goto L_0x01bc
        L_0x00c3:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.CENTER_Y
            if (r9 != r3) goto L_0x00ec
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            if (r11 == r4) goto L_0x00cf
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            if (r11 != r5) goto L_0x00ec
        L_0x00cf:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.r(r11)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r8.r(r4)
            r10.a(r9, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r10 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r8.r(r10)
            r10.a(r9, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r8.r(r3)
            r10.a(r9, r1)
            goto L_0x01bc
        L_0x00ec:
            if (r9 != r2) goto L_0x010f
            if (r11 != r2) goto L_0x010f
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.r(r9)
            r12.a(r9, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.r(r9)
            r12.a(r9, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r8.r(r2)
            goto L_0x0095
        L_0x010f:
            if (r9 != r3) goto L_0x0133
            if (r11 != r3) goto L_0x0133
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.r(r9)
            r12.a(r9, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r12 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r10.r(r9)
            r12.a(r9, r1)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r8.r(r3)
            goto L_0x0095
        L_0x0133:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r1 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r10 = r10.r(r11)
            boolean r11 = r1.v(r10)
            if (r11 == 0) goto L_0x01bc
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r11 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE
            if (r9 != r11) goto L_0x0159
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r9 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r11 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r8.r(r11)
            if (r9 == 0) goto L_0x0156
            r9.x()
        L_0x0156:
            if (r11 == 0) goto L_0x01b9
            goto L_0x018c
        L_0x0159:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            if (r9 == r4) goto L_0x0190
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            if (r9 != r4) goto L_0x0162
            goto L_0x0190
        L_0x0162:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r11 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            if (r9 == r11) goto L_0x016a
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r11 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            if (r9 != r11) goto L_0x01b9
        L_0x016a:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r8.r(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r11.k()
            if (r0 == r10) goto L_0x0177
            r11.x()
        L_0x0177:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r9.h()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r8.r(r2)
            boolean r0 = r11.p()
            if (r0 == 0) goto L_0x01b9
        L_0x0189:
            r9.x()
        L_0x018c:
            r11.x()
            goto L_0x01b9
        L_0x0190:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r8.r(r11)
            if (r11 == 0) goto L_0x0199
            r11.x()
        L_0x0199:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r8.r(r0)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r0 = r11.k()
            if (r0 == r10) goto L_0x01a6
            r11.x()
        L_0x01a6:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r8.r(r9)
            androidx.constraintlayout.core.widgets.ConstraintAnchor r9 = r9.h()
            androidx.constraintlayout.core.widgets.ConstraintAnchor r11 = r8.r(r3)
            boolean r0 = r11.p()
            if (r0 == 0) goto L_0x01b9
            goto L_0x0189
        L_0x01b9:
            r1.a(r10, r12)
        L_0x01bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.k(androidx.constraintlayout.core.widgets.ConstraintAnchor$Type, androidx.constraintlayout.core.widgets.ConstraintWidget, androidx.constraintlayout.core.widgets.ConstraintAnchor$Type, int):void");
    }

    public int k0() {
        int i10 = 0;
        if (this.Q != null) {
            i10 = 0 + this.R.f6495g;
        }
        return this.S != null ? i10 + this.T.f6495g : i10;
    }

    public void k1(e eVar, String str) {
        this.f6570w0 = str;
        SolverVariable u10 = eVar.u(this.Q);
        SolverVariable u11 = eVar.u(this.R);
        SolverVariable u12 = eVar.u(this.S);
        SolverVariable u13 = eVar.u(this.T);
        u10.m(str + ".left");
        u11.m(str + ".top");
        u12.m(str + ".right");
        u13.m(str + ".bottom");
        SolverVariable u14 = eVar.u(this.U);
        u14.m(str + ".baseline");
    }

    public void l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        if (constraintAnchor.i() == this) {
            k(constraintAnchor.l(), constraintAnchor2.i(), constraintAnchor2.l(), i10);
        }
    }

    public int l0() {
        return this.f6566u0;
    }

    public void l1(int i10, int i11) {
        this.f6532d0 = i10;
        int i12 = this.f6554o0;
        if (i10 < i12) {
            this.f6532d0 = i12;
        }
        this.f6534e0 = i11;
        int i13 = this.f6556p0;
        if (i11 < i13) {
            this.f6534e0 = i13;
        }
    }

    public void m(ConstraintWidget constraintWidget, float f10, int i10) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        v0(type, constraintWidget, type, i10, 0);
        this.K = f10;
    }

    public int m0() {
        if (this.f6566u0 == 8) {
            return 0;
        }
        return this.f6532d0;
    }

    public void m1(float f10, int i10) {
        this.f6536f0 = f10;
        this.f6538g0 = i10;
    }

    public void n(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        this.f6563t = constraintWidget.f6563t;
        this.f6565u = constraintWidget.f6565u;
        this.f6569w = constraintWidget.f6569w;
        this.f6571x = constraintWidget.f6571x;
        int[] iArr = this.f6573y;
        int[] iArr2 = constraintWidget.f6573y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f6575z = constraintWidget.f6575z;
        this.A = constraintWidget.A;
        this.C = constraintWidget.C;
        this.D = constraintWidget.D;
        this.E = constraintWidget.E;
        this.F = constraintWidget.F;
        this.G = constraintWidget.G;
        this.H = constraintWidget.H;
        this.I = constraintWidget.I;
        int[] iArr3 = constraintWidget.J;
        this.J = Arrays.copyOf(iArr3, iArr3.length);
        this.K = constraintWidget.K;
        this.L = constraintWidget.L;
        this.M = constraintWidget.M;
        this.Q.x();
        this.R.x();
        this.S.x();
        this.T.x();
        this.U.x();
        this.V.x();
        this.W.x();
        this.X.x();
        this.f6528b0 = (DimensionBehaviour[]) Arrays.copyOf(this.f6528b0, 2);
        ConstraintWidget constraintWidget2 = null;
        this.f6530c0 = this.f6530c0 == null ? null : hashMap.get(constraintWidget.f6530c0);
        this.f6532d0 = constraintWidget.f6532d0;
        this.f6534e0 = constraintWidget.f6534e0;
        this.f6536f0 = constraintWidget.f6536f0;
        this.f6538g0 = constraintWidget.f6538g0;
        this.f6540h0 = constraintWidget.f6540h0;
        this.f6542i0 = constraintWidget.f6542i0;
        this.f6544j0 = constraintWidget.f6544j0;
        this.f6546k0 = constraintWidget.f6546k0;
        this.f6548l0 = constraintWidget.f6548l0;
        this.f6550m0 = constraintWidget.f6550m0;
        this.f6552n0 = constraintWidget.f6552n0;
        this.f6554o0 = constraintWidget.f6554o0;
        this.f6556p0 = constraintWidget.f6556p0;
        this.f6558q0 = constraintWidget.f6558q0;
        this.f6560r0 = constraintWidget.f6560r0;
        this.f6562s0 = constraintWidget.f6562s0;
        this.f6564t0 = constraintWidget.f6564t0;
        this.f6566u0 = constraintWidget.f6566u0;
        this.f6568v0 = constraintWidget.f6568v0;
        this.f6570w0 = constraintWidget.f6570w0;
        this.f6572x0 = constraintWidget.f6572x0;
        this.f6574y0 = constraintWidget.f6574y0;
        this.f6576z0 = constraintWidget.f6576z0;
        this.A0 = constraintWidget.A0;
        this.B0 = constraintWidget.B0;
        this.C0 = constraintWidget.C0;
        this.D0 = constraintWidget.D0;
        this.E0 = constraintWidget.E0;
        this.F0 = constraintWidget.F0;
        this.G0 = constraintWidget.G0;
        this.H0 = constraintWidget.H0;
        this.J0 = constraintWidget.J0;
        this.K0 = constraintWidget.K0;
        this.L0 = constraintWidget.L0;
        this.M0 = constraintWidget.M0;
        float[] fArr = this.N0;
        float[] fArr2 = constraintWidget.N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.O0;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.O0;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.P0;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.P0;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget3 = constraintWidget.Q0;
        this.Q0 = constraintWidget3 == null ? null : hashMap.get(constraintWidget3);
        ConstraintWidget constraintWidget4 = constraintWidget.R0;
        if (constraintWidget4 != null) {
            constraintWidget2 = hashMap.get(constraintWidget4);
        }
        this.R0 = constraintWidget2;
    }

    public int n0() {
        return this.f6567v;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n1(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L_0x0090
            int r1 = r9.length()
            if (r1 != 0) goto L_0x000b
            goto L_0x0090
        L_0x000b:
            int r1 = r9.length()
            r2 = 44
            int r2 = r9.indexOf(r2)
            r3 = 0
            r4 = 1
            r5 = -1
            if (r2 <= 0) goto L_0x0039
            int r6 = r1 + -1
            if (r2 >= r6) goto L_0x0039
            java.lang.String r6 = r9.substring(r3, r2)
            java.lang.String r7 = "W"
            boolean r7 = r6.equalsIgnoreCase(r7)
            if (r7 == 0) goto L_0x002b
            goto L_0x0036
        L_0x002b:
            java.lang.String r3 = "H"
            boolean r3 = r6.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x0035
            r3 = r4
            goto L_0x0036
        L_0x0035:
            r3 = r5
        L_0x0036:
            int r2 = r2 + r4
            r5 = r3
            r3 = r2
        L_0x0039:
            r2 = 58
            int r2 = r9.indexOf(r2)
            if (r2 < 0) goto L_0x0077
            int r1 = r1 - r4
            if (r2 >= r1) goto L_0x0077
            java.lang.String r1 = r9.substring(r3, r2)
            int r2 = r2 + r4
            java.lang.String r9 = r9.substring(r2)
            int r2 = r1.length()
            if (r2 <= 0) goto L_0x0086
            int r2 = r9.length()
            if (r2 <= 0) goto L_0x0086
            float r1 = java.lang.Float.parseFloat(r1)     // Catch:{ NumberFormatException -> 0x0086 }
            float r9 = java.lang.Float.parseFloat(r9)     // Catch:{ NumberFormatException -> 0x0086 }
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x0086
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x0086
            if (r5 != r4) goto L_0x0071
            float r9 = r9 / r1
            float r9 = java.lang.Math.abs(r9)     // Catch:{ NumberFormatException -> 0x0086 }
            goto L_0x0087
        L_0x0071:
            float r1 = r1 / r9
            float r9 = java.lang.Math.abs(r1)     // Catch:{ NumberFormatException -> 0x0086 }
            goto L_0x0087
        L_0x0077:
            java.lang.String r9 = r9.substring(r3)
            int r1 = r9.length()
            if (r1 <= 0) goto L_0x0086
            float r9 = java.lang.Float.parseFloat(r9)     // Catch:{ NumberFormatException -> 0x0086 }
            goto L_0x0087
        L_0x0086:
            r9 = r0
        L_0x0087:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x008f
            r8.f6536f0 = r9
            r8.f6538g0 = r5
        L_0x008f:
            return
        L_0x0090:
            r8.f6536f0 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.ConstraintWidget.n1(java.lang.String):void");
    }

    public void o(e eVar) {
        eVar.u(this.Q);
        eVar.u(this.R);
        eVar.u(this.S);
        eVar.u(this.T);
        if (this.f6552n0 > 0) {
            eVar.u(this.U);
        }
    }

    public int o0() {
        ConstraintWidget constraintWidget = this.f6530c0;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.f6540h0 : ((d) constraintWidget).I1 + this.f6540h0;
    }

    public void o1(int i10) {
        if (this.L) {
            int i11 = i10 - this.f6552n0;
            int i12 = this.f6534e0 + i11;
            this.f6542i0 = i11;
            this.R.A(i11);
            this.T.A(i12);
            this.U.A(i10);
            this.f6557q = true;
        }
    }

    public void p() {
        this.f6541i = true;
    }

    public int p0() {
        ConstraintWidget constraintWidget = this.f6530c0;
        return (constraintWidget == null || !(constraintWidget instanceof d)) ? this.f6542i0 : ((d) constraintWidget).J1 + this.f6542i0;
    }

    public void p1(int i10, int i11, int i12, int i13, int i14, int i15) {
        v1(i10, i11, i12, i13);
        g1(i14);
        if (i15 == 0) {
            this.f6555p = true;
        } else {
            if (i15 == 1) {
                this.f6555p = false;
            } else if (i15 == 2) {
                this.f6555p = true;
            } else {
                this.f6555p = false;
            }
            this.f6557q = true;
            return;
        }
        this.f6557q = false;
    }

    public void q() {
        if (this.f6533e == null) {
            this.f6533e = new k(this);
        }
        if (this.f6535f == null) {
            this.f6535f = new m(this);
        }
    }

    public boolean q0() {
        return this.L;
    }

    public void q1(int i10, int i11) {
        if (!this.f6555p) {
            this.Q.A(i10);
            this.S.A(i11);
            this.f6540h0 = i10;
            this.f6532d0 = i11 - i10;
            this.f6555p = true;
        }
    }

    public ConstraintAnchor r(ConstraintAnchor.Type type) {
        switch (a.f6577a[type.ordinal()]) {
            case 1:
                return this.Q;
            case 2:
                return this.R;
            case 3:
                return this.S;
            case 4:
                return this.T;
            case 5:
                return this.U;
            case 6:
                return this.X;
            case 7:
                return this.V;
            case 8:
                return this.W;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public boolean r0(int i10) {
        if (i10 == 0) {
            return (this.Q.f6494f != null ? 1 : 0) + (this.S.f6494f != null ? 1 : 0) < 2;
        }
        return ((this.R.f6494f != null ? 1 : 0) + (this.T.f6494f != null ? 1 : 0)) + (this.U.f6494f != null ? 1 : 0) < 2;
    }

    public void r1(int i10) {
        this.Q.A(i10);
        this.f6540h0 = i10;
    }

    public ArrayList<ConstraintAnchor> s() {
        return this.Z;
    }

    public boolean s0() {
        int size = this.Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.Z.get(i10).n()) {
                return true;
            }
        }
        return false;
    }

    public void s1(int i10) {
        this.R.A(i10);
        this.f6542i0 = i10;
    }

    public int t() {
        return this.f6552n0;
    }

    public boolean t0() {
        return (this.f6547l == -1 && this.f6549m == -1) ? false : true;
    }

    public void t1(int i10, int i11) {
        if (!this.f6557q) {
            this.R.A(i10);
            this.T.A(i11);
            this.f6542i0 = i10;
            this.f6534e0 = i11 - i10;
            if (this.L) {
                this.U.A(i10 + this.f6552n0);
            }
            this.f6557q = true;
        }
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (this.f6572x0 != null) {
            str = "type: " + this.f6572x0 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        } else {
            str = str2;
        }
        sb2.append(str);
        if (this.f6570w0 != null) {
            str2 = "id: " + this.f6570w0 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        sb2.append(str2);
        sb2.append("(");
        sb2.append(this.f6540h0);
        sb2.append(", ");
        sb2.append(this.f6542i0);
        sb2.append(") - (");
        sb2.append(this.f6532d0);
        sb2.append(" x ");
        sb2.append(this.f6534e0);
        sb2.append(")");
        return sb2.toString();
    }

    public float u(int i10) {
        if (i10 == 0) {
            return this.f6558q0;
        }
        if (i10 == 1) {
            return this.f6560r0;
        }
        return -1.0f;
    }

    public boolean u0(int i10, int i11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i10 == 0) {
            ConstraintAnchor constraintAnchor3 = this.Q.f6494f;
            if (constraintAnchor3 != null && constraintAnchor3.o() && (constraintAnchor2 = this.S.f6494f) != null && constraintAnchor2.o()) {
                return (this.S.f6494f.f() - this.S.g()) - (this.Q.f6494f.f() + this.Q.g()) >= i11;
            }
        } else {
            ConstraintAnchor constraintAnchor4 = this.R.f6494f;
            if (constraintAnchor4 != null && constraintAnchor4.o() && (constraintAnchor = this.T.f6494f) != null && constraintAnchor.o()) {
                return (this.T.f6494f.f() - this.T.g()) - (this.R.f6494f.f() + this.R.g()) >= i11;
            }
        }
        return false;
    }

    public void u1(int i10, int i11, int i12) {
        if (i12 == 0) {
            C1(i10, i11);
        } else if (i12 == 1) {
            X1(i10, i11);
        }
    }

    public int v() {
        return p0() + this.f6534e0;
    }

    public void v0(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i10, int i11) {
        r(type).b(constraintWidget.r(type2), i10, i11, true);
    }

    public void v1(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.f6540h0 = i10;
        this.f6542i0 = i11;
        if (this.f6566u0 == 8) {
            this.f6532d0 = 0;
            this.f6534e0 = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f6528b0;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i16 < (i15 = this.f6532d0)) {
            i16 = i15;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i17 < (i14 = this.f6534e0)) {
            i17 = i14;
        }
        this.f6532d0 = i16;
        this.f6534e0 = i17;
        int i18 = this.f6556p0;
        if (i17 < i18) {
            this.f6534e0 = i18;
        }
        int i19 = this.f6554o0;
        if (i16 < i19) {
            this.f6532d0 = i19;
        }
        int i20 = this.A;
        if (i20 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f6532d0 = Math.min(this.f6532d0, i20);
        }
        int i21 = this.D;
        if (i21 > 0 && this.f6528b0[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f6534e0 = Math.min(this.f6534e0, i21);
        }
        int i22 = this.f6532d0;
        if (i16 != i22) {
            this.f6547l = i22;
        }
        int i23 = this.f6534e0;
        if (i17 != i23) {
            this.f6549m = i23;
        }
    }

    public Object w() {
        return this.f6562s0;
    }

    public boolean w0() {
        return this.f6568v0;
    }

    public void w1(ConstraintAnchor.Type type, int i10) {
        ConstraintAnchor constraintAnchor;
        int i11 = a.f6577a[type.ordinal()];
        if (i11 == 1) {
            constraintAnchor = this.Q;
        } else if (i11 == 2) {
            constraintAnchor = this.R;
        } else if (i11 == 3) {
            constraintAnchor = this.S;
        } else if (i11 == 4) {
            constraintAnchor = this.T;
        } else if (i11 == 5) {
            constraintAnchor = this.U;
        } else {
            return;
        }
        constraintAnchor.f6496h = i10;
    }

    public int x() {
        return this.f6564t0;
    }

    public void x1(boolean z10) {
        this.L = z10;
    }

    public String y() {
        return this.f6570w0;
    }

    public boolean y0() {
        return this.G;
    }

    public void y1(int i10) {
        this.f6534e0 = i10;
        int i11 = this.f6556p0;
        if (i10 < i11) {
            this.f6534e0 = i11;
        }
    }

    public DimensionBehaviour z(int i10) {
        if (i10 == 0) {
            return H();
        }
        if (i10 == 1) {
            return j0();
        }
        return null;
    }

    public boolean z0() {
        return this.f6559r;
    }

    public void z1(boolean z10) {
        this.G = z10;
    }
}
