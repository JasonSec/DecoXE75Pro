package com.tplink.tpm5.component.more.clientisolation.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import gk.d1;
import java.util.ArrayList;
import lg.k;
import sb.c;
import sb.d;

public class ClientDetailIsolationActivity extends BaseActivity {
    private ClientBean Q = null;
    private IotClientBean S = null;
    private k W;
    private d1 X;
    private c Y;

    private void r2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.Q = (ClientBean) extras.getSerializable("client");
            this.S = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    /* access modifiers changed from: private */
    public void s2(Boolean bool) {
        if (bool == null) {
            b.l(this);
            return;
        }
        b.d();
        if (bool.booleanValue()) {
            Intent intent = new Intent();
            intent.putExtra("device_isolation_enable", this.X.f81178b.I());
            setResult(-1, intent);
            finish();
            return;
        }
        nk.b.D(getString(R.string.common_save_failed), this.X.getRoot());
    }

    private void t2() {
        l2(R.string.setting_client_isolation);
        boolean z10 = false;
        if (this.W.t()) {
            this.X.f81179c.getRoot().setVisibility(0);
        }
        ClientBean clientBean = this.Q;
        if (clientBean != null) {
            z10 = clientBean.isEnableIsolation();
        } else {
            IotClientBean iotClientBean = this.S;
            if (iotClientBean != null) {
                z10 = iotClientBean.isEnableIsolation();
            }
        }
        this.X.f81178b.setActionChecked(z10);
        this.X.f81178b.setOnClickListener(new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/clientisolation/view/ClientDetailIsolationActivity", "lambda$initView$0", new Object[]{view}))) {
            TPSingleLineItemView tPSingleLineItemView = this.X.f81178b;
            tPSingleLineItemView.setActionChecked(!tPSingleLineItemView.I());
            if (this.W.t()) {
                onPageReadOnly(this.X.getRoot());
                TPSingleLineItemView tPSingleLineItemView2 = this.X.f81178b;
                tPSingleLineItemView2.setActionChecked(true ^ tPSingleLineItemView2.I());
            } else if (this.W.s()) {
                y2();
            } else {
                x2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(DialogInterface dialogInterface, int i10) {
        this.W.n(this.S, this.Q);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(DialogInterface dialogInterface, int i10) {
        TPSingleLineItemView tPSingleLineItemView = this.X.f81178b;
        tPSingleLineItemView.setActionChecked(!tPSingleLineItemView.I());
    }

    private void x2() {
        IotClientBean iotClientBean = this.S;
        if (iotClientBean != null) {
            iotClientBean.setEnableIsolation(Boolean.valueOf(this.X.f81178b.I()));
            this.W.E(this.S);
            return;
        }
        ClientBean clientBean = this.Q;
        if (clientBean != null) {
            clientBean.setEnableIsolation(Boolean.valueOf(this.X.f81178b.I()));
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.Q);
            this.W.F(arrayList);
        }
    }

    private void y2() {
        new x2.b(this).J(R.string.client_isolation_enable_title).m(R.string.client_isolation_enable_note).B(R.string.common_enable_anyway, new b(this)).r(R.string.common_cancel, new c(this)).O();
    }

    private void z2() {
        this.W.p();
        this.W.r().j(this, new d(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        z2();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        d1 c10 = d1.c(getLayoutInflater());
        this.X = c10;
        setContentView((View) c10.getRoot());
        this.W = (k) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(k.class);
        r2();
        t2();
    }
}
