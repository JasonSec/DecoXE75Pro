package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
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
import androidx.constraintlayout.core.motion.utils.g;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.e;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

public class z {
    public static final String A = "ConstraintOverride";
    public static final String B = "CustomAttribute";
    public static final String C = "CustomMethod";
    private static final int D = -1;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    public static final int I = 5;
    static final int J = 0;
    static final int K = 1;
    static final int L = 2;
    private static final int M = -1;
    private static final int N = -2;
    static final int O = 0;
    static final int P = 1;
    static final int Q = 2;
    static final int R = 3;
    static final int S = 4;
    static final int T = 5;
    static final int U = 6;

    /* renamed from: x  reason: collision with root package name */
    private static String f7376x = "ViewTransition";

    /* renamed from: y  reason: collision with root package name */
    public static final String f7377y = "ViewTransition";

    /* renamed from: z  reason: collision with root package name */
    public static final String f7378z = "KeyFrameSet";

    /* renamed from: a  reason: collision with root package name */
    c f7379a;

    /* renamed from: b  reason: collision with root package name */
    private int f7380b;

    /* renamed from: c  reason: collision with root package name */
    private int f7381c = -1;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7382d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f7383e = 0;

    /* renamed from: f  reason: collision with root package name */
    int f7384f;

    /* renamed from: g  reason: collision with root package name */
    i f7385g;

    /* renamed from: h  reason: collision with root package name */
    c.a f7386h;

    /* renamed from: i  reason: collision with root package name */
    private int f7387i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f7388j = -1;

    /* renamed from: k  reason: collision with root package name */
    private int f7389k;

    /* renamed from: l  reason: collision with root package name */
    private String f7390l;

    /* renamed from: m  reason: collision with root package name */
    private int f7391m = 0;

    /* renamed from: n  reason: collision with root package name */
    private String f7392n = null;

    /* renamed from: o  reason: collision with root package name */
    private int f7393o = -1;

    /* renamed from: p  reason: collision with root package name */
    Context f7394p;

    /* renamed from: q  reason: collision with root package name */
    private int f7395q = -1;

    /* renamed from: r  reason: collision with root package name */
    private int f7396r = -1;

    /* renamed from: s  reason: collision with root package name */
    private int f7397s = -1;

    /* renamed from: t  reason: collision with root package name */
    private int f7398t = -1;

    /* renamed from: u  reason: collision with root package name */
    private int f7399u = -1;

    /* renamed from: v  reason: collision with root package name */
    private int f7400v = -1;

    /* renamed from: w  reason: collision with root package name */
    private int f7401w = -1;

    class a implements Interpolator {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f7402a;

        a(z zVar, d dVar) {
            this.f7402a = dVar;
        }

