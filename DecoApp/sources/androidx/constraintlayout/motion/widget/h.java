package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.core.motion.utils.o;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.motion.utils.c;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.e;
import io.netty.util.internal.StringUtil;
import java.util.HashMap;
import java.util.HashSet;

public class h extends f {
    private static final String X = "KeyCycle";
    static final String Y = "KeyCycle";
    public static final String Z = "wavePeriod";

    /* renamed from: a0  reason: collision with root package name */
    public static final String f7051a0 = "waveOffset";

    /* renamed from: b0  reason: collision with root package name */
    public static final String f7052b0 = "wavePhase";

    /* renamed from: c0  reason: collision with root package name */
    public static final String f7053c0 = "waveShape";

    /* renamed from: d0  reason: collision with root package name */
    public static final int f7054d0 = 0;

    /* renamed from: e0  reason: collision with root package name */
    public static final int f7055e0 = 1;

    /* renamed from: f0  reason: collision with root package name */
    public static final int f7056f0 = 2;

    /* renamed from: g0  reason: collision with root package name */
    public static final int f7057g0 = 3;

    /* renamed from: h0  reason: collision with root package name */
    public static final int f7058h0 = 4;

    /* renamed from: i0  reason: collision with root package name */
    public static final int f7059i0 = 5;

    /* renamed from: j0  reason: collision with root package name */
    public static final int f7060j0 = 6;

    /* renamed from: k0  reason: collision with root package name */
    public static final int f7061k0 = 4;
    /* access modifiers changed from: private */
    public String D = null;
    /* access modifiers changed from: private */
    public int E = 0;
    /* access modifiers changed from: private */
    public int F = -1;
    /* access modifiers changed from: private */
    public String G = null;
    /* access modifiers changed from: private */
    public float H = Float.NaN;
    /* access modifiers changed from: private */
    public float I = 0.0f;
    /* access modifiers changed from: private */
    public float J = 0.0f;
    /* access modifiers changed from: private */
    public float K = Float.NaN;
    /* access modifiers changed from: private */
    public int L = -1;
    /* access modifiers changed from: private */
    public float M = Float.NaN;
    /* access modifiers changed from: private */
    public float N = Float.NaN;
    /* access modifiers changed from: private */
    public float O = Float.NaN;
    /* access modifiers changed from: private */
    public float P = Float.NaN;
    /* access modifiers changed from: private */
    public float Q = Float.NaN;
    /* access modifiers changed from: private */
    public float R = Float.NaN;
    /* access modifiers changed from: private */
    public float S = Float.NaN;
    /* access modifiers changed from: private */
    public float T = Float.NaN;
    /* access modifiers changed from: private */
    public float U = Float.NaN;
    /* access modifiers changed from: private */
    public float V = Float.NaN;
    /* access modifiers changed from: private */
    public float W = Float.NaN;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f7062a = 1;

        /* renamed from: b  reason: collision with root package name */
        private static final int f7063b = 2;

        /* renamed from: c  reason: collision with root package name */
        private static final int f7064c = 3;

        /* renamed from: d  reason: collision with root package name */
        private static final int f7065d = 4;

        /* renamed from: e  reason: collision with root package name */
        private static final int f7066e = 5;

        /* renamed from: f  reason: collision with root package name */
        private static final int f7067f = 6;

        /* renamed from: g  reason: collision with root package name */
        private static final int f7068g = 7;

        /* renamed from: h  reason: collision with root package name */
        private static final int f7069h = 8;

        /* renamed from: i  reason: collision with root package name */
        private static final int f7070i = 9;

        /* renamed from: j  reason: collision with root package name */
        private static final int f7071j = 10;

        /* renamed from: k  reason: collision with root package name */
        private static final int f7072k = 11;

        /* renamed from: l  reason: collision with root package name */
        private static final int f7073l = 12;

        /* renamed from: m  reason: collision with root package name */
        private static final int f7074m = 13;

        /* renamed from: n  reason: collision with root package name */
        private static final int f7075n = 14;

        /* renamed from: o  reason: collision with root package name */
        private static final int f7076o = 15;

        /* renamed from: p  reason: collision with root package name */
        private static final int f7077p = 16;

        /* renamed from: q  reason: collision with root package name */
        private static final int f7078q = 17;

        /* renamed from: r  reason: collision with root package name */
        private static final int f7079r = 18;

        /* renamed from: s  reason: collision with root package name */
        private static final int f7080s = 19;

