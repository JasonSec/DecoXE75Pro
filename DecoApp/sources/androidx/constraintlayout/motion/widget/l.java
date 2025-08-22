package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.d;
import androidx.constraintlayout.widget.e;
import io.netty.util.internal.StringUtil;
import java.util.HashMap;
import java.util.HashSet;

public class l extends f {
    static final String V = "KeyTimeCycle";
    private static final String W = "KeyTimeCycle";
    public static final String X = "wavePeriod";
    public static final String Y = "waveOffset";
    public static final String Z = "waveShape";

    /* renamed from: a0  reason: collision with root package name */
    public static final int f7107a0 = 0;

    /* renamed from: b0  reason: collision with root package name */
    public static final int f7108b0 = 1;

    /* renamed from: c0  reason: collision with root package name */
    public static final int f7109c0 = 2;

    /* renamed from: d0  reason: collision with root package name */
    public static final int f7110d0 = 3;

    /* renamed from: e0  reason: collision with root package name */
    public static final int f7111e0 = 4;

    /* renamed from: f0  reason: collision with root package name */
    public static final int f7112f0 = 5;

    /* renamed from: g0  reason: collision with root package name */
    public static final int f7113g0 = 6;

    /* renamed from: h0  reason: collision with root package name */
    public static final int f7114h0 = 3;
    /* access modifiers changed from: private */
    public String D;
    /* access modifiers changed from: private */
    public int E = -1;
    /* access modifiers changed from: private */
    public float F = Float.NaN;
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
    public int R = 0;
    /* access modifiers changed from: private */
    public String S = null;
    /* access modifiers changed from: private */
    public float T = Float.NaN;
    /* access modifiers changed from: private */
    public float U = 0.0f;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f7115a = 1;

        /* renamed from: b  reason: collision with root package name */
        private static final int f7116b = 2;

        /* renamed from: c  reason: collision with root package name */
        private static final int f7117c = 4;

        /* renamed from: d  reason: collision with root package name */
        private static final int f7118d = 5;

        /* renamed from: e  reason: collision with root package name */
        private static final int f7119e = 6;

        /* renamed from: f  reason: collision with root package name */
        private static final int f7120f = 8;

        /* renamed from: g  reason: collision with root package name */
        private static final int f7121g = 7;

        /* renamed from: h  reason: collision with root package name */
        private static final int f7122h = 9;

        /* renamed from: i  reason: collision with root package name */
        private static final int f7123i = 10;

        /* renamed from: j  reason: collision with root package name */
        private static final int f7124j = 12;

        /* renamed from: k  reason: collision with root package name */
        private static final int f7125k = 13;

        /* renamed from: l  reason: collision with root package name */
        private static final int f7126l = 14;

        /* renamed from: m  reason: collision with root package name */
        private static final int f7127m = 15;

        /* renamed from: n  reason: collision with root package name */
        private static final int f7128n = 16;

        /* renamed from: o  reason: collision with root package name */
        private static final int f7129o = 17;

        /* renamed from: p  reason: collision with root package name */
        private static final int f7130p = 18;

        /* renamed from: q  reason: collision with root package name */
        private static final int f7131q = 19;

        /* renamed from: r  reason: collision with root package name */
        private static final int f7132r = 20;

        /* renamed from: s  reason: collision with root package name */
        private static final int f7133s = 21;

