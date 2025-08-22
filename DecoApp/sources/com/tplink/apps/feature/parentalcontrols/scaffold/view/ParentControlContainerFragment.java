package com.tplink.apps.feature.parentalcontrols.scaffold.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileViewModel;
import com.tplink.apps.feature.parentalcontrols.scaffold.c;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j8.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J$\u0010\u0011\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/parentalcontrols/scaffold/view/ParentControlContainerFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj8/a;", "", "isAvailable", "Lkotlin/d1;", "w1", "(Ljava/lang/Boolean;)V", "Landroidx/fragment/app/Fragment;", "fragment", "y1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "u1", "l1", "Lcom/tplink/apps/feature/parentalcontrols/athome/viewmodel/AtHomeProfileViewModel;", "o", "Lkotlin/p;", "v1", "()Lcom/tplink/apps/feature/parentalcontrols/athome/viewmodel/AtHomeProfileViewModel;", "atHomeViewModel", "p", "Landroidx/fragment/app/Fragment;", "mCurrentFragment", "<init>", "()V", "scaffold_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class ParentControlContainerFragment extends Hilt_ParentControlContainerFragment<a> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38203o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private Fragment f38204p;

    public ParentControlContainerFragment() {
        p c10 = r.c(LazyThreadSafetyMode.NONE, new ParentControlContainerFragment$special$$inlined$viewModels$default$2(new ParentControlContainerFragment$special$$inlined$viewModels$default$1(this)));
        this.f38203o = FragmentViewModelLazyKt.h(this, n0.d(AtHomeProfileViewModel.class), new ParentControlContainerFragment$special$$inlined$viewModels$default$3(c10), new ParentControlContainerFragment$special$$inlined$viewModels$default$4((gm.a) null, c10), new ParentControlContainerFragment$special$$inlined$viewModels$default$5(this, c10));
    }

    private final AtHomeProfileViewModel v1() {
        return (AtHomeProfileViewModel) this.f38203o.getValue();
    }

    /* access modifiers changed from: private */
    public final void w1(Boolean bool) {
        y1((bool == null || bool.booleanValue()) ? new ParentalControlAviraScaffoldFragment() : new ParentalControlUserNotMatchFragment());
    }

    /* access modifiers changed from: private */
    public static final void x1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void y1(Fragment fragment) {
        if (fragment != null) {
            Fragment fragment2 = this.f38204p;
            if (fragment2 != null) {
                f0.m(fragment2);
                if (f0.g(fragment2.getClass(), fragment.getClass())) {
                    return;
                }
            }
            FragmentManager childFragmentManager = getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            androidx.fragment.app.f0 u10 = childFragmentManager.u();
            f0.o(u10, "fragmentManager.beginTransaction()");
            Fragment fragment3 = this.f38204p;
            if (fragment3 != null) {
                f0.m(fragment3);
                u10.y(fragment3);
            }
            String canonicalName = fragment.getClass().getCanonicalName();
            if (fragment.isAdded()) {
                u10.T(fragment);
            } else {
                u10.g(c.b.parent_control_fragment_container, fragment, canonicalName);
            }
            this.f38204p = fragment;
            u10.q();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        v1().w1().j(getViewLifecycleOwner(), new b(new ParentControlContainerFragment$subscribeViewModel$1(this)));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u1 */
    public a q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        a d10 = a.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }
}