        /* renamed from: t  reason: collision with root package name */
        private static final int f7081t = 20;

        /* renamed from: u  reason: collision with root package name */
        private static final int f7082u = 21;

        /* renamed from: v  reason: collision with root package name */
        private static SparseIntArray f7083v;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7083v = sparseIntArray;
            sparseIntArray.append(e.m.KeyCycle_motionTarget, 1);
            f7083v.append(e.m.KeyCycle_framePosition, 2);
            f7083v.append(e.m.KeyCycle_transitionEasing, 3);
            f7083v.append(e.m.KeyCycle_curveFit, 4);
            f7083v.append(e.m.KeyCycle_waveShape, 5);
            f7083v.append(e.m.KeyCycle_wavePeriod, 6);
            f7083v.append(e.m.KeyCycle_waveOffset, 7);
            f7083v.append(e.m.KeyCycle_waveVariesBy, 8);
            f7083v.append(e.m.KeyCycle_android_alpha, 9);
            f7083v.append(e.m.KeyCycle_android_elevation, 10);
            f7083v.append(e.m.KeyCycle_android_rotation, 11);
            f7083v.append(e.m.KeyCycle_android_rotationX, 12);
            f7083v.append(e.m.KeyCycle_android_rotationY, 13);
            f7083v.append(e.m.KeyCycle_transitionPathRotate, 14);
            f7083v.append(e.m.KeyCycle_android_scaleX, 15);
            f7083v.append(e.m.KeyCycle_android_scaleY, 16);
            f7083v.append(e.m.KeyCycle_android_translationX, 17);
            f7083v.append(e.m.KeyCycle_android_translationY, 18);
            f7083v.append(e.m.KeyCycle_android_translationZ, 19);
            f7083v.append(e.m.KeyCycle_motionProgress, 20);
            f7083v.append(e.m.KeyCycle_wavePhase, 21);
        }

        private a() {
        }

        /* access modifiers changed from: private */
        public static void b(h hVar, TypedArray typedArray) {
            int i10;
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                switch (f7083v.get(index)) {
                    case 1:
                        if (!MotionLayout.f6887be) {
                            if (typedArray.peekValue(index).type != 3) {
                                hVar.f7028b = typedArray.getResourceId(index, hVar.f7028b);
                                break;
                            }
                        } else {
                            int resourceId = typedArray.getResourceId(index, hVar.f7028b);
                            hVar.f7028b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                        }
                        hVar.f7029c = typedArray.getString(index);
                        break;
                    case 2:
                        hVar.f7027a = typedArray.getInt(index, hVar.f7027a);
                        break;
                    case 3:
                        String unused = hVar.D = typedArray.getString(index);
                        break;
                    case 4:
                        int unused2 = hVar.E = typedArray.getInteger(index, hVar.E);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            String unused3 = hVar.G = typedArray.getString(index);
                            i10 = 7;
                        } else {
                            i10 = typedArray.getInt(index, hVar.F);
                        }
                        int unused4 = hVar.F = i10;
                        break;
                    case 6:
                        float unused5 = hVar.H = typedArray.getFloat(index, hVar.H);
                        break;
                    case 7:
                        float unused6 = hVar.I = typedArray.peekValue(index).type == 5 ? typedArray.getDimension(index, hVar.I) : typedArray.getFloat(index, hVar.I);
                        break;
                    case 8:
                        int unused7 = hVar.L = typedArray.getInt(index, hVar.L);
                        break;
                    case 9:
                        float unused8 = hVar.M = typedArray.getFloat(index, hVar.M);
                        break;
                    case 10:
                        float unused9 = hVar.N = typedArray.getDimension(index, hVar.N);
                        break;
                    case 11:
                        float unused10 = hVar.O = typedArray.getFloat(index, hVar.O);
                        break;
                    case 12:
                        float unused11 = hVar.Q = typedArray.getFloat(index, hVar.Q);
                        break;
                    case 13:
                        float unused12 = hVar.R = typedArray.getFloat(index, hVar.R);
                        break;
                    case 14:
                        float unused13 = hVar.P = typedArray.getFloat(index, hVar.P);
                        break;
                    case 15:
                        float unused14 = hVar.S = typedArray.getFloat(index, hVar.S);
                        break;
                    case 16:
                        float unused15 = hVar.T = typedArray.getFloat(index, hVar.T);
                        break;
                    case 17:
                        float unused16 = hVar.U = typedArray.getDimension(index, hVar.U);
                        break;
                    case 18:
                        float unused17 = hVar.V = typedArray.getDimension(index, hVar.V);
                        break;
                    case 19:
                        float unused18 = hVar.W = typedArray.getDimension(index, hVar.W);
                        break;
                    case 20:
                        float unused19 = hVar.K = typedArray.getFloat(index, hVar.K);
                        break;
                    case 21:
                        float unused20 = hVar.J = typedArray.getFloat(index, hVar.J) / 360.0f;
                        break;
                    default:
                        Log.e(v.c.f6165a, "unused attribute 0x" + Integer.toHexString(index) + "   " + f7083v.get(index));
                        break;
                }
            }
        }
    }

    public h() {
        this.f7030d = 4;
        this.f7031e = new HashMap<>();
    }

    public void a(HashMap<String, d> hashMap) {
        int i10;
        float f10;
        c.n(v.c.f6165a, "add " + hashMap.size() + " values", 2);
        for (String next : hashMap.keySet()) {
            o oVar = hashMap.get(next);
            if (oVar != null) {
                next.hashCode();
                char c10 = 65535;
                switch (next.hashCode()) {
                    case -1249320806:
                        if (next.equals("rotationX")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case -1249320805:
                        if (next.equals("rotationY")) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case -1225497657:
                        if (next.equals("translationX")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case -1225497656:
                        if (next.equals("translationY")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case -1225497655:
                        if (next.equals("translationZ")) {
                            c10 = 4;
                            break;
                        }
                        break;
                    case -1001078227:
                        if (next.equals("progress")) {
                            c10 = 5;
                            break;
                        }
                        break;
                    case -908189618:
                        if (next.equals("scaleX")) {
                            c10 = 6;
                            break;
                        }
                        break;
                    case -908189617:
                        if (next.equals("scaleY")) {
                            c10 = 7;
                            break;
                        }
                        break;
                    case -40300674:
                        if (next.equals(f.f7009i)) {
                            c10 = 8;
                            break;
                        }
                        break;
                    case -4379043:
                        if (next.equals("elevation")) {
                            c10 = 9;
                            break;
                        }
                        break;
                    case 37232917:
                        if (next.equals("transitionPathRotate")) {
                            c10 = 10;
                            break;
                        }
                        break;
                    case 92909918:
                        if (next.equals("alpha")) {
                            c10 = 11;
                            break;
                        }
                        break;
                    case 156108012:
                        if (next.equals("waveOffset")) {
                            c10 = 12;
                            break;
                        }
                        break;
                    case 1530034690:
                        if (next.equals("wavePhase")) {
                            c10 = StringUtil.CARRIAGE_RETURN;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                        i10 = this.f7027a;
                        f10 = this.Q;
                        break;
                    case 1:
                        i10 = this.f7027a;
                        f10 = this.R;
                        break;
                    case 2:
                        i10 = this.f7027a;
                        f10 = this.U;
                        break;
                    case 3:
                        i10 = this.f7027a;
                        f10 = this.V;
                        break;
                    case 4:
                        i10 = this.f7027a;
                        f10 = this.W;
                        break;
                    case 5:
                        i10 = this.f7027a;
                        f10 = this.K;
                        break;
                    case 6:
                        i10 = this.f7027a;
                        f10 = this.S;
                        break;
                    case 7:
                        i10 = this.f7027a;
                        f10 = this.T;
                        break;
                    case 8:
                        i10 = this.f7027a;
                        f10 = this.O;
                        break;
                    case 9:
                        i10 = this.f7027a;
                        f10 = this.N;
                        break;
                    case 10:
                        i10 = this.f7027a;
                        f10 = this.P;
                        break;
                    case 11:
                        i10 = this.f7027a;
                        f10 = this.M;
                        break;
                    case 12:
                        i10 = this.f7027a;
                        f10 = this.I;
                        break;
                    case 13:
                        i10 = this.f7027a;
                        f10 = this.J;
                        break;
                    default:
                        if (!next.startsWith("CUSTOM")) {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + next);
                            break;
                        } else {
                            continue;
                        }
                }
                oVar.g(i10, f10);
            }
        }
    }

    public void a0(HashMap<String, c> hashMap) {
        c cVar;
        c cVar2;
        HashMap<String, c> hashMap2 = hashMap;
        for (String next : hashMap.keySet()) {
            if (next.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = this.f7031e.get(next.substring(7));
                if (!(constraintAttribute == null || constraintAttribute.j() != ConstraintAttribute.AttributeType.FLOAT_TYPE || (cVar2 = hashMap2.get(next)) == null)) {
                    cVar2.g(this.f7027a, this.F, this.G, this.L, this.H, this.I, this.J, constraintAttribute.k(), constraintAttribute);
                }
            } else {
                float b02 = b0(next);
                if (!Float.isNaN(b02) && (cVar = hashMap2.get(next)) != null) {
                    cVar.f(this.f7027a, this.F, this.G, this.L, this.H, this.I, this.J, b02);
                }
            }
        }
    }

    /* renamed from: b */
    public f clone() {
        return new h().c(this);
    }

    public float b0(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c10 = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c10 = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c10 = 7;
                    break;
                }
                break;
            case -40300674:
                if (str.equals(f.f7009i)) {
                    c10 = 8;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c10 = 9;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c10 = 10;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c10 = 11;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c10 = 12;
                    break;
                }
                break;
            case 1530034690:
                if (str.equals("wavePhase")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return this.Q;
            case 1:
                return this.R;
            case 2:
                return this.U;
            case 3:
                return this.V;
            case 4:
                return this.W;
            case 5:
                return this.K;
            case 6:
                return this.S;
            case 7:
                return this.T;
            case 8:
                return this.O;
            case 9:
                return this.N;
            case 10:
                return this.P;
            case 11:
                return this.M;
            case 12:
                return this.I;
            case 13:
                return this.J;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    public f c(f fVar) {
        super.c(fVar);
        h hVar = (h) fVar;
        this.D = hVar.D;
        this.E = hVar.E;
        this.F = hVar.F;
        this.G = hVar.G;
        this.H = hVar.H;
        this.I = hVar.I;
        this.J = hVar.J;
        this.K = hVar.K;
        this.L = hVar.L;
        this.M = hVar.M;
        this.N = hVar.N;
        this.O = hVar.O;
        this.P = hVar.P;
        this.Q = hVar.Q;
        this.R = hVar.R;
        this.S = hVar.S;
        this.T = hVar.T;
        this.U = hVar.U;
        this.V = hVar.V;
        this.W = hVar.W;
        return this;
    }

    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.M)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.N)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.O)) {
            hashSet.add(f.f7009i);
        }
        if (!Float.isNaN(this.Q)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.R)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.S)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.T)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.P)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.U)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.V)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.W)) {
            hashSet.add("translationZ");
        }
        if (this.f7031e.size() > 0) {
            for (String str : this.f7031e.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void f(Context context, AttributeSet attributeSet) {
        a.b(this, context.obtainStyledAttributes(attributeSet, e.m.KeyCycle));
    }

    public void j(String str, Object obj) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals(f.A)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c10 = 5;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c10 = 6;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c10 = 7;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c10 = 8;
                    break;
                }
                break;
            case -40300674:
                if (str.equals(f.f7009i)) {
                    c10 = 9;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c10 = 10;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c10 = 11;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c10 = 12;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 184161818:
                if (str.equals("wavePeriod")) {
                    c10 = 14;
                    break;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    c10 = 15;
                    break;
                }
                break;
            case 1530034690:
                if (str.equals("wavePhase")) {
                    c10 = 16;
                    break;
                }
                break;
            case 1532805160:
                if (str.equals("waveShape")) {
                    c10 = 17;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.K = m(obj);
                return;
            case 1:
                this.D = obj.toString();
                return;
            case 2:
                this.Q = m(obj);
                return;
            case 3:
                this.R = m(obj);
                return;
            case 4:
                this.U = m(obj);
                return;
            case 5:
                this.V = m(obj);
                return;
            case 6:
                this.W = m(obj);
                return;
            case 7:
                this.S = m(obj);
                return;
            case 8:
                this.T = m(obj);
                return;
            case 9:
                this.O = m(obj);
                return;
            case 10:
                this.N = m(obj);
                return;
            case 11:
                this.P = m(obj);
                return;
            case 12:
                this.M = m(obj);
                return;
            case 13:
                this.I = m(obj);
                return;
            case 14:
                this.H = m(obj);
                return;
            case 15:
                this.E = n(obj);
                return;
            case 16:
                this.J = m(obj);
                return;
            case 17:
                if (obj instanceof Integer) {
                    this.F = n(obj);
                    return;
                }
                this.F = 7;
                this.G = obj.toString();
                return;
            default:
                return;
        }
    }
}
