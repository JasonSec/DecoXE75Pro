package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.c;
import com.amazon.identity.auth.device.utils.g;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

class h extends c<i> {
    private static final String H = "com.amazon.identity.auth.device.endpoint.h";
    private static final String I = "/auth/O2/create/codepair";
    private static final String J = "device_code";
    private static final String K = "scope";
    private static final String L = "scope_data";
    private static final String M = "response_type";
    private static final String N = "client_id";
    private final c[] E;
    private final String F;
    private final String G;

    public h(Context context, AppInfo appInfo, c[] cVarArr) {
        super(context, appInfo);
        this.E = cVarArr;
        this.F = appInfo.G();
        this.G = appInfo.u();
    }

    private String B(c cVar) throws JSONException {
        JSONObject jSONObject = new JSONObject(cVar.b());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(cVar.d(), jSONObject);
        return jSONObject2.toString();
    }

    /* access modifiers changed from: protected */
    /* renamed from: A */
    public i a(k kVar) {
        return new i(kVar, this.G, g.c(this.E));
    }

    /* access modifiers changed from: protected */
    public void g() {
        a.g(H, "Executing code pair generation");
    }

    /* access modifiers changed from: protected */
    public String u() {
        return I;
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> w() throws AuthError {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(M, J));
        for (c cVar : this.E) {
            arrayList.add(new Pair("scope", cVar.d()));
            if (!TextUtils.isEmpty(cVar.b())) {
                try {
                    arrayList.add(new Pair(L, B(cVar)));
                } catch (JSONException unused) {
                    a.c(H, "Error create JSON scope data object");
                    throw new AuthError("Error create JSON scope data object", AuthError.ERROR_TYPE.ERROR_JSON);
                }
            }
        }
        arrayList.add(new Pair("client_id", this.F));
        return arrayList;
    }
}
