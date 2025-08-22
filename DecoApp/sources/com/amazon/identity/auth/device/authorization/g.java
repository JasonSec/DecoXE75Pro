package com.amazon.identity.auth.device.authorization;

import android.os.IBinder;
import android.os.IInterface;
import com.amazon.identity.auth.device.authorization.a;
import com.amazon.identity.auth.map.device.utils.a;

public class g extends l<a> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f17516d = "com.amazon.identity.auth.device.authorization.g";

    public g() {
        a.g(f17516d, "AuthorizationServiceConnection created");
    }

    public IInterface a(IBinder iBinder) {
        return a.b.a(iBinder);
    }

    public Class<a> b() {
        return a.class;
    }
}
