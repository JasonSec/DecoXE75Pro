package com.tplink.apps.network.kasa.base.service;

import com.tplink.apps.network.kasa.base.exceptions.InvalidRequestException;
import com.tplink.apps.network.kasa.base.exceptions.UnsupportedCapabilityException;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import com.tplink.apps.network.kasa.base.response.ResponseHandler;
import com.tplink.apps.network.kasa.util.d;
import com.tplink.apps.network.kasa.util.g;

public abstract class a implements b {
    public a() {
        this(true);
    }

    public a(boolean z10) {
    }

    /* access modifiers changed from: protected */
    public void checkRequired(IOTRequest iOTRequest) {
        checkRequired(iOTRequest, false);
    }

    /* access modifiers changed from: protected */
    public void checkRequired(IOTRequest iOTRequest, boolean z10) {
        if (iOTRequest == null) {
            throw new InvalidRequestException("Invalid request");
        } else if (iOTRequest.getData() == null) {
            throw new InvalidRequestException("data is required");
        } else if (z10 && d.D0(iOTRequest)) {
            throw new UnsupportedCapabilityException("request is not supported for a parent device");
        }
    }

    /* access modifiers changed from: protected */
    public boolean checkRequired(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        if (iOTRequest.getData() != null) {
            return true;
        }
        responseHandler.handle(iOTRequest.clone((Exception) new InvalidRequestException("IOTRequest.data is required")));
        return false;
    }

    public abstract String getModule();

    public abstract IOTResponse invoke(IOTRequest iOTRequest);

    public abstract void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler);

    public abstract void invokeNotThreadPool(IOTRequest iOTRequest, ResponseHandler responseHandler);

    /* access modifiers changed from: protected */
    public boolean isValidRequest(IOTRequest iOTRequest) {
        return !g.Z(iOTRequest.getMethod());
    }

    /* access modifiers changed from: protected */
    public boolean isValidRequest(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        if (!g.Z(iOTRequest.getMethod())) {
            return true;
        }
        responseHandler.handle(iOTRequest.clone((Exception) new InvalidRequestException("Mandatory parameter missing: method")));
        return false;
    }

    /* access modifiers changed from: protected */
    public IOTResponse notSupported(IOTRequest iOTRequest) {
        return notSupported(iOTRequest, iOTRequest.getMethod());
    }

    /* access modifiers changed from: protected */
    public IOTResponse notSupported(IOTRequest iOTRequest, String str) {
        return iOTRequest.clone((Exception) new UnsupportedCapabilityException("Capability: " + str + " is not supported by " + getClass().getCanonicalName()));
    }

    /* access modifiers changed from: protected */
    public void notSupported(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, iOTRequest.getMethod(), responseHandler);
    }

    /* access modifiers changed from: protected */
    public void notSupported(IOTRequest iOTRequest, String str, ResponseHandler responseHandler) {
        responseHandler.handle(iOTRequest.clone((Exception) new UnsupportedCapabilityException("Capability: " + str + " is not supported by " + getClass().getCanonicalName())));
    }

    public void shutdown() {
    }
}
