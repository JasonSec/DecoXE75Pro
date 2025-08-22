package com.tplink.tpm5.component.network.device.view;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.viewmodel.DeviceTopologyHelper;
import com.tplink.tpm5.component.network.device.viewmodel.x2;
import com.tplink.tpm5.component.network.scaffold.viewmodel.s1;
import gk.f2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import ld.b;
import sb.c;
import sb.d;

public class DeviceFullScreenActivity extends BaseActivity {
    private f2 Q;
    private x2 S;
    private boolean W = false;
    private int X = -1;
    private int Y = 1;
    private c Z;

    private void A2() {
        ViewGroup.LayoutParams layoutParams = this.Q.f81783c.getLayoutParams();
        layoutParams.height = a.f(this);
        this.Q.f81783c.setLayoutParams(layoutParams);
        this.Q.f81783c.requestLayout();
    }

    private void B2(List<DeviceInfoItem> list) {
        DeviceMoreFragment.P2(list, this.W).show(B0(), DeviceMoreFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void C2(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            List<GenericDevice> j10 = genericNetwork.j();
            List<DeviceInfoItem> t22 = t2(j10);
            GenericDevice p10 = genericNetwork.p();
            boolean z10 = false;
            if (p10 == null || !b.s0(p10) || b.F0(p10)) {
                this.W = false;
            } else {
                this.W = b.G0(genericNetwork);
            }
            DeviceDetailTopologyView deviceDetailTopologyView = this.Q.f81783c;
            if (!s1.f75099x1.equals(this.S.d0()) && !s1.f75101y1.equals(this.S.d0())) {
                z10 = true;
            }
            deviceDetailTopologyView.t0(z10);
            if (j10 != null) {
                lj.c u22 = u2(t22);
                A2();
                HashMap hashMap = new HashMap();
                hashMap.put(DeviceTopologyHelper.f73738l, Boolean.valueOf(this.S.B1()));
                hashMap.put(DeviceTopologyHelper.f73739m, Boolean.valueOf(this.S.T1()));
                hashMap.put(DeviceTopologyHelper.f73740n, Boolean.valueOf(this.S.b2()));
                this.Q.f81783c.q0(u22, true, this.S.u1(), j10.size(), this.W, hashMap, t22);
            }
        }
    }

    /* access modifiers changed from: private */
    public void r2(CpeInternetBriefInfoBean cpeInternetBriefInfoBean) {
        if (cpeInternetBriefInfoBean != null) {
            this.Q.f81783c.o0(cpeInternetBriefInfoBean.isCpeSignalWeak());
        }
    }

    private List<lj.c> s2(List<DeviceInfoItem> list, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (DeviceInfoItem next : list) {
            if (!str2.equals(next.getDeviceId()) && !Objects.equals(str, next.getDeviceId())) {
                if (str2.equals(next.getParentDeviceId()) || (str.equals(str2) && (next.isGroupOffline() || next.isMasterDevice()))) {
                    arrayList.add(new lj.c(next));
                }
            }
        }
        return arrayList;
    }

    private List<DeviceInfoItem> t2(List<GenericDevice> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Map<String, Integer> m02 = this.S.m0();
        HashMap hashMap = new HashMap();
        DeviceInfoItem deviceInfoItem = null;
        boolean z10 = false;
        DeviceInfoItem deviceInfoItem2 = null;
        for (GenericDevice next : list) {
            DeviceInfoItem deviceInfoItem3 = new DeviceInfoItem(next);
            if (m02 == null || m02.isEmpty() || next.getDeviceId() == null || !m02.containsKey(next.getDeviceId()) || m02.get(next.getDeviceId()) == null) {
                deviceInfoItem3.setClientNum(0);
            } else {
                deviceInfoItem3.setClientNum(m02.get(next.getDeviceId()).intValue());
            }
            deviceInfoItem3.setMasterDeviceId(this.S.e0());
            if (deviceInfoItem3.isReBackup()) {
                deviceInfoItem = deviceInfoItem3;
            }
            if (next.isMasterDevice()) {
                z10 = b.s0(next);
            }
            if (next.isAgentDevice() && !b.d0(next)) {
                deviceInfoItem2 = deviceInfoItem3;
            }
            arrayList.add(deviceInfoItem3);
            hashMap.put(deviceInfoItem3.getDeviceId(), deviceInfoItem3);
        }
        this.S.p1(deviceInfoItem, hashMap);
        if (deviceInfoItem2 != null) {
            this.S.X2(deviceInfoItem2, z10);
        }
        return arrayList;
    }

    private lj.c u2(List<DeviceInfoItem> list) {
        DeviceInfoItem v22 = v2(list);
        if (this.S.V0() != null) {
            v22.setMasterDeviceOperationMode(this.S.h1());
        }
        lj.c cVar = new lj.c(v22);
        LinkedList linkedList = new LinkedList();
        linkedList.offer(cVar);
        while (!linkedList.isEmpty()) {
            lj.c cVar2 = (lj.c) linkedList.poll();
            List<lj.c> s22 = s2(list, v22.getDeviceId(), cVar2.b().getDeviceId());
            cVar2.c(s22);
            if (!s22.isEmpty()) {
                for (lj.c offer : s22) {
                    linkedList.offer(offer);
                }
            }
        }
        return cVar;
    }

    private DeviceInfoItem v2(List<DeviceInfoItem> list) {
        for (DeviceInfoItem next : list) {
            if (next.isGatewayDevice()) {
                return next;
            }
        }
        return new DeviceInfoItem(this.S.V0() == null ? new GenericDevice() : this.S.V0());
    }

    private int w2() {
        return a.f(this);
    }

    /* access modifiers changed from: private */
    public void x2(DeviceInfoItem deviceInfoItem) {
        if (deviceInfoItem.getMoreDeviceItemList() == null) {
            Intent intent = new Intent(this, DeviceDetailActivity.class);
            intent.putExtra("device_id", deviceInfoItem.getDeviceId());
            startActivity(intent);
            return;
        }
        B2(deviceInfoItem.getMoreDeviceItemList());
    }

    private void y2() {
        this.Q.f81783c.setOnClickListener(new e1(this));
        this.Q.f81782b.setOnClickListener(new f1(this));
        A2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceFullScreenActivity", "lambda$initView$0", new Object[]{view}))) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        y2();
        x2 x2Var = (x2) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(x2.class);
        this.S = x2Var;
        x2Var.i0().j(this, new g1(this));
        this.S.g0().j(this, new h1(this));
        this.S.W0().j(this, new h1(this));
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A2();
    }

    public void onPause() {
        this.S.U2();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        this.S.T2(false);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        f2 c10 = f2.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}
