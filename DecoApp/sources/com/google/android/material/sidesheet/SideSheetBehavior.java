package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.view.accessibility.m0;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.d;
import com.google.android.material.resources.c;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import v2.a;

public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements Sheet<j> {
    private static final int C = a.m.side_sheet_accessibility_pane_title;
    static final int D = 500;
    private static final float E = 0.5f;
    private static final float F = 0.1f;
    private static final int G = -1;
    private static final int H = a.n.Widget_Material3_SideSheet;
    @NonNull
    private final Set<j> A = new LinkedHashSet();
    private final d.c B = new a();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public c f24828f;

    /* renamed from: g  reason: collision with root package name */
    private float f24829g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private MaterialShapeDrawable f24830h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private ColorStateList f24831i;

    /* renamed from: j  reason: collision with root package name */
    private n f24832j;

    /* renamed from: k  reason: collision with root package name */
    private final SideSheetBehavior<V>.defpackage.b f24833k = new b();

    /* renamed from: l  reason: collision with root package name */
    private float f24834l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f24835m = true;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public int f24836n = 5;

    /* renamed from: o  reason: collision with root package name */
    private int f24837o = 5;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public d f24838p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f24839q;

    /* renamed from: r  reason: collision with root package name */
    private float f24840r = 0.1f;

    /* renamed from: s  reason: collision with root package name */
    private int f24841s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public int f24842t;

    /* renamed from: u  reason: collision with root package name */
    private int f24843u;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    public WeakReference<V> f24844v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private WeakReference<View> f24845w;
    @IdRes

    /* renamed from: x  reason: collision with root package name */
    private int f24846x = -1;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private VelocityTracker f24847y;

    /* renamed from: z  reason: collision with root package name */
    private int f24848z;

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        final int f24849c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Nullable
            /* renamed from: a */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @NonNull
            /* renamed from: b */
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @NonNull
            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f24849c = parcel.readInt();
        }

        public SavedState(Parcelable parcelable, @NonNull SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f24849c = sideSheetBehavior.f24836n;
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f24849c);
        }
    }

    class a extends d.c {
        a() {
        }

        public int a(@NonNull View view, int i10, int i11) {
            return x.a.e(i10, SideSheetBehavior.this.h0(), SideSheetBehavior.this.f24842t);
        }

        public int b(@NonNull View view, int i10, int i11) {
            return view.getTop();
        }

        public int d(@NonNull View view) {
            return SideSheetBehavior.this.f24842t;
        }

        public void j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f24835m) {
                SideSheetBehavior.this.H0(1);
            }
        }

        public void k(@NonNull View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View f02 = SideSheetBehavior.this.f0();
            if (!(f02 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) f02.getLayoutParams()) == null)) {
                SideSheetBehavior.this.f24828f.j(marginLayoutParams, view.getLeft(), view.getRight());
                f02.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.Z(view, i10);
        }

        public void l(@NonNull View view, float f10, float f11) {
            int c10 = SideSheetBehavior.this.f24828f.c(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.M0(view, c10, sideSheetBehavior.L0());
        }

        public boolean m(@NonNull View view, int i10) {
            return (SideSheetBehavior.this.f24836n == 1 || SideSheetBehavior.this.f24844v == null || SideSheetBehavior.this.f24844v.get() != view) ? false : true;
        }
    }

    class b {

        /* renamed from: a  reason: collision with root package name */
        private int f24851a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f24852b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f24853c = new i(this);

        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c() {
            this.f24852b = false;
            if (SideSheetBehavior.this.f24838p != null && SideSheetBehavior.this.f24838p.o(true)) {
                b(this.f24851a);
            } else if (SideSheetBehavior.this.f24836n == 2) {
                SideSheetBehavior.this.H0(this.f24851a);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(int i10) {
            if (SideSheetBehavior.this.f24844v != null && SideSheetBehavior.this.f24844v.get() != null) {
                this.f24851a = i10;
                if (!this.f24852b) {
                    ViewCompat.p1((View) SideSheetBehavior.this.f24844v.get(), this.f24853c);
                    this.f24852b = true;
                }
            }
        }
    }

    public SideSheetBehavior() {
    }

    public SideSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.SideSheetBehavior_Layout);
        int i10 = a.o.SideSheetBehavior_Layout_backgroundTint;
        if (obtainStyledAttributes.hasValue(i10)) {
            this.f24831i = c.a(context, obtainStyledAttributes, i10);
        }
        if (obtainStyledAttributes.hasValue(a.o.SideSheetBehavior_Layout_shapeAppearance)) {
            this.f24832j = n.e(context, attributeSet, 0, H).m();
        }
        int i11 = a.o.SideSheetBehavior_Layout_coplanarSiblingViewId;
        if (obtainStyledAttributes.hasValue(i11)) {
            D0(obtainStyledAttributes.getResourceId(i11, -1));
        }
        Y(context);
        this.f24834l = obtainStyledAttributes.getDimension(a.o.SideSheetBehavior_Layout_android_elevation, -1.0f);
        E0(obtainStyledAttributes.getBoolean(a.o.SideSheetBehavior_Layout_behavior_draggable, true));
        obtainStyledAttributes.recycle();
        G0(g0());
        this.f24829g = (float) ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    private void A0() {
        VelocityTracker velocityTracker = this.f24847y;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f24847y = null;
        }
    }

    private void B0(@NonNull V v10, Runnable runnable) {
        if (u0(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void G0(int i10) {
        c cVar = this.f24828f;
        if (cVar != null && cVar.g() == i10) {
            return;
        }
        if (i10 == 0) {
            this.f24828f = new a(this);
            return;
        }
        throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be " + 0);
    }

    private boolean I0() {
        return this.f24838p != null && (this.f24835m || this.f24836n == 1);
    }

    private boolean K0(@NonNull V v10) {
        return (v10.isShown() || ViewCompat.J(v10) != null) && this.f24835m;
    }

    /* access modifiers changed from: private */
    public void M0(View view, int i10, boolean z10) {
        if (this.f24828f.h(view, i10, z10)) {
            H0(2);
            this.f24833k.b(i10);
            return;
        }
        H0(i10);
    }

    private void N0() {
        View view;
        WeakReference<V> weakReference = this.f24844v;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            ViewCompat.r1(view, 262144);
            ViewCompat.r1(view, 1048576);
            if (this.f24836n != 5) {
                z0(view, f0.a.f9742z, 5);
            }
            if (this.f24836n != 3) {
                z0(view, f0.a.f9740x, 3);
            }
        }
    }

    private void O0(@NonNull View view) {
        int i10 = this.f24836n == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    private int U(int i10, V v10) {
        int i11 = this.f24836n;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f24828f.f(v10);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f24828f.e();
        }
        throw new IllegalStateException("Unexpected value: " + this.f24836n);
    }

    private float V(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    private void W() {
        WeakReference<View> weakReference = this.f24845w;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f24845w = null;
    }

    private m0 X(int i10) {
        return new h(this, i10);
    }

    private void Y(@NonNull Context context) {
        if (this.f24832j != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f24832j);
            this.f24830h = materialShapeDrawable;
            materialShapeDrawable.Z(context);
            ColorStateList colorStateList = this.f24831i;
            if (colorStateList != null) {
                this.f24830h.o0(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(16842801, typedValue, true);
            this.f24830h.setTint(typedValue.data);
        }
    }

    /* access modifiers changed from: private */
    public void Z(@NonNull View view, int i10) {
        if (!this.A.isEmpty()) {
            float b10 = this.f24828f.b(i10);
            for (j b11 : this.A) {
                b11.b(view, b10);
            }
        }
    }

    private void a0(View view) {
        if (ViewCompat.J(view) == null) {
            ViewCompat.E1(view, view.getResources().getString(C));
        }
    }

    @NonNull
    public static <V extends View> SideSheetBehavior<V> c0(@NonNull V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.e) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.e) layoutParams).f();
            if (f10 instanceof SideSheetBehavior) {
                return (SideSheetBehavior) f10;
            }
            throw new IllegalArgumentException("The view is not associated with SideSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    private int d0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    private int g0() {
        return 0;
    }

    private boolean t0(@NonNull MotionEvent motionEvent) {
        return I0() && V((float) this.f24848z, motionEvent.getX()) > ((float) this.f24838p.E());
    }

    private boolean u0(@NonNull V v10) {
        ViewParent parent = v10.getParent();
        return parent != null && parent.isLayoutRequested() && ViewCompat.O0(v10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean v0(int i10, View view, m0.a aVar) {
        b(i10);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(int i10) {
        View view = (View) this.f24844v.get();
        if (view != null) {
            M0(view, i10, false);
        }
    }

    private void x0(@NonNull CoordinatorLayout coordinatorLayout) {
        int i10;
        View findViewById;
        if (this.f24845w == null && (i10 = this.f24846x) != -1 && (findViewById = coordinatorLayout.findViewById(i10)) != null) {
            this.f24845w = new WeakReference<>(findViewById);
        }
    }

    private void z0(V v10, f0.a aVar, int i10) {
        ViewCompat.u1(v10, aVar, (CharSequence) null, X(i10));
    }

    public void B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.b() != null) {
            super.B(coordinatorLayout, v10, savedState.b());
        }
        int i10 = savedState.f24849c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f24836n = i10;
        this.f24837o = i10;
    }

    @NonNull
    public Parcelable C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10) {
        return new SavedState(super.C(coordinatorLayout, v10), (SideSheetBehavior<?>) this);
    }

    public void C0(@Nullable View view) {
        this.f24846x = -1;
        if (view == null) {
            W();
            return;
        }
        this.f24845w = new WeakReference<>(view);
        WeakReference<V> weakReference = this.f24844v;
        if (weakReference != null) {
            View view2 = (View) weakReference.get();
            if (ViewCompat.U0(view2)) {
                view2.requestLayout();
            }
        }
    }

    public void D0(@IdRes int i10) {
        this.f24846x = i10;
        W();
        WeakReference<V> weakReference = this.f24844v;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i10 != -1 && ViewCompat.U0(view)) {
                view.requestLayout();
            }
        }
    }

    public void E0(boolean z10) {
        this.f24835m = z10;
    }

    public void F0(float f10) {
        this.f24840r = f10;
    }

    public boolean H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f24836n == 1 && actionMasked == 0) {
            return true;
        }
        if (I0()) {
            this.f24838p.M(motionEvent);
        }
        if (actionMasked == 0) {
            A0();
        }
        if (this.f24847y == null) {
            this.f24847y = VelocityTracker.obtain();
        }
        this.f24847y.addMovement(motionEvent);
        if (I0() && actionMasked == 2 && !this.f24839q && t0(motionEvent)) {
            this.f24838p.d(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f24839q;
    }

    /* access modifiers changed from: package-private */
    public void H0(int i10) {
        View view;
        if (this.f24836n != i10) {
            this.f24836n = i10;
            if (i10 == 3 || i10 == 5) {
                this.f24837o = i10;
            }
            WeakReference<V> weakReference = this.f24844v;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                O0(view);
                for (j a10 : this.A) {
                    a10.a(view, i10);
                }
                N0();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean J0(@NonNull View view, float f10) {
        return this.f24828f.i(view, f10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean L0() {
        return true;
    }

    /* renamed from: T */
    public void a(@NonNull j jVar) {
        this.A.add(jVar);
    }

    public void b(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference<V> weakReference = this.f24844v;
        if (weakReference == null || weakReference.get() == null) {
            H0(i10);
        } else {
            B0((View) this.f24844v.get(), new g(this, i10));
        }
    }

    public void b0() {
        b(3);
    }

    /* access modifiers changed from: package-private */
    public int e0() {
        return this.f24841s;
    }

    @Nullable
    public View f0() {
        WeakReference<View> weakReference = this.f24845w;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int getState() {
        return this.f24836n;
    }

    public int h0() {
        return this.f24828f.d();
    }

    public float i0() {
        return this.f24840r;
    }

    /* access modifiers changed from: package-private */
    public float j0() {
        return 0.5f;
    }

    public void k(@NonNull CoordinatorLayout.e eVar) {
        super.k(eVar);
        this.f24844v = null;
        this.f24838p = null;
    }

    /* access modifiers changed from: package-private */
    public int k0() {
        return this.f24843u;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int l0() {
        return this.f24837o;
    }

    /* access modifiers changed from: package-private */
    public int m0(int i10) {
        if (i10 == 3) {
            return h0();
        }
        if (i10 == 5) {
            return this.f24828f.e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
    }

    public void n() {
        super.n();
        this.f24844v = null;
        this.f24838p = null;
    }

    /* access modifiers changed from: package-private */
    public int n0() {
        return this.f24842t;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003d, code lost:
        r3 = r2.f24838p;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean o(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r3, @androidx.annotation.NonNull V r4, @androidx.annotation.NonNull android.view.MotionEvent r5) {
        /*
            r2 = this;
            boolean r3 = r2.K0(r4)
            r4 = 1
            r0 = 0
            if (r3 != 0) goto L_0x000b
            r2.f24839q = r4
            return r0
        L_0x000b:
            int r3 = r5.getActionMasked()
            if (r3 != 0) goto L_0x0014
            r2.A0()
        L_0x0014:
            android.view.VelocityTracker r1 = r2.f24847y
            if (r1 != 0) goto L_0x001e
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r2.f24847y = r1
        L_0x001e:
            android.view.VelocityTracker r1 = r2.f24847y
            r1.addMovement(r5)
            if (r3 == 0) goto L_0x0032
            if (r3 == r4) goto L_0x002b
            r1 = 3
            if (r3 == r1) goto L_0x002b
            goto L_0x0039
        L_0x002b:
            boolean r3 = r2.f24839q
            if (r3 == 0) goto L_0x0039
            r2.f24839q = r0
            return r0
        L_0x0032:
            float r3 = r5.getX()
            int r3 = (int) r3
            r2.f24848z = r3
        L_0x0039:
            boolean r3 = r2.f24839q
            if (r3 != 0) goto L_0x0048
            androidx.customview.widget.d r3 = r2.f24838p
            if (r3 == 0) goto L_0x0048
            boolean r3 = r3.W(r5)
            if (r3 == 0) goto L_0x0048
            goto L_0x0049
        L_0x0048:
            r4 = r0
        L_0x0049:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.o(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* access modifiers changed from: package-private */
    public int o0() {
        return 500;
    }

    public boolean p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        if (ViewCompat.U(coordinatorLayout) && !ViewCompat.U(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.f24844v == null) {
            this.f24844v = new WeakReference<>(v10);
            MaterialShapeDrawable materialShapeDrawable = this.f24830h;
            if (materialShapeDrawable != null) {
                ViewCompat.I1(v10, materialShapeDrawable);
                MaterialShapeDrawable materialShapeDrawable2 = this.f24830h;
                float f10 = this.f24834l;
                if (f10 == -1.0f) {
                    f10 = ViewCompat.R(v10);
                }
                materialShapeDrawable2.n0(f10);
            } else {
                ColorStateList colorStateList = this.f24831i;
                if (colorStateList != null) {
                    ViewCompat.J1(v10, colorStateList);
                }
            }
            O0(v10);
            N0();
            if (ViewCompat.V(v10) == 0) {
                ViewCompat.R1(v10, 1);
            }
            a0(v10);
        }
        if (this.f24838p == null) {
            this.f24838p = d.q(coordinatorLayout, this.B);
        }
        int f11 = this.f24828f.f(v10);
        coordinatorLayout.K(v10, i10);
        this.f24842t = coordinatorLayout.getWidth();
        this.f24841s = v10.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        this.f24843u = marginLayoutParams != null ? this.f24828f.a(marginLayoutParams) : 0;
        ViewCompat.e1(v10, U(f11, v10));
        x0(coordinatorLayout);
        for (b next : this.A) {
            if (next instanceof j) {
                ((j) next).c(v10);
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public d p0() {
        return this.f24838p;
    }

    public boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(d0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), d0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    /* access modifiers changed from: package-private */
    public float q0() {
        VelocityTracker velocityTracker = this.f24847y;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f24829g);
        return this.f24847y.getXVelocity();
    }

    public void r0() {
        b(5);
    }

    public boolean s0() {
        return this.f24835m;
    }

    /* renamed from: y0 */
    public void c(@NonNull j jVar) {
        this.A.remove(jVar);
    }
}
