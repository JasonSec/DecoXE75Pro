package androidx.browser.trusted;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.trusted.a;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class u {

    /* renamed from: a  reason: collision with root package name */
    private final a f2769a;

    private u(@NonNull a aVar) {
        this.f2769a = aVar;
    }

    @Nullable
    static u a(@Nullable IBinder iBinder) {
        a a10 = iBinder == null ? null : a.b.a(iBinder);
        if (a10 == null) {
            return null;
        }
        return new u(a10);
    }

    public void b(@NonNull String str, @NonNull Bundle bundle) throws RemoteException {
        this.f2769a.i0(str, bundle);
    }
}
