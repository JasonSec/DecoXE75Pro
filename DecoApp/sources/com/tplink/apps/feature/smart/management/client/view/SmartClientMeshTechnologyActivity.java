package com.tplink.apps.feature.smart.management.client.view;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import v8.b;

@AndroidEntryPoint
public class SmartClientMeshTechnologyActivity extends g<b> {
    private SmartClientViewModel S;
    private IotClientBean W;

    private void m2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    private void n2(boolean z10) {
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            iotClientBean.setClient_mesh(Boolean.valueOf(z10));
            this.S.S0(this.W);
        }
    }

    private void o2() {
        q2(c.h.mp_iot_client_mesh_item_title);
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            ((b) this.J).f52117c.setActionChecked(iotClientBean.getClient_mesh().booleanValue());
            ((b) this.J).f52116b.setVisibility(0);
            ((b) this.J).f52118d.setVisibility(Boolean.TRUE.equals(this.W.getClient_mesh()) ? 0 : 8);
            if (!this.S.c0()) {
                ((b) this.J).f52117c.setActionCheckedChangeListener(new n1(this));
                return;
            }
        }
        ((b) this.J).f52117c.getActionSwitch().setEnabled(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            n2(z10);
        }
        ((b) this.J).f52118d.setVisibility(z10 ? 0 : 8);
    }

    private void q2(int i10) {
        View findViewById = findViewById(c.e.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        m2();
        o2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: l2 */
    public b t1(@Nullable Bundle bundle) {
        return b.c(getLayoutInflater());
    }
}
