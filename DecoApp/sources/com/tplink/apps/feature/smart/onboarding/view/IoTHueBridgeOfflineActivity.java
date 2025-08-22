package com.tplink.apps.feature.smart.onboarding.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.EnumIotInetStatus;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.viewmodel.SetupHueDeviceViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Iterator;
import java.util.List;
import sb.c;
import y8.d;

@AndroidEntryPoint
public class IoTHueBridgeOfflineActivity extends b<d> {
    private SetupHueDeviceViewModel S;
    private String W;
    private HueBridgeBean X;
    private c Y;

    private void q2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            HueBridgeBean hueBridgeBean = (HueBridgeBean) extras.getSerializable("hue_iot_bridge_bean");
            this.X = hueBridgeBean;
            if (hueBridgeBean != null) {
                this.W = hueBridgeBean.getIot_client_id();
            }
        }
    }

    private void r2() {
        g.g(((d) this.J).f52782d).m(true);
        ((d) this.J).f52786h.setOnClickListener(new x(this));
        ((d) this.J).f52784f.setOnClickListener(new y(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/IoTHueBridgeOfflineActivity", "lambda$initView$1", new Object[]{view}))) {
            w2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/apps/feature/smart/onboarding/view/IoTHueBridgeOfflineActivity", "lambda$initView$2", new Object[]{view}))) {
            x2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(DialogInterface dialogInterface, int i10) {
        if (this.X != null) {
            b.l(this);
            this.S.t(this.X);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(Boolean bool) {
        b.d();
        if (Boolean.TRUE.equals(bool)) {
            setResult(-1);
            finish();
            return;
        }
        TPSnackBar.u(getString(c.k.common_failed), ((d) this.J).getRoot());
    }

    private void w2() {
        this.S.k();
    }

    private void x2() {
        if (this.W != null) {
            new x2.b(this).B(c.k.common_remove, new z(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).n(getString(c.i.mp_iot_smart_iot_device_remove_hue_bridge, new Object[]{this.X.getName()})).O();
        }
    }

    /* access modifiers changed from: private */
    public void y2(List<HueBridgeBean> list) {
        String str;
        ((d) this.J).f52786h.setInProgress(false);
        if (list != null && (str = this.W) != null && str.isEmpty()) {
            Iterator<HueBridgeBean> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                HueBridgeBean next = it2.next();
                if (next.getIot_client_id().equals(this.W)) {
                    this.X = next;
                    break;
                }
            }
            HueBridgeBean hueBridgeBean = this.X;
            if (hueBridgeBean != null && EnumIotInetStatus.ONLINE == hueBridgeBean.getInet_status()) {
                setResult(-1);
                finish();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SetupHueDeviceViewModel) new w0(this).a(SetupHueDeviceViewModel.class);
        q2();
        r2();
        this.S.o().j(this, new v(this));
        this.S.m().j(this, new w(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: p2 */
    public d t1(@Nullable Bundle bundle) {
        return d.c(getLayoutInflater());
    }
}
