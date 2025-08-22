package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.selectdevice;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.adapter.o0;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.switchguide.tip.DiffModeTipFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.c0;
import com.tplink.tpm5.util.spannable.d;
import gk.fb;
import java.util.List;
import sb.c;

public class MeshFastSwitchSelectDeviceFragment extends MeshOnboardingBaseFragment<fb, c0> {

    /* renamed from: t  reason: collision with root package name */
    private static final int f78151t = 16;

    /* renamed from: r  reason: collision with root package name */
    private DiscoveredDeviceAliasBean f78152r;

    /* renamed from: s  reason: collision with root package name */
    private c f78153s;

    private CharSequence K1() {
        return d.H().z(requireContext(), getString(R.string.fast_switch_replace_main_deco_note), R.drawable.mp_ad_svg_help_highlight_clickable, false, 16, 16, (d.s) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O1() {
        return g.s((String) ((fb) this.f21616j).f81863e.getText(), (String) ((fb) this.f21616j).f81862d.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(o0 o0Var, View view) {
        if (this.f78153s == null) {
            this.f78153s = new c();
        }
        int i10 = 0;
        if (!this.f78153s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/selectdevice/MeshFastSwitchSelectDeviceFragment", "lambda$initDevicesView$3", new Object[]{view}))) {
            this.f78152r = (DiscoveredDeviceAliasBean) view.getTag();
            TextView textView = ((fb) this.f21616j).f81869k;
            if (M1()) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            o0Var.h(this.f78152r);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f78153s == null) {
            this.f78153s = new c();
        }
        if (!this.f78153s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/selectdevice/MeshFastSwitchSelectDeviceFragment", "lambda$initView$0", new Object[]{view}))) {
            new DiffModeTipFragment().show(getChildFragmentManager(), DiffModeTipFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(View view) {
        if (this.f78153s == null) {
            this.f78153s = new c();
        }
        if (!this.f78153s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/selectdevice/MeshFastSwitchSelectDeviceFragment", "lambda$initView$1", new Object[]{view}))) {
            V1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(DialogInterface dialogInterface, int i10) {
        N1();
        dialogInterface.dismiss();
    }

    @NonNull
    public static MeshFastSwitchSelectDeviceFragment U1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchSelectDeviceFragment meshFastSwitchSelectDeviceFragment = new MeshFastSwitchSelectDeviceFragment();
        meshFastSwitchSelectDeviceFragment.setArguments(bundle);
        return meshFastSwitchSelectDeviceFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: I1 */
    public fb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return fb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String J1() {
        return this.f78152r.getDeviceModel();
    }

    /* access modifiers changed from: protected */
    public void L1() {
        this.f78152r = ((c0) this.f77872l).x().get(0);
        if (((c0) this.f77872l).x().size() == 1) {
            ((fb) this.f21616j).f81870l.setText(getString(R.string.quicksetup_no_support_m3m4_title, OnboardingDeviceModel.getDisplayDeviceModel(J1())));
            ((fb) this.f21616j).f81860b.setText(getString(R.string.fast_switch_find_deco_content, OnboardingDeviceModel.getDisplayDeviceModel(J1())));
            ((fb) this.f21616j).f81864f.setVisibility(8);
            ((fb) this.f21616j).f81861c.setImageResource(OnboardingDeviceModel.fromModelOrDefault(J1()).getCategoryImageResource(this.f78152r.getDeviceColor()));
            ((fb) this.f21616j).f81863e.setText(J1());
            ((fb) this.f21616j).f81862d.setText(getString(R.string.message_new_device_content_mac, this.f78152r.getMac()));
            g.g(((fb) this.f21616j).f81868j).r(new e(this));
            return;
        }
        ((fb) this.f21616j).f81870l.setText(R.string.fast_switch_find_decos);
        ((fb) this.f21616j).f81860b.setText(R.string.fast_switch_find_decos_content);
        ((fb) this.f21616j).f81861c.setVisibility(8);
        ((fb) this.f21616j).f81863e.setVisibility(8);
        ((fb) this.f21616j).f81862d.setVisibility(8);
        o0 o0Var = new o0(((c0) this.f77872l).x(), this.f78152r);
        o0Var.g(new f(this, o0Var));
        o0Var.setHasStableIds(true);
        ((fb) this.f21616j).f81864f.setAdapter(o0Var);
        ((fb) this.f21616j).f81864f.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((fb) this.f21616j).f81866h.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public boolean M1() {
        EnumOperationMode appOnboardingMode = this.f77876p.b().getAppOnboardingMode();
        if (appOnboardingMode == EnumOperationMode.MODE_ROUTER || appOnboardingMode == EnumOperationMode.MODE_AP) {
            return true;
        }
        List<EnumOperationMode> supportedOperationMode = OnboardingDeviceModel.fromModelOrDefault(J1()).getSupportedOperationMode();
        EnumOperationMode enumOperationMode = EnumOperationMode.MODE_DSL_MODEM;
        return appOnboardingMode == enumOperationMode ? supportedOperationMode != null && supportedOperationMode.contains(enumOperationMode) : supportedOperationMode != null && (supportedOperationMode.contains(EnumOperationMode.MODE_LTE) || supportedOperationMode.contains(EnumOperationMode.MODE_MOBILE_5G));
    }

    /* access modifiers changed from: protected */
    public void N1() {
        p.t().i1(this.f77876p.b().getDeviceModel().getModel(), this.f77875o.x0(), this.f77875o.y0(), J1(), (String) null, (String) null, this.f77875o.m0(), ((c0) this.f77872l).x().size(), false);
        this.f77876p.b().setNewFap(this.f78152r);
        this.f77876p.b().setStartProgressTime(System.currentTimeMillis());
        this.f77876p.b().setDeviceAliasList(((c0) this.f77872l).x());
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: protected */
    public void V1() {
        new x2.b(requireContext()).d(false).J(R.string.fast_switch_select_title).m(R.string.fast_switch_select_message_new).B(R.string.iot_lights_device_not_compatible_continue_text, new a(this)).r(R.string.common_cancel, new b()).O();
    }

    /* access modifiers changed from: protected */
    public Class<c0> r1() {
        return c0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((fb) this.f21616j).f81871m.f22378b);
        ((fb) this.f21616j).f81871m.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((fb) this.f21616j).f81871m.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        L1();
        ((fb) this.f21616j).f81869k.setText(K1());
        ((fb) this.f21616j).f81869k.setVisibility(M1() ? 8 : 0);
        ((fb) this.f21616j).f81869k.setOnClickListener(new c(this));
        ((fb) this.f21616j).f81867i.setOnClickListener(new d(this));
        T t10 = this.f21616j;
        g.x(((fb) t10).f81871m.f22378b, ((fb) t10).f81870l);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
