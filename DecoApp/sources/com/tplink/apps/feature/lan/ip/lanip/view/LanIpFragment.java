package com.tplink.apps.feature.lan.ip.lanip.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import s7.f;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b4\u00105J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0014\u0010\u0011\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\f\u0010\u0012\u001a\u00020\u0003*\u00020\u000eH\u0002J$\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020\u000bH\u0014R\u0018\u0010%\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00068"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanIpFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/f;", "Lkotlin/d1;", "N1", "O1", "Landroidx/fragment/app/Fragment;", "fragment", "P1", "a2", "Q1", "", "loading", "M1", "Landroid/view/MenuItem;", "Landroid/content/Context;", "context", "T1", "U1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "J1", "l1", "onResume", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "item", "onOptionsItemSelected", "Q0", "o", "Landroidx/fragment/app/Fragment;", "currentFragment", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "p", "Lkotlin/p;", "L1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "viewModel", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "q", "K1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "lanSettingsViewModel", "r", "Landroid/view/MenuItem;", "saveMenuItem", "<init>", "()V", "s", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class LanIpFragment extends Hilt_LanIpFragment<f> {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final a f32108s = new a((u) null);
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f32109t = "PAGE_TYPE";
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final String f32110u = "Rebooting Page";
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final String f32111v = "lanIpSetEvent";
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Fragment f32112o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f32113p = FragmentViewModelLazyKt.h(this, n0.d(LanIpViewModel.class), new LanIpFragment$special$$inlined$activityViewModels$default$1(this), new LanIpFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new LanIpFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f32114q = FragmentViewModelLazyKt.h(this, n0.d(LanSettingsViewModel.class), new LanIpFragment$special$$inlined$activityViewModels$default$4(this), new LanIpFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new LanIpFragment$special$$inlined$activityViewModels$default$6(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public MenuItem f32115r;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanIpFragment$a;", "", "", "LAN_IP_TAG", "Ljava/lang/String;", "PAGE_TYPE", "REBOOTING", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/lan/ip/lanip/view/LanIpFragment$b", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lkotlin/d1;", "q", "C", "N", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TabLayout.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LanIpFragment f32116a;

        b(LanIpFragment lanIpFragment) {
            this.f32116a = lanIpFragment;
        }

        public void C(@Nullable TabLayout.g gVar) {
        }

        public void N(@Nullable TabLayout.g gVar) {
        }

        public void q(@Nullable TabLayout.g gVar) {
            this.f32116a.O1();
            this.f32116a.L1().Y0(gVar != null ? Integer.valueOf(gVar.k()) : null);
        }
    }

    public static final /* synthetic */ f C1(LanIpFragment lanIpFragment) {
        return (f) lanIpFragment.N0();
    }

    /* access modifiers changed from: private */
    public final LanSettingsViewModel K1() {
        return (LanSettingsViewModel) this.f32114q.getValue();
    }

    /* access modifiers changed from: private */
    public final LanIpViewModel L1() {
        return (LanIpViewModel) this.f32113p.getValue();
    }

    /* access modifiers changed from: private */
    public final void M1(boolean z10) {
        if (z10) {
            MenuItem menuItem = this.f32115r;
            if (menuItem != null) {
                Context requireContext = requireContext();
                f0.o(requireContext, "requireContext()");
                T1(menuItem, requireContext);
                return;
            }
            return;
        }
        MenuItem menuItem2 = this.f32115r;
        if (menuItem2 != null) {
            U1(menuItem2);
        }
    }

    private final void N1() {
        TabLayout.g gVar;
        if (L1().g0()) {
            ((MaterialToolbar) requireActivity().findViewById(c.b.toolbar)).setTitle((CharSequence) getString(c.e.mp_wl_lanip_lan_ip));
            setHasOptionsMenu(true);
        }
        TabLayout tabLayout = ((f) N0()).f34857e;
        Integer e02 = L1().e0();
        if (e02 != null) {
            gVar = ((f) N0()).f34857e.D(e02.intValue());
        } else {
            gVar = null;
        }
        tabLayout.R(gVar);
        O1();
        ((f) N0()).f34857e.h(new b(this));
        if (!L1().g0()) {
            ((f) N0()).f34855c.setVisibility(8);
            ((f) N0()).f34856d.setVisibility(0);
            ((f) N0()).f34857e.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public final void O1() {
        Fragment lanIpIpv4Fragment;
        int selectedTabPosition = ((f) N0()).f34857e.getSelectedTabPosition();
        if (selectedTabPosition == 0) {
            lanIpIpv4Fragment = L1().g0() ? new LanIpIpv4Fragment() : K1().J() ? LanSettingsApFragment.f32153p.a() : LanSettingsFragment.f32161q.a();
        } else if (selectedTabPosition == 1) {
            lanIpIpv4Fragment = new LanIpIpv6Fragment();
        } else {
            return;
        }
        P1(lanIpIpv4Fragment);
    }

    private final void P1(Fragment fragment) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        androidx.fragment.app.f0 u10 = childFragmentManager.u();
        f0.o(u10, "fragmentManager.beginTransaction()");
        u10.C(c.b.lan_ip_fcv, fragment);
        u10.r();
    }

    private final void Q1() {
        new x2.b(requireContext()).m(c.e.mp_wl_lanip_lan_ip_ipv4_change_confirm_tip).B(c.k.common_confirm, new q(this)).r(c.k.common_cancel, new r()).O();
    }

    /* access modifiers changed from: private */
    public static final void R1(LanIpFragment lanIpFragment, DialogInterface dialogInterface, int i10) {
        f0.p(lanIpFragment, "this$0");
        lanIpFragment.L1().Q0(true);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void S1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void T1(MenuItem menuItem, Context context) {
        menuItem.setActionView(View.inflate(context, b.k.tpds_menu_action_view_toolbar_loading, (ViewGroup) null));
    }

    private final void U1(MenuItem menuItem) {
        menuItem.setActionView((View) null);
    }

    /* access modifiers changed from: private */
    public static final void V1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void W1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void a2(Fragment fragment) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        int i10 = c.b.lan_ip_fcv;
        this.f32112o = childFragmentManager.r0(i10);
        androidx.fragment.app.f0 u10 = getChildFragmentManager().u();
        f0.o(u10, "childFragmentManager.beginTransaction()");
        u10.N(c.a.mp_anim_slide_in_right, c.a.mp_anim_slide_out_left, c.a.mp_anim_slide_in_left, c.a.mp_anim_slide_out_right);
        String canonicalName = fragment.getClass().getCanonicalName();
        Fragment fragment2 = this.f32112o;
        if (fragment2 != null) {
            u10.y(fragment2);
        }
        if (fragment.isAdded()) {
            u10.T(fragment);
        } else {
            u10.g(i10, fragment, canonicalName);
        }
        this.f32112o = fragment;
        u10.o((String) null).r();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: J1 */
    public f q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        f d10 = f.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return f0.g(L1().j0().f(), Boolean.TRUE) && !L1().i0();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        N1();
        L1().S().j(this, new com.tplink.apps.extensions.livedata.b(new LanIpFragment$subscribeViewModel$1(this)));
        L1().T().j(this, new com.tplink.apps.extensions.livedata.b(new LanIpFragment$subscribeViewModel$2(this)));
        L1().j0().j(getViewLifecycleOwner(), new l(new LanIpFragment$subscribeViewModel$3(this)));
        L1().Y().j(this, new m(new LanIpFragment$subscribeViewModel$4(this)));
        if (!L1().g0()) {
            SingleLiveEvent<String> u10 = K1().u();
            x viewLifecycleOwner = getViewLifecycleOwner();
            f0.o(viewLifecycleOwner, "viewLifecycleOwner");
            u10.j(viewLifecycleOwner, new n(new LanIpFragment$subscribeViewModel$5(this)));
            K1().z().j(getViewLifecycleOwner(), new o(new LanIpFragment$subscribeViewModel$6(this)));
            K1().y().j(getViewLifecycleOwner(), new p(new LanIpFragment$subscribeViewModel$7(this)));
        }
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        boolean z10;
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        MenuItem add = menu.add(getString(c.k.common_save));
        add.setShowAsAction(2);
        Boolean f10 = L1().j0().f();
        if (f10 == null) {
            z10 = false;
        } else {
            f0.o(f10, "viewModel.isSaveEnable.value ?: false");
            z10 = f10.booleanValue();
        }
        add.setEnabled(z10);
        add.setVisible(!L1().i0());
        this.f32115r = add;
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (!f0.g(menuItem, this.f32115r)) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (L1().w()) {
            Q1();
            return true;
        }
        L1().Q0(false);
        return true;
    }

    public void onResume() {
        super.onResume();
        if (f0.g(L1().Z().f(), Boolean.TRUE)) {
            ((f) N0()).f34855c.setVisibility(8);
            ((f) N0()).f34856d.setVisibility(0);
        }
    }
}
