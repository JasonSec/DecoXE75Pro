package com.amazon.identity.auth.device.endpoint;

import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.CodePair;
import com.amazon.identity.auth.map.device.utils.a;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

class i extends b {
    private static final String D = "com.amazon.identity.auth.device.endpoint.i";
    private static final String E = "user_code";
    private static final String F = "device_code";
    private static final String G = "verification_uri";
    private static final String H = "expires_in";
    private static final String I = "interval";
    private JSONObject A;
    private String B;
    private String[] C;

    public i(k kVar, String str, String[] strArr) {
        super(kVar);
        this.B = str;
        this.C = strArr;
    }

    /* access modifiers changed from: protected */
    public void a(JSONObject jSONObject) throws IOException, JSONException, AuthError {
        this.A = jSONObject;
    }

    /* access modifiers changed from: protected */
    public JSONObject b(JSONObject jSONObject) throws JSONException {
        try {
            return super.b(jSONObject);
        } catch (JSONException unused) {
            a.c(D, "No Response type in the response");
            return jSONObject;
        }
    }

    public CodePair k() throws AuthError {
        try {
            String string = this.A.getString(E);
            String string2 = this.A.getString(F);
            String string3 = this.A.getString(G);
            int i10 = this.A.getInt("expires_in");
            int i11 = this.A.getInt(I);
            try {
                URI uri = new URI(string3);
                Date date = new Date();
                return new CodePair(this.B, string, string2, uri, i11, date, new Date(date.getTime() + ((long) (i10 * 1000))), this.C);
            } catch (URISyntaxException unused) {
                a.c(D, "Error converting string to URI, throwing AuthError");
                throw new AuthError("Error converting string to URI", AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
            }
        } catch (JSONException e10) {
            a.d(D, "Error reading JSON response, throwing AuthError", e10);
            throw new AuthError("Error reading JSON response", AuthError.ERROR_TYPE.ERROR_JSON);
        }
    }
}
