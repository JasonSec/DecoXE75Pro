package com.tplink.apps.feature.advanced.more.mountingguide.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.mountingguide.adapter.DeviceMountAdapter;
import com.tplink.apps.feature.advanced.more.mountingguide.bean.analysis.MountGuideAnalysis;
import com.tplink.apps.feature.advanced.more.mountingguide.viewModel.MountGuideViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import k7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014R\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/view/MountingGuideFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lk7/l;", "Lkotlin/d1;", "v1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "t1", "l1", "Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "o", "Lkotlin/p;", "u1", "()Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "viewModel", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class MountingGuideFragment extends Hilt_MountingGuideFragment<l> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30137o = FragmentViewModelLazyKt.h(this, n0.d(MountGuideViewModel.class), new MountingGuideFragment$special$$inlined$activityViewModels$default$1(this), new MountingGuideFragment$special$$inlined$activityViewModels$default$2((a) null, this), new MountingGuideFragment$special$$inlined$activityViewModels$default$3(this));

    private final MountGuideViewModel u1() {
        return (MountGuideViewModel) this.f30137o.getValue();
    }

    private final void v1() {
        ((l) N0()).f33738d.f22378b.setTitle("");
        j1(((l) N0()).f33738d.f22378b);
        ((l) N0()).f33738d.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        ((l) N0()).f33736b.setAdapter(new DeviceMountAdapter(requireContext, u1().l(), new k(this)));
    }

    /* access modifiers changed from: private */
    public static final void w1(MountingGuideFragment mountingGuideFragment, String str) {
        String str2;
        String str3;
        f0.p(mountingGuideFragment, "this$0");
        f0.p(str, "type");
        if (f0.g(str, "OUTDOOR")) {
            str2 = "MountingGuide";
            str3 = MountGuideAnalysis.ACTION_CLICK_OUTDOOR_MOUNTING_GUIDE;
        } else {
            if (f0.g(str, "POE")) {
                str2 = "MountingGuide";
                str3 = MountGuideAnalysis.ACTION_CLICK_POE_MOUNTING_GUIDE;
            }
            Bundle bundle = new Bundle();
            bundle.putString(MountPlaceStartFragment.f30134y, str);
            bundle.putString(MountPlaceStartFragment.f30126q, MountPlaceStartFragment.f30130u);
            f.a(mountingGuideFragment).W(c.C0293c.action_mountingGuideFragment_to_mountPlaceStartFragment, bundle);
        }
        BaseMvvmFragment.Z0(mountingGuideFragment, str2, str3, (String) null, 4, (Object) null);
        Bundle bundle2 = new Bundle();
        bundle2.putString(MountPlaceStartFragment.f30134y, str);
        bundle2.putString(MountPlaceStartFragment.f30126q, MountPlaceStartFragment.f30130u);
        f.a(mountingGuideFragment).W(c.C0293c.action_mountingGuideFragment_to_mountPlaceStartFragment, bundle2);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        v1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: t1 */
    public l q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        l c10 = l.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
