package com.amazon.identity.auth.device.endpoint;

import com.amazon.identity.auth.device.AuthError;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

public class m extends b {
    private JSONObject A;

    public m(k kVar) {
        super(kVar);
    }

    /* access modifiers changed from: protected */
    public void a(JSONObject jSONObject) throws IOException, JSONException, AuthError {
        this.A = jSONObject;
    }

    public JSONObject k() {
        return this.A;
    }
}
