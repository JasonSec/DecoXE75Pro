package com.amazon.identity.auth.device.endpoint;

import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.InvalidTokenAuthError;
import com.amazon.identity.auth.device.utils.e;
import com.amazon.identity.auth.map.device.utils.a;
import java.io.IOException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class b implements w {

    /* renamed from: d  reason: collision with root package name */
    private static final String f17790d = "com.amazon.identity.auth.device.endpoint.b";

    /* renamed from: e  reason: collision with root package name */
    private static final String f17791e = "INVALID_TOKEN";

    /* renamed from: f  reason: collision with root package name */
    private static final String f17792f = "message";

    /* renamed from: g  reason: collision with root package name */
    private static final String f17793g = "ServerError";

    /* renamed from: h  reason: collision with root package name */
    private static final String f17794h = "InvalidSourceToken";

    /* renamed from: i  reason: collision with root package name */
    private static final String f17795i = "InvalidToken";

    /* renamed from: j  reason: collision with root package name */
    private static final String f17796j = "code";

    /* renamed from: k  reason: collision with root package name */
    protected static final String f17797k = "error";

    /* renamed from: l  reason: collision with root package name */
    private static final String f17798l = "1";

    /* renamed from: m  reason: collision with root package name */
    private static final String f17799m = "!DOCTYPE html";

    /* renamed from: n  reason: collision with root package name */
    private static final String f17800n = "UTF-8";

    /* renamed from: o  reason: collision with root package name */
    protected static final String f17801o = "force_update";

    /* renamed from: p  reason: collision with root package name */
    protected static final String f17802p = "token";

    /* renamed from: q  reason: collision with root package name */
    protected static final String f17803q = "cookie";

    /* renamed from: r  reason: collision with root package name */
    protected static final String f17804r = "response";

    /* renamed from: s  reason: collision with root package name */
    public static final String f17805s = "request_id";

    /* renamed from: t  reason: collision with root package name */
    private static final String f17806t = "x-amzn-RequestId";

    /* renamed from: u  reason: collision with root package name */
    public static final String f17807u = "Unkown";

    /* renamed from: v  reason: collision with root package name */
    public static final String f17808v = "expires_in";

    /* renamed from: w  reason: collision with root package name */
    public static final String f17809w = "token_expires_in";

    /* renamed from: x  reason: collision with root package name */
    public static final String f17810x = "token_type";

    /* renamed from: y  reason: collision with root package name */
    public static final String f17811y = "access_token";

    /* renamed from: z  reason: collision with root package name */
    public static final String f17812z = "refresh_token";

    /* renamed from: a  reason: collision with root package name */
    private final String f17813a;

    /* renamed from: b  reason: collision with root package name */
    private final int f17814b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, String> f17815c;

    public b(k kVar) {
        this.f17814b = kVar.c();
        this.f17813a = kVar.b();
        this.f17815c = kVar.d();
    }

    /* access modifiers changed from: protected */
    public abstract void a(JSONObject jSONObject) throws IOException, JSONException, AuthError;

    /* access modifiers changed from: protected */
    public JSONObject b(JSONObject jSONObject) throws JSONException {
        return jSONObject.getJSONObject(f17804r);
    }

    public int c() {
        return this.f17814b;
    }

    /* access modifiers changed from: protected */
    public long d(JSONObject jSONObject) {
        long j10;
        try {
            if (jSONObject.has(f17809w)) {
                j10 = jSONObject.getLong(f17809w);
            } else if (jSONObject.has("expires_in")) {
                j10 = jSONObject.getLong("expires_in");
            } else {
                a.q(f17790d, "Unable to find expiration time in JSON response, AccessToken will not expire locally");
                return 0;
            }
            return j10;
        } catch (JSONException unused) {
            a.c(f17790d, "Unable to parse expiration time in JSON response, AccessToken will not expire locally");
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    public JSONObject e() throws JSONException {
        String str = f17790d;
        a.l(str, "Response Extracted", "response=" + this.f17813a);
        JSONObject jSONObject = new JSONObject(this.f17813a);
        JSONObject b10 = b(jSONObject);
        i(jSONObject);
        return b10;
    }

    public String f() {
        return com.amazon.identity.auth.map.device.utils.b.f18112a;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g(org.json.JSONObject r7) throws com.amazon.identity.auth.device.AuthError {
        /*
            r6 = this;
            r0 = 0
            java.lang.String r1 = "force_update"
            java.lang.String r7 = r7.getString(r1)     // Catch:{ JSONException -> 0x0047 }
            if (r7 == 0) goto L_0x0051
            java.lang.String r1 = "1"
            boolean r1 = r7.equals(r1)     // Catch:{ JSONException -> 0x0045 }
            if (r1 != 0) goto L_0x0012
            goto L_0x0051
        L_0x0012:
            java.lang.String r1 = r6.f()     // Catch:{ JSONException -> 0x0045 }
            java.lang.String r2 = f17790d     // Catch:{ JSONException -> 0x0045 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0045 }
            r3.<init>()     // Catch:{ JSONException -> 0x0045 }
            java.lang.String r4 = "Force update requested ver:"
            r3.append(r4)     // Catch:{ JSONException -> 0x0045 }
            r3.append(r1)     // Catch:{ JSONException -> 0x0045 }
            java.lang.String r3 = r3.toString()     // Catch:{ JSONException -> 0x0045 }
            com.amazon.identity.auth.map.device.utils.a.c(r2, r3)     // Catch:{ JSONException -> 0x0045 }
            com.amazon.identity.auth.device.AuthError r2 = new com.amazon.identity.auth.device.AuthError     // Catch:{ JSONException -> 0x0045 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0045 }
            r3.<init>()     // Catch:{ JSONException -> 0x0045 }
            java.lang.String r4 = "Server denied request, requested Force Update ver:"
            r3.append(r4)     // Catch:{ JSONException -> 0x0045 }
            r3.append(r1)     // Catch:{ JSONException -> 0x0045 }
            java.lang.String r1 = r3.toString()     // Catch:{ JSONException -> 0x0045 }
            com.amazon.identity.auth.device.AuthError$ERROR_TYPE r3 = com.amazon.identity.auth.device.AuthError.ERROR_TYPE.ERROR_FORCE_UPDATE     // Catch:{ JSONException -> 0x0045 }
            r2.<init>(r1, r0, r3)     // Catch:{ JSONException -> 0x0045 }
            throw r2     // Catch:{ JSONException -> 0x0045 }
        L_0x0045:
            r0 = move-exception
            goto L_0x004b
        L_0x0047:
            r7 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L_0x004b:
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L_0x0052
        L_0x0051:
            return
        L_0x0052:
            java.lang.String r7 = f17790d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "JSON exception parsing force update response:"
            r1.append(r2)
            java.lang.String r2 = r0.toString()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.amazon.identity.auth.map.device.utils.a.c(r7, r1)
            com.amazon.identity.auth.device.AuthError r7 = new com.amazon.identity.auth.device.AuthError
            java.lang.String r1 = r0.getMessage()
            com.amazon.identity.auth.device.AuthError$ERROR_TYPE r2 = com.amazon.identity.auth.device.AuthError.ERROR_TYPE.ERROR_JSON
            r7.<init>(r1, r0, r2)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.endpoint.b.g(org.json.JSONObject):void");
    }

    /* access modifiers changed from: protected */
    public void h(JSONObject jSONObject) throws AuthError, JSONException {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("error");
            String string = jSONObject2.getString("code");
            if (f17793g.equalsIgnoreCase(string)) {
                if (jSONObject2.getString("message").startsWith(f17791e)) {
                    throw new InvalidTokenAuthError("Invalid Exchange parameter - SERVER_ERROR.");
                }
            } else if (f17794h.equalsIgnoreCase(string)) {
                throw new InvalidTokenAuthError("Invalid Source Token in exchange parameter");
            } else if (f17795i.equals(string)) {
                throw new InvalidTokenAuthError("Token used is invalid.");
            } else if (e.c(this.f17814b)) {
                string = "500 error (status=" + c() + ")" + string;
            }
            j(string);
        } catch (JSONException e10) {
            if (0 != 0) {
                throw new AuthError("JSON exception parsing json error response:", e10, AuthError.ERROR_TYPE.ERROR_JSON);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void i(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString(f17805s);
            String str = f17790d;
            a.g(str, "ExchangeResponse requestId from response body: " + string);
        } catch (JSONException unused) {
            a.q(f17790d, "No RequestId in JSON response");
        }
        String str2 = f17790d;
        a.g(str2, "ExchangeResponse requestId from response header: " + this.f17815c.get(f17806t));
    }

    public void j(String str) throws AuthError {
        String format = String.format("Error code: %s Server response: %s", new Object[]{str, this.f17813a});
        throw new AuthError("Server Error : " + format, AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
    }

    public void parse() throws AuthError {
        try {
            if (e.c(this.f17814b)) {
                String str = "500 error (status=" + c() + ")";
            }
            JSONObject e10 = e();
            h(e10);
            a(e10);
            g(e10);
        } catch (JSONException e11) {
            if (TextUtils.isEmpty(this.f17813a) || !this.f17813a.contains(f17799m)) {
                String str2 = f17790d;
                a.q(str2, "JSON exception parsing " + "" + " response:" + e11.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("JSON exception html = ");
                sb2.append(this.f17813a);
                a.q(str2, sb2.toString());
                throw new AuthError(e11.getMessage(), e11, AuthError.ERROR_TYPE.ERROR_JSON);
            }
            a.c(f17790d, "Server sending back default error page - BAD request");
            throw new AuthError("Server sending back default error page - BAD request", e11, AuthError.ERROR_TYPE.ERROR_JSON);
        } catch (IOException e12) {
            a.c(f17790d, "Exception accessing " + "" + " response:" + e12.toString());
            throw new AuthError(e12.getMessage(), e12, AuthError.ERROR_TYPE.ERROR_COM);
        }
    }
}
