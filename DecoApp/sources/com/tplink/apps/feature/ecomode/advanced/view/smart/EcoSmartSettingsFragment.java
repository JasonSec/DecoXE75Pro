package com.tplink.apps.feature.ecomode.advanced.view.smart;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.adapter.DevicePowerModeConfigureAdapter;
import com.tplink.apps.feature.ecomode.advanced.adapter.PopMenuHookAdapter;
import com.tplink.apps.feature.ecomode.advanced.adapter.e;
import com.tplink.apps.feature.ecomode.advanced.view.EcoGuideSheetFragment;
import com.tplink.apps.feature.ecomode.advanced.view.smart.EcoControlSheetFragment;
import com.tplink.apps.feature.ecomode.advanced.viewmodel.EcoModeViewModel;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import j7.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J(\u0010\u0011\u001a\u00020\u00032\u001e\u0010\u0010\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002J$\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0010\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016R\u001b\u0010'\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoSmartSettingsFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lj7/u;", "Lkotlin/d1;", "S1", "K1", "a2", "Landroid/view/View;", "view", "P1", "R1", "Z1", "W1", "Lkotlin/Pair;", "", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "pair", "N1", "O1", "", "deviceId", "J1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "H1", "l1", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "o", "Lkotlin/p;", "I1", "()Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/EcoModeViewModel;", "viewModel", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/DevicePowerModeConfigureAdapter;", "p", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/DevicePowerModeConfigureAdapter;", "supportAdapter", "", "q", "I", "ecoAutoStatus", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class EcoSmartSettingsFragment extends Hilt_EcoSmartSettingsFragment<u> {

    /* renamed from: r  reason: collision with root package name */
    private static sb.c f30710r;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30711o = FragmentViewModelLazyKt.h(this, n0.d(EcoModeViewModel.class), new EcoSmartSettingsFragment$special$$inlined$activityViewModels$default$1(this), new EcoSmartSettingsFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new EcoSmartSettingsFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private DevicePowerModeConfigureAdapter f30712p = new DevicePowerModeConfigureAdapter(new ArrayList(), getContext(), false, 4, (kotlin.jvm.internal.u) null);
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f30713q = 3;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/smart/EcoSmartSettingsFragment$a", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/DevicePowerModeConfigureAdapter$a;", "", "deviceId", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements DevicePowerModeConfigureAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoSmartSettingsFragment f30714a;

        a(EcoSmartSettingsFragment ecoSmartSettingsFragment) {
            this.f30714a = ecoSmartSettingsFragment;
        }

        public void a(@Nullable String str) {
            this.f30714a.J1(str);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/smart/EcoSmartSettingsFragment$b", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoSmartSettingsFragment f30715a;

        b(EcoSmartSettingsFragment ecoSmartSettingsFragment) {
            this.f30715a = ecoSmartSettingsFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                EcoSmartSettingsFragment ecoSmartSettingsFragment = this.f30715a;
                if (z10) {
                    EcoSmartSettingsFragment.A1(ecoSmartSettingsFragment).f33556b.getActionLoading().setVisibility(0);
                    EcoSmartSettingsFragment.A1(this.f30715a).f33556b.getActionSwitch().setVisibility(8);
                    this.f30715a.I1().n4();
                    return;
                }
                ecoSmartSettingsFragment.O1();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/ecomode/advanced/view/smart/EcoSmartSettingsFragment$c", "Lcom/tplink/apps/feature/ecomode/advanced/view/smart/EcoControlSheetFragment$a;", "", "clickIndividual", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements EcoControlSheetFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EcoSmartSettingsFragment f30716a;

        c(EcoSmartSettingsFragment ecoSmartSettingsFragment) {
            this.f30716a = ecoSmartSettingsFragment;
        }

        public void a(boolean z10) {
            if (z10) {
                this.f30716a.f30713q = 4;
            }
            this.f30716a.a2();
        }
    }

    public static final /* synthetic */ u A1(EcoSmartSettingsFragment ecoSmartSettingsFragment) {
        return (u) ecoSmartSettingsFragment.N0();
    }

    /* access modifiers changed from: private */
    public final EcoModeViewModel I1() {
        return (EcoModeViewModel) this.f30711o.getValue();
    }

    /* access modifiers changed from: private */
    public final void J1(String str) {
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putString("device_id", str);
            f.a(this).W(c.e.ecoModeSmartSettings_to_ecoModeDeviceSettings, bundle);
            I1().x2(str);
        }
    }

    private final void K1() {
        ((u) N0()).f33568n.f22378b.setTitle(getString(c.h.mp_ad_eco_mode_settings));
        ((u) N0()).f33556b.setTitleText(getString(c.h.mp_ad_eco_mode_smart_for_all_v2));
        ((u) N0()).f33558d.setVisibility(8);
        ((u) N0()).f33556b.setVisibility(0);
        ((u) N0()).f33562h.setVisibility(0);
        ((u) N0()).f33561g.setOnClickListener(new j0(this));
        ((u) N0()).f33558d.setOnClickListener(new k0(this));
        this.f30712p.l(new a(this));
        ((u) N0()).f33556b.setActionCheckedChangeListener(new b(this));
        TextView textView = ((u) N0()).f33565k;
        f0.o(textView, "viewBinding.smartMode");
        g.g(textView).t();
    }

    /* access modifiers changed from: private */
    public static final void L1(EcoSmartSettingsFragment ecoSmartSettingsFragment, View view) {
        if (f30710r == null) {
            f30710r = new sb.c();
        }
        if (!f30710r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoSmartSettingsFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(ecoSmartSettingsFragment, "this$0");
            int i10 = ecoSmartSettingsFragment.f30713q;
            if (3 == i10) {
                ecoSmartSettingsFragment.O1();
            } else if (1 == i10 || 2 == i10) {
                ((u) ecoSmartSettingsFragment.N0()).f33561g.getActionLoading().setVisibility(0);
                ecoSmartSettingsFragment.I1().N4();
            } else {
                ecoSmartSettingsFragment.R1();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void M1(EcoSmartSettingsFragment ecoSmartSettingsFragment, View view) {
        if (f30710r == null) {
            f30710r = new sb.c();
        }
        if (!f30710r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoSmartSettingsFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(ecoSmartSettingsFragment, "this$0");
            f0.o(view, "it");
            ecoSmartSettingsFragment.P1(view);
        }
    }

    /* access modifiers changed from: private */
    public final void N1(Pair<? extends List<EcoModeDeviceItem>, ? extends List<EcoModeDeviceItem>> pair) {
        ConcatAdapter.Config a10 = new ConcatAdapter.Config.a().b(true).a();
        f0.o(a10, "Builder().setIsolateViewTypes(true).build()");
        ConcatAdapter concatAdapter = new ConcatAdapter(a10, (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        if (!((Collection) pair.getFirst()).isEmpty()) {
            this.f30712p.m((List) pair.getFirst(), requireContext());
            concatAdapter.f(this.f30712p);
        }
        if (!((Collection) pair.getSecond()).isEmpty()) {
            DevicePowerModeConfigureAdapter devicePowerModeConfigureAdapter = new DevicePowerModeConfigureAdapter((List) pair.getSecond(), requireContext(), false, 4, (kotlin.jvm.internal.u) null);
            concatAdapter.f(new com.tplink.apps.feature.ecomode.advanced.adapter.f());
            concatAdapter.f(devicePowerModeConfigureAdapter);
        }
        if ((!((Collection) pair.getFirst()).isEmpty()) || (!((Collection) pair.getSecond()).isEmpty())) {
            ((u) N0()).f33559e.setAdapter(concatAdapter);
        }
    }

    /* access modifiers changed from: private */
    public final void O1() {
        if (isAdded()) {
            EcoControlSheetFragment ecoControlSheetFragment = new EcoControlSheetFragment();
            ecoControlSheetFragment.M3(new c(this));
            FragmentManager childFragmentManager = getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            ecoControlSheetFragment.show(childFragmentManager, EcoControlSheetFragment.class.getName());
        }
    }

    private final void P1(View view) {
        e[] eVarArr = new e[2];
        boolean z10 = false;
        eVarArr[0] = new e(getString(c.k.common_smart), 3 == this.f30713q);
        String string = getString(c.h.mp_ad_common_manually);
        if (3 != this.f30713q) {
            z10 = true;
        }
        eVarArr[1] = new e(string, z10);
        List M = CollectionsKt__CollectionsKt.M(eVarArr);
        Context context = view.getContext();
        f0.o(context, "view.context");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(context, view);
        Context context2 = view.getContext();
        f0.o(context2, "view.context");
        tPListPopupWindow.k(new PopMenuHookAdapter(context2, M)).o(new l0(this)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void Q1(EcoSmartSettingsFragment ecoSmartSettingsFragment, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(ecoSmartSettingsFragment, "this$0");
        if (i10 == 0) {
            ecoSmartSettingsFragment.I1().n4();
            ((u) ecoSmartSettingsFragment.N0()).f33558d.getActionLoading().setVisibility(0);
            ((u) ecoSmartSettingsFragment.N0()).f33558d.getEndIcon().setVisibility(8);
            return;
        }
        ecoSmartSettingsFragment.R1();
    }

    private final void R1() {
        if (isAdded()) {
            EcoGuideSheetFragment ecoGuideSheetFragment = new EcoGuideSheetFragment();
            FragmentManager childFragmentManager = getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            ecoGuideSheetFragment.show(childFragmentManager, EcoGuideSheetFragment.class.getName());
        }
    }

    private final void S1() {
        I1().j2().j(getViewLifecycleOwner(), new e0(new EcoSmartSettingsFragment$subscribeToViewModel$1(this)));
        SingleLiveEvent<Boolean> f22 = I1().f2();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        f22.j(viewLifecycleOwner, new f0(new EcoSmartSettingsFragment$subscribeToViewModel$2(this)));
        I1().l1().j(getViewLifecycleOwner(), new g0(new EcoSmartSettingsFragment$subscribeToViewModel$3(this)));
    }

    /* access modifiers changed from: private */
    public static final void T1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void V1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void W1() {
        ((u) N0()).f33566l.setVisibility(8);
        ((u) N0()).f33563i.setVisibility(0);
        ((u) N0()).f33559e.setVisibility(8);
        ((u) N0()).f33564j.setContentText(I1().Q0(I1().P1().getType()));
        ((u) N0()).f33560f.setContentText(I1().n1(I1().P1().getScheduleMode()));
        ((u) N0()).f33564j.setOnClickListener(new h0(this));
        ((u) N0()).f33560f.setOnClickListener(new i0(this));
    }

    /* access modifiers changed from: private */
    public static final void X1(EcoSmartSettingsFragment ecoSmartSettingsFragment, View view) {
        if (f30710r == null) {
            f30710r = new sb.c();
        }
        if (!f30710r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoSmartSettingsFragment", "updateAllPowerModeView$lambda$7", new Object[]{view}))) {
            f0.p(ecoSmartSettingsFragment, "this$0");
            f.a(ecoSmartSettingsFragment).V(c.e.ecoModeSmartSettings_to_ecoModePowerModeSelect);
        }
    }

    /* access modifiers changed from: private */
    public static final void Y1(EcoSmartSettingsFragment ecoSmartSettingsFragment, View view) {
        if (f30710r == null) {
            f30710r = new sb.c();
        }
        if (!f30710r.b(d.b("com/tplink/apps/feature/ecomode/advanced/view/smart/EcoSmartSettingsFragment", "updateAllPowerModeView$lambda$8", new Object[]{view}))) {
            f0.p(ecoSmartSettingsFragment, "this$0");
            f.a(ecoSmartSettingsFragment).V(c.e.ecoModeSmartSettings_to_ecoModeEffectiveSchedule);
        }
    }

    private final void Z1() {
        ((u) N0()).f33566l.setVisibility(0);
        ((u) N0()).f33559e.setVisibility(8);
        ((u) N0()).f33563i.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final void a2() {
        boolean z10 = true;
        if (I1().k1().isEcoModeListSingle()) {
            ((u) N0()).f33558d.setVisibility(0);
            ((u) N0()).f33556b.setVisibility(8);
            ((u) N0()).f33562h.setVisibility(8);
            ((u) N0()).f33558d.setContentText(3 == this.f30713q ? c.k.common_smart : c.h.mp_ad_common_manually);
            if (3 == this.f30713q) {
                Z1();
            } else {
                W1();
            }
            String z12 = I1().z1();
            if (z12 != null) {
                I1().x2(z12);
            }
        } else {
            int i10 = this.f30713q;
            if (3 == i10) {
                ((u) N0()).f33556b.setActionChecked(true);
                ((u) N0()).f33561g.setTitleText(c.h.mp_ad_eco_set_manually);
                Z1();
            } else if (1 == i10 || 2 == i10) {
                ((u) N0()).f33556b.setActionChecked(false);
                W1();
                TPSingleLineItemView tPSingleLineItemView = ((u) N0()).f33561g;
                int i11 = c.h.mp_ad_eco_mode_individual_set;
                Context requireContext = requireContext();
                f0.o(requireContext, "requireContext()");
                tPSingleLineItemView.setTitleText(getString(i11, e7.c.b(requireContext)));
            } else {
                ((u) N0()).f33556b.setActionChecked(false);
                ((u) N0()).f33566l.setVisibility(8);
                ((u) N0()).f33563i.setVisibility(8);
                ((u) N0()).f33559e.setVisibility(0);
                ((u) N0()).f33561g.setTitleText(c.h.mp_ad_eco_mode_manually_for_all_v2);
                List<EcoModeDeviceItem> ecoModeList = I1().k1().getEcoModeList();
                if (ecoModeList != null && (ecoModeList.isEmpty() ^ true)) {
                    DevicePowerModeConfigureAdapter devicePowerModeConfigureAdapter = this.f30712p;
                    List<EcoModeDeviceItem> ecoModeList2 = I1().k1().getEcoModeList();
                    f0.m(ecoModeList2);
                    devicePowerModeConfigureAdapter.m(ecoModeList2, requireContext());
                }
            }
        }
        if (((u) N0()).f33561g.getActionLoading().getVisibility() != 0) {
            z10 = false;
        }
        if (z10) {
            ((u) N0()).f33561g.getActionLoading().setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: H1 */
    public u q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        u c10 = u.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        j1(((u) N0()).f33568n.f22378b);
        K1();
        S1();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == b.h.home) {
            m();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
