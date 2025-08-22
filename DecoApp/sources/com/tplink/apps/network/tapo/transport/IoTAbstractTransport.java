package com.tplink.apps.network.tapo.transport;

import com.tplink.apps.network.tapo.TPIoTRequest;
import com.tplink.apps.network.tapo.TPIoTResponse;
import com.tplink.apps.network.tapo.exception.IoTTransportException;
import io.reactivex.z;

public abstract class IoTAbstractTransport {
    protected boolean available;

    public boolean isAvailable() {
        return this.available;
    }

    public void onClear() {
    }

    public abstract <T> z<TPIoTResponse> postRequest(TPIoTRequest<T> tPIoTRequest) throws IoTTransportException;

    public void setAvailable(boolean z10) {
        this.available = z10;
    }
}
