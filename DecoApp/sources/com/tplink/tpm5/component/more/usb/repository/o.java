package com.tplink.tpm5.component.more.usb.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.usb.repository.bo.AuthenticationBean;
import com.tplink.tpm5.component.more.usb.repository.bo.ScanTimeBean;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbDeviceBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbSettingBean;
import com.tplink.tpm5.component.more.usb.repository.bo.params.TimeMachineParams;
import com.tplink.tpm5.component.more.usb.repository.bo.params.UsbDeviceListEjectParams;
import com.tplink.tpm5.component.more.usb.repository.bo.params.UsbDevicesEjectParams;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineSettingResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDevicesEjectResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import ol.g;

public class o extends d {

    /* renamed from: a  reason: collision with root package name */
    private UsbDeviceListResult f65661a = new UsbDeviceListResult();

    /* renamed from: b  reason: collision with root package name */
    private TimeMachineListResult f65662b = new TimeMachineListResult();

    /* renamed from: c  reason: collision with root package name */
    private UsbServerInfoBean f65663c;

    /* renamed from: d  reason: collision with root package name */
    private UsbSettingBean f65664d;

    /* renamed from: e  reason: collision with root package name */
    private final f0<k<UsbDeviceListResult>> f65665e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private final f0<k<UsbServerInfoBean>> f65666f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<k<UsbSettingBean>> f65667g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<k<TimeMachineListResult>> f65668h = new f0<>();

