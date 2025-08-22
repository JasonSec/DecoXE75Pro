package com.amazon.identity.auth.device.authorization;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.map.device.utils.a;

public abstract class l<T> implements ServiceConnection {

    /* renamed from: c  reason: collision with root package name */
    private static final String f17564c = "com.amazon.identity.auth.device.authorization.l";

    /* renamed from: a  reason: collision with root package name */
    protected IInterface f17565a = null;

    /* renamed from: b  reason: collision with root package name */
    protected b f17566b;

    public abstract IInterface a(IBinder iBinder);

    public abstract Class<T> b();

    /* access modifiers changed from: protected */
    public boolean c(IBinder iBinder) {
        try {
            return iBinder.getInterfaceDescriptor().equals(b().getName());
        } catch (Exception e10) {
            String str = f17564c;
            a.d(str, "" + e10.getMessage(), e10);
            return false;
        }
    }

    public void d(b bVar) {
        if (bVar != null) {
            this.f17566b = bVar;
            return;
        }
        throw new IllegalArgumentException("listener cannot be null!");
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a.g(f17564c, "onServiceConnected called");
        if (c(iBinder)) {
            IInterface a10 = a(iBinder);
            this.f17565a = a10;
            this.f17566b.b(a10);
            return;
        }
        this.f17566b.a(new AuthError("Returned service's interface doesn't match authorization service", AuthError.ERROR_TYPE.ERROR_UNKNOWN));
    }

    public void onServiceDisconnected(ComponentName componentName) {
        a.g(f17564c, "onServiceDisconnected called");
        this.f17565a = null;
    }
}
