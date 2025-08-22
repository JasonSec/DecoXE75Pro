package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.map.device.utils.a;
import d2.b;
import java.util.ArrayList;
import java.util.List;

class q extends d<r> {
    private static final String I = "com.amazon.identity.auth.device.endpoint.q";
    protected static final String J = "refresh_token";
    protected static final String K = "refresh_token";
    private final b H;

    q(Context context, b bVar, AppInfo appInfo) throws AuthError {
        super(context, appInfo);
        this.H = bVar;
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> B() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(b.f17812z, this.H.toString()));
        return arrayList;
    }

    public String C() {
        return b.f17812z;
    }

    /* access modifiers changed from: protected */
    /* renamed from: D */
    public r a(k kVar) {
        return new r(kVar, A(), (String) null);
    }

    /* access modifiers changed from: protected */
    public void g() {
        a.l(I, "Executing OAuth access token exchange. appId=" + A(), "refreshAtzToken=" + this.H.toString());
    }
}
