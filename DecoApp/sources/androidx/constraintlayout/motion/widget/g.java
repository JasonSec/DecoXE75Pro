package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.e;
import io.netty.util.internal.StringUtil;
import java.util.HashMap;
import java.util.HashSet;

public class g extends f {
    static final String U = "KeyAttribute";
    private static final String V = "KeyAttributes";
    private static final boolean W = false;
    public static final int X = 1;
    /* access modifiers changed from: private */
    public String D;
    /* access modifiers changed from: private */
    public int E = -1;
    private boolean F = false;
    /* access modifiers changed from: private */
    public float G = Float.NaN;
    /* access modifiers changed from: private */
    public float H = Float.NaN;
    /* access modifiers changed from: private */
    public float I = Float.NaN;
    /* access modifiers changed from: private */
    public float J = Float.NaN;
    /* access modifiers changed from: private */
    public float K = Float.NaN;
    /* access modifiers changed from: private */
    public float L = Float.NaN;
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

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f7032a = 1;

        /* renamed from: b  reason: collision with root package name */
        private static final int f7033b = 2;

        /* renamed from: c  reason: collision with root package name */
        private static final int f7034c = 4;

        /* renamed from: d  reason: collision with root package name */
        private static final int f7035d = 5;

        /* renamed from: e  reason: collision with root package name */
        private static final int f7036e = 6;

        /* renamed from: f  reason: collision with root package name */
        private static final int f7037f = 8;

        /* renamed from: g  reason: collision with root package name */
        private static final int f7038g = 7;

        /* renamed from: h  reason: collision with root package name */
        private static final int f7039h = 9;

        /* renamed from: i  reason: collision with root package name */
        private static final int f7040i = 10;

        /* renamed from: j  reason: collision with root package name */
        private static final int f7041j = 12;

        /* renamed from: k  reason: collision with root package name */
        private static final int f7042k = 13;

        /* renamed from: l  reason: collision with root package name */
        private static final int f7043l = 14;

        /* renamed from: m  reason: collision with root package name */
        private static final int f7044m = 15;

        /* renamed from: n  reason: collision with root package name */
        private static final int f7045n = 16;

        /* renamed from: o  reason: collision with root package name */
        private static final int f7046o = 17;

        /* renamed from: p  reason: collision with root package name */
        private static final int f7047p = 18;

        /* renamed from: q  reason: collision with root package name */
        private static final int f7048q = 19;

        /* renamed from: r  reason: collision with root package name */
        private static final int f7049r = 20;

