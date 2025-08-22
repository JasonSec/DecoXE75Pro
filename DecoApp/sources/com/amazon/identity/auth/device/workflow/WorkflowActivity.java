package com.amazon.identity.auth.device.workflow;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.f;
import com.amazon.identity.auth.device.g;
import com.amazon.identity.auth.map.device.utils.a;
import java.util.Locale;

@SuppressLint({"Registered"})
public final class WorkflowActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17982a = "com.amazon.identity.auth.device.workflow.WorkflowActivity";

    public static void a(Uri uri, Activity activity, String str) {
        if (uri == null) {
            a.g(str, "uri is null onCreate - closing activity");
            return;
        }
        try {
            if (f.h(uri)) {
                a.a(str, "Receiving response for interactive request");
                String e10 = f.e(uri);
                a.a(str, "Receiving response for request " + e10);
                g.a().c(e10, uri);
                com.amazon.identity.auth.device.api.workflow.a d10 = f.c().d(e10);
                if (d10 != null && !d10.p()) {
                    a.a(str, String.format(Locale.ENGLISH, "Request %s is not hooked on UI resume, should be handled immediately", new Object[]{e10}));
                    d10.q();
                    return;
                }
                return;
            }
            a.a(str, "Receiving response for auth request");
            if (!f.c().f(uri, activity.getApplicationContext())) {
                a.l(str, "Could not find active request for redirect URI", uri.toString());
            }
        } catch (AuthError e11) {
            a.m(str, "Could not handle response URI", uri.toString(), e11);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = f17982a;
        a.a(str, "onCreate");
        a(getIntent().getData(), this, str);
        a.a(str, "finish");
        finish();
    }
}
