package jd;

import android.app.Application;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tdp.bean.TDPIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.common.ALIoTDevice;
import io.reactivex.z;
import xd.b;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final TDPNetworkService f67064a = TDPNetworkService.f44820a;

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean e(String str, String str2, TDPIoTDevice tDPIoTDevice) throws Exception {
        return b.i(str) ? !b.i(tDPIoTDevice.getDeviceId()) && tDPIoTDevice.isFactoryDefault() && (b.i(str2) || str2.equals(tDPIoTDevice.getDeviceType())) : str.equalsIgnoreCase(tDPIoTDevice.getDeviceId()) && !tDPIoTDevice.isFactoryDefault();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean f(String str, String str2, TDPIoTDevice tDPIoTDevice) throws Exception {
        return b.i(str) ? !b.i(tDPIoTDevice.getDeviceId()) && tDPIoTDevice.isFactoryDefault() && (b.i(str2) || str2.equals(tDPIoTDevice.getDeviceType())) : str.equalsIgnoreCase(tDPIoTDevice.getDeviceId()) && !tDPIoTDevice.isFactoryDefault();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ a h(TDPIoTDevice tDPIoTDevice) throws Exception {
        return new a(true, new TPIoTDeviceContext(AppCloudNetworkService.o(), new ALIoTDevice(tDPIoTDevice)));
    }

    public static z<TDPIoTDevice> i(Application application, String str, int i10, String str2, String str3) {
        return f67064a.R0(application, str, i10).takeUntil(new c(str2, str3)).filter(new d(str2, str3)).doOnNext(new e());
    }

    public static z<a> j(Application application, String str, int i10, String str2, String str3) {
        return i(application, str, i10, str2, str3).map(new b()).defaultIfEmpty(new a());
    }

    public static void k() {
        f67064a.N1();
    }
}
