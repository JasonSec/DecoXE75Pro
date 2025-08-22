package com.amazon.identity.auth.device.endpoint;

import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.InsufficientScopeAuthError;
import com.amazon.identity.auth.device.InvalidTokenAuthError;
import com.amazon.identity.auth.map.device.utils.a;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

public class v extends b {
    private static final String B = "com.amazon.identity.auth.device.endpoint.v";
    private JSONObject A;

    public v(k kVar) {
        super(kVar);
    }

    private boolean l(String str, String str2) {
        return "insufficient_scope".equals(str);
    }

    private boolean m(String str, String str2) {
        return "invalid_token".equals(str) || ("invalid_request".equals(str) && !TextUtils.isEmpty(str2) && str2.contains(b.f17811y));
    }

    /* access modifiers changed from: protected */
    public void a(JSONObject jSONObject) throws IOException, JSONException, AuthError {
        this.A = jSONObject;
    }

    /* access modifiers changed from: protected */
    public JSONObject b(JSONObject jSONObject) throws JSONException {
        return jSONObject;
    }

    public String f() {
        return "3.0.6";
    }

    /* access modifiers changed from: protected */
    public void h(JSONObject jSONObject) throws AuthError, JSONException {
        String str = null;
        try {
            str = jSONObject.getString("error");
            if (!TextUtils.isEmpty(str)) {
                String string = jSONObject.getString(e.f17508i);
                if (l(str, string)) {
                    String str2 = B;
                    a.l(str2, "Insufficient scope in token in exchange.", "info=" + jSONObject);
                    throw new InsufficientScopeAuthError("Profile request not valid for authorized scopes");
                } else if (m(str, string)) {
                    String str3 = B;
                    a.l(str3, "Invalid Token in exchange.", "info=" + jSONObject);
                    throw new InvalidTokenAuthError("Invalid Token in exchange. " + jSONObject);
                } else {
                    String str4 = B;
                    a.l(str4, "Server error doing authorization exchange.", "info=" + jSONObject);
                    throw new AuthError("Server error doing authorization exchange. " + jSONObject, AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
                }
            }
        } catch (JSONException unused) {
            if (!TextUtils.isEmpty(str)) {
                throw new AuthError("Server Error : " + str, AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
            }
        }
    }

    public JSONObject k() {
        return this.A;
    }
}
