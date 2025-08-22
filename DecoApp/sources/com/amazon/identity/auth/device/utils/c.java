package com.amazon.identity.auth.device.utils;

import android.content.Context;
import android.os.RemoteException;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.a;
import com.amazon.identity.auth.device.authorization.r;

public abstract class c<Result> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17962a = "com.amazon.identity.auth.device.utils.c";

    /* renamed from: b  reason: collision with root package name */
    private static final int f17963b = 3;

    /* access modifiers changed from: protected */
    public abstract Result a(Context context, a aVar) throws AuthError, RemoteException;

    public final Result b(Context context, r rVar) throws AuthError {
        RemoteException e10 = null;
        int i10 = 0;
        while (i10 <= 3) {
            try {
                a g10 = rVar.g(context, i10 == 3);
                if (g10 != null) {
                    Result a10 = a(context, g10);
                    r.m(context);
                    return a10;
                }
                i10++;
            } catch (RemoteException e11) {
                e10 = e11;
                com.amazon.identity.auth.map.device.utils.a.d(f17962a, "RemoteException", e10);
                r.m(context);
            }
        }
        if (0 != 0 || e10 == null) {
            return null;
        }
        throw new AuthError("Service Failure", e10, AuthError.ERROR_TYPE.ERROR_THREAD);
    }
}
