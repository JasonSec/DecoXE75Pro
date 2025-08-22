package com.amazon.identity.auth.device.endpoint;

import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.InvalidGrantAuthError;
import com.amazon.identity.auth.device.InvalidTokenAuthError;
import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import d2.a;
import d2.b;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

class r extends b {
    private static final String E = "com.amazon.identity.auth.device.endpoint.r";
    private static final String F = "x-amzn-RequestId";
    static final String G = "unsupported_grant_type";
    static final String H = "insufficient_scope";
    static final String I = "invalid_token";
    static final String J = "error_description";
    static final String K = "invalid_grant";
    static final String L = "invalid_request";
    static final String M = "access_token";
    static final String N = "invalid_client";
    static final String O = "invalid_scope";
    static final String P = "unauthorized_client";
    private final String A;
    protected a B;
    private b C = null;
    private String D;

    r(k kVar, String str, String str2) {
        super(kVar);
        this.A = str;
        this.D = str2;
    }

    /* access modifiers changed from: protected */
    public void a(JSONObject jSONObject) throws IOException, JSONException, AuthError {
        this.B = l(jSONObject);
        this.C = m(jSONObject);
    }

    /* access modifiers changed from: protected */
    public JSONObject b(JSONObject jSONObject) throws JSONException {
        try {
            return super.b(jSONObject);
        } catch (JSONException unused) {
            com.amazon.identity.auth.map.device.utils.a.q(E, "No Response type in the response");
            return jSONObject;
        }
    }

    public String f() {
        return "3.0.6";
    }

    /* access modifiers changed from: protected */
    public void h(JSONObject jSONObject) throws AuthError {
        String str = null;
        try {
            str = jSONObject.getString("error");
            if (!TextUtils.isEmpty(str)) {
                String string = jSONObject.getString("error_description");
                if (u(str, string)) {
                    String str2 = E;
                    com.amazon.identity.auth.map.device.utils.a.l(str2, "Invalid source authorization in exchange.", "info=" + jSONObject);
                    throw new InvalidGrantAuthError("Invalid source authorization in exchange." + jSONObject);
                } else if (w(str, string)) {
                    r(jSONObject);
                } else if (t(str, string)) {
                    String str3 = E;
                    com.amazon.identity.auth.map.device.utils.a.l(str3, "Invalid Client. ApiKey is invalid ", "info=" + jSONObject);
                    throw new AuthError("Invalid Client. ApiKey is invalid " + jSONObject, AuthError.ERROR_TYPE.ERROR_INVALID_CLIENT);
                } else if (v(str, string) || s(str, string)) {
                    String str4 = E;
                    com.amazon.identity.auth.map.device.utils.a.l(str4, "Invalid Scope. Authorization not valid for the requested scopes ", "info=" + jSONObject);
                    throw new AuthError("Invalid Scope. Authorization not valid for the requested scopes " + jSONObject, AuthError.ERROR_TYPE.ERROR_INVALID_SCOPE);
                } else if (x(str, string)) {
                    String str5 = E;
                    com.amazon.identity.auth.map.device.utils.a.l(str5, "Unauthorized Client.  The authenticated client is not authorized to use this authorization grant type. ", "info=" + jSONObject);
                    throw new AuthError("Unauthorized Client.  The authenticated client is not authorized to use this authorization grant type. " + jSONObject, AuthError.ERROR_TYPE.ERROR_UNAUTHORIZED_CLIENT);
                } else {
                    String str6 = E;
                    com.amazon.identity.auth.map.device.utils.a.l(str6, "Server error doing authorization exchange. ", "info=" + jSONObject);
                    throw new AuthError("Server error doing authorization exchange. " + jSONObject, AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
                }
            }
        } catch (JSONException unused) {
            if (!TextUtils.isEmpty(str)) {
                throw new AuthError("Server Error : " + str, AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
            }
        }
    }

    public com.amazon.identity.auth.map.device.token.b k(String str, long j10) {
        return new a(this.A, this.D, str, j10, (byte[]) null);
    }

    public a l(JSONObject jSONObject) throws AuthError {
        try {
            if (jSONObject.has("access_token")) {
                return (a) k(jSONObject.getString("access_token"), com.amazon.identity.auth.map.device.token.a.e(d(jSONObject)));
            }
            com.amazon.identity.auth.map.device.utils.a.c(E, "Unable to find AccessAtzToken in JSON response, throwing AuthError");
            throw new AuthError("JSON response did not contain an AccessAtzToken", AuthError.ERROR_TYPE.ERROR_JSON);
        } catch (JSONException unused) {
            com.amazon.identity.auth.map.device.utils.a.c(E, "Error reading JSON response, throwing AuthError");
            throw new AuthError("Error reading JSON response", AuthError.ERROR_TYPE.ERROR_JSON);
        }
    }

    public b m(JSONObject jSONObject) throws AuthError {
        String str = E;
        com.amazon.identity.auth.map.device.utils.a.g(str, "Extracting RefreshToken");
        try {
            if (jSONObject.has(b.f17812z)) {
                return new b(o(), this.D, jSONObject.getString(b.f17812z), (byte[]) null);
            }
            com.amazon.identity.auth.map.device.utils.a.c(str, "Unable to find RefreshAtzToken in JSON response");
            return null;
        } catch (JSONException unused) {
            com.amazon.identity.auth.map.device.utils.a.c(E, "Error reading JSON response, throwing AuthError");
            throw new AuthError("Error reading JSON response", AuthError.ERROR_TYPE.ERROR_JSON);
        }
    }

    public a n() {
        return this.B;
    }

    public String o() {
        return this.A;
    }

    public AuthorizationToken[] p() {
        return new AuthorizationToken[]{this.B, this.C};
    }

    public b q() {
        return this.C;
    }

    /* access modifiers changed from: package-private */
    public void r(JSONObject jSONObject) throws InvalidTokenAuthError {
        String str = E;
        com.amazon.identity.auth.map.device.utils.a.l(str, "Invalid Token in exchange.", "info=" + jSONObject);
        throw new InvalidTokenAuthError("Invalid Token in exchange." + jSONObject);
    }

    /* access modifiers changed from: package-private */
    public boolean s(String str, String str2) {
        return H.equals(str);
    }

    /* access modifiers changed from: package-private */
    public boolean t(String str, String str2) {
        return N.equals(str);
    }

    /* access modifiers changed from: package-private */
    public boolean u(String str, String str2) {
        return K.equals(str) || G.equals(str);
    }

    /* access modifiers changed from: package-private */
    public boolean v(String str, String str2) {
        return O.equals(str);
    }

    /* access modifiers changed from: package-private */
    public boolean w(String str, String str2) {
        return I.equals(str) || (L.equals(str) && !TextUtils.isEmpty(str2) && str2.contains("access_token"));
    }

    /* access modifiers changed from: package-private */
    public boolean x(String str, String str2) {
        return P.equals(str);
    }

    public void y(JSONObject jSONObject) throws IOException, JSONException, AuthError {
        a(jSONObject);
    }
}
