package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.helpers.e;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

public class ConstraintReference implements c {
    float A = Float.NaN;
    float B = Float.NaN;
    float C = Float.NaN;
    float D = Float.NaN;
    float E = Float.NaN;
    float F = Float.NaN;
    float G = Float.NaN;
    float H = Float.NaN;
    float I = Float.NaN;
    int J = 0;
    protected Object K = null;
    protected Object L = null;
    protected Object M = null;
    protected Object N = null;
    protected Object O = null;
    protected Object P = null;
    protected Object Q = null;
    protected Object R = null;
    protected Object S = null;
    protected Object T = null;
    protected Object U = null;
    protected Object V = null;
    Object W = null;
    Object X = null;
    Object Y = null;
    Object Z = null;

    /* renamed from: a  reason: collision with root package name */
    private Object f6346a;

    /* renamed from: a0  reason: collision with root package name */
    private float f6347a0;

    /* renamed from: b  reason: collision with root package name */
    final State f6348b;

    /* renamed from: b0  reason: collision with root package name */
    private float f6349b0;

    /* renamed from: c  reason: collision with root package name */
    String f6350c = null;

    /* renamed from: c0  reason: collision with root package name */
    State.Constraint f6351c0 = null;

    /* renamed from: d  reason: collision with root package name */
    e f6352d = null;

    /* renamed from: d0  reason: collision with root package name */
    Dimension f6353d0;

    /* renamed from: e  reason: collision with root package name */
    int f6354e = 0;

    /* renamed from: e0  reason: collision with root package name */
    Dimension f6355e0;

    /* renamed from: f  reason: collision with root package name */
    int f6356f = 0;

    /* renamed from: f0  reason: collision with root package name */
    private Object f6357f0;

    /* renamed from: g  reason: collision with root package name */
    float f6358g = -1.0f;

    /* renamed from: g0  reason: collision with root package name */
    private ConstraintWidget f6359g0;

    /* renamed from: h  reason: collision with root package name */
    float f6360h = -1.0f;

    /* renamed from: h0  reason: collision with root package name */
    private HashMap<String, Integer> f6361h0;

    /* renamed from: i  reason: collision with root package name */
    float f6362i = 0.5f;

    /* renamed from: i0  reason: collision with root package name */
    private HashMap<String, Float> f6363i0;

    /* renamed from: j  reason: collision with root package name */
    float f6364j = 0.5f;

    /* renamed from: k  reason: collision with root package name */
    protected int f6365k = 0;

    /* renamed from: l  reason: collision with root package name */
    protected int f6366l = 0;

    /* renamed from: m  reason: collision with root package name */
    protected int f6367m = 0;

    /* renamed from: n  reason: collision with root package name */
    protected int f6368n = 0;

    /* renamed from: o  reason: collision with root package name */
    protected int f6369o = 0;

    /* renamed from: p  reason: collision with root package name */
    protected int f6370p = 0;

    /* renamed from: q  reason: collision with root package name */
    protected int f6371q = 0;

    /* renamed from: r  reason: collision with root package name */
    protected int f6372r = 0;

    /* renamed from: s  reason: collision with root package name */
    protected int f6373s = 0;

    /* renamed from: t  reason: collision with root package name */
    protected int f6374t = 0;

    /* renamed from: u  reason: collision with root package name */
    protected int f6375u = 0;

    /* renamed from: v  reason: collision with root package name */
    protected int f6376v = 0;

    /* renamed from: w  reason: collision with root package name */
    int f6377w = 0;

    /* renamed from: x  reason: collision with root package name */
    int f6378x = 0;

    /* renamed from: y  reason: collision with root package name */
    float f6379y = Float.NaN;

    /* renamed from: z  reason: collision with root package name */
    float f6380z = Float.NaN;

    static class IncorrectConstraintException extends Exception {
        private final ArrayList<String> mErrors;

        public IncorrectConstraintException(ArrayList<String> arrayList) {
            this.mErrors = arrayList;
        }

        public ArrayList<String> a() {
            return this.mErrors;
        }

