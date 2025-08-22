package com.amazon.identity.auth.device.workflow;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.a;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.authorization.s;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.endpoint.t;
import com.amazon.identity.auth.device.endpoint.y;
import com.amazon.identity.auth.device.interactive.e;
import com.amazon.identity.auth.device.utils.LWAConstants;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

class d extends a {

    /* renamed from: i  reason: collision with root package name */
    private static final String f18002i = "com.amazon.identity.auth.device.workflow.d";

    /* renamed from: j  reason: collision with root package name */
    private static final String f18003j = "rpContext";

    /* renamed from: k  reason: collision with root package name */
    private static final String f18004k = "code";

    /* renamed from: l  reason: collision with root package name */
    private static final String f18005l = "redirect_uri";

    /* renamed from: d  reason: collision with root package name */
    private final com.amazon.identity.auth.device.appid.d f18006d = new com.amazon.identity.auth.device.appid.d();

    /* renamed from: e  reason: collision with root package name */
    private final String f18007e;

    /* renamed from: f  reason: collision with root package name */
    private final g f18008f;

    /* renamed from: g  reason: collision with root package name */
    private final int f18009g;

    /* renamed from: h  reason: collision with root package name */
    private final y f18010h;

    public d(e<?, ?, ?, ?> eVar, String str, g gVar, int i10, y yVar) throws AuthError {
        super(eVar);
        gVar.a(str);
        this.f18007e = str;
        this.f18008f = gVar;
        this.f18009g = i10;
        this.f18010h = yVar;
    }

    private AppInfo j(Context context) {
        return this.f18006d.l(context.getPackageName(), context);
    }

    private String k(Context context) throws IOException, AuthError {
        Bundle bundle = new Bundle();
        bundle.putInt(AuthzConstants.BUNDLE_KEY.MINIMUM_TOKEN_LIFETIME.val, this.f18009g);
        String f10 = s.f(context, context.getPackageName(), this.f18008f.c(), this.f18006d.l(context.getPackageName(), context), bundle);
        if (f10 != null) {
            return ((t) this.f18010h.b(new com.amazon.identity.auth.device.endpoint.s(context, this.f18008f.b(), f10, j(context)), context)).k();
        }
        throw new AuthError("Could not find token for scopes required to open workflow", AuthError.ERROR_TYPE.ERROR_MISSING_TOKEN_FOR_REQUIRED_SCOPES);
    }

    private String l(Context context) {
        return this.f18006d.q(context);
    }

    private String m(Context context) throws JSONException, IOException, AuthError {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", k(context));
        jSONObject.put(f18005l, l(context));
        jSONObject.put("state", n());
        return jSONObject.toString();
    }

    private String n() throws JSONException {
        return String.format("%s=%s&%s=%s", new Object[]{"clientRequestId", this.f17351b, LWAConstants.f17943b, this.f17350a.h()});
    }

    public int c() {
        return 2;
    }

    public String f(Context context) throws AuthError {
        try {
            return Uri.parse(this.f18007e).buildUpon().appendQueryParameter(f18003j, m(context)).build().toString();
        } catch (JSONException e10) {
            throw new AuthError("Error while generating workflow URL", e10, AuthError.ERROR_TYPE.ERROR_UNKNOWN);
        } catch (IOException e11) {
            throw new AuthError("Error communicating with server", e11, AuthError.ERROR_TYPE.ERROR_IO);
        }
    }

    public boolean g(Uri uri, Context context) {
        String str = f18002i;
        com.amazon.identity.auth.map.device.utils.a.l(str, "Received response from workflow", "response=" + uri.toString());
        f fVar = new f(uri);
        if (!fVar.d() || !fVar.e()) {
            this.f17350a.g(context, b(), uri);
            return true;
        }
        com.amazon.identity.auth.map.device.utils.a.a(str, "Workflow response is a recoverable error. Retrying.");
        return false;
    }
}
