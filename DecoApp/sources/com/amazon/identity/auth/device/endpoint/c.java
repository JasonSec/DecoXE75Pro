package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.endpoint.w;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class c<T extends w> extends f<T> {
    private static final String C = "application/json";
    private static final String D = "Content-Type";

    public c(Context context, AppInfo appInfo) {
        super(context, appInfo);
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> v() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("Content-Type", "application/json"));
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public String z() throws AuthError {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Pair next : this.f17827j) {
                jSONObject.put((String) next.first, next.second);
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            throw new AuthError("Received JSONException while building request", e10, AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
        }
    }
}
