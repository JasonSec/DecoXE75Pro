package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.util.m;
import androidx.core.util.q;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d0;
import androidx.core.view.k1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import androidx.core.view.o1;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import s.a;

public class CoordinatorLayout extends ViewGroup implements k1, l1 {
    static final int A = 0;
    static final int B = 1;
    static final int C = 2;
    static final Comparator<View> D = new g();
    private static final q.a<Rect> E = new q.c(12);

    /* renamed from: u  reason: collision with root package name */
    static final String f8020u = "CoordinatorLayout";

    /* renamed from: v  reason: collision with root package name */
    static final String f8021v;

    /* renamed from: w  reason: collision with root package name */
    private static final int f8022w = 0;

    /* renamed from: x  reason: collision with root package name */
    private static final int f8023x = 1;

    /* renamed from: y  reason: collision with root package name */
    static final Class<?>[] f8024y = {Context.class, AttributeSet.class};

    /* renamed from: z  reason: collision with root package name */
    static final ThreadLocal<Map<String, Constructor<c>>> f8025z = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final List<View> f8026a;

    /* renamed from: b  reason: collision with root package name */
    private final a<View> f8027b;

    /* renamed from: c  reason: collision with root package name */
    private final List<View> f8028c;

    /* renamed from: d  reason: collision with root package name */
    private final List<View> f8029d;

    /* renamed from: e  reason: collision with root package name */
    private Paint f8030e;

    /* renamed from: f  reason: collision with root package name */
    private final int[] f8031f;

    /* renamed from: g  reason: collision with root package name */
    private final int[] f8032g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f8033h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f8034i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f8035j;

    /* renamed from: k  reason: collision with root package name */
    private View f8036k;

    /* renamed from: l  reason: collision with root package name */
    private View f8037l;

    /* renamed from: m  reason: collision with root package name */
    private f f8038m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f8039n;

    /* renamed from: o  reason: collision with root package name */
    private WindowInsetsCompat f8040o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f8041p;

    /* renamed from: q  reason: collision with root package name */
    private Drawable f8042q;

    /* renamed from: r  reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f8043r;

    /* renamed from: s  reason: collision with root package name */
    private o1 f8044s;

    /* renamed from: t  reason: collision with root package name */
    private final n1 f8045t;

    @Deprecated
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DefaultBehavior {
        Class<? extends c> value();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface DispatchChangeEvent {
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        SparseArray<Parcelable> f8046c;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f8046c = new SparseArray<>(readInt);
            for (int i10 = 0; i10 < readInt; i10++) {
                this.f8046c.append(iArr[i10], readParcelableArray[i10]);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray<Parcelable> sparseArray = this.f8046c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f8046c.keyAt(i11);
                parcelableArr[i11] = this.f8046c.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }
    }

    class a implements o1 {
        a() {
        }

        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            return CoordinatorLayout.this.Y(windowInsetsCompat);
        }
    }

    public interface b {
        @NonNull
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public static void I(@NonNull View view, @Nullable Object obj) {
            ((e) view.getLayoutParams()).f8066r = obj;
        }

        @Nullable
        public static Object h(@NonNull View view) {
            return ((e) view.getLayoutParams()).f8066r;
        }

        public boolean A(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull Rect rect, boolean z10) {
            return false;
        }

        public void B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull Parcelable parcelable) {
        }

        @Nullable
        public Parcelable C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean D(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10) {
            return false;
        }

