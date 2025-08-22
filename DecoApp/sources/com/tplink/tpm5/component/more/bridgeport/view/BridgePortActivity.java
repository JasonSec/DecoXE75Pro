package com.tplink.tpm5.component.more.bridgeport.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.bridgeport.repository.bo.BridgePortBean;
import gk.k0;
import hg.g;
import sb.c;
import sb.d;

public class BridgePortActivity extends BaseActivity<k0> {
    private k0 Q;
    private g S;
    private c W;

    private String r2(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11 + 1;
            sb2.append(getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(i12)}));
            if (i11 < i10 - 1) {
                sb2.append(", ");
            }
            i11 = i12;
        }
        return sb2.toString();
    }

    private void s2() {
        l2(R.string.bridge_port_title);
        if (this.S.m()) {
            this.Q.f83077g.getRoot().setVisibility(0);
            this.Q.f83077g.f81672b.setText(R.string.manager_permission_note_tip);
        }
        this.Q.f83075e.setOnClickListener(new a(this));
        v2(3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/bridgeport/view/BridgePortActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.m()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                BridgePortSwitchFragment.K3(1).show(B0(), BridgePortSwitchFragment.class.getName());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String u2(int i10) {
        return getString(R.string.wan_port_ada_ports_vertical_position_tip, new Object[]{Integer.valueOf(i10), r2(i10)});
    }

    private void v2(int i10) {
        com.tplink.design.util.accessibility.g.g(this.Q.f83073c).r(new b(this, i10));
    }

    private void w2() {
        this.S.j().j(this, new c(this));
    }

    /* access modifiers changed from: private */
    public void x2(k<BridgePortBean> kVar) {
        if (kVar != null && kVar.c() != null) {
            if (kVar.c().getBridgePort() != null) {
                this.Q.f83076f.setContentText(getString(R.string.iptv_port_select_title, new Object[]{Integer.valueOf(kVar.c().getBridgePort().intValue() + 1)}));
                this.Q.f83079i.setVisibility(0);
                this.Q.f83079i.setText(getString(R.string.bridge_port_selected_port, new Object[]{Integer.valueOf(kVar.c().getBridgePort().intValue() + 1)}));
            } else {
                this.Q.f83076f.setContentText((String) null);
                this.Q.f83079i.setVisibility(8);
            }
            int size = kVar.c().getPortList() == null ? 2 : kVar.c().getPortList().size();
            this.Q.f83073c.setImageResource(size > 2 ? R.drawable.svg_port_vertical_three : R.drawable.svg_port_up_and_down);
            v2(size);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (g) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g.class);
        s2();
        w2();
        this.S.i();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: q2 */
    public k0 t1(@Nullable Bundle bundle) {
        k0 c10 = k0.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
