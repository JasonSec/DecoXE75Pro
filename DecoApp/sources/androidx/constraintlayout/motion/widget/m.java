package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.e;
import com.alibaba.android.arouter.utils.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

public class m extends f {
    static final String Y = "KeyTrigger";
    private static final String Z = "KeyTrigger";

    /* renamed from: a0  reason: collision with root package name */
    public static final String f7135a0 = "viewTransitionOnCross";

    /* renamed from: b0  reason: collision with root package name */
    public static final String f7136b0 = "viewTransitionOnPositiveCross";

    /* renamed from: c0  reason: collision with root package name */
    public static final String f7137c0 = "viewTransitionOnNegativeCross";

    /* renamed from: d0  reason: collision with root package name */
    public static final String f7138d0 = "postLayout";

    /* renamed from: e0  reason: collision with root package name */
    public static final String f7139e0 = "triggerSlack";

    /* renamed from: f0  reason: collision with root package name */
    public static final String f7140f0 = "triggerCollisionView";

    /* renamed from: g0  reason: collision with root package name */
    public static final String f7141g0 = "triggerCollisionId";

    /* renamed from: h0  reason: collision with root package name */
    public static final String f7142h0 = "triggerID";

    /* renamed from: i0  reason: collision with root package name */
    public static final String f7143i0 = "positiveCross";

    /* renamed from: j0  reason: collision with root package name */
    public static final String f7144j0 = "negativeCross";

    /* renamed from: k0  reason: collision with root package name */
    public static final String f7145k0 = "triggerReceiver";

    /* renamed from: l0  reason: collision with root package name */
    public static final String f7146l0 = "CROSS";

    /* renamed from: m0  reason: collision with root package name */
    public static final int f7147m0 = 5;
    private int D = -1;
    /* access modifiers changed from: private */
    public String E = null;
    /* access modifiers changed from: private */
    public int F;
    /* access modifiers changed from: private */
    public String G;
    /* access modifiers changed from: private */
    public String H;
    /* access modifiers changed from: private */
    public int I;
    /* access modifiers changed from: private */
    public int J;
    private View K;
    float L;
    private boolean M;
    private boolean N;
    private boolean O;
    /* access modifiers changed from: private */
    public float P;
    private float Q;
    /* access modifiers changed from: private */
    public boolean R;
    int S;
    int T;
    int U;
    RectF V;
    RectF W;
    HashMap<String, Method> X;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f7148a = 1;

        /* renamed from: b  reason: collision with root package name */
        private static final int f7149b = 2;

        /* renamed from: c  reason: collision with root package name */
        private static final int f7150c = 4;

        /* renamed from: d  reason: collision with root package name */
        private static final int f7151d = 5;

        /* renamed from: e  reason: collision with root package name */
        private static final int f7152e = 6;

        /* renamed from: f  reason: collision with root package name */
        private static final int f7153f = 7;

        /* renamed from: g  reason: collision with root package name */
        private static final int f7154g = 8;

        /* renamed from: h  reason: collision with root package name */
        private static final int f7155h = 9;

        /* renamed from: i  reason: collision with root package name */
        private static final int f7156i = 10;

        /* renamed from: j  reason: collision with root package name */
        private static final int f7157j = 11;

        /* renamed from: k  reason: collision with root package name */
        private static final int f7158k = 12;

        /* renamed from: l  reason: collision with root package name */
        private static final int f7159l = 13;

        /* renamed from: m  reason: collision with root package name */
        private static final int f7160m = 14;

