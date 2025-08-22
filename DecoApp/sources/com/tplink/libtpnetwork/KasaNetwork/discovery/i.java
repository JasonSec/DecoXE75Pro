package com.tplink.libtpnetwork.KasaNetwork.discovery;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.k;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.DeviceType;
import com.tplink.apps.network.kasa.base.devices.DeviceFactory;
import com.tplink.apps.network.kasa.base.devices.SmartDevice;
import com.tplink.apps.network.kasa.base.devices.common.GetBleSysteminfoRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetSystemInfoResponse;
import com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlugUtils;
import com.tplink.apps.network.kasa.base.exceptions.UnknownDeviceException;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tdp.bean.TDPIoTDevice;
import com.tplink.tmp.client.e;
import com.tplink.tmp.client.h;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mb.d;
import oa.c;
import ol.g;

public class i {

    /* renamed from: d  reason: collision with root package name */
    private static final int f55956d = 2;

    /* renamed from: e  reason: collision with root package name */
    private static final int f55957e = 300;

    /* renamed from: f  reason: collision with root package name */
    private static final int f55958f = 1800;

    /* renamed from: g  reason: collision with root package name */
    public static final String f55959g = "kasa@tp-link.net";

    /* renamed from: h  reason: collision with root package name */
    public static final String f55960h = "kasaSetup";

    /* renamed from: a  reason: collision with root package name */
    private final com.tplink.apps.network.kasa.discovery.udp.a f55961a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f55962b = false;

    /* renamed from: c  reason: collision with root package name */
    private Context f55963c;

    class a implements g<GetSystemInfoResponse> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TDPIoTDevice f55964a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SmartDevice f55965b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f55966c;

        a(TDPIoTDevice tDPIoTDevice, SmartDevice smartDevice, c cVar) {
            this.f55964a = tDPIoTDevice;
            this.f55965b = smartDevice;
            this.f55966c = cVar;
        }

