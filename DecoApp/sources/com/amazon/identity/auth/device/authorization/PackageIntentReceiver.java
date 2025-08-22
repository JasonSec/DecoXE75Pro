package com.amazon.identity.auth.device.authorization;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.amazon.identity.auth.map.device.utils.a;

public class PackageIntentReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17461a = "com.amazon.identity.auth.device.authorization.PackageIntentReceiver";

    public void onReceive(Context context, Intent intent) {
        String str = f17461a;
        a.g(str, "Package Intent Received. Clearing Service Data. action=" + intent.getAction());
        r.c(context);
    }
}
