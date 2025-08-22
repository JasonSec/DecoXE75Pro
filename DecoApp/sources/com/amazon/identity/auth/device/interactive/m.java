package com.amazon.identity.auth.device.interactive;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.amazon.identity.auth.map.device.utils.a;
import java.lang.ref.WeakReference;

public final class m implements j {

    /* renamed from: b  reason: collision with root package name */
    private static final String f17918b = "com.amazon.identity.auth.device.interactive.m";

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<FragmentActivity> f17919a;

    public m(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            this.f17919a = new WeakReference<>(fragmentActivity);
            return;
        }
        throw new IllegalArgumentException("activity must be non-null");
    }

    public g a() {
        FragmentActivity fragmentActivity = this.f17919a.get();
        if (fragmentActivity != null) {
            FragmentManager B0 = fragmentActivity.B0();
            try {
                String str = h.f17911e0;
                h hVar = (h) B0.s0(str);
                WorkflowSupportFragment workflowSupportFragment = hVar;
                if (hVar == null) {
                    WorkflowSupportFragment workflowSupportFragment2 = new WorkflowSupportFragment();
                    B0.u().k(workflowSupportFragment2, str).q();
                    workflowSupportFragment = workflowSupportFragment2;
                }
                return workflowSupportFragment.getState();
            } catch (ClassCastException e10) {
                String str2 = f17918b;
                a.d(str2, "Found an invalid fragment looking for fragment with tag " + h.f17911e0 + ". Please use a different fragment tag.", e10);
                return null;
            }
        } else {
            a.c(f17918b, "Failed to get InteractiveState on a garbage-collected FragmentActivity");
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
        return this.f17919a.get();
    }

    public boolean d() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        WeakReference<FragmentActivity> weakReference = this.f17919a;
        if (weakReference == null) {
            if (mVar.f17919a != null) {
                return false;
            }
        } else if (mVar.f17919a == null) {
            return false;
        } else {
            if (weakReference.get() == null) {
                if (mVar.f17919a.get() != null) {
                    return false;
                }
            } else if (!this.f17919a.get().equals(mVar.f17919a.get())) {
                return false;
            }
        }
        return true;
    }

    public Context getContext() {
        return this.f17919a.get();
    }

    public int hashCode() {
        WeakReference<FragmentActivity> weakReference = this.f17919a;
        return 31 + ((weakReference == null || weakReference.get() == null) ? 0 : this.f17919a.get().hashCode());
    }
}
