package androidx.core.content;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.unusedapprestrictions.b;

public abstract class UnusedAppRestrictionsBackportService extends Service {
    @SuppressLint({"ActionValue"})

    /* renamed from: b  reason: collision with root package name */
    public static final String f8652b = "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService";

    /* renamed from: a  reason: collision with root package name */
    private b.C0060b f8653a = new a();

    class a extends b.C0060b {
        a() {
        }

        public void X(@Nullable androidx.core.app.unusedapprestrictions.a aVar) throws RemoteException {
            if (aVar != null) {
                UnusedAppRestrictionsBackportService.this.a(new q0(aVar));
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void a(@NonNull q0 q0Var);

    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        return this.f8653a;
    }
}
