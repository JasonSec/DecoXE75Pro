package com.tplink.apps.network.tapo.transport.ble;

import com.google.gson.Gson;
import com.google.gson.reflect.a;
import com.tplink.apps.network.tapo.TPIoTRequest;
import com.tplink.apps.network.tapo.TPIoTResponse;
import com.tplink.apps.network.tapo.transport.IoTAbstractTransport;
import com.tplink.tmp.client.e;
import com.tplink.tmp.client.g;
import com.tplink.tmp.client.h;
import io.reactivex.z;
import ol.o;

public class IoTBLETransport extends IoTAbstractTransport {
    private e tmpClient;
    private IoTBLETransportParams tpIoTBLETransportParams;

    public IoTBLETransport(IoTBLETransportParams ioTBLETransportParams) {
        this.tpIoTBLETransportParams = ioTBLETransportParams;
    }

    public e getTmpClient() {
        return this.tmpClient;
    }

    public void onClear() {
        super.onClear();
        this.tpIoTBLETransportParams = null;
        this.tmpClient = null;
    }

    public <P> z<TPIoTResponse> postRequest(TPIoTRequest<P> tPIoTRequest) {
        if (this.tmpClient == null || !isAvailable()) {
            TPIoTResponse tPIoTResponse = new TPIoTResponse();
            tPIoTResponse.setErrorCode(1);
            return z.just(tPIoTResponse);
        }
        return this.tmpClient.l(new g(0, new Gson().A(tPIoTRequest, new a<TPIoTRequest<P>>() {
        }.getType()).getBytes())).map(new o<h, TPIoTResponse>() {
            public TPIoTResponse apply(h hVar) throws Exception {
                TPIoTResponse tPIoTResponse = new TPIoTResponse();
                tPIoTResponse.setErrorCode(hVar.a());
                tPIoTResponse.setErrorMsg(hVar.b());
                if (hVar.c() != null) {
                    tPIoTResponse.setResult(new String(hVar.c()));
                }
                return tPIoTResponse;
            }
        });
    }

    public void setTmpClient(e eVar) {
        this.tmpClient = eVar;
    }

    public void updateTransportParams(IoTBLETransportParams ioTBLETransportParams) {
        this.tpIoTBLETransportParams = ioTBLETransportParams;
    }
}
