package com.tplink.tpm5.component.more.scaffold.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.configbackup.view.ConfigBackupActivity;
import com.tplink.tpm5.component.more.scaffold.adapter.d;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import com.tplink.tpm5.component.more.scaffold.viewmodel.n0;
import gk.m6;
import java.util.List;
import sb.c;
import x2.b;

public class SystemScaffoldActivity extends BaseActivity {
    private m6 Q;
    private d S;
    private n0 W;
    private c X;

    private void r2(MoreFunctionComponent moreFunctionComponent) {
        if (!this.W.J() || !MoreFunctionComponent.FIRMWARE.equals(moreFunctionComponent)) {
            K1(moreFunctionComponent.getComponentTarget());
            if (moreFunctionComponent.getTrackerLabel() != null) {
                sk.c.k().v(a.b.f59289j, "ActionEntry", moreFunctionComponent.getTrackerLabel());
                return;
            }
            return;
        }
        y2();
    }

    private void s2() {
        l2(R.string.common_system);
        d dVar = new d();
        this.S = dVar;
        dVar.g(new k0(this));
        this.Q.f83655f.setAdapter(this.S);
        this.Q.f83651b.setOnClickListener(new l0(this));
        this.Q.f83656g.setVisibility(this.W.C() ? 0 : 8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        MoreFunctionComponent moreFunctionComponent;
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/SystemScaffoldActivity", "lambda$initView$1", new Object[]{view})) && (moreFunctionComponent = (MoreFunctionComponent) view.getTag()) != null) {
            r2(moreFunctionComponent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(sb.d.b("com/tplink/tpm5/component/more/scaffold/view/SystemScaffoldActivity", "lambda$initView$2", new Object[]{view}))) {
            p.t().w0(this.W.D());
            K1(ConfigBackupActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(DialogInterface dialogInterface, int i10) {
        Q1("tplink://modular.platform/feature/more/ecomode/general");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(List list) {
        this.S.h(list);
    }

    private void x2(boolean z10, String str) {
        String name = DeviceInfoFragment.class.getName();
        DeviceInfoFragment L1 = DeviceInfoFragment.L1(str, Boolean.valueOf(z10));
        f0 u10 = B0().u();
        DeviceInfoFragment deviceInfoFragment = (DeviceInfoFragment) B0().s0(name);
        if (deviceInfoFragment == null || !deviceInfoFragment.isAdded()) {
            u10.g(R.id.one_device_fv, L1, name);
        } else {
            u10.T(deviceInfoFragment);
        }
        u10.r();
    }

    private void y2() {
        new b(this).m(R.string.wifi_schedule_deco_update_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.wifi_schedule_go_to_set, new m0(this)).O();
    }

    private void z2() {
        List<GenericDevice> o10 = this.W.o();
        if (o10 == null || o10.isEmpty()) {
            this.Q.f83657h.setVisibility(8);
            return;
        }
        boolean z10 = false;
        this.Q.f83657h.setVisibility(0);
        String deviceId = o10.get(0).getDeviceId();
        if (o10.size() > 1) {
            z10 = true;
        }
        x2(z10, deviceId);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.W = (n0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(n0.class);
        s2();
        this.W.w().j(this, new j0(this));
        if (this.W.E()) {
            this.W.p();
        }
        z2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        m6 c10 = m6.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
