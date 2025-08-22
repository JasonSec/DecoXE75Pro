package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.atomic.AtomicBoolean;

class t {

    /* renamed from: a  reason: collision with root package name */
    private static AtomicBoolean f12051a = new AtomicBoolean(false);

    @VisibleForTesting
    static class a extends l {
        a() {
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            k0.g(activity);
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStopped(Activity activity) {
        }
    }

    private t() {
    }

    static void a(Context context) {
        if (!f12051a.getAndSet(true)) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new a());
        }
    }
}