        public float getInterpolation(float f10) {
            return (float) this.f7402a.a((double) f10);
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f7403a;

        /* renamed from: b  reason: collision with root package name */
        private final int f7404b;

        /* renamed from: c  reason: collision with root package name */
        long f7405c;

        /* renamed from: d  reason: collision with root package name */
        o f7406d;

        /* renamed from: e  reason: collision with root package name */
        int f7407e;

        /* renamed from: f  reason: collision with root package name */
        int f7408f;

        /* renamed from: g  reason: collision with root package name */
        g f7409g = new g();

        /* renamed from: h  reason: collision with root package name */
        a0 f7410h;

        /* renamed from: i  reason: collision with root package name */
        Interpolator f7411i;

        /* renamed from: j  reason: collision with root package name */
        boolean f7412j = false;

        /* renamed from: k  reason: collision with root package name */
        float f7413k;

        /* renamed from: l  reason: collision with root package name */
        float f7414l;

        /* renamed from: m  reason: collision with root package name */
        long f7415m;

        /* renamed from: n  reason: collision with root package name */
        Rect f7416n = new Rect();

        /* renamed from: o  reason: collision with root package name */
        boolean f7417o = false;

        b(a0 a0Var, o oVar, int i10, int i11, int i12, Interpolator interpolator, int i13, int i14) {
            this.f7410h = a0Var;
            this.f7406d = oVar;
            this.f7407e = i10;
            this.f7408f = i11;
            long nanoTime = System.nanoTime();
            this.f7405c = nanoTime;
            this.f7415m = nanoTime;
            this.f7410h.c(this);
            this.f7411i = interpolator;
            this.f7403a = i13;
            this.f7404b = i14;
            if (i12 == 3) {
                this.f7417o = true;
            }
            this.f7414l = i10 == 0 ? Float.MAX_VALUE : 1.0f / ((float) i10);
            a();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (this.f7412j) {
                c();
            } else {
                b();
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            long nanoTime = System.nanoTime();
            this.f7415m = nanoTime;
            float f10 = this.f7413k + (((float) (((double) (nanoTime - this.f7415m)) * 1.0E-6d)) * this.f7414l);
            this.f7413k = f10;
            if (f10 >= 1.0f) {
                this.f7413k = 1.0f;
            }
            Interpolator interpolator = this.f7411i;
            float interpolation = interpolator == null ? this.f7413k : interpolator.getInterpolation(this.f7413k);
            o oVar = this.f7406d;
            boolean L = oVar.L(oVar.f7203b, interpolation, nanoTime, this.f7409g);
            if (this.f7413k >= 1.0f) {
                if (this.f7403a != -1) {
                    this.f7406d.J().setTag(this.f7403a, Long.valueOf(System.nanoTime()));
                }
                if (this.f7404b != -1) {
                    this.f7406d.J().setTag(this.f7404b, (Object) null);
                }
                if (!this.f7417o) {
                    this.f7410h.k(this);
                }
            }
            if (this.f7413k < 1.0f || L) {
                this.f7410h.g();
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            long nanoTime = System.nanoTime();
            this.f7415m = nanoTime;
            float f10 = this.f7413k - (((float) (((double) (nanoTime - this.f7415m)) * 1.0E-6d)) * this.f7414l);
            this.f7413k = f10;
            if (f10 < 0.0f) {
                this.f7413k = 0.0f;
            }
            Interpolator interpolator = this.f7411i;
            float interpolation = interpolator == null ? this.f7413k : interpolator.getInterpolation(this.f7413k);
            o oVar = this.f7406d;
            boolean L = oVar.L(oVar.f7203b, interpolation, nanoTime, this.f7409g);
            if (this.f7413k <= 0.0f) {
                if (this.f7403a != -1) {
                    this.f7406d.J().setTag(this.f7403a, Long.valueOf(System.nanoTime()));
                }
                if (this.f7404b != -1) {
                    this.f7406d.J().setTag(this.f7404b, (Object) null);
                }
                this.f7410h.k(this);
            }
            if (this.f7413k > 0.0f || L) {
                this.f7410h.g();
            }
        }

        public void d(int i10, float f10, float f11) {
            if (i10 != 1) {
                if (i10 == 2) {
                    this.f7406d.J().getHitRect(this.f7416n);
                    if (!this.f7416n.contains((int) f10, (int) f11) && !this.f7412j) {
                        e(true);
                    }
                }
            } else if (!this.f7412j) {
                e(true);
            }
        }

        /* access modifiers changed from: package-private */
        public void e(boolean z10) {
            int i10;
            this.f7412j = z10;
            if (z10 && (i10 = this.f7408f) != -1) {
                this.f7414l = i10 == 0 ? Float.MAX_VALUE : 1.0f / ((float) i10);
            }
            this.f7410h.g();
            this.f7415m = System.nanoTime();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    z(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            r9 = this;
            r9.<init>()
            r0 = -1
            r9.f7381c = r0
            r1 = 0
            r9.f7382d = r1
            r9.f7383e = r1
            r9.f7387i = r0
            r9.f7388j = r0
            r9.f7391m = r1
            r2 = 0
            r9.f7392n = r2
            r9.f7393o = r0
            r9.f7395q = r0
            r9.f7396r = r0
            r9.f7397s = r0
            r9.f7398t = r0
            r9.f7399u = r0
            r9.f7400v = r0
            r9.f7401w = r0
            r9.f7394p = r10
            int r2 = r11.getEventType()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
        L_0x002a:
            r3 = 1
            if (r2 == r3) goto L_0x00eb
            java.lang.String r4 = "ViewTransition"
            r5 = 3
            r6 = 2
            if (r2 == r6) goto L_0x0042
            if (r2 == r5) goto L_0x0037
            goto L_0x00dc
        L_0x0037:
            java.lang.String r2 = r11.getName()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            boolean r2 = r4.equals(r2)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r2 == 0) goto L_0x00dc
            return
        L_0x0042:
            java.lang.String r2 = r11.getName()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            int r7 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r8 = 4
            switch(r7) {
                case -1962203927: goto L_0x0075;
                case -1239391468: goto L_0x006b;
                case 61998586: goto L_0x0063;
                case 366511058: goto L_0x0059;
                case 1791837707: goto L_0x004f;
                default: goto L_0x004e;
            }     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
        L_0x004e:
            goto L_0x007f
        L_0x004f:
            java.lang.String r4 = "CustomAttribute"
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = r5
            goto L_0x0080
        L_0x0059:
            java.lang.String r4 = "CustomMethod"
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = r8
            goto L_0x0080
        L_0x0063:
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = r1
            goto L_0x0080
        L_0x006b:
            java.lang.String r4 = "KeyFrameSet"
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = r3
            goto L_0x0080
        L_0x0075:
            java.lang.String r4 = "ConstraintOverride"
            boolean r4 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            if (r4 == 0) goto L_0x007f
            r4 = r6
            goto L_0x0080
        L_0x007f:
            r4 = r0
        L_0x0080:
            if (r4 == 0) goto L_0x00d9
            if (r4 == r3) goto L_0x00d1
            if (r4 == r6) goto L_0x00ca
            if (r4 == r5) goto L_0x00c2
            if (r4 == r8) goto L_0x00c2
            java.lang.String r3 = f7376x     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r4.<init>()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r5 = androidx.constraintlayout.motion.widget.c.f()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r5 = " unknown tag "
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r4.append(r2)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r2 = r4.toString()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            android.util.Log.e(r3, r2)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r2 = f7376x     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r4 = ".xml:"
            r3.append(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            int r4 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r3.append(r4)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.lang.String r3 = r3.toString()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            android.util.Log.e(r2, r3)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x00dc
        L_0x00c2:
            androidx.constraintlayout.widget.c$a r2 = r9.f7386h     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r2 = r2.f7812g     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            androidx.constraintlayout.widget.ConstraintAttribute.q(r10, r11, r2)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x00dc
        L_0x00ca:
            androidx.constraintlayout.widget.c$a r2 = androidx.constraintlayout.widget.c.w(r10, r11)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r9.f7386h = r2     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x00dc
        L_0x00d1:
            androidx.constraintlayout.motion.widget.i r2 = new androidx.constraintlayout.motion.widget.i     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r2.<init>(r10, r11)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            r9.f7385g = r2     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x00dc
        L_0x00d9:
            r9.n(r10, r11)     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
        L_0x00dc:
            int r2 = r11.next()     // Catch:{ XmlPullParserException -> 0x00e7, IOException -> 0x00e2 }
            goto L_0x002a
        L_0x00e2:
            r10 = move-exception
            r10.printStackTrace()
            goto L_0x00eb
        L_0x00e7:
            r10 = move-exception
            r10.printStackTrace()
        L_0x00eb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.z.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View[] viewArr) {
        if (this.f7395q != -1) {
            for (View tag : viewArr) {
                tag.setTag(this.f7395q, Long.valueOf(System.nanoTime()));
            }
        }
        if (this.f7396r != -1) {
            for (View tag2 : viewArr) {
                tag2.setTag(this.f7396r, (Object) null);
            }
        }
    }

    private void n(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), e.m.ViewTransition);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == e.m.ViewTransition_android_id) {
                this.f7380b = obtainStyledAttributes.getResourceId(index, this.f7380b);
            } else if (index == e.m.ViewTransition_motionTarget) {
                if (MotionLayout.f6887be) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f7389k);
                    this.f7389k = resourceId;
                    if (resourceId != -1) {
                    }
                } else if (obtainStyledAttributes.peekValue(index).type != 3) {
                    this.f7389k = obtainStyledAttributes.getResourceId(index, this.f7389k);
                }
                this.f7390l = obtainStyledAttributes.getString(index);
            } else if (index == e.m.ViewTransition_onStateTransition) {
                this.f7381c = obtainStyledAttributes.getInt(index, this.f7381c);
            } else if (index == e.m.ViewTransition_transitionDisable) {
                this.f7382d = obtainStyledAttributes.getBoolean(index, this.f7382d);
            } else if (index == e.m.ViewTransition_pathMotionArc) {
                this.f7383e = obtainStyledAttributes.getInt(index, this.f7383e);
            } else if (index == e.m.ViewTransition_duration) {
                this.f7387i = obtainStyledAttributes.getInt(index, this.f7387i);
            } else if (index == e.m.ViewTransition_upDuration) {
                this.f7388j = obtainStyledAttributes.getInt(index, this.f7388j);
            } else if (index == e.m.ViewTransition_viewTransitionMode) {
                this.f7384f = obtainStyledAttributes.getInt(index, this.f7384f);
            } else if (index == e.m.ViewTransition_motionInterpolator) {
                int i11 = obtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                    this.f7393o = resourceId2;
                    if (resourceId2 == -1) {
                    }
                } else if (i11 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f7392n = string;
                    if (string == null || string.indexOf(com.tplink.tpm5.component.more.wan.b.K) <= 0) {
                        this.f7391m = -1;
                    } else {
                        this.f7393o = obtainStyledAttributes.getResourceId(index, -1);
                    }
                } else {
                    this.f7391m = obtainStyledAttributes.getInteger(index, this.f7391m);
                }
                this.f7391m = -2;
            } else if (index == e.m.ViewTransition_setsTag) {
                this.f7395q = obtainStyledAttributes.getResourceId(index, this.f7395q);
            } else if (index == e.m.ViewTransition_clearsTag) {
                this.f7396r = obtainStyledAttributes.getResourceId(index, this.f7396r);
            } else if (index == e.m.ViewTransition_ifTagSet) {
                this.f7397s = obtainStyledAttributes.getResourceId(index, this.f7397s);
            } else if (index == e.m.ViewTransition_ifTagNotSet) {
                this.f7398t = obtainStyledAttributes.getResourceId(index, this.f7398t);
            } else if (index == e.m.ViewTransition_SharedValueId) {
                this.f7400v = obtainStyledAttributes.getResourceId(index, this.f7400v);
            } else if (index == e.m.ViewTransition_SharedValue) {
                this.f7399u = obtainStyledAttributes.getInteger(index, this.f7399u);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void v(s.b bVar, View view) {
        int i10 = this.f7387i;
        if (i10 != -1) {
            bVar.O(i10);
        }
        bVar.V(this.f7383e);
        bVar.R(this.f7391m, this.f7392n, this.f7393o);
        int id2 = view.getId();
        i iVar = this.f7385g;
        if (iVar != null) {
            ArrayList<f> d10 = iVar.d(-1);
            i iVar2 = new i();
            Iterator<f> it2 = d10.iterator();
            while (it2.hasNext()) {
                iVar2.c(it2.next().clone().k(id2));
            }
            bVar.t(iVar2);
        }
    }

    /* access modifiers changed from: package-private */
    public void b(a0 a0Var, MotionLayout motionLayout, View view) {
        o oVar = new o(view);
        oVar.R(view);
        this.f7385g.a(oVar);
        oVar.a0(motionLayout.getWidth(), motionLayout.getHeight(), (float) this.f7387i, System.nanoTime());
        a0 a0Var2 = a0Var;
        o oVar2 = oVar;
        new b(a0Var2, oVar2, this.f7387i, this.f7388j, this.f7381c, f(motionLayout.getContext()), this.f7395q, this.f7396r);
    }

    /* access modifiers changed from: package-private */
    public void c(a0 a0Var, MotionLayout motionLayout, int i10, c cVar, View... viewArr) {
        if (!this.f7382d) {
            int i11 = this.f7384f;
            if (i11 == 2) {
                b(a0Var, motionLayout, viewArr[0]);
                return;
            }
            if (i11 == 1) {
                int[] constraintSetIds = motionLayout.getConstraintSetIds();
                for (int i12 : constraintSetIds) {
                    if (i12 != i10) {
                        c B0 = motionLayout.B0(i12);
                        for (View id2 : viewArr) {
                            c.a k02 = B0.k0(id2.getId());
                            c.a aVar = this.f7386h;
                            if (aVar != null) {
                                aVar.h(k02);
                                k02.f7812g.putAll(this.f7386h.f7812g);
                            }
                        }
                    }
                }
            }
            c cVar2 = new c();
            cVar2.I(cVar);
            for (View id3 : viewArr) {
                c.a k03 = cVar2.k0(id3.getId());
                c.a aVar2 = this.f7386h;
                if (aVar2 != null) {
                    aVar2.h(k03);
                    k03.f7812g.putAll(this.f7386h.f7812g);
                }
            }
            motionLayout.j1(i10, cVar2);
            int i13 = e.g.view_transition;
            motionLayout.j1(i13, cVar);
            motionLayout.setState(i13, -1, -1);
            s.b bVar = new s.b(-1, motionLayout.I, i13, i10);
            for (View v10 : viewArr) {
                v(bVar, v10);
            }
            motionLayout.setTransition(bVar);
            motionLayout.c1(new y(this, viewArr));
        }
    }

    /* access modifiers changed from: package-private */
    public boolean d(View view) {
        int i10 = this.f7397s;
        boolean z10 = i10 == -1 || view.getTag(i10) != null;
        int i11 = this.f7398t;
        return z10 && (i11 == -1 || view.getTag(i11) == null);
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f7380b;
    }

    /* access modifiers changed from: package-private */
    public Interpolator f(Context context) {
        int i10 = this.f7391m;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f7393o);
        }
        if (i10 == -1) {
            return new a(this, d.c(this.f7392n));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 == 5) {
            return new OvershootInterpolator();
        }
        if (i10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public int g() {
        return this.f7399u;
    }

    public int h() {
        return this.f7401w;
    }

    public int i() {
        return this.f7400v;
    }

    public int j() {
        return this.f7381c;
    }

    /* access modifiers changed from: package-private */
    public boolean k() {
        return !this.f7382d;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002c, code lost:
        r5 = ((androidx.constraintlayout.widget.ConstraintLayout.b) r5.getLayoutParams()).f7586c0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean m(android.view.View r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L_0x0004
            return r0
        L_0x0004:
            int r1 = r4.f7389k
            r2 = -1
            if (r1 != r2) goto L_0x000e
            java.lang.String r1 = r4.f7390l
            if (r1 != 0) goto L_0x000e
            return r0
        L_0x000e:
            boolean r1 = r4.d(r5)
            if (r1 != 0) goto L_0x0015
            return r0
        L_0x0015:
            int r1 = r5.getId()
            int r2 = r4.f7389k
            r3 = 1
            if (r1 != r2) goto L_0x001f
            return r3
        L_0x001f:
            java.lang.String r1 = r4.f7390l
            if (r1 != 0) goto L_0x0024
            return r0
        L_0x0024:
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            boolean r1 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto L_0x003f
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r5 = (androidx.constraintlayout.widget.ConstraintLayout.b) r5
            java.lang.String r5 = r5.f7586c0
            if (r5 == 0) goto L_0x003f
            java.lang.String r1 = r4.f7390l
            boolean r5 = r5.matches(r1)
            if (r5 == 0) goto L_0x003f
            return r3
        L_0x003f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.z.m(android.view.View):boolean");
    }

    /* access modifiers changed from: package-private */
    public void o(boolean z10) {
        this.f7382d = !z10;
    }

    /* access modifiers changed from: package-private */
    public void p(int i10) {
        this.f7380b = i10;
    }

    public void q(int i10) {
        this.f7399u = i10;
    }

    public void r(int i10) {
        this.f7401w = i10;
    }

    public void s(int i10) {
        this.f7400v = i10;
    }

    public void t(int i10) {
        this.f7381c = i10;
    }

    public String toString() {
        return "ViewTransition(" + c.i(this.f7394p, this.f7380b) + ")";
    }

    /* access modifiers changed from: package-private */
    public boolean u(int i10) {
        int i11 = this.f7381c;
        return i11 == 1 ? i10 == 0 : i11 == 2 ? i10 == 1 : i11 == 3 && i10 == 0;
    }
}
