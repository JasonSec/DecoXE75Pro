package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.d;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.e;
import androidx.constraintlayout.widget.g;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class s {
    private static final int A = -1;
    private static final int B = -2;
    public static final int C = -1;
    public static final int D = 0;
    public static final int E = 1;
    public static final int F = 2;
    private static final String G = "MotionScene";
    private static final String H = "Transition";
    private static final String I = "OnSwipe";
    private static final String J = "OnClick";
    private static final String K = "StateSet";
    private static final String L = "Include";
    private static final String M = "include";
    private static final String N = "KeyFrameSet";
    private static final String O = "ConstraintSet";
    private static final String P = "ViewTransition";
    static final int Q = 0;
    static final int R = 1;
    static final int S = 2;
    static final int T = 3;
    static final int U = 4;
    static final int V = 5;
    static final int W = 6;

    /* renamed from: v  reason: collision with root package name */
    private static final String f7255v = "MotionScene";

    /* renamed from: w  reason: collision with root package name */
    private static final boolean f7256w = false;

    /* renamed from: x  reason: collision with root package name */
    private static final int f7257x = 8;

    /* renamed from: y  reason: collision with root package name */
    static final int f7258y = 0;

    /* renamed from: z  reason: collision with root package name */
    static final int f7259z = 1;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final MotionLayout f7260a;

    /* renamed from: b  reason: collision with root package name */
    g f7261b = null;

    /* renamed from: c  reason: collision with root package name */
    b f7262c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7263d = false;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<b> f7264e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private b f7265f = null;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<b> f7266g = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public SparseArray<c> f7267h = new SparseArray<>();

    /* renamed from: i  reason: collision with root package name */
    private HashMap<String, Integer> f7268i = new HashMap<>();

    /* renamed from: j  reason: collision with root package name */
    private SparseIntArray f7269j = new SparseIntArray();

    /* renamed from: k  reason: collision with root package name */
    private boolean f7270k = false;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f7271l = 400;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public int f7272m = 0;

    /* renamed from: n  reason: collision with root package name */
    private MotionEvent f7273n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f7274o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f7275p = false;

    /* renamed from: q  reason: collision with root package name */
    private MotionLayout.i f7276q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f7277r;

    /* renamed from: s  reason: collision with root package name */
    final a0 f7278s;

    /* renamed from: t  reason: collision with root package name */
    float f7279t;

    /* renamed from: u  reason: collision with root package name */
    float f7280u;

    class a implements Interpolator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f7281a;

        a(s sVar, d dVar) {
            this.f7281a = dVar;
        }

        public float getInterpolation(float f10) {
            return (float) this.f7281a.a((double) f10);
        }
    }

    public static class b {
        public static final int A = -2;
        public static final int B = -1;
        public static final int C = 0;
        public static final int D = 1;
        public static final int E = 2;
        public static final int F = 3;
        public static final int G = 4;
        public static final int H = 5;
        public static final int I = 6;

        /* renamed from: s  reason: collision with root package name */
        public static final int f7282s = 0;

        /* renamed from: t  reason: collision with root package name */
        public static final int f7283t = 1;

        /* renamed from: u  reason: collision with root package name */
        public static final int f7284u = 2;

        /* renamed from: v  reason: collision with root package name */
        public static final int f7285v = 3;

        /* renamed from: w  reason: collision with root package name */
        public static final int f7286w = 4;

        /* renamed from: x  reason: collision with root package name */
        static final int f7287x = 1;

        /* renamed from: y  reason: collision with root package name */
        static final int f7288y = 2;

        /* renamed from: z  reason: collision with root package name */
        static final int f7289z = 4;
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f7290a = -1;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f7291b = false;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f7292c = -1;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f7293d = -1;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f7294e = 0;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public String f7295f = null;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f7296g = -1;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public int f7297h = 400;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public float f7298i = 0.0f;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public final s f7299j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public ArrayList<i> f7300k = new ArrayList<>();
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public v f7301l = null;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public ArrayList<a> f7302m = new ArrayList<>();
        /* access modifiers changed from: private */

        /* renamed from: n  reason: collision with root package name */
        public int f7303n = 0;
        /* access modifiers changed from: private */

        /* renamed from: o  reason: collision with root package name */
        public boolean f7304o = false;
        /* access modifiers changed from: private */

        /* renamed from: p  reason: collision with root package name */
        public int f7305p = -1;

        /* renamed from: q  reason: collision with root package name */
        private int f7306q = 0;

        /* renamed from: r  reason: collision with root package name */
        private int f7307r = 0;

        public static class a implements View.OnClickListener {

            /* renamed from: e  reason: collision with root package name */
            public static final int f7308e = 1;

            /* renamed from: f  reason: collision with root package name */
            public static final int f7309f = 17;

            /* renamed from: g  reason: collision with root package name */
            public static final int f7310g = 16;

            /* renamed from: h  reason: collision with root package name */
            public static final int f7311h = 256;

            /* renamed from: i  reason: collision with root package name */
            public static final int f7312i = 4096;

            /* renamed from: a  reason: collision with root package name */
            private final b f7313a;

            /* renamed from: b  reason: collision with root package name */
            int f7314b;

            /* renamed from: c  reason: collision with root package name */
            int f7315c;

            /* renamed from: d  reason: collision with root package name */
            private sb.c f7316d;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.f7314b = -1;
                this.f7315c = 17;
                this.f7313a = bVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.m.OnClick);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = obtainStyledAttributes.getIndex(i10);
                    if (index == e.m.OnClick_targetId) {
                        this.f7314b = obtainStyledAttributes.getResourceId(index, this.f7314b);
                    } else if (index == e.m.OnClick_clickAction) {
                        this.f7315c = obtainStyledAttributes.getInt(index, this.f7315c);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            public a(b bVar, int i10, int i11) {
                this.f7313a = bVar;
                this.f7314b = i10;
                this.f7315c = i11;
            }

            public void a(MotionLayout motionLayout, int i10, b bVar) {
                int i11 = this.f7314b;
                View view = motionLayout;
                if (i11 != -1) {
                    view = motionLayout.findViewById(i11);
                }
                if (view == null) {
                    Log.e(v.d.f6191a, "OnClick could not find id " + this.f7314b);
                    return;
                }
                int c10 = bVar.f7293d;
                int a10 = bVar.f7292c;
                if (c10 == -1) {
                    view.setOnClickListener(this);
                    return;
                }
                int i12 = this.f7315c;
                boolean z10 = false;
                boolean z11 = ((i12 & 1) != 0 && i10 == c10) | ((i12 & 1) != 0 && i10 == c10) | ((i12 & 256) != 0 && i10 == c10) | ((i12 & 16) != 0 && i10 == a10);
                if ((i12 & 4096) != 0 && i10 == a10) {
                    z10 = true;
                }
                if (z11 || z10) {
                    view.setOnClickListener(this);
                }
            }

            /* access modifiers changed from: package-private */
            public boolean b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.f7313a;
                if (bVar2 == bVar) {
                    return true;
                }
                int a10 = bVar2.f7292c;
                int c10 = this.f7313a.f7293d;
                int i10 = motionLayout.P;
                return c10 == -1 ? i10 != a10 : i10 == c10 || i10 == a10;
            }

            public void c(MotionLayout motionLayout) {
                int i10 = this.f7314b;
                if (i10 != -1) {
                    View findViewById = motionLayout.findViewById(i10);
                    if (findViewById == null) {
                        Log.e(v.d.f6191a, " (*)  could not find id " + this.f7314b);
                        return;
                    }
                    findViewById.setOnClickListener((View.OnClickListener) null);
                }
            }

            /* JADX WARNING: Removed duplicated region for block: B:45:0x00c3  */
            /* JADX WARNING: Removed duplicated region for block: B:62:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void onClick(android.view.View r8) {
                /*
                    r7 = this;
                    sb.c r0 = r7.f7316d
                    if (r0 != 0) goto L_0x000b
                    sb.c r0 = new sb.c
                    r0.<init>()
                    r7.f7316d = r0
                L_0x000b:
                    r0 = 1
                    java.lang.Object[] r1 = new java.lang.Object[r0]
                    r2 = 0
                    r1[r2] = r8
                    java.lang.String r8 = "androidx/constraintlayout/motion/widget/MotionScene$Transition$TransitionOnClick"
                    java.lang.String r3 = "onClick"
                    sb.d r8 = sb.d.b(r8, r3, r1)
                    sb.c r1 = r7.f7316d
                    boolean r8 = r1.b(r8)
                    if (r8 == 0) goto L_0x0022
                    return
                L_0x0022:
                    androidx.constraintlayout.motion.widget.s$b r8 = r7.f7313a
                    androidx.constraintlayout.motion.widget.s r8 = r8.f7299j
                    androidx.constraintlayout.motion.widget.MotionLayout r8 = r8.f7260a
                    boolean r1 = r8.L0()
                    if (r1 != 0) goto L_0x0033
                    return
                L_0x0033:
                    androidx.constraintlayout.motion.widget.s$b r1 = r7.f7313a
                    int r1 = r1.f7293d
                    r3 = -1
                    if (r1 != r3) goto L_0x006c
                    int r0 = r8.getCurrentState()
                    if (r0 != r3) goto L_0x004c
                    androidx.constraintlayout.motion.widget.s$b r0 = r7.f7313a
                    int r0 = r0.f7292c
                    r8.e1(r0)
                    return
                L_0x004c:
                    androidx.constraintlayout.motion.widget.s$b r1 = new androidx.constraintlayout.motion.widget.s$b
                    androidx.constraintlayout.motion.widget.s$b r2 = r7.f7313a
                    androidx.constraintlayout.motion.widget.s r2 = r2.f7299j
                    androidx.constraintlayout.motion.widget.s$b r3 = r7.f7313a
                    r1.<init>(r2, r3)
                    int unused = r1.f7293d = r0
                    androidx.constraintlayout.motion.widget.s$b r0 = r7.f7313a
                    int r0 = r0.f7292c
                    int unused = r1.f7292c = r0
                    r8.setTransition((androidx.constraintlayout.motion.widget.s.b) r1)
                    r8.b1()
                    return
                L_0x006c:
                    androidx.constraintlayout.motion.widget.s$b r1 = r7.f7313a
                    androidx.constraintlayout.motion.widget.s r1 = r1.f7299j
                    androidx.constraintlayout.motion.widget.s$b r1 = r1.f7262c
                    int r3 = r7.f7315c
                    r4 = r3 & 1
                    if (r4 != 0) goto L_0x0081
                    r4 = r3 & 256(0x100, float:3.59E-43)
                    if (r4 == 0) goto L_0x007f
                    goto L_0x0081
                L_0x007f:
                    r4 = r2
                    goto L_0x0082
                L_0x0081:
                    r4 = r0
                L_0x0082:
                    r5 = r3 & 16
                    if (r5 != 0) goto L_0x008d
                    r3 = r3 & 4096(0x1000, float:5.74E-42)
                    if (r3 == 0) goto L_0x008b
                    goto L_0x008d
                L_0x008b:
                    r3 = r2
                    goto L_0x008e
                L_0x008d:
                    r3 = r0
                L_0x008e:
                    if (r4 == 0) goto L_0x0094
                    if (r3 == 0) goto L_0x0094
                    r5 = r0
                    goto L_0x0095
                L_0x0094:
                    r5 = r2
                L_0x0095:
                    if (r5 == 0) goto L_0x00bc
                    androidx.constraintlayout.motion.widget.s$b r5 = r7.f7313a
                    androidx.constraintlayout.motion.widget.s r5 = r5.f7299j
                    androidx.constraintlayout.motion.widget.s$b r5 = r5.f7262c
                    androidx.constraintlayout.motion.widget.s$b r6 = r7.f7313a
                    if (r5 == r6) goto L_0x00a6
                    r8.setTransition((androidx.constraintlayout.motion.widget.s.b) r6)
                L_0x00a6:
                    int r5 = r8.getCurrentState()
                    int r6 = r8.getEndState()
                    if (r5 == r6) goto L_0x00bd
                    float r5 = r8.getProgress()
                    r6 = 1056964608(0x3f000000, float:0.5)
                    int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                    if (r5 <= 0) goto L_0x00bb
                    goto L_0x00bd
                L_0x00bb:
                    r3 = r2
                L_0x00bc:
                    r2 = r4
                L_0x00bd:
                    boolean r1 = r7.b(r1, r8)
                    if (r1 == 0) goto L_0x0106
                    if (r2 == 0) goto L_0x00d3
                    int r1 = r7.f7315c
                    r0 = r0 & r1
                    if (r0 == 0) goto L_0x00d3
                    androidx.constraintlayout.motion.widget.s$b r0 = r7.f7313a
                    r8.setTransition((androidx.constraintlayout.motion.widget.s.b) r0)
                    r8.b1()
                    goto L_0x0106
                L_0x00d3:
                    if (r3 == 0) goto L_0x00e4
                    int r0 = r7.f7315c
                    r0 = r0 & 16
                    if (r0 == 0) goto L_0x00e4
                    androidx.constraintlayout.motion.widget.s$b r0 = r7.f7313a
                    r8.setTransition((androidx.constraintlayout.motion.widget.s.b) r0)
                    r8.d1()
                    goto L_0x0106
                L_0x00e4:
                    if (r2 == 0) goto L_0x00f7
                    int r0 = r7.f7315c
                    r0 = r0 & 256(0x100, float:3.59E-43)
                    if (r0 == 0) goto L_0x00f7
                    androidx.constraintlayout.motion.widget.s$b r0 = r7.f7313a
                    r8.setTransition((androidx.constraintlayout.motion.widget.s.b) r0)
                    r0 = 1065353216(0x3f800000, float:1.0)
                L_0x00f3:
                    r8.setProgress(r0)
                    goto L_0x0106
                L_0x00f7:
                    if (r3 == 0) goto L_0x0106
                    int r0 = r7.f7315c
                    r0 = r0 & 4096(0x1000, float:5.74E-42)
                    if (r0 == 0) goto L_0x0106
                    androidx.constraintlayout.motion.widget.s$b r0 = r7.f7313a
                    r8.setTransition((androidx.constraintlayout.motion.widget.s.b) r0)
                    r0 = 0
                    goto L_0x00f3
                L_0x0106:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.s.b.a.onClick(android.view.View):void");
            }
        }

        public b(int i10, s sVar, int i11, int i12) {
            this.f7290a = i10;
            this.f7299j = sVar;
            this.f7293d = i11;
            this.f7292c = i12;
            this.f7297h = sVar.f7271l;
            this.f7306q = sVar.f7272m;
        }

        b(s sVar, Context context, XmlPullParser xmlPullParser) {
            this.f7297h = sVar.f7271l;
            this.f7306q = sVar.f7272m;
            this.f7299j = sVar;
            y(sVar, context, Xml.asAttributeSet(xmlPullParser));
        }

        b(s sVar, b bVar) {
            this.f7299j = sVar;
            this.f7297h = sVar.f7271l;
            if (bVar != null) {
                this.f7305p = bVar.f7305p;
                this.f7294e = bVar.f7294e;
                this.f7295f = bVar.f7295f;
                this.f7296g = bVar.f7296g;
                this.f7297h = bVar.f7297h;
                this.f7300k = bVar.f7300k;
                this.f7298i = bVar.f7298i;
                this.f7306q = bVar.f7306q;
            }
        }

        private void x(s sVar, Context context, TypedArray typedArray) {
            c cVar;
            SparseArray b10;
            int i10;
            int indexCount = typedArray.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArray.getIndex(i11);
                if (index == e.m.Transition_constraintSetEnd) {
                    this.f7292c = typedArray.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f7292c);
                    if ("layout".equals(resourceTypeName)) {
                        cVar = new c();
                        cVar.w0(context, this.f7292c);
                        b10 = sVar.f7267h;
                        i10 = this.f7292c;
                    } else {
                        if ("xml".equals(resourceTypeName)) {
                            this.f7292c = sVar.a0(context, this.f7292c);
                        }
                    }
                } else {
                    if (index == e.m.Transition_constraintSetStart) {
                        this.f7293d = typedArray.getResourceId(index, this.f7293d);
                        String resourceTypeName2 = context.getResources().getResourceTypeName(this.f7293d);
                        if ("layout".equals(resourceTypeName2)) {
                            cVar = new c();
                            cVar.w0(context, this.f7293d);
                            b10 = sVar.f7267h;
                            i10 = this.f7293d;
                        } else if ("xml".equals(resourceTypeName2)) {
                            this.f7293d = sVar.a0(context, this.f7293d);
                        }
                    } else if (index == e.m.Transition_motionInterpolator) {
                        int i12 = typedArray.peekValue(index).type;
                        if (i12 == 1) {
                            int resourceId = typedArray.getResourceId(index, -1);
                            this.f7296g = resourceId;
                            if (resourceId == -1) {
                            }
                        } else if (i12 == 3) {
                            String string = typedArray.getString(index);
                            this.f7295f = string;
                            if (string != null) {
                                if (string.indexOf(com.tplink.tpm5.component.more.wan.b.K) > 0) {
                                    this.f7296g = typedArray.getResourceId(index, -1);
                                } else {
                                    this.f7294e = -1;
                                }
                            }
                        } else {
                            this.f7294e = typedArray.getInteger(index, this.f7294e);
                        }
                        this.f7294e = -2;
                    } else if (index == e.m.Transition_duration) {
                        int i13 = typedArray.getInt(index, this.f7297h);
                        this.f7297h = i13;
                        if (i13 < 8) {
                            this.f7297h = 8;
                        }
                    } else if (index == e.m.Transition_staggered) {
                        this.f7298i = typedArray.getFloat(index, this.f7298i);
                    } else if (index == e.m.Transition_autoTransition) {
                        this.f7303n = typedArray.getInteger(index, this.f7303n);
                    } else if (index == e.m.Transition_android_id) {
                        this.f7290a = typedArray.getResourceId(index, this.f7290a);
                    } else if (index == e.m.Transition_transitionDisable) {
                        this.f7304o = typedArray.getBoolean(index, this.f7304o);
                    } else if (index == e.m.Transition_pathMotionArc) {
                        this.f7305p = typedArray.getInteger(index, -1);
                    } else if (index == e.m.Transition_layoutDuringTransition) {
                        this.f7306q = typedArray.getInteger(index, 0);
                    } else if (index == e.m.Transition_transitionFlags) {
                        this.f7307r = typedArray.getInteger(index, 0);
                    }
                }
                b10.append(i10, cVar);
            }
            if (this.f7293d == -1) {
                this.f7291b = true;
            }
        }

        private void y(s sVar, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.Transition);
            x(sVar, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        public int A() {
            return this.f7297h;
        }

        public int B() {
            return this.f7292c;
        }

        public int C() {
            return this.f7290a;
        }

        public List<i> D() {
            return this.f7300k;
        }

        public int E() {
            return this.f7306q;
        }

        public List<a> F() {
            return this.f7302m;
        }

        public int G() {
            return this.f7305p;
        }

        public float H() {
            return this.f7298i;
        }

        public int I() {
            return this.f7293d;
        }

        public v J() {
            return this.f7301l;
        }

        public boolean K() {
            return !this.f7304o;
        }

        public boolean L(int i10) {
            return (i10 & this.f7307r) != 0;
        }

        public void M(int i10) {
            a aVar;
            Iterator<a> it2 = this.f7302m.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    aVar = null;
                    break;
                }
                aVar = it2.next();
                if (aVar.f7314b == i10) {
                    break;
                }
            }
            if (aVar != null) {
                this.f7302m.remove(aVar);
            }
        }

        public void N(int i10) {
            this.f7303n = i10;
        }

        public void O(int i10) {
            this.f7297h = Math.max(i10, 8);
        }

        public void P(boolean z10) {
            Q(z10);
        }

        public void Q(boolean z10) {
            this.f7304o = !z10;
        }

        public void R(int i10, String str, int i11) {
            this.f7294e = i10;
            this.f7295f = str;
            this.f7296g = i11;
        }

        public void S(int i10) {
            this.f7306q = i10;
        }

        public void T(t tVar) {
            this.f7301l = tVar == null ? null : new v(this.f7299j.f7260a, tVar);
        }

        public void U(int i10) {
            v J = J();
            if (J != null) {
                J.F(i10);
            }
        }

        public void V(int i10) {
            this.f7305p = i10;
        }

        public void W(float f10) {
            this.f7298i = f10;
        }

        public void X(int i10) {
            this.f7307r = i10;
        }

        public void t(i iVar) {
            this.f7300k.add(iVar);
        }

        public void u(int i10, int i11) {
            Iterator<a> it2 = this.f7302m.iterator();
            while (it2.hasNext()) {
                a next = it2.next();
                if (next.f7314b == i10) {
                    next.f7315c = i11;
                    return;
                }
            }
            this.f7302m.add(new a(this, i10, i11));
        }

        public void v(Context context, XmlPullParser xmlPullParser) {
            this.f7302m.add(new a(context, this, xmlPullParser));
        }

        public String w(Context context) {
            String resourceEntryName = this.f7293d == -1 ? "null" : context.getResources().getResourceEntryName(this.f7293d);
            if (this.f7292c == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.f7292c);
        }

        public int z() {
            return this.f7303n;
        }
    }

    s(Context context, MotionLayout motionLayout, int i10) {
        this.f7260a = motionLayout;
        this.f7278s = new a0(motionLayout);
        V(context, i10);
        SparseArray<c> sparseArray = this.f7267h;
        int i11 = e.g.motion_base;
        sparseArray.put(i11, new c());
        this.f7268i.put("motion_base", Integer.valueOf(i11));
    }

    public s(MotionLayout motionLayout) {
        this.f7260a = motionLayout;
        this.f7278s = new a0(motionLayout);
    }

    static String A(Context context, int i10, XmlPullParser xmlPullParser) {
        return ".(" + c.i(context, i10) + ".xml:" + xmlPullParser.getLineNumber() + ") \"" + xmlPullParser.getName() + "\"";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.e(r3, -1, -1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int G(int r3) {
        /*
            r2 = this;
            androidx.constraintlayout.widget.g r0 = r2.f7261b
            if (r0 == 0) goto L_0x000c
            r1 = -1
            int r0 = r0.e(r3, r1, r1)
            if (r0 == r1) goto L_0x000c
            return r0
        L_0x000c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.s.G(int):int");
    }

    private boolean R(int i10) {
        int i11 = this.f7269j.get(i10);
        int size = this.f7269j.size();
        while (i11 > 0) {
            if (i11 == i10) {
                return true;
            }
            int i12 = size - 1;
            if (size < 0) {
                return true;
            }
            i11 = this.f7269j.get(i11);
            size = i12;
        }
        return false;
    }

    private boolean T() {
        return this.f7276q != null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void V(android.content.Context r9, int r10) {
        /*
            r8 = this;
            android.content.res.Resources r0 = r9.getResources()
            android.content.res.XmlResourceParser r0 = r0.getXml(r10)
            int r1 = r0.getEventType()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r2 = 0
        L_0x000d:
            r3 = 1
            if (r1 == r3) goto L_0x0173
            if (r1 == 0) goto L_0x0161
            r4 = 2
            if (r1 == r4) goto L_0x0017
            goto L_0x0164
        L_0x0017:
            java.lang.String r1 = r0.getName()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            boolean r5 = r8.f7270k     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r5 == 0) goto L_0x0035
            java.io.PrintStream r5 = java.lang.System.out     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r6.<init>()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.String r7 = "parsing = "
            r6.append(r7)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r6.append(r1)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.String r6 = r6.toString()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r5.println(r6)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
        L_0x0035:
            int r5 = r1.hashCode()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.String r6 = "MotionScene"
            r7 = -1
            switch(r5) {
                case -1349929691: goto L_0x009a;
                case -1239391468: goto L_0x008f;
                case -687739768: goto L_0x0085;
                case 61998586: goto L_0x007a;
                case 269306229: goto L_0x0071;
                case 312750793: goto L_0x0067;
                case 327855227: goto L_0x005d;
                case 793277014: goto L_0x0055;
                case 1382829617: goto L_0x004b;
                case 1942574248: goto L_0x0041;
                default: goto L_0x003f;
            }
        L_0x003f:
            goto L_0x00a4
        L_0x0041:
            java.lang.String r3 = "include"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            r3 = 6
            goto L_0x00a5
        L_0x004b:
            java.lang.String r3 = "StateSet"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            r3 = 4
            goto L_0x00a5
        L_0x0055:
            boolean r1 = r1.equals(r6)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            r3 = 0
            goto L_0x00a5
        L_0x005d:
            java.lang.String r3 = "OnSwipe"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            r3 = r4
            goto L_0x00a5
        L_0x0067:
            java.lang.String r3 = "OnClick"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            r3 = 3
            goto L_0x00a5
        L_0x0071:
            java.lang.String r4 = "Transition"
            boolean r1 = r1.equals(r4)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            goto L_0x00a5
        L_0x007a:
            java.lang.String r3 = "ViewTransition"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            r3 = 9
            goto L_0x00a5
        L_0x0085:
            java.lang.String r3 = "Include"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            r3 = 7
            goto L_0x00a5
        L_0x008f:
            java.lang.String r3 = "KeyFrameSet"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            r3 = 8
            goto L_0x00a5
        L_0x009a:
            java.lang.String r3 = "ConstraintSet"
            boolean r1 = r1.equals(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x00a4
            r3 = 5
            goto L_0x00a5
        L_0x00a4:
            r3 = r7
        L_0x00a5:
            switch(r3) {
                case 0: goto L_0x015d;
                case 1: goto L_0x011c;
                case 2: goto L_0x00e0;
                case 3: goto L_0x00d9;
                case 4: goto L_0x00d0;
                case 5: goto L_0x00cb;
                case 6: goto L_0x00c6;
                case 7: goto L_0x00c6;
                case 8: goto L_0x00b6;
                case 9: goto L_0x00aa;
                default: goto L_0x00a8;
            }     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
        L_0x00a8:
            goto L_0x0164
        L_0x00aa:
            androidx.constraintlayout.motion.widget.z r1 = new androidx.constraintlayout.motion.widget.z     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r1.<init>(r9, r0)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            androidx.constraintlayout.motion.widget.a0 r3 = r8.f7278s     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r3.b(r1)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0164
        L_0x00b6:
            androidx.constraintlayout.motion.widget.i r1 = new androidx.constraintlayout.motion.widget.i     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r1.<init>(r9, r0)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r2 == 0) goto L_0x0164
            java.util.ArrayList r3 = r2.f7300k     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r3.add(r1)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0164
        L_0x00c6:
            r8.b0(r9, r0)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0164
        L_0x00cb:
            r8.Z(r9, r0)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0164
        L_0x00d0:
            androidx.constraintlayout.widget.g r1 = new androidx.constraintlayout.widget.g     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r1.<init>(r9, r0)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r8.f7261b = r1     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0164
        L_0x00d9:
            if (r2 == 0) goto L_0x0164
            r2.v(r9, r0)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0164
        L_0x00e0:
            if (r2 != 0) goto L_0x010f
            android.content.res.Resources r1 = r9.getResources()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.String r1 = r1.getResourceEntryName(r10)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            int r3 = r0.getLineNumber()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r4.<init>()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.String r5 = " OnSwipe ("
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r4.append(r1)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.String r1 = ".xml:"
            r4.append(r1)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r4.append(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.String r1 = ")"
            r4.append(r1)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            java.lang.String r1 = r4.toString()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            android.util.Log.v(r6, r1)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
        L_0x010f:
            if (r2 == 0) goto L_0x0164
            androidx.constraintlayout.motion.widget.v r1 = new androidx.constraintlayout.motion.widget.v     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            androidx.constraintlayout.motion.widget.MotionLayout r3 = r8.f7260a     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r1.<init>(r9, r3, r0)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            androidx.constraintlayout.motion.widget.v unused = r2.f7301l = r1     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0164
        L_0x011c:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.s$b> r1 = r8.f7264e     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            androidx.constraintlayout.motion.widget.s$b r2 = new androidx.constraintlayout.motion.widget.s$b     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r2.<init>(r8, r9, r0)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r1.add(r2)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            androidx.constraintlayout.motion.widget.s$b r1 = r8.f7262c     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 != 0) goto L_0x0143
            boolean r1 = r2.f7291b     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 != 0) goto L_0x0143
            r8.f7262c = r2     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            androidx.constraintlayout.motion.widget.v r1 = r2.f7301l     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x0143
            androidx.constraintlayout.motion.widget.s$b r1 = r8.f7262c     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            androidx.constraintlayout.motion.widget.v r1 = r1.f7301l     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            boolean r3 = r8.f7277r     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r1.D(r3)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
        L_0x0143:
            boolean r1 = r2.f7291b     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 == 0) goto L_0x0164
            int r1 = r2.f7292c     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            if (r1 != r7) goto L_0x0152
            r8.f7265f = r2     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0157
        L_0x0152:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.s$b> r1 = r8.f7266g     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r1.add(r2)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
        L_0x0157:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.s$b> r1 = r8.f7264e     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            r1.remove(r2)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0164
        L_0x015d:
            r8.c0(r9, r0)     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x0164
        L_0x0161:
            r0.getName()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
        L_0x0164:
            int r1 = r0.next()     // Catch:{ XmlPullParserException -> 0x016f, IOException -> 0x016a }
            goto L_0x000d
        L_0x016a:
            r9 = move-exception
            r9.printStackTrace()
            goto L_0x0173
        L_0x016f:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0173:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.s.V(android.content.Context, int):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int Z(android.content.Context r14, org.xmlpull.v1.XmlPullParser r15) {
        /*
            r13 = this;
            androidx.constraintlayout.widget.c r0 = new androidx.constraintlayout.widget.c
            r0.<init>()
            r1 = 0
            r0.a1(r1)
            int r2 = r15.getAttributeCount()
            r3 = -1
            r4 = r1
            r5 = r3
            r6 = r5
        L_0x0011:
            r7 = 1
            if (r4 >= r2) goto L_0x00e8
            java.lang.String r8 = r15.getAttributeName(r4)
            java.lang.String r9 = r15.getAttributeValue(r4)
            boolean r10 = r13.f7270k
            if (r10 == 0) goto L_0x0036
            java.io.PrintStream r10 = java.lang.System.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "id string = "
            r11.append(r12)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            r10.println(r11)
        L_0x0036:
            r8.hashCode()
            int r10 = r8.hashCode()
            r11 = 2
            switch(r10) {
                case -1496482599: goto L_0x0059;
                case -1153153640: goto L_0x004e;
                case 3355: goto L_0x0043;
                default: goto L_0x0041;
            }
        L_0x0041:
            r8 = r3
            goto L_0x0063
        L_0x0043:
            java.lang.String r10 = "id"
            boolean r8 = r8.equals(r10)
            if (r8 != 0) goto L_0x004c
            goto L_0x0041
        L_0x004c:
            r8 = r11
            goto L_0x0063
        L_0x004e:
            java.lang.String r10 = "constraintRotate"
            boolean r8 = r8.equals(r10)
            if (r8 != 0) goto L_0x0057
            goto L_0x0041
        L_0x0057:
            r8 = r7
            goto L_0x0063
        L_0x0059:
            java.lang.String r10 = "deriveConstraintsFrom"
            boolean r8 = r8.equals(r10)
            if (r8 != 0) goto L_0x0062
            goto L_0x0041
        L_0x0062:
            r8 = r1
        L_0x0063:
            switch(r8) {
                case 0: goto L_0x00e0;
                case 1: goto L_0x0081;
                case 2: goto L_0x0068;
                default: goto L_0x0066;
            }
        L_0x0066:
            goto L_0x00e4
        L_0x0068:
            int r5 = r13.v(r14, r9)
            java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r13.f7268i
            java.lang.String r8 = q0(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r7.put(r8, r9)
            java.lang.String r7 = androidx.constraintlayout.motion.widget.c.i(r14, r5)
            r0.f7800b = r7
            goto L_0x00e4
        L_0x0081:
            int r8 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x0089 }
            r0.f7802d = r8     // Catch:{ NumberFormatException -> 0x0089 }
            goto L_0x00e4
        L_0x0089:
            r9.hashCode()
            int r8 = r9.hashCode()
            r10 = 4
            r12 = 3
            switch(r8) {
                case -768416914: goto L_0x00c3;
                case 3317767: goto L_0x00b8;
                case 3387192: goto L_0x00ad;
                case 108511772: goto L_0x00a2;
                case 1954540437: goto L_0x0097;
                default: goto L_0x0095;
            }
        L_0x0095:
            r8 = r3
            goto L_0x00cd
        L_0x0097:
            java.lang.String r8 = "x_right"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00a0
            goto L_0x0095
        L_0x00a0:
            r8 = r10
            goto L_0x00cd
        L_0x00a2:
            java.lang.String r8 = "right"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00ab
            goto L_0x0095
        L_0x00ab:
            r8 = r12
            goto L_0x00cd
        L_0x00ad:
            java.lang.String r8 = "none"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00b6
            goto L_0x0095
        L_0x00b6:
            r8 = r11
            goto L_0x00cd
        L_0x00b8:
            java.lang.String r8 = "left"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00c1
            goto L_0x0095
        L_0x00c1:
            r8 = r7
            goto L_0x00cd
        L_0x00c3:
            java.lang.String r8 = "x_left"
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L_0x00cc
            goto L_0x0095
        L_0x00cc:
            r8 = r1
        L_0x00cd:
            switch(r8) {
                case 0: goto L_0x00dd;
                case 1: goto L_0x00da;
                case 2: goto L_0x00d7;
                case 3: goto L_0x00d4;
                case 4: goto L_0x00d1;
                default: goto L_0x00d0;
            }
        L_0x00d0:
            goto L_0x00e4
        L_0x00d1:
            r0.f7802d = r12
            goto L_0x00e4
        L_0x00d4:
            r0.f7802d = r7
            goto L_0x00e4
        L_0x00d7:
            r0.f7802d = r1
            goto L_0x00e4
        L_0x00da:
            r0.f7802d = r11
            goto L_0x00e4
        L_0x00dd:
            r0.f7802d = r10
            goto L_0x00e4
        L_0x00e0:
            int r6 = r13.v(r14, r9)
        L_0x00e4:
            int r4 = r4 + 1
            goto L_0x0011
        L_0x00e8:
            if (r5 == r3) goto L_0x0102
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r13.f7260a
            int r1 = r1.f6927w3
            if (r1 == 0) goto L_0x00f3
            r0.z1(r7)
        L_0x00f3:
            r0.x0(r14, r15)
            if (r6 == r3) goto L_0x00fd
            android.util.SparseIntArray r14 = r13.f7269j
            r14.put(r5, r6)
        L_0x00fd:
            android.util.SparseArray<androidx.constraintlayout.widget.c> r14 = r13.f7267h
            r14.put(r5, r0)
        L_0x0102:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.s.Z(android.content.Context, org.xmlpull.v1.XmlPullParser):int");
    }

    /* access modifiers changed from: private */
    public int a0(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && O.equals(name)) {
                    return Z(context, xml);
                }
            }
            return -1;
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
            return -1;
        } catch (IOException e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    private void b0(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.m.include);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == e.m.include_constraintSet) {
                a0(context, obtainStyledAttributes.getResourceId(index, -1));
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void c0(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.m.MotionScene);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == e.m.MotionScene_defaultDuration) {
                int i11 = obtainStyledAttributes.getInt(index, this.f7271l);
                this.f7271l = i11;
                if (i11 < 8) {
                    this.f7271l = 8;
                }
            } else if (index == e.m.MotionScene_layoutDuringTransition) {
                this.f7272m = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void g0(int i10, MotionLayout motionLayout) {
        c cVar = this.f7267h.get(i10);
        cVar.f7801c = cVar.f7800b;
        int i11 = this.f7269j.get(i10);
        if (i11 > 0) {
            g0(i11, motionLayout);
            c cVar2 = this.f7267h.get(i11);
            if (cVar2 == null) {
                Log.e(v.d.f6191a, "ERROR! invalid deriveConstraintsFrom: @id/" + c.i(this.f7260a.getContext(), i11));
                return;
            }
            cVar.f7801c += com.tplink.tpm5.component.more.wan.b.K + cVar2.f7801c;
            cVar.J0(cVar2);
        } else {
            cVar.f7801c += "  layout";
            cVar.I0(motionLayout);
        }
        cVar.q(cVar);
    }

    public static String q0(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        return indexOf < 0 ? str : str.substring(indexOf + 1);
    }

    private int v(Context context, String str) {
        int i10;
        if (str.contains(com.tplink.tpm5.component.more.wan.b.K)) {
            i10 = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.f7270k) {
                System.out.println("id getMap res = " + i10);
            }
        } else {
            i10 = -1;
        }
        if (i10 != -1) {
            return i10;
        }
        if (str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e(v.d.f6191a, "error in parsing id");
        return i10;
    }

    private int w(b bVar) {
        int o10 = bVar.f7290a;
        if (o10 != -1) {
            for (int i10 = 0; i10 < this.f7264e.size(); i10++) {
                if (this.f7264e.get(i10).f7290a == o10) {
                    return i10;
                }
            }
            return -1;
        }
        throw new IllegalArgumentException("The transition must have an id");
    }

    /* access modifiers changed from: package-private */
    public float B() {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return 0.0f;
        }
        return this.f7262c.f7301l.i();
    }

    /* access modifiers changed from: package-private */
    public float C() {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return 0.0f;
        }
        return this.f7262c.f7301l.j();
    }

    /* access modifiers changed from: package-private */
    public boolean D() {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return false;
        }
        return this.f7262c.f7301l.k();
    }

    public float E(View view, int i10) {
        return 0.0f;
    }

    /* access modifiers changed from: package-private */
    public float F(float f10, float f11) {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return 0.0f;
        }
        return this.f7262c.f7301l.l(f10, f11);
    }

    /* access modifiers changed from: package-private */
    public int H() {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return 0;
        }
        return this.f7262c.f7301l.m();
    }

    /* access modifiers changed from: package-private */
    public float I() {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return 0.0f;
        }
        return this.f7262c.f7301l.n();
    }

    /* access modifiers changed from: package-private */
    public float J() {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return 0.0f;
        }
        return this.f7262c.f7301l.o();
    }

    /* access modifiers changed from: package-private */
    public float K() {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return 0.0f;
        }
        return this.f7262c.f7301l.p();
    }

    /* access modifiers changed from: package-private */
    public float L() {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return 0.0f;
        }
        return this.f7262c.f7301l.q();
    }

    public float M() {
        b bVar = this.f7262c;
        if (bVar != null) {
            return bVar.f7298i;
        }
        return 0.0f;
    }

    /* access modifiers changed from: package-private */
    public int N() {
        b bVar = this.f7262c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f7293d;
    }

    public b O(int i10) {
        Iterator<b> it2 = this.f7264e.iterator();
        while (it2.hasNext()) {
            b next = it2.next();
            if (next.f7290a == i10) {
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public int P(int i10) {
        Iterator<b> it2 = this.f7264e.iterator();
        while (it2.hasNext()) {
            if (it2.next().f7293d == i10) {
                return 0;
            }
        }
        return 1;
    }

    public List<b> Q(int i10) {
        int G2 = G(i10);
        ArrayList arrayList = new ArrayList();
        Iterator<b> it2 = this.f7264e.iterator();
        while (it2.hasNext()) {
            b next = it2.next();
            if (next.f7293d == G2 || next.f7292c == G2) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public boolean S(View view, int i10) {
        b bVar = this.f7262c;
        if (bVar == null) {
            return false;
        }
        Iterator it2 = bVar.f7300k.iterator();
        while (it2.hasNext()) {
            Iterator<f> it3 = ((i) it2.next()).d(view.getId()).iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (it3.next().f7027a == i10) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean U(int i10) {
        return this.f7278s.h(i10);
    }

    public int W(String str) {
        Integer num = this.f7268i.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String X(int i10) {
        for (Map.Entry next : this.f7268i.entrySet()) {
            Integer num = (Integer) next.getValue();
            if (num != null && num.intValue() == i10) {
                return (String) next.getKey();
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void Y(boolean z10, int i10, int i11, int i12, int i13) {
    }

    /* access modifiers changed from: package-private */
    public void d0(float f10, float f11) {
        b bVar = this.f7262c;
        if (bVar != null && bVar.f7301l != null) {
            this.f7262c.f7301l.w(f10, f11);
        }
    }

    /* access modifiers changed from: package-private */
    public void e0(float f10, float f11) {
        b bVar = this.f7262c;
        if (bVar != null && bVar.f7301l != null) {
            this.f7262c.f7301l.x(f10, f11);
        }
    }

    public void f(MotionLayout motionLayout, int i10) {
        Iterator<b> it2 = this.f7264e.iterator();
        while (it2.hasNext()) {
            b next = it2.next();
            if (next.f7302m.size() > 0) {
                Iterator it3 = next.f7302m.iterator();
                while (it3.hasNext()) {
                    ((b.a) it3.next()).c(motionLayout);
                }
            }
        }
        Iterator<b> it4 = this.f7266g.iterator();
        while (it4.hasNext()) {
            b next2 = it4.next();
            if (next2.f7302m.size() > 0) {
                Iterator it5 = next2.f7302m.iterator();
                while (it5.hasNext()) {
                    ((b.a) it5.next()).c(motionLayout);
                }
            }
        }
        Iterator<b> it6 = this.f7264e.iterator();
        while (it6.hasNext()) {
            b next3 = it6.next();
            if (next3.f7302m.size() > 0) {
                Iterator it7 = next3.f7302m.iterator();
                while (it7.hasNext()) {
                    ((b.a) it7.next()).a(motionLayout, i10, next3);
                }
            }
        }
        Iterator<b> it8 = this.f7266g.iterator();
        while (it8.hasNext()) {
            b next4 = it8.next();
            if (next4.f7302m.size() > 0) {
                Iterator it9 = next4.f7302m.iterator();
                while (it9.hasNext()) {
                    ((b.a) it9.next()).a(motionLayout, i10, next4);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f0(MotionEvent motionEvent, int i10, MotionLayout motionLayout) {
        MotionLayout.i iVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f7276q == null) {
            this.f7276q = this.f7260a.P0();
        }
        this.f7276q.e(motionEvent);
        if (i10 != -1) {
            int action = motionEvent.getAction();
            boolean z10 = false;
            if (action == 0) {
                this.f7279t = motionEvent.getRawX();
                this.f7280u = motionEvent.getRawY();
                this.f7273n = motionEvent;
                this.f7274o = false;
                if (this.f7262c.f7301l != null) {
                    RectF g10 = this.f7262c.f7301l.g(this.f7260a, rectF);
                    if (g10 == null || g10.contains(this.f7273n.getX(), this.f7273n.getY())) {
                        RectF r10 = this.f7262c.f7301l.r(this.f7260a, rectF);
                        if (r10 == null || r10.contains(this.f7273n.getX(), this.f7273n.getY())) {
                            this.f7275p = false;
                        } else {
                            this.f7275p = true;
                        }
                        this.f7262c.f7301l.A(this.f7279t, this.f7280u);
                        return;
                    }
                    this.f7273n = null;
                    this.f7274o = true;
                    return;
                }
                return;
            } else if (action == 2 && !this.f7274o) {
                float rawY = motionEvent.getRawY() - this.f7280u;
                float rawX = motionEvent.getRawX() - this.f7279t;
                if ((((double) rawX) != 0.0d || ((double) rawY) != 0.0d) && (motionEvent2 = this.f7273n) != null) {
                    b j10 = j(i10, rawX, rawY, motionEvent2);
                    if (j10 != null) {
                        motionLayout.setTransition(j10);
                        RectF r11 = this.f7262c.f7301l.r(this.f7260a, rectF);
                        if (r11 != null && !r11.contains(this.f7273n.getX(), this.f7273n.getY())) {
                            z10 = true;
                        }
                        this.f7275p = z10;
                        this.f7262c.f7301l.G(this.f7279t, this.f7280u);
                    }
                } else {
                    return;
                }
            }
        }
        if (!this.f7274o) {
            b bVar = this.f7262c;
            if (!(bVar == null || bVar.f7301l == null || this.f7275p)) {
                this.f7262c.f7301l.u(motionEvent, this.f7276q, i10, this);
            }
            this.f7279t = motionEvent.getRawX();
            this.f7280u = motionEvent.getRawY();
            if (motionEvent.getAction() == 1 && (iVar = this.f7276q) != null) {
                iVar.c();
                this.f7276q = null;
                int i11 = motionLayout.P;
                if (i11 != -1) {
                    i(motionLayout, i11);
                }
            }
        }
    }

    public void g(b bVar) {
        int w10 = w(bVar);
        if (w10 == -1) {
            this.f7264e.add(bVar);
        } else {
            this.f7264e.set(w10, bVar);
        }
    }

    public boolean h(int i10, o oVar) {
        return this.f7278s.e(i10, oVar);
    }

    /* access modifiers changed from: package-private */
    public void h0(MotionLayout motionLayout) {
        int i10 = 0;
        while (i10 < this.f7267h.size()) {
            int keyAt = this.f7267h.keyAt(i10);
            if (R(keyAt)) {
                Log.e(v.d.f6191a, "Cannot be derived from yourself");
                return;
            } else {
                g0(keyAt, motionLayout);
                i10++;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean i(MotionLayout motionLayout, int i10) {
        b bVar;
        if (T() || this.f7263d) {
            return false;
        }
        Iterator<b> it2 = this.f7264e.iterator();
        while (it2.hasNext()) {
            b next = it2.next();
            if (next.f7303n != 0 && ((bVar = this.f7262c) != next || !bVar.L(2))) {
                if (i10 == next.f7293d && (next.f7303n == 4 || next.f7303n == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(next);
                    if (next.f7303n == 4) {
                        motionLayout.b1();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.u0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                        motionLayout.Q0();
                    }
                    return true;
                } else if (i10 == next.f7292c && (next.f7303n == 3 || next.f7303n == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(next);
                    if (next.f7303n == 3) {
                        motionLayout.d1();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.u0(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                        motionLayout.Q0();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void i0(b bVar) {
        int w10 = w(bVar);
        if (w10 != -1) {
            this.f7264e.remove(w10);
        }
    }

    public b j(int i10, float f10, float f11, MotionEvent motionEvent) {
        RectF g10;
        int i11 = i10;
        float f12 = f10;
        float f13 = f11;
        if (i11 == -1) {
            return this.f7262c;
        }
        List<b> Q2 = Q(i10);
        RectF rectF = new RectF();
        float f14 = 0.0f;
        b bVar = null;
        for (b next : Q2) {
            if (!next.f7304o && next.f7301l != null) {
                next.f7301l.D(this.f7277r);
                RectF r10 = next.f7301l.r(this.f7260a, rectF);
                if ((r10 == null || motionEvent == null || r10.contains(motionEvent.getX(), motionEvent.getY())) && ((g10 = next.f7301l.g(this.f7260a, rectF)) == null || motionEvent == null || g10.contains(motionEvent.getX(), motionEvent.getY()))) {
                    float a10 = next.f7301l.a(f12, f13);
                    if (next.f7301l.f7358l && motionEvent != null) {
                        float x10 = motionEvent.getX() - next.f7301l.f7355i;
                        float y10 = motionEvent.getY() - next.f7301l.f7356j;
                        a10 = ((float) (Math.atan2((double) (f13 + y10), (double) (f12 + x10)) - Math.atan2((double) x10, (double) y10))) * 10.0f;
                    }
                    float f15 = a10 * (next.f7292c == i11 ? -1.0f : 1.1f);
                    if (f15 > f14) {
                        bVar = next;
                        f14 = f15;
                    }
                }
            }
        }
        return bVar;
    }

    public void j0(int i10, c cVar) {
        this.f7267h.put(i10, cVar);
    }

    public void k(boolean z10) {
        this.f7263d = z10;
    }

    public void k0(int i10) {
        b bVar = this.f7262c;
        if (bVar != null) {
            bVar.O(i10);
        } else {
            this.f7271l = i10;
        }
    }

    public void l(int i10, boolean z10) {
        this.f7278s.f(i10, z10);
    }

    public void l0(View view, int i10, String str, Object obj) {
        b bVar = this.f7262c;
        if (bVar != null) {
            Iterator it2 = bVar.f7300k.iterator();
            while (it2.hasNext()) {
                Iterator<f> it3 = ((i) it2.next()).d(view.getId()).iterator();
                while (it3.hasNext()) {
                    if (it3.next().f7027a == i10) {
                        if (obj != null) {
                            ((Float) obj).floatValue();
                        }
                        str.equalsIgnoreCase("app:PerpendicularPath_percent");
                    }
                }
            }
        }
    }

    public int m() {
        b bVar = this.f7262c;
        if (bVar != null) {
            return bVar.f7305p;
        }
        return -1;
    }

    public void m0(boolean z10) {
        this.f7277r = z10;
        b bVar = this.f7262c;
        if (bVar != null && bVar.f7301l != null) {
            this.f7262c.f7301l.D(this.f7277r);
        }
    }

    /* access modifiers changed from: package-private */
    public int n() {
        b bVar = this.f7262c;
        if (bVar == null || bVar.f7301l == null) {
            return 0;
        }
        return this.f7262c.f7301l.e();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if (r2 != -1) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n0(int r7, int r8) {
        /*
            r6 = this;
            androidx.constraintlayout.widget.g r0 = r6.f7261b
            r1 = -1
            if (r0 == 0) goto L_0x0016
            int r0 = r0.e(r7, r1, r1)
            if (r0 == r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r0 = r7
        L_0x000d:
            androidx.constraintlayout.widget.g r2 = r6.f7261b
            int r2 = r2.e(r8, r1, r1)
            if (r2 == r1) goto L_0x0017
            goto L_0x0018
        L_0x0016:
            r0 = r7
        L_0x0017:
            r2 = r8
        L_0x0018:
            androidx.constraintlayout.motion.widget.s$b r3 = r6.f7262c
            if (r3 == 0) goto L_0x002b
            int r3 = r3.f7292c
            if (r3 != r8) goto L_0x002b
            androidx.constraintlayout.motion.widget.s$b r3 = r6.f7262c
            int r3 = r3.f7293d
            if (r3 != r7) goto L_0x002b
            return
        L_0x002b:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.s$b> r3 = r6.f7264e
            java.util.Iterator r3 = r3.iterator()
        L_0x0031:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x006b
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.s$b r4 = (androidx.constraintlayout.motion.widget.s.b) r4
            int r5 = r4.f7292c
            if (r5 != r2) goto L_0x0049
            int r5 = r4.f7293d
            if (r5 == r0) goto L_0x0055
        L_0x0049:
            int r5 = r4.f7292c
            if (r5 != r8) goto L_0x0031
            int r5 = r4.f7293d
            if (r5 != r7) goto L_0x0031
        L_0x0055:
            r6.f7262c = r4
            if (r4 == 0) goto L_0x006a
            androidx.constraintlayout.motion.widget.v r7 = r4.f7301l
            if (r7 == 0) goto L_0x006a
            androidx.constraintlayout.motion.widget.s$b r7 = r6.f7262c
            androidx.constraintlayout.motion.widget.v r7 = r7.f7301l
            boolean r8 = r6.f7277r
            r7.D(r8)
        L_0x006a:
            return
        L_0x006b:
            androidx.constraintlayout.motion.widget.s$b r7 = r6.f7265f
            java.util.ArrayList<androidx.constraintlayout.motion.widget.s$b> r3 = r6.f7266g
            java.util.Iterator r3 = r3.iterator()
        L_0x0073:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0087
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.s$b r4 = (androidx.constraintlayout.motion.widget.s.b) r4
            int r5 = r4.f7292c
            if (r5 != r8) goto L_0x0073
            r7 = r4
            goto L_0x0073
        L_0x0087:
            androidx.constraintlayout.motion.widget.s$b r8 = new androidx.constraintlayout.motion.widget.s$b
            r8.<init>(r6, r7)
            int unused = r8.f7293d = r0
            int unused = r8.f7292c = r2
            if (r0 == r1) goto L_0x0099
            java.util.ArrayList<androidx.constraintlayout.motion.widget.s$b> r7 = r6.f7264e
            r7.add(r8)
        L_0x0099:
            r6.f7262c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.s.n0(int, int):void");
    }

    /* access modifiers changed from: package-private */
    public c o(int i10) {
        return p(i10, -1, -1);
    }

    public void o0(b bVar) {
        this.f7262c = bVar;
        if (bVar != null && bVar.f7301l != null) {
            this.f7262c.f7301l.D(this.f7277r);
        }
    }

    /* access modifiers changed from: package-private */
    public c p(int i10, int i11, int i12) {
        Object obj;
        int e10;
        if (this.f7270k) {
            PrintStream printStream = System.out;
            printStream.println("id " + i10);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.f7267h.size());
        }
        g gVar = this.f7261b;
        if (!(gVar == null || (e10 = gVar.e(i10, i11, i12)) == -1)) {
            i10 = e10;
        }
        if (this.f7267h.get(i10) == null) {
            Log.e(v.d.f6191a, "Warning could not find ConstraintSet id/" + c.i(this.f7260a.getContext(), i10) + " In MotionScene");
            SparseArray sparseArray = this.f7267h;
            obj = sparseArray.get(sparseArray.keyAt(0));
        } else {
            obj = this.f7267h.get(i10);
        }
        return (c) obj;
    }

    /* access modifiers changed from: package-private */
    public void p0() {
        b bVar = this.f7262c;
        if (bVar != null && bVar.f7301l != null) {
            this.f7262c.f7301l.H();
        }
    }

    public c q(Context context, String str) {
        if (this.f7270k) {
            PrintStream printStream = System.out;
            printStream.println("id " + str);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.f7267h.size());
        }
        for (int i10 = 0; i10 < this.f7267h.size(); i10++) {
            int keyAt = this.f7267h.keyAt(i10);
            String resourceName = context.getResources().getResourceName(keyAt);
            if (this.f7270k) {
                PrintStream printStream3 = System.out;
                printStream3.println("Id for <" + i10 + "> is <" + resourceName + "> looking for <" + str + ">");
            }
            if (str.equals(resourceName)) {
                return this.f7267h.get(keyAt);
            }
        }
        return null;
    }

    public int[] r() {
        int size = this.f7267h.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = this.f7267h.keyAt(i10);
        }
        return iArr;
    }

    /* access modifiers changed from: package-private */
    public boolean r0() {
        Iterator<b> it2 = this.f7264e.iterator();
        while (it2.hasNext()) {
            if (it2.next().f7301l != null) {
                return true;
            }
        }
        b bVar = this.f7262c;
        return (bVar == null || bVar.f7301l == null) ? false : true;
    }

    public ArrayList<b> s() {
        return this.f7264e;
    }

    public boolean s0(MotionLayout motionLayout) {
        return motionLayout == this.f7260a && motionLayout.I == this;
    }

    public int t() {
        b bVar = this.f7262c;
        return bVar != null ? bVar.f7297h : this.f7271l;
    }

    public void t0(int i10, View... viewArr) {
        this.f7278s.m(i10, viewArr);
    }

    /* access modifiers changed from: package-private */
    public int u() {
        b bVar = this.f7262c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f7292c;
    }

    public Interpolator x() {
        int g10 = this.f7262c.f7294e;
        if (g10 == -2) {
            return AnimationUtils.loadInterpolator(this.f7260a.getContext(), this.f7262c.f7296g);
        }
        if (g10 == -1) {
            return new a(this, d.c(this.f7262c.f7295f));
        }
        if (g10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (g10 == 1) {
            return new AccelerateInterpolator();
        }
        if (g10 == 2) {
            return new DecelerateInterpolator();
        }
        if (g10 == 4) {
            return new BounceInterpolator();
        }
        if (g10 == 5) {
            return new OvershootInterpolator();
        }
        if (g10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* access modifiers changed from: package-private */
    public f y(Context context, int i10, int i11, int i12) {
        b bVar = this.f7262c;
        if (bVar == null) {
            return null;
        }
        Iterator it2 = bVar.f7300k.iterator();
        while (it2.hasNext()) {
            i iVar = (i) it2.next();
            Iterator<Integer> it3 = iVar.e().iterator();
            while (true) {
                if (it3.hasNext()) {
                    Integer next = it3.next();
                    if (i11 == next.intValue()) {
                        Iterator<f> it4 = iVar.d(next.intValue()).iterator();
                        while (it4.hasNext()) {
                            f next2 = it4.next();
                            if (next2.f7027a == i12 && next2.f7030d == i10) {
                                return next2;
                            }
                        }
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public void z(o oVar) {
        b bVar = this.f7262c;
        if (bVar == null) {
            b bVar2 = this.f7265f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.f7300k.iterator();
                while (it2.hasNext()) {
                    ((i) it2.next()).b(oVar);
                }
                return;
            }
            return;
        }
        Iterator it3 = bVar.f7300k.iterator();
        while (it3.hasNext()) {
            ((i) it3.next()).b(oVar);
        }
    }
}
