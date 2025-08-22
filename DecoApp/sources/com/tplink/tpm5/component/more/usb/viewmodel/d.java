package com.tplink.tpm5.component.more.usb.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.usb.bean.TimeMachineDeviceBean;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineBean;
import com.tplink.tpm5.component.more.usb.repository.bo.params.TimeMachineParams;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineSettingResult;
import com.tplink.tpm5.component.more.usb.repository.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class d extends h {

    /* renamed from: e  reason: collision with root package name */
    private final o f65762e = ((o) t.a(this.f60585c, o.class));

    /* renamed from: f  reason: collision with root package name */
    private TimeMachineListResult f65763f;

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f65764g = new SingleLiveEvent2<>();

    public d(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k n(k kVar) {
        if (kVar != null) {
            this.f65763f = (TimeMachineListResult) kVar.c();
        }
        return kVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(TimeMachineSettingResult timeMachineSettingResult) throws Exception {
        SingleLiveEvent2<Integer> singleLiveEvent2;
        int i10;
        if (timeMachineSettingResult.getFailedDeviceIdList().isEmpty()) {
            singleLiveEvent2 = this.f65764g;
            i10 = 0;
        } else {
            singleLiveEvent2 = this.f65764g;
            i10 = 1;
        }
        singleLiveEvent2.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) throws Exception {
        this.f65764g.n(1);
    }

    public List<TimeMachineDeviceBean> f(List<TimeMachineBean> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        HashMap hashMap = new HashMap(list.size());
        for (TimeMachineBean next : list) {
            if (next.getUsbList() != null && !next.getUsbList().isEmpty()) {
                hashMap.put(next.getDeviceId(), next);
            }
        }
        List<GenericDevice> i10 = this.f60585c.i();
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next2 : i10) {
            TimeMachineBean timeMachineBean = (TimeMachineBean) hashMap.get(next2.getDeviceId());
            if (timeMachineBean != null) {
                arrayList.add(new TimeMachineDeviceBean(next2, timeMachineBean));
            }
        }
        return arrayList;
    }

    public boolean g(boolean z10, List<TimeMachineDeviceBean> list) {
        TimeMachineListResult timeMachineListResult = this.f65763f;
        if (timeMachineListResult == null) {
            return false;
        }
        if (z10 != timeMachineListResult.isEnable()) {
            return true;
        }
        if (!z10) {
            return false;
        }
        HashMap hashMap = new HashMap(list.size());
        for (TimeMachineDeviceBean next : list) {
            hashMap.put(next.getTimeMachineBean().getDeviceId(), next);
        }
        for (TimeMachineBean next2 : this.f65763f.getTimeMachineList()) {
            TimeMachineDeviceBean timeMachineDeviceBean = (TimeMachineDeviceBean) hashMap.get(next2.getDeviceId());
            if (timeMachineDeviceBean != null && (timeMachineDeviceBean.isEnable() != next2.isEnable() || !Objects.equals(timeMachineDeviceBean.getSelectedId(), next2.getId()) || !Objects.equals(timeMachineDeviceBean.getSelectedUuid(), next2.getUuid()) || timeMachineDeviceBean.getStorageLimit() != next2.getStorageLimit())) {
                return true;
            }
        }
        return false;
    }

    public List<GenericDevice> h() {
        return this.f60585c.i();
    }

    public LiveData<k<TimeMachineListResult>> i() {
        return r0.b(this.f65762e.u(), new c(this));
    }

    public LiveData<Integer> j() {
        return this.f65764g;
    }

    public boolean k(List<TimeMachineDeviceBean> list) {
        if (list != null && !list.isEmpty()) {
            for (TimeMachineDeviceBean isEnable : list) {
                if (isEnable.isEnable()) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean l() {
        return this.f65762e.C();
    }

    public boolean m() {
        return this.f60585c.i7() || this.f60585c.B8();
    }

    public void q() {
        this.f65762e.S();
    }

    public void r(boolean z10, List<TimeMachineDeviceBean> list) {
        if (list != null && !list.isEmpty()) {
            for (TimeMachineDeviceBean enable : list) {
                enable.setEnable(z10);
            }
        }
    }

    public void s(boolean z10, List<TimeMachineDeviceBean> list) {
        TimeMachineParams timeMachineParams = new TimeMachineParams();
        timeMachineParams.setEnable(z10);
        for (TimeMachineDeviceBean next : list) {
            TimeMachineParams.TimeMachinePartitionBean timeMachinePartitionBean = new TimeMachineParams.TimeMachinePartitionBean();
            timeMachinePartitionBean.setDeviceId(next.getMeshDevice().getDeviceId());
            timeMachinePartitionBean.setEnable(next.isEnable());
            if (next.isEnable()) {
                timeMachinePartitionBean.setId(next.getSelectedId());
                timeMachinePartitionBean.setStorageLimit(next.getStorageLimit());
                timeMachinePartitionBean.setUuid(next.getSelectedUuid());
            }
            timeMachineParams.getTimeMachineList().add(timeMachinePartitionBean);
        }
        this.f65762e.T(timeMachineParams).subscribe(new a(this), new b(this));
    }
}
