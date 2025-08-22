package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.d;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.c;
import java.util.HashSet;
import java.util.LinkedHashMap;

class n implements Comparable<n> {
    public static final String D = "MotionPaths";
    public static final boolean E = false;
    static final int F = 1;
    static final int G = 2;
    static String[] H = {"position", "x", "y", "width", "height", "pathRotate"};
    int A = 0;
    double[] B = new double[18];
    double[] C = new double[18];

    /* renamed from: a  reason: collision with root package name */
    private float f7162a = 1.0f;

    /* renamed from: b  reason: collision with root package name */
    int f7163b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f7164c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7165d = false;

    /* renamed from: e  reason: collision with root package name */
    private float f7166e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    private float f7167f = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    private float f7168g = 0.0f;

    /* renamed from: h  reason: collision with root package name */
    public float f7169h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    private float f7170i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private float f7171j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    private float f7172k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    private float f7173l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    private float f7174m = 0.0f;

    /* renamed from: n  reason: collision with root package name */
    private float f7175n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    private float f7176o = 0.0f;

    /* renamed from: p  reason: collision with root package name */
    private d f7177p;

    /* renamed from: q  reason: collision with root package name */
    private int f7178q = 0;

    /* renamed from: r  reason: collision with root package name */
    private float f7179r;

    /* renamed from: s  reason: collision with root package name */
    private float f7180s;

    /* renamed from: t  reason: collision with root package name */
    private float f7181t;

    /* renamed from: u  reason: collision with root package name */
    private float f7182u;

    /* renamed from: v  reason: collision with root package name */
    private float f7183v;

    /* renamed from: w  reason: collision with root package name */
    private float f7184w = Float.NaN;

    /* renamed from: x  reason: collision with root package name */
    private float f7185x = Float.NaN;

    /* renamed from: y  reason: collision with root package name */
    private int f7186y = -1;

    /* renamed from: z  reason: collision with root package name */
    LinkedHashMap<String, ConstraintAttribute> f7187z = new LinkedHashMap<>();

