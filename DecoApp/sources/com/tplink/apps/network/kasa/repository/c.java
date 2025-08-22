package com.tplink.apps.network.kasa.repository;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.Protocol;
import com.tplink.apps.network.kasa.base.devices.common.GetDeviceContextRequest;
import com.tplink.apps.network.kasa.base.devices.common.GetDeviceContextResponse;
import com.tplink.apps.network.kasa.base.devices.common.LightDeviceState;
import com.tplink.apps.network.kasa.base.devices.common.LightMode;
import com.tplink.apps.network.kasa.base.devices.common.LightState;
import com.tplink.apps.network.kasa.base.devices.common.SetBrightnessRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetRelayStateRequest;
import com.tplink.apps.network.kasa.base.devices.common.TransitionLightStateRequest;
import com.tplink.apps.network.kasa.base.devices.common.TransitionLightStateResponse;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.IOTResponseStatus;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import io.reactivex.annotations.NonNull;
import io.reactivex.z;
import ol.o;

public class c extends KasaDeviceRepository {

    /* renamed from: c  reason: collision with root package name */
    private static final String f44271c = "c";

    class a implements ol.g<Throwable> {
        a() {
        }

        /* renamed from: a */
        public void accept(Throwable th2) throws Exception {
        }
    }

    class b implements o<IOTResponse, Boolean> {
        b() {
        }

        /* renamed from: a */
        public Boolean apply(@NonNull IOTResponse iOTResponse) throws Exception {
            GetDeviceContextResponse getDeviceContextResponse;
            if (!(iOTResponse == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS || (getDeviceContextResponse = (GetDeviceContextResponse) iOTResponse.getData()) == null)) {
                DeviceContext deviceContext = getDeviceContextResponse.getDeviceContext();
                if (deviceContext instanceof DeviceContextImpl) {
                    DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }

    /* renamed from: com.tplink.apps.network.kasa.repository.c$c  reason: collision with other inner class name */
    class C0378c implements ol.g<Boolean> {
        C0378c() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
        }
    }

    class d implements o<IOTResponse, Boolean> {
        d() {
        }

        /* renamed from: a */
        public Boolean apply(@NonNull IOTResponse iOTResponse) throws Exception {
            return (iOTResponse == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) ? Boolean.FALSE : Boolean.TRUE;
        }
    }

    class e implements ol.g<Throwable> {
        e() {
        }

        /* renamed from: a */
        public void accept(Throwable th2) throws Exception {
        }
    }

    class f implements o<IOTResponse, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DeviceContext f44277a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LightState f44278b;

        f(DeviceContext deviceContext, LightState lightState) {
            this.f44277a = deviceContext;
            this.f44278b = lightState;
        }

        /* renamed from: a */
        public Boolean apply(@NonNull IOTResponse iOTResponse) throws Exception {
            c.this.o(this.f44277a, this.f44278b);
            return Boolean.TRUE;
        }
    }

    class g implements ol.g<Throwable> {
        g() {
        }

        /* renamed from: a */
        public void accept(Throwable th2) throws Exception {
        }
    }

    class h implements o<IOTResponse, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DeviceContext f44281a;

        h(DeviceContext deviceContext) {
            this.f44281a = deviceContext;
        }

        /* renamed from: a */
        public Boolean apply(@NonNull IOTResponse iOTResponse) throws Exception {
            TransitionLightStateResponse transitionLightStateResponse;
            if (!(iOTResponse == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS || (transitionLightStateResponse = (TransitionLightStateResponse) iOTResponse.getData()) == null)) {
                c.this.o(this.f44281a, transitionLightStateResponse.getLightState());
            }
            return Boolean.TRUE;
        }
    }

    public c(DeviceContext deviceContext) {
        super(deviceContext);
    }

    private z<Boolean> f(DeviceContext deviceContext, LightState lightState) {
        return z.just(Boolean.FALSE);
    }