        public String toString() {
            return "IncorrectConstraintException: " + this.mErrors.toString();
        }
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6381a;

        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|(3:35|36|38)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(38:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|38) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.constraintlayout.core.state.State$Constraint[] r0 = androidx.constraintlayout.core.state.State.Constraint.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6381a = r0
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.LEFT_TO_LEFT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.LEFT_TO_RIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.RIGHT_TO_LEFT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.RIGHT_TO_RIGHT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.START_TO_START     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.START_TO_END     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.END_TO_START     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.END_TO_END     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.TOP_TO_TOP     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.TOP_TO_BOTTOM     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.BOTTOM_TO_TOP     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.BOTTOM_TO_BOTTOM     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.BASELINE_TO_BOTTOM     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.BASELINE_TO_TOP     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.BASELINE_TO_BASELINE     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.CIRCULAR_CONSTRAINT     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.CENTER_HORIZONTALLY     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f6381a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                androidx.constraintlayout.core.state.State$Constraint r1 = androidx.constraintlayout.core.state.State.Constraint.CENTER_VERTICALLY     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.ConstraintReference.a.<clinit>():void");
        }
    }

    public interface b {
        ConstraintReference a(State state);
    }

    public ConstraintReference(State state) {
        Object obj = Dimension.f6383j;
        this.f6353d0 = Dimension.b(obj);
        this.f6355e0 = Dimension.b(obj);
        this.f6361h0 = new HashMap<>();
        this.f6363i0 = new HashMap<>();
        this.f6348b = state;
    }

    private Object C(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof ConstraintReference) ? this.f6348b.r(obj) : obj;
    }

    private ConstraintWidget P(Object obj) {
        if (obj instanceof c) {
            return ((c) obj).a();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003c, code lost:
        r0.v0(r1, r2, r3, r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0050, code lost:
        r8 = r2.r(r8);
        r0 = r6.f6370p;
        r1 = r6.f6376v;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0069, code lost:
        r8 = r2.r(r8);
        r0 = r6.f6369o;
        r1 = r6.f6375u;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0081, code lost:
        r8 = r2.r(r8);
        r0 = r6.f6368n;
        r1 = r6.f6374t;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0099, code lost:
        r8 = r2.r(r8);
        r0 = r6.f6367m;
        r1 = r6.f6373s;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b1, code lost:
        r8 = r2.r(r8);
        r0 = r6.f6366l;
        r1 = r6.f6372r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00c9, code lost:
        r8 = r2.r(r8);
        r0 = r6.f6365k;
        r1 = r6.f6371q;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00d1, code lost:
        r7.b(r8, r0, r1, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0037, code lost:
        r4 = r6.f6377w;
        r5 = r6.f6378x;
        r0 = r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i(androidx.constraintlayout.core.widgets.ConstraintWidget r7, java.lang.Object r8, androidx.constraintlayout.core.state.State.Constraint r9) {
        /*
            r6 = this;
            androidx.constraintlayout.core.widgets.ConstraintWidget r2 = r6.P(r8)
            if (r2 != 0) goto L_0x0007
            return
        L_0x0007:
            int[] r8 = androidx.constraintlayout.core.state.ConstraintReference.a.f6381a
            int r0 = r9.ordinal()
            r0 = r8[r0]
            int r9 = r9.ordinal()
            r8 = r8[r9]
            r9 = 0
            switch(r8) {
                case 1: goto L_0x00c3;
                case 2: goto L_0x00ba;
                case 3: goto L_0x00a9;
                case 4: goto L_0x00a2;
                case 5: goto L_0x0093;
                case 6: goto L_0x008a;
                case 7: goto L_0x0079;
                case 8: goto L_0x0072;
                case 9: goto L_0x0063;
                case 10: goto L_0x005a;
                case 11: goto L_0x0048;
                case 12: goto L_0x0041;
                case 13: goto L_0x0033;
                case 14: goto L_0x002e;
                case 15: goto L_0x0025;
                case 16: goto L_0x001b;
                default: goto L_0x0019;
            }
        L_0x0019:
            goto L_0x00d4
        L_0x001b:
            float r8 = r6.f6347a0
            float r9 = r6.f6349b0
            int r9 = (int) r9
            r7.m(r2, r8, r9)
            goto L_0x00d4
        L_0x0025:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE
            int r4 = r6.f6377w
            int r5 = r6.f6378x
            r0 = r7
            r1 = r3
            goto L_0x003c
        L_0x002e:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            goto L_0x0037
        L_0x0033:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r1 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BASELINE
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r3 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
        L_0x0037:
            int r4 = r6.f6377w
            int r5 = r6.f6378x
            r0 = r7
        L_0x003c:
            r0.v0(r1, r2, r3, r4, r5)
            goto L_0x00d4
        L_0x0041:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
            goto L_0x0050
        L_0x0048:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
        L_0x0050:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r2.r(r8)
            int r0 = r6.f6370p
            int r1 = r6.f6376v
            goto L_0x00d1
        L_0x005a:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.BOTTOM
            goto L_0x0069
        L_0x0063:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.TOP
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
        L_0x0069:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r2.r(r8)
            int r0 = r6.f6369o
            int r1 = r6.f6375u
            goto L_0x00d1
        L_0x0072:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
            goto L_0x0081
        L_0x0079:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
        L_0x0081:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r2.r(r8)
            int r0 = r6.f6368n
            int r1 = r6.f6374t
            goto L_0x00d1
        L_0x008a:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            goto L_0x0099
        L_0x0093:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
        L_0x0099:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r2.r(r8)
            int r0 = r6.f6367m
            int r1 = r6.f6373s
            goto L_0x00d1
        L_0x00a2:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
            goto L_0x00b1
        L_0x00a9:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
        L_0x00b1:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r2.r(r8)
            int r0 = r6.f6366l
            int r1 = r6.f6372r
            goto L_0x00d1
        L_0x00ba:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.RIGHT
            goto L_0x00c9
        L_0x00c3:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r8 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.LEFT
            androidx.constraintlayout.core.widgets.ConstraintAnchor r7 = r7.r(r8)
        L_0x00c9:
            androidx.constraintlayout.core.widgets.ConstraintAnchor r8 = r2.r(r8)
            int r0 = r6.f6365k
            int r1 = r6.f6371q
        L_0x00d1:
            r7.b(r8, r0, r1, r9)
        L_0x00d4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.ConstraintReference.i(androidx.constraintlayout.core.widgets.ConstraintWidget, java.lang.Object, androidx.constraintlayout.core.state.State$Constraint):void");
    }

    private void y() {
        this.K = C(this.K);
        this.L = C(this.L);
        this.M = C(this.M);
        this.N = C(this.N);
        this.O = C(this.O);
        this.P = C(this.P);
        this.Q = C(this.Q);
        this.R = C(this.R);
        this.S = C(this.S);
        this.T = C(this.T);
        this.U = C(this.U);
        this.V = C(this.V);
        this.W = C(this.W);
        this.X = C(this.X);
        this.Y = C(this.Y);
    }

    public ConstraintReference A(Object obj) {
        this.f6351c0 = State.Constraint.END_TO_END;
        this.R = obj;
        return this;
    }

    public ConstraintReference A0(Object obj) {
        this.f6351c0 = State.Constraint.START_TO_END;
        this.P = obj;
        return this;
    }

    public ConstraintReference B(Object obj) {
        this.f6351c0 = State.Constraint.END_TO_START;
        this.Q = obj;
        return this;
    }

    public ConstraintReference B0(Object obj) {
        this.f6351c0 = State.Constraint.START_TO_START;
        this.O = obj;
        return this;
    }

    public ConstraintReference C0() {
        this.f6351c0 = this.S != null ? State.Constraint.TOP_TO_TOP : State.Constraint.TOP_TO_BOTTOM;
        return this;
    }

    public float D() {
        return this.G;
    }

    public ConstraintReference D0(Object obj) {
        this.f6351c0 = State.Constraint.TOP_TO_BOTTOM;
        this.T = obj;
        return this;
    }

    public Dimension E() {
        return this.f6355e0;
    }

    public ConstraintReference E0(Object obj) {
        this.f6351c0 = State.Constraint.TOP_TO_TOP;
        this.S = obj;
        return this;
    }

    public int F() {
        return this.f6354e;
    }

    public ConstraintReference F0(float f10) {
        this.D = f10;
        return this;
    }

    public float G() {
        return this.f6358g;
    }

    public ConstraintReference G0(float f10) {
        this.E = f10;
        return this;
    }

    public float H() {
        return this.f6379y;
    }

    public ConstraintReference H0(float f10) {
        this.F = f10;
        return this;
    }

    public float I() {
        return this.f6380z;
    }

    public void I0() throws IncorrectConstraintException {
        ArrayList arrayList = new ArrayList();
        if (!(this.K == null || this.L == null)) {
            arrayList.add("LeftToLeft and LeftToRight both defined");
        }
        if (!(this.M == null || this.N == null)) {
            arrayList.add("RightToLeft and RightToRight both defined");
        }
        if (!(this.O == null || this.P == null)) {
            arrayList.add("StartToStart and StartToEnd both defined");
        }
        if (!(this.Q == null || this.R == null)) {
            arrayList.add("EndToStart and EndToEnd both defined");
        }
        if (!((this.K == null && this.L == null && this.M == null && this.N == null) || (this.O == null && this.P == null && this.Q == null && this.R == null))) {
            arrayList.add("Both left/right and start/end constraints defined");
        }
        if (arrayList.size() > 0) {
            throw new IncorrectConstraintException(arrayList);
        }
    }

    public float J() {
        return this.A;
    }

    public ConstraintReference J0(float f10) {
        this.f6364j = f10;
        return this;
    }

    public float K() {
        return this.B;
    }

    public ConstraintReference K0(int i10) {
        this.J = i10;
        return this;
    }

    public float L() {
        return this.C;
    }

    public ConstraintReference L0(Dimension dimension) {
        return y0(dimension);
    }

    public float M() {
        return this.H;
    }

    public float N() {
        return this.I;
    }

    public String O() {
        return this.f6350c;
    }

    public float Q() {
        return this.D;
    }

    public float R() {
        return this.E;
    }

    public float S() {
        return this.F;
    }

    public int T(int i10) {
        return this.f6356f;
    }

    public float U() {
        return this.f6360h;
    }

    public Object V() {
        return this.f6357f0;
    }

    public Dimension W() {
        return this.f6353d0;
    }

    public ConstraintReference X(Dimension dimension) {
        return r0(dimension);
    }

    public ConstraintReference Y(float f10) {
        this.f6362i = f10;
        return this;
    }

    public ConstraintReference Z() {
        this.f6351c0 = this.K != null ? State.Constraint.LEFT_TO_LEFT : State.Constraint.LEFT_TO_RIGHT;
        return this;
    }

    public ConstraintWidget a() {
        if (this.f6359g0 == null) {
            ConstraintWidget x10 = x();
            this.f6359g0 = x10;
            x10.h1(this.f6357f0);
        }
        return this.f6359g0;
    }

    public ConstraintReference a0(Object obj) {
        this.f6351c0 = State.Constraint.LEFT_TO_LEFT;
        this.K = obj;
        return this;
    }

    public void b() {
        if (this.f6359g0 != null) {
            e eVar = this.f6352d;
            if (eVar != null) {
                eVar.b();
            }
            this.f6353d0.j(this.f6348b, this.f6359g0, 0);
            this.f6355e0.j(this.f6348b, this.f6359g0, 1);
            y();
            i(this.f6359g0, this.K, State.Constraint.LEFT_TO_LEFT);
            i(this.f6359g0, this.L, State.Constraint.LEFT_TO_RIGHT);
            i(this.f6359g0, this.M, State.Constraint.RIGHT_TO_LEFT);
            i(this.f6359g0, this.N, State.Constraint.RIGHT_TO_RIGHT);
            i(this.f6359g0, this.O, State.Constraint.START_TO_START);
            i(this.f6359g0, this.P, State.Constraint.START_TO_END);
            i(this.f6359g0, this.Q, State.Constraint.END_TO_START);
            i(this.f6359g0, this.R, State.Constraint.END_TO_END);
            i(this.f6359g0, this.S, State.Constraint.TOP_TO_TOP);
            i(this.f6359g0, this.T, State.Constraint.TOP_TO_BOTTOM);
            i(this.f6359g0, this.U, State.Constraint.BOTTOM_TO_TOP);
            i(this.f6359g0, this.V, State.Constraint.BOTTOM_TO_BOTTOM);
            i(this.f6359g0, this.W, State.Constraint.BASELINE_TO_BASELINE);
            i(this.f6359g0, this.X, State.Constraint.BASELINE_TO_TOP);
            i(this.f6359g0, this.Y, State.Constraint.BASELINE_TO_BOTTOM);
            i(this.f6359g0, this.Z, State.Constraint.CIRCULAR_CONSTRAINT);
            int i10 = this.f6354e;
            if (i10 != 0) {
                this.f6359g0.B1(i10);
            }
            int i11 = this.f6356f;
            if (i11 != 0) {
                this.f6359g0.W1(i11);
            }
            float f10 = this.f6358g;
            if (f10 != -1.0f) {
                this.f6359g0.F1(f10);
            }
            float f11 = this.f6360h;
            if (f11 != -1.0f) {
                this.f6359g0.a2(f11);
            }
            this.f6359g0.A1(this.f6362i);
            this.f6359g0.V1(this.f6364j);
            ConstraintWidget constraintWidget = this.f6359g0;
            o oVar = constraintWidget.f6551n;
            oVar.f6472f = this.f6379y;
            oVar.f6473g = this.f6380z;
            oVar.f6474h = this.A;
            oVar.f6475i = this.B;
            oVar.f6476j = this.C;
            oVar.f6477k = this.D;
            oVar.f6478l = this.E;
            oVar.f6479m = this.F;
            oVar.f6480n = this.H;
            oVar.f6481o = this.I;
            oVar.f6482p = this.G;
            int i12 = this.J;
            oVar.f6484r = i12;
            constraintWidget.b2(i12);
            HashMap<String, Integer> hashMap = this.f6361h0;
            if (hashMap != null) {
                for (String next : hashMap.keySet()) {
                    this.f6359g0.f6551n.w(next, v.b.f6160l, this.f6361h0.get(next).intValue());
                }
            }
            HashMap<String, Float> hashMap2 = this.f6363i0;
            if (hashMap2 != null) {
                for (String next2 : hashMap2.keySet()) {
                    this.f6359g0.f6551n.v(next2, v.b.f6159k, this.f6363i0.get(next2).floatValue());
                }
            }
        }
    }

    public ConstraintReference b0(Object obj) {
        this.f6351c0 = State.Constraint.LEFT_TO_RIGHT;
        this.L = obj;
        return this;
    }

    public void c(ConstraintWidget constraintWidget) {
        if (constraintWidget != null) {
            this.f6359g0 = constraintWidget;
            constraintWidget.h1(this.f6357f0);
        }
    }

    public ConstraintReference c0(int i10) {
        State.Constraint constraint = this.f6351c0;
        if (constraint != null) {
            switch (a.f6381a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.f6365k = i10;
                    break;
                case 3:
                case 4:
                    this.f6366l = i10;
                    break;
                case 5:
                case 6:
                    this.f6367m = i10;
                    break;
                case 7:
                case 8:
                    this.f6368n = i10;
                    break;
                case 9:
                case 10:
                    this.f6369o = i10;
                    break;
                case 11:
                case 12:
                    break;
                case 13:
                case 14:
                case 15:
                    this.f6377w = i10;
                    break;
                case 16:
                    this.f6349b0 = (float) i10;
                    break;
            }
        } else {
            this.f6365k = i10;
            this.f6366l = i10;
            this.f6367m = i10;
            this.f6368n = i10;
            this.f6369o = i10;
        }
        this.f6370p = i10;
        return this;
    }

    public void d(Object obj) {
        this.f6346a = obj;
    }

    public ConstraintReference d0(Object obj) {
        return c0(this.f6348b.f(obj));
    }

    public e e() {
        return this.f6352d;
    }

    public ConstraintReference e0(int i10) {
        State.Constraint constraint = this.f6351c0;
        if (constraint != null) {
            switch (a.f6381a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.f6371q = i10;
                    break;
                case 3:
                case 4:
                    this.f6372r = i10;
                    break;
                case 5:
                case 6:
                    this.f6373s = i10;
                    break;
                case 7:
                case 8:
                    this.f6374t = i10;
                    break;
                case 9:
                case 10:
                    this.f6375u = i10;
                    break;
                case 11:
                case 12:
                    break;
                case 13:
                case 14:
                case 15:
                    this.f6378x = i10;
                    break;
            }
        } else {
            this.f6371q = i10;
            this.f6372r = i10;
            this.f6373s = i10;
            this.f6374t = i10;
            this.f6375u = i10;
        }
        this.f6376v = i10;
        return this;
    }

    public void f(String str, int i10) {
        this.f6361h0.put(str, Integer.valueOf(i10));
    }

    public ConstraintReference f0(Object obj) {
        return e0(this.f6348b.f(obj));
    }

    public void g(String str, float f10) {
        if (this.f6363i0 == null) {
            this.f6363i0 = new HashMap<>();
        }
        this.f6363i0.put(str, Float.valueOf(f10));
    }

    public ConstraintReference g0(float f10) {
        this.f6379y = f10;
        return this;
    }

    public Object getKey() {
        return this.f6346a;
    }

    public ConstraintReference h(float f10) {
        this.G = f10;
        return this;
    }

    public ConstraintReference h0(float f10) {
        this.f6380z = f10;
        return this;
    }

    public ConstraintReference i0() {
        this.f6351c0 = this.M != null ? State.Constraint.RIGHT_TO_LEFT : State.Constraint.RIGHT_TO_RIGHT;
        return this;
    }

    public ConstraintReference j() {
        this.f6351c0 = State.Constraint.BASELINE_TO_BASELINE;
        return this;
    }

    public ConstraintReference j0(Object obj) {
        this.f6351c0 = State.Constraint.RIGHT_TO_LEFT;
        this.M = obj;
        return this;
    }

    public ConstraintReference k(Object obj) {
        this.f6351c0 = State.Constraint.BASELINE_TO_BASELINE;
        this.W = obj;
        return this;
    }

    public ConstraintReference k0(Object obj) {
        this.f6351c0 = State.Constraint.RIGHT_TO_RIGHT;
        this.N = obj;
        return this;
    }

    public ConstraintReference l(Object obj) {
        this.f6351c0 = State.Constraint.BASELINE_TO_BOTTOM;
        this.Y = obj;
        return this;
    }

    public ConstraintReference l0(float f10) {
        this.A = f10;
        return this;
    }

    public ConstraintReference m(Object obj) {
        this.f6351c0 = State.Constraint.BASELINE_TO_TOP;
        this.X = obj;
        return this;
    }

    public ConstraintReference m0(float f10) {
        this.B = f10;
        return this;
    }

    public ConstraintReference n(float f10) {
        State.Constraint constraint = this.f6351c0;
        if (constraint == null) {
            return this;
        }
        int i10 = a.f6381a[constraint.ordinal()];
        if (i10 != 17) {
            if (i10 != 18) {
                switch (i10) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        break;
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        break;
                }
            }
            this.f6364j = f10;
            return this;
        }
        this.f6362i = f10;
        return this;
    }

    public ConstraintReference n0(float f10) {
        this.C = f10;
        return this;
    }

    public ConstraintReference o() {
        this.f6351c0 = this.U != null ? State.Constraint.BOTTOM_TO_TOP : State.Constraint.BOTTOM_TO_BOTTOM;
        return this;
    }

    public ConstraintReference o0(float f10) {
        this.H = f10;
        return this;
    }

    public ConstraintReference p(Object obj) {
        this.f6351c0 = State.Constraint.BOTTOM_TO_BOTTOM;
        this.V = obj;
        return this;
    }

    public ConstraintReference p0(float f10) {
        this.I = f10;
        return this;
    }

    public ConstraintReference q(Object obj) {
        this.f6351c0 = State.Constraint.BOTTOM_TO_TOP;
        this.U = obj;
        return this;
    }

    public void q0(e eVar) {
        this.f6352d = eVar;
        if (eVar != null) {
            c(eVar.a());
        }
    }

    public ConstraintReference r(Object obj) {
        Object C2 = C(obj);
        this.O = C2;
        this.R = C2;
        this.f6351c0 = State.Constraint.CENTER_HORIZONTALLY;
        this.f6362i = 0.5f;
        return this;
    }

    public ConstraintReference r0(Dimension dimension) {
        this.f6355e0 = dimension;
        return this;
    }

    public ConstraintReference s(Object obj) {
        Object C2 = C(obj);
        this.S = C2;
        this.V = C2;
        this.f6351c0 = State.Constraint.CENTER_VERTICALLY;
        this.f6364j = 0.5f;
        return this;
    }

    public void s0(int i10) {
        this.f6354e = i10;
    }

    public ConstraintReference t(Object obj, float f10, float f11) {
        this.Z = C(obj);
        this.f6347a0 = f10;
        this.f6349b0 = f11;
        this.f6351c0 = State.Constraint.CIRCULAR_CONSTRAINT;
        return this;
    }

    public void t0(float f10) {
        this.f6358g = f10;
    }

    public ConstraintReference u() {
        State.Constraint constraint = this.f6351c0;
        if (constraint != null) {
            switch (a.f6381a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.K = null;
                    this.L = null;
                    this.f6365k = 0;
                    this.f6371q = 0;
                    break;
                case 3:
                case 4:
                    this.M = null;
                    this.N = null;
                    this.f6366l = 0;
                    this.f6372r = 0;
                    break;
                case 5:
                case 6:
                    this.O = null;
                    this.P = null;
                    this.f6367m = 0;
                    this.f6373s = 0;
                    break;
                case 7:
                case 8:
                    this.Q = null;
                    this.R = null;
                    this.f6368n = 0;
                    this.f6374t = 0;
                    break;
                case 9:
                case 10:
                    this.S = null;
                    this.T = null;
                    this.f6369o = 0;
                    this.f6375u = 0;
                    break;
                case 11:
                case 12:
                    this.U = null;
                    this.V = null;
                    this.f6370p = 0;
                    break;
                case 15:
                    this.W = null;
                    break;
                case 16:
                    this.Z = null;
                    break;
            }
        } else {
            this.K = null;
            this.L = null;
            this.f6365k = 0;
            this.M = null;
            this.N = null;
            this.f6366l = 0;
            this.O = null;
            this.P = null;
            this.f6367m = 0;
            this.Q = null;
            this.R = null;
            this.f6368n = 0;
            this.S = null;
            this.T = null;
            this.f6369o = 0;
            this.U = null;
            this.V = null;
            this.f6370p = 0;
            this.W = null;
            this.Z = null;
            this.f6362i = 0.5f;
            this.f6364j = 0.5f;
            this.f6371q = 0;
            this.f6372r = 0;
            this.f6373s = 0;
            this.f6374t = 0;
            this.f6375u = 0;
        }
        this.f6376v = 0;
        return this;
    }

    public void u0(String str) {
        this.f6350c = str;
    }

    public ConstraintReference v() {
        z0().u();
        z().u();
        Z().u();
        i0().u();
        return this;
    }

    public void v0(int i10) {
        this.f6356f = i10;
    }

    public ConstraintReference w() {
        C0().u();
        j().u();
        o().u();
        return this;
    }

    public void w0(float f10) {
        this.f6360h = f10;
    }

    public ConstraintWidget x() {
        return new ConstraintWidget(W().n(), E().n());
    }

    public void x0(Object obj) {
        this.f6357f0 = obj;
        ConstraintWidget constraintWidget = this.f6359g0;
        if (constraintWidget != null) {
            constraintWidget.h1(obj);
        }
    }

    public ConstraintReference y0(Dimension dimension) {
        this.f6353d0 = dimension;
        return this;
    }

    public ConstraintReference z() {
        this.f6351c0 = this.Q != null ? State.Constraint.END_TO_START : State.Constraint.END_TO_END;
        return this;
    }

    public ConstraintReference z0() {
        this.f6351c0 = this.O != null ? State.Constraint.START_TO_START : State.Constraint.START_TO_END;
        return this;
    }
}
