package com.tplink.apps.network.kasa.base.devices.common;

import com.google.gson.k;
import com.tplink.apps.network.kasa.util.g;

public class JsonIotRequestExtractor {
    private k j_request;

    public JsonIotRequestExtractor(k kVar) {
        this.j_request = kVar;
    }

    public JsonIotRequestExtractor(String str) {
        if (!g.Z(str)) {
            this.j_request = g.j0(str);
        }
    }

    private void checkSetParentDeviceContext(k kVar) {
        if (kVar != null && !kVar.d0("parentDeviceContext") && kVar.d0("parent")) {
            kVar.Q("parentDeviceContext", kVar.f0("parent").t());
        }
    }

    public k getActorContext() {
        if (this.j_request == null) {
            return null;
        }
        k iotContext = getIotContext();
        if (iotContext != null) {
            if (!iotContext.d0("actorContext")) {
                if (!iotContext.d0("actor")) {
                    return null;
                }
                return iotContext.b0("actor");
            }
        } else if (this.j_request.d0("actorContext")) {
            iotContext = this.j_request;
        } else if (!this.j_request.d0("actor")) {
            return null;
        } else {
            iotContext = this.j_request;
            return iotContext.b0("actor");
        }
        return iotContext.b0("actorContext");
    }

    public k getAdminContext() {
        if (this.j_request == null) {
            return null;
        }
        k iotContext = getIotContext();
        if (iotContext != null) {
            if (!iotContext.d0("adminContext")) {
                if (!iotContext.d0("admin")) {
                    return null;
                }
                return iotContext.b0("admin");
            }
        } else if (this.j_request.d0("admin")) {
            iotContext = this.j_request;
            return iotContext.b0("admin");
        } else if (!this.j_request.d0("adminContext")) {
            return null;
        } else {
            iotContext = this.j_request;
        }
        return iotContext.b0("adminContext");
    }

    public String getCorrelationId() {
        return g.O(this.j_request, "correlationId");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        if (r0.d0(com.tplink.tpm5.component.quicksetup.view.common.c.N) != false) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.gson.k getDeviceContext() {
        /*
            r5 = this;
            com.google.gson.k r0 = r5.j_request
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            com.google.gson.k r0 = r5.getIotContext()
            java.lang.String r2 = "device"
            java.lang.String r3 = "deviceContext"
            if (r0 == 0) goto L_0x001e
            boolean r4 = r0.d0(r3)
            if (r4 == 0) goto L_0x0017
            goto L_0x0028
        L_0x0017:
            boolean r3 = r0.d0(r2)
            if (r3 == 0) goto L_0x003b
            goto L_0x0037
        L_0x001e:
            com.google.gson.k r0 = r5.j_request
            boolean r0 = r0.d0(r3)
            if (r0 == 0) goto L_0x002d
            com.google.gson.k r0 = r5.j_request
        L_0x0028:
            com.google.gson.k r1 = r0.b0(r3)
            goto L_0x003b
        L_0x002d:
            com.google.gson.k r0 = r5.j_request
            boolean r0 = r0.d0(r2)
            if (r0 == 0) goto L_0x003b
            com.google.gson.k r0 = r5.j_request
        L_0x0037:
            com.google.gson.k r1 = r0.b0(r2)
        L_0x003b:
            r5.checkSetParentDeviceContext(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.devices.common.JsonIotRequestExtractor.getDeviceContext():com.google.gson.k");
    }

    public k getIotContext() {
        k kVar = this.j_request;
        if (kVar != null && kVar.d0("iotContext")) {
            return this.j_request.b0("iotContext");
        }
        return null;
    }

    public k getJsonRequest() {
        return this.j_request;
    }

    public String getMethod() {
        return g.O(this.j_request, "method");
    }

    public String getModule() {
        return g.O(this.j_request, "module");
    }

    public String getRequestId() {
        return g.O(this.j_request, "requestId");
    }

    public k getTestContext() {
        k kVar = this.j_request;
        if (kVar == null) {
            return null;
        }
        String str = "testContext";
        if (!kVar.d0(str)) {
            str = "test";
            if (!this.j_request.d0(str)) {
                return null;
            }
        }
        return this.j_request.b0(str);
    }

    public k getUserContext() {
        if (this.j_request == null) {
            return null;
        }
        k iotContext = getIotContext();
        if (iotContext != null) {
            if (!iotContext.d0("userContext")) {
                if (!iotContext.d0("user")) {
                    return null;
                }
                return iotContext.b0("user");
            }
        } else if (this.j_request.d0("user")) {
            iotContext = this.j_request;
            return iotContext.b0("user");
        } else if (!this.j_request.d0("userContext")) {
            return null;
        } else {
            iotContext = this.j_request;
        }
        return iotContext.b0("userContext");
    }
}
