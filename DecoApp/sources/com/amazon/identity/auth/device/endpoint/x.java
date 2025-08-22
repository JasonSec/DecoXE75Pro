package com.amazon.identity.auth.device.endpoint;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.tplink.tpm5.component.account.cooperation.view.l;
import java.util.HashMap;
import java.util.Map;

public class x {

    /* renamed from: b  reason: collision with root package name */
    public static final String f17858b = "state";

    /* renamed from: a  reason: collision with root package name */
    private final Uri f17859a;

    public x(Uri uri) {
        this.f17859a = uri;
    }

    public Map<String, String> a() throws AuthError {
        String queryParameter = this.f17859a.getQueryParameter("state");
        if (queryParameter != null) {
            HashMap hashMap = new HashMap();
            for (String split : TextUtils.split(queryParameter, l.f58374u)) {
                String[] split2 = TextUtils.split(split, "=");
                if (split2 != null && split2.length == 2) {
                    hashMap.put(split2[0], split2[1]);
                }
            }
            return hashMap;
        }
        throw new AuthError(String.format("Response does not have a state parameter: %s", new Object[]{this.f17859a.toString()}), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
    }
}