        /* renamed from: t  reason: collision with root package name */
        private static SparseIntArray f7134t;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7134t = sparseIntArray;
            sparseIntArray.append(e.m.KeyTimeCycle_android_alpha, 1);
            f7134t.append(e.m.KeyTimeCycle_android_elevation, 2);
            f7134t.append(e.m.KeyTimeCycle_android_rotation, 4);
            f7134t.append(e.m.KeyTimeCycle_android_rotationX, 5);
            f7134t.append(e.m.KeyTimeCycle_android_rotationY, 6);
            f7134t.append(e.m.KeyTimeCycle_android_scaleX, 7);
            f7134t.append(e.m.KeyTimeCycle_transitionPathRotate, 8);
            f7134t.append(e.m.KeyTimeCycle_transitionEasing, 9);
            f7134t.append(e.m.KeyTimeCycle_motionTarget, 10);
            f7134t.append(e.m.KeyTimeCycle_framePosition, 12);
            f7134t.append(e.m.KeyTimeCycle_curveFit, 13);
            f7134t.append(e.m.KeyTimeCycle_android_scaleY, 14);
            f7134t.append(e.m.KeyTimeCycle_android_translationX, 15);
            f7134t.append(e.m.KeyTimeCycle_android_translationY, 16);
            f7134t.append(e.m.KeyTimeCycle_android_translationZ, 17);
            f7134t.append(e.m.KeyTimeCycle_motionProgress, 18);
            f7134t.append(e.m.KeyTimeCycle_wavePeriod, 20);
            f7134t.append(e.m.KeyTimeCycle_waveOffset, 21);
            f7134t.append(e.m.KeyTimeCycle_waveShape, 19);
        }

        private a() {
        }

        public static void a(l lVar, TypedArray typedArray) {
            int i10;
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                switch (f7134t.get(index)) {
                    case 1:
                        float unused = lVar.F = typedArray.getFloat(index, lVar.F);
                        break;
                    case 2:
                        float unused2 = lVar.G = typedArray.getDimension(index, lVar.G);
                        break;
                    case 4:
                        float unused3 = lVar.H = typedArray.getFloat(index, lVar.H);
                        break;
                    case 5:
                        float unused4 = lVar.I = typedArray.getFloat(index, lVar.I);
                        break;
                    case 6:
                        float unused5 = lVar.J = typedArray.getFloat(index, lVar.J);
                        break;
                    case 7:
                        float unused6 = lVar.L = typedArray.getFloat(index, lVar.L);
                        break;
                    case 8:
                        float unused7 = lVar.K = typedArray.getFloat(index, lVar.K);
                        break;
                    case 9:
                        String unused8 = lVar.D = typedArray.getString(index);
                        break;
                    case 10:
                        if (!MotionLayout.f6887be) {
                            if (typedArray.peekValue(index).type != 3) {
                                lVar.f7028b = typedArray.getResourceId(index, lVar.f7028b);
                                break;
                            }
                        } else {
                            int resourceId = typedArray.getResourceId(index, lVar.f7028b);
                            lVar.f7028b = resourceId;
                            if (resourceId != -1) {
                                break;
                            }
                        }
                        lVar.f7029c = typedArray.getString(index);
                        break;
                    case 12:
                        lVar.f7027a = typedArray.getInt(index, lVar.f7027a);
                        break;
                    case 13:
                        int unused9 = lVar.E = typedArray.getInteger(index, lVar.E);
                        break;
                    case 14:
                        float unused10 = lVar.M = typedArray.getFloat(index, lVar.M);
                        break;
                    case 15:
                        float unused11 = lVar.N = typedArray.getDimension(index, lVar.N);
                        break;
                    case 16:
                        float unused12 = lVar.O = typedArray.getDimension(index, lVar.O);
                        break;
                    case 17:
                        float unused13 = lVar.P = typedArray.getDimension(index, lVar.P);
                        break;
                    case 18:
                        float unused14 = lVar.Q = typedArray.getFloat(index, lVar.Q);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            String unused15 = lVar.S = typedArray.getString(index);
                            i10 = 7;
                        } else {
                            i10 = typedArray.getInt(index, lVar.R);
                        }
                        int unused16 = lVar.R = i10;
                        break;
                    case 20:
                        float unused17 = lVar.T = typedArray.getFloat(index, lVar.T);
                        break;
                    case 21:
                        float unused18 = lVar.U = typedArray.peekValue(index).type == 5 ? typedArray.getDimension(index, lVar.U) : typedArray.getFloat(index, lVar.U);
                        break;
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f7134t.get(index));
                        break;
                }
            }
        }
    }

    public l() {
        this.f7030d = 3;
        this.f7031e = new HashMap<>();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0089, code lost:
        if (r1.equals("scaleY") == false) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0105, code lost:
        r3.c(r4, r5, r10.T, r10.R, r10.U);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void W(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.f> r11) {
        /*
            r10 = this;
            java.util.Set r0 = r11.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01a1
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r11.get(r1)
            r3 = r2
            androidx.constraintlayout.motion.utils.f r3 = (androidx.constraintlayout.motion.utils.f) r3
            if (r3 != 0) goto L_0x001e
            goto L_0x0008
        L_0x001e:
            java.lang.String r2 = "CUSTOM"
            boolean r2 = r1.startsWith(r2)
            r4 = 7
            if (r2 == 0) goto L_0x0045
            java.lang.String r1 = r1.substring(r4)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r2 = r10.f7031e
            java.lang.Object r1 = r2.get(r1)
            r6 = r1
            androidx.constraintlayout.widget.ConstraintAttribute r6 = (androidx.constraintlayout.widget.ConstraintAttribute) r6
            if (r6 == 0) goto L_0x0008
            r4 = r3
            androidx.constraintlayout.motion.utils.f$b r4 = (androidx.constraintlayout.motion.utils.f.b) r4
            int r5 = r10.f7027a
            float r7 = r10.T
            int r8 = r10.R
            float r9 = r10.U
            r4.k(r5, r6, r7, r8, r9)
            goto L_0x0008
        L_0x0045:
            int r2 = r1.hashCode()
            r5 = -1
            switch(r2) {
                case -1249320806: goto L_0x00ce;
                case -1249320805: goto L_0x00c3;
                case -1225497657: goto L_0x00b8;
                case -1225497656: goto L_0x00ad;
                case -1225497655: goto L_0x00a2;
                case -1001078227: goto L_0x0097;
                case -908189618: goto L_0x008c;
                case -908189617: goto L_0x0083;
                case -40300674: goto L_0x0077;
                case -4379043: goto L_0x006a;
                case 37232917: goto L_0x005d;
                case 92909918: goto L_0x0050;
                default: goto L_0x004d;
            }
        L_0x004d:
            r4 = r5
            goto L_0x00d9
        L_0x0050:
            java.lang.String r2 = "alpha"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0059
            goto L_0x004d
        L_0x0059:
            r4 = 11
            goto L_0x00d9
        L_0x005d:
            java.lang.String r2 = "transitionPathRotate"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0066
            goto L_0x004d
        L_0x0066:
            r4 = 10
            goto L_0x00d9
        L_0x006a:
            java.lang.String r2 = "elevation"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0073
            goto L_0x004d
        L_0x0073:
            r4 = 9
            goto L_0x00d9
        L_0x0077:
            java.lang.String r2 = "rotation"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0080
            goto L_0x004d
        L_0x0080:
            r4 = 8
            goto L_0x00d9
        L_0x0083:
            java.lang.String r2 = "scaleY"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00d9
            goto L_0x004d
        L_0x008c:
            java.lang.String r2 = "scaleX"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x0095
            goto L_0x004d
        L_0x0095:
            r4 = 6
            goto L_0x00d9
        L_0x0097:
            java.lang.String r2 = "progress"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00a0
            goto L_0x004d
        L_0x00a0:
            r4 = 5
            goto L_0x00d9
        L_0x00a2:
            java.lang.String r2 = "translationZ"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00ab
            goto L_0x004d
        L_0x00ab:
            r4 = 4
            goto L_0x00d9
        L_0x00ad:
            java.lang.String r2 = "translationY"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00b6
            goto L_0x004d
        L_0x00b6:
            r4 = 3
            goto L_0x00d9
        L_0x00b8:
            java.lang.String r2 = "translationX"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00c1
            goto L_0x004d
        L_0x00c1:
            r4 = 2
            goto L_0x00d9
        L_0x00c3:
            java.lang.String r2 = "rotationY"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00cc
            goto L_0x004d
        L_0x00cc:
            r4 = 1
            goto L_0x00d9
        L_0x00ce:
            java.lang.String r2 = "rotationX"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00d8
            goto L_0x004d
        L_0x00d8:
            r4 = 0
        L_0x00d9:
            switch(r4) {
                case 0: goto L_0x0193;
                case 1: goto L_0x0185;
                case 2: goto L_0x0178;
                case 3: goto L_0x016b;
                case 4: goto L_0x015e;
                case 5: goto L_0x0151;
                case 6: goto L_0x0144;
                case 7: goto L_0x0137;
                case 8: goto L_0x012a;
                case 9: goto L_0x011d;
                case 10: goto L_0x0110;
                case 11: goto L_0x00f9;
                default: goto L_0x00dc;
            }
        L_0x00dc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "UNKNOWN addValues \""
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = "\""
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "KeyTimeCycles"
            android.util.Log.e(r2, r1)
            goto L_0x0008
        L_0x00f9:
            float r1 = r10.F
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.F
        L_0x0105:
            float r6 = r10.T
            int r7 = r10.R
            float r8 = r10.U
            r3.c(r4, r5, r6, r7, r8)
            goto L_0x0008
        L_0x0110:
            float r1 = r10.K
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.K
            goto L_0x0105
        L_0x011d:
            float r1 = r10.G
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.G
            goto L_0x0105
        L_0x012a:
            float r1 = r10.H
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.H
            goto L_0x0105
        L_0x0137:
            float r1 = r10.M
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.M
            goto L_0x0105
        L_0x0144:
            float r1 = r10.L
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.L
            goto L_0x0105
        L_0x0151:
            float r1 = r10.Q
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.Q
            goto L_0x0105
        L_0x015e:
            float r1 = r10.P
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.P
            goto L_0x0105
        L_0x016b:
            float r1 = r10.O
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.O
            goto L_0x0105
        L_0x0178:
            float r1 = r10.N
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.N
            goto L_0x0105
        L_0x0185:
            float r1 = r10.J
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.J
            goto L_0x0105
        L_0x0193:
            float r1 = r10.I
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L_0x0008
            int r4 = r10.f7027a
            float r5 = r10.I
            goto L_0x0105
        L_0x01a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.l.W(java.util.HashMap):void");
    }

    public void a(HashMap<String, d> hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    /* renamed from: b */
    public f clone() {
        return new l().c(this);
    }

    public f c(f fVar) {
        super.c(fVar);
        l lVar = (l) fVar;
        this.D = lVar.D;
        this.E = lVar.E;
        this.R = lVar.R;
        this.T = lVar.T;
        this.U = lVar.U;
        this.Q = lVar.Q;
        this.F = lVar.F;
        this.G = lVar.G;
        this.H = lVar.H;
        this.K = lVar.K;
        this.I = lVar.I;
        this.J = lVar.J;
        this.L = lVar.L;
        this.M = lVar.M;
        this.N = lVar.N;
        this.O = lVar.O;
        this.P = lVar.P;
        return this;
    }

    public void d(HashSet<String> hashSet) {
        if (!Float.isNaN(this.F)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.G)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.H)) {
            hashSet.add(f.f7009i);
        }
        if (!Float.isNaN(this.I)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.J)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.N)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.O)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.P)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.K)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.L)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.M)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.Q)) {
            hashSet.add("progress");
        }
        if (this.f7031e.size() > 0) {
            for (String str : this.f7031e.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void f(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, e.m.KeyTimeCycle));
    }

    public void i(HashMap<String, Integer> hashMap) {
        if (this.E != -1) {
            if (!Float.isNaN(this.F)) {
                hashMap.put("alpha", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.G)) {
                hashMap.put("elevation", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.H)) {
                hashMap.put(f.f7009i, Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.I)) {
                hashMap.put("rotationX", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.J)) {
                hashMap.put("rotationY", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.N)) {
                hashMap.put("translationX", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.O)) {
                hashMap.put("translationY", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.P)) {
                hashMap.put("translationZ", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.K)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.L)) {
                hashMap.put("scaleX", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.L)) {
                hashMap.put("scaleY", Integer.valueOf(this.E));
            }
            if (!Float.isNaN(this.Q)) {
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
            case 1532805160:
                if (str.equals("waveShape")) {
                    c10 = 16;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.Q = m(obj);
                return;
            case 1:
                this.D = obj.toString();
                return;
            case 2:
                this.I = m(obj);
                return;
            case 3:
                this.J = m(obj);
                return;
            case 4:
                this.N = m(obj);
                return;
            case 5:
                this.O = m(obj);
                return;
            case 6:
                this.P = m(obj);
                return;
            case 7:
                this.L = m(obj);
                return;
            case 8:
                this.M = m(obj);
                return;
            case 9:
                this.H = m(obj);
                return;
            case 10:
                this.G = m(obj);
                return;
            case 11:
                this.K = m(obj);
                return;
            case 12:
                this.F = m(obj);
                return;
            case 13:
                this.U = m(obj);
                return;
            case 14:
                this.T = m(obj);
                return;
            case 15:
                this.E = n(obj);
                return;
            case 16:
                if (obj instanceof Integer) {
                    this.R = n(obj);
                    return;
                }
                this.R = 7;
                this.S = obj.toString();
                return;
            default:
                return;
        }
    }
}
