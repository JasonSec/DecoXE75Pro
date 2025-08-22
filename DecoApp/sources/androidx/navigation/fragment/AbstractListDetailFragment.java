package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.l;
import androidx.annotation.CallSuper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.x;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.fragment.k;
import androidx.navigation.s0;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b+\u0010,J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017J$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J$\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u001a\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u001a\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0016\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0006H\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010'\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010*\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Landroidx/navigation/fragment/AbstractListDetailFragment;", "Landroidx/fragment/app/Fragment;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/d1;", "onInflate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "s0", "Landroidx/navigation/fragment/NavHostFragment;", "r0", "view", "onViewCreated", "t0", "onViewStateRestored", "outState", "onSaveInstanceState", "Landroidx/activity/l;", "a", "Landroidx/activity/l;", "onBackPressedCallback", "b", "Landroidx/navigation/fragment/NavHostFragment;", "_detailPaneNavHostFragment", "", "c", "I", "graphId", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout;", "q0", "()Landroidx/slidingpanelayout/widget/SlidingPaneLayout;", "slidingPaneLayout", "p0", "()Landroidx/navigation/fragment/NavHostFragment;", "detailPaneNavHostFragment", "<init>", "()V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
public abstract class AbstractListDetailFragment extends Fragment {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public l f12606a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private NavHostFragment f12607b;

    /* renamed from: c  reason: collision with root package name */
    private int f12608c;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/navigation/fragment/AbstractListDetailFragment$a;", "Landroidx/activity/l;", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout$f;", "Lkotlin/d1;", "e", "Landroid/view/View;", "panel", "", "slideOffset", "c", "a", "b", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout;", "d", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout;", "slidingPaneLayout", "<init>", "(Landroidx/slidingpanelayout/widget/SlidingPaneLayout;)V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
    private static final class a extends l implements SlidingPaneLayout.f {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final SlidingPaneLayout f12609d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull SlidingPaneLayout slidingPaneLayout) {
            super(true);
            f0.p(slidingPaneLayout, "slidingPaneLayout");
            this.f12609d = slidingPaneLayout;
            slidingPaneLayout.a(this);
        }

        public void a(@NotNull View view) {
            f0.p(view, "panel");
            i(true);
        }

        public void b(@NotNull View view) {
            f0.p(view, "panel");
            i(false);
        }

        public void c(@NotNull View view, float f10) {
            f0.p(view, "panel");
        }

        public void e() {
            this.f12609d.d();
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JP\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¨\u0006\u000f¸\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Lkotlin/d1;", "onLayoutChange", "core-ktx_release", "androidx/core/view/ViewKt$c"}, k = 1, mv = {1, 6, 0})
    public static final class b implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbstractListDetailFragment f12610a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SlidingPaneLayout f12611b;

        public b(AbstractListDetailFragment abstractListDetailFragment, SlidingPaneLayout slidingPaneLayout) {
            this.f12610a = abstractListDetailFragment;
            this.f12611b = slidingPaneLayout;
        }

        public void onLayoutChange(@NotNull View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            f0.q(view, "view");
            view.removeOnLayoutChangeListener(this);
            l o02 = this.f12610a.f12606a;
            f0.m(o02);
            o02.i(this.f12611b.o() && this.f12611b.isOpen());
        }
    }

    @NotNull
    @CallSuper
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NavHostFragment navHostFragment;
        f0.p(layoutInflater, "inflater");
        if (bundle != null) {
            this.f12608c = bundle.getInt(NavHostFragment.f12613g);
        }
        SlidingPaneLayout slidingPaneLayout = new SlidingPaneLayout(layoutInflater.getContext());
        slidingPaneLayout.setId(k.c.sliding_pane_layout);
        View s02 = s0(layoutInflater, slidingPaneLayout, bundle);
        if (!f0.g(s02, slidingPaneLayout) && !f0.g(s02.getParent(), slidingPaneLayout)) {
            slidingPaneLayout.addView(s02);
        }
        Context context = layoutInflater.getContext();
        f0.o(context, "inflater.context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        int i10 = k.c.sliding_pane_detail_container;
        fragmentContainerView.setId(i10);
        SlidingPaneLayout.e eVar = new SlidingPaneLayout.e(layoutInflater.getContext().getResources().getDimensionPixelSize(k.b.sliding_pane_detail_pane_width), -1);
        eVar.f14258a = 1.0f;
        slidingPaneLayout.addView(fragmentContainerView, eVar);
        Fragment r02 = getChildFragmentManager().r0(i10);
        boolean z10 = true;
        if (r02 != null) {
            navHostFragment = (NavHostFragment) r02;
        } else {
            navHostFragment = r0();
            FragmentManager childFragmentManager = getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            androidx.fragment.app.f0 u10 = childFragmentManager.u();
            f0.o(u10, "beginTransaction()");
            u10.Q(true);
            u10.f(i10, navHostFragment);
            u10.q();
        }
        this.f12607b = navHostFragment;
        this.f12606a = new a(slidingPaneLayout);
        if (!ViewCompat.U0(slidingPaneLayout) || slidingPaneLayout.isLayoutRequested()) {
            slidingPaneLayout.addOnLayoutChangeListener(new b(this, slidingPaneLayout));
        } else {
            l o02 = this.f12606a;
            f0.m(o02);
            if (!slidingPaneLayout.o() || !slidingPaneLayout.isOpen()) {
                z10 = false;
            }
            o02.i(z10);
        }
        OnBackPressedDispatcher P = requireActivity().P();
        x viewLifecycleOwner = getViewLifecycleOwner();
        l lVar = this.f12606a;
        f0.m(lVar);
        P.c(viewLifecycleOwner, lVar);
        return slidingPaneLayout;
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
            this.f12608c = resourceId;
        }
        d1 d1Var = d1.f92397a;
        obtainStyledAttributes.recycle();
    }

    @CallSuper
    public void onSaveInstanceState(@NotNull Bundle bundle) {
        f0.p(bundle, "outState");
        super.onSaveInstanceState(bundle);
        int i10 = this.f12608c;
        if (i10 != 0) {
            bundle.putInt(NavHostFragment.f12613g, i10);
        }
    }

    @CallSuper
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.onViewCreated(view, bundle);
        View childAt = q0().getChildAt(0);
        f0.o(childAt, "listPaneView");
        t0(childAt, bundle);
    }

    @CallSuper
    public void onViewStateRestored(@Nullable Bundle bundle) {
        super.onViewStateRestored(bundle);
        l lVar = this.f12606a;
        f0.m(lVar);
        lVar.i(q0().o() && q0().isOpen());
    }

    @NotNull
    public final NavHostFragment p0() {
        NavHostFragment navHostFragment = this.f12607b;
        if (navHostFragment == null) {
            throw new IllegalStateException(("Fragment " + this + " was called before onCreateView().").toString());
        } else if (navHostFragment != null) {
            return navHostFragment;
        } else {
            throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        }
    }

    @NotNull
    public final SlidingPaneLayout q0() {
        return (SlidingPaneLayout) requireView();
    }

    @NotNull
    public NavHostFragment r0() {
        int i10 = this.f12608c;
        return i10 != 0 ? NavHostFragment.a.c(NavHostFragment.f12612f, i10, (Bundle) null, 2, (Object) null) : new NavHostFragment();
    }

    @NotNull
    public abstract View s0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle);

    public void t0(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
    }
}
