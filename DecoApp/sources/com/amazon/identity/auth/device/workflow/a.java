package com.amazon.identity.auth.device.workflow;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.workflow.ListenerNotFoundException;
import com.amazon.identity.auth.device.appid.d;
import com.amazon.identity.auth.device.authorization.r;
import com.amazon.identity.auth.device.endpoint.y;
import com.amazon.identity.auth.device.f;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.amazon.identity.auth.device.interactive.e;
import com.amazon.identity.auth.device.utils.c;
import com.amazon.identity.auth.device.workflow.WorkflowConstants;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17987a = "com.amazon.identity.auth.device.workflow.a";

    /* renamed from: b  reason: collision with root package name */
    private static final d f17988b = new d();

    /* renamed from: c  reason: collision with root package name */
    private static final int f17989c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static final int f17990d = 300;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static e f17991e = new e(new y());

    /* renamed from: f  reason: collision with root package name */
    private static r f17992f = new r();

    /* renamed from: com.amazon.identity.auth.device.workflow.a$a  reason: collision with other inner class name */
    static class C0203a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f17993a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f17994b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ e f17995c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f17996d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f17997e;

        C0203a(Context context, String str, e eVar, String str2, int i10) {
            this.f17993a = context;
            this.f17994b = str;
            this.f17995c = eVar;
            this.f17996d = str2;
            this.f17997e = i10;
        }

        public void run() {
            try {
                a.e(this.f17993a);
                d a10 = a.f17991e.a(this.f17995c, this.f17996d, new g(this.f17994b), this.f17997e);
                if (!a.k(this.f17993a, a10, this.f17994b)) {
                    f.c().b(a10, this.f17993a);
                }
            } catch (AuthError e10) {
                this.f17995c.i(this.f17993a, new InteractiveRequestRecord((String) null, this.f17995c.o()), e10);
            }
        }
    }

    static class b extends c<Boolean> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f17998c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f17999d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f18000e;

        b(Context context, d dVar, String str) {
            this.f17998c = context;
            this.f17999d = dVar;
            this.f18000e = str;
        }

        /* access modifiers changed from: protected */
        /* renamed from: c */
        public Boolean a(Context context, com.amazon.identity.auth.device.authorization.a aVar) throws AuthError, RemoteException {
            return Boolean.valueOf(a.f(aVar, this.f17998c, this.f17999d, this.f18000e));
        }
    }

    private a() {
    }

    /* access modifiers changed from: private */
    public static void e(Context context) throws AuthError {
        if (!f17988b.i(context)) {
            throw new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED);
        }
    }

    /* access modifiers changed from: private */
    public static boolean f(com.amazon.identity.auth.device.authorization.a aVar, Context context, d dVar, String str) throws AuthError, RemoteException {
        if (dVar.a()) {
            Bundle V = aVar.V(new Bundle(), context.getPackageName(), dVar.f(context), str);
            if (V == null) {
                return false;
            }
            V.setClassLoader(context.getClassLoader());
            if (V.containsKey(AuthError.AUTH_ERROR_EXECEPTION)) {
                throw AuthError.extractError(V);
            } else if (V.containsKey(WorkflowConstants.API.CANCELLATION_CODE.val)) {
                dVar.d().f(context, dVar.b(), new WorkflowCancellation(V));
                return true;
            } else {
                WorkflowConstants.API api = WorkflowConstants.API.RESPONSE_URL;
                if (!V.containsKey(api.val)) {
                    return false;
                }
                if (dVar.g(Uri.parse(V.getString(api.val)), context)) {
                    return true;
                }
                dVar.h();
                return f(aVar, context, dVar, str);
            }
        } else {
            throw new AuthError("Reached maximum attempts for the workflow request", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
    }

    private static int g(Bundle bundle) {
        if (bundle == null) {
            return 300;
        }
        int i10 = bundle.getInt(WorkflowConstants.OPTION.MINIMUM_TOKEN_LIFETIME.val, 300);
        if (i10 >= 0) {
            return i10;
        }
        throw new IllegalArgumentException("minimum token lifetime option has invalid value");
    }

    public static void h(e<?, ?, ?, ?> eVar, String str, String str2, Bundle bundle) throws ListenerNotFoundException {
        if (eVar == null) {
            throw new IllegalArgumentException("request cannot be empty");
        } else if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("workflowUrl cannot be empty");
        } else if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("workflowToken cannot be empty");
        } else if (!TextUtils.isEmpty(eVar.h())) {
            eVar.j();
            Context l10 = eVar.l();
            int g10 = g(bundle);
            com.amazon.identity.auth.map.device.utils.a.l(f17987a, String.format("%s calling openWorkflow", new Object[]{l10.getPackageName()}), str);
            com.amazon.identity.auth.device.thread.d.f17936b.execute(new C0203a(l10, str2, eVar, str, g10));
        } else {
            throw new IllegalArgumentException("getRequestType() of the passed in request object cannot be empty. Please refer to the documentation of getRequestType().");
        }
    }

    static void i(r rVar) {
        f17992f = rVar;
    }

    static void j(e eVar) {
        f17991e = eVar;
    }

    /* access modifiers changed from: private */
    public static boolean k(Context context, d dVar, String str) throws AuthError {
        Boolean bool = (Boolean) new b(context, dVar, str).b(context, f17992f);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
