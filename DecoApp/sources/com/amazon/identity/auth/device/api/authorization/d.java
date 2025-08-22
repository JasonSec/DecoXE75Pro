package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.CodePairError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.CodePair;
import com.amazon.identity.auth.device.datastore.f;
import com.amazon.identity.auth.device.datastore.h;
import com.amazon.identity.auth.device.endpoint.y;
import com.amazon.identity.auth.device.endpoint.z;
import com.amazon.identity.auth.device.utils.g;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class d {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final String f17387a = "com.amazon.identity.auth.device.api.authorization.d";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static y f17388b = new y();

    /* renamed from: c  reason: collision with root package name */
    private static Comparator<l> f17389c = new c();

    static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f17390a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f17391b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f17392c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ AppInfo f17393d;

        a(c cVar, List list, Context context, AppInfo appInfo) {
            this.f17390a = cVar;
            this.f17391b = list;
            this.f17392c = context;
            this.f17393d = appInfo;
        }

        public void run() {
            if (d.n(this.f17390a, this.f17391b, this.f17392c)) {
                try {
                    CodePair b10 = d.q(this.f17391b, this.f17392c, this.f17393d, this.f17390a);
                    if (d.t(this.f17390a, b10, this.f17392c)) {
                        com.amazon.identity.auth.map.device.utils.a.g(d.f17387a, "New Code Pair has been inserted into the database");
                        this.f17390a.onSuccess(d.o(b10));
                    }
                } catch (Exception e10) {
                    com.amazon.identity.auth.map.device.utils.a.d(d.f17387a, "Failed to get the code pair from Panda Service", e10);
                    this.f17390a.a(new CodePairError("Failed to get the code pair from Panda Service", CodePairError.ERROR_TYPE.ERROR_INVALID_REQUEST));
                }
            }
        }
    }

    static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f17394a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f17395b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ AppInfo f17396c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ g f17397d;

        b(List list, Context context, AppInfo appInfo, g gVar) {
            this.f17394a = list;
            this.f17395b = context;
            this.f17396c = appInfo;
            this.f17397d = gVar;
        }

        public void run() {
            String[] f10 = d.k(this.f17394a);
            String a10 = g.a(f10);
            try {
                String g10 = d.w(a10, this.f17395b, this.f17396c);
                if (g10 != null) {
                    com.amazon.identity.auth.map.device.utils.a.g(d.f17387a, "Vend Access Token for the given scope successfully, simply return it");
                    this.f17397d.onSuccess(new i(g10));
                    return;
                }
                CodePair h10 = d.p(f10, this.f17395b);
                if (d.u(this.f17397d, h10)) {
                    ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                    newSingleThreadScheduledExecutor.scheduleWithFixedDelay(new j(d.f17388b, this.f17397d, h10, newSingleThreadScheduledExecutor, this.f17395b, this.f17396c, a10), 0, (long) (h10.w() * 1000), TimeUnit.MILLISECONDS);
                }
            } catch (AuthError e10) {
                this.f17397d.a(e10);
            }
        }
    }

    static class c implements Comparator<l> {
        c() {
        }

        /* renamed from: a */
        public int compare(l lVar, l lVar2) {
            return lVar.getName().compareTo(lVar2.getName());
        }
    }

    /* access modifiers changed from: private */
    public static String[] k(List<l> list) {
        Collections.sort(list, f17389c);
        String[] strArr = new String[list.size()];
        int i10 = 0;
        for (l name : list) {
            strArr[i10] = name.getName();
            i10++;
        }
        return strArr;
    }

    private static com.amazon.identity.auth.device.dataobject.c[] l(List<l> list) {
        com.amazon.identity.auth.device.dataobject.c[] cVarArr = new com.amazon.identity.auth.device.dataobject.c[list.size()];
        int i10 = 0;
        for (l next : list) {
            String name = next.getName();
            JSONObject a10 = next.a();
            if (a10 != null) {
                cVarArr[i10] = new com.amazon.identity.auth.device.dataobject.c(name, a10.toString());
                i10++;
            } else {
                cVarArr[i10] = new com.amazon.identity.auth.device.dataobject.c(name);
                i10++;
            }
        }
        return cVarArr;
    }

    public static void m(f fVar) {
        Context e10 = fVar.e();
        List<l> g10 = fVar.g();
        c f10 = fVar.f();
        AppInfo d10 = fVar.d();
        if (g10 == null || g10.isEmpty()) {
            com.amazon.identity.auth.map.device.utils.a.c(f17387a, "Vend code pair - No scopes passed in");
            f10.a(new CodePairError("No scopes provided in parameters", CodePairError.ERROR_TYPE.ERROR_BAD_API_PARAM));
            return;
        }
        com.amazon.identity.auth.device.thread.d.f17936b.execute(new a(f10, g10, e10, d10));
    }

    /* access modifiers changed from: private */
    public static boolean n(c cVar, List<l> list, Context context) {
        CodePair p10 = p(k(list), context);
        if (p10 == null) {
            return true;
        }
        String str = f17387a;
        com.amazon.identity.auth.map.device.utils.a.g(str, "The existing code pair found! Delete it before getting a new one");
        if (p10.c(context)) {
            com.amazon.identity.auth.map.device.utils.a.g(str, "Succesfully deleted the old code pair and will create a new one!");
            return true;
        }
        com.amazon.identity.auth.map.device.utils.a.c(str, "Unable to delete code pair in db");
        cVar.a(new CodePairError("Unable to delete code pair in db", CodePairError.ERROR_TYPE.ERROR_DATA_STORAGE));
        return false;
    }

    /* access modifiers changed from: private */
    public static e o(CodePair codePair) {
        e eVar = new e(codePair.G(), codePair.H().toString());
        String str = f17387a;
        com.amazon.identity.auth.map.device.utils.a.g(str, "user code is: " + codePair.G());
        return eVar;
    }

    /* access modifiers changed from: private */
    public static CodePair p(String[] strArr, Context context) {
        String str = f17387a;
        com.amazon.identity.auth.map.device.utils.a.g(str, "Try finding an exisiting code pair for requested scopes");
        f u10 = f.u(context);
        String a10 = g.a(strArr);
        CodePair codePair = (CodePair) u10.j(new String[]{h.f17766x2}, new String[]{a10});
        if (codePair == null) {
            com.amazon.identity.auth.map.device.utils.a.g(str, "Existing code pair not found!");
            return null;
        }
        com.amazon.identity.auth.map.device.utils.a.g(str, "Existing code pair found for given scope");
        return codePair;
    }

    /* access modifiers changed from: private */
    public static CodePair q(List<l> list, Context context, AppInfo appInfo, c cVar) throws CodePairError, IOException, AuthError {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return f17388b.d(l(list), context, appInfo);
    }

    public static void r(h hVar) {
        Context e10 = hVar.e();
        List<l> g10 = hVar.g();
        AppInfo d10 = hVar.d();
        g f10 = hVar.f();
        if (g10 == null || g10.isEmpty()) {
            com.amazon.identity.auth.map.device.utils.a.c(f17387a, "Get Authorization tokens - No scopes passed in");
            f10.a(new AuthError("No scopes provided in parameters", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM));
            return;
        }
        com.amazon.identity.auth.device.thread.d.f17936b.execute(new b(g10, e10, d10, f10));
    }

    public static boolean s(Date date) {
        return date.before(new Date());
    }

    /* access modifiers changed from: private */
    public static boolean t(c cVar, CodePair codePair, Context context) {
        if (codePair.k(context) != -1) {
            return true;
        }
        cVar.a(new CodePairError("Unable to insert code pair into db", CodePairError.ERROR_TYPE.ERROR_DATA_STORAGE));
        return false;
    }

    /* access modifiers changed from: private */
    public static boolean u(g gVar, CodePair codePair) {
        AuthError authError;
        if (codePair == null) {
            com.amazon.identity.auth.map.device.utils.a.c(f17387a, "No existing code pair found for getting token");
            authError = new AuthError("No existing code pair found for getting token", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM);
        } else if (!s(codePair.v())) {
            return true;
        } else {
            com.amazon.identity.auth.map.device.utils.a.c(f17387a, "Code Pair has already expired");
            authError = new AuthError("Code Pair has already expired", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM);
        }
        gVar.a(authError);
        return false;
    }

    public static void v(y yVar) {
        f17388b = yVar;
    }

    /* access modifiers changed from: private */
    public static String w(String str, Context context, AppInfo appInfo) throws AuthError {
        try {
            return new z().p((String) null, new String[]{str}, context, new Bundle(), appInfo);
        } catch (IOException e10) {
            com.amazon.identity.auth.map.device.utils.a.d(f17387a, e10.getMessage(), e10);
            throw new AuthError("Error communicating with server", e10, AuthError.ERROR_TYPE.ERROR_IO);
        }
    }
}
