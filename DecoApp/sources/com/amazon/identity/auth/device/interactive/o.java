package com.amazon.identity.auth.device.interactive;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.amazon.identity.auth.map.device.utils.a;
import java.lang.ref.WeakReference;

public final class o implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final String f17922b = "com.amazon.identity.auth.device.interactive.o";

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Fragment> f17923a;

    public o(Fragment fragment) {
        if (fragment != null) {
            this.f17923a = new WeakReference<>(fragment);
            return;
        }
        throw new IllegalArgumentException("fragment must be non-null");
    }

    private g e(InteractiveRequestRecord interactiveRequestRecord) {
        Fragment fragment = this.f17923a.get();
        if (fragment != null) {
            FragmentManager fragmentManager = fragment.getFragmentManager();
            try {
                String str = h.f17911e0;
                h hVar = (h) fragmentManager.s0(str);
                WorkflowSupportFragment workflowSupportFragment = hVar;
                if (hVar == null) {
                    WorkflowSupportFragment workflowSupportFragment2 = new WorkflowSupportFragment();
                    fragmentManager.u().k(workflowSupportFragment2, str).q();
                    workflowSupportFragment = workflowSupportFragment2;
                }
                if (interactiveRequestRecord != null) {
                    Bundle bundle = new Bundle();
                    fragmentManager.A1(bundle, g.f17910a, fragment);
                    interactiveRequestRecord.f(bundle);
                    workflowSupportFragment.getState().b(interactiveRequestRecord);
                }
                return workflowSupportFragment.getState();
            } catch (ClassCastException e10) {
                String str2 = f17922b;
                a.d(str2, "Found an invalid fragment looking for fragment with tag " + h.f17911e0 + ". Please use a different fragment tag.", e10);
                return null;
            }
        } else {
            a.c(f17922b, "Failed to get InteractiveState on a garbage-collected Fragment");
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
        return this.f17923a.get();
    }

    public boolean d() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        WeakReference<Fragment> weakReference = this.f17923a;
        if (weakReference == null) {
            if (oVar.f17923a != null) {
                return false;
            }
        } else if (oVar.f17923a == null) {
            return false;
        } else {
            if (weakReference.get() == null) {
                if (oVar.f17923a.get() != null) {
                    return false;
                }
            } else if (!this.f17923a.get().equals(oVar.f17923a.get())) {
                return false;
            }
        }
        return true;
    }

    public Context getContext() {
        return this.f17923a.get().getActivity();
    }

    public int hashCode() {
        WeakReference<Fragment> weakReference = this.f17923a;
        return 31 + ((weakReference == null || weakReference.get() == null) ? 0 : this.f17923a.get().hashCode());
    }
}
