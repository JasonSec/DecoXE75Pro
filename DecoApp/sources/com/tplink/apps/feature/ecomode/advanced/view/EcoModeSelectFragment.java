package com.tplink.apps.feature.ecomode.advanced.view;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import com.tplink.apps.data.ecomode.advanced.model.FeatureInfo;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import j7.s;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u0019\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0013\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J$\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020 H\u0016J\u0010\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0011H\u0016J\b\u0010$\u001a\u00020\rH\u0016R\u001b\u0010*\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/EcoModeSelectFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/s;", "Lkotlin/d1;", "L1", "K1", "", "type", "T1", "powerModeType", "V1", "W1", "G1", "", "isSuccess", "J1", "(Ljava/lang/Boolean;)V", "Landroid/view/MenuItem;", "loading", "U1", "I1", "X1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "F1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "item", "onOptionsItemSelected", "m", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "o", "Lkotlin/p;", "H1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "p", "Ljava/lang/String;", "q", "Landroid/view/MenuItem;", "mSaveMenu", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class EcoModeSelectFragment extends Hilt_EcoModeSelectFragment<s> {

    /* renamed from: r  reason: collision with root package name */
    private static c f30438r;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30439o = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoModeSelectFragment$special$$inlined$activityViewModels$default$1(this), new EcoModeSelectFragment$special$$inlined$activityViewModels$default$2((a) null, this), new EcoModeSelectFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private String f30440p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private MenuItem f30441q;

    private final void G1() {
        MenuItem menuItem = this.f30441q;
        if (menuItem != null) {
            menuItem.setEnabled(H1().v0(this.f30440p));
        }
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel H1() {
        return (EcoModeViewModel) this.f30439o.getValue();
    }

    private final void I1() {
        if (this.f30440p != null && H1().r1() != null) {
            MenuItem menuItem = this.f30441q;
            if (menuItem != null) {
                U1(menuItem, true);
            }
            EcoModeViewModel H1 = H1();
            String str = this.f30440p;
            f0.m(str);
            FeatureInfo r12 = H1().r1();
            f0.m(r12);
            H1.P3(str, r12);
        }
    }

    /* access modifiers changed from: private */
    public final void J1(Boolean bool) {
        if (bool != null) {
            MenuItem menuItem = this.f30441q;
            if (menuItem != null) {
                U1(menuItem, false);
            }
            if (bool.booleanValue()) {
                f.a(this).s0();
            } else {
                TPSnackBar.Companion companion = TPSnackBar.f46707y;
                ConstraintLayout b10 = ((s) N0()).getRoot();
                f0.o(b10, "viewBinding.root");
                String string = getString(c.h.mp_ad_first_set_eco_failed);
                f0.o(string, "getString(R.string.mp_ad_first_set_eco_failed)");
                companion.b(b10, string, EcoModeSelectFragment$handleSwitchScheduleEvent$1.f30442a);
            }
            H1().l2().n(null);
        }
    }

    private final void K1() {
        s sVar = (s) N0();
        TPConstraintCardView tPConstraintCardView = sVar.f33518d;
        f0.o(tPConstraintCardView, "cvSmart");
        g.g(tPConstraintCardView).r(new EcoModeSelectFragment$initAccessibility$1$1(sVar)).g();
        TPConstraintCardView tPConstraintCardView2 = sVar.f33519e;
        f0.o(tPConstraintCardView2, "cvStandby");
        g.g(tPConstraintCardView2).r(new EcoModeSelectFragment$initAccessibility$1$2(sVar)).g();
        TPConstraintCardView tPConstraintCardView3 = sVar.f33517c;
        f0.o(tPConstraintCardView3, "cvCustom");
        g.g(tPConstraintCardView3).r(new EcoModeSelectFragment$initAccessibility$1$3(sVar)).g();
    }

    private final void L1() {
        setHasOptionsMenu(true);
        ((s) N0()).f33522h.f22378b.setTitle(getString(c.h.mp_ad_eco_mode_power_saving_mode));
        ((s) N0()).f33522h.f22378b.setNavigationOnClickListener(new p5(this));
        j1(((s) N0()).f33522h.f22378b);
        EcoModeViewModel.W4(H1(), (String) null, 1, (Object) null);
        this.f30440p = H1().P1().getType();
        ((s) N0()).f33518d.setOnClickListener(new q5(this));
        ((s) N0()).f33519e.setOnClickListener(new r5(this));
        ((s) N0()).f33517c.setOnClickListener(new s5(this));
        ((s) N0()).f33520f.setOnClickListener(new t5(this));
        ((s) N0()).f33521g.setOnClickListener(new u5(this));
        ((s) N0()).f33516b.setOnClickListener(new v5(this));
        T1(this.f30440p);
        G1();
        K1();
    }

    /* access modifiers changed from: private */
    public static final void M1(EcoModeSelectFragment ecoModeSelectFragment, View view) {
        if (f30438r == null) {
            f30438r = new sb.c();
        }
        if (!f30438r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSelectFragment", "initView$lambda$2", new Object[]{view}))) {
            f0.p(ecoModeSelectFragment, "this$0");
            f.a(ecoModeSelectFragment).s0();
        }
    }

    /* access modifiers changed from: private */
    public static final void N1(EcoModeSelectFragment ecoModeSelectFragment, View view) {
        if (f30438r == null) {
            f30438r = new sb.c();
        }
        if (!f30438r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSelectFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoModeSelectFragment, "this$0");
            ecoModeSelectFragment.V1("auto");
        }
    }

    /* access modifiers changed from: private */
    public static final void O1(EcoModeSelectFragment ecoModeSelectFragment, View view) {
        if (f30438r == null) {
            f30438r = new sb.c();
        }
        if (!f30438r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSelectFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoModeSelectFragment, "this$0");
            ecoModeSelectFragment.V1("standby");
        }
    }

    /* access modifiers changed from: private */
    public static final void P1(EcoModeSelectFragment ecoModeSelectFragment, View view) {
        if (f30438r == null) {
            f30438r = new sb.c();
        }
        if (!f30438r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSelectFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(ecoModeSelectFragment, "this$0");
            ecoModeSelectFragment.V1("custom");
        }
    }

    /* access modifiers changed from: private */
    public static final void Q1(EcoModeSelectFragment ecoModeSelectFragment, View view) {
        if (f30438r == null) {
            f30438r = new sb.c();
        }
        if (!f30438r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSelectFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(ecoModeSelectFragment, "this$0");
            ecoModeSelectFragment.W1();
        }
    }

    /* access modifiers changed from: private */
    public static final void R1(EcoModeSelectFragment ecoModeSelectFragment, View view) {
        if (f30438r == null) {
            f30438r = new sb.c();
        }
        if (!f30438r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSelectFragment", "initView$lambda$7", new Object[]{view}))) {
            f0.p(ecoModeSelectFragment, "this$0");
            ecoModeSelectFragment.W1();
        }
    }

    /* access modifiers changed from: private */
    public static final void S1(EcoModeSelectFragment ecoModeSelectFragment, View view) {
        if (f30438r == null) {
            f30438r = new sb.c();
        }
        if (!f30438r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/EcoModeSelectFragment", "initView$lambda$8", new Object[]{view}))) {
            f0.p(ecoModeSelectFragment, "this$0");
            ecoModeSelectFragment.W1();
        }
    }

    /* access modifiers changed from: private */
    public final void T1(String str) {
        if (str != null) {
            if (f0.g("auto", str)) {
                ((s) N0()).f33527m.setEndIcon(c.f.mp_svg_hook);
                TPConstraintCardView tPConstraintCardView = ((s) N0()).f33518d;
                f0.o(tPConstraintCardView, "viewBinding.cvSmart");
                g.A(tPConstraintCardView, true);
                TPConstraintCardView tPConstraintCardView2 = ((s) N0()).f33519e;
                f0.o(tPConstraintCardView2, "viewBinding.cvStandby");
                g.A(tPConstraintCardView2, false);
                TPConstraintCardView tPConstraintCardView3 = ((s) N0()).f33517c;
                f0.o(tPConstraintCardView3, "viewBinding.cvCustom");
                g.A(tPConstraintCardView3, false);
                ((s) N0()).f33528n.setEndIcon((Drawable) null);
                ((s) N0()).f33526l.setEndIcon((Drawable) null);
                ((s) N0()).f33520f.setVisibility(0);
                ((s) N0()).f33521g.setVisibility(8);
            } else if (f0.g("standby", str)) {
                ((s) N0()).f33527m.setEndIcon((Drawable) null);
                ((s) N0()).f33528n.setEndIcon(c.f.mp_svg_hook);
                TPConstraintCardView tPConstraintCardView4 = ((s) N0()).f33518d;
                f0.o(tPConstraintCardView4, "viewBinding.cvSmart");
                g.A(tPConstraintCardView4, false);
                TPConstraintCardView tPConstraintCardView5 = ((s) N0()).f33519e;
                f0.o(tPConstraintCardView5, "viewBinding.cvStandby");
                g.A(tPConstraintCardView5, true);
                TPConstraintCardView tPConstraintCardView6 = ((s) N0()).f33517c;
                f0.o(tPConstraintCardView6, "viewBinding.cvCustom");
                g.A(tPConstraintCardView6, false);
                ((s) N0()).f33526l.setEndIcon((Drawable) null);
                ((s) N0()).f33520f.setVisibility(8);
                ((s) N0()).f33521g.setVisibility(0);
            } else {
                ((s) N0()).f33527m.setEndIcon((Drawable) null);
                ((s) N0()).f33528n.setEndIcon((Drawable) null);
                ((s) N0()).f33526l.setEndIcon(c.f.mp_svg_hook);
                TPConstraintCardView tPConstraintCardView7 = ((s) N0()).f33518d;
                f0.o(tPConstraintCardView7, "viewBinding.cvSmart");
                g.A(tPConstraintCardView7, false);
                TPConstraintCardView tPConstraintCardView8 = ((s) N0()).f33519e;
                f0.o(tPConstraintCardView8, "viewBinding.cvStandby");
                g.A(tPConstraintCardView8, false);
                TPConstraintCardView tPConstraintCardView9 = ((s) N0()).f33517c;
                f0.o(tPConstraintCardView9, "viewBinding.cvCustom");
                g.A(tPConstraintCardView9, true);
                ((s) N0()).f33520f.setVisibility(8);
                ((s) N0()).f33521g.setVisibility(8);
                ((s) N0()).f33516b.setVisibility(0);
                H1().V4(str);
            }
            ((s) N0()).f33516b.setVisibility(8);
            H1().V4(str);
        }
    }

    private final void U1(MenuItem menuItem, boolean z10) {
        if (z10) {
            menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        } else {
            menuItem.setActionView((View) null);
        }
    }

    private final void V1(String str) {
        this.f30440p = str;
        T1(str);
        G1();
    }

    private final void W1() {
        H1().b4(this.f30440p);
        EcoModeFeatureSheet ecoModeFeatureSheet = new EcoModeFeatureSheet();
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        ecoModeFeatureSheet.show(childFragmentManager, EcoModeFeatureSheet.class.getName());
    }

    private final void X1() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).B(c.h.mp_ad_keep_editing, (DialogInterface.OnClickListener) null).r(c.h.mp_ad_discard, new y5(this)).m(c.h.mp_ad_discard_changes).O();
    }

    /* access modifiers changed from: private */
    public static final void Y1(EcoModeSelectFragment ecoModeSelectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoModeSelectFragment, "this$0");
        f.a(ecoModeSelectFragment).s0();
    }

    /* access modifiers changed from: private */
    public static final void Z1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void a2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: F1 */
    public s q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        s d10 = s.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        L1();
        H1().l1().j(getViewLifecycleOwner(), new w5(new EcoModeSelectFragment$subscribeViewModel$1(this)));
        SingleLiveEvent2<Boolean> l22 = H1().l2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        l22.j(viewLifecycleOwner, new x5(new EcoModeSelectFragment$subscribeViewModel$2(this)));
    }

    public boolean m() {
        if (!H1().v0(this.f30440p)) {
            return super.m();
        }
        X1();
        return true;
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.f30441q = findItem;
        if (findItem != null) {
            findItem.setTitle(getString(c.k.common_save));
        }
        G1();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == b.h.home) {
            f.a(this).s0();
            return false;
        } else if (menuItem.getItemId() != c.g.common_save) {
            return false;
        } else {
            I1();
            return false;
        }
    }
}
