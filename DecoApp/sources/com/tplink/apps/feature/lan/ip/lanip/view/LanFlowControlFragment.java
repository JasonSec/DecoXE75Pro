package com.tplink.apps.feature.lan.ip.lanip.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanSettingsViewModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import s7.e;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\f\u0010\b\u001a\u00020\u0003*\u00020\u0007H\u0002J\f\u0010\t\u001a\u00020\u0003*\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J$\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u000bH\u0014R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanFlowControlFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ls7/e;", "Lkotlin/d1;", "F1", "P1", "M1", "Landroid/view/MenuItem;", "N1", "O1", "G1", "", "isRx", "K1", "S1", "J1", "D1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "C1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "item", "onOptionsItemSelected", "Q0", "o", "Landroid/view/MenuItem;", "saveMenu", "p", "Ljava/lang/Boolean;", "isFlowControlSeparateSetting", "Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "q", "Lkotlin/p;", "E1", "()Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanSettingsViewModel;", "lanSettingsViewModel", "<init>", "()V", "r", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class LanFlowControlFragment extends Hilt_LanFlowControlFragment<e> {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f32101r = new a((u) null);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private static final String f32102s = "IS_FLOWCONTROL_SEPARATE_SETTING";

    /* renamed from: t  reason: collision with root package name */
    private static c f32103t;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public MenuItem f32104o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private Boolean f32105p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f32106q = FragmentViewModelLazyKt.h(this, n0.d(LanSettingsViewModel.class), new LanFlowControlFragment$special$$inlined$activityViewModels$default$1(this), new LanFlowControlFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new LanFlowControlFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/view/LanFlowControlFragment$a;", "", "", "isSaveSupport", "Lcom/tplink/apps/feature/lan/ip/lanip/view/LanFlowControlFragment;", "a", "", "IS_FLOWCONTROL_SEPARATE_SETTING", "Ljava/lang/String;", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ LanFlowControlFragment b(a aVar, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.a(z10);
        }

        @NotNull
        public final LanFlowControlFragment a(boolean z10) {
            Bundle bundle = new Bundle();
            LanFlowControlFragment lanFlowControlFragment = new LanFlowControlFragment();
            bundle.putBoolean(LanFlowControlFragment.f32102s, z10);
            lanFlowControlFragment.setArguments(bundle);
            return lanFlowControlFragment;
        }
    }

    private final void D1() {
        MenuItem menuItem = this.f32104o;
        if (menuItem != null) {
            menuItem.setEnabled(E1().r());
        }
    }

    private final LanSettingsViewModel E1() {
        return (LanSettingsViewModel) this.f32106q.getValue();
    }

    private final void F1() {
        Bundle arguments = getArguments();
        this.f32105p = arguments != null ? Boolean.valueOf(arguments.getBoolean(f32102s)) : null;
    }

    private final void G1() {
        ((e) N0()).f34849e.f22378b.setTitle(getString(c.e.mp_wl_lan_flow_control));
        j1(((e) N0()).f34849e.f22378b);
        setHasOptionsMenu(true);
        e eVar = (e) N0();
        eVar.f34847c.setOnClickListener(new f(this));
        int i10 = 0;
        eVar.f34847c.getEndIcon().setVisibility(E1().N() ^ true ? 0 : 8);
        eVar.f34848d.setOnClickListener(new g(this));
        eVar.f34848d.getEndIcon().setVisibility(true ^ E1().N() ? 0 : 8);
        TextView textView = eVar.f34852h;
        f0.o(textView, "tvRemoteControl");
        if (!E1().N()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public static final void H1(LanFlowControlFragment lanFlowControlFragment, View view) {
        if (f32103t == null) {
            f32103t = new sb.c();
        }
        if (!f32103t.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanFlowControlFragment", "initView$lambda$4$lambda$2", new Object[]{view}))) {
            f0.p(lanFlowControlFragment, "this$0");
            lanFlowControlFragment.K1(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void I1(LanFlowControlFragment lanFlowControlFragment, View view) {
        if (f32103t == null) {
            f32103t = new sb.c();
        }
        if (!f32103t.b(d.b("com/tplink/apps/feature/lan/ip/lanip/view/LanFlowControlFragment", "initView$lambda$4$lambda$3", new Object[]{view}))) {
            f0.p(lanFlowControlFragment, "this$0");
            lanFlowControlFragment.K1(false);
        }
    }

    private final void J1() {
        E1().S();
    }

    private final void K1(boolean z10) {
        ArrayList arrayList = new ArrayList();
        int i10 = c.k.common_turn_on;
        int i11 = 0;
        LanSettingsViewModel E1 = E1();
        arrayList.add(new TPSimplePopupMenuItem(i10, (!z10 ? !E1.I() : !E1.E()) ? 0 : b.g.ic_mtrl_chip_checked_black));
        int i12 = c.k.common_turn_off;
        LanSettingsViewModel E12 = E1();
        if (!z10 ? !E12.I() : !E12.E()) {
            i11 = b.g.ic_mtrl_chip_checked_black;
        }
        arrayList.add(new TPSimplePopupMenuItem(i12, i11));
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        e eVar = (e) N0();
        TPTwoLineItemView tPTwoLineItemView = z10 ? eVar.f34847c : eVar.f34848d;
        f0.o(tPTwoLineItemView, "if (isRx) {\n            …ding.itemTx\n            }");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(requireContext, tPTwoLineItemView);
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        tPListPopupWindow.k(new TPSimplePopupAdapter(requireContext2, arrayList)).o(new h(this, z10)).m(-getResources().getDimensionPixelSize(b.f.abc_star_small)).l(d0.f9815c).f().a();
    }

    /* access modifiers changed from: private */
    public static final void L1(LanFlowControlFragment lanFlowControlFragment, boolean z10, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(lanFlowControlFragment, "this$0");
        if (i10 != 0) {
            if (i10 == 1) {
                lanFlowControlFragment.E1().c0(z10);
            }
            lanFlowControlFragment.D1();
        }
        lanFlowControlFragment.E1().d0(z10);
        lanFlowControlFragment.S1();
        lanFlowControlFragment.D1();
    }

    /* access modifiers changed from: private */
    public final void M1() {
        TPSnackBar.Companion companion = TPSnackBar.f46707y;
        ConstraintLayout b10 = ((e) N0()).getRoot();
        f0.o(b10, "viewBinding.root");
        String string = getString(c.k.save_fail_note, getString(c.e.mp_wl_lan_settings));
        f0.o(string, "getString(com.tplink.app…ring.mp_wl_lan_settings))");
        companion.b(b10, string, LanFlowControlFragment$showSaveFail$1.f32107a);
    }

    /* access modifiers changed from: private */
    public final void N1(MenuItem menuItem) {
        MenuItem menuItem2 = this.f32104o;
        if (menuItem2 != null) {
            menuItem2.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        }
    }

    /* access modifiers changed from: private */
    public final void O1(MenuItem menuItem) {
        MenuItem menuItem2 = this.f32104o;
        if (menuItem2 != null) {
            menuItem2.setActionView((View) null);
        }
    }

    private final void P1() {
        E1().y().j(getViewLifecycleOwner(), new d(new LanFlowControlFragment$subscribeToViewModel$1(this)));
        SingleLiveEvent2<Boolean> F = E1().F();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        F.j(viewLifecycleOwner, new e(new LanFlowControlFragment$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void Q1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void R1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void S1() {
        e eVar = (e) N0();
        eVar.f34847c.setContentText(E1().E() ? c.k.common_on : c.k.common_off);
        eVar.f34848d.setContentText(E1().I() ? c.k.common_on : c.k.common_off);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C1 */
    public e q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        e c10 = e.c(layoutInflater);
        f0.o(c10, "inflate(inflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        if (f0.g(this.f32105p, Boolean.TRUE)) {
            return E1().p();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        F1();
        G1();
        P1();
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.f32104o = findItem;
        if (findItem != null) {
            findItem.setVisible(!E1().N() && f0.g(this.f32105p, Boolean.TRUE));
        }
        D1();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.g.common_save) {
            return true;
        }
        J1();
        return true;
    }
}
