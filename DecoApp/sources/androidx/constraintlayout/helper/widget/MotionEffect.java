package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.widget.e;

public class MotionEffect extends MotionHelper {
    public static final int A = 3;
    private static final int B = -1;

    /* renamed from: v  reason: collision with root package name */
    public static final String f6840v = "FadeMove";

    /* renamed from: w  reason: collision with root package name */
    public static final int f6841w = -1;

    /* renamed from: x  reason: collision with root package name */
    public static final int f6842x = 0;

    /* renamed from: y  reason: collision with root package name */
    public static final int f6843y = 1;

    /* renamed from: z  reason: collision with root package name */
    public static final int f6844z = 2;

    /* renamed from: n  reason: collision with root package name */
    private float f6845n = 0.1f;

    /* renamed from: o  reason: collision with root package name */
    private int f6846o = 49;

    /* renamed from: p  reason: collision with root package name */
    private int f6847p = 50;

    /* renamed from: q  reason: collision with root package name */
    private int f6848q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f6849r = 0;

    /* renamed from: s  reason: collision with root package name */
    private boolean f6850s = true;

    /* renamed from: t  reason: collision with root package name */
    private int f6851t = -1;

    /* renamed from: u  reason: collision with root package name */
    private int f6852u = -1;

    public MotionEffect(Context context) {
        super(context);
    }

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        J(context, attributeSet);
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        J(context, attributeSet);
    }

    private void J(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.MotionEffect);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.MotionEffect_motionEffect_start) {
                    int i11 = obtainStyledAttributes.getInt(index, this.f6846o);
                    this.f6846o = i11;
                    this.f6846o = Math.max(Math.min(i11, 99), 0);
                } else if (index == e.m.MotionEffect_motionEffect_end) {
                    int i12 = obtainStyledAttributes.getInt(index, this.f6847p);
                    this.f6847p = i12;
                    this.f6847p = Math.max(Math.min(i12, 99), 0);
                } else if (index == e.m.MotionEffect_motionEffect_translationX) {
                    this.f6848q = obtainStyledAttributes.getDimensionPixelOffset(index, this.f6848q);
                } else if (index == e.m.MotionEffect_motionEffect_translationY) {
                    this.f6849r = obtainStyledAttributes.getDimensionPixelOffset(index, this.f6849r);
                } else if (index == e.m.MotionEffect_motionEffect_alpha) {
                    this.f6845n = obtainStyledAttributes.getFloat(index, this.f6845n);
                } else if (index == e.m.MotionEffect_motionEffect_move) {
                    this.f6852u = obtainStyledAttributes.getInt(index, this.f6852u);
                } else if (index == e.m.MotionEffect_motionEffect_strict) {
                    this.f6850s = obtainStyledAttributes.getBoolean(index, this.f6850s);
                } else if (index == e.m.MotionEffect_motionEffect_viewTransition) {
                    this.f6851t = obtainStyledAttributes.getResourceId(index, this.f6851t);
                }
            }
            int i13 = this.f6846o;
            int i14 = this.f6847p;
            if (i13 == i14) {
                if (i13 > 0) {
                    this.f6846o = i13 - 1;
                } else {
                    this.f6847p = i14 + 1;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0186, code lost:
        if (r14 == 0.0f) goto L_0x0188;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x019a, code lost:
        if (r14 == 0.0f) goto L_0x0188;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01aa, code lost:
        if (r15 == 0.0f) goto L_0x0188;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01ba, code lost:
        if (r15 == 0.0f) goto L_0x0189;
     */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01c0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(androidx.constraintlayout.motion.widget.MotionLayout r22, java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r23) {
        /*
            r21 = this;
            r0 = r21
            r1 = r23
            android.view.ViewParent r2 = r21.getParent()
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            android.view.View[] r2 = r0.w(r2)
            if (r2 != 0) goto L_0x002b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = androidx.constraintlayout.motion.widget.c.f()
            r1.append(r2)
            java.lang.String r2 = " views = null"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FadeMove"
            android.util.Log.v(r2, r1)
            return
        L_0x002b:
            androidx.constraintlayout.motion.widget.g r3 = new androidx.constraintlayout.motion.widget.g
            r3.<init>()
            androidx.constraintlayout.motion.widget.g r4 = new androidx.constraintlayout.motion.widget.g
            r4.<init>()
            float r5 = r0.f6845n
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.String r6 = "alpha"
            r3.j(r6, r5)
            float r5 = r0.f6845n
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r4.j(r6, r5)
            int r5 = r0.f6846o
            r3.h(r5)
            int r5 = r0.f6847p
            r4.h(r5)
            androidx.constraintlayout.motion.widget.j r5 = new androidx.constraintlayout.motion.widget.j
            r5.<init>()
            int r6 = r0.f6846o
            r5.h(r6)
            r6 = 0
            r5.z(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.String r8 = "percentX"
            r5.j(r8, r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.String r9 = "percentY"
            r5.j(r9, r7)
            androidx.constraintlayout.motion.widget.j r7 = new androidx.constraintlayout.motion.widget.j
            r7.<init>()
            int r10 = r0.f6847p
            r7.h(r10)
            r7.z(r6)
            r10 = 1
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            r7.j(r8, r11)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            r7.j(r9, r8)
            int r8 = r0.f6848q
            r9 = 0
            if (r8 <= 0) goto L_0x00bc
            androidx.constraintlayout.motion.widget.g r8 = new androidx.constraintlayout.motion.widget.g
            r8.<init>()
            androidx.constraintlayout.motion.widget.g r11 = new androidx.constraintlayout.motion.widget.g
            r11.<init>()
            int r12 = r0.f6848q
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.String r13 = "translationX"
            r8.j(r13, r12)
            int r12 = r0.f6847p
            r8.h(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r6)
            r11.j(r13, r12)
            int r12 = r0.f6847p
            int r12 = r12 - r10
            r11.h(r12)
            goto L_0x00be
        L_0x00bc:
            r8 = r9
            r11 = r8
        L_0x00be:
            int r12 = r0.f6849r
            if (r12 <= 0) goto L_0x00ea
            androidx.constraintlayout.motion.widget.g r9 = new androidx.constraintlayout.motion.widget.g
            r9.<init>()
            androidx.constraintlayout.motion.widget.g r12 = new androidx.constraintlayout.motion.widget.g
            r12.<init>()
            int r13 = r0.f6849r
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.String r14 = "translationY"
            r9.j(r14, r13)
            int r13 = r0.f6847p
            r9.h(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r6)
            r12.j(r14, r13)
            int r13 = r0.f6847p
            int r13 = r13 - r10
            r12.h(r13)
            goto L_0x00eb
        L_0x00ea:
            r12 = r9
        L_0x00eb:
            int r13 = r0.f6852u
            r15 = -1
            r17 = 0
            if (r13 != r15) goto L_0x0154
            r13 = 4
            int[] r15 = new int[r13]
            r13 = r6
        L_0x00f6:
            int r14 = r2.length
            if (r13 >= r14) goto L_0x0143
            r14 = r2[r13]
            java.lang.Object r14 = r1.get(r14)
            androidx.constraintlayout.motion.widget.o r14 = (androidx.constraintlayout.motion.widget.o) r14
            if (r14 != 0) goto L_0x0104
            goto L_0x0140
        L_0x0104:
            float r19 = r14.t()
            float r20 = r14.G()
            float r19 = r19 - r20
            float r20 = r14.u()
            float r14 = r14.H()
            float r20 = r20 - r14
            int r14 = (r20 > r17 ? 1 : (r20 == r17 ? 0 : -1))
            if (r14 >= 0) goto L_0x0121
            r14 = r15[r10]
            int r14 = r14 + r10
            r15[r10] = r14
        L_0x0121:
            int r14 = (r20 > r17 ? 1 : (r20 == r17 ? 0 : -1))
            if (r14 <= 0) goto L_0x012a
            r14 = r15[r6]
            int r14 = r14 + r10
            r15[r6] = r14
        L_0x012a:
            int r14 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r14 <= 0) goto L_0x0135
            r14 = 3
            r18 = r15[r14]
            int r18 = r18 + 1
            r15[r14] = r18
        L_0x0135:
            int r14 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r14 >= 0) goto L_0x0140
            r14 = 2
            r16 = r15[r14]
            int r16 = r16 + 1
            r15[r14] = r16
        L_0x0140:
            int r13 = r13 + 1
            goto L_0x00f6
        L_0x0143:
            r13 = r15[r6]
            r14 = r13
            r13 = r6
            r6 = r10
        L_0x0148:
            r10 = 4
            if (r6 >= r10) goto L_0x0154
            r10 = r15[r6]
            if (r14 >= r10) goto L_0x0151
            r13 = r6
            r14 = r10
        L_0x0151:
            int r6 = r6 + 1
            goto L_0x0148
        L_0x0154:
            r6 = 0
        L_0x0155:
            int r10 = r2.length
            if (r6 >= r10) goto L_0x01f3
            r10 = r2[r6]
            java.lang.Object r10 = r1.get(r10)
            androidx.constraintlayout.motion.widget.o r10 = (androidx.constraintlayout.motion.widget.o) r10
            if (r10 != 0) goto L_0x0167
        L_0x0162:
            r1 = r22
            r15 = -1
            goto L_0x01ed
        L_0x0167:
            float r14 = r10.t()
            float r15 = r10.G()
            float r14 = r14 - r15
            float r15 = r10.u()
            float r20 = r10.H()
            float r15 = r15 - r20
            if (r13 != 0) goto L_0x018d
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 <= 0) goto L_0x018b
            boolean r15 = r0.f6850s
            if (r15 == 0) goto L_0x0188
            int r14 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r14 != 0) goto L_0x018b
        L_0x0188:
            r1 = 3
        L_0x0189:
            r14 = 0
            goto L_0x01be
        L_0x018b:
            r1 = 3
            goto L_0x01bd
        L_0x018d:
            r1 = 1
            if (r13 != r1) goto L_0x019d
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L_0x018b
            boolean r15 = r0.f6850s
            if (r15 == 0) goto L_0x0188
            int r14 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r14 != 0) goto L_0x018b
            goto L_0x0188
        L_0x019d:
            r1 = 2
            if (r13 != r1) goto L_0x01ad
            int r14 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r14 >= 0) goto L_0x018b
            boolean r14 = r0.f6850s
            if (r14 == 0) goto L_0x0188
            int r14 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r14 != 0) goto L_0x018b
            goto L_0x0188
        L_0x01ad:
            r1 = 3
            if (r13 != r1) goto L_0x01bd
            int r14 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r14 <= 0) goto L_0x01bd
            boolean r14 = r0.f6850s
            if (r14 == 0) goto L_0x0189
            int r14 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r14 != 0) goto L_0x01bd
            goto L_0x0189
        L_0x01bd:
            r14 = 1
        L_0x01be:
            if (r14 == 0) goto L_0x0162
            int r14 = r0.f6851t
            r15 = -1
            if (r14 != r15) goto L_0x01e8
            r10.a(r3)
            r10.a(r4)
            r10.a(r5)
            r10.a(r7)
            int r14 = r0.f6848q
            if (r14 <= 0) goto L_0x01db
            r10.a(r8)
            r10.a(r11)
        L_0x01db:
            int r14 = r0.f6849r
            if (r14 <= 0) goto L_0x01e5
            r10.a(r9)
            r10.a(r12)
        L_0x01e5:
            r1 = r22
            goto L_0x01ed
        L_0x01e8:
            r1 = r22
            r1.f0(r14, r10)
        L_0x01ed:
            int r6 = r6 + 1
            r1 = r23
            goto L_0x0155
        L_0x01f3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.MotionEffect.c(androidx.constraintlayout.motion.widget.MotionLayout, java.util.HashMap):void");
    }

    public boolean k() {
        return true;
    }
}
