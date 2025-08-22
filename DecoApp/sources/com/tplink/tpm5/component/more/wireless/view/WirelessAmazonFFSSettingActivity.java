package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessBandBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.a3;
import gk.r7;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class WirelessAmazonFFSSettingActivity extends BaseActivity {
    private r7 Q;
    private a3 S;
    private c W;

    private void q2() {
        l2(R.string.wireless_setting_ffs_title);
        if (this.S.f1()) {
            this.Q.f84953c.getRoot().setVisibility(0);
        }
        this.Q.f84952b.setActionCheckedChangeListener(new i6(this));
        this.Q.f84952b.getDescription().setOnClickListener(new j6(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.f1()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f84952b.setActionChecked(!z10);
            return;
        }
        this.S.N0(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        if (this.W == null) {
            this.W = new c();
        }
        if (!this.W.b(d.b("com/tplink/tpm5/component/more/wireless/view/WirelessAmazonFFSSettingActivity", "lambda$initView$2", new Object[]{view}))) {
            Intent intent = new Intent(this, CommonWebActivity.class);
            intent.putExtra("url", "https://www.amazon.com/gp/help/customer/display.html/?nodeId=GMPKVYDBR223TRPY");
            intent.putExtra("toolbar_title", getString(R.string.wireless_setting_ffs_tip));
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(WirelessInfoBean wirelessInfoBean) {
        WirelessBandBean bandOn2G4 = wirelessInfoBean != null ? wirelessInfoBean.getBandOn2G4() : null;
        this.Q.f84952b.setActionChecked((bandOn2G4 == null || bandOn2G4.getAmazonFFS() == null || !bandOn2G4.getAmazonFFS().isEnable()) ? false : true);
    }

    private void u2() {
        this.S.D().j(this, new k6(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (a3) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(a3.class);
        u2();
        q2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        r7 c10 = r7.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
