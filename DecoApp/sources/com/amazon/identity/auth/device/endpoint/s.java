package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.util.Pair;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.ArrayList;
import java.util.List;

public class s extends c<t> {
    private static final String G = "com.amazon.identity.auth.device.endpoint.s";
    private static final String H = "/auth/create/oneTimeCode";
    private static final String I = "workflowClientId";
    private static final String J = "accessToken";
    private String E;
    private String F;

    public s(Context context, String str, String str2, AppInfo appInfo) {
        super(context, appInfo);
        this.E = str;
        this.F = str2;
    }

    /* access modifiers changed from: protected */
    /* renamed from: A */
    public t a(k kVar) {
        return new t(kVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        String str = this.F;
        if ((str == null && sVar.F != null) || !str.equals(sVar.F)) {
            return false;
        }
        String str2 = this.E;
        return (str2 != null || sVar.E == null) && str2.equals(sVar.E);
    }

    /* access modifiers changed from: protected */
    public void g() {
        a.l(G, "Executing create one time code request. workflowClientId=" + this.E, "accessToken=" + this.F);
    }

    public int hashCode() {
        String str = this.F;
        int i10 = 0;
        int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.E;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    public String u() {
        return H;
    }

    /* access modifiers changed from: protected */
    public List<Pair<String, String>> w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(I, this.E));
        arrayList.add(new Pair(J, this.F));
        return arrayList;
    }
}
