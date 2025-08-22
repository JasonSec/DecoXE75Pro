package com.tplink.tpm5.component.more.voip.sipinfo.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.FxsBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.SipInfoBean;
import com.tplink.tpm5.component.more.voip.sipinfo.adapter.a;
import com.tplink.tpm5.component.more.voip.sipinfo.viewmodel.f;
import gk.b6;
import java.util.ArrayList;
import java.util.List;
import nk.b;

public class SipInfoActivity extends BaseActivity {
    f Q;
    b6 S;
    a W;

    /* access modifiers changed from: private */
    public void q2(Integer num) {
        if (num == null) {
            this.S.f80679f.getActionSwitch().setStateLoading(true);
        } else if (num.intValue() == 0) {
            this.S.f80679f.getActionSwitch().setStateLoading(false);
        } else {
            this.S.f80679f.getActionSwitch().setStateLoading(false);
            TPSingleLineItemView tPSingleLineItemView = this.S.f80679f;
            tPSingleLineItemView.setActionChecked(true ^ tPSingleLineItemView.I());
            b.D(getString(R.string.common_save_failed), this.S.getRoot());
        }
    }

    private void r2() {
        l2(R.string.sip_info_title);
        if (this.Q.k()) {
            this.S.f80676c.f81672b.setGravity(17);
        }
        a aVar = new a(new ArrayList());
        this.W = aVar;
        this.S.f80680g.setAdapter(aVar);
        this.S.f80679f.setActionCheckedChangeListener(new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.Q.k()) {
            onPageReadOnly(this.S.getRoot());
            this.S.f80679f.setActionChecked(!z10);
            this.S.f80679f.getActionSwitch().setLoadingEnable(false);
            return;
        }
        this.Q.q(z10);
    }

    /* access modifiers changed from: private */
    public void t2(SipInfoBean sipInfoBean) {
        if (sipInfoBean != null) {
            List<FxsBean> fxsList = sipInfoBean.getFxsList();
            boolean equals = Boolean.TRUE.equals(sipInfoBean.getEnable());
            this.S.f80679f.setActionChecked(equals);
            if (!equals) {
                this.S.f80675b.setVisibility(8);
                this.S.f80680g.setVisibility(8);
                this.S.f80677d.getRoot().setVisibility(8);
            } else if (fxsList == null || fxsList.size() == 0) {
                this.S.f80675b.setVisibility(0);
                this.S.f80680g.setVisibility(8);
                if (this.Q.k()) {
                    this.S.f80677d.getRoot().setVisibility(8);
                    this.S.f80676c.getRoot().setVisibility(0);
                }
                this.W.g(fxsList);
            } else {
                this.S.f80675b.setVisibility(8);
                this.S.f80680g.setVisibility(0);
                if (this.Q.k()) {
                    this.S.f80677d.getRoot().setVisibility(0);
                }
                this.W.g(fxsList);
            }
            this.S.f80676c.getRoot().setVisibility(8);
            this.W.g(fxsList);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        f fVar = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f.class);
        this.Q = fVar;
        fVar.i().j(this, new b(this));
        this.Q.j().j(this, new c(this));
        this.Q.h();
        r2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        b6 c10 = b6.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
