package com.tplink.apps.network.tapo.repository;

import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import com.tplink.apps.network.tapo.b;
import com.tplink.apps.network.tapo.bean.common.IoTDataWrapper;
import com.tplink.apps.network.tapo.bean.common.IoTResult;
import com.tplink.apps.network.tapo.bean.common.LocalIoTBaseDevice;
import com.tplink.apps.network.tapo.bean.common.result.ComponentBean;
import com.tplink.apps.network.tapo.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.apps.network.tapo.bean.quicksetup.params.WirelessScanInfoParams;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupComponentBean;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupInfoResult;
import com.tplink.apps.network.tapo.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.apps.network.tapo.bean.quicksetup.result.WirelessScanInfoResult;
import com.tplink.apps.network.tapo.repository.base.b;
import com.tplink.apps.network.tapo.transport.ble.IoTBLETransportParams;
import com.tplink.apps.network.tapo.transport.http.IoTHTTPTransportParams;
import com.tplink.cloud.define.CloudException;
import com.tplink.tmp.transport.ble.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import ol.o;
import ol.r;

public class i extends b {

    /* renamed from: c  reason: collision with root package name */
    public static final String f44800c = "00008641-0000-1000-8000-00805f9b34fb";

    /* renamed from: d  reason: collision with root package name */
    public static final String f44801d = "00008882-0000-1000-8000-00805f9b34fb";

    /* renamed from: e  reason: collision with root package name */
    public static final String f44802e = "00008883-0000-1000-8000-00805f9b34fb";

    /* renamed from: f  reason: collision with root package name */
    public static final int f44803f = 200;

    /* renamed from: g  reason: collision with root package name */
    public static final String f44804g = "00008926-0000-1000-8000-00805f9b34fb";

    /* renamed from: h  reason: collision with root package name */
    private static final int f44805h = -2;

    /* renamed from: i  reason: collision with root package name */
    private static final String f44806i = "retry_get_data";

    class a implements o<IoTResult<T>, T> {
        a() {
        }

        /* renamed from: a */
        public T apply(IoTResult<T> ioTResult) throws Exception {
            return (LocalIoTBaseDevice) ioTResult.getResult();
        }
    }

    public i(TPIoTDeviceContext tPIoTDeviceContext) {
        super(tPIoTDeviceContext);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean A(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            CloudException cloudException = (CloudException) th2;
            return -2 == cloudException.getErrCode() && f44806i.equals(cloudException.getMsg());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List B(IoTResult ioTResult) throws Exception {
        return n(((QuickSetupComponentResult) ioTResult.getResult()).getComponentList());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ LocalIoTBaseDevice C(IoTResult ioTResult) throws Exception {
        return (LocalIoTBaseDevice) ioTResult.getResult();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ IoTDataWrapper D(LocalIoTBaseDevice localIoTBaseDevice) throws Exception {
        return new IoTDataWrapper(localIoTBaseDevice);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ QuickSetupComponentResult E(IoTResult ioTResult) throws Exception {
        return ioTResult == null ? new QuickSetupComponentResult() : (QuickSetupComponentResult) ioTResult.getResult();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ WirelessScanInfoResult F(IoTResult ioTResult) throws Exception {
        return ioTResult == null ? new WirelessScanInfoResult() : (WirelessScanInfoResult) ioTResult.getResult();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ QuickSetupInfoResult G(IoTResult ioTResult) throws Exception {
        return (QuickSetupInfoResult) ioTResult.getResult();
    }

    private g m(String str, boolean z10) {
        return new g(str, z10 ? "00008926-0000-1000-8000-00805f9b34fb" : "00008641-0000-1000-8000-00805f9b34fb", "00008882-0000-1000-8000-00805f9b34fb", "00008883-0000-1000-8000-00805f9b34fb", 200);
    }

    private List<ComponentBean> n(List<QuickSetupComponentBean> list) {
        ArrayList arrayList = new ArrayList();
        for (QuickSetupComponentBean componentBean : list) {
            arrayList.add(new ComponentBean(componentBean));
        }
        return arrayList;
    }

    private z<List<WirelessScanInfoBean>> r(WirelessScanInfoParams wirelessScanInfoParams) {
        return x(wirelessScanInfoParams).map(new b(new ArrayList(), wirelessScanInfoParams)).retry((r<? super Throwable>) new c());
    }

    private z<WirelessScanInfoResult> x(WirelessScanInfoParams wirelessScanInfoParams) {
        return this.f44793a.w(b.C0382b.f44745q, wirelessScanInfoParams, WirelessScanInfoResult.class).map(new f());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List z(List list, WirelessScanInfoParams wirelessScanInfoParams, WirelessScanInfoResult wirelessScanInfoResult) throws Exception {
        if (wirelessScanInfoResult != null) {
            int sum = wirelessScanInfoResult.getSum();
            if (sum == 0) {
                return new ArrayList();
            }
            if (list.size() >= sum) {
                return list;
            }
            List<WirelessScanInfoBean> apList = wirelessScanInfoResult.getApList();
            if (apList != null && !apList.isEmpty()) {
                list.addAll(apList);
            }
            if (list.size() >= sum) {
                return list;
            }
            wirelessScanInfoParams.setStartIndex(list.size());
            throw new CloudException(-2, f44806i);
        }
        throw new CloudException(-1, "");
    }

    public void H(String str, boolean z10) {
        this.f44793a.o(new IoTBLETransportParams(str));
        this.f44793a.u(m(str, z10));
    }

    public z<QuickSetupInfoResult> I(QuickSetupInfoParams quickSetupInfoParams) {
        return this.f44793a.z("", b.C0382b.f44742n, quickSetupInfoParams, QuickSetupInfoResult.class, 70).map(new e());
    }

    public void o() {
        this.f44793a.m();
    }

    public void p(TPIoTDeviceContext tPIoTDeviceContext, String str, String str2) {
        if (tPIoTDeviceContext != null && tPIoTDeviceContext.isFactoryDefault()) {
            int devicePort = tPIoTDeviceContext.getDevicePort();
            String deviceEncryptType = tPIoTDeviceContext.getDeviceEncryptType();
            this.f44793a.o(new IoTHTTPTransportParams(tPIoTDeviceContext.getDeviceIP(), devicePort, str, str2, tPIoTDeviceContext.getDeviceId(), deviceEncryptType));
        }
    }

    public z<List<WirelessScanInfoBean>> q() {
        return r(new WirelessScanInfoParams(0));
    }

    public z<List<ComponentBean>> s() {
        return this.f44793a.v(b.C0382b.f44740l, QuickSetupComponentResult.class).map(new d(this));
    }

    public z<LocalIoTBaseDevice> t() {
        return this.f44793a.v(b.C0382b.f44730b, LocalIoTBaseDevice.class).map(new g());
    }

    /* access modifiers changed from: protected */
    public <T extends LocalIoTBaseDevice> z<T> u(Class<T> cls) {
        return this.f44793a.v(b.C0382b.f44730b, cls).map(new a());
    }

    public z<IoTDataWrapper<LocalIoTBaseDevice>> v() {
        return t().map(new a()).onErrorReturnItem(new IoTDataWrapper());
    }

    public z<QuickSetupComponentResult> w() {
        return this.f44793a.v(b.C0382b.f44741m, QuickSetupComponentResult.class).map(new h());
    }

    public io.reactivex.a y() {
        return this.f44793a.v(b.C0382b.P, Boolean.class).ignoreElements();
    }
}
