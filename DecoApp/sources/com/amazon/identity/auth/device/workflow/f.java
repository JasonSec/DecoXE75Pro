package com.amazon.identity.auth.device.workflow;

import android.net.Uri;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.map.device.utils.a;
import org.json.JSONException;
import org.json.JSONObject;

public class f {

    /* renamed from: e  reason: collision with root package name */
    private static final String f18012e = "com.amazon.identity.auth.device.workflow.f";

    /* renamed from: f  reason: collision with root package name */
    private static final String f18013f = "workflow_result";

    /* renamed from: g  reason: collision with root package name */
    private static final String f18014g = "error";

    /* renamed from: h  reason: collision with root package name */
    private static final String f18015h = "error_description";

    /* renamed from: i  reason: collision with root package name */
    private static final String f18016i = "error_recoverable";

    /* renamed from: a  reason: collision with root package name */
    private final String f18017a;

    /* renamed from: b  reason: collision with root package name */
    private final String f18018b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f18019c;

    /* renamed from: d  reason: collision with root package name */
    private final JSONObject f18020d;

    public f(Uri uri) {
        this.f18020d = a(uri.getQueryParameter(f18013f));
        this.f18017a = uri.getQueryParameter("error");
        this.f18018b = uri.getQueryParameter("error_description");
        this.f18019c = Boolean.parseBoolean(uri.getQueryParameter(f18016i));
    }

    private JSONObject a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e10) {
            a.d(f18012e, "Caught JSONException while parsing workflow result", e10);
            return null;
        }
    }

    public AuthError b() {
        if (this.f18017a != null && this.f18018b != null) {
            return new AuthError(String.format("error=%s error_description=%s", new Object[]{this.f18017a, this.f18018b}), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        } else if (this.f18020d == null) {
            return new AuthError("Failed to parse workflow response", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        } else {
            return null;
        }
    }

    public JSONObject c() {
        return this.f18020d;
    }

    public boolean d() {
        return b() != null;
    }

    public boolean e() {
        return this.f18019c;
    }
}
