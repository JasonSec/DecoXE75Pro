package com.tplink.tpm5.base.lifecycle;

import android.content.Context;
import android.os.Build;
import com.tplink.apps.extensions.net.NetworkStateReceiver;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.tpm5.component.core.lifecycle.e0;
import io.reactivex.schedulers.b;

public class h {

    static class a implements NetworkStateReceiver.a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final a f21645a = new a();

        a() {
        }

        public void a(Context context, String str) {
            if ("wifi".equals(str) && Build.VERSION.SDK_INT > 28) {
                try {
                    AppDataStoreDAO.A().I(context).subscribeOn(b.d()).doOnNext(new g()).subscribe();
                } catch (Exception unused) {
                }
            }
        }
    }

    private h() {
    }

    public static void a(Context context) {
        NetworkStateReceiver.c(context);
        NetworkStateReceiver.b(a.f21645a);
        NetworkStateReceiver.b(e0.f60625a);
    }

    public static void b(Context context) {
        NetworkStateReceiver.d(e0.f60625a);
        NetworkStateReceiver.d(a.f21645a);
        NetworkStateReceiver.e(context);
    }
}
