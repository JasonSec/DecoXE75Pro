package com.tplink.apps.network.tapo.transport.remote.MultiRequest;

import androidx.annotation.Keep;
import com.tplink.apps.network.tapo.TPIoTRequest;
import java.util.List;

@Keep
public class MultiRequestBean {
    private List<TPIoTRequest> requests;

    public List<TPIoTRequest> getRequests() {
        return this.requests;
    }

    public void setRequests(List<TPIoTRequest> list) {
        this.requests = list;
    }
}
