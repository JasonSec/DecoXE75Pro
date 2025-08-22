package com.amazon.identity.auth.device.interactive;

import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.map.device.utils.a;
import java.lang.ref.WeakReference;

public final class n implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final String f17920b = "com.amazon.identity.auth.device.interactive.n";

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Fragment> f17921a;

    public n(Fragment fragment) {
        if (fragment != null) {
            this.f17921a = new WeakReference<>(fragment);
            return;
        }
        throw new IllegalArgumentException("fragment must be non-null");
    }

    private g e(InteractiveRequestRecord interactiveRequestRecord) {
        Fragment fragment = this.f17921a.get();
        if (fragment != null) {
            FragmentManager fragmentManager = fragment.getFragmentManager();
            try {
                String str = h.f17911e0;
                h hVar = (h) fragmentManager.findFragmentByTag(str);
                p pVar = hVar;
                if (hVar == null) {
                    p pVar2 = new p();
                    fragmentManager.beginTransaction().add(pVar2, str).commit();
                    pVar = pVar2;
                }
                if (interactiveRequestRecord != null) {
                    Bundle bundle = new Bundle();
                    fragmentManager.putFragment(bundle, g.f17910a, fragment);
                    interactiveRequestRecord.f(bundle);
                    pVar.getState().b(interactiveRequestRecord);
                }
                return pVar.getState();
            } catch (ClassCastException e10) {
                String str2 = f17920b;
                a.d(str2, "Found an invalid fragment looking for fragment with tag " + h.f17911e0 + ". Please use a different fragment tag.", e10);
                return null;
            }
        } else {
            a.c(f17920b, "Failed to get InteractiveState for a garbage-collected Fragment");
            return null;
        }
    }

    public g a() {
        return e((InteractiveRequestRecord) null);
    }

    public void b(InteractiveRequestRecord interactiveRequestRecord) {
        e(interactiveRequestRecord);
    }

    public Object c() {
        return this.f17921a.get();
    }

    public boolean d() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        WeakReference<Fragment> weakReference = this.f17921a;
        if (weakReference == null) {
            if (nVar.f17921a != null) {
                return false;
            }
        } else if (nVar.f17921a == null) {
            return false;
        } else {
            if (weakReference.get() == null) {
                if (nVar.f17921a.get() != null) {
                    return false;
                }
            } else if (!this.f17921a.get().equals(nVar.f17921a.get())) {
                return false;
            }
        }
        return true;
    }

    public Context getContext() {
        return this.f17921a.get().getActivity();
    }

    public int hashCode() {
        WeakReference<Fragment> weakReference = this.f17921a;
        return 31 + ((weakReference == null || weakReference.get() == null) ? 0 : this.f17921a.get().hashCode());
    }
}
