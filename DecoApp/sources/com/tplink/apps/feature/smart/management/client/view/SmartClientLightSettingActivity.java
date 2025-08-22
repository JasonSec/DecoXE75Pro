package com.tplink.apps.feature.smart.management.client.view;

import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel;
import com.tplink.design.topbar.TPMaterialToolBar;
import dagger.hilt.android.AndroidEntryPoint;
import v8.b;

@AndroidEntryPoint
public class SmartClientLightSettingActivity extends d<b> {
    private SmartClientViewModel S;
    private IotClientBean W;

    private void m2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    private void n2() {
        TPMaterialToolBar tPMaterialToolBar = ((b) this.J).f52119e.f22378b;
        int i10 = c.h.mp_iot_iot_light_on_off_gradually_title;
        tPMaterialToolBar.setTitle(i10);
        ((b) this.J).f52119e.f22378b.setNavigationContentDescription(c.k.talkback_back);
        ((b) this.J).f52117c.setTitleText(i10);
        ((b) this.J).f52118d.setText(c.h.mp_iot_iot_light_on_off_gradually_tips);
        IotClientBean iotClientBean = this.W;
        int i11 = 0;
        if (iotClientBean == null || !(iotClientBean instanceof IotLightStripBean)) {
            ((b) this.J).f52117c.getActionSwitch().setEnabled(false);
            return;
        }
        ((b) this.J).f52116b.setVisibility(((IotLightStripBean) iotClientBean).isDegreeLinearChangeSupport() ? 0 : 8);
        ((b) this.J).f52117c.setActionChecked(((IotLightStripBean) this.W).getDegreeLinearChange());
        ((b) this.J).f52117c.setActionCheckedChangeListener(new c1(this));
        ((b) this.J).f52117c.getItemViewHelper().h().setEnabled(this.W.isOnline());
        TextView textView = ((b) this.J).f52118d;
        if (!((IotLightStripBean) this.W).isDegreeLinearChangeSupport()) {
            i11 = 8;
        }
        textView.setVisibility(i11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            ((IotLightStripBean) this.W).setDegreeLinearChange(z10);
            this.S.H0(this.W);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        m2();
        n2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: l2 */
    public b t1(@Nullable Bundle bundle) {
        return b.c(getLayoutInflater());
    }
}
