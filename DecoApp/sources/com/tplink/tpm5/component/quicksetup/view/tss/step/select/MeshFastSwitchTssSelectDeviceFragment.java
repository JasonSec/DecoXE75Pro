package com.tplink.tpm5.component.quicksetup.view.tss.step.select;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.adapter.r0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.selectdevice.MeshFastSwitchSelectDeviceFragment;
import gk.fb;
import java.util.List;
import sb.c;
import sb.d;

public class MeshFastSwitchTssSelectDeviceFragment extends MeshFastSwitchSelectDeviceFragment {

    /* renamed from: u  reason: collision with root package name */
    private TssDeviceBean f78525u;

    /* renamed from: v  reason: collision with root package name */
    private c f78526v;

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        if (this.f78526v == null) {
            this.f78526v = new c();
        }
        int i10 = 0;
        if (!this.f78526v.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/select/MeshFastSwitchTssSelectDeviceFragment", "lambda$initDevicesView$0", new Object[]{view}))) {
            this.f78525u = (TssDeviceBean) view.getTag();
            TextView textView = ((fb) this.f21616j).f81869k;
            if (M1()) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            V1();
        }
    }

    @NonNull
    public static MeshFastSwitchTssSelectDeviceFragment Y1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchTssSelectDeviceFragment meshFastSwitchTssSelectDeviceFragment = new MeshFastSwitchTssSelectDeviceFragment();
        meshFastSwitchTssSelectDeviceFragment.setArguments(bundle);
        return meshFastSwitchTssSelectDeviceFragment;
    }

    /* access modifiers changed from: protected */
    public String J1() {
        return this.f78525u.getDeviceModel();
    }

    /* access modifiers changed from: protected */
    public void L1() {
        List<TssDeviceBean> tssDeviceList = this.f77876p.b().getTssDeviceList();
        int i10 = 0;
        this.f78525u = tssDeviceList.get(0);
        if (tssDeviceList.size() == 1) {
            N1();
            return;
        }
        ((fb) this.f21616j).f81870l.setText(R.string.fast_switch_find_decos);
        ((fb) this.f21616j).f81860b.setText(R.string.fast_switch_find_decos_content);
        ((fb) this.f21616j).f81861c.setVisibility(8);
        ((fb) this.f21616j).f81863e.setVisibility(8);
        ((fb) this.f21616j).f81862d.setVisibility(8);
        r0 r0Var = new r0(tssDeviceList);
        r0Var.i(new a(this));
        ((fb) this.f21616j).f81864f.setAdapter(r0Var);
        TextView textView = ((fb) this.f21616j).f81869k;
        if (M1()) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        ((fb) this.f21616j).f81866h.setVisibility(8);
        ((fb) this.f21616j).f81867i.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void N1() {
        this.f77876p.b().setStartProgressTime(System.currentTimeMillis());
        this.f77876p.b().setTssApDevice(this.f78525u);
        p.t().i1(this.f77876p.b().getDeviceModel().getModel(), this.f77875o.x0(), this.f77875o.y0(), this.f78525u.getDeviceModel(), this.f78525u.getDeviceHwVer(), (String) null, this.f77875o.m0(), this.f77876p.b().getTssDeviceList().size(), this.f77875o.G1());
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
    }
}
