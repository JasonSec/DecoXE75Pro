package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.ArrayList;
import java.util.List;

class p extends d<r> {
    private static final String J = "com.amazon.identity.auth.device.endpoint.p";
    private static final String K = "user_code";
    private static final String L = "device_code";
    private final String H;
    private final String I;

    p(String str, String str2, AppInfo appInfo, Context context) throws AuthError {
        super(context, appInfo);
        this.I = str;
        this.H = str2;
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> B() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(L, this.H));
        arrayList.add(new Pair(K, this.I));
        return arrayList;
    }

    public String C() {
        return L;
    }

    /* access modifiers changed from: protected */
    /* renamed from: D */
    public r a(k kVar) {
        return new r(kVar, A(), (String) null);
    }

    /* access modifiers changed from: protected */
    public void g() {
        String str = J;
        a.g(str, "Executing OAuth access token exchange. user code=" + this.I);
    }
}
