package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.map.device.utils.a;
import com.tplink.tpm5.component.account.cooperation.view.l;
import java.util.ArrayList;
import java.util.List;

class n extends d<o> {
    private static final String L = "com.amazon.identity.auth.device.endpoint.n";
    protected static final String M = "authorization_code";
    protected static final String N = "code";
    protected static final String O = "redirect_uri";
    private final String H;
    private final String I;
    private final String J;
    private final String K;

    n(String str, String str2, String str3, String str4, AppInfo appInfo, Context context) throws AuthError {
        super(context, appInfo);
        this.H = str;
        this.I = str3;
        this.J = str4;
        this.K = str2;
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> B() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("code", this.H));
        arrayList.add(new Pair(O, this.I));
        arrayList.add(new Pair("code_verifier", this.K));
        return arrayList;
    }

    public String C() {
        return M;
    }

    /* access modifiers changed from: protected */
    /* renamed from: D */
    public o a(k kVar) {
        return new o(kVar, A(), this.J);
    }

    /* access modifiers changed from: protected */
    public void g() {
        a.l(L, "Executing OAuth Code for Token Exchange. redirectUri=" + this.I + " appId=" + A(), l.f58371r + this.H);
    }
}
