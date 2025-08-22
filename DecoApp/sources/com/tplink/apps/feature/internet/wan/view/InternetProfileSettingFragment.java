package com.tplink.apps.feature.internet.wan.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.topbar.TPTopBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import o7.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0019\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0002J$\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/view/InternetProfileSettingFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lo7/f;", "Lkotlin/d1;", "E1", "G1", "N1", "", "I1", "result", "D1", "(Ljava/lang/Boolean;)V", "", "errorCode", "K1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "A1", "l1", "Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "o", "Lkotlin/p;", "B1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "mViewModel", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "p", "Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "C1", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/z;", "J1", "(Lcom/tplink/apps/feature/internet/wan/viewmodel/z;)V", "viewModelFactoryBuilder", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class InternetProfileSettingFragment extends Hilt_InternetProfileSettingFragment<f> {

    /* renamed from: q  reason: collision with root package name */
    private static c f31523q;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31524o = r.a(new InternetProfileSettingFragment$mViewModel$2(this));
    @Inject

    /* renamed from: p  reason: collision with root package name */
    public z f31525p;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetProfileSettingFragment$a", "Lcom/tplink/design/topbar/TPTopBar$c;", "Lkotlin/d1;", "a", "b", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TPTopBar.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InternetProfileSettingFragment f31526a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f31527b;

        a(InternetProfileSettingFragment internetProfileSettingFragment, boolean z10) {
            this.f31526a = internetProfileSettingFragment;
            this.f31527b = z10;
        }

        public void a() {
            com.tplink.apps.extensions.inputmethod.a.c(this.f31526a.requireContext(), this.f31526a.requireView().getWindowToken());
            if (!this.f31526a.B1().y()) {
                InternetProfileSettingFragment.x1(this.f31526a).f33900f.setEndOptionEnable(false);
            } else if (this.f31527b) {
                this.f31526a.B1().t(true);
            } else {
                this.f31526a.B1().Q0();
            }
        }

        public void b() {
            com.tplink.apps.extensions.inputmethod.a.c(this.f31526a.requireContext(), this.f31526a.requireView().getWindowToken());
            if (this.f31527b) {
                this.f31526a.B1().V0(0);
            } else {
                this.f31526a.B1().U0(true);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/internet/wan/view/InternetProfileSettingFragment$b", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "position", "Landroidx/fragment/app/Fragment;", "g", "getItemCount", "internet_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends FragmentStateAdapter {
        b(InternetProfileSettingFragment internetProfileSettingFragment) {
            super((Fragment) internetProfileSettingFragment);
        }

        @NotNull
        public Fragment g(int i10) {
            return i10 != 0 ? i10 != 1 ? new InternetIPv4SettingFragment() : new InternetIPv6SettingFragment() : new InternetIPv4SettingFragment();
        }

        public int getItemCount() {
            return 2;
        }
    }

    /* access modifiers changed from: private */
    public final InternetProfileSettingViewModel B1() {
        return (InternetProfileSettingViewModel) this.f31524o.getValue();
    }

    /* access modifiers changed from: private */
    public final void D1(Boolean bool) {
        TPTopBar tPTopBar;
        boolean z10;
        if (bool == null) {
            b.a aVar = com.tplink.design.dialog.b.f46261a;
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            b.a.A(aVar, requireContext, (Integer) null, (CharSequence) null, (Integer) null, 14, (Object) null);
            tPTopBar = ((f) N0()).f33900f;
            z10 = false;
        } else if (f0.g(bool, Boolean.TRUE)) {
            b.a aVar2 = com.tplink.design.dialog.b.f46261a;
            aVar2.d();
            Context requireContext2 = requireContext();
            f0.o(requireContext2, "requireContext()");
            b.a.I(aVar2, requireContext2, (Integer) null, (CharSequence) null, 6, (Object) null);
            return;
        } else if (f0.g(bool, Boolean.FALSE)) {
            com.tplink.design.dialog.b.f46261a.d();
            K1(B1().j0());
            tPTopBar = ((f) N0()).f33900f;
            z10 = true;
        } else {
            return;
        }
        tPTopBar.setEndOptionEnable(z10);
    }

    private final void E1() {
        String str;
        String profileName;
        boolean o02 = B1().o0();
        boolean H0 = B1().H0();
        InternetMultiWanProfile g02 = B1().g0();
        int i10 = 8;
        if (o02) {
            ((f) N0()).f33900f.setTitle(c.d.mp_wl_new_profile);
            ((f) N0()).f33900f.setStartOptionIcon(c.f.mp_svg_nav_arrow_start);
            ((f) N0()).f33900f.setEndOptionText(c.k.common_save);
            TPConstraintCardView tPConstraintCardView = ((f) N0()).f33898d;
            f0.o(tPConstraintCardView, "viewBinding.mpProfileNameCv");
            tPConstraintCardView.setVisibility(8);
        } else {
            TPTopBar tPTopBar = ((f) N0()).f33900f;
            ProfileInfo profileInfo = g02.getProfileInfo();
            String str2 = "";
            if (profileInfo == null || (str = profileInfo.getProfileName()) == null) {
                str = str2;
            }
            tPTopBar.setTitle(str);
            ((f) N0()).f33900f.setStartOptionIcon(c.f.mp_svg_nav_arrow_start);
            ((f) N0()).f33900f.setEndOptionText(c.k.common_save);
            ((f) N0()).f33900f.setEndOptionVisible(!H0);
            TPConstraintCardView tPConstraintCardView2 = ((f) N0()).f33898d;
            f0.o(tPConstraintCardView2, "viewBinding.mpProfileNameCv");
            tPConstraintCardView2.setVisibility(H0 ^ true ? 0 : 8);
            ((f) N0()).f33898d.setOnClickListener(new m2(this));
            ((f) N0()).f33898d.setEnabled(!H0);
            TPTwoLineItemView tPTwoLineItemView = ((f) N0()).f33899e;
            ProfileInfo profileInfo2 = g02.getProfileInfo();
            if (!(profileInfo2 == null || (profileName = profileInfo2.getProfileName()) == null)) {
                str2 = profileName;
            }
            tPTwoLineItemView.setContentText(str2);
            B1().g1(false, g02.getVlanInfo());
            B1().e1(false, g02.getMacClone());
        }
        ((f) N0()).f33900f.setActionListener(new a(this, o02));
        G1();
        TabLayout tabLayout = ((f) N0()).f33896b;
        f0.o(tabLayout, "viewBinding.mpIptvSettingTabLayout");
        if (B1().L0()) {
            i10 = 0;
        }
        tabLayout.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public static final void F1(InternetProfileSettingFragment internetProfileSettingFragment, View view) {
        if (f31523q == null) {
            f31523q = new sb.c();
        }
        if (!f31523q.b(d.b("com/tplink/apps/feature/internet/wan/view/InternetProfileSettingFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(internetProfileSettingFragment, "this$0");
            internetProfileSettingFragment.B1().V0(1);
        }
    }

    private final void G1() {
        ((f) N0()).f33897c.setAdapter(new b(this));
        ((f) N0()).f33897c.setCurrentItem(0, true);
        ((f) N0()).f33897c.setUserInputEnabled(false);
        new com.google.android.material.tabs.d(((f) N0()).f33896b, ((f) N0()).f33897c, new j2()).a();
    }

    /* access modifiers changed from: private */
    public static final void H1(TabLayout.g gVar, int i10) {
        f0.p(gVar, "tab");
        gVar.C((i10 == 0 || i10 != 1) ? c.d.mp_wl_common_ipv4 : c.d.mp_wl_common_ipv6);
    }

    private final boolean I1() {
        return B1().c0() || B1().l0() || B1().U() || B1().W() || B1().i0();
    }

    private final void K1(int i10) {
        Fragment requireParentFragment = requireParentFragment();
        f0.n(requireParentFragment, "null cannot be cast to non-null type com.tplink.design.bottomsheet.TPModalBottomSheet");
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        Window window = ((TPModalBottomSheet) requireParentFragment).requireDialog().getWindow();
        f0.m(window);
        View decorView = window.getDecorView();
        f0.o(decorView, "parent.requireDialog().window!!.decorView");
        String string = getString(r7.a.b(i10));
        f0.o(string, "getString(errorCode.getErrorToastResourceId())");
        companion.b(decorView, string, InternetProfileSettingFragment$showErrorToast$1.f31528a);
    }

    /* access modifiers changed from: private */
    public static final void L1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void N1() {
        ((f) N0()).f33900f.setEndOptionEnable(I1());
    }

    public static final /* synthetic */ f x1(InternetProfileSettingFragment internetProfileSettingFragment) {
        return (f) internetProfileSettingFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: A1 */
    public f q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        f d10 = f.d(layoutInflater.cloneInContext(new androidx.appcompat.view.d((Context) requireActivity(), b.p.ThemeOverlay_TPDesign_BottomSheetDialog)), viewGroup, false);
        f0.o(d10, "inflate(modalInflater, container, false)");
        return d10;
    }

    @NotNull
    public final z C1() {
        z zVar = this.f31525p;
        if (zVar != null) {
            return zVar;
        }
        f0.S("viewModelFactoryBuilder");
        return null;
    }

    public final void J1(@NotNull z zVar) {
        f0.p(zVar, "<set-?>");
        this.f31525p = zVar;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        E1();
        B1().Q().j(getViewLifecycleOwner(), new k2(new InternetProfileSettingFragment$subscribeViewModel$1(this)));
        B1().k0().j(getViewLifecycleOwner(), new l2(new InternetProfileSettingFragment$subscribeViewModel$2(this)));
    }
}
