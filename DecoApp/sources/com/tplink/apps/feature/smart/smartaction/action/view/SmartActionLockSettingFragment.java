package com.tplink.apps.feature.smart.smartaction.action.view;

import android.os.Bundle;
import android.view.View;
import com.tplink.apps.data.iot.client.model.EnumIotLockStatus;
import com.tplink.apps.data.iot.client.model.iotdetail.LockDetail;
import com.tplink.apps.data.iot.client.model.iotfunction.lock.LockStatusFunction;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseDeviceListFragment;
import com.tplink.apps.feature.smart.smartaction.c;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import p9.i0;

@AndroidEntryPoint
public class SmartActionLockSettingFragment extends f {
    private i0 S7;

    /* access modifiers changed from: private */
    public /* synthetic */ void I4(List list) {
        if (list != null && !list.isEmpty()) {
            this.f42511w3.getActionBean().setIot_client_list(list);
            y4();
            b4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J4(Boolean bool) {
        dismiss();
    }

    public static SmartActionLockSettingFragment K4(String str, String str2, TempSmartBean tempSmartBean) {
        Bundle bundle = new Bundle();
        bundle.putString(SmartActionBaseSettingFragment.E4, str);
        bundle.putString(SmartActionBaseSettingFragment.M4, str2);
        bundle.putSerializable(SmartBaseDeviceListFragment.M3, tempSmartBean);
        SmartActionLockSettingFragment smartActionLockSettingFragment = new SmartActionLockSettingFragment();
        smartActionLockSettingFragment.setArguments(bundle);
        return smartActionLockSettingFragment;
    }

    private void L4(LockDetail lockDetail) {
        LockStatusFunction lockStatusFunction = new LockStatusFunction();
        lockStatusFunction.setLock_status(EnumIotLockStatus.LOCKED);
        lockDetail.setLockStatusFunction(lockStatusFunction);
    }

    private void b4() {
        this.S7.f51463b.getActionRadio().setClickable(false);
        Object detail = this.f42511w3.getActionBean().getDetail();
        if (detail instanceof LockDetail) {
            this.S7.f51463b.setActionChecked(((LockDetail) detail).getLockStatusFunction().getLock_status().equals(EnumIotLockStatus.LOCKED));
        }
    }

    /* access modifiers changed from: protected */
    public void D4() {
        this.E3.r().j(this, new j0(this));
        this.E3.u().j(this, new k0(this));
    }

    /* access modifiers changed from: protected */
    public void M3(View view) {
        this.S7 = i0.a(view);
        Y3(true);
        b4();
    }

    /* access modifiers changed from: protected */
    public int P3() {
        return c.d.mp_iot_viewstub_smart_action_lock_setting;
    }

    /* access modifiers changed from: protected */
    public void Q3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(SmartActionBaseSettingFragment.E4)) {
                this.O2 = getArguments().getString(SmartActionBaseSettingFragment.E4);
            }
            if (getArguments().containsKey(SmartActionBaseSettingFragment.M4)) {
                this.V2 = getArguments().getString(SmartActionBaseSettingFragment.M4);
            }
            if (getArguments().containsKey(SmartBaseDeviceListFragment.M3)) {
                this.f42511w3 = (TempSmartBean) getArguments().getSerializable(SmartBaseDeviceListFragment.M3);
            }
        }
    }

    /* access modifiers changed from: protected */
    public TempSmartBean S3() {
        LockDetail lockDetail = new LockDetail();
        L4(lockDetail);
        this.f42511w3.getActionBean().setDetail(lockDetail);
        return this.f42511w3;
    }

    /* access modifiers changed from: protected */
    public boolean e4() {
        return this.S7.f51463b.getItemViewHelper().p();
    }
}
