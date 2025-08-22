package androidx.fragment.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.SpecialEffectsController;
import androidx.lifecycle.a1;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import i0.a;

class c0 {

    /* renamed from: f  reason: collision with root package name */
    private static final String f11674f = "FragmentManager";

    /* renamed from: g  reason: collision with root package name */
    private static final String f11675g = "android:target_req_state";

    /* renamed from: h  reason: collision with root package name */
    private static final String f11676h = "android:target_state";

    /* renamed from: i  reason: collision with root package name */
    private static final String f11677i = "android:view_state";

    /* renamed from: j  reason: collision with root package name */
    private static final String f11678j = "android:view_registry_state";

    /* renamed from: k  reason: collision with root package name */
    private static final String f11679k = "android:user_visible_hint";

    /* renamed from: a  reason: collision with root package name */
    private final o f11680a;

    /* renamed from: b  reason: collision with root package name */
    private final e0 f11681b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Fragment f11682c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11683d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f11684e = -1;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f11685a;

        a(View view) {
            this.f11685a = view;
        }

        public void onViewAttachedToWindow(View view) {
            this.f11685a.removeOnAttachStateChangeListener(this);
            ViewCompat.v1(this.f11685a);
        }

        public void onViewDetachedFromWindow(View view) {
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11687a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.lifecycle.Lifecycle$State[] r0 = androidx.lifecycle.Lifecycle.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11687a = r0
                androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.RESUMED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f11687a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.STARTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f11687a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.CREATED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f11687a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.c0.b.<clinit>():void");
        }
    }

    c0(@NonNull o oVar, @NonNull e0 e0Var, @NonNull Fragment fragment) {
        this.f11680a = oVar;
        this.f11681b = e0Var;
        this.f11682c = fragment;
    }

    c0(@NonNull o oVar, @NonNull e0 e0Var, @NonNull Fragment fragment, @NonNull FragmentState fragmentState) {
        this.f11680a = oVar;
        this.f11681b = e0Var;
        this.f11682c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = fragmentState.f11576m;
        fragment.mSavedFragmentState = bundle == null ? new Bundle() : bundle;
    }

    c0(@NonNull o oVar, @NonNull e0 e0Var, @NonNull ClassLoader classLoader, @NonNull j jVar, @NonNull FragmentState fragmentState) {
        this.f11680a = oVar;
        this.f11681b = e0Var;
        Fragment b10 = fragmentState.b(jVar, classLoader);
        this.f11682c = b10;
        if (FragmentManager.W0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + b10);
        }
    }

    private boolean l(@NonNull View view) {
        if (view == this.f11682c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f11682c.mView) {
                return true;
            }
        }
        return false;
    }

    private Bundle q() {
        Bundle bundle = new Bundle();
        this.f11682c.performSaveInstanceState(bundle);
        this.f11680a.j(this.f11682c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f11682c.mView != null) {
            t();
        }
        if (this.f11682c.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray(f11677i, this.f11682c.mSavedViewState);
        }
        if (this.f11682c.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle(f11678j, this.f11682c.mSavedViewRegistryState);
        }
        if (!this.f11682c.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean(f11679k, this.f11682c.mUserVisibleHint);
        }
        return bundle;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f11682c);
        }
        Fragment fragment = this.f11682c;
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        o oVar = this.f11680a;
        Fragment fragment2 = this.f11682c;
        oVar.a(fragment2, fragment2.mSavedFragmentState, false);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        int j10 = this.f11681b.j(this.f11682c);
        Fragment fragment = this.f11682c;
        fragment.mContainer.addView(fragment.mView, j10);
    }

    /* access modifiers changed from: package-private */
    public void c() {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f11682c);
        }
        Fragment fragment = this.f11682c;
        Fragment fragment2 = fragment.mTarget;
        c0 c0Var = null;
        if (fragment2 != null) {
            c0 o10 = this.f11681b.o(fragment2.mWho);
            if (o10 != null) {
                Fragment fragment3 = this.f11682c;
                fragment3.mTargetWho = fragment3.mTarget.mWho;
                fragment3.mTarget = null;
                c0Var = o10;
            } else {
                throw new IllegalStateException("Fragment " + this.f11682c + " declared target fragment " + this.f11682c.mTarget + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (c0Var = this.f11681b.o(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f11682c + " declared target fragment " + this.f11682c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (c0Var != null) {
            c0Var.m();
        }
        Fragment fragment4 = this.f11682c;
        fragment4.mHost = fragment4.mFragmentManager.J0();
        Fragment fragment5 = this.f11682c;
        fragment5.mParentFragment = fragment5.mFragmentManager.M0();
        this.f11680a.g(this.f11682c, false);
        this.f11682c.performAttach();
        this.f11680a.b(this.f11682c, false);
    }

    /* access modifiers changed from: package-private */
    public int d() {
        Fragment fragment = this.f11682c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int i10 = this.f11684e;
        int i11 = b.f11687a[fragment.mMaxState.ordinal()];
        if (i11 != 1) {
            i10 = i11 != 2 ? i11 != 3 ? i11 != 4 ? Math.min(i10, -1) : Math.min(i10, 0) : Math.min(i10, 1) : Math.min(i10, 5);
        }
        Fragment fragment2 = this.f11682c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                i10 = Math.max(this.f11684e, 2);
                View view = this.f11682c.mView;
                if (view != null && view.getParent() == null) {
                    i10 = Math.min(i10, 2);
                }
            } else {
                i10 = this.f11684e < 4 ? Math.min(i10, fragment2.mState) : Math.min(i10, 1);
            }
        }
        if (!this.f11682c.mAdded) {
            i10 = Math.min(i10, 1);
        }
        Fragment fragment3 = this.f11682c;
        ViewGroup viewGroup = fragment3.mContainer;
        SpecialEffectsController.Operation.LifecycleImpact l10 = viewGroup != null ? SpecialEffectsController.n(viewGroup, fragment3.getParentFragmentManager()).l(this) : null;
        if (l10 == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            i10 = Math.min(i10, 6);
        } else if (l10 == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            i10 = Math.max(i10, 3);
        } else {
            Fragment fragment4 = this.f11682c;
            if (fragment4.mRemoving) {
                i10 = fragment4.isInBackStack() ? Math.min(i10, 1) : Math.min(i10, -1);
            }
        }
        Fragment fragment5 = this.f11682c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            i10 = Math.min(i10, 4);
        }
        if (FragmentManager.W0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i10 + " for " + this.f11682c);
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public void e() {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f11682c);
        }
        Fragment fragment = this.f11682c;
        if (!fragment.mIsCreated) {
            this.f11680a.h(fragment, fragment.mSavedFragmentState, false);
            Fragment fragment2 = this.f11682c;
            fragment2.performCreate(fragment2.mSavedFragmentState);
            o oVar = this.f11680a;
            Fragment fragment3 = this.f11682c;
            oVar.c(fragment3, fragment3.mSavedFragmentState, false);
            return;
        }
        fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
        this.f11682c.mState = 1;
    }

    /* JADX WARNING: type inference failed for: r2v9, types: [android.view.View] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f() {
        /*
            r7 = this;
            androidx.fragment.app.Fragment r0 = r7.f11682c
            boolean r0 = r0.mFromLayout
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            r0 = 3
            boolean r0 = androidx.fragment.app.FragmentManager.W0(r0)
            java.lang.String r1 = "FragmentManager"
            if (r0 == 0) goto L_0x0026
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "moveto CREATE_VIEW: "
            r0.append(r2)
            androidx.fragment.app.Fragment r2 = r7.f11682c
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r1, r0)
        L_0x0026:
            androidx.fragment.app.Fragment r0 = r7.f11682c
            android.os.Bundle r2 = r0.mSavedFragmentState
            android.view.LayoutInflater r0 = r0.performGetLayoutInflater(r2)
            androidx.fragment.app.Fragment r2 = r7.f11682c
            android.view.ViewGroup r3 = r2.mContainer
            if (r3 == 0) goto L_0x0036
            goto L_0x00c0
        L_0x0036:
            int r3 = r2.mContainerId
            if (r3 == 0) goto L_0x00bf
            r4 = -1
            if (r3 == r4) goto L_0x00a1
            androidx.fragment.app.FragmentManager r2 = r2.mFragmentManager
            androidx.fragment.app.h r2 = r2.D0()
            androidx.fragment.app.Fragment r3 = r7.f11682c
            int r3 = r3.mContainerId
            android.view.View r2 = r2.d(r3)
            r3 = r2
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            if (r3 != 0) goto L_0x0097
            androidx.fragment.app.Fragment r2 = r7.f11682c
            boolean r4 = r2.mRestored
            if (r4 == 0) goto L_0x0057
            goto L_0x00c0
        L_0x0057:
            android.content.res.Resources r0 = r2.getResources()     // Catch:{ NotFoundException -> 0x0064 }
            androidx.fragment.app.Fragment r1 = r7.f11682c     // Catch:{ NotFoundException -> 0x0064 }
            int r1 = r1.mContainerId     // Catch:{ NotFoundException -> 0x0064 }
            java.lang.String r0 = r0.getResourceName(r1)     // Catch:{ NotFoundException -> 0x0064 }
            goto L_0x0066
        L_0x0064:
            java.lang.String r0 = "unknown"
        L_0x0066:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "No view found for id 0x"
            r2.append(r3)
            androidx.fragment.app.Fragment r3 = r7.f11682c
            int r3 = r3.mContainerId
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r3 = " ("
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = ") for fragment "
            r2.append(r0)
            androidx.fragment.app.Fragment r0 = r7.f11682c
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0097:
            boolean r2 = r3 instanceof androidx.fragment.app.FragmentContainerView
            if (r2 != 0) goto L_0x00c0
            androidx.fragment.app.Fragment r2 = r7.f11682c
            androidx.fragment.app.strictmode.FragmentStrictMode.r(r2, r3)
            goto L_0x00c0
        L_0x00a1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Cannot create fragment "
            r1.append(r2)
            androidx.fragment.app.Fragment r2 = r7.f11682c
            r1.append(r2)
            java.lang.String r2 = " for a container view with no id"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00bf:
            r3 = 0
        L_0x00c0:
            androidx.fragment.app.Fragment r2 = r7.f11682c
            r2.mContainer = r3
            android.os.Bundle r4 = r2.mSavedFragmentState
            r2.performCreateView(r0, r3, r4)
            androidx.fragment.app.Fragment r0 = r7.f11682c
            android.view.View r0 = r0.mView
            r2 = 2
            if (r0 == 0) goto L_0x0173
            r4 = 0
            r0.setSaveFromParentEnabled(r4)
            androidx.fragment.app.Fragment r0 = r7.f11682c
            android.view.View r5 = r0.mView
            int r6 = i0.a.c.fragment_container_view_tag
            r5.setTag(r6, r0)
            if (r3 == 0) goto L_0x00e2
            r7.b()
        L_0x00e2:
            androidx.fragment.app.Fragment r0 = r7.f11682c
            boolean r3 = r0.mHidden
            if (r3 == 0) goto L_0x00ef
            android.view.View r0 = r0.mView
            r3 = 8
            r0.setVisibility(r3)
        L_0x00ef:
            androidx.fragment.app.Fragment r0 = r7.f11682c
            android.view.View r0 = r0.mView
            boolean r0 = androidx.core.view.ViewCompat.O0(r0)
            if (r0 == 0) goto L_0x0101
            androidx.fragment.app.Fragment r0 = r7.f11682c
            android.view.View r0 = r0.mView
            androidx.core.view.ViewCompat.v1(r0)
            goto L_0x010d
        L_0x0101:
            androidx.fragment.app.Fragment r0 = r7.f11682c
            android.view.View r0 = r0.mView
            androidx.fragment.app.c0$a r3 = new androidx.fragment.app.c0$a
            r3.<init>(r0)
            r0.addOnAttachStateChangeListener(r3)
        L_0x010d:
            androidx.fragment.app.Fragment r0 = r7.f11682c
            r0.performViewCreated()
            androidx.fragment.app.o r0 = r7.f11680a
            androidx.fragment.app.Fragment r3 = r7.f11682c
            android.view.View r5 = r3.mView
            android.os.Bundle r6 = r3.mSavedFragmentState
            r0.m(r3, r5, r6, r4)
            androidx.fragment.app.Fragment r0 = r7.f11682c
            android.view.View r0 = r0.mView
            int r0 = r0.getVisibility()
            androidx.fragment.app.Fragment r3 = r7.f11682c
            android.view.View r3 = r3.mView
            float r3 = r3.getAlpha()
            androidx.fragment.app.Fragment r4 = r7.f11682c
            r4.setPostOnViewCreatedAlpha(r3)
            androidx.fragment.app.Fragment r3 = r7.f11682c
            android.view.ViewGroup r4 = r3.mContainer
            if (r4 == 0) goto L_0x0173
            if (r0 != 0) goto L_0x0173
            android.view.View r0 = r3.mView
            android.view.View r0 = r0.findFocus()
            if (r0 == 0) goto L_0x016b
            androidx.fragment.app.Fragment r3 = r7.f11682c
            r3.setFocusedView(r0)
            boolean r3 = androidx.fragment.app.FragmentManager.W0(r2)
            if (r3 == 0) goto L_0x016b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "requestFocus: Saved focused view "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = " for Fragment "
            r3.append(r0)
            androidx.fragment.app.Fragment r0 = r7.f11682c
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            android.util.Log.v(r1, r0)
        L_0x016b:
            androidx.fragment.app.Fragment r0 = r7.f11682c
            android.view.View r0 = r0.mView
            r1 = 0
            r0.setAlpha(r1)
        L_0x0173:
            androidx.fragment.app.Fragment r0 = r7.f11682c
            r0.mState = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.c0.f():void");
    }

    /* access modifiers changed from: package-private */
    public void g() {
        Fragment f10;
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f11682c);
        }
        Fragment fragment = this.f11682c;
        boolean z10 = true;
        boolean z11 = fragment.mRemoving && !fragment.isInBackStack();
        if (z11) {
            Fragment fragment2 = this.f11682c;
            if (!fragment2.mBeingSaved) {
                this.f11681b.C(fragment2.mWho, (FragmentState) null);
            }
        }
        if (z11 || this.f11681b.q().p(this.f11682c)) {
            k<?> kVar = this.f11682c.mHost;
            if (kVar instanceof a1) {
                z10 = this.f11681b.q().l();
            } else if (kVar.i() instanceof Activity) {
                z10 = true ^ ((Activity) kVar.i()).isChangingConfigurations();
            }
            if ((z11 && !this.f11682c.mBeingSaved) || z10) {
                this.f11681b.q().c(this.f11682c);
            }
            this.f11682c.performDestroy();
            this.f11680a.d(this.f11682c, false);
            for (c0 next : this.f11681b.l()) {
                if (next != null) {
                    Fragment k10 = next.k();
                    if (this.f11682c.mWho.equals(k10.mTargetWho)) {
                        k10.mTarget = this.f11682c;
                        k10.mTargetWho = null;
                    }
                }
            }
            Fragment fragment3 = this.f11682c;
            String str = fragment3.mTargetWho;
            if (str != null) {
                fragment3.mTarget = this.f11681b.f(str);
            }
            this.f11681b.t(this);
            return;
        }
        String str2 = this.f11682c.mTargetWho;
        if (!(str2 == null || (f10 = this.f11681b.f(str2)) == null || !f10.mRetainInstance)) {
            this.f11682c.mTarget = f10;
        }
        this.f11682c.mState = 0;
    }

    /* access modifiers changed from: package-private */
    public void h() {
        View view;
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f11682c);
        }
        Fragment fragment = this.f11682c;
        ViewGroup viewGroup = fragment.mContainer;
        if (!(viewGroup == null || (view = fragment.mView) == null)) {
            viewGroup.removeView(view);
        }
        this.f11682c.performDestroyView();
        this.f11680a.n(this.f11682c, false);
        Fragment fragment2 = this.f11682c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.q(null);
        this.f11682c.mInLayout = false;
    }

    /* access modifiers changed from: package-private */
    public void i() {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f11682c);
        }
        this.f11682c.performDetach();
        boolean z10 = false;
        this.f11680a.e(this.f11682c, false);
        Fragment fragment = this.f11682c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z10 = true;
        }
        if (z10 || this.f11681b.q().p(this.f11682c)) {
            if (FragmentManager.W0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f11682c);
            }
            this.f11682c.initState();
        }
    }

    /* access modifiers changed from: package-private */
    public void j() {
        Fragment fragment = this.f11682c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.W0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f11682c);
            }
            Fragment fragment2 = this.f11682c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), (ViewGroup) null, this.f11682c.mSavedFragmentState);
            View view = this.f11682c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f11682c;
                fragment3.mView.setTag(a.c.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.f11682c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f11682c.performViewCreated();
                o oVar = this.f11680a;
                Fragment fragment5 = this.f11682c;
                oVar.m(fragment5, fragment5.mView, fragment5.mSavedFragmentState, false);
                this.f11682c.mState = 2;
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Fragment k() {
        return this.f11682c;
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (!this.f11683d) {
            try {
                this.f11683d = true;
                boolean z10 = false;
                while (true) {
                    int d10 = d();
                    Fragment fragment = this.f11682c;
                    int i10 = fragment.mState;
                    if (d10 != i10) {
                        if (d10 <= i10) {
                            switch (i10 - 1) {
                                case -1:
                                    i();
                                    break;
                                case 0:
                                    if (fragment.mBeingSaved && this.f11681b.r(fragment.mWho) == null) {
                                        s();
                                    }
                                    g();
                                    break;
                                case 1:
                                    h();
                                    this.f11682c.mState = 1;
                                    break;
                                case 2:
                                    fragment.mInLayout = false;
                                    fragment.mState = 2;
                                    break;
                                case 3:
                                    if (FragmentManager.W0(3)) {
                                        Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f11682c);
                                    }
                                    Fragment fragment2 = this.f11682c;
                                    if (fragment2.mBeingSaved) {
                                        s();
                                    } else if (fragment2.mView != null && fragment2.mSavedViewState == null) {
                                        t();
                                    }
                                    Fragment fragment3 = this.f11682c;
                                    if (!(fragment3.mView == null || (viewGroup2 = fragment3.mContainer) == null)) {
                                        SpecialEffectsController.n(viewGroup2, fragment3.getParentFragmentManager()).d(this);
                                    }
                                    this.f11682c.mState = 3;
                                    break;
                                case 4:
                                    w();
                                    break;
                                case 5:
                                    fragment.mState = 5;
                                    break;
                                case 6:
                                    n();
                                    break;
                            }
                        } else {
                            switch (i10 + 1) {
                                case 0:
                                    c();
                                    break;
                                case 1:
                                    e();
                                    break;
                                case 2:
                                    j();
                                    f();
                                    break;
                                case 3:
                                    a();
                                    break;
                                case 4:
                                    if (!(fragment.mView == null || (viewGroup3 = fragment.mContainer) == null)) {
                                        SpecialEffectsController.n(viewGroup3, fragment.getParentFragmentManager()).b(SpecialEffectsController.Operation.State.c(this.f11682c.mView.getVisibility()), this);
                                    }
                                    this.f11682c.mState = 4;
                                    break;
                                case 5:
                                    v();
                                    break;
                                case 6:
                                    fragment.mState = 6;
                                    break;
                                case 7:
                                    p();
                                    break;
                            }
                        }
                        z10 = true;
                    } else {
                        if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f11682c.mBeingSaved) {
                            if (FragmentManager.W0(3)) {
                                Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f11682c);
                            }
                            this.f11681b.q().c(this.f11682c);
                            this.f11681b.t(this);
                            if (FragmentManager.W0(3)) {
                                Log.d("FragmentManager", "initState called for fragment: " + this.f11682c);
                            }
                            this.f11682c.initState();
                        }
                        Fragment fragment4 = this.f11682c;
                        if (fragment4.mHiddenChanged) {
                            if (!(fragment4.mView == null || (viewGroup = fragment4.mContainer) == null)) {
                                SpecialEffectsController n10 = SpecialEffectsController.n(viewGroup, fragment4.getParentFragmentManager());
                                if (this.f11682c.mHidden) {
                                    n10.c(this);
                                } else {
                                    n10.e(this);
                                }
                            }
                            Fragment fragment5 = this.f11682c;
                            FragmentManager fragmentManager = fragment5.mFragmentManager;
                            if (fragmentManager != null) {
                                fragmentManager.U0(fragment5);
                            }
                            Fragment fragment6 = this.f11682c;
                            fragment6.mHiddenChanged = false;
                            fragment6.onHiddenChanged(fragment6.mHidden);
                            this.f11682c.mChildFragmentManager.Q();
                        }
                        this.f11683d = false;
                        return;
                    }
                }
            } catch (Throwable th2) {
                this.f11683d = false;
                throw th2;
            }
        } else if (FragmentManager.W0(2)) {
            Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
        }
    }

    /* access modifiers changed from: package-private */
    public void n() {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f11682c);
        }
        this.f11682c.performPause();
        this.f11680a.f(this.f11682c, false);
    }

    /* access modifiers changed from: package-private */
    public void o(@NonNull ClassLoader classLoader) {
        Bundle bundle = this.f11682c.mSavedFragmentState;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            Fragment fragment = this.f11682c;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray(f11677i);
            Fragment fragment2 = this.f11682c;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle(f11678j);
            Fragment fragment3 = this.f11682c;
            fragment3.mTargetWho = fragment3.mSavedFragmentState.getString(f11676h);
            Fragment fragment4 = this.f11682c;
            if (fragment4.mTargetWho != null) {
                fragment4.mTargetRequestCode = fragment4.mSavedFragmentState.getInt(f11675g, 0);
            }
            Fragment fragment5 = this.f11682c;
            Boolean bool = fragment5.mSavedUserVisibleHint;
            if (bool != null) {
                fragment5.mUserVisibleHint = bool.booleanValue();
                this.f11682c.mSavedUserVisibleHint = null;
            } else {
                fragment5.mUserVisibleHint = fragment5.mSavedFragmentState.getBoolean(f11679k, true);
            }
            Fragment fragment6 = this.f11682c;
            if (!fragment6.mUserVisibleHint) {
                fragment6.mDeferStart = true;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void p() {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f11682c);
        }
        View focusedView = this.f11682c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean requestFocus = focusedView.requestFocus();
            if (FragmentManager.W0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(focusedView);
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(requestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f11682c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f11682c.mView.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f11682c.setFocusedView((View) null);
        this.f11682c.performResume();
        this.f11680a.i(this.f11682c, false);
        Fragment fragment = this.f11682c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment.SavedState r() {
        Bundle q10;
        if (this.f11682c.mState <= -1 || (q10 = q()) == null) {
            return null;
        }
        return new Fragment.SavedState(q10);
    }

    /* access modifiers changed from: package-private */
    public void s() {
        FragmentState fragmentState = new FragmentState(this.f11682c);
        Fragment fragment = this.f11682c;
        if (fragment.mState <= -1 || fragmentState.f11576m != null) {
            fragmentState.f11576m = fragment.mSavedFragmentState;
        } else {
            Bundle q10 = q();
            fragmentState.f11576m = q10;
            if (this.f11682c.mTargetWho != null) {
                if (q10 == null) {
                    fragmentState.f11576m = new Bundle();
                }
                fragmentState.f11576m.putString(f11676h, this.f11682c.mTargetWho);
                int i10 = this.f11682c.mTargetRequestCode;
                if (i10 != 0) {
                    fragmentState.f11576m.putInt(f11675g, i10);
                }
            }
        }
        this.f11681b.C(this.f11682c.mWho, fragmentState);
    }

    /* access modifiers changed from: package-private */
    public void t() {
        if (this.f11682c.mView != null) {
            if (FragmentManager.W0(2)) {
                Log.v("FragmentManager", "Saving view state for fragment " + this.f11682c + " with view " + this.f11682c.mView);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f11682c.mView.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                this.f11682c.mSavedViewState = sparseArray;
            }
            Bundle bundle = new Bundle();
            this.f11682c.mViewLifecycleOwner.e(bundle);
            if (!bundle.isEmpty()) {
                this.f11682c.mSavedViewRegistryState = bundle;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void u(int i10) {
        this.f11684e = i10;
    }

    /* access modifiers changed from: package-private */
    public void v() {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f11682c);
        }
        this.f11682c.performStart();
        this.f11680a.k(this.f11682c, false);
    }

    /* access modifiers changed from: package-private */
    public void w() {
        if (FragmentManager.W0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f11682c);
        }
        this.f11682c.performStop();
        this.f11680a.l(this.f11682c, false);
    }
}
