package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.internetdetect;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.cpe.view.InternetSettingActivity;
import com.tplink.tpm5.component.more.datasetting.view.DataSettingActivity;
import com.tplink.tpm5.component.more.dslwan.view.DSLWanActivity;
import com.tplink.tpm5.component.more.wan.view.InternetConnectionActivity;
import com.tplink.tpm5.component.more.wan.view.InternetConnectionSettingActivity;
import com.tplink.tpm5.component.network.device.adapter.a0;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusBean;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage;
import com.tplink.tpm5.component.network.device.view.ContactUsTipsFragment;
import com.tplink.tpm5.component.network.device.view.DeviceSetGatewayActivity;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.b0;
import gk.db;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;

public class MeshFastSwitchInternetErrorFragment extends MeshOnboardingBaseFragment<db, b0> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f78134t = "EXTRA_CONNECTED";

    /* renamed from: r  reason: collision with root package name */
    private boolean f78135r;

    /* renamed from: s  reason: collision with root package name */
    private c f78136s;

    private void G1() {
        if (((b0) this.f77872l).C()) {
            O0(InternetSettingActivity.class);
        }
    }

    private void H1() {
        if (((b0) this.f77872l).D()) {
            O0(DataSettingActivity.class);
        }
    }

    private void I1() {
        if (((b0) this.f77872l).F()) {
            O0(DSLWanActivity.class);
        }
    }

    private void J1() {
        if (!((b0) this.f77872l).G()) {
            O0(((b0) this.f77872l).H() ? InternetConnectionActivity.class : InternetConnectionSettingActivity.class);
        }
    }

    private void K1() {
        if (((b0) this.f77872l).E()) {
            I1();
        } else {
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        DeviceStatusMessage deviceStatusMessage;
        if (this.f78136s == null) {
            this.f78136s = new c();
        }
        if (!this.f78136s.b(d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/internetdetect/MeshFastSwitchInternetErrorFragment", "lambda$initView$0", new Object[]{view})) && (deviceStatusMessage = (DeviceStatusMessage) view.getTag()) != null) {
            switch (deviceStatusMessage.getClickEvent()) {
                case 1:
                    s1();
                    return;
                case 2:
                case 3:
                case 4:
                case 7:
                case 8:
                case 9:
                    K1();
                    return;
                case 5:
                    startActivity(new Intent(getContext(), DeviceSetGatewayActivity.class));
                    return;
                case 10:
                    I1();
                    return;
                case 11:
                    G1();
                    return;
                case 12:
                    H1();
                    return;
                case 13:
                    P1();
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f78136s == null) {
            this.f78136s = new c();
        }
        if (!this.f78136s.b(d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/internetdetect/MeshFastSwitchInternetErrorFragment", "lambda$initView$1", new Object[]{view}))) {
            h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f78136s == null) {
            this.f78136s = new c();
        }
        if (!this.f78136s.b(d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/internetdetect/MeshFastSwitchInternetErrorFragment", "lambda$initView$2", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    @NonNull
    public static MeshFastSwitchInternetErrorFragment O1(boolean z10, b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f78134t, z10);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchInternetErrorFragment meshFastSwitchInternetErrorFragment = new MeshFastSwitchInternetErrorFragment();
        meshFastSwitchInternetErrorFragment.setArguments(bundle);
        return meshFastSwitchInternetErrorFragment;
    }

    private void P1() {
        if (((b0) this.f77872l).t() == null || !((b0) this.f77872l).t().isMasterDevice()) {
            s1();
        } else {
            new ContactUsTipsFragment().show(getChildFragmentManager(), ContactUsTipsFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public db q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return db.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return this.f77875o.G1() ? a.d.V0 : a.d.U0;
    }

    /* access modifiers changed from: protected */
    public Class<b0> r1() {
        return b0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            this.f78135r = getArguments().getBoolean(f78134t, false);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((db) this.f21616j).f81283g.f22378b);
        ((db) this.f21616j).f81283g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((db) this.f21616j).f81283g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        DeviceStatusBean z10 = this.f78135r ? ((b0) this.f77872l).z() : ((b0) this.f77872l).w();
        if (z10 != null) {
            ((db) this.f21616j).f81282f.setText(z10.getStatusTitle());
            if (z10.getStatusCommentList() != null && !z10.getStatusCommentList().isEmpty()) {
                List<Integer> statusCommentList = z10.getStatusCommentList();
                ((db) this.f21616j).f81280d.setText(getString(R.string.common_wrap_placeholder, getString(statusCommentList.get(0).intValue()), getString(statusCommentList.get(1).intValue())));
            } else if (z10.getStatusComment() != -1) {
                ((db) this.f21616j).f81280d.setText(z10.getStatusComment());
            } else {
                ((db) this.f21616j).f81280d.setText((CharSequence) null);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (!(z10 == null || z10.getStatusMessages() == null)) {
            arrayList.addAll(z10.getStatusMessages());
        }
        a0 a0Var = new a0(requireContext(), arrayList, false);
        a0Var.l(new e(this));
        ((db) this.f21616j).f81281e.setAdapter(a0Var);
        ((db) this.f21616j).f81278b.setOnClickListener(new f(this));
        ((db) this.f21616j).f81279c.setOnClickListener(new g(this));
        g.g(((db) this.f21616j).f81282f).t();
        T t10 = this.f21616j;
        g.x(((db) t10).f81283g.f22378b, ((db) t10).f81282f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
