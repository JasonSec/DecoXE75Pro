package com.tplink.libtpnetwork.utils;

import com.tplink.apps.network.tapo.TPIoTResponse;
import com.tplink.apps.network.tapo.bean.common.IoTResult;
import com.tplink.apps.network.tapo.exception.IoTException;
import com.tplink.cloud.define.CloudException;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import io.reactivex.e0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.f0;
import io.reactivex.z;
import java.lang.reflect.Type;
import ob.a;
import rd.b;

public class j {
    private j() {
    }

    public static <T> f0<T, T> g() {
        return new g();
    }

    public static boolean h(int i10) {
        if (i10 == -23029 || i10 == -23003 || i10 == -20684 || i10 == -20681 || i10 == -20661 || i10 == -20651 || i10 == -20615 || i10 == -20607 || i10 == -20004 || i10 == -10306) {
            return true;
        }
        switch (i10) {
            case a.b.f49563s1:
            case a.b.E0:
            case -20675:
                return true;
            default:
                switch (i10) {
                    case -20602:
                    case -20601:
                    case -20600:
                        return true;
                    default:
                        switch (i10) {
                            case -20202:
                            case -20201:
                            case -20200:
                                return true;
                            default:
                                return false;
                        }
                }
        }
    }

    public static boolean i(Throwable th2) {
        if (!(th2 instanceof CloudException)) {
            return false;
        }
        return h(((CloudException) th2).getErrCode());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 j(Throwable th2) throws Exception {
        if (th2 instanceof CompositeException) {
            Throwable cause = th2.getCause() != null ? th2.getCause().getCause() : null;
            if (cause != null) {
                th2 = cause;
            }
        } else if ((th2 instanceof RuntimeException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        return z.error(th2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean m(TPIoTResponse tPIoTResponse) throws Exception {
        if (tPIoTResponse.getErrorCode() == 0) {
            return true;
        }
        throw new TPGeneralNetworkException(tPIoTResponse.getErrorCode(), tPIoTResponse.getErrorMsg());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ IoTResult n(Class cls, TPIoTResponse tPIoTResponse) throws Exception {
        rd.a aVar = new rd.a(IoTResult.class, new Class[]{cls}, (Type) null);
        IoTResult ioTResult = (IoTResult) b.a().o(tPIoTResponse.getResult(), aVar);
        if (ioTResult == null) {
            ioTResult = new IoTResult();
        }
        if (ioTResult.getErrCode() == 0) {
            return ioTResult;
        }
        throw new IoTException(ioTResult.getErrCode(), ioTResult.getMsg());
    }

    public static <T> f0<TPIoTResponse, IoTResult<T>> p(Class<T> cls) {
        return new f(cls);
    }
}
