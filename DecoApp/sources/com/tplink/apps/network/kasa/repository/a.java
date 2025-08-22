package com.tplink.apps.network.kasa.repository;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.apps.network.kasa.base.common.ContextFactory;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.devices.DeviceFactory;
import com.tplink.apps.network.kasa.base.devices.SmartDevice;
import com.tplink.apps.network.kasa.base.exceptions.IOTRuntimeException;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.protocol.Request;
import com.tplink.apps.network.kasa.base.response.AndroidResponseHandler;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.bean.UserContext;
import com.tplink.apps.network.kasa.bean.UserContextImpl;
import com.tplink.apps.network.kasa.util.g;
import io.reactivex.b0;
import io.reactivex.c0;
import io.reactivex.z;

public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f44250c = "a";

    /* renamed from: a  reason: collision with root package name */
    private DeviceContext f44251a;

    /* renamed from: b  reason: collision with root package name */
    private UserContext f44252b;

    /* renamed from: com.tplink.apps.network.kasa.repository.a$a  reason: collision with other inner class name */
    class C0375a implements c0<IOTResponse> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Request f44253a;

        /* renamed from: com.tplink.apps.network.kasa.repository.a$a$a  reason: collision with other inner class name */
        class C0376a extends AndroidResponseHandler {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b0 f44255a;

            C0376a(b0 b0Var) {
                this.f44255a = b0Var;
            }

            public void onComplete(IOTResponse iOTResponse) {
                String s02 = g.s0(iOTResponse.getData()) == null ? "" : g.s0(iOTResponse.getData());
                td.a.f("postRequest onComplete" + a.this.c().getDeviceModel() + "__deviceId=" + a.this.c().getDeviceId() + "_request:" + C0375a.this.f44253a.getMethod() + "_response:" + s02);
                this.f44255a.onNext(iOTResponse);
                this.f44255a.onComplete();
            }

            public void onException(IOTResponse iOTResponse) {
                if (iOTResponse != null) {
                    td.a.f("postRequest onException code=" + iOTResponse.getErrorCode() + " method = " + iOTResponse.getMethod() + " deviceModel = " + a.this.c().getDeviceModel() + " msg=" + iOTResponse.getMsg());
                    Integer errorCode = iOTResponse.getErrorCode();
                    this.f44255a.onError(new IOTRuntimeException(Integer.valueOf(errorCode != null ? errorCode.intValue() : -10003), iOTResponse.getMsg()));
                    return;
                }
                td.a.f("postRequest onException response is null");
                this.f44255a.onError(new IOTRuntimeException((Integer) -10004, "KasaClient postRequest onException response is null"));
            }

            public void onFailed(IOTResponse iOTResponse) {
                if (iOTResponse != null) {
                    td.a.f("postRequest onFailed code=" + iOTResponse.getErrorCode() + " method = " + iOTResponse.getMethod() + " deviceModel = " + a.this.c().getDeviceModel() + " msg=" + iOTResponse.getMsg());
                    Integer errorCode = iOTResponse.getErrorCode();
                    this.f44255a.onError(new IOTRuntimeException(Integer.valueOf(errorCode != null ? errorCode.intValue() : -10001), iOTResponse.getMsg()));
                    return;
                }
                td.a.f("postRequest onFailed response is null");
                this.f44255a.onError(new IOTRuntimeException((Integer) -10002, "KasaClient postRequest onFailed response is null"));
            }
        }

        C0375a(Request request) {
            this.f44253a = request;
        }

        public void subscribe(b0<IOTResponse> b0Var) throws Exception {
            a.this.g(this.f44253a, new C0376a(b0Var));
        }
    }

    public a() {
    }

    public a(@NonNull DeviceContext deviceContext) {
        e(deviceContext);
    }

    private IOTRequest b(Request request) {
        return IOTRequest.builder().iotContext(ContextFactory.newIOTContext(this.f44252b, c())).request(request).build();
    }

    /* access modifiers changed from: private */
    public DeviceContext c() {
        return this.f44251a;
    }

    private UserContext d(DeviceContext deviceContext) {
        String boundEmail = deviceContext.getBoundEmail();
        String password = deviceContext.getPassword();
        if (deviceContext.getKlap() != null && deviceContext.getKlap().booleanValue()) {
            if (TextUtils.isEmpty(boundEmail)) {
                boundEmail = "kasa@tp-link.net";
            }
            if (TextUtils.isEmpty(password)) {
                password = "kasaSetup";
            }
        }
        return UserContextImpl.builder().email(boundEmail).password(password).accountToken(deviceContext.getDeviceToken()).build();
    }

    private void e(DeviceContext deviceContext) {
        this.f44251a = deviceContext;
        this.f44252b = d(deviceContext);
    }

    public z<IOTResponse> f(Request request) {
        return z.create(new C0375a(request));
    }

    public void g(Request request, AndroidResponseHandler androidResponseHandler) {
        IOTRequest b10 = b(request);
        SmartDevice resolve = DeviceFactory.resolve(b10, c());
        if (resolve == null) {
            td.a.g(f44250c, "Could not resolve smart device");
            androidResponseHandler.onFailed(new IOTResponse(IOTResponseStatus.ERROR, "KasaClient postRequest smartDevice is null"));
            return;
        }
        resolve.invoke(b10, androidResponseHandler);
    }

    public void h(Request request, AndroidResponseHandler androidResponseHandler) {
        IOTRequest b10 = b(request);
        SmartDevice resolve = DeviceFactory.resolve(b10, c());
        if (resolve == null) {
            td.a.g(f44250c, "Could not resolve smart device");
            androidResponseHandler.onFailed(new IOTResponse(IOTResponseStatus.ERROR, "KasaClient postRequest smartDevice is null"));
            return;
        }
        resolve.invokeNotThreadPool(b10, androidResponseHandler);
    }

    public void i(DeviceContext deviceContext) {
        e(deviceContext);
    }
}
