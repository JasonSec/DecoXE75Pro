package com.tplink.tpm5.component.more.speednegotiation.view;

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
import com.tplink.tpm5.component.more.speednegotiation.repository.bo.SpeedNegotiationBean;
import gk.i6;
import ii.b;
import ji.d;
import sb.c;

public class SpeedNegotiationActivity extends BaseActivity {
    private d Q;
    private i6 S;
    private b W;
    private int X;
    private c Y;

    private void p2(int i10) {
        this.X = i10;
    }

    private void q2() {
        l2(R.string.advanced_speed_negotiation);
        b bVar = new b();
        this.W = bVar;
        this.S.f82591g.setAdapter(bVar);
        if (this.Q.i()) {
            this.S.f82587c.getRoot().setVisibility(0);
        }
        this.W.j(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/more/speednegotiation/view/SpeedNegotiationActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.Q.i()) {
                onPageReadOnly(this.S.getRoot());
            } else {
                p2(((Integer) view.getTag()).intValue());
            }
        }
    }

    private void s2() {
        this.Q.g().j(this, new a(this));
        this.Q.f();
    }

    /* access modifiers changed from: private */
    public void t2(k<SpeedNegotiationBean> kVar) {
        if (kVar != null && kVar.c() != null) {
            SpeedNegotiationBean c10 = kVar.c();
            int negotiationSpeed = c10.getNegotiationSpeed();
            this.X = negotiationSpeed;
            this.W.k(negotiationSpeed, c10.getNegotiationSpeedList());
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.Q = (d) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(d.class);
        q2();
        s2();
    }

    public void finish() {
        super.finish();
        if (this.Q.h(this.X)) {
            SpeedNegotiationBean speedNegotiationBean = new SpeedNegotiationBean();
            speedNegotiationBean.setNegotiationSpeed(this.X);
            this.Q.m(speedNegotiationBean);
        }
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        i6 c10 = i6.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
    }
}
