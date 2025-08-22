package com.amazon.identity.auth.device.endpoint;

import com.amazon.identity.auth.device.AuthError;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

public class t extends b {
    private static final String B = "oneTimeCode";
    private String A;

    public t(k kVar) {
        super(kVar);
    }

    /* access modifiers changed from: protected */
    public void a(JSONObject jSONObject) throws IOException, JSONException, AuthError {
        l(jSONObject.getString(B));
    }

    /* access modifiers changed from: protected */
    public JSONObject b(JSONObject jSONObject) throws JSONException {
        return jSONObject;
    }

    public String k() {
        return this.A;
    }

    public void l(String str) {
        this.A = str;
    }
}
