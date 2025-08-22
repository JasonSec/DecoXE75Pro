package com.tplink.tpm5.component.more.cpe.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.google.android.material.tabs.TabLayout;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.viewmodel.p0;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import gk.l7;

public class WanIpActivity extends BaseActivity {
    private l7 Q;
    private p0 S;
    /* access modifiers changed from: private */
    public int W = 0;

    class a implements TabLayout.d {
        a() {
        }

        public void C(TabLayout.g gVar) {
        }

        public void N(TabLayout.g gVar) {
        }

        public void q(TabLayout.g gVar) {
            int unused = WanIpActivity.this.W = gVar.k();
            WanIpActivity.this.v2(gVar.k());
        }
    }

    private void r2() {
        this.Q.f83422b.h(new a());
        u2();
    }

    private void s2() {
        l2(R.string.common_wan_ip);
        this.Q.f83424d.f84226g.setVisibility(8);
        r2();
    }

    private void t2(TabLayout tabLayout, String str, boolean z10) {
        TabLayout.g I = tabLayout.I();
        I.u(R.layout.layout_smart_light_tab);
        if (I.g() != null) {
            ((TextView) I.g().findViewById(R.id.light_setting_tap_tv)).setText(str);
        }
        tabLayout.l(I, z10);
    }

    private void u2() {
        boolean z10 = false;
        t2(this.Q.f83422b, getString(R.string.advanced_ipv4), this.W == 0);
        TabLayout tabLayout = this.Q.f83422b;
        String string = getString(R.string.advanced_ipv6);
        if (this.W == 1) {
            z10 = true;
        }
        t2(tabLayout, string, z10);
    }

    /* access modifiers changed from: private */
    public void v2(int i10) {
        if (i10 == 0) {
            this.Q.f83423c.getRoot().setVisibility(0);
            this.Q.f83424d.getRoot().setVisibility(8);
            return;
        }
        this.Q.f83423c.getRoot().setVisibility(8);
        this.Q.f83424d.getRoot().setVisibility(0);
    }

    /* access modifiers changed from: private */
    public void w2(CpeInternetInfoBean cpeInternetInfoBean) {
        if (cpeInternetInfoBean != null && cpeInternetInfoBean.getWanConfig() != null) {
            String str = "";
            if (cpeInternetInfoBean.getWanConfig().getIpv4Info() != null) {
                IPInfoBean ipv4Info = cpeInternetInfoBean.getWanConfig().getIpv4Info();
                this.Q.f83423c.f84224e.setContentText(ipv4Info.getIp() == null ? str : ipv4Info.getIp());
                this.Q.f83423c.f84226g.setContentText(ipv4Info.getMask() == null ? str : ipv4Info.getMask());
                this.Q.f83423c.f84223d.setContentText(ipv4Info.getGateway() == null ? str : ipv4Info.getGateway());
                this.Q.f83423c.f84221b.setContentText(ipv4Info.getPrimaryDNS() == null ? str : ipv4Info.getPrimaryDNS());
                this.Q.f83423c.f84222c.setContentText(ipv4Info.getSecondaryDNS() == null ? str : ipv4Info.getSecondaryDNS());
            }
            if (cpeInternetInfoBean.getWanConfig().getIpv6Info() != null) {
                IPInfoBean ipv6Info = cpeInternetInfoBean.getWanConfig().getIpv6Info();
                this.Q.f83424d.f84224e.setContentText(ipv6Info.getIp() == null ? str : ipv6Info.getIp());
                this.Q.f83424d.f84223d.setContentText(ipv6Info.getGateway() == null ? str : ipv6Info.getGateway());
                this.Q.f83424d.f84221b.setContentText(ipv6Info.getPrimaryDNS() == null ? str : ipv6Info.getPrimaryDNS());
                TPTwoLineItemView tPTwoLineItemView = this.Q.f83424d.f84222c;
                if (ipv6Info.getSecondaryDNS() != null) {
                    str = ipv6Info.getSecondaryDNS();
                }
                tPTwoLineItemView.setContentText(str);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        p0 p0Var = (p0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q2());
        this.S = p0Var;
        p0Var.t().j(this, new w2(this));
    }

    /* access modifiers changed from: protected */
    public Class<? extends p0> q2() {
        return p0.class;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        l7 c10 = l7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        s2();
    }
}
