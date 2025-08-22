package com.tplink.apps.feature.ecomode.advanced.view.smart;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPMaterialToolBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.g;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J$\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001dH\u0016J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020\u000bH\u0016R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00064"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceSettingsFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/g;", "Lkotlin/d1;", "W1", "H1", "I1", "Y1", "", "modeSelected", "P1", "", "O1", "G1", "R1", "T1", "enable", "Q1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "E1", "onResume", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "m", "", "o", "Ljava/lang/String;", "mDeviceId", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "p", "Lkotlin/p;", "F1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "mViewModel", "q", "Landroid/view/MenuItem;", "mSaveMenu", "<init>", "()V", "r", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoDeviceSettingsFragment extends Hilt_EcoDeviceSettingsFragment<g> {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f30699r = new a((u) null);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final String f30700s = "device_id";

    /* renamed from: t  reason: collision with root package name */
    private static c f30701t;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private String f30702o = "";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f30703p = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoDeviceSettingsFragment$special$$inlined$activityViewModels$default$1(this), new EcoDeviceSettingsFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoDeviceSettingsFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public MenuItem f30704q;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceSettingsFragment$a;", "", "", "DEVICE_ID", "Ljava/lang/String;", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public static final /* synthetic */ g C1(EcoDeviceSettingsFragment ecoDeviceSettingsFragment) {
        return (g) ecoDeviceSettingsFragment.N0();
    }

    private final EcoModeViewModel F1() {
        return (EcoModeViewModel) this.f30703p.getValue();
    }

    private final void G1() {
        if (F1().i1() != null) {
            EcoModeDeviceItem i12 = F1().i1();
            f0.m(i12);
            if (7 != i12.getDeviceConfigureType()) {
                EcoModeDeviceItem i13 = F1().i1();
                f0.m(i13);
                if (5 == i13.getDeviceConfigureType()) {
                    F1().A0(this.f30702o);
                } else {
                    F1().x0(this.f30702o);
                }
            } else if (F1().k1().isDeviceLastTurnOff(this.f30702o)) {
                T1();
                return;
            } else {
                F1().B4(this.f30702o);
            }
            MenuItem menuItem = this.f30704q;
            if (menuItem != null) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            }
            Q1(false);
        }
    }

    private final void H1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("device_id", "");
            f0.o(string, "it.getString(DEVICE_ID, \"\")");
            this.f30702o = string;
        }
    }

    private final void I1() {
        String str;
        MenuItem menuItem = this.f30704q;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
        TPMaterialToolBar tPMaterialToolBar = ((g) N0()).f33338l.f22378b;
        EcoModeDeviceItem i12 = F1().i1();
        if (i12 == null || (str = i12.getDeviceName()) == null) {
            str = "";
        }
        tPMaterialToolBar.setTitle(str);
        g gVar = (g) N0();
        gVar.f33335i.getContent().setSingleLine(false);
        gVar.f33335i.setOnClickListener(new p(this));
        gVar.f33329c.getContent().setSingleLine(false);
        gVar.f33329c.setOnClickListener(new q(this));
        gVar.f33339m.getContent().setSingleLine(false);
        gVar.f33339m.setOnClickListener(new r(this));
        gVar.f33332f.setOnClickListener(new s(this));
        gVar.f33328b.setOnClickListener(new t(this));
    }

    /* access modifiers changed from: private */
    public static final void J1(EcoDeviceSettingsFragment ecoDeviceSettingsFragment, View view) {
        if (f30701t == null) {
            f30701t = new c();
        }
        if (!f30701t.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceSettingsFragment", "initView$lambda$8$lambda$3", new Object[]{view}))) {
            f0.p(ecoDeviceSettingsFragment, "this$0");
            ecoDeviceSettingsFragment.P1(5);
        }
    }

    /* access modifiers changed from: private */
    public static final void K1(EcoDeviceSettingsFragment ecoDeviceSettingsFragment, View view) {
        if (f30701t == null) {
            f30701t = new c();
        }
        if (!f30701t.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceSettingsFragment", "initView$lambda$8$lambda$4", new Object[]{view}))) {
            f0.p(ecoDeviceSettingsFragment, "this$0");
            ecoDeviceSettingsFragment.P1(6);
        }
    }

    /* access modifiers changed from: private */
    public static final void L1(EcoDeviceSettingsFragment ecoDeviceSettingsFragment, View view) {
        if (f30701t == null) {
            f30701t = new c();
        }
        if (!f30701t.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceSettingsFragment", "initView$lambda$8$lambda$5", new Object[]{view}))) {
            f0.p(ecoDeviceSettingsFragment, "this$0");
            ecoDeviceSettingsFragment.P1(7);
        }
    }

    /* access modifiers changed from: private */
    public static final void M1(EcoDeviceSettingsFragment ecoDeviceSettingsFragment, View view) {
        if (f30701t == null) {
            f30701t = new c();
        }
        if (!f30701t.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceSettingsFragment", "initView$lambda$8$lambda$6", new Object[]{view}))) {
            f0.p(ecoDeviceSettingsFragment, "this$0");
            Bundle bundle = new Bundle();
            bundle.putString("device_id", ecoDeviceSettingsFragment.f30702o);
            f.a(ecoDeviceSettingsFragment).W(c.e.ecoDeviceSettings_to_devicePowerModeSelected, bundle);
        }
    }

    /* access modifiers changed from: private */
    public static final void N1(EcoDeviceSettingsFragment ecoDeviceSettingsFragment, View view) {
        if (f30701t == null) {
            f30701t = new sb.c();
        }
        if (!f30701t.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoDeviceSettingsFragment", "initView$lambda$8$lambda$7", new Object[]{view}))) {
            f0.p(ecoDeviceSettingsFragment, "this$0");
            Bundle bundle = new Bundle();
            bundle.putString("device_id", ecoDeviceSettingsFragment.f30702o);
            f.a(ecoDeviceSettingsFragment).W(c.e.ecoDeviceSettings_to_deviceEffectiveSet, bundle);
        }
    }

    private final boolean O1() {
        return F1().I2(this.f30702o);
    }

    private final void P1(int i10) {
        if (i10 == 5) {
            g gVar = (g) N0();
            gVar.f33335i.setEndIcon(c.f.mp_svg_hook);
            gVar.f33329c.setEndIcon((Drawable) null);
            gVar.f33339m.setEndIcon((Drawable) null);
            gVar.f33335i.setSelected(true);
            gVar.f33329c.setSelected(false);
            gVar.f33339m.setSelected(false);
            gVar.f33334h.setVisibility(0);
            gVar.f33330d.setVisibility(8);
            EcoModeDeviceItem i12 = F1().i1();
            if (i12 != null) {
                i12.setEnable(Boolean.TRUE);
                PowerModeBean powerMode = i12.getPowerMode();
                if (powerMode != null) {
                    powerMode.setType("auto_power");
                }
            }
        } else if (i10 == 6 || i10 == 8) {
            g gVar2 = (g) N0();
            gVar2.f33335i.setEndIcon((Drawable) null);
            gVar2.f33329c.setEndIcon(c.f.mp_svg_hook);
            gVar2.f33339m.setEndIcon((Drawable) null);
            gVar2.f33335i.setSelected(false);
            gVar2.f33329c.setSelected(true);
            gVar2.f33339m.setSelected(false);
            gVar2.f33334h.setVisibility(8);
            gVar2.f33330d.setVisibility(0);
            F1().u3();
            Y1();
        } else {
            g gVar3 = (g) N0();
            gVar3.f33335i.setEndIcon((Drawable) null);
            gVar3.f33329c.setEndIcon((Drawable) null);
            gVar3.f33339m.setEndIcon(c.f.mp_svg_hook);
            gVar3.f33335i.setSelected(false);
            gVar3.f33329c.setSelected(false);
            gVar3.f33339m.setSelected(true);
            gVar3.f33334h.setVisibility(8);
            gVar3.f33330d.setVisibility(8);
            EcoModeDeviceItem i13 = F1().i1();
            if (i13 != null) {
                i13.setEnable(Boolean.FALSE);
            }
        }
        MenuItem menuItem = this.f30704q;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    /* access modifiers changed from: private */
    public final void Q1(boolean z10) {
        g gVar = (g) N0();
        gVar.f33335i.setEnabled(z10);
        gVar.f33335i.getTitle().setEnabled(z10);
        gVar.f33329c.setEnabled(z10);
        gVar.f33329c.getTitle().setEnabled(z10);
        gVar.f33339m.setEnabled(z10);
        gVar.f33339m.getTitle().setEnabled(z10);
    }

    private final void R1() {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).B(c.h.mp_ad_keep_editing, (DialogInterface.OnClickListener) null).r(c.h.mp_ad_discard, new l(this)).m(c.h.mp_ad_discard_changes).O();
    }

    /* access modifiers changed from: private */
    public static final void S1(EcoDeviceSettingsFragment ecoDeviceSettingsFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoDeviceSettingsFragment, "this$0");
        f.a(ecoDeviceSettingsFragment).s0();
    }

    private final void T1() {
        boolean v12 = F1().v1(this.f30702o);
        String string = v12 ? getString(c.h.mp_ad_turn_off_last_node_tip) : "";
        f0.o(string, "if (isTurnOffL2L3) {\n   …\n            \"\"\n        }");
        String string2 = getString(v12 ? c.h.mp_ad_eco_mode_v2_turnoff_l2l3_message : c.h.mp_ad_turn_off_last_node_tip);
        f0.o(string2, "if (isTurnOffL2L3) {\n   …_last_node_tip)\n        }");
        x2.b bVar = new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error);
        bVar.K(string).n(string2).B(c.k.common_turn_off, new n(this)).r(c.k.common_cancel, new o());
        androidx.appcompat.app.c a10 = bVar.a();
        f0.o(a10, "builder.create()");
        a10.show();
        TextView textView = (TextView) a10.findViewById(b.h.alertTitle);
        if (textView != null) {
            textView.setSingleLine(false);
            textView.setMaxLines(10);
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(EcoDeviceSettingsFragment ecoDeviceSettingsFragment, DialogInterface dialogInterface, int i10) {
        f0.p(ecoDeviceSettingsFragment, "this$0");
        ecoDeviceSettingsFragment.F1().B4(ecoDeviceSettingsFragment.f30702o);
        MenuItem menuItem = ecoDeviceSettingsFragment.f30704q;
        if (menuItem != null) {
            menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        }
        ecoDeviceSettingsFragment.Q1(false);
    }

    /* access modifiers changed from: private */
    public static final void V1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void W1() {
        SingleLiveEvent2<Boolean> l22 = F1().l2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        l22.j(viewLifecycleOwner, new m(new EcoDeviceSettingsFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void X1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void Y1() {
        String str;
        PowerModeBean powerMode;
        PowerModeBean powerMode2;
        TPTwoLineItemView tPTwoLineItemView = ((g) N0()).f33332f;
        EcoModeDeviceItem i12 = F1().i1();
        String str2 = null;
        if (i12 == null || (powerMode2 = i12.getPowerMode()) == null) {
            str = null;
        } else {
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            str = com.tplink.apps.feature.ecomode.advanced.widget.a.w(powerMode2, requireContext);
        }
        tPTwoLineItemView.setContentText(str);
        TPTwoLineItemView tPTwoLineItemView2 = ((g) N0()).f33328b;
        EcoModeDeviceItem i13 = F1().i1();
        if (!(i13 == null || (powerMode = i13.getPowerMode()) == null)) {
            Context requireContext2 = requireContext();
            f0.o(requireContext2, "requireContext()");
            str2 = com.tplink.apps.feature.ecomode.advanced.widget.a.B(powerMode, requireContext2);
        }
        tPTwoLineItemView2.setContentText(str2);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: E1 */
    public g q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        g c10 = g.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        j1(((g) N0()).f33338l.f22378b);
        setHasOptionsMenu(true);
        W1();
        H1();
        I1();
    }

    public boolean m() {
        MenuItem menuItem = this.f30704q;
        if ((menuItem != null ? menuItem.getActionView() : null) != null || !O1()) {
            return super.m();
        }
        R1();
        return true;
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.f30704q = findItem;
        if (findItem != null) {
            findItem.setTitle(getString(c.k.common_save));
        }
        MenuItem menuItem = this.f30704q;
        if (menuItem != null) {
            menuItem.setEnabled(O1());
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == b.h.home) {
            m();
            return true;
        }
        if (menuItem.getItemId() == c.g.common_save) {
            G1();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public void onResume() {
        EcoModeDeviceItem i12 = F1().i1();
        if (i12 != null) {
            P1(i12.getDeviceConfigureType());
        }
        super.onResume();
    }
}
