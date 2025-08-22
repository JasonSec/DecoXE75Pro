package com.amazon.identity.auth.device.authorization;

import a2.b;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.appid.d;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.endpoint.z;
import com.amazon.identity.auth.device.utils.LWAConstants;

public final class f {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final String f17513a = "com.amazon.identity.auth.device.authorization.f";

    /* renamed from: b  reason: collision with root package name */
    private static final String f17514b = "code";

    static class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f17515a;

        a(b bVar) {
            this.f17515a = bVar;
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            String a10 = f.f17513a;
            com.amazon.identity.auth.map.device.utils.a.q(a10, "Code for Token Exchange Error. " + authError.getMessage());
            b bVar = this.f17515a;
            if (bVar != null) {
                bVar.b(authError);
            }
        }

        /* renamed from: c */
        public void onSuccess(Bundle bundle) {
            com.amazon.identity.auth.map.device.utils.a.q(f.f17513a, "Code for Token Exchange success");
            b bVar = this.f17515a;
            if (bVar != null) {
                bVar.c(bundle);
            }
        }

        /* renamed from: d */
        public void e(Bundle bundle) {
            com.amazon.identity.auth.map.device.utils.a.q(f.f17513a, "Code for Token Exchange Cancel");
            b bVar = this.f17515a;
            if (bVar != null) {
                bVar.d(bundle);
            }
        }
    }

    public static void b(Context context, Uri uri, String[] strArr, boolean z10, b bVar) {
        b bVar2 = bVar;
        e eVar = new e();
        String str = f17513a;
        com.amazon.identity.auth.map.device.utils.a.l(str, "Received response from WebBroswer for OAuth2 flow", "response=" + uri.toString());
        Uri uri2 = uri;
        String[] strArr2 = strArr;
        try {
            Bundle c10 = eVar.c(uri, strArr);
            if (c10.containsKey(AuthzConstants.BUNDLE_KEY.CAUSE_ID.val)) {
                bVar2.d(c10);
            } else if (c10.getBoolean(AuthzConstants.BUNDLE_KEY.GET_AUTH_CODE.val, false)) {
                Context context2 = context;
                c.r(c10.getString("code"), k.j(context).i(), k.j(context).l(context), bVar2);
            } else {
                Context context3 = context;
                Bundle bundle = new Bundle();
                bundle.putBoolean(LWAConstants.AUTHORIZE_BUNDLE_KEY.RETURN_ACCESS_TOKEN.val, z10);
                Context context4 = context;
                new c().c(context4, context.getPackageName(), i.f().e(), c10, false, (String) null, new z(), new d(), bundle, new a(bVar2));
            }
        } catch (AuthError e10) {
            if (bVar2 != null) {
                bVar2.b(e10);
            }
        }
    }
}