    private boolean g() {
        return true;
    }

    private z<Boolean> l(DeviceContext deviceContext, LightState lightState) {
        ((DeviceContextImpl) deviceContext.clone()).setProtocol(Protocol.UDP);
        SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
        setBrightnessRequest.setBrightness(Integer.valueOf(com.tplink.apps.network.kasa.util.g.D(lightState.getBrightness(), 1)));
        setBrightnessRequest.setTransitionPeriod(lightState.getTransitionPeriod());
        if (lightState.getMode() != null) {
            setBrightnessRequest.setMode(lightState.getMode().getValue());
        }
        return d(setBrightnessRequest).map(new f(deviceContext, lightState)).doOnError(new e()).onErrorReturnItem(Boolean.FALSE);
    }

    private z<Boolean> m(DeviceContext deviceContext, LightState lightState) {
        int saturation;
        ((DeviceContextImpl) deviceContext.clone()).setProtocol(Protocol.UDP);
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        transitionLightStateRequest.setTransitionPeriod(150);
        transitionLightStateRequest.setIgnoreDefault(1);
        transitionLightStateRequest.setRelayState(1);
        if (lightState.getMode() != null) {
            transitionLightStateRequest.setMode(lightState.getMode());
        }
        if (lightState.getBrightness() != null) {
            transitionLightStateRequest.setBrightness(lightState.getBrightness());
        }
        if (lightState.getColorTemperature() == null || lightState.getColorTemperature().intValue() <= 0) {
            if (!(lightState.getHue() == null || lightState.getSaturation() == null)) {
                transitionLightStateRequest.setColorTemperature(0);
                transitionLightStateRequest.setHue(lightState.getHue());
                saturation = lightState.getSaturation();
            }
            return d(transitionLightStateRequest).map(new h(deviceContext)).doOnError(new g()).onErrorReturnItem(Boolean.FALSE);
        }
        transitionLightStateRequest.setColorTemperature(lightState.getColorTemperature());
        transitionLightStateRequest.setHue(0);
        saturation = 0;
        transitionLightStateRequest.setSaturation(saturation);
        return d(transitionLightStateRequest).map(new h(deviceContext)).doOnError(new g()).onErrorReturnItem(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public void o(DeviceContext deviceContext, LightState lightState) {
        LightDeviceState lightDeviceState = (LightDeviceState) com.tplink.apps.network.kasa.util.a.b(deviceContext, LightDeviceState.class);
        if (lightDeviceState != null && lightState != null) {
            lightDeviceState.setLightState(lightState);
        }
    }

    public z<Boolean> h() {
        return n().doOnNext(new C0378c());
    }

    public io.reactivex.a i(boolean z10) {
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z10 ? 1 : 0));
        return d(setRelayStateRequest).ignoreElements();
    }

    public z<Boolean> j(boolean z10) {
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z10 ? 1 : 0));
        return d(setRelayStateRequest).map(new d()).onErrorReturnItem(Boolean.FALSE);
    }

    public z<Boolean> k(DeviceContext deviceContext, LightState lightState) {
        String model;
        if (!(deviceContext == null || lightState == null || (model = deviceContext.getModel()) == null)) {
            if (com.tplink.apps.network.kasa.util.a.e(model)) {
                return l(deviceContext, lightState);
            }
            if (!com.tplink.apps.network.kasa.util.a.c(model)) {
                return m(deviceContext, lightState);
            }
            if (lightState.getRelayState().intValue() == 0) {
                return m(deviceContext, lightState);
            }
            if (com.tplink.apps.network.kasa.util.a.d(lightState)) {
                return f(deviceContext, lightState);
            }
        }
        return z.just(Boolean.FALSE);
    }

    public z<Boolean> n() {
        return d(new GetDeviceContextRequest()).map(new b()).doOnError(new a()).onErrorReturnItem(Boolean.FALSE);
    }
}