        /* renamed from: a */
        public void accept(GetSystemInfoResponse getSystemInfoResponse) throws Exception {
            i.this.n(this.f55964a, getSystemInfoResponse, this.f55965b, this.f55966c);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f55968a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.apps.network.kasa.base.common.DeviceType[] r0 = com.tplink.apps.network.kasa.base.common.DeviceType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f55968a = r0
                com.tplink.apps.network.kasa.base.common.DeviceType r1 = com.tplink.apps.network.kasa.base.common.DeviceType.SMART_DIMMER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f55968a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.network.kasa.base.common.DeviceType r1 = com.tplink.apps.network.kasa.base.common.DeviceType.SMART_PLUG     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.KasaNetwork.discovery.i.b.<clinit>():void");
        }
    }

    public i(Application application) {
        this.f55961a = new com.tplink.apps.network.kasa.discovery.udp.a(application);
        this.f55963c = application;
    }

    private <T, R> z<h> A(e eVar, String str, Class<R> cls) {
        return eVar.l(new com.tplink.tmp.client.g(0, str.getBytes())).subscribeOn(io.reactivex.schedulers.b.d());
    }

    private GetSystemInfoResponse g(String str, String str2) {
        return TPSmartPlugUtils.convert(TPSmartPlugUtils.getTPSmartPlugResponse(str).system.get_sysinfo, str2);
    }

    private void k(String str, GetSystemInfoResponse getSystemInfoResponse, SmartDevice smartDevice, c cVar, String str2) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) getSystemInfoResponse.getDeviceContext();
        deviceContextImpl.setDeviceCategory(smartDevice.getDeviceCategory());
        Boolean bool = Boolean.TRUE;
        deviceContextImpl.setIsLocal(bool);
        deviceContextImpl.setBleAddress(str);
        deviceContextImpl.setKlap(bool);
        deviceContextImpl.setIsSupportIntLocation(Boolean.valueOf(TextUtils.isEmpty(str2) || TPSmartPlugUtils.NOT_SUPPORT_FLOATING.equals(str2)));
        if (cVar.c() != null) {
            List<DeviceContext> childDevices = deviceContextImpl.getChildDevices();
            if (childDevices != null && !childDevices.isEmpty()) {
                deviceContextImpl.setIsParent(bool);
                Iterator<DeviceContext> it2 = childDevices.iterator();
                while (it2.hasNext()) {
                    DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) it2.next();
                    deviceContextImpl2.setDeviceCategory(smartDevice.getDeviceCategory());
                    deviceContextImpl2.setBleAddress(str);
                    deviceContextImpl2.setKlap(Boolean.TRUE);
                    cVar.c().a(deviceContextImpl2);
                }
            }
            cVar.c().a(deviceContextImpl);
        }
    }

    private void l(boolean z10, byte[] bArr, c cVar) {
        k h10 = z10 ? com.tplink.apps.network.kasa.discovery.common.b.h(bArr) : com.tplink.apps.network.kasa.util.g.j0(new String(bArr).replaceAll("\t|\n", ""));
        h10.W("ipAddress", this.f55961a.e());
        td.a.c("udp find kasa device , postRequest " + h10);
        String j10 = com.tplink.apps.network.kasa.discovery.common.b.j(h10);
        String l10 = com.tplink.apps.network.kasa.discovery.common.b.l(h10);
        String k10 = com.tplink.apps.network.kasa.discovery.common.b.k(h10);
        if (j10 != null) {
            j10 = com.tplink.apps.network.kasa.discovery.common.b.b(j10);
        }
        if (l10 != null) {
            l10 = com.tplink.apps.network.kasa.discovery.common.b.a(l10, k10);
        }
        String iVar = h10.toString();
        boolean z11 = iVar.contains("longitude_i") || !iVar.contains("longitude");
        if (j10 != null) {
            try {
                SmartDevice resolve = DeviceFactory.resolve(j10, l10);
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) resolve.getDeviceContext(h10.toString());
                if (deviceContextImpl == null) {
                    deviceContextImpl = new DeviceContextImpl();
                }
                deviceContextImpl.setDeviceCategory(resolve.getDeviceCategory());
                deviceContextImpl.setIPAddress(this.f55961a.e());
                deviceContextImpl.setIsSupportIntLocation(Boolean.valueOf(z11));
                if (cVar.c() != null) {
                    m(deviceContextImpl, resolve, cVar);
                    cVar.c().a(deviceContextImpl);
                }
            } catch (UnknownDeviceException e10) {
                td.a.b(e10);
            }
        }
    }

    private void m(DeviceContextImpl deviceContextImpl, SmartDevice smartDevice, c cVar) {
        List<DeviceContext> childDevices = deviceContextImpl.getChildDevices();
        if (childDevices != null && !childDevices.isEmpty()) {
            deviceContextImpl.setIsParent(Boolean.TRUE);
            Iterator<DeviceContext> it2 = childDevices.iterator();
            while (it2.hasNext()) {
                DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) it2.next();
                deviceContextImpl2.setDeviceCategory(smartDevice.getDeviceCategory());
                deviceContextImpl2.setIPAddress(this.f55961a.e());
                cVar.c().a(deviceContextImpl2);
            }
        }
    }

    /* access modifiers changed from: private */
    public void n(TDPIoTDevice tDPIoTDevice, GetSystemInfoResponse getSystemInfoResponse, SmartDevice smartDevice, c cVar) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) getSystemInfoResponse.getDeviceContext();
        deviceContextImpl.setDeviceCategory(smartDevice.getDeviceCategory());
        Boolean bool = Boolean.TRUE;
        deviceContextImpl.setIsLocal(bool);
        deviceContextImpl.setIPAddress(tDPIoTDevice.getIp());
        deviceContextImpl.setKlap(bool);
        deviceContextImpl.setKlapVer(tDPIoTDevice.getKlapVersion());
        deviceContextImpl.setANS(Boolean.valueOf(tDPIoTDevice.getANS()));
        if (cVar.c() != null) {
            List<DeviceContext> childDevices = deviceContextImpl.getChildDevices();
            if (childDevices != null && !childDevices.isEmpty()) {
                deviceContextImpl.setIsParent(bool);
                Iterator<DeviceContext> it2 = childDevices.iterator();
                while (it2.hasNext()) {
                    DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) it2.next();
                    deviceContextImpl2.setDeviceCategory(smartDevice.getDeviceCategory());
                    deviceContextImpl2.setIPAddress(tDPIoTDevice.getIp());
                    deviceContextImpl2.setKlap(Boolean.TRUE);
                    deviceContextImpl2.setKlapVer(tDPIoTDevice.getKlapVersion());
                    deviceContextImpl2.setANS(Boolean.valueOf(tDPIoTDevice.getANS()));
                }
            }
            cVar.c().a(deviceContextImpl);
        }
    }

    private String o(DeviceType deviceType) {
        return (DeviceType.SMART_DIMMER == deviceType || DeviceType.SMART_PLUG == deviceType) ? TPSmartPlugUtils.NOT_SUPPORT_FLOATING : "";
    }

    private GetSystemInfoResponse p(String str, String str2) {
        return TPSmartPlugUtils.convert(TPSmartPlugUtils.getTPSmartPlugResponse(str).system.get_sysinfo, str2);
    }

    private void q(DeviceContext deviceContext, TDPIoTDevice tDPIoTDevice, SmartDevice smartDevice, c cVar) {
        new com.tplink.apps.network.kasa.repository.b(deviceContext).l().doOnNext(new a(tDPIoTDevice, smartDevice, cVar)).subscribe();
    }

    /* access modifiers changed from: private */
    /* renamed from: r */
    public void y(TDPIoTDevice tDPIoTDevice, c cVar) {
        if (tDPIoTDevice != null && cVar != null) {
            String deviceType = tDPIoTDevice.getDeviceType();
            String deviceModel = tDPIoTDevice.getDeviceModel();
            if (deviceType != null) {
                deviceType = com.tplink.apps.network.kasa.discovery.common.b.b(deviceType);
            }
            if (deviceModel != null) {
                deviceModel = com.tplink.apps.network.kasa.discovery.common.b.a(deviceModel, tDPIoTDevice.getHardwareVersion());
            }
            if (deviceType != null) {
                try {
                    String owner = tDPIoTDevice.getOwner();
                    String email = cVar.e() == null ? null : cVar.e().getEmail();
                    d o10 = AppCloudNetworkService.o();
                    if (!(email != null || o10 == null || o10.d() == null || o10.d().getCloudUserName() == null)) {
                        email = o10.d().getCloudUserName();
                    }
                    String str = "";
                    if (!(o10 == null || o10.d() == null || o10.d().getCloudUserName() == null)) {
                        str = o10.d().getPassword();
                    }
                    boolean isEmpty = TextUtils.isEmpty(owner);
                    boolean isEmpty2 = TextUtils.isEmpty(email);
                    if (isEmpty || isEmpty2 || owner.equalsIgnoreCase(com.tplink.apps.network.kasa.util.g.Q(email))) {
                        if (isEmpty) {
                            email = "kasa@tp-link.net";
                            str = "kasaSetup";
                        }
                        DeviceContextImpl iPAddress = DeviceContextImpl.builder().deviceId(tDPIoTDevice.getDeviceId()).build().setBoundEmail(email).setPassword(str).setIPAddress(tDPIoTDevice.getIp());
                        Boolean bool = Boolean.TRUE;
                        DeviceContextImpl model = iPAddress.setIsLocal(bool).setKlapVer(tDPIoTDevice.getKlapVersion()).setKlap(bool).setDeviceType(deviceType).setModel(deviceModel);
                        td.a.c("tdp find kasa device , postRequest model = " + deviceModel);
                        q(model, tDPIoTDevice, DeviceFactory.resolve(deviceType, deviceModel), cVar);
                    }
                } catch (Exception e10) {
                    td.a.c("IoTDeviceDiscovery" + e10);
                }
            }
        }
    }

    private e s(String str) {
        return la.d.d(str);
    }

    private void t(c cVar, String str, String str2, String str3) {
        DeviceType fromValue = DeviceType.fromValue(str3);
        String o10 = o(fromValue);
        GetSystemInfoResponse p10 = b.f55968a[fromValue.ordinal()] != 1 ? p(str2, o10) : g(str2, o10);
        String type = p10.getType();
        String model = p10.getModel();
        if (type != null) {
            type = com.tplink.apps.network.kasa.discovery.common.b.b(type);
        }
        if (model != null) {
            model = com.tplink.apps.network.kasa.discovery.common.b.a(model, p10.getHardwareVersion());
        }
        k(str, p10, DeviceFactory.resolve(type, model), cVar, o10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(c cVar, String str, String str2, h hVar) throws Exception {
        if (hVar.a() == 0) {
            t(cVar, str, new String(hVar.c()), str2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(io.reactivex.disposables.b bVar) throws Exception {
        this.f55962b = true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean x(TDPIoTDevice tDPIoTDevice) throws Exception {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setModel(tDPIoTDevice.getDeviceModel());
        deviceContextImpl.setHardwareVersion(tDPIoTDevice.getHardwareVersion());
        deviceContextImpl.setDeviceType(tDPIoTDevice.getDeviceType());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f55962b = false;
    }

    public void B(c cVar) {
        if (!this.f55962b) {
            TDPNetworkService.f44820a.N0(this.f55963c, 2, 300, f55958f).map(new c()).defaultIfEmpty(new ArrayList()).onErrorReturnItem(new ArrayList()).takeLast(1).doOnSubscribe(new d(this)).flatMap(new e()).filter(new f()).doOnNext(new g(this, cVar)).doFinally(new h(this)).subscribe();
        }
    }

    public void i(c cVar, String str, String str2) {
        A(s(str), rd.b.a().z(new GetBleSysteminfoRequest(new GetBleSysteminfoRequest.System(new GetBleSysteminfoRequest.System.GetSysInfo()), new GetBleSysteminfoRequest.Context("00008926-0000-1000-8000-00805f9b34fb"))), GetSystemInfoResponse.class).doOnNext(new a(this, cVar, str, str2)).doOnError(new b(cVar)).subscribe();
    }

    public void j(c cVar, byte[] bArr, int i10, String str, int i11, boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            this.f55961a.h();
            this.f55961a.c(bArr, i10, str);
            while (true) {
                byte[] i12 = this.f55961a.i(500);
                if (i12 != null && i12.length > 0) {
                    l(z10, i12, cVar);
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                if (i12 == null && currentTimeMillis2 >= (((long) i11) + currentTimeMillis) - 1) {
                    break;
                }
            }
        } catch (Exception e10) {
            td.a.c("IoTDeviceDiscovery" + e10);
        } catch (Throwable th2) {
            this.f55961a.d();
            throw th2;
        }
        this.f55961a.d();
        long currentTimeMillis3 = (currentTimeMillis + ((long) i11)) - System.currentTimeMillis();
        if (currentTimeMillis3 > 0) {
            try {
                td.a.c("sleeping for: " + currentTimeMillis3);
                Thread.sleep(currentTimeMillis3);
            } catch (InterruptedException e11) {
                td.a.b(e11);
            }
        }
    }
}
