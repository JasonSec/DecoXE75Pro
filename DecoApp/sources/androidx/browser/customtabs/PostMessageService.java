package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.c;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class PostMessageService extends Service {

    /* renamed from: a  reason: collision with root package name */
    private c.b f2630a = new a();

    class a extends c.b {
        a() {
        }

        public void Z(@NonNull android.support.customtabs.a aVar, @NonNull String str, @Nullable Bundle bundle) throws RemoteException {
            aVar.b(str, bundle);
        }

        public void s(@NonNull android.support.customtabs.a aVar, @Nullable Bundle bundle) throws RemoteException {
            aVar.k0(bundle);
        }
    }

    @NonNull
    public IBinder onBind(@Nullable Intent intent) {
        return this.f2630a;
    }
}
