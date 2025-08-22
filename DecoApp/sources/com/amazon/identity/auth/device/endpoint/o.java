package com.amazon.identity.auth.device.endpoint;

import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.map.device.utils.a;
import d2.b;
import org.json.JSONObject;

class o extends r {
    private static final String Q = "com.amazon.identity.auth.device.endpoint.o";

    o(k kVar, String str, String str2) {
        super(kVar, str, str2);
        String str3 = Q;
        a.g(str3, "Creating OauthCodeForTokenResponse appId=" + str);
    }

    public b m(JSONObject jSONObject) throws AuthError {
        b m10 = super.m(jSONObject);
        if (m10 != null) {
            return m10;
        }
        throw new AuthError("JSON response did not contain an AccessAtzToken", AuthError.ERROR_TYPE.ERROR_JSON);
    }

    /* access modifiers changed from: package-private */
    public boolean w(String str, String str2) {
        return false;
    }
}