    private boolean h(float f10, float f11) {
        return (Float.isNaN(f10) || Float.isNaN(f11)) ? Float.isNaN(f10) != Float.isNaN(f11) : Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:62:0x014b, code lost:
        r2.g(r9, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0167, code lost:
        r2.g(r9, r6);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.util.HashMap<java.lang.String, androidx.constraintlayout.motion.utils.d> r8, int r9) {
        /*
            r7 = this;
            java.util.Set r0 = r8.keySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01f2
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r8.get(r1)
            androidx.constraintlayout.motion.utils.d r2 = (androidx.constraintlayout.motion.utils.d) r2
            r1.hashCode()
            int r3 = r1.hashCode()
            r4 = 1
            r5 = -1
            switch(r3) {
                case -1249320806: goto L_0x00c9;
                case -1249320805: goto L_0x00be;
                case -1225497657: goto L_0x00b3;
                case -1225497656: goto L_0x00a8;
                case -1225497655: goto L_0x009d;
                case -1001078227: goto L_0x0092;
                case -908189618: goto L_0x0087;
                case -908189617: goto L_0x007c;
                case -760884510: goto L_0x006e;
                case -760884509: goto L_0x0060;
                case -40300674: goto L_0x0052;
                case -4379043: goto L_0x0044;
                case 37232917: goto L_0x0036;
                case 92909918: goto L_0x0028;
                default: goto L_0x0026;
            }
        L_0x0026:
            goto L_0x00d3
        L_0x0028:
            java.lang.String r3 = "alpha"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0032
            goto L_0x00d3
        L_0x0032:
            r5 = 13
            goto L_0x00d3
        L_0x0036:
            java.lang.String r3 = "transitionPathRotate"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0040
            goto L_0x00d3
        L_0x0040:
            r5 = 12
            goto L_0x00d3
        L_0x0044:
            java.lang.String r3 = "elevation"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x004e
            goto L_0x00d3
        L_0x004e:
            r5 = 11
            goto L_0x00d3
        L_0x0052:
            java.lang.String r3 = "rotation"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x005c
            goto L_0x00d3
        L_0x005c:
            r5 = 10
            goto L_0x00d3
        L_0x0060:
            java.lang.String r3 = "transformPivotY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x006a
            goto L_0x00d3
        L_0x006a:
            r5 = 9
            goto L_0x00d3
        L_0x006e:
            java.lang.String r3 = "transformPivotX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0078
            goto L_0x00d3
        L_0x0078:
            r5 = 8
            goto L_0x00d3
        L_0x007c:
            java.lang.String r3 = "scaleY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0085
            goto L_0x00d3
        L_0x0085:
            r5 = 7
            goto L_0x00d3
        L_0x0087:
            java.lang.String r3 = "scaleX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x0090
            goto L_0x00d3
        L_0x0090:
            r5 = 6
            goto L_0x00d3
        L_0x0092:
            java.lang.String r3 = "progress"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x009b
            goto L_0x00d3
        L_0x009b:
            r5 = 5
            goto L_0x00d3
        L_0x009d:
            java.lang.String r3 = "translationZ"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00a6
            goto L_0x00d3
        L_0x00a6:
            r5 = 4
            goto L_0x00d3
        L_0x00a8:
            java.lang.String r3 = "translationY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00b1
            goto L_0x00d3
        L_0x00b1:
            r5 = 3
            goto L_0x00d3
        L_0x00b3:
            java.lang.String r3 = "translationX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00bc
            goto L_0x00d3
        L_0x00bc:
            r5 = 2
            goto L_0x00d3
        L_0x00be:
            java.lang.String r3 = "rotationY"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00c7
            goto L_0x00d3
        L_0x00c7:
            r5 = r4
            goto L_0x00d3
        L_0x00c9:
            java.lang.String r3 = "rotationX"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L_0x00d2
            goto L_0x00d3
        L_0x00d2:
            r5 = 0
        L_0x00d3:
            r3 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            switch(r5) {
                case 0: goto L_0x01e4;
                case 1: goto L_0x01d8;
                case 2: goto L_0x01cc;
                case 3: goto L_0x01c0;
                case 4: goto L_0x01b4;
                case 5: goto L_0x01a8;
                case 6: goto L_0x019c;
                case 7: goto L_0x0190;
                case 8: goto L_0x0184;
                case 9: goto L_0x0178;
                case 10: goto L_0x016c;
                case 11: goto L_0x015c;
                case 12: goto L_0x0150;
                case 13: goto L_0x0140;
                default: goto L_0x00d9;
            }
        L_0x00d9:
            java.lang.String r3 = "CUSTOM"
            boolean r3 = r1.startsWith(r3)
            java.lang.String r5 = "MotionPaths"
            if (r3 == 0) goto L_0x012e
            java.lang.String r3 = ","
            java.lang.String[] r3 = r1.split(r3)
            r3 = r3[r4]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r4 = r7.f7187z
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto L_0x0008
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r4 = r7.f7187z
            java.lang.Object r3 = r4.get(r3)
            androidx.constraintlayout.widget.ConstraintAttribute r3 = (androidx.constraintlayout.widget.ConstraintAttribute) r3
            boolean r4 = r2 instanceof androidx.constraintlayout.motion.utils.d.b
            if (r4 == 0) goto L_0x0106
            androidx.constraintlayout.motion.utils.d$b r2 = (androidx.constraintlayout.motion.utils.d.b) r2
            r2.n(r9, r3)
            goto L_0x0008
        L_0x0106:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            java.lang.String r1 = " ViewSpline not a CustomSet frame = "
            r4.append(r1)
            r4.append(r9)
            java.lang.String r1 = ", value"
            r4.append(r1)
            float r1 = r3.k()
            r4.append(r1)
            r4.append(r2)
            java.lang.String r1 = r4.toString()
        L_0x0129:
            android.util.Log.e(r5, r1)
            goto L_0x0008
        L_0x012e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "UNKNOWN spline "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            goto L_0x0129
        L_0x0140:
            float r1 = r7.f7162a
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0149
            goto L_0x014b
        L_0x0149:
            float r3 = r7.f7162a
        L_0x014b:
            r2.g(r9, r3)
            goto L_0x0008
        L_0x0150:
            float r1 = r7.f7184w
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0159
            goto L_0x0167
        L_0x0159:
            float r6 = r7.f7184w
            goto L_0x0167
        L_0x015c:
            float r1 = r7.f7166e
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0165
            goto L_0x0167
        L_0x0165:
            float r6 = r7.f7166e
        L_0x0167:
            r2.g(r9, r6)
            goto L_0x0008
        L_0x016c:
            float r1 = r7.f7167f
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0175
            goto L_0x0167
        L_0x0175:
            float r6 = r7.f7167f
            goto L_0x0167
        L_0x0178:
            float r1 = r7.f7173l
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0181
            goto L_0x0167
        L_0x0181:
            float r6 = r7.f7173l
            goto L_0x0167
        L_0x0184:
            float r1 = r7.f7172k
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x018d
            goto L_0x0167
        L_0x018d:
            float r6 = r7.f7172k
            goto L_0x0167
        L_0x0190:
            float r1 = r7.f7171j
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x0199
            goto L_0x014b
        L_0x0199:
            float r3 = r7.f7171j
            goto L_0x014b
        L_0x019c:
            float r1 = r7.f7170i
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01a5
            goto L_0x014b
        L_0x01a5:
            float r3 = r7.f7170i
            goto L_0x014b
        L_0x01a8:
            float r1 = r7.f7185x
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01b1
            goto L_0x0167
        L_0x01b1:
            float r6 = r7.f7185x
            goto L_0x0167
        L_0x01b4:
            float r1 = r7.f7176o
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01bd
            goto L_0x0167
        L_0x01bd:
            float r6 = r7.f7176o
            goto L_0x0167
        L_0x01c0:
            float r1 = r7.f7175n
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01c9
            goto L_0x0167
        L_0x01c9:
            float r6 = r7.f7175n
            goto L_0x0167
        L_0x01cc:
            float r1 = r7.f7174m
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01d5
            goto L_0x0167
        L_0x01d5:
            float r6 = r7.f7174m
            goto L_0x0167
        L_0x01d8:
            float r1 = r7.f7169h
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01e1
            goto L_0x0167
        L_0x01e1:
            float r6 = r7.f7169h
            goto L_0x0167
        L_0x01e4:
            float r1 = r7.f7168g
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L_0x01ee
            goto L_0x0167
        L_0x01ee:
            float r6 = r7.f7168g
            goto L_0x0167
        L_0x01f2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.n.a(java.util.HashMap, int):void");
    }

    public void c(View view) {
        this.f7164c = view.getVisibility();
        this.f7162a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f7165d = false;
        this.f7166e = view.getElevation();
        this.f7167f = view.getRotation();
        this.f7168g = view.getRotationX();
        this.f7169h = view.getRotationY();
        this.f7170i = view.getScaleX();
        this.f7171j = view.getScaleY();
        this.f7172k = view.getPivotX();
        this.f7173l = view.getPivotY();
        this.f7174m = view.getTranslationX();
        this.f7175n = view.getTranslationY();
        this.f7176o = view.getTranslationZ();
    }

    public void e(c.a aVar) {
        c.d dVar = aVar.f7808c;
        int i10 = dVar.f7936c;
        this.f7163b = i10;
        int i11 = dVar.f7935b;
        this.f7164c = i11;
        this.f7162a = (i11 == 0 || i10 != 0) ? dVar.f7937d : 0.0f;
        c.e eVar = aVar.f7811f;
        this.f7165d = eVar.f7963m;
        this.f7166e = eVar.f7964n;
        this.f7167f = eVar.f7952b;
        this.f7168g = eVar.f7953c;
        this.f7169h = eVar.f7954d;
        this.f7170i = eVar.f7955e;
        this.f7171j = eVar.f7956f;
        this.f7172k = eVar.f7957g;
        this.f7173l = eVar.f7958h;
        this.f7174m = eVar.f7960j;
        this.f7175n = eVar.f7961k;
        this.f7176o = eVar.f7962l;
        this.f7177p = d.c(aVar.f7809d.f7923d);
        c.C0052c cVar = aVar.f7809d;
        this.f7184w = cVar.f7928i;
        this.f7178q = cVar.f7925f;
        this.f7186y = cVar.f7921b;
        this.f7185x = aVar.f7808c.f7938e;
        for (String next : aVar.f7812g.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f7812g.get(next);
            if (constraintAttribute.n()) {
                this.f7187z.put(next, constraintAttribute);
            }
        }
    }

    /* renamed from: g */
    public int compareTo(n nVar) {
        return Float.compare(this.f7179r, nVar.f7179r);
    }

    /* access modifiers changed from: package-private */
    public void j(n nVar, HashSet<String> hashSet) {
        if (h(this.f7162a, nVar.f7162a)) {
            hashSet.add("alpha");
        }
        if (h(this.f7166e, nVar.f7166e)) {
            hashSet.add("elevation");
        }
        int i10 = this.f7164c;
        int i11 = nVar.f7164c;
        if (i10 != i11 && this.f7163b == 0 && (i10 == 0 || i11 == 0)) {
            hashSet.add("alpha");
        }
        if (h(this.f7167f, nVar.f7167f)) {
            hashSet.add(f.f7009i);
        }
        if (!Float.isNaN(this.f7184w) || !Float.isNaN(nVar.f7184w)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f7185x) || !Float.isNaN(nVar.f7185x)) {
            hashSet.add("progress");
        }
        if (h(this.f7168g, nVar.f7168g)) {
            hashSet.add("rotationX");
        }
        if (h(this.f7169h, nVar.f7169h)) {
            hashSet.add("rotationY");
        }
        if (h(this.f7172k, nVar.f7172k)) {
            hashSet.add(f.f7012l);
        }
        if (h(this.f7173l, nVar.f7173l)) {
            hashSet.add(f.f7013m);
        }
        if (h(this.f7170i, nVar.f7170i)) {
            hashSet.add("scaleX");
        }
        if (h(this.f7171j, nVar.f7171j)) {
            hashSet.add("scaleY");
        }
        if (h(this.f7174m, nVar.f7174m)) {
            hashSet.add("translationX");
        }
        if (h(this.f7175n, nVar.f7175n)) {
            hashSet.add("translationY");
        }
        if (h(this.f7176o, nVar.f7176o)) {
            hashSet.add("translationZ");
        }
    }

    /* access modifiers changed from: package-private */
    public void k(n nVar, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | h(this.f7179r, nVar.f7179r);
        zArr[1] = zArr[1] | h(this.f7180s, nVar.f7180s);
        zArr[2] = zArr[2] | h(this.f7181t, nVar.f7181t);
        zArr[3] = zArr[3] | h(this.f7182u, nVar.f7182u);
        zArr[4] = h(this.f7183v, nVar.f7183v) | zArr[4];
    }

    /* access modifiers changed from: package-private */
    public void l(double[] dArr, int[] iArr) {
        float[] fArr = {this.f7179r, this.f7180s, this.f7181t, this.f7182u, this.f7183v, this.f7162a, this.f7166e, this.f7167f, this.f7168g, this.f7169h, this.f7170i, this.f7171j, this.f7172k, this.f7173l, this.f7174m, this.f7175n, this.f7176o, this.f7184w};
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 < 18) {
                dArr[i10] = (double) fArr[i11];
                i10++;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int m(String str, double[] dArr, int i10) {
        ConstraintAttribute constraintAttribute = this.f7187z.get(str);
        if (constraintAttribute.p() == 1) {
            dArr[i10] = (double) constraintAttribute.k();
            return 1;
        }
        int p10 = constraintAttribute.p();
        float[] fArr = new float[p10];
        constraintAttribute.l(fArr);
        int i11 = 0;
        while (i11 < p10) {
            dArr[i10] = (double) fArr[i11];
            i11++;
            i10++;
        }
        return p10;
    }

    /* access modifiers changed from: package-private */
    public int p(String str) {
        return this.f7187z.get(str).p();
    }

    /* access modifiers changed from: package-private */
    public boolean q(String str) {
        return this.f7187z.containsKey(str);
    }

    /* access modifiers changed from: package-private */
    public void r(float f10, float f11, float f12, float f13) {
        this.f7180s = f10;
        this.f7181t = f11;
        this.f7182u = f12;
        this.f7183v = f13;
    }

    public void s(Rect rect, View view, int i10, float f10) {
        float f11;
        r((float) rect.left, (float) rect.top, (float) rect.width(), (float) rect.height());
        c(view);
        this.f7172k = Float.NaN;
        this.f7173l = Float.NaN;
        if (i10 == 1) {
            f11 = f10 - 90.0f;
        } else if (i10 == 2) {
            f11 = f10 + 90.0f;
        } else {
            return;
        }
        this.f7167f = f11;
    }

    public void t(Rect rect, c cVar, int i10, int i11) {
        float f10;
        r((float) rect.left, (float) rect.top, (float) rect.width(), (float) rect.height());
        e(cVar.q0(i11));
        float f11 = 90.0f;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        return;
                    }
                }
            }
            f10 = this.f7167f + 90.0f;
            this.f7167f = f10;
            if (f10 > 180.0f) {
                f11 = 360.0f;
                this.f7167f = f10 - f11;
            }
            return;
        }
        f10 = this.f7167f;
        this.f7167f = f10 - f11;
    }

    public void u(View view) {
        r(view.getX(), view.getY(), (float) view.getWidth(), (float) view.getHeight());
        c(view);
    }
}
