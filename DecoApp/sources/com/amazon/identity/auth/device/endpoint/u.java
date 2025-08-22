package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.ArrayList;
import java.util.List;

public class u extends e<v> {
    private static final String E = "com.amazon.identity.auth.device.endpoint.u";
    private static final String F = "/user/profile";
    private static final String G = "Bearer ";
    private static final String H = "Authorization";
    protected static final String I = "api-sandbox.integ";
    protected static final String J = "api.sandbox";
    protected static final String K = "api.sandbox";
    private String C;
    private boolean D;

    public u(Bundle bundle, String str, Context context, AppInfo appInfo) {
        super(context, appInfo);
        this.C = str;
        if (bundle != null) {
            this.D = bundle.getBoolean(AuthzConstants.BUNDLE_KEY.SANDBOX.val, false);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: A */
    public v a(k kVar) {
        return new v(kVar);
    }

    /* access modifiers changed from: protected */
    public void g() {
        String str = E;
        a.l(str, "Executing profile request", "accessToken=" + this.C);
    }

    /* access modifiers changed from: protected */
    public String u() {
        return F;
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> v() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("Authorization", G + this.C));
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> w() {
        return new ArrayList();
    }

    /* access modifiers changed from: protected */
    public boolean y() {
        return this.D;
    }
}
