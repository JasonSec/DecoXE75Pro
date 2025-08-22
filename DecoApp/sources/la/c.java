package la;

import com.tplink.apps.network.kasa.base.client.TPDeviceResponse;
import com.tplink.apps.network.kasa.base.client.a;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.tmp.client.e;
import com.tplink.tmp.client.g;
import com.tplink.tmp.client.h;
import io.reactivex.z;
import rd.b;

public class c extends a {

    /* renamed from: d  reason: collision with root package name */
    private final e f48665d;

    public c(IOTRequest iOTRequest, Object obj, String str) {
        super(iOTRequest, obj);
        this.f48665d = d.d(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ TPDeviceResponse d(h hVar) throws Exception {
        return new TPDeviceResponse((IOTResponse) null, (Exception) null, new String(hVar.c()));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ TPDeviceResponse f(Throwable th2) throws Exception {
        return new TPDeviceResponse((IOTResponse) null, new Exception(th2.getMessage()), (String) null);
    }

    public <T> z<TPDeviceResponse> g(T t10) {
        return this.f48665d.l(new g(0, b.a().z(t10).getBytes())).map(new a()).onErrorReturn(new b()).subscribeOn(io.reactivex.schedulers.b.d());
    }

    /* renamed from: h */
    public TPDeviceResponse e() {
        try {
            return g(this.f44091c).blockingFirst(new TPDeviceResponse((IOTResponse) null, new Exception("error"), (String) null));
        } catch (Exception e10) {
            return new TPDeviceResponse((IOTResponse) null, e10, (String) null);
        }
    }
}
