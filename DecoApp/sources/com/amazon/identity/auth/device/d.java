package com.amazon.identity.auth.device;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.map.device.utils.a;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17634a = "com.amazon.identity.auth.device.d";

    /* renamed from: b  reason: collision with root package name */
    private static final String f17635b = ".amazon.auth";

    private Intent a(String str, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.putExtra("com.android.browser.application_id", context.getPackageName() + f17635b);
        return intent;
    }

    public void b(a aVar, String str, Context context) throws AuthError {
        c.a(context);
        Intent a10 = a(str, context);
        a.g(f17634a, "Starting External Browser");
        try {
            aVar.i();
            context.startActivity(a10);
        } catch (Exception e10) {
            String str2 = f17634a;
            a.c(str2, "Unable to Launch Browser: " + e10.getMessage());
            throw new AuthError("Unable to Launch Browser.", e10, AuthError.ERROR_TYPE.ERROR_UNKNOWN);
        }
    }
}