        /* renamed from: n  reason: collision with root package name */
        private static SparseIntArray f7161n;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7161n = sparseIntArray;
            sparseIntArray.append(e.m.KeyTrigger_framePosition, 8);
            f7161n.append(e.m.KeyTrigger_onCross, 4);
            f7161n.append(e.m.KeyTrigger_onNegativeCross, 1);
            f7161n.append(e.m.KeyTrigger_onPositiveCross, 2);
            f7161n.append(e.m.KeyTrigger_motionTarget, 7);
            f7161n.append(e.m.KeyTrigger_triggerId, 6);
            f7161n.append(e.m.KeyTrigger_triggerSlack, 5);
            f7161n.append(e.m.KeyTrigger_motion_triggerOnCollision, 9);
            f7161n.append(e.m.KeyTrigger_motion_postLayoutCollision, 10);
            f7161n.append(e.m.KeyTrigger_triggerReceiver, 11);
            f7161n.append(e.m.KeyTrigger_viewTransitionOnCross, 12);
            f7161n.append(e.m.KeyTrigger_viewTransitionOnNegativeCross, 13);
            f7161n.append(e.m.KeyTrigger_viewTransitionOnPositiveCross, 14);
        }

        private a() {
        }

        public static void a(m mVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f7161n.get(index)) {
                    case 1:
                        String unused = mVar.G = typedArray.getString(index);
                        break;
                    case 2:
                        String unused2 = mVar.H = typedArray.getString(index);
                        break;
                    case 4:
                        String unused3 = mVar.E = typedArray.getString(index);
                        break;
                    case 5:
                        mVar.L = typedArray.getFloat(index, mVar.L);
                        break;
                    case 6:
                        int unused4 = mVar.I = typedArray.getResourceId(index, mVar.I);
                        break;
                    case 7:
                        if (!MotionLayout.f6887be) {
                            if (typedArray.peekValue(index).type != 3) {
                                mVar.f7028b = typedArray.getResourceId(index, mVar.f7028b);
                                break;
                            }
                        } else {
                            int resourceId = typedArray.getResourceId(index, mVar.f7028b);
                            mVar.f7028b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                        }
                        mVar.f7029c = typedArray.getString(index);
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, mVar.f7027a);
                        mVar.f7027a = integer;
                        float unused5 = mVar.P = (((float) integer) + 0.5f) / 100.0f;
                        break;
                    case 9:
                        int unused6 = mVar.J = typedArray.getResourceId(index, mVar.J);
                        break;
                    case 10:
                        boolean unused7 = mVar.R = typedArray.getBoolean(index, mVar.R);
                        break;
                    case 11:
                        int unused8 = mVar.F = typedArray.getResourceId(index, mVar.F);
                        break;
                    case 12:
                        mVar.U = typedArray.getResourceId(index, mVar.U);
                        break;
                    case 13:
                        mVar.S = typedArray.getResourceId(index, mVar.S);
                        break;
                    case 14:
                        mVar.T = typedArray.getResourceId(index, mVar.T);
                        break;
                    default:
                        Log.e(v.i.f6283a, "unused attribute 0x" + Integer.toHexString(index) + "   " + f7161n.get(index));
                        break;
                }
            }
        }
    }

    public m() {
        int i10 = f.f7006f;
        this.F = i10;
        this.G = null;
        this.H = null;
        this.I = i10;
        this.J = i10;
        this.K = null;
        this.L = 0.1f;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = Float.NaN;
        this.R = false;
        this.S = i10;
        this.T = i10;
        this.U = i10;
        this.V = new RectF();
        this.W = new RectF();
        this.X = new HashMap<>();
        this.f7030d = 5;
        this.f7031e = new HashMap<>();
    }

    private void B(String str, View view) {
        Method method;
        if (str != null) {
            if (str.startsWith(b.f17338h)) {
                C(str, view);
                return;
            }
            if (this.X.containsKey(str)) {
                method = this.X.get(str);
                if (method == null) {
                    return;
                }
            } else {
                method = null;
            }
            if (method == null) {
                try {
                    method = view.getClass().getMethod(str, new Class[0]);
                    this.X.put(str, method);
                } catch (NoSuchMethodException unused) {
                    this.X.put(str, (Object) null);
                    Log.e(v.i.f6283a, "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + c.k(view));
                    return;
                }
            }
            try {
                method.invoke(view, new Object[0]);
            } catch (Exception unused2) {
                Log.e(v.i.f6283a, "Exception in call \"" + this.E + "\"on class " + view.getClass().getSimpleName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + c.k(view));
            }
        }
    }

    private void C(String str, View view) {
        ConstraintAttribute constraintAttribute;
        boolean z10 = str.length() == 1;
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String next : this.f7031e.keySet()) {
            String lowerCase = next.toLowerCase(Locale.ROOT);
            if ((z10 || lowerCase.matches(str)) && (constraintAttribute = this.f7031e.get(next)) != null) {
                constraintAttribute.a(view);
            }
        }
    }

    private void E(RectF rectF, View view, boolean z10) {
        rectF.top = (float) view.getTop();
        rectF.bottom = (float) view.getBottom();
        rectF.left = (float) view.getLeft();
        rectF.right = (float) view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void A(float r10, android.view.View r11) {
        /*
            r9 = this;
            int r0 = r9.J
            int r1 = androidx.constraintlayout.motion.widget.f.f7006f
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L_0x0062
            android.view.View r0 = r9.K
            if (r0 != 0) goto L_0x001a
            android.view.ViewParent r0 = r11.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r1 = r9.J
            android.view.View r0 = r0.findViewById(r1)
            r9.K = r0
        L_0x001a:
            android.graphics.RectF r0 = r9.V
            android.view.View r1 = r9.K
            boolean r4 = r9.R
            r9.E(r0, r1, r4)
            android.graphics.RectF r0 = r9.W
            boolean r1 = r9.R
            r9.E(r0, r11, r1)
            android.graphics.RectF r0 = r9.V
            android.graphics.RectF r1 = r9.W
            boolean r0 = r0.intersect(r1)
            if (r0 == 0) goto L_0x004c
            boolean r0 = r9.M
            if (r0 == 0) goto L_0x003c
            r9.M = r3
            r0 = r2
            goto L_0x003d
        L_0x003c:
            r0 = r3
        L_0x003d:
            boolean r1 = r9.O
            if (r1 == 0) goto L_0x0045
            r9.O = r3
            r1 = r2
            goto L_0x0046
        L_0x0045:
            r1 = r3
        L_0x0046:
            r9.N = r2
            r4 = r1
            r1 = r3
            goto L_0x00e0
        L_0x004c:
            boolean r0 = r9.M
            if (r0 != 0) goto L_0x0054
            r9.M = r2
            r0 = r2
            goto L_0x0055
        L_0x0054:
            r0 = r3
        L_0x0055:
            boolean r1 = r9.N
            if (r1 == 0) goto L_0x005d
            r9.N = r3
            r1 = r2
            goto L_0x005e
        L_0x005d:
            r1 = r3
        L_0x005e:
            r9.O = r2
            goto L_0x00df
        L_0x0062:
            boolean r0 = r9.M
            r1 = 0
            if (r0 == 0) goto L_0x0077
            float r0 = r9.P
            float r4 = r10 - r0
            float r5 = r9.Q
            float r5 = r5 - r0
            float r4 = r4 * r5
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0087
            r9.M = r3
            r0 = r2
            goto L_0x0088
        L_0x0077:
            float r0 = r9.P
            float r0 = r10 - r0
            float r0 = java.lang.Math.abs(r0)
            float r4 = r9.L
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0087
            r9.M = r2
        L_0x0087:
            r0 = r3
        L_0x0088:
            boolean r4 = r9.N
            if (r4 == 0) goto L_0x00a0
            float r4 = r9.P
            float r5 = r10 - r4
            float r6 = r9.Q
            float r6 = r6 - r4
            float r6 = r6 * r5
            int r4 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r4 >= 0) goto L_0x00b0
            int r4 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r4 >= 0) goto L_0x00b0
            r9.N = r3
            r4 = r2
            goto L_0x00b1
        L_0x00a0:
            float r4 = r9.P
            float r4 = r10 - r4
            float r4 = java.lang.Math.abs(r4)
            float r5 = r9.L
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x00b0
            r9.N = r2
        L_0x00b0:
            r4 = r3
        L_0x00b1:
            boolean r5 = r9.O
            if (r5 == 0) goto L_0x00ce
            float r5 = r9.P
            float r6 = r10 - r5
            float r7 = r9.Q
            float r7 = r7 - r5
            float r7 = r7 * r6
            int r5 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r5 >= 0) goto L_0x00c9
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x00c9
            r9.O = r3
            r1 = r2
            goto L_0x00ca
        L_0x00c9:
            r1 = r3
        L_0x00ca:
            r8 = r4
            r4 = r1
            r1 = r8
            goto L_0x00e0
        L_0x00ce:
            float r1 = r9.P
            float r1 = r10 - r1
            float r1 = java.lang.Math.abs(r1)
            float r5 = r9.L
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x00de
            r9.O = r2
        L_0x00de:
            r1 = r4
        L_0x00df:
            r4 = r3
        L_0x00e0:
            r9.Q = r10
            if (r1 != 0) goto L_0x00e8
            if (r0 != 0) goto L_0x00e8
            if (r4 == 0) goto L_0x00f3
        L_0x00e8:
            android.view.ViewParent r5 = r11.getParent()
            androidx.constraintlayout.motion.widget.MotionLayout r5 = (androidx.constraintlayout.motion.widget.MotionLayout) r5
            int r6 = r9.I
            r5.z0(r6, r4, r10)
        L_0x00f3:
            int r10 = r9.F
            int r5 = androidx.constraintlayout.motion.widget.f.f7006f
            if (r10 != r5) goto L_0x00fb
            r10 = r11
            goto L_0x0107
        L_0x00fb:
            android.view.ViewParent r10 = r11.getParent()
            androidx.constraintlayout.motion.widget.MotionLayout r10 = (androidx.constraintlayout.motion.widget.MotionLayout) r10
            int r5 = r9.F
            android.view.View r10 = r10.findViewById(r5)
        L_0x0107:
            if (r1 == 0) goto L_0x0125
            java.lang.String r1 = r9.G
            if (r1 == 0) goto L_0x0110
            r9.B(r1, r10)
        L_0x0110:
            int r1 = r9.S
            int r5 = androidx.constraintlayout.motion.widget.f.f7006f
            if (r1 == r5) goto L_0x0125
            android.view.ViewParent r1 = r11.getParent()
            androidx.constraintlayout.motion.widget.MotionLayout r1 = (androidx.constraintlayout.motion.widget.MotionLayout) r1
            int r5 = r9.S
            android.view.View[] r6 = new android.view.View[r2]
            r6[r3] = r10
            r1.l1(r5, r6)
        L_0x0125:
            if (r4 == 0) goto L_0x0143
            java.lang.String r1 = r9.H
            if (r1 == 0) goto L_0x012e
            r9.B(r1, r10)
        L_0x012e:
            int r1 = r9.T
            int r4 = androidx.constraintlayout.motion.widget.f.f7006f
            if (r1 == r4) goto L_0x0143
            android.view.ViewParent r1 = r11.getParent()
            androidx.constraintlayout.motion.widget.MotionLayout r1 = (androidx.constraintlayout.motion.widget.MotionLayout) r1
            int r4 = r9.T
            android.view.View[] r5 = new android.view.View[r2]
            r5[r3] = r10
            r1.l1(r4, r5)
        L_0x0143:
            if (r0 == 0) goto L_0x0161
            java.lang.String r0 = r9.E
            if (r0 == 0) goto L_0x014c
            r9.B(r0, r10)
        L_0x014c:
            int r0 = r9.U
            int r1 = androidx.constraintlayout.motion.widget.f.f7006f
            if (r0 == r1) goto L_0x0161
            android.view.ViewParent r11 = r11.getParent()
            androidx.constraintlayout.motion.widget.MotionLayout r11 = (androidx.constraintlayout.motion.widget.MotionLayout) r11
            int r0 = r9.U
            android.view.View[] r1 = new android.view.View[r2]
            r1[r3] = r10
            r11.l1(r0, r1)
        L_0x0161:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.m.A(float, android.view.View):void");
    }

    /* access modifiers changed from: package-private */
    public int D() {
        return this.D;
    }

    public void a(HashMap<String, d> hashMap) {
    }

    /* renamed from: b */
    public f clone() {
        return new m().c(this);
    }

    public f c(f fVar) {
        super.c(fVar);
        m mVar = (m) fVar;
        this.D = mVar.D;
        this.E = mVar.E;
        this.F = mVar.F;
        this.G = mVar.G;
        this.H = mVar.H;
        this.I = mVar.I;
        this.J = mVar.J;
        this.K = mVar.K;
        this.L = mVar.L;
        this.M = mVar.M;
        this.N = mVar.N;
        this.O = mVar.O;
        this.P = mVar.P;
        this.Q = mVar.Q;
        this.R = mVar.R;
        this.V = mVar.V;
        this.W = mVar.W;
        this.X = mVar.X;
        return this;
    }

    public void d(HashSet<String> hashSet) {
    }

    public void f(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, e.m.KeyTrigger), context);
    }

    public void j(String str, Object obj) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1594793529:
                if (str.equals("positiveCross")) {
                    c10 = 0;
                    break;
                }
                break;
            case -966421266:
                if (str.equals("viewTransitionOnPositiveCross")) {
                    c10 = 1;
                    break;
                }
                break;
            case -786670827:
                if (str.equals("triggerCollisionId")) {
                    c10 = 2;
                    break;
                }
                break;
            case -648752941:
                if (str.equals("triggerID")) {
                    c10 = 3;
                    break;
                }
                break;
            case -638126837:
                if (str.equals("negativeCross")) {
                    c10 = 4;
                    break;
                }
                break;
            case -76025313:
                if (str.equals("triggerCollisionView")) {
                    c10 = 5;
                    break;
                }
                break;
            case -9754574:
                if (str.equals("viewTransitionOnNegativeCross")) {
                    c10 = 6;
                    break;
                }
                break;
            case 64397344:
                if (str.equals("CROSS")) {
                    c10 = 7;
                    break;
                }
                break;
            case 364489912:
                if (str.equals("triggerSlack")) {
                    c10 = 8;
                    break;
                }
                break;
            case 1301930599:
                if (str.equals("viewTransitionOnCross")) {
                    c10 = 9;
                    break;
                }
                break;
            case 1401391082:
                if (str.equals("postLayout")) {
                    c10 = 10;
                    break;
                }
                break;
            case 1535404999:
                if (str.equals("triggerReceiver")) {
                    c10 = 11;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.H = obj.toString();
                return;
            case 1:
                this.T = n(obj);
                return;
            case 2:
                this.J = n(obj);
                return;
            case 3:
                this.I = n(obj);
                return;
            case 4:
                this.G = obj.toString();
                return;
            case 5:
                this.K = (View) obj;
                return;
            case 6:
                this.S = n(obj);
                return;
            case 7:
                this.E = obj.toString();
                return;
            case 8:
                this.L = m(obj);
                return;
            case 9:
                this.U = n(obj);
                return;
            case 10:
                this.R = l(obj);
                return;
            case 11:
                this.F = n(obj);
                return;
            default:
                return;
        }
    }
}
