package androidx.navigation.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.annotation.CallSuper;
import androidx.annotation.NavigationRes;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.Navigator;
import androidx.navigation.d0;
import androidx.navigation.e0;
import androidx.navigation.fragment.g;
import androidx.navigation.fragment.k;
import androidx.navigation.n0;
import androidx.navigation.s0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000f\b\u0016\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b8\u00109J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0017J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0015J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0015J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0017J\u0010\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013H\u0015J&\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010 \u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007H\u0017J\b\u0010#\u001a\u00020\u0005H\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u00020,8BX\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/fragment/app/Fragment;", "Landroidx/navigation/d0;", "Landroid/content/Context;", "context", "Lkotlin/d1;", "onAttach", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroidx/navigation/e0;", "navHostController", "v0", "Landroidx/navigation/NavController;", "navController", "u0", "", "isPrimaryNavigationFragment", "onPrimaryNavigationFragmentChanged", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/g$b;", "r0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Landroid/util/AttributeSet;", "attrs", "onInflate", "outState", "onSaveInstanceState", "onDestroyView", "a", "Landroidx/navigation/e0;", "b", "Ljava/lang/Boolean;", "isPrimaryBeforeOnCreate", "c", "Landroid/view/View;", "viewParent", "", "d", "I", "graphId", "e", "Z", "defaultNavHost", "t0", "()I", "containerId", "g0", "()Landroidx/navigation/NavController;", "<init>", "()V", "f", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
public class NavHostFragment extends Fragment implements d0 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f12612f = new a((u) null);
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: g  reason: collision with root package name */
    public static final String f12613g = "android-support-nav:fragment:graphId";
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: h  reason: collision with root package name */
    public static final String f12614h = "android-support-nav:fragment:startDestinationArgs";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final String f12615i = "android-support-nav:fragment:navControllerState";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final String f12616j = "android-support-nav:fragment:defaultHost";
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public e0 f12617a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f12618b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View f12619c;

    /* renamed from: d  reason: collision with root package name */
    private int f12620d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f12621e;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u001e\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007R\u0014\u0010\r\u001a\u00020\f8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0014"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment$a;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/navigation/NavController;", "d", "", "graphResId", "Landroid/os/Bundle;", "startDestinationArgs", "Landroidx/navigation/fragment/NavHostFragment;", "b", "", "KEY_DEFAULT_NAV_HOST", "Ljava/lang/String;", "KEY_GRAPH_ID", "KEY_NAV_CONTROLLER_STATE", "KEY_START_DESTINATION_ARGS", "<init>", "()V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ NavHostFragment c(a aVar, int i10, Bundle bundle, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                bundle = null;
            }
            return aVar.b(i10, bundle);
        }

        @JvmStatic
        @NotNull
        @JvmOverloads
        public final NavHostFragment a(@NavigationRes int i10) {
            return c(this, i10, (Bundle) null, 2, (Object) null);
        }

        @JvmStatic
        @NotNull
        @JvmOverloads
        public final NavHostFragment b(@NavigationRes int i10, @Nullable Bundle bundle) {
            Bundle bundle2;
            if (i10 != 0) {
                bundle2 = new Bundle();
                bundle2.putInt(NavHostFragment.f12613g, i10);
            } else {
                bundle2 = null;
            }
            if (bundle != null) {
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                bundle2.putBundle(NavHostFragment.f12614h, bundle);
            }
            NavHostFragment navHostFragment = new NavHostFragment();
            if (bundle2 != null) {
                navHostFragment.setArguments(bundle2);
            }
            return navHostFragment;
        }

        @JvmStatic
        @NotNull
        public final NavController d(@NotNull Fragment fragment) {
            Dialog dialog;
            Window window;
            f0.p(fragment, "fragment");
            for (Fragment fragment2 = fragment; fragment2 != null; fragment2 = fragment2.getParentFragment()) {
                if (fragment2 instanceof NavHostFragment) {
                    e0 o02 = ((NavHostFragment) fragment2).f12617a;
                    if (o02 != null) {
                        return o02;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavController");
                }
                Fragment N0 = fragment2.getParentFragmentManager().N0();
                if (N0 instanceof NavHostFragment) {
                    e0 o03 = ((NavHostFragment) N0).f12617a;
                    if (o03 != null) {
                        return o03;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavController");
                }
            }
            View view = fragment.getView();
            if (view != null) {
                return Navigation.k(view);
            }
            View view2 = null;
            DialogFragment dialogFragment = fragment instanceof DialogFragment ? (DialogFragment) fragment : null;
            if (!(dialogFragment == null || (dialog = dialogFragment.getDialog()) == null || (window = dialog.getWindow()) == null)) {
                view2 = window.getDecorView();
            }
            if (view2 != null) {
                return Navigation.k(view2);
            }
            throw new IllegalStateException("Fragment " + fragment + " does not have a NavController set");
        }
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final NavHostFragment p0(@NavigationRes int i10) {
        return f12612f.a(i10);
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final NavHostFragment q0(@NavigationRes int i10, @Nullable Bundle bundle) {
        return f12612f.b(i10, bundle);
    }

    @JvmStatic
    @NotNull
    public static final NavController s0(@NotNull Fragment fragment) {
        return f12612f.d(fragment);
    }

    private final int t0() {
        int id2 = getId();
        return (id2 == 0 || id2 == -1) ? k.c.nav_host_fragment_container : id2;
    }

    @NotNull
    public final NavController g0() {
        e0 e0Var = this.f12617a;
        if (e0Var == null) {
            throw new IllegalStateException("NavController is not available before onCreate()".toString());
        } else if (e0Var != null) {
            return e0Var;
        } else {
            throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavHostController");
        }
    }

    @CallSuper
    public void onAttach(@NotNull Context context) {
        f0.p(context, "context");
        super.onAttach(context);
        if (this.f12621e) {
            getParentFragmentManager().u().P(this).q();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00bf  */
    @androidx.annotation.CallSuper
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(@org.jetbrains.annotations.Nullable android.os.Bundle r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.requireContext()
            java.lang.String r1 = "requireContext()"
            kotlin.jvm.internal.f0.o(r0, r1)
            androidx.navigation.e0 r1 = new androidx.navigation.e0
            r1.<init>(r0)
            r6.f12617a = r1
            kotlin.jvm.internal.f0.m(r1)
            r1.P0(r6)
        L_0x0016:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L_0x003e
            boolean r1 = r0 instanceof androidx.activity.q
            if (r1 == 0) goto L_0x0032
            androidx.navigation.e0 r1 = r6.f12617a
            kotlin.jvm.internal.f0.m(r1)
            androidx.activity.q r0 = (androidx.activity.q) r0
            androidx.activity.OnBackPressedDispatcher r0 = r0.P()
            java.lang.String r2 = "context as OnBackPressed…).onBackPressedDispatcher"
            kotlin.jvm.internal.f0.o(r0, r2)
            r1.R0(r0)
            goto L_0x003e
        L_0x0032:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            java.lang.String r1 = "context.baseContext"
            kotlin.jvm.internal.f0.o(r0, r1)
            goto L_0x0016
        L_0x003e:
            androidx.navigation.e0 r0 = r6.f12617a
            kotlin.jvm.internal.f0.m(r0)
            java.lang.Boolean r1 = r6.f12618b
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x005b
            if (r1 == 0) goto L_0x0053
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x005b
            r1 = r2
            goto L_0x005c
        L_0x0053:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r7.<init>(r0)
            throw r7
        L_0x005b:
            r1 = r3
        L_0x005c:
            r0.x(r1)
            r0 = 0
            r6.f12618b = r0
            androidx.navigation.e0 r1 = r6.f12617a
            kotlin.jvm.internal.f0.m(r1)
            androidx.lifecycle.z0 r4 = r6.getViewModelStore()
            java.lang.String r5 = "viewModelStore"
            kotlin.jvm.internal.f0.o(r4, r5)
            r1.S0(r4)
            androidx.navigation.e0 r1 = r6.f12617a
            kotlin.jvm.internal.f0.m(r1)
            r6.v0(r1)
            java.lang.String r1 = "android-support-nav:fragment:graphId"
            if (r7 == 0) goto L_0x00a5
            java.lang.String r4 = "android-support-nav:fragment:navControllerState"
            android.os.Bundle r4 = r7.getBundle(r4)
            java.lang.String r5 = "android-support-nav:fragment:defaultHost"
            boolean r5 = r7.getBoolean(r5, r3)
            if (r5 == 0) goto L_0x009e
            r6.f12621e = r2
            androidx.fragment.app.FragmentManager r2 = r6.getParentFragmentManager()
            androidx.fragment.app.f0 r2 = r2.u()
            androidx.fragment.app.f0 r2 = r2.P(r6)
            r2.q()
        L_0x009e:
            int r2 = r7.getInt(r1)
            r6.f12620d = r2
            goto L_0x00a6
        L_0x00a5:
            r4 = r0
        L_0x00a6:
            if (r4 == 0) goto L_0x00b0
            androidx.navigation.e0 r2 = r6.f12617a
            kotlin.jvm.internal.f0.m(r2)
            r2.H0(r4)
        L_0x00b0:
            int r2 = r6.f12620d
            if (r2 == 0) goto L_0x00bf
            androidx.navigation.e0 r0 = r6.f12617a
            kotlin.jvm.internal.f0.m(r0)
            int r1 = r6.f12620d
            r0.K0(r1)
            goto L_0x00db
        L_0x00bf:
            android.os.Bundle r2 = r6.getArguments()
            if (r2 == 0) goto L_0x00c9
            int r3 = r2.getInt(r1)
        L_0x00c9:
            if (r2 == 0) goto L_0x00d1
            java.lang.String r0 = "android-support-nav:fragment:startDestinationArgs"
            android.os.Bundle r0 = r2.getBundle(r0)
        L_0x00d1:
            if (r3 == 0) goto L_0x00db
            androidx.navigation.e0 r1 = r6.f12617a
            kotlin.jvm.internal.f0.m(r1)
            r1.L0(r3, r0)
        L_0x00db:
            super.onCreate(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.fragment.NavHostFragment.onCreate(android.os.Bundle):void");
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        Context context = layoutInflater.getContext();
        f0.o(context, "inflater.context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(t0());
        return fragmentContainerView;
    }

    public void onDestroyView() {
        super.onDestroyView();
        View view = this.f12619c;
        if (view != null && Navigation.k(view) == this.f12617a) {
            Navigation.n(view, (NavController) null);
        }
        this.f12619c = null;
    }

    @CallSuper
    public void onInflate(@NotNull Context context, @NotNull AttributeSet attributeSet, @Nullable Bundle bundle) {
        f0.p(context, "context");
        f0.p(attributeSet, "attrs");
        super.onInflate(context, attributeSet, bundle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s0.c.NavHost);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…yleable.NavHost\n        )");
        int resourceId = obtainStyledAttributes.getResourceId(s0.c.NavHost_navGraph, 0);
        if (resourceId != 0) {
            this.f12620d = resourceId;
        }
        d1 d1Var = d1.f92397a;
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, k.d.NavHostFragment);
        f0.o(obtainStyledAttributes2, "context.obtainStyledAttr…tyleable.NavHostFragment)");
        if (obtainStyledAttributes2.getBoolean(k.d.NavHostFragment_defaultNavHost, false)) {
            this.f12621e = true;
        }
        obtainStyledAttributes2.recycle();
    }

    @CallSuper
    public void onPrimaryNavigationFragmentChanged(boolean z10) {
        e0 e0Var = this.f12617a;
        if (e0Var == null) {
            this.f12618b = Boolean.valueOf(z10);
        } else if (e0Var != null) {
            e0Var.x(z10);
        }
    }

    @CallSuper
    public void onSaveInstanceState(@NotNull Bundle bundle) {
        f0.p(bundle, "outState");
        super.onSaveInstanceState(bundle);
        e0 e0Var = this.f12617a;
        f0.m(e0Var);
        Bundle J0 = e0Var.J0();
        if (J0 != null) {
            bundle.putBundle(f12615i, J0);
        }
        if (this.f12621e) {
            bundle.putBoolean(f12616j, true);
        }
        int i10 = this.f12620d;
        if (i10 != 0) {
            bundle.putInt(f12613g, i10);
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.onViewCreated(view, bundle);
        if (view instanceof ViewGroup) {
            Navigation.n(view, this.f12617a);
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                if (parent != null) {
                    View view2 = (View) parent;
                    this.f12619c = view2;
                    f0.m(view2);
                    if (view2.getId() == getId()) {
                        View view3 = this.f12619c;
                        f0.m(view3);
                        Navigation.n(view3, this.f12617a);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            return;
        }
        throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
    }

    /* access modifiers changed from: protected */
    @NotNull
    @Deprecated(message = "Use {@link #onCreateNavController(NavController)}")
    public Navigator<? extends g.b> r0() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        return new g(requireContext, childFragmentManager, t0());
    }

    /* access modifiers changed from: protected */
    @CallSuper
    @Deprecated(message = "Override {@link #onCreateNavHostController(NavHostController)} to gain\n      access to the full {@link NavHostController} that is created by this NavHostFragment.")
    public void u0(@NotNull NavController navController) {
        f0.p(navController, "navController");
        n0 N = navController.N();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        N.b(new c(requireContext, childFragmentManager));
        navController.N().b(r0());
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void v0(@NotNull e0 e0Var) {
        f0.p(e0Var, "navHostController");
        u0(e0Var);
    }
}
