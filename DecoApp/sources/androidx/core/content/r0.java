package androidx.core.content;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.unusedapprestrictions.a;
import androidx.core.app.unusedapprestrictions.b;

class r0 implements ServiceConnection {
    @VisibleForTesting
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    b f8755a = null;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    androidx.concurrent.futures.b<Integer> f8756b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f8757c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f8758d = false;

    class a extends a.b {
        a() {
        }

        public void K(boolean z10, boolean z11) throws RemoteException {
            if (z10) {
                r0.this.f8756b.set(Integer.valueOf(z11 ? 3 : 2));
                return;
            }
            r0.this.f8756b.set(0);
            Log.e(PackageManagerCompat.f8647a, "Unable to retrieve the permission revocation setting from the backport");
        }
    }

    r0(@NonNull Context context) {
        this.f8757c = context;
    }

    private androidx.core.app.unusedapprestrictions.a c() {
        return new a();
    }

    public void a(@NonNull androidx.concurrent.futures.b<Integer> bVar) {
        if (!this.f8758d) {
            this.f8758d = true;
            this.f8756b = bVar;
            this.f8757c.bindService(new Intent(UnusedAppRestrictionsBackportService.f8652b).setPackage(PackageManagerCompat.b(this.f8757c.getPackageManager())), this, 1);
            return;
        }
        throw new IllegalStateException("Each UnusedAppRestrictionsBackportServiceConnection can only be bound once.");
    }

    public void b() {
        if (this.f8758d) {
            this.f8758d = false;
            this.f8757c.unbindService(this);
            return;
        }
        throw new IllegalStateException("bindService must be called before unbind");
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        b a10 = b.C0060b.a(iBinder);
        this.f8755a = a10;
        try {
            a10.X(c());
        } catch (RemoteException unused) {
            this.f8756b.set(0);
        }
    }

    public void onServiceDisconnected(ComponentName componentName) {
        this.f8755a = null;
    }
}
