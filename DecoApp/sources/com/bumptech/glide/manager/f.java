package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.c;

public class f implements d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f19548a = "ConnectivityMonitor";

    /* renamed from: b  reason: collision with root package name */
    private static final String f19549b = "android.permission.ACCESS_NETWORK_STATE";

    @NonNull
    public c a(@NonNull Context context, @NonNull c.a aVar) {
        boolean z10 = ContextCompat.checkSelfPermission(context, f19549b) == 0;
        if (Log.isLoggable(f19548a, 3)) {
            Log.d(f19548a, z10 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z10 ? new e(context, aVar) : new o();
    }
}