        public boolean E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10, int i11) {
            if (i11 == 0) {
                return D(coordinatorLayout, v10, view, view2, i10);
            }
            return false;
        }

        @Deprecated
        public void F(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view) {
        }

        public void G(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10) {
            if (i10 == 0) {
                F(coordinatorLayout, v10, view);
            }
        }

        public boolean H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public boolean d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10) {
            return g(coordinatorLayout, v10) > 0.0f;
        }

        public boolean e(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull Rect rect) {
            return false;
        }

        @ColorInt
        public int f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10) {
            return -16777216;
        }

        @FloatRange(from = 0.0d, to = 1.0d)
        public float g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10) {
            return 0.0f;
        }

        public boolean i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view) {
            return false;
        }

        @NonNull
        public WindowInsetsCompat j(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull WindowInsetsCompat windowInsetsCompat) {
            return windowInsetsCompat;
        }

        public void k(@NonNull e eVar) {
        }

        public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view) {
            return false;
        }

        public void m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view) {
        }

        public void n() {
        }

        public boolean o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
            return false;
        }

        public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10, int i11, int i12, int i13) {
            return false;
        }

        public boolean r(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, float f10, float f11, boolean z10) {
            return false;
        }

        public boolean s(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, float f10, float f11) {
            return false;
        }

        @Deprecated
        public void t(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        }

        public void u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
            if (i12 == 0) {
                t(coordinatorLayout, v10, view, i10, i11, iArr);
            }
        }

        @Deprecated
        public void v(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, int i12, int i13) {
        }

        @Deprecated
        public void w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, int i12, int i13, int i14) {
            if (i14 == 0) {
                v(coordinatorLayout, v10, view, i10, i11, i12, i13);
            }
        }

        public void x(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            w(coordinatorLayout, v10, view, i10, i11, i12, i13, i14);
        }

        @Deprecated
        public void y(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10) {
        }

        public void z(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10, int i11) {
            if (i11 == 0) {
                y(coordinatorLayout, v10, view, view2, i10);
            }
        }
    }

    private class d implements ViewGroup.OnHierarchyChangeListener {
        d() {
        }

        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f8043r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.J(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f8043r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public static class e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        c f8049a;

        /* renamed from: b  reason: collision with root package name */
        boolean f8050b = false;

        /* renamed from: c  reason: collision with root package name */
        public int f8051c = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f8052d = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f8053e = -1;

        /* renamed from: f  reason: collision with root package name */
        int f8054f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f8055g = 0;

        /* renamed from: h  reason: collision with root package name */
        public int f8056h = 0;

        /* renamed from: i  reason: collision with root package name */
        int f8057i;

        /* renamed from: j  reason: collision with root package name */
        int f8058j;

        /* renamed from: k  reason: collision with root package name */
        View f8059k;

        /* renamed from: l  reason: collision with root package name */
        View f8060l;

        /* renamed from: m  reason: collision with root package name */
        private boolean f8061m;

        /* renamed from: n  reason: collision with root package name */
        private boolean f8062n;

        /* renamed from: o  reason: collision with root package name */
        private boolean f8063o;

        /* renamed from: p  reason: collision with root package name */
        private boolean f8064p;

        /* renamed from: q  reason: collision with root package name */
        final Rect f8065q = new Rect();

        /* renamed from: r  reason: collision with root package name */
        Object f8066r;

        public e(int i10, int i11) {
            super(i10, i11);
        }

        e(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.CoordinatorLayout_Layout);
            this.f8051c = obtainStyledAttributes.getInteger(a.j.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f8054f = obtainStyledAttributes.getResourceId(a.j.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f8052d = obtainStyledAttributes.getInteger(a.j.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f8053e = obtainStyledAttributes.getInteger(a.j.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f8055g = obtainStyledAttributes.getInt(a.j.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f8056h = obtainStyledAttributes.getInt(a.j.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            int i10 = a.j.CoordinatorLayout_Layout_layout_behavior;
            boolean hasValue = obtainStyledAttributes.hasValue(i10);
            this.f8050b = hasValue;
            if (hasValue) {
                this.f8049a = CoordinatorLayout.M(context, attributeSet, obtainStyledAttributes.getString(i10));
            }
            obtainStyledAttributes.recycle();
            c cVar = this.f8049a;
            if (cVar != null) {
                cVar.k(this);
            }
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public e(e eVar) {
            super(eVar);
        }

        private void o(View view, CoordinatorLayout coordinatorLayout) {
            View findViewById = coordinatorLayout.findViewById(this.f8054f);
            this.f8059k = findViewById;
            if (findViewById != null) {
                if (findViewById != coordinatorLayout) {
                    ViewParent parent = findViewById.getParent();
                    while (parent != coordinatorLayout && parent != null) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                findViewById = (View) parent;
                            }
                            parent = parent.getParent();
                        } else if (!coordinatorLayout.isInEditMode()) {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f8060l = findViewById;
                    return;
                } else if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (!coordinatorLayout.isInEditMode()) {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f8054f) + " to anchor view " + view);
            }
            this.f8060l = null;
            this.f8059k = null;
        }

        private boolean u(View view, int i10) {
            int d10 = d0.d(((e) view.getLayoutParams()).f8055g, i10);
            return d10 != 0 && (d0.d(this.f8056h, i10) & d10) == d10;
        }

        private boolean v(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f8059k.getId() != this.f8054f) {
                return false;
            }
            View view2 = this.f8059k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f8060l = null;
                    this.f8059k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f8060l = view2;
            return true;
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            return this.f8059k == null && this.f8054f != -1;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x000e, code lost:
            r0 = r1.f8049a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean b(androidx.coordinatorlayout.widget.CoordinatorLayout r2, android.view.View r3, android.view.View r4) {
            /*
                r1 = this;
                android.view.View r0 = r1.f8060l
                if (r4 == r0) goto L_0x001b
                int r0 = androidx.core.view.ViewCompat.Z(r2)
                boolean r0 = r1.u(r4, r0)
                if (r0 != 0) goto L_0x001b
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r0 = r1.f8049a
                if (r0 == 0) goto L_0x0019
                boolean r2 = r0.i(r2, r3, r4)
                if (r2 == 0) goto L_0x0019
                goto L_0x001b
            L_0x0019:
                r2 = 0
                goto L_0x001c
            L_0x001b:
                r2 = 1
            L_0x001c:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.e.b(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View):boolean");
        }

        /* access modifiers changed from: package-private */
        public boolean c() {
            if (this.f8049a == null) {
                this.f8061m = false;
            }
            return this.f8061m;
        }

        /* access modifiers changed from: package-private */
        public View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f8054f == -1) {
                this.f8060l = null;
                this.f8059k = null;
                return null;
            }
            if (this.f8059k == null || !v(view, coordinatorLayout)) {
                o(view, coordinatorLayout);
            }
            return this.f8059k;
        }

        @IdRes
        public int e() {
            return this.f8054f;
        }

        @Nullable
        public c f() {
            return this.f8049a;
        }

        /* access modifiers changed from: package-private */
        public boolean g() {
            return this.f8064p;
        }

        /* access modifiers changed from: package-private */
        public Rect h() {
            return this.f8065q;
        }

        /* access modifiers changed from: package-private */
        public void i() {
            this.f8060l = null;
            this.f8059k = null;
        }

        /* access modifiers changed from: package-private */
        public boolean j(CoordinatorLayout coordinatorLayout, View view) {
            boolean z10 = this.f8061m;
            if (z10) {
                return true;
            }
            c cVar = this.f8049a;
            boolean d10 = (cVar != null ? cVar.d(coordinatorLayout, view) : false) | z10;
            this.f8061m = d10;
            return d10;
        }

        /* access modifiers changed from: package-private */
        public boolean k(int i10) {
            if (i10 == 0) {
                return this.f8062n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f8063o;
        }

        /* access modifiers changed from: package-private */
        public void l() {
            this.f8064p = false;
        }

        /* access modifiers changed from: package-private */
        public void m(int i10) {
            t(i10, false);
        }

        /* access modifiers changed from: package-private */
        public void n() {
            this.f8061m = false;
        }

        public void p(@IdRes int i10) {
            i();
            this.f8054f = i10;
        }

        public void q(@Nullable c cVar) {
            c cVar2 = this.f8049a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.n();
                }
                this.f8049a = cVar;
                this.f8066r = null;
                this.f8050b = true;
                if (cVar != null) {
                    cVar.k(this);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void r(boolean z10) {
            this.f8064p = z10;
        }

        /* access modifiers changed from: package-private */
        public void s(Rect rect) {
            this.f8065q.set(rect);
        }

        /* access modifiers changed from: package-private */
        public void t(int i10, boolean z10) {
            if (i10 == 0) {
                this.f8062n = z10;
            } else if (i10 == 1) {
                this.f8063o = z10;
            }
        }
    }

    class f implements ViewTreeObserver.OnPreDrawListener {
        f() {
        }

        public boolean onPreDraw() {
            CoordinatorLayout.this.J(0);
            return true;
        }
    }

    static class g implements Comparator<View> {
        g() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            float F0 = ViewCompat.F0(view);
            float F02 = ViewCompat.F0(view2);
            if (F0 > F02) {
                return -1;
            }
            return F0 < F02 ? 1 : 0;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Class<?>[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.Class<androidx.coordinatorlayout.widget.CoordinatorLayout> r0 = androidx.coordinatorlayout.widget.CoordinatorLayout.class
            java.lang.Package r0 = r0.getPackage()
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = r0.getName()
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            f8021v = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$g r0 = new androidx.coordinatorlayout.widget.CoordinatorLayout$g
            r0.<init>()
            D = r0
            r0 = 2
            java.lang.Class[] r0 = new java.lang.Class[r0]
            r1 = 0
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            r0[r1] = r2
            r1 = 1
            java.lang.Class<android.util.AttributeSet> r2 = android.util.AttributeSet.class
            r0[r1] = r2
            f8024y = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            f8025z = r0
            androidx.core.util.q$c r0 = new androidx.core.util.q$c
            r1 = 12
            r0.<init>(r1)
            E = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.<clinit>():void");
    }

    public CoordinatorLayout(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.C0182a.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        super(context, attributeSet, i10);
        this.f8026a = new ArrayList();
        this.f8027b = new a<>();
        this.f8028c = new ArrayList();
        this.f8029d = new ArrayList();
        this.f8031f = new int[2];
        this.f8032g = new int[2];
        this.f8045t = new n1(this);
        int[] iArr = a.j.CoordinatorLayout;
        TypedArray obtainStyledAttributes = i10 == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, a.i.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            int[] iArr2 = a.j.CoordinatorLayout;
            if (i10 == 0) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, 0, a.i.Widget_Support_CoordinatorLayout);
            } else {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, i10, 0);
            }
        }
        int resourceId = obtainStyledAttributes.getResourceId(a.j.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f8035j = resources.getIntArray(resourceId);
            float f10 = resources.getDisplayMetrics().density;
            int length = this.f8035j.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr3 = this.f8035j;
                iArr3[i11] = (int) (((float) iArr3[i11]) * f10);
            }
        }
        this.f8042q = obtainStyledAttributes.getDrawable(a.j.CoordinatorLayout_statusBarBackground);
        obtainStyledAttributes.recycle();
        Z();
        super.setOnHierarchyChangeListener(new d());
        if (ViewCompat.V(this) == 0) {
            ViewCompat.R1(this, 1);
        }
    }

    private void B(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        Comparator<View> comparator = D;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean C(View view) {
        return this.f8027b.j(view);
    }

    private void E(View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        Rect e10 = e();
        e10.set(getPaddingLeft() + eVar.leftMargin, getPaddingTop() + eVar.topMargin, (getWidth() - getPaddingRight()) - eVar.rightMargin, (getHeight() - getPaddingBottom()) - eVar.bottomMargin);
        if (this.f8040o != null && ViewCompat.U(this) && !ViewCompat.U(view)) {
            e10.left += this.f8040o.p();
            e10.top += this.f8040o.r();
            e10.right -= this.f8040o.q();
            e10.bottom -= this.f8040o.o();
        }
        Rect e11 = e();
        d0.b(U(eVar.f8051c), view.getMeasuredWidth(), view.getMeasuredHeight(), e10, e11, i10);
        view.layout(e11.left, e11.top, e11.right, e11.bottom);
        Q(e10);
        Q(e11);
    }

    private void F(View view, View view2, int i10) {
        Rect e10 = e();
        Rect e11 = e();
        try {
            v(view2, e10);
            w(view, i10, e10, e11);
            view.layout(e11.left, e11.top, e11.right, e11.bottom);
        } finally {
            Q(e10);
            Q(e11);
        }
    }

    private void G(View view, int i10, int i11) {
        e eVar = (e) view.getLayoutParams();
        int d10 = d0.d(V(eVar.f8051c), i11);
        int i12 = d10 & 7;
        int i13 = d10 & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i11 == 1) {
            i10 = width - i10;
        }
        int y10 = y(i10) - measuredWidth;
        if (i12 == 1) {
            y10 += measuredWidth / 2;
        } else if (i12 == 5) {
            y10 += measuredWidth;
        }
        int i14 = 0;
        if (i13 == 16) {
            i14 = 0 + (measuredHeight / 2);
        } else if (i13 == 80) {
            i14 = measuredHeight + 0;
        }
        int max = Math.max(getPaddingLeft() + eVar.leftMargin, Math.min(y10, ((width - getPaddingRight()) - measuredWidth) - eVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + eVar.topMargin, Math.min(i14, ((height - getPaddingBottom()) - measuredHeight) - eVar.bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    private void H(View view, Rect rect, int i10) {
        boolean z10;
        boolean z11;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        if (ViewCompat.U0(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            e eVar = (e) view.getLayoutParams();
            c f10 = eVar.f();
            Rect e10 = e();
            Rect e11 = e();
            e11.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (f10 == null || !f10.e(this, view, e10)) {
                e10.set(e11);
            } else if (!e11.contains(e10)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + e10.toShortString() + " | Bounds:" + e11.toShortString());
            }
            Q(e11);
            if (e10.isEmpty()) {
                Q(e10);
                return;
            }
            int d10 = d0.d(eVar.f8056h, i10);
            boolean z12 = true;
            if ((d10 & 48) != 48 || (i15 = (e10.top - eVar.topMargin) - eVar.f8058j) >= (i16 = rect.top)) {
                z10 = false;
            } else {
                X(view, i16 - i15);
                z10 = true;
            }
            if ((d10 & 80) == 80 && (height = ((getHeight() - e10.bottom) - eVar.bottomMargin) + eVar.f8058j) < (i14 = rect.bottom)) {
                X(view, height - i14);
                z10 = true;
            }
            if (!z10) {
                X(view, 0);
            }
            if ((d10 & 3) != 3 || (i12 = (e10.left - eVar.leftMargin) - eVar.f8057i) >= (i13 = rect.left)) {
                z11 = false;
            } else {
                W(view, i13 - i12);
                z11 = true;
            }
            if ((d10 & 5) != 5 || (width = ((getWidth() - e10.right) - eVar.rightMargin) + eVar.f8057i) >= (i11 = rect.right)) {
                z12 = z11;
            } else {
                W(view, width - i11);
            }
            if (!z12) {
                W(view, 0);
            }
            Q(e10);
        }
    }

    static c M(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(com.alibaba.android.arouter.utils.b.f17338h)) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f8021v;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<c>>> threadLocal = f8025z;
            Map map = threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f8024y);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (c) constructor.newInstance(new Object[]{context, attributeSet});
        } catch (Exception e10) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e10);
        }
    }

    private boolean N(MotionEvent motionEvent, int i10) {
        MotionEvent motionEvent2 = motionEvent;
        int i11 = i10;
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f8028c;
        B(list);
        int size = list.size();
        MotionEvent motionEvent3 = null;
        boolean z10 = false;
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view = list.get(i12);
            e eVar = (e) view.getLayoutParams();
            c f10 = eVar.f();
            if ((!z10 && !z11) || actionMasked == 0) {
                if (!z10 && f10 != null) {
                    if (i11 == 0) {
                        z10 = f10.o(this, view, motionEvent2);
                    } else if (i11 == 1) {
                        z10 = f10.H(this, view, motionEvent2);
                    }
                    if (z10) {
                        this.f8036k = view;
                    }
                }
                boolean c10 = eVar.c();
                boolean j10 = eVar.j(this, view);
                z11 = j10 && !c10;
                if (j10 && !z11) {
                    break;
                }
            } else if (f10 != null) {
                if (motionEvent3 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent3 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i11 == 0) {
                    f10.o(this, view, motionEvent3);
                } else if (i11 == 1) {
                    f10.H(this, view, motionEvent3);
                }
            }
        }
        list.clear();
        return z10;
    }

    private void O() {
        this.f8026a.clear();
        this.f8027b.c();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            e A2 = A(childAt);
            A2.d(this, childAt);
            this.f8027b.b(childAt);
            for (int i11 = 0; i11 < childCount; i11++) {
                if (i11 != i10) {
                    View childAt2 = getChildAt(i11);
                    if (A2.b(this, childAt, childAt2)) {
                        if (!this.f8027b.d(childAt2)) {
                            this.f8027b.b(childAt2);
                        }
                        this.f8027b.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f8026a.addAll(this.f8027b.i());
        Collections.reverse(this.f8026a);
    }

    private static void Q(@NonNull Rect rect) {
        rect.setEmpty();
        E.a(rect);
    }

    private void S(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            c f10 = ((e) childAt.getLayoutParams()).f();
            if (f10 != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z10) {
                    f10.o(this, childAt, obtain);
                } else {
                    f10.H(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            ((e) getChildAt(i11).getLayoutParams()).n();
        }
        this.f8036k = null;
        this.f8033h = false;
    }

    private static int T(int i10) {
        if (i10 == 0) {
            return 17;
        }
        return i10;
    }

    private static int U(int i10) {
        if ((i10 & 7) == 0) {
            i10 |= d0.f9814b;
        }
        return (i10 & 112) == 0 ? i10 | 48 : i10;
    }

    private static int V(int i10) {
        if (i10 == 0) {
            return 8388661;
        }
        return i10;
    }

    private void W(View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        int i11 = eVar.f8057i;
        if (i11 != i10) {
            ViewCompat.e1(view, i10 - i11);
            eVar.f8057i = i10;
        }
    }

    private void X(View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        int i11 = eVar.f8058j;
        if (i11 != i10) {
            ViewCompat.f1(view, i10 - i11);
            eVar.f8058j = i10;
        }
    }

    private void Z() {
        if (ViewCompat.U(this)) {
            if (this.f8044s == null) {
                this.f8044s = new a();
            }
            ViewCompat.a2(this, this.f8044s);
            setSystemUiVisibility(1280);
            return;
        }
        ViewCompat.a2(this, (o1) null);
    }

    @NonNull
    private static Rect e() {
        Rect acquire = E.acquire();
        return acquire == null ? new Rect() : acquire;
    }

    private static int g(int i10, int i11, int i12) {
        return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
    }

    private void h(e eVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + eVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - eVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + eVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - eVar.bottomMargin));
        rect.set(max, max2, i10 + max, i11 + max2);
    }

    private WindowInsetsCompat i(WindowInsetsCompat windowInsetsCompat) {
        c f10;
        if (windowInsetsCompat.A()) {
            return windowInsetsCompat;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (ViewCompat.U(childAt) && (f10 = ((e) childAt.getLayoutParams()).f()) != null) {
                windowInsetsCompat = f10.j(this, childAt, windowInsetsCompat);
                if (windowInsetsCompat.A()) {
                    break;
                }
            }
        }
        return windowInsetsCompat;
    }

    private void x(View view, int i10, Rect rect, Rect rect2, e eVar, int i11, int i12) {
        int d10 = d0.d(T(eVar.f8051c), i10);
        int d11 = d0.d(U(eVar.f8052d), i10);
        int i13 = d10 & 7;
        int i14 = d10 & 112;
        int i15 = d11 & 7;
        int i16 = d11 & 112;
        int width = i15 != 1 ? i15 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i16 != 16 ? i16 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i13 == 1) {
            width -= i11 / 2;
        } else if (i13 != 5) {
            width -= i11;
        }
        if (i14 == 16) {
            height -= i12 / 2;
        } else if (i14 != 80) {
            height -= i12;
        }
        rect2.set(width, height, i11 + width, i12 + height);
    }

    private int y(int i10) {
        StringBuilder sb2;
        int[] iArr = this.f8035j;
        if (iArr == null) {
            sb2 = new StringBuilder();
            sb2.append("No keylines defined for ");
            sb2.append(this);
            sb2.append(" - attempted index lookup ");
            sb2.append(i10);
        } else if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        } else {
            sb2 = new StringBuilder();
            sb2.append("Keyline index ");
            sb2.append(i10);
            sb2.append(" out of range for ");
            sb2.append(this);
        }
        Log.e(f8020u, sb2.toString());
        return 0;
    }

    /* access modifiers changed from: package-private */
    public e A(View view) {
        e eVar = (e) view.getLayoutParams();
        if (!eVar.f8050b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e(f8020u, "Attached behavior class is null");
                }
                eVar.q(behavior);
            } else {
                DefaultBehavior defaultBehavior = null;
                for (Class cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    defaultBehavior = (DefaultBehavior) cls.getAnnotation(DefaultBehavior.class);
                    if (defaultBehavior != null) {
                        break;
                    }
                }
                if (defaultBehavior != null) {
                    try {
                        eVar.q((c) defaultBehavior.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e10) {
                        Log.e(f8020u, "Default behavior class " + defaultBehavior.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                    }
                }
            }
            eVar.f8050b = true;
        }
        return eVar;
    }

    public boolean D(@NonNull View view, int i10, int i11) {
        Rect e10 = e();
        v(view, e10);
        try {
            return e10.contains(i10, i11);
        } finally {
            Q(e10);
        }
    }

    /* access modifiers changed from: package-private */
    public void I(View view, int i10) {
        c f10;
        View view2 = view;
        e eVar = (e) view.getLayoutParams();
        if (eVar.f8059k != null) {
            Rect e10 = e();
            Rect e11 = e();
            Rect e12 = e();
            v(eVar.f8059k, e10);
            boolean z10 = false;
            p(view2, false, e11);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i11 = measuredHeight;
            x(view, i10, e10, e12, eVar, measuredWidth, measuredHeight);
            if (!(e12.left == e11.left && e12.top == e11.top)) {
                z10 = true;
            }
            h(eVar, e12, measuredWidth, i11);
            int i12 = e12.left - e11.left;
            int i13 = e12.top - e11.top;
            if (i12 != 0) {
                ViewCompat.e1(view2, i12);
            }
            if (i13 != 0) {
                ViewCompat.f1(view2, i13);
            }
            if (z10 && (f10 = eVar.f()) != null) {
                f10.l(this, view2, eVar.f8059k);
            }
            Q(e10);
            Q(e11);
            Q(e12);
        }
    }

    /* access modifiers changed from: package-private */
    public final void J(int i10) {
        boolean z10;
        int i11 = i10;
        int Z = ViewCompat.Z(this);
        int size = this.f8026a.size();
        Rect e10 = e();
        Rect e11 = e();
        Rect e12 = e();
        for (int i12 = 0; i12 < size; i12++) {
            View view = this.f8026a.get(i12);
            e eVar = (e) view.getLayoutParams();
            if (i11 != 0 || view.getVisibility() != 8) {
                for (int i13 = 0; i13 < i12; i13++) {
                    if (eVar.f8060l == this.f8026a.get(i13)) {
                        I(view, Z);
                    }
                }
                p(view, true, e11);
                if (eVar.f8055g != 0 && !e11.isEmpty()) {
                    int d10 = d0.d(eVar.f8055g, Z);
                    int i14 = d10 & 112;
                    if (i14 == 48) {
                        e10.top = Math.max(e10.top, e11.bottom);
                    } else if (i14 == 80) {
                        e10.bottom = Math.max(e10.bottom, getHeight() - e11.top);
                    }
                    int i15 = d10 & 7;
                    if (i15 == 3) {
                        e10.left = Math.max(e10.left, e11.right);
                    } else if (i15 == 5) {
                        e10.right = Math.max(e10.right, getWidth() - e11.left);
                    }
                }
                if (eVar.f8056h != 0 && view.getVisibility() == 0) {
                    H(view, e10, Z);
                }
                if (i11 != 2) {
                    z(view, e12);
                    if (!e12.equals(e11)) {
                        P(view, e11);
                    }
                }
                for (int i16 = i12 + 1; i16 < size; i16++) {
                    View view2 = this.f8026a.get(i16);
                    e eVar2 = (e) view2.getLayoutParams();
                    c f10 = eVar2.f();
                    if (f10 != null && f10.i(this, view2, view)) {
                        if (i11 != 0 || !eVar2.g()) {
                            if (i11 != 2) {
                                z10 = f10.l(this, view2, view);
                            } else {
                                f10.m(this, view2, view);
                                z10 = true;
                            }
                            if (i11 == 1) {
                                eVar2.r(z10);
                            }
                        } else {
                            eVar2.l();
                        }
                    }
                }
            }
        }
        Q(e10);
        Q(e11);
        Q(e12);
    }

    public void K(@NonNull View view, int i10) {
        e eVar = (e) view.getLayoutParams();
        if (!eVar.a()) {
            View view2 = eVar.f8059k;
            if (view2 != null) {
                F(view, view2, i10);
                return;
            }
            int i11 = eVar.f8053e;
            if (i11 >= 0) {
                G(view, i11, i10);
            } else {
                E(view, i10);
            }
        } else {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
    }

    public void L(View view, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    /* access modifiers changed from: package-private */
    public void P(View view, Rect rect) {
        ((e) view.getLayoutParams()).s(rect);
    }

    /* access modifiers changed from: package-private */
    public void R() {
        if (this.f8034i && this.f8038m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f8038m);
        }
        this.f8039n = false;
    }

    /* access modifiers changed from: package-private */
    public final WindowInsetsCompat Y(WindowInsetsCompat windowInsetsCompat) {
        if (m.a(this.f8040o, windowInsetsCompat)) {
            return windowInsetsCompat;
        }
        this.f8040o = windowInsetsCompat;
        boolean z10 = true;
        boolean z11 = windowInsetsCompat != null && windowInsetsCompat.r() > 0;
        this.f8041p = z11;
        if (z11 || getBackground() != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
        WindowInsetsCompat i10 = i(windowInsetsCompat);
        requestLayout();
        return i10;
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    /* access modifiers changed from: protected */
    public boolean drawChild(Canvas canvas, View view, long j10) {
        e eVar = (e) view.getLayoutParams();
        c cVar = eVar.f8049a;
        if (cVar != null) {
            float g10 = cVar.g(this, view);
            if (g10 > 0.0f) {
                if (this.f8030e == null) {
                    this.f8030e = new Paint();
                }
                this.f8030e.setColor(eVar.f8049a.f(this, view));
                this.f8030e.setAlpha(g(Math.round(g10 * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect((float) view.getLeft(), (float) view.getTop(), (float) view.getRight(), (float) view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect((float) getPaddingLeft(), (float) getPaddingTop(), (float) (getWidth() - getPaddingRight()), (float) (getHeight() - getPaddingBottom()), this.f8030e);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f8042q;
        boolean z10 = false;
        if (drawable != null && drawable.isStateful()) {
            z10 = false | drawable.setState(drawableState);
        }
        if (z10) {
            invalidate();
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        if (this.f8034i) {
            if (this.f8038m == null) {
                this.f8038m = new f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f8038m);
        }
        this.f8039n = true;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final List<View> getDependencySortedChildren() {
        O();
        return Collections.unmodifiableList(this.f8026a);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f8040o;
    }

    public int getNestedScrollAxes() {
        return this.f8045t.a();
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.f8042q;
    }

    /* access modifiers changed from: protected */
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    /* access modifiers changed from: protected */
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    public void j(@NonNull View view) {
        List g10 = this.f8027b.g(view);
        if (g10 != null && !g10.isEmpty()) {
            for (int i10 = 0; i10 < g10.size(); i10++) {
                View view2 = (View) g10.get(i10);
                c f10 = ((e) view2.getLayoutParams()).f();
                if (f10 != null) {
                    f10.l(this, view2, view);
                }
            }
        }
    }

    public boolean k(@NonNull View view, @NonNull View view2) {
        boolean z10 = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect e10 = e();
        p(view, view.getParent() != this, e10);
        Rect e11 = e();
        p(view2, view2.getParent() != this, e11);
        try {
            if (e10.left <= e11.right && e10.top <= e11.bottom && e10.right >= e11.left && e10.bottom >= e11.top) {
                z10 = true;
            }
            return z10;
        } finally {
            Q(e10);
            Q(e11);
        }
    }

    /* access modifiers changed from: package-private */
    public void l() {
        int childCount = getChildCount();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            } else if (C(getChildAt(i10))) {
                z10 = true;
                break;
            } else {
                i10++;
            }
        }
        if (z10 == this.f8039n) {
            return;
        }
        if (z10) {
            f();
        } else {
            R();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: m */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    /* renamed from: n */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    /* renamed from: o */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public void o0(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        c f10;
        boolean z10;
        int i15;
        int childCount = getChildCount();
        boolean z11 = false;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.k(i14) && (f10 = eVar.f()) != null) {
                    int[] iArr2 = this.f8031f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    f10.x(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    int[] iArr3 = this.f8031f;
                    i16 = i12 > 0 ? Math.max(i16, iArr3[0]) : Math.min(i16, iArr3[0]);
                    if (i13 > 0) {
                        z10 = true;
                        i15 = Math.max(i17, this.f8031f[1]);
                    } else {
                        z10 = true;
                        i15 = Math.min(i17, this.f8031f[1]);
                    }
                    i17 = i15;
                    z11 = z10;
                }
            }
        }
        iArr[0] = iArr[0] + i16;
        iArr[1] = iArr[1] + i17;
        if (z11) {
            J(1);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        S(false);
        if (this.f8039n) {
            if (this.f8038m == null) {
                this.f8038m = new f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f8038m);
        }
        if (this.f8040o == null && ViewCompat.U(this)) {
            ViewCompat.v1(this);
        }
        this.f8034i = true;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        S(false);
        if (this.f8039n && this.f8038m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f8038m);
        }
        View view = this.f8037l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f8034i = false;
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f8041p && this.f8042q != null) {
            WindowInsetsCompat windowInsetsCompat = this.f8040o;
            int r10 = windowInsetsCompat != null ? windowInsetsCompat.r() : 0;
            if (r10 > 0) {
                this.f8042q.setBounds(0, 0, getWidth(), r10);
                this.f8042q.draw(canvas);
            }
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            S(true);
        }
        boolean N = N(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            S(true);
        }
        return N;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        c f10;
        int Z = ViewCompat.Z(this);
        int size = this.f8026a.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = this.f8026a.get(i14);
            if (view.getVisibility() != 8 && ((f10 = ((e) view.getLayoutParams()).f()) == null || !f10.p(this, view, Z))) {
                K(view, Z);
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x011a, code lost:
        if (r0.q(r30, r20, r11, r21, r23, 0) == false) goto L_0x012a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x011d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r31, int r32) {
        /*
            r30 = this;
            r7 = r30
            r30.O()
            r30.l()
            int r8 = r30.getPaddingLeft()
            int r0 = r30.getPaddingTop()
            int r9 = r30.getPaddingRight()
            int r1 = r30.getPaddingBottom()
            int r10 = androidx.core.view.ViewCompat.Z(r30)
            r2 = 1
            if (r10 != r2) goto L_0x0021
            r12 = r2
            goto L_0x0022
        L_0x0021:
            r12 = 0
        L_0x0022:
            int r13 = android.view.View.MeasureSpec.getMode(r31)
            int r14 = android.view.View.MeasureSpec.getSize(r31)
            int r15 = android.view.View.MeasureSpec.getMode(r32)
            int r16 = android.view.View.MeasureSpec.getSize(r32)
            int r17 = r8 + r9
            int r18 = r0 + r1
            int r0 = r30.getSuggestedMinimumWidth()
            int r1 = r30.getSuggestedMinimumHeight()
            androidx.core.view.WindowInsetsCompat r3 = r7.f8040o
            if (r3 == 0) goto L_0x004b
            boolean r3 = androidx.core.view.ViewCompat.U(r30)
            if (r3 == 0) goto L_0x004b
            r19 = r2
            goto L_0x004d
        L_0x004b:
            r19 = 0
        L_0x004d:
            java.util.List<android.view.View> r2 = r7.f8026a
            int r6 = r2.size()
            r5 = r0
            r4 = r1
            r2 = 0
            r3 = 0
        L_0x0057:
            if (r3 >= r6) goto L_0x016f
            java.util.List<android.view.View> r0 = r7.f8026a
            java.lang.Object r0 = r0.get(r3)
            r20 = r0
            android.view.View r20 = (android.view.View) r20
            int r0 = r20.getVisibility()
            r1 = 8
            if (r0 != r1) goto L_0x0073
            r22 = r3
            r29 = r6
            r28 = r8
            goto L_0x0167
        L_0x0073:
            android.view.ViewGroup$LayoutParams r0 = r20.getLayoutParams()
            r1 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$e r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.e) r1
            int r0 = r1.f8053e
            if (r0 < 0) goto L_0x00ba
            if (r13 == 0) goto L_0x00ba
            int r0 = r7.y(r0)
            int r11 = r1.f8051c
            int r11 = V(r11)
            int r11 = androidx.core.view.d0.d(r11, r10)
            r11 = r11 & 7
            r22 = r2
            r2 = 3
            if (r11 != r2) goto L_0x0097
            if (r12 == 0) goto L_0x009c
        L_0x0097:
            r2 = 5
            if (r11 != r2) goto L_0x00a8
            if (r12 == 0) goto L_0x00a8
        L_0x009c:
            int r2 = r14 - r9
            int r2 = r2 - r0
            r0 = 0
            int r2 = java.lang.Math.max(r0, r2)
            r11 = r0
            r21 = r2
            goto L_0x00bf
        L_0x00a8:
            if (r11 != r2) goto L_0x00ac
            if (r12 == 0) goto L_0x00b1
        L_0x00ac:
            r2 = 3
            if (r11 != r2) goto L_0x00bc
            if (r12 == 0) goto L_0x00bc
        L_0x00b1:
            int r0 = r0 - r8
            r11 = 0
            int r0 = java.lang.Math.max(r11, r0)
            r21 = r0
            goto L_0x00bf
        L_0x00ba:
            r22 = r2
        L_0x00bc:
            r11 = 0
            r21 = r11
        L_0x00bf:
            if (r19 == 0) goto L_0x00f1
            boolean r0 = androidx.core.view.ViewCompat.U(r20)
            if (r0 != 0) goto L_0x00f1
            androidx.core.view.WindowInsetsCompat r0 = r7.f8040o
            int r0 = r0.p()
            androidx.core.view.WindowInsetsCompat r2 = r7.f8040o
            int r2 = r2.q()
            int r0 = r0 + r2
            androidx.core.view.WindowInsetsCompat r2 = r7.f8040o
            int r2 = r2.r()
            androidx.core.view.WindowInsetsCompat r11 = r7.f8040o
            int r11 = r11.o()
            int r2 = r2 + r11
            int r0 = r14 - r0
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r13)
            int r2 = r16 - r2
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r15)
            r11 = r0
            r23 = r2
            goto L_0x00f5
        L_0x00f1:
            r11 = r31
            r23 = r32
        L_0x00f5:
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r0 = r1.f()
            if (r0 == 0) goto L_0x011d
            r24 = 0
            r2 = r1
            r1 = r30
            r26 = r2
            r25 = r22
            r2 = r20
            r22 = r3
            r3 = r11
            r27 = r4
            r4 = r21
            r28 = r8
            r8 = r5
            r5 = r23
            r29 = r6
            r6 = r24
            boolean r0 = r0.q(r1, r2, r3, r4, r5, r6)
            if (r0 != 0) goto L_0x0137
            goto L_0x012a
        L_0x011d:
            r26 = r1
            r27 = r4
            r29 = r6
            r28 = r8
            r25 = r22
            r22 = r3
            r8 = r5
        L_0x012a:
            r5 = 0
            r0 = r30
            r1 = r20
            r2 = r11
            r3 = r21
            r4 = r23
            r0.L(r1, r2, r3, r4, r5)
        L_0x0137:
            int r0 = r20.getMeasuredWidth()
            int r0 = r17 + r0
            r1 = r26
            int r2 = r1.leftMargin
            int r0 = r0 + r2
            int r2 = r1.rightMargin
            int r0 = r0 + r2
            int r0 = java.lang.Math.max(r8, r0)
            int r2 = r20.getMeasuredHeight()
            int r2 = r18 + r2
            int r3 = r1.topMargin
            int r2 = r2 + r3
            int r1 = r1.bottomMargin
            int r2 = r2 + r1
            r1 = r27
            int r1 = java.lang.Math.max(r1, r2)
            int r2 = r20.getMeasuredState()
            r11 = r25
            int r2 = android.view.View.combineMeasuredStates(r11, r2)
            r5 = r0
            r4 = r1
        L_0x0167:
            int r3 = r22 + 1
            r8 = r28
            r6 = r29
            goto L_0x0057
        L_0x016f:
            r11 = r2
            r1 = r4
            r8 = r5
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0 = r0 & r11
            r2 = r31
            int r0 = android.view.View.resolveSizeAndState(r8, r2, r0)
            int r2 = r11 << 16
            r3 = r32
            int r1 = android.view.View.resolveSizeAndState(r1, r3, r2)
            r7.setMeasuredDimension(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        c f12;
        int childCount = getChildCount();
        boolean z11 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.k(0) && (f12 = eVar.f()) != null) {
                    z11 |= f12.r(this, childAt, view, f10, f11, z10);
                }
            }
        }
        if (z11) {
            J(1);
        }
        return z11;
    }

    public boolean onNestedPreFling(View view, float f10, float f11) {
        c f12;
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.k(0) && (f12 = eVar.f()) != null) {
                    z10 |= f12.s(this, childAt, view, f10, f11);
                }
            }
        }
        return z10;
    }

    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        u(view, i10, i11, iArr, 0);
    }

    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        q0(view, i10, i11, i12, i13, 0);
    }

    public void onNestedScrollAccepted(View view, View view2, int i10) {
        r(view, view2, i10, 0);
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        SparseArray<Parcelable> sparseArray = savedState.f8046c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            c f10 = A(childAt).f();
            if (!(id2 == -1 || f10 == null || (parcelable2 = sparseArray.get(id2)) == null)) {
                f10.B(this, childAt, parcelable2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        Parcelable C2;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            c f10 = ((e) childAt.getLayoutParams()).f();
            if (!(id2 == -1 || f10 == null || (C2 = f10.C(this, childAt)) == null)) {
                sparseArray.append(id2, C2);
            }
        }
        savedState.f8046c = sparseArray;
        return savedState;
    }

    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return r0(view, view2, i10, 0);
    }

    public void onStopNestedScroll(View view) {
        t(view, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r3 != false) goto L_0x0016;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.f8036k
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0015
            boolean r3 = r0.N(r1, r4)
            if (r3 == 0) goto L_0x002b
            goto L_0x0016
        L_0x0015:
            r3 = r5
        L_0x0016:
            android.view.View r6 = r0.f8036k
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$e r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.e) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f()
            if (r6 == 0) goto L_0x002b
            android.view.View r7 = r0.f8036k
            boolean r6 = r6.H(r0, r7, r1)
            goto L_0x002c
        L_0x002b:
            r6 = r5
        L_0x002c:
            android.view.View r7 = r0.f8036k
            r8 = 0
            if (r7 != 0) goto L_0x0037
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L_0x004a
        L_0x0037:
            if (r3 == 0) goto L_0x004a
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L_0x004a:
            if (r8 == 0) goto L_0x004f
            r8.recycle()
        L_0x004f:
            if (r2 == r4) goto L_0x0054
            r1 = 3
            if (r2 != r1) goto L_0x0057
        L_0x0054:
            r0.S(r5)
        L_0x0057:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* access modifiers changed from: package-private */
    public void p(View view, boolean z10, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            v(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @NonNull
    public List<View> q(@NonNull View view) {
        List<View> h10 = this.f8027b.h(view);
        this.f8029d.clear();
        if (h10 != null) {
            this.f8029d.addAll(h10);
        }
        return this.f8029d;
    }

    public void q0(View view, int i10, int i11, int i12, int i13, int i14) {
        o0(view, i10, i11, i12, i13, 0, this.f8032g);
    }

    public void r(View view, View view2, int i10, int i11) {
        c f10;
        this.f8045t.c(view, view2, i10, i11);
        this.f8037l = view2;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.k(i11) && (f10 = eVar.f()) != null) {
                f10.z(this, childAt, view, view2, i10, i11);
            }
        }
    }

    public boolean r0(View view, View view2, int i10, int i11) {
        int i12 = i11;
        int childCount = getChildCount();
        int i13 = 0;
        boolean z10 = false;
        while (true) {
            if (i13 >= childCount) {
                return z10;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                c f10 = eVar.f();
                if (f10 != null) {
                    boolean E2 = f10.E(this, childAt, view, view2, i10, i11);
                    z10 |= E2;
                    eVar.t(i12, E2);
                } else {
                    eVar.t(i12, false);
                }
            }
            i13++;
        }
    }

    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        c f10 = ((e) view.getLayoutParams()).f();
        if (f10 == null || !f10.A(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10 && !this.f8033h) {
            S(false);
            this.f8033h = true;
        }
    }

    @NonNull
    public List<View> s(@NonNull View view) {
        List g10 = this.f8027b.g(view);
        this.f8029d.clear();
        if (g10 != null) {
            this.f8029d.addAll(g10);
        }
        return this.f8029d;
    }

    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        Z();
    }

    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f8043r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f8042q;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f8042q = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f8042q.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.d.m(this.f8042q, ViewCompat.Z(this));
                this.f8042q.setVisible(getVisibility() == 0, false);
                this.f8042q.setCallback(this);
            }
            ViewCompat.n1(this);
        }
    }

    public void setStatusBarBackgroundColor(@ColorInt int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(@DrawableRes int i10) {
        setStatusBarBackground(i10 != 0 ? ContextCompat.getDrawable(getContext(), i10) : null);
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f8042q;
        if (drawable != null && drawable.isVisible() != z10) {
            this.f8042q.setVisible(z10, false);
        }
    }

    public void t(View view, int i10) {
        this.f8045t.e(view, i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            e eVar = (e) childAt.getLayoutParams();
            if (eVar.k(i10)) {
                c f10 = eVar.f();
                if (f10 != null) {
                    f10.G(this, childAt, view, i10);
                }
                eVar.m(i10);
                eVar.l();
            }
        }
        this.f8037l = null;
    }

    public void u(View view, int i10, int i11, int[] iArr, int i12) {
        c f10;
        int childCount = getChildCount();
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() == 8) {
                int i16 = i12;
            } else {
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.k(i12) && (f10 = eVar.f()) != null) {
                    int[] iArr2 = this.f8031f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    f10.u(this, childAt, view, i10, i11, iArr2, i12);
                    int[] iArr3 = this.f8031f;
                    i13 = i10 > 0 ? Math.max(i13, iArr3[0]) : Math.min(i13, iArr3[0]);
                    int[] iArr4 = this.f8031f;
                    i14 = i11 > 0 ? Math.max(i14, iArr4[1]) : Math.min(i14, iArr4[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = i13;
        iArr[1] = i14;
        if (z10) {
            J(1);
        }
    }

    /* access modifiers changed from: package-private */
    public void v(View view, Rect rect) {
        b.a(this, view, rect);
    }

    /* access modifiers changed from: protected */
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8042q;
    }

    /* access modifiers changed from: package-private */
    public void w(View view, int i10, Rect rect, Rect rect2) {
        e eVar = (e) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        x(view, i10, rect, rect2, eVar, measuredWidth, measuredHeight);
        h(eVar, rect2, measuredWidth, measuredHeight);
    }

    /* access modifiers changed from: package-private */
    public void z(View view, Rect rect) {
        rect.set(((e) view.getLayoutParams()).h());
    }
}
