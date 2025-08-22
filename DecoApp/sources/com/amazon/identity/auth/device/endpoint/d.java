package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.endpoint.w;
import java.util.ArrayList;
import java.util.List;

public abstract class d<T extends w> extends f<T> {
    protected static final String E = "/auth/o2/token";
    protected static final String F = "grant_type";
    private static final String G = "client_id";
    private final String C;
    private final String D;

    public d(Context context, AppInfo appInfo) throws AuthError {
        super(context, appInfo);
        if (appInfo != null) {
            this.C = appInfo.u();
            this.D = appInfo.G();
            return;
        }
        throw new AuthError("Appinfo can not be null to make an OAuthTokenRequest", AuthError.ERROR_TYPE.ERROR_UNKNOWN);
    }

    /* access modifiers changed from: protected */
    public String A() {
        return this.C;
    }

    /* access modifiers changed from: protected */
    public abstract List<Pair<String, String>> B();

    /* access modifiers changed from: protected */
    public abstract String C();

    /* access modifiers changed from: protected */
    public String u() {
        return E;
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> v() {
        return new ArrayList();
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(F, C()));
        arrayList.add(new Pair("client_id", this.D));
        List<Pair<String, String>> B = B();
        if (B != null) {
            arrayList.addAll(B);
        }
        return arrayList;
    }
}