    protected o(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ TimeMachineListResult F(TimeMachineListResult timeMachineListResult) throws Exception {
        this.f65662b = timeMachineListResult;
        return timeMachineListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UsbDeviceListResult G(UsbDeviceListResult usbDeviceListResult) throws Exception {
        this.f65661a = usbDeviceListResult;
        return usbDeviceListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UsbDeviceListResult H(UsbDeviceListResult usbDeviceListResult) throws Exception {
        this.f65661a.getUsbDeviceList().clear();
        this.f65661a.getUsbDeviceList().addAll(usbDeviceListResult.getUsbDeviceList());
        return this.f65661a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UsbServerInfoBean I(UsbServerInfoBean usbServerInfoBean) throws Exception {
        this.f65663c = usbServerInfoBean;
        return usbServerInfoBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UsbSettingBean J(UsbSettingBean usbSettingBean) throws Exception {
        this.f65664d = usbSettingBean;
        return usbSettingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ TimeMachineListResult L(Throwable th2) throws Exception {
        return this.f65662b;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UsbServerInfoBean M(UsbServerInfoBean usbServerInfoBean, Boolean bool) throws Exception {
        return Q(usbServerInfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UsbServerInfoBean N(Throwable th2) throws Exception {
        return this.f65663c;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UsbSettingBean O(UsbSettingBean usbSettingBean, Boolean bool) throws Exception {
        return R(usbSettingBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UsbSettingBean P(Throwable th2) throws Exception {
        return this.f65664d;
    }

    private UsbServerInfoBean Q(UsbServerInfoBean usbServerInfoBean) {
        UsbServerInfoBean usbServerInfoBean2 = this.f65663c;
        if (usbServerInfoBean2 == null) {
            this.f65663c = new UsbServerInfoBean();
        } else {
            usbServerInfoBean2.merge(usbServerInfoBean);
        }
        return this.f65663c;
    }

    private UsbSettingBean R(UsbSettingBean usbSettingBean) {
        if (this.f65664d == null) {
            this.f65664d = new UsbSettingBean();
        }
        this.f65664d.merge(usbSettingBean);
        return this.f65664d;
    }

    private a X(UsbSettingBean usbSettingBean) {
        return postRequestForSet(r.f56497y7, usbSettingBean, Boolean.class, UsbSettingBean.class, Boolean.TRUE, (Callable) null, new d(this, usbSettingBean), new e(this), (String) null, this.f65667g).t0();
    }

    /* access modifiers changed from: private */
    /* renamed from: Z */
    public TimeMachineListResult K(TimeMachineParams timeMachineParams, TimeMachineSettingResult timeMachineSettingResult) {
        if (this.f65662b == null) {
            this.f65662b = new TimeMachineListResult();
        }
        if (timeMachineParams == null) {
            return this.f65662b;
        }
        this.f65662b.setEnable(timeMachineParams.isEnable());
        if (timeMachineParams.getTimeMachineList() == null) {
            return this.f65662b;
        }
        HashMap hashMap = new HashMap(timeMachineParams.getTimeMachineList().size());
        for (TimeMachineParams.TimeMachinePartitionBean next : timeMachineParams.getTimeMachineList()) {
            if (!timeMachineSettingResult.getFailedDeviceIdList().contains(next.getDeviceId())) {
                hashMap.put(next.getDeviceId(), next);
            }
        }
        for (TimeMachineBean next2 : this.f65662b.getTimeMachineList()) {
            TimeMachineParams.TimeMachinePartitionBean timeMachinePartitionBean = (TimeMachineParams.TimeMachinePartitionBean) hashMap.get(next2.getDeviceId());
            if (timeMachinePartitionBean != null) {
                if (timeMachinePartitionBean.getId() != null) {
                    next2.setId(timeMachinePartitionBean.getId());
                }
                if (timeMachinePartitionBean.getUuid() != null) {
                    next2.setUuid(timeMachinePartitionBean.getUuid());
                }
                next2.setEnable(timeMachinePartitionBean.isEnable());
                next2.setStorageLimit(timeMachinePartitionBean.getStorageLimit());
            }
        }
        return this.f65662b;
    }

    /* access modifiers changed from: private */
    /* renamed from: a0 */
    public UsbDeviceListResult E(List<UsbDeviceListEjectParams.UsbEjectParamsBean> list, UsbDevicesEjectResult usbDevicesEjectResult) {
        ArrayList arrayList = new ArrayList();
        if (usbDevicesEjectResult == null || usbDevicesEjectResult.getUsbDeviceEjectErrorList().size() == 0) {
            for (UsbDeviceListEjectParams.UsbEjectParamsBean id2 : list) {
                arrayList.add(id2.getId());
            }
        } else {
            for (UsbDevicesEjectResult.UsbDeviceEjectBean next : usbDevicesEjectResult.getUsbDeviceEjectErrorList()) {
                if (next.getEjectErrorCode() == 0) {
                    arrayList.add(next.getId());
                }
            }
        }
        synchronized (this.f65661a.getUsbDeviceList()) {
            Iterator<UsbDeviceBean> it2 = this.f65661a.getUsbDeviceList().iterator();
            while (it2.hasNext()) {
                if (arrayList.contains(it2.next().getId())) {
                    it2.remove();
                }
            }
        }
        return this.f65661a;
    }

    /* access modifiers changed from: private */
    /* renamed from: b0 */
    public UsbDeviceListResult D(List<String> list, UsbDevicesEjectResult usbDevicesEjectResult) {
        ArrayList arrayList = new ArrayList();
        if (usbDevicesEjectResult == null) {
            arrayList.addAll(list);
        } else {
            for (UsbDevicesEjectResult.UsbDeviceEjectBean next : usbDevicesEjectResult.getUsbDeviceEjectErrorList()) {
                if (next.getEjectErrorCode() == 0) {
                    arrayList.add(next.getId());
                }
            }
        }
        synchronized (this.f65661a.getUsbDeviceList()) {
            Iterator<UsbDeviceBean> it2 = this.f65661a.getUsbDeviceList().iterator();
            while (it2.hasNext()) {
                if (arrayList.contains(it2.next().getId())) {
                    it2.remove();
                }
            }
        }
        return this.f65661a;
    }

    public z<UsbSettingBean> A() {
        return postRequestForGet(r.f56486x7, null, UsbSettingBean.class, new m(this), (g<Throwable>) null, (String) null, this.f65667g).N1();
    }

    public LiveData<k<UsbSettingBean>> B() {
        return this.f65667g;
    }

    public boolean C() {
        return this.mAppDataStoreDAO.f0();
    }

    public void S() {
        this.mAppDataStoreDAO.b1();
    }

    public z<TimeMachineSettingResult> T(TimeMachineParams timeMachineParams) {
        return postRequestForSet(r.f56442t7, timeMachineParams, TimeMachineSettingResult.class, TimeMachineListResult.class, null, (Callable) null, new k(this, timeMachineParams), new l(this), (String) null, this.f65668h).N1();
    }

    public a U(AuthenticationBean authenticationBean) {
        return X(new UsbSettingBean(authenticationBean));
    }

    public a V(UsbServerInfoBean usbServerInfoBean) {
        return postRequestForSet(r.F4, usbServerInfoBean, Boolean.class, UsbServerInfoBean.class, Boolean.TRUE, (Callable) null, new b(this, usbServerInfoBean), new c(this), (String) null, this.f65666f).t0();
    }

    public a W(List<UsbServerInfoBean> list) {
        return X(new UsbSettingBean(list));
    }

    public z<Integer> Y() {
        return postRequestForGet(r.f56453u7, null, ScanTimeBean.class).x0(new f()).N1();
    }

    public z<UsbDevicesEjectResult> r(List<String> list) {
        return postRequestForSet(r.D4, new UsbDevicesEjectParams(list), UsbDevicesEjectResult.class, UsbDeviceListResult.class, new UsbDevicesEjectResult(list), (Callable) null, new n(this, list), (ol.o) null, (String) null, this.f65665e).N1();
    }

    public z<UsbDevicesEjectResult> s(List<UsbDeviceListEjectParams.UsbEjectParamsBean> list) {
        return postRequestForSet(r.f56475w7, new UsbDeviceListEjectParams(list), UsbDevicesEjectResult.class, UsbDeviceListResult.class, new UsbDevicesEjectResult((UsbDeviceListEjectParams.UsbEjectParamsBean[]) list.toArray(new UsbDeviceListEjectParams.UsbEjectParamsBean[0])), (Callable) null, new j(this, list), (ol.o) null, (String) null, this.f65665e).N1();
    }

    public LiveData<k<UsbServerInfoBean>> t() {
        return this.f65666f;
    }

    public LiveData<k<TimeMachineListResult>> u() {
        return this.f65668h;
    }

    public z<TimeMachineListResult> v() {
        return postRequestForGet(r.f56431s7, null, TimeMachineListResult.class, new a(this), (g<Throwable>) null, (String) null, this.f65668h).N1();
    }

    public z<UsbDeviceListResult> w() {
        return postRequestForGet(r.f56464v7, null, UsbDeviceListResult.class, new g(this), (g<Throwable>) null, (String) null, this.f65665e).N1();
    }

    public z<UsbDeviceListResult> x() {
        return postRequestForGet(r.C4, null, UsbDeviceListResult.class, new h(this), (g<Throwable>) null, (String) null, this.f65665e).N1();
    }

    public LiveData<k<UsbDeviceListResult>> y() {
        return this.f65665e;
    }

    public z<UsbServerInfoBean> z() {
        return postRequestForGet(r.E4, null, UsbServerInfoBean.class, new i(this), (g<Throwable>) null, (String) null, this.f65666f).N1();
    }
}