        /* renamed from: s  reason: collision with root package name */
        private static SparseIntArray f7050s;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7050s = sparseIntArray;
            sparseIntArray.append(e.m.KeyAttribute_android_alpha, 1);
            f7050s.append(e.m.KeyAttribute_android_elevation, 2);
            f7050s.append(e.m.KeyAttribute_android_rotation, 4);
            f7050s.append(e.m.KeyAttribute_android_rotationX, 5);
            f7050s.append(e.m.KeyAttribute_android_rotationY, 6);
            f7050s.append(e.m.KeyAttribute_android_transformPivotX, 19);
            f7050s.append(e.m.KeyAttribute_android_transformPivotY, 20);
            f7050s.append(e.m.KeyAttribute_android_scaleX, 7);
            f7050s.append(e.m.KeyAttribute_transitionPathRotate, 8);
            f7050s.append(e.m.KeyAttribute_transitionEasing, 9);
            f7050s.append(e.m.KeyAttribute_motionTarget, 10);
            f7050s.append(e.m.KeyAttribute_framePosition, 12);
            f7050s.append(e.m.KeyAttribute_curveFit, 13);
            f7050s.append(e.m.KeyAttribute_android_scaleY, 14);
            f7050s.append(e.m.KeyAttribute_android_translationX, 15);
            f7050s.append(e.m.KeyAttribute_android_translationY, 16);
            f7050s.append(e.m.KeyAttribute_android_translationZ, 17);
            f7050s.append(e.m.KeyAttribute_motionProgress, 18);
        }

        private a() {
        }

        public static void a(g gVar, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f7050s.get(index)) {
                    case 1:
                        float unused = gVar.G = typedArray.getFloat(index, gVar.G);
                        break;
                    case 2:
                        float unused2 = gVar.H = typedArray.getDimension(index, gVar.H);
                        break;
                    case 4:
                        float unused3 = gVar.I = typedArray.getFloat(index, gVar.I);
                        break;
                    case 5:
                        float unused4 = gVar.J = typedArray.getFloat(index, gVar.J);
                        break;
                    case 6:
                        float unused5 = gVar.K = typedArray.getFloat(index, gVar.K);
                        break;
                    case 7:
                        float unused6 = gVar.O = typedArray.getFloat(index, gVar.O);
                        break;
                    case 8:
                        float unused7 = gVar.N = typedArray.getFloat(index, gVar.N);
                        break;
                    case 9:
                        String unused8 = gVar.D = typedArray.getString(index);
                        break;
                    case 10:
                        if (!MotionLayout.f6887be) {
                            if (typedArray.peekValue(index).type != 3) {
                                gVar.f7028b = typedArray.getResourceId(index, gVar.f7028b);
                                break;
                            }
                        } else {
                            int resourceId = typedArray.getResourceId(index, gVar.f7028b);
                            gVar.f7028b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                        }
                        gVar.f7029c = typedArray.getString(index);
                        break;
                    case 12:
                        gVar.f7027a = typedArray.getInt(index, gVar.f7027a);
                        break;
                    case 13:
                        int unused9 = gVar.E = typedArray.getInteger(index, gVar.E);
                        break;
                    case 14:
                        float unused10 = gVar.P = typedArray.getFloat(index, gVar.P);
                        break;
                    case 15:
                        float unused11 = gVar.Q = typedArray.getDimension(index, gVar.Q);
                        break;
                    case 16:
                        float unused12 = gVar.R = typedArray.getDimension(index, gVar.R);
                        break;
                    case 17:
                        float unused13 = gVar.S = typedArray.getDimension(index, gVar.S);
                        break;
                    case 18:
                        float unused14 = gVar.T = typedArray.getFloat(index, gVar.T);
                        break;
                    case 19:
                        float unused15 = gVar.L = typedArray.getDimension(index, gVar.L);
                        break;
                    case 20:
                        float unused16 = gVar.M = typedArray.getDimension(index, gVar.M);
                        break;
                    default:
                        Log.e(g.U, "unused attribute 0x" + Integer.toHexString(index) + "   " + f7050s.get(index));
                        break;
                }
            }
        }
    }

    public g() {
        this.f7030d = 1;
        this.f7031e = new HashMap<>();
    }

    /* access modifiers changed from: package-private */
    public int T() {
        return this.E;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009a, code lost:
        if (r1.equals("scaleY") == false) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00fe, code lost:
        r2.g(r1, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r7) {
        /*
            r6 = this;
            java.util.Set r0 = r7.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01b0
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r7.get(r1)
            androidx.constraintlayout.core.motion.utils.o r2 = (androidx.constraintlayout.core.motion.utils.o) r2
            if (r2 != 0) goto L_0x001d
            goto L_0x0008
        L_0x001d:
            java.lang.String r3 = "CUSTOM"
            boolean r3 = r1.startsWith(r3)
            r4 = 7
            if (r3 == 0) goto L_0x003c
            java.lang.String r1 = r1.substring(r4)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r3 = r6.f7031e
            java.lang.Object r1 = r3.get(r1)
            androidx.constraintlayout.widget.ConstraintAttribute r1 = (androidx.constraintlayout.widget.ConstraintAttribute) r1
            if (r1 == 0) goto L_0x0008
            androidx.constraintlayout.motion.utils.d$b r2 = (androidx.constraintlayout.motion.utils.d.b) r2
            int r3 = r6.f7027a
            r2.n(r3, r1)
            goto L_0x0008
        L_0x003c:
            int r3 = r1.hashCode()
            r5 = -1
            switch(r3) {
                case -1249320806: goto L_0x00e2;
                case -1249320805: goto L_0x00d6;
                case -1225497657: goto L_0x00ca;
                case -1225497656: goto L_0x00be;
                case -1225497655: goto L_0x00b3;
                case -1001078227: goto L_0x00a8;
                case -908189618: goto L_0x009d;
                case -908189617: goto L_0x0094;
                case -760884510: goto L_0x0088;
                case -760884509: goto L_0x007b;
                case -40300674: goto L_0x006e;
                case -4379043: goto L_0x0061;
                case 37232917: goto L_0x0054;
                case 92909918: goto L_0x0047;
                default: goto L_0x0044;
            }
        L_0x0044:
            r4 = r5
            goto L_0x00ed
        L_0x0047:
            java.lang.String r3 = "alpha"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0050
            goto L_0x0044
        L_0x0050:
            r4 = 13
            goto L_0x00ed
        L_0x0054:
            java.lang.String r3 = "transitionPathRotate"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x005d
            goto L_0x0044
        L_0x005d:
            r4 = 12
            goto L_0x00ed
        L_0x0061:
            java.lang.String r3 = "elevation"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x006a
            goto L_0x0044
        L_0x006a:
            r4 = 11
            goto L_0x00ed
        L_0x006e:
            java.lang.String r3 = "rotation"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0077
            goto L_0x0044
        L_0x0077:
            r4 = 10
            goto L_0x00ed
        L_0x007b:
            java.lang.String r3 = "transformPivotY"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0084
            goto L_0x0044
        L_0x0084:
            r4 = 9
            goto L_0x00ed
        L_0x0088:
            java.lang.String r3 = "transformPivotX"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0091
            goto L_0x0044
        L_0x0091:
            r4 = 8
            goto L_0x00ed
        L_0x0094:
            java.lang.String r3 = "scaleY"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x00ed
            goto L_0x0044
        L_0x009d:
            java.lang.String r3 = "scaleX"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x00a6
            goto L_0x0044
        L_0x00a6:
            r4 = 6
            goto L_0x00ed
        L_0x00a8:
            java.lang.String r3 = "progress"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x00b1
            goto L_0x0044
        L_0x00b1:
            r4 = 5
            goto L_0x00ed
        L_0x00b3:
            java.lang.String r3 = "translationZ"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x00bc
            goto L_0x0044
        L_0x00bc:
            r4 = 4
            goto L_0x00ed
        L_0x00be:
            java.lang.String r3 = "translationY"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x00c8
            goto L_0x0044
        L_0x00c8:
            r4 = 3
            goto L_0x00ed
        L_0x00ca:
            java.lang.String r3 = "translationX"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x00d4
            goto L_0x0044
        L_0x00d4:
            r4 = 2
            goto L_0x00ed
        L_0x00d6:
            java.lang.String r3 = "rotationY"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x00e0
            goto L_0x0044
        L_0x00e0:
            r4 = 1
            goto L_0x00ed
        L_0x00e2:
            java.lang.String r3 = "rotationX"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x00ec
            goto L_0x0044
        L_0x00ec:
            r4 = 0
        L_0x00ed:
            switch(r4) {
                case 0: goto L_0x01a2;
                case 1: goto L_0x0194;
                case 2: goto L_0x0186;
                case 3: goto L_0x0178;
                case 4: goto L_0x016b;
                case 5: goto L_0x015e;
                case 6: goto L_0x0151;
                case 7: goto L_0x0144;
                case 8: goto L_0x0137;
                case 9: goto L_0x012a;
                case 10: goto L_0x011d;
                case 11: goto L_0x0110;
                case 12: goto L_0x0103;
                case 13: goto L_0x00f2;
                default: goto L_0x00f0;
            }
        L_0x00f0:
            goto L_0x0008
        L_0x00f2:
            float r1 = r6.G
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.G
        L_0x00fe:
            r2.g(r1, r3)
            goto L_0x0008
        L_0x0103:
            float r1 = r6.N
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.N
            goto L_0x00fe
        L_0x0110:
            float r1 = r6.H
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.H
            goto L_0x00fe
        L_0x011d:
            float r1 = r6.I
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.I
            goto L_0x00fe
        L_0x012a:
            float r1 = r6.K
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.M
            goto L_0x00fe
        L_0x0137:
            float r1 = r6.J
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.L
            goto L_0x00fe
        L_0x0144:
            float r1 = r6.P
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.P
            goto L_0x00fe
        L_0x0151:
            float r1 = r6.O
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.O
            goto L_0x00fe
        L_0x015e:
            float r1 = r6.T
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.T
            goto L_0x00fe
        L_0x016b:
            float r1 = r6.S
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.S
            goto L_0x00fe
        L_0x0178:
            float r1 = r6.R
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.R
            goto L_0x00fe
        L_0x0186:
            float r1 = r6.Q
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.Q
            goto L_0x00fe
        L_0x0194:
            float r1 = r6.K
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.K
            goto L_0x00fe
        L_0x01a2:
            float r1 = r6.J
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r1 = r6.f7027a
            float r3 = r6.J
            goto L_0x00fe
        L_0x01b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.g.a(java.util.HashMap):void");
    }

    /* renamed from: b */
    public f clone() {
        return new g().c(this);
    }

    public f c(f fVar) {
        super.c(fVar);
        g gVar = (g) fVar;
        this.E = gVar.E;
        this.F = gVar.F;
        this.G = gVar.G;
        this.H = gVar.H;
        this.I = gVar.I;
        this.J = gVar.J;
        this.K = gVar.K;
        this.L = gVar.L;
        this.M = gVar.M;
        this.N = gVar.N;
        this.O = gVar.O;
        this.P = gVar.P;
        this.Q = gVar.Q;
        this.R = gVar.R;
        this.S = gVar.S;
        this.T = gVar.T;
        return this;
    }

    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.G)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add(f.f7009i);
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.L)) {
            hashSet.add(f.f7012l);
        }
        if (!Float.isNaN(this.M)) {
            hashSet.add(f.f7013m);
        }
        if (!Float.isNaN(this.Q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.R)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.S)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.N)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.O)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.P)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.T)) {
            hashSet.add("progress");
        }
        if (this.f7031e.size() > 0) {
            for (String str : this.f7031e.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void f(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, e.m.KeyAttribute));
    }

    public void i(HashMap<String, Integer> hashMap) {
        if (this.E != -1) {
            if (!Float.isNaN(this.G)) {
                hashMap.put("alpha", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.H)) {
                hashMap.put("elevation", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.I)) {
                hashMap.put(f.f7009i, Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.J)) {
                hashMap.put("rotationX", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.K)) {
                hashMap.put("rotationY", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.L)) {
                hashMap.put(f.f7012l, Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.M)) {
                hashMap.put(f.f7013m, Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.Q)) {
                hashMap.put("translationX", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.R)) {
                hashMap.put("translationY", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.S)) {
                hashMap.put("translationZ", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.N)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.O)) {
                hashMap.put("scaleX", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.P)) {
                hashMap.put("scaleY", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.T)) {
                hashMap.put("progress", Integer.valueOf(this.E));
            }
            if (this.f7031e.size() > 0) {
                for (String str : this.f7031e.keySet()) {
                    hashMap.put("CUSTOM," + str, Integer.valueOf(this.E));
                }
            }
        }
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
            case -760884510:
                if (str.equals(f.f7012l)) {
                    c10 = 9;
                    break;
                }
                break;
            case -760884509:
                if (str.equals(f.f7013m)) {
                    c10 = 10;
                    break;
                }
                break;
            case -40300674:
                if (str.equals(f.f7009i)) {
                    c10 = 11;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c10 = 12;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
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
            case 1941332754:
                if (str.equals("visibility")) {
                    c10 = 16;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.T = m(obj);
                return;
            case 1:
                this.D = obj.toString();
                return;
            case 2:
                this.J = m(obj);
                return;
            case 3:
                this.K = m(obj);
                return;
            case 4:
                this.Q = m(obj);
                return;
            case 5:
                this.R = m(obj);
                return;
            case 6:
                this.S = m(obj);
                return;
            case 7:
                this.O = m(obj);
                return;
            case 8:
                this.P = m(obj);
                return;
            case 9:
                this.L = m(obj);
                return;
            case 10:
                this.M = m(obj);
                return;
            case 11:
                this.I = m(obj);
                return;
            case 12:
                this.H = m(obj);
                return;
            case 13:
                this.N = m(obj);
                return;
            case 14:
                this.G = m(obj);
                return;
            case 15:
                this.E = n(obj);
                return;
            case 16:
                this.F = l(obj);
                return;
            default:
                return;
        }
    }
}
