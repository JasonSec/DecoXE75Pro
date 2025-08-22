package org.extra.tools;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

public class b implements Handler.Callback {

    /* renamed from: c  reason: collision with root package name */
    private static final b f102631c = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Handler f102632a = new Handler(Looper.getMainLooper(), this);

    /* renamed from: b  reason: collision with root package name */
    private final Map f102633b = new HashMap();

    private b() {
    }

    public static b a() {
        return f102631c;
    }

    public void b(View view) {
        if ((view.getContext() instanceof Activity) && (view instanceof d)) {
            Activity activity = (Activity) view.getContext();
            if (!activity.isDestroyed()) {
                FragmentManager fragmentManager = activity.getFragmentManager();
                c cVar = (c) this.f102633b.get(fragmentManager);
                if (cVar == null) {
                    c cVar2 = (c) fragmentManager.findFragmentByTag("io.pag.manager");
                    if (cVar2 == null) {
                        cVar2 = new c();
                        this.f102633b.put(fragmentManager, cVar2);
                        fragmentManager.beginTransaction().add(cVar2, "io.pag.manager").commitAllowingStateLoss();
                        this.f102632a.obtainMessage(1, fragmentManager).sendToTarget();
                    }
                    cVar = cVar2;
                }
                cVar.a((d) view);
            }
        }
    }

    public boolean handleMessage(Message message) {
        String str;
        if (message.what != 1) {
            return false;
        }
        FragmentManager fragmentManager = (FragmentManager) message.obj;
        c cVar = (c) fragmentManager.findFragmentByTag("io.pag.manager");
        if (fragmentManager.isDestroyed()) {
            str = "Parent was destroyed before our Fragment could be added.";
        } else {
            if (cVar != this.f102633b.get(fragmentManager)) {
                str = "adding Fragment failed.";
            }
            this.f102633b.remove(fragmentManager);
            return true;
        }
        Log.w("Lifecycle", str);
        this.f102633b.remove(fragmentManager);
        return true;
    }
}
