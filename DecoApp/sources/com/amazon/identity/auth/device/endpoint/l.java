package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.ArrayList;
import java.util.List;

public class l extends c<m> {
    private static final String F = "com.amazon.identity.auth.device.endpoint.l";
    private static final String G = "/auth/relyingPartyLogout";
    private static final String H = "token";
    private static final String I = "bearer";
    private static final String J = "token_type";
    private String E;

    public l(Context context, AppInfo appInfo, String str) {
        super(context, appInfo);
        this.E = str;
    }

    /* access modifiers changed from: protected */
    /* renamed from: A */
    public m a(k kVar) {
        return new m(kVar);
    }

    /* access modifiers changed from: protected */
    public void g() {
        String str = F;
        a.l(str, "Executing logout request", "accessToken=" + this.E);
    }

    /* access modifiers changed from: protected */
    public String u() {
        return G;
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("token_type", I));
        arrayList.add(new Pair("token", this.E));
        return arrayList;
    }
}
