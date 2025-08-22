package com.amazon.identity.auth.device.interactive;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import com.amazon.identity.auth.device.api.InvalidIntegrationException;
import com.amazon.identity.auth.map.device.utils.a;
import java.lang.ref.WeakReference;

public final class k implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final String f17912b = "com.amazon.identity.auth.device.interactive.k";

    /* renamed from: c  reason: collision with root package name */
    private static final String f17913c = "android.app.Fragment";

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Activity> f17914a;

    public k(Activity activity) {
        if (activity != null) {
            this.f17914a = new WeakReference<>(activity);
            return;
        }
        throw new IllegalArgumentException("activity must be non-null");
    }

    private boolean e() {
        try {
            return Class.forName(f17913c, false, k.class.getClassLoader()) != null;
        } catch (ClassNotFoundException e10) {
            throw new InvalidIntegrationException("android.app.Fragment not found. To make a request from an activity, use minSdkVersion of at least 11, or use FragmentActivity from Android Support Library v4", e10);
        }
    }

    @SuppressLint({"NewApi"})
    public g a() {
        Activity activity = this.f17914a.get();
        if (activity != null) {
            e();
            FragmentManager fragmentManager = activity.getFragmentManager();
            try {
                String str = h.f17911e0;
                h hVar = (h) fragmentManager.findFragmentByTag(str);
                p pVar = hVar;
                if (hVar == null) {
                    p pVar2 = new p();
                    fragmentManager.beginTransaction().add(pVar2, str).commit();
                    pVar = pVar2;
                }
                return pVar.getState();
            } catch (ClassCastException e10) {
                String str2 = f17912b;
                a.d(str2, "Found an invalid fragment looking for fragment with tag " + h.f17911e0 + ". Please use a different fragment tag.", e10);
                return null;
            }
        } else {
            a.c(f17912b, "Failed to get InteractiveState on a garbage-collected Activity");
            return null;
        }
    }

    public void b(InteractiveRequestRecord interactiveRequestRecord) {
        g a10 = a();
        if (a10 != null) {
            a10.b(interactiveRequestRecord);
        }
    }

    public Object c() {
        return this.f17914a.get();
    }

    public boolean d() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        WeakReference<Activity> weakReference = this.f17914a;
        if (weakReference == null) {
            if (kVar.f17914a != null) {
                return false;
            }
        } else if (kVar.f17914a == null) {
            return false;
        } else {
            if (weakReference.get() == null) {
                if (kVar.f17914a.get() != null) {
                    return false;
                }
            } else if (!this.f17914a.get().equals(kVar.f17914a.get())) {
                return false;
            }
        }
        return true;
    }

    public Context getContext() {
        return this.f17914a.get();
    }

    public int hashCode() {
        WeakReference<Activity> weakReference = this.f17914a;
        return 31 + ((weakReference == null || weakReference.get() == null) ? 0 : this.f17914a.get().hashCode());
    }
}
