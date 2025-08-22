package com.tplink.tpm5.component.network.client.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.viewmodel.h4;
import com.tplink.tpm5.util.extensions.b;
import gk.e1;
import java.util.Objects;
import org.slf4j.Marker;
import sb.c;
import sb.d;

public class ClientInfoEditActivity extends BaseActivity {
    private e1 Q;
    private h4 S;
    private ClientBean W;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(g gVar, View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/network/client/view/ClientInfoEditActivity", "lambda$initView$2", new Object[]{view}))) {
            u2(gVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(g gVar, View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/network/client/view/ClientInfoEditActivity", "lambda$initView$3", new Object[]{view}))) {
            t2(gVar);
        }
    }

    private void r2() {
        Intent intent = getIntent();
        intent.putExtra("device_type", this.W.getClientType());
        intent.putExtra("device_device_name", this.W.getName());
        setResult(-1, intent);
        sk.c.k().v("CategoryButtonClicks", a.C0470a.R0, this.W.getClientType());
        finish();
    }

    private void s2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (ClientBean) extras.getSerializable("client");
        }
    }

    private void t2(g<Intent> gVar) {
        Intent intent = new Intent(this, ClientNameSettingActivity.class);
        Bundle bundle = new Bundle();
        if (this.W != null) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.Q0, a.c.f59472x3);
            bundle.putSerializable("client", this.W);
        }
        intent.putExtras(bundle);
        gVar.b(intent);
    }

    private void u2(g<Intent> gVar) {
        Intent intent = new Intent(this, ClientTypeSettingActivity.class);
        Bundle bundle = new Bundle();
        if (this.W != null) {
            sk.c.k().v("CategoryButtonClicks", a.C0470a.Q0, a.c.f59466w3);
            bundle.putSerializable("client", this.W);
        }
        intent.putExtras(bundle);
        gVar.b(intent);
    }

    private void v2(Intent intent) {
        String stringExtra = intent.getStringExtra("device_device_name");
        String stringExtra2 = intent.getStringExtra("device_type");
        if (!TextUtils.isEmpty(stringExtra)) {
            ClientBean clientBean = this.W;
            if (clientBean != null) {
                clientBean.setName(stringExtra);
            }
            this.Q.f81487i.setContentText(b.n(new ClientBean(stringExtra, stringExtra2), this));
        }
    }

    private void w2(Intent intent) {
        String stringExtra = intent.getStringExtra("device_type");
        if (!Objects.equals(stringExtra, this.W.getClientType())) {
            this.W.setClientType(stringExtra);
            if (this.S.t() && !b.O(stringExtra)) {
                this.W.setCustomClientType(stringExtra);
            }
            this.Q.f81489k.setEndIcon(b.q(this.W.getClientType()));
            this.Q.f81489k.setContentText(this.S.t() ? b.s(this.W.getClientType()) : b.p(this.W.getClientType()));
        }
    }

    private void x2() {
        l2(R.string.smart_iot_device_info);
        ClientBean clientBean = this.W;
        if (clientBean != null) {
            this.Q.f81489k.setEndIcon(b.q(clientBean.getClientType()));
            this.Q.f81489k.setContentText(this.S.t() ? b.s(this.W.getClientType()) : b.p(this.W.getClientType()));
            this.Q.f81487i.setContentText(b.n(this.W, this));
            if (!TextUtils.isEmpty(this.W.getBrand()) || !TextUtils.isEmpty(this.W.getSystemVersion()) || !TextUtils.isEmpty(this.W.getModel())) {
                this.Q.f81482d.setVisibility(0);
                if (TextUtils.isEmpty(this.W.getBrand())) {
                    this.Q.f81481c.setVisibility(8);
                }
                if (TextUtils.isEmpty(this.W.getModel())) {
                    this.Q.f81483e.setVisibility(8);
                }
                if (TextUtils.isEmpty(this.W.getSystemVersion())) {
                    this.Q.f81484f.setVisibility(8);
                    this.Q.f81483e.K(false);
                }
            } else {
                this.Q.f81482d.setVisibility(8);
            }
            this.Q.f81481c.setContentText(TextUtils.isEmpty(this.W.getBrand()) ? getText(R.string.common_no_info) : this.W.getBrand());
            this.Q.f81484f.setContentText(TextUtils.isEmpty(this.W.getSystemVersion()) ? getText(R.string.common_no_info) : this.W.getSystemVersion());
            this.Q.f81483e.setContentText(TextUtils.isEmpty(this.W.getModel()) ? getText(R.string.common_no_info) : this.W.getModel());
            if (!this.W.isOnline() || this.W.getLinkedDeviceInfo() == null) {
                this.Q.f81492n.setVisibility(8);
                this.Q.f81480b.setVisibility(8);
            } else {
                LinkedDeviceBean linkedDeviceInfo = this.W.getLinkedDeviceInfo();
                if (TextUtils.isEmpty(linkedDeviceInfo.getWirelessVer())) {
                    this.Q.f81494p.setVisibility(8);
                } else {
                    this.Q.f81494p.setContentText(linkedDeviceInfo.getWirelessVer());
                }
                if (TextUtils.isEmpty(linkedDeviceInfo.getWifiBandwidth())) {
                    this.Q.f81490l.setVisibility(8);
                } else {
                    this.Q.f81490l.setContentText(getString(R.string.unit_mhz, new Object[]{linkedDeviceInfo.getWifiBandwidth().replace("_", Marker.ANY_NON_NULL_MARKER)}));
                    this.Q.f81490l.getContent().setContentDescription(q7.s(this, this.Q.f81490l.getContent().getText().toString()));
                }
                if (linkedDeviceInfo.getWifiMIMO() == null || linkedDeviceInfo.getWifiMIMO().intValue() == 0) {
                    this.Q.f81493o.setVisibility(8);
                } else {
                    this.Q.f81493o.setContentText(getString(R.string.client_mimo_times, new Object[]{linkedDeviceInfo.getWifiMIMO(), linkedDeviceInfo.getWifiMIMO()}));
                }
                if (TextUtils.isEmpty(linkedDeviceInfo.getWifiEncryption())) {
                    this.Q.f81491m.setVisibility(8);
                    this.Q.f81493o.K(false);
                } else {
                    this.Q.f81491m.setContentText(linkedDeviceInfo.getWifiEncryption());
                }
                this.Q.f81480b.setVisibility(0);
                this.Q.f81486h.setContentText(this.W.getMac());
                if (TextUtils.isEmpty(this.W.getIp())) {
                    this.Q.f81485g.setVisibility(8);
                    this.Q.f81486h.K(false);
                } else {
                    this.Q.f81485g.setContentText(this.W.getIp());
                }
            }
        }
        g registerForActivityResult = registerForActivityResult(new b.n(), new v3(this));
        g registerForActivityResult2 = registerForActivityResult(new b.n(), new w3(this));
        this.Q.f81489k.setOnClickListener(new x3(this, registerForActivityResult));
        this.Q.f81487i.setOnClickListener(new y3(this, registerForActivityResult2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            w2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            v2(b10);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (h4) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h4.class);
        x2();
    }

    public void onBackPressed() {
        r2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        r2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        e1 c10 = e1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        s2();
    }
}
