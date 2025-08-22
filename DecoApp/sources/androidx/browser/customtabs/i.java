package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.a;
import android.support.customtabs.c;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

public abstract class i implements h, ServiceConnection {

    /* renamed from: f  reason: collision with root package name */
    private static final String f2692f = "PostMessageServConn";

    /* renamed from: a  reason: collision with root package name */
    private final Object f2693a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final a f2694b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private c f2695c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f2696d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2697e;

    public i(@NonNull g gVar) {
        IBinder c10 = gVar.c();
        if (c10 != null) {
            this.f2694b = a.b.a(c10);
            return;
        }
        throw new IllegalArgumentException("Provided session must have binder.");
    }

    private boolean g() {
        return this.f2695c != null;
    }

    private boolean i(@Nullable Bundle bundle) {
        if (this.f2695c == null) {
            return false;
        }
        synchronized (this.f2693a) {
            try {
                this.f2695c.s(this.f2694b, bundle);
            } catch (RemoteException unused) {
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void a(@NonNull Context context) {
        n(context);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean b(@NonNull String str, @Nullable Bundle bundle) {
        return l(str, bundle);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean c(@Nullable Bundle bundle) {
        return h(bundle);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean d(@NonNull Context context) {
        String str = this.f2696d;
        if (str != null) {
            return e(context, str);
        }
        throw new IllegalStateException("setPackageName must be called before bindSessionToPostMessageService.");
    }

    public boolean e(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent();
        intent.setClassName(str, PostMessageService.class.getName());
        boolean bindService = context.bindService(intent, this, 1);
        if (!bindService) {
            Log.w(f2692f, "Could not bind to PostMessageService in client.");
        }
        return bindService;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void f(@NonNull Context context) {
        if (g()) {
            n(context);
        }
    }

    public final boolean h(@Nullable Bundle bundle) {
        this.f2697e = true;
        return i(bundle);
    }

    public void j() {
        if (this.f2697e) {
            i((Bundle) null);
        }
    }

    public void k() {
    }

    public final boolean l(@NonNull String str, @Nullable Bundle bundle) {
        if (this.f2695c == null) {
            return false;
        }
        synchronized (this.f2693a) {
            try {
                this.f2695c.Z(this.f2694b, str, bundle);
            } catch (RemoteException unused) {
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void m(@NonNull String str) {
        this.f2696d = str;
    }

    public void n(@NonNull Context context) {
        if (g()) {
            context.unbindService(this);
            this.f2695c = null;
        }
    }

    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        this.f2695c = c.b.a(iBinder);
        j();
    }

    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
        this.f2695c = null;
        k();
    }
}
