package dagger.hilt.android.internal.managers;

import android.app.Application;
import android.content.Context;
import dl.b;
import dl.d;
import zk.a;

public final class e {
    private e() {
    }

    public static Object a(Context context) {
        Application a10 = a.a(context.getApplicationContext());
        d.a(a10 instanceof b, "Hilt BroadcastReceiver must be attached to an @HiltAndroidApp Application. Found: %s", a10.getClass());
        return ((b) a10).Q();
    }
}
