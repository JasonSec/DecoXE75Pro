package com.tplink.tpm5.component.network.device.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.network.device.adapter.j;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.viewmodel.x2;
import gk.g2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ld.b;

public class DeviceInfoListActivity extends BaseMvvmActivity<g2> {
    public static final String X = "device_id";
    private g2 M;
    private x2 P;
    private j Q;
    private boolean S = false;
    private int W = 0;

    private List<DeviceInfoItem> k2(List<GenericDevice> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (GenericDevice deviceInfoItem : list) {
            arrayList.add(new DeviceInfoItem(deviceInfoItem, this.P.e0()));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private void l2() {
        setTitle(R.string.smart_device_all);
        j jVar = new j(this);
        this.Q = jVar;
        this.M.f82007b.setAdapter(jVar);
        this.Q.k(new i1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(View view) {
        Intent intent = new Intent(this, DeviceResourceInfoActivity.class);
        intent.putExtra("device_id", ((DeviceInfoItem) view.getTag()).getDeviceId());
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void n2(CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        if (cpeInternetBriefInfoBean != null && this.P.t1() && this.W != 3) {
            this.Q.m(cpeInternetBriefInfoBean.isCpeSignalWeak());
        }
    }

    private void o2() {
        this.P.i0().j(this, new j1(this));
        this.P.g0().j(this, new k1(this));
        this.P.W0().j(this, new k1(this));
    }

    /* access modifiers changed from: private */
    public void p2(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            q2(genericNetwork);
            this.Q.l(k2(genericNetwork.j()), this.S);
        }
    }

    private void q2(GenericNetwork genericNetwork) {
        int i10;
        GenericDevice n10 = genericNetwork.n();
        if (!b.s0(n10) || b.F0(n10)) {
            this.W = 3;
            this.S = false;
            return;
        }
        this.S = b.G0(genericNetwork);
        List<GenericDevice> z10 = b.z(genericNetwork);
        List<GenericDevice> y10 = b.y(genericNetwork);
        List<GenericDevice> A = b.A(genericNetwork);
        if (!z10.isEmpty()) {
            i10 = 2;
        } else if (!y10.isEmpty()) {
            i10 = 4;
        } else if (!A.isEmpty()) {
            i10 = 1;
        } else {
            this.W = 0;
            return;
        }
        this.W = i10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.P = (x2) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(x2.class);
        l2();
        o2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: j2 */
    public g2 t1(@Nullable Bundle bundle) {
        g2 c10 = g2.c(getLayoutInflater());
        this.M = c10;
        return c10;
    }
}
