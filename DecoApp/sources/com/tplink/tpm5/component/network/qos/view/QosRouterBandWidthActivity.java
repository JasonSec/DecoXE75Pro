package com.tplink.tpm5.component.network.qos.view;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.network.qos.view.QosBandwidthFragment;
import gk.n5;

public class QosRouterBandWidthActivity extends BaseActivity<n5> {

    class a implements QosBandwidthFragment.c {
        a() {
        }

        public void e() {
            QosRouterBandWidthActivity.this.setResult(-1);
            QosRouterBandWidthActivity.this.finish();
        }

        public void f() {
            QosRouterBandWidthActivity.this.setResult(0);
            QosRouterBandWidthActivity.this.finish();
        }
    }

    private void o2() {
        QosBandwidthFragment Q4 = QosBandwidthFragment.Q4(this, B0(), false);
        Q4.N4(new a());
        Q4.getLifecycle().a(new f5(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(x xVar, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        o2();
    }
}
