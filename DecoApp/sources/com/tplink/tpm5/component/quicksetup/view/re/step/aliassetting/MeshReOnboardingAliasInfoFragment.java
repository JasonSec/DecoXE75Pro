package com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPPopupMenu;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.LocationAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.QsReAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ReDeviceLocationAnalysisBean;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.adapter.h0;
import com.tplink.tpm5.component.quicksetup.adapter.v;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting.MeshCustomLocationFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.k;
import gk.hp;
import gk.kb;
import gk.mc;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import vj.a;

public class MeshReOnboardingAliasInfoFragment extends MeshOnboardingBaseFragment<kb, k> {

    /* renamed from: y  reason: collision with root package name */
    private static c f78207y;

    /* renamed from: r  reason: collision with root package name */
    private QsNickNameBean f78208r;

    /* renamed from: s  reason: collision with root package name */
    private h0 f78209s;

    /* renamed from: t  reason: collision with root package name */
    private v f78210t;

    /* renamed from: u  reason: collision with root package name */
    private List<DeviceTssBean> f78211u;

    /* renamed from: v  reason: collision with root package name */
    private int f78212v;

    /* renamed from: w  reason: collision with root package name */
    private mc f78213w;

    /* renamed from: x  reason: collision with root package name */
    private c f78214x;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean;
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initLocationView$3", new Object[]{view})) && (discoveredDeviceAliasBean = (DiscoveredDeviceAliasBean) view.getTag()) != null) {
            X2(discoveredDeviceAliasBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean B2(View view) {
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean = (DiscoveredDeviceAliasBean) view.getTag();
        if (discoveredDeviceAliasBean == null) {
            return true;
        }
        if (g.q(view.getContext())) {
            g2(discoveredDeviceAliasBean);
            return true;
        }
        Z2(view, discoveredDeviceAliasBean);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initView$0", new Object[]{view}))) {
            c3(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(String str) {
        this.f78208r.setNickname("custom");
        this.f78208r.setCustomNickname(str);
        ((kb) this.f21616j).f83189l.setEnabled(true);
        ((kb) this.f21616j).f83189l.setAlpha(1.0f);
        this.f78209s.p(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void E2(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f78207y == null) {
            f78207y = new c();
        }
        if (!f78207y.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$showIdentifyDeviceFragment$26", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void F2(TPModalBottomSheet tPModalBottomSheet, View view) {
        hp a10 = hp.a(view);
        a10.f82495b.setOnClickListener(new p(tPModalBottomSheet));
        tPModalBottomSheet.C0(a10.f82498e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(DialogInterface dialogInterface, int i10) {
        f2();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, QsNickNameBean qsNickNameBean) {
        ((k) this.f77872l).p0(qsNickNameBean, discoveredDeviceAliasBean);
        ((kb) this.f21616j).f83187j.setEnabled(true);
        this.f78210t.p();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, DialogInterface dialogInterface, int i10) {
        ((k) this.f77872l).s0(discoveredDeviceAliasBean);
        this.f78210t.notifyDataSetChanged();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean L2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean, MenuItem menuItem) {
        g2(discoveredDeviceAliasBean);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(DialogInterface dialogInterface, int i10) {
        O0(FirmwareActivity.class);
        if (getActivity() != null) {
            getActivity().finish();
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(DialogInterface dialogInterface, int i10) {
        O0(FirmwareActivity.class);
        if (getActivity() != null) {
            getActivity().finish();
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(DialogInterface dialogInterface, int i10) {
        ((k) this.f77872l).u0();
        f2();
        dialogInterface.dismiss();
    }

    @NonNull
    public static MeshReOnboardingAliasInfoFragment R2(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReOnboardingAliasInfoFragment meshReOnboardingAliasInfoFragment = new MeshReOnboardingAliasInfoFragment();
        meshReOnboardingAliasInfoFragment.setArguments(bundle);
        return meshReOnboardingAliasInfoFragment;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r2.f78213w;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean S2() {
        /*
            r2 = this;
            boolean r0 = r2.T2()
            if (r0 == 0) goto L_0x0018
            gk.mc r0 = r2.f78213w
            if (r0 == 0) goto L_0x0016
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.getRoot()
            int r0 = r0.getVisibility()
            r1 = 8
            if (r0 != r1) goto L_0x0018
        L_0x0016:
            r0 = 1
            goto L_0x0019
        L_0x0018:
            r0 = 0
        L_0x0019:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasInfoFragment.S2():boolean");
    }

    private boolean T2() {
        return !this.f77876p.b().isTssSetup() && this.f78212v == 1;
    }

    private void U2(@NonNull com.tplink.tpm5.component.quicksetup.bean.d dVar) {
        MeshCustomLocationFragment B3 = MeshCustomLocationFragment.B3(dVar.b());
        B3.C3(new w(this));
        B3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }

    private void V2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.mp_svg_nav_info).z(false).m(R.drawable.mp_svg_cross_circle).j(R.string.talkback_close).f(R.layout.sheet_identify_each_deco).g(new s()).L(getChildFragmentManager(), "showIdentifyDeviceFragment");
    }

    private void W2() {
        new x2.b(requireContext()).J(R.string.quick_setup_continue_apply_setting_title).m(R.string.quick_setup_continue_apply_setting_message).B(R.string.quick_setup_continue_anyway, new d0(this)).r(R.string.common_cancel, new d()).O();
    }

    private void X2(@NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        MeshReOnboardingAliasSelectFragment E3 = MeshReOnboardingAliasSelectFragment.E3(discoveredDeviceAliasBean.getNickname(), ((k) this.f77872l).d0(discoveredDeviceAliasBean), ((k) this.f77872l).c0());
        E3.G3(new e(this, discoveredDeviceAliasBean));
        E3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }

    private void Y2(@NonNull DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        String str;
        if (discoveredDeviceAliasBean.getNickname() == null || discoveredDeviceAliasBean.getNickname().getNickname() == null) {
            str = com.tplink.tpm5.component.quicksetup.view.common.d.c(discoveredDeviceAliasBean.getMac());
        } else {
            QsNickNameBean nickname = discoveredDeviceAliasBean.getNickname();
            str = "custom".equals(discoveredDeviceAliasBean.getNickname().getNickname()) ? nickname.getCustomNickname() : a.a(getContext(), nickname.getNickname());
        }
        new x2.b(requireContext(), 2132017853).K(getString(R.string.quick_setup_remove_device_title, str)).n(getString(R.string.quick_setup_remove_device_message, str)).B(R.string.common_remove, new q(this, discoveredDeviceAliasBean)).r(R.string.common_cancel, new r()).O();
    }

    private void Z2(View view, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        new TPPopupMenu(requireContext(), view, R.menu.mp_menu_remove).i(d0.f9815c).l(new c(this, discoveredDeviceAliasBean)).o();
    }

    private void a3() {
        new x2.b(requireContext()).J(R.string.quick_setup_remove_last_device_tip).B(R.string.common_ok, new n()).O();
    }

    private void b3(boolean z10) {
        sk.c.k().v(a.b.f59313s0, "ActionUpdateFirmware", new QsReAnalysisBean(((k) this.f77872l).H(), ((k) this.f77872l).D(), ((k) this.f77872l).E()).toString());
        x2.b h02 = new x2.b(requireContext()).m(R.string.quick_setup_find_support_avs_fw);
        if (z10) {
            h02.B(R.string.quick_setup_update_main_deco, new g(this)).r(R.string.common_cancel, new h());
        } else {
            h02.B(R.string.common_update_now, new i(this)).s(getString(R.string.quick_setup_continue_without_special_deco, OnboardingDeviceModel.X20_VOICE.getModelDisplay()), new j(this));
        }
        h02.O();
    }

    private void c3(boolean z10) {
        TPTextView tPTextView;
        if (z10) {
            ((kb) this.f21616j).f83192o.setVisibility(0);
            ((kb) this.f21616j).f83194q.getRoot().setVisibility(8);
            ((kb) this.f21616j).f83179b.setVisibility(8);
            ((kb) this.f21616j).f83187j.setVisibility(8);
            ((kb) this.f21616j).f83188k.setVisibility(8);
            ((kb) this.f21616j).f83189l.setVisibility(8);
            tPTextView = this.f78213w.f83692f;
        } else {
            ((kb) this.f21616j).f83192o.setVisibility(8);
            ((kb) this.f21616j).f83194q.getRoot().setVisibility(0);
            ((kb) this.f21616j).f83179b.setVisibility(0);
            if (!((k) this.f77872l).e0() || this.f78212v <= 1) {
                ((kb) this.f21616j).f83187j.setVisibility(8);
            } else {
                ((kb) this.f21616j).f83187j.setVisibility(0);
            }
            if (this.f77876p.b().isTssSetup() || T2()) {
                ((kb) this.f21616j).f83188k.setVisibility(8);
            } else {
                ((kb) this.f21616j).f83188k.setVisibility(0);
            }
            if (!((k) this.f77872l).e0() || this.f78212v <= 1) {
                ((kb) this.f21616j).f83189l.setVisibility(0);
            } else {
                ((kb) this.f21616j).f83189l.setVisibility(8);
            }
            tPTextView = ((kb) this.f21616j).f83191n;
        }
        g.b(tPTextView);
    }

    private void d3(@NonNull List<DiscoveredDeviceAliasBean> list) {
        LocationAnalysisBean locationAnalysisBean = new LocationAnalysisBean(((k) this.f77872l).H(), ((k) this.f77872l).E(), ((k) this.f77872l).D());
        ArrayList arrayList = new ArrayList();
        for (DiscoveredDeviceAliasBean next : list) {
            arrayList.add(new LocationAnalysisBean(next.getDeviceModel(), new LocationAnalysisBean.NicknameBean(next.getNickname().getNickname(), next.getNickname().getCustomNickname())));
        }
        ArrayList arrayList2 = new ArrayList();
        for (DiscoveredDeviceAliasBean deviceModel : this.f77876p.b().getDeviceAliasList()) {
            arrayList2.add(deviceModel.getDeviceModel());
        }
        sk.c.k().v(a.b.f59268c, a.C0470a.f59154k3, rd.b.a().z(new ReDeviceLocationAnalysisBean(locationAnalysisBean, arrayList, arrayList2)));
    }

    private void e3() {
        ArrayList arrayList = new ArrayList();
        for (DiscoveredDeviceAliasBean deviceModel : this.f77876p.b().getDeviceAliasList()) {
            arrayList.add(deviceModel.getDeviceModel());
        }
        sk.c.k().v(a.b.f59313s0, a.C0470a.Y4, new QsReAnalysisBean((List<String>) arrayList).toString());
    }

    private void f2() {
        if (this.f77876p.b().isTssSetup()) {
            j2();
            if (this.f77877q != null) {
                this.f77876p.b().setDeviceTssResult(this.f78211u);
                this.f77877q.Z(this.f77876p);
                this.f77877q.l();
                return;
            }
            return;
        }
        h2();
        if (this.f77877q != null) {
            this.f77877q.g(MeshReOnboardingAliasSettingFragment.R1(this.f77876p), MeshReOnboardingAliasSettingFragment.class.getSimpleName());
            d3(((k) this.f77872l).K());
        }
    }

    private void g2(DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        if (this.f78210t.getItemCount() == 1) {
            a3();
        } else {
            Y2(discoveredDeviceAliasBean);
        }
        sk.c.k().u(a.b.f59313s0, a.C0470a.C2);
    }

    private void h2() {
        if (!((k) this.f77872l).e0()) {
            ((k) this.f77872l).A0(this.f78208r);
        } else if (this.f78212v > 1) {
            ((k) this.f77872l).O();
        } else {
            V v10 = this.f77872l;
            ((k) v10).P(this.f78208r, ((k) v10).K().get(0));
        }
    }

    private void i2() {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.t();
            e3();
        }
    }

    private void j2() {
        if (this.f78211u.size() == 1) {
            this.f78211u.get(0).setNickname(this.f78208r.getNickname());
            this.f78211u.get(0).setCustomNickname(this.f78208r.getCustomNickname());
            return;
        }
        ((k) this.f77872l).s(this.f78211u);
    }

    private void k2() {
        g.g(((kb) this.f21616j).f83184g).g();
    }

    private void l2() {
        ((kb) this.f21616j).f83187j.setOnClickListener(new t(this));
        ((kb) this.f21616j).f83189l.setOnClickListener(new u(this));
        ((kb) this.f21616j).f83189l.setEnabled(false);
        ((kb) this.f21616j).f83189l.setAlpha(0.4f);
        ((kb) this.f21616j).f83188k.setOnClickListener(new v(this));
    }

    private void m2() {
        if (!((k) this.f77872l).e0() || this.f78212v <= 1) {
            ((kb) this.f21616j).f83191n.setText(R.string.onboarding_optimize_setup_location_title);
            ((kb) this.f21616j).f83190m.setText(R.string.quicksetup_location_will_be_used);
            ((kb) this.f21616j).f83184g.setVisibility(8);
            ((kb) this.f21616j).f83185h.setVisibility(0);
            ((kb) this.f21616j).f83181d.setVisibility(8);
            ((kb) this.f21616j).f83193p.setVisibility(8);
            ((kb) this.f21616j).f83189l.setVisibility(0);
            ((kb) this.f21616j).f83187j.setVisibility(8);
        } else {
            ((kb) this.f21616j).f83191n.setText(R.string.quick_setup_specify_each_device_location);
            ((kb) this.f21616j).f83190m.setText(R.string.quick_setup_location_used_as_device_name);
            ((kb) this.f21616j).f83184g.setVisibility(0);
            ((kb) this.f21616j).f83185h.setVisibility(8);
            ((kb) this.f21616j).f83181d.setVisibility(0);
            ((kb) this.f21616j).f83189l.setVisibility(8);
            ((kb) this.f21616j).f83187j.setVisibility(0);
        }
        ((kb) this.f21616j).f83184g.setOnClickListener(new x(this));
        n2();
        if (this.f77876p.b().isTssSetup()) {
            c3(false);
        } else {
            c3(T2());
        }
    }

    private void n2() {
        ((kb) this.f21616j).f83192o.setOnInflateListener(new f(this));
    }

    private void o2() {
        h0 h0Var;
        if (!((k) this.f77872l).e0() || this.f78212v < 1) {
            h0Var = new h0(vj.a.b(requireContext(), false, true, ((k) this.f77872l).c0()));
        } else {
            Context requireContext = requireContext();
            V v10 = this.f77872l;
            h0Var = new h0(vj.a.b(requireContext, ((k) v10).d0(((k) v10).K().get(0)), true, ((k) this.f77872l).c0()));
        }
        this.f78209s = h0Var;
        this.f78209s.n(new k(this));
        this.f78209s.m(new l(this));
        this.f78209s.setHasStableIds(true);
        ((kb) this.f21616j).f83186i.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((kb) this.f21616j).f83186i.setAdapter(this.f78209s);
        v vVar = new v(requireContext(), ((k) this.f77872l).K());
        this.f78210t = vVar;
        vVar.n(new m(this));
        this.f78210t.o(new o(this));
        this.f78210t.setHasStableIds(true);
        ((kb) this.f21616j).f83182e.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((kb) this.f21616j).f83182e.setAdapter(this.f78210t);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(View view) {
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initButtonClickListener$11", new Object[]{view}))) {
            if (((k) this.f77872l).r()) {
                b3(((k) this.f77872l).X());
            } else if (((k) this.f77872l).R()) {
                W2();
            } else {
                f2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view) {
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initButtonClickListener$12", new Object[]{view}))) {
            f2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initButtonClickListener$13", new Object[]{view}))) {
            i2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initDifferentFlowView$5", new Object[]{view}))) {
            V2();
            sk.c.k().u(a.b.f59313s0, a.C0470a.Z4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(ViewStub viewStub, View view) {
        mc a10 = mc.a(view);
        this.f78213w = a10;
        a10.f83696j.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        this.f78213w.f83696j.f22378b.setNavigationOnClickListener(new y(this));
        DiscoveredDeviceAliasBean discoveredDeviceAliasBean = ((k) this.f77872l).K().get(0);
        OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel());
        String displayDeviceModel = OnboardingDeviceModel.getDisplayDeviceModel(discoveredDeviceAliasBean.getDeviceModel());
        this.f78213w.f83692f.setText(getString(R.string.quicksetup_no_support_m3m4_title, displayDeviceModel));
        this.f78213w.f83691e.setVisibility(8);
        this.f78213w.f83694h.setVisibility(0);
        this.f78213w.f83688b.setImageResource(fromModelOrDefault.getCategoryImageResource(discoveredDeviceAliasBean.getDeviceColor()));
        this.f78213w.f83690d.setText(displayDeviceModel);
        this.f78213w.f83689c.setText(discoveredDeviceAliasBean.getMac());
        this.f78213w.f83695i.setText(R.string.tss_add_this_device);
        this.f78213w.f83695i.setOnClickListener(new z(this, fromModelOrDefault));
        this.f78213w.f83697k.setText(R.string.quick_setup_device_search_again);
        this.f78213w.f83697k.setOnClickListener(new a0(this));
        g.g(this.f78213w.f83692f).t();
        g.g(this.f78213w.f83694h).r(new b0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initDiscoverResultView$6", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.s();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(OnboardingDeviceModel onboardingDeviceModel, View view) {
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initDiscoverResultView$7", new Object[]{view}))) {
            if (((k) this.f77872l).S(onboardingDeviceModel)) {
                b3(true);
            } else {
                c3(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initDiscoverResultView$8", new Object[]{view}))) {
            i2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String x2() {
        return g.s((String) this.f78213w.f83690d.getText(), (String) this.f78213w.f83689c.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initLocationView$1", new Object[]{view}))) {
            com.tplink.tpm5.component.quicksetup.bean.d dVar = (com.tplink.tpm5.component.quicksetup.bean.d) view.getTag();
            if (dVar.a() != R.string.location_custom) {
                this.f78208r.setNickname(dVar.b());
                this.f78208r.setCustomNickname((String) null);
            } else if (dVar.b() == null || dVar.b().isEmpty()) {
                U2(dVar);
                return;
            } else {
                this.f78208r.setNickname("custom");
                this.f78208r.setCustomNickname(dVar.b());
            }
            ((kb) this.f21616j).f83189l.setEnabled(true);
            ((kb) this.f21616j).f83189l.setAlpha(1.0f);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.f78214x == null) {
            this.f78214x = new c();
        }
        if (!this.f78214x.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAliasInfoFragment", "lambda$initLocationView$2", new Object[]{view}))) {
            U2((com.tplink.tpm5.component.quicksetup.bean.d) view.getTag());
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: e2 */
    public kb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return kb.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        if (!S2()) {
            return super.m();
        }
        c3(true);
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<k> r1() {
        return k.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        ((k) this.f77872l).U(this.f77875o.f0());
        ((k) this.f77872l).V(this.f77876p.b());
        if (this.f77876p.b().isTssSetup()) {
            List<DeviceTssBean> deviceTssResult = this.f77876p.b().getDeviceTssResult();
            this.f78211u = deviceTssResult;
            ((k) this.f77872l).t(deviceTssResult);
        } else {
            ((k) this.f77872l).B0(this.f77876p.b().getDeviceAliasList());
        }
        this.f78212v = ((k) this.f77872l).K().size();
        this.f78208r = new QsNickNameBean();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((kb) this.f21616j).f83194q.f22378b);
        if (T2()) {
            ((kb) this.f21616j).f83194q.f22378b.setNavigationOnClickListener(new c0(this));
        } else {
            ((kb) this.f21616j).f83194q.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
            ((kb) this.f21616j).f83194q.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        }
        o2();
        k2();
        m2();
        l2();
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
