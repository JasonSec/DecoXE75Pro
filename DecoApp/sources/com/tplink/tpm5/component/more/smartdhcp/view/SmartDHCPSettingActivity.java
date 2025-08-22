package com.tplink.tpm5.component.more.smartdhcp.view;

import android.os.Bundle;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import gk.d6;
import hi.b;
import org.jetbrains.annotations.Nullable;

public class SmartDHCPSettingActivity extends BaseActivity<d6> {
    private d6 Q;
    private b S;

    private void q2() {
        l2(R.string.advanced_smart_dhcp_title);
        this.Q.f81248c.setActionCheckedChangeListener(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.S.d(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(Boolean bool) {
        this.Q.f81248c.setActionChecked(bool != null && bool.booleanValue());
    }

    private void t2() {
        this.S.f().j(this, new a(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (b) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(b.class);
        q2();
        t2();
        this.S.e();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: p2 */
    public d6 t1(@androidx.annotation.Nullable Bundle bundle) {
        d6 c10 = d6.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
