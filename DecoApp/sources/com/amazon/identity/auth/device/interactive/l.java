package com.amazon.identity.auth.device.interactive;

import android.content.Context;
import java.lang.ref.WeakReference;

public class l implements j {

    /* renamed from: c  reason: collision with root package name */
    private static final String f17915c = "com.amazon.identity.auth.device.interactive.l";

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f17916a;

    /* renamed from: b  reason: collision with root package name */
    private WorkflowSupportFragment f17917b;

    public l(Context context) {
        if (context != null) {
            this.f17916a = new WeakReference<>(context);
            this.f17917b = null;
            return;
        }
        throw new IllegalArgumentException("context must be non-null");
    }

    public g a() {
        if (this.f17917b == null) {
            WorkflowSupportFragment workflowSupportFragment = new WorkflowSupportFragment();
            this.f17917b = workflowSupportFragment;
            workflowSupportFragment.o0(this.f17916a.get());
        }
        return this.f17917b.getState();
    }

    public void b(InteractiveRequestRecord interactiveRequestRecord) {
        g a10 = a();
        if (a10 != null) {
            a10.b(interactiveRequestRecord);
        }
    }

    public Object c() {
        return this.f17916a.get();
    }

    public boolean d() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        WeakReference<Context> weakReference = this.f17916a;
        if (weakReference == null) {
            if (lVar.f17916a != null) {
                return false;
            }
        } else if (lVar.f17916a == null) {
            return false;
        } else {
            if (weakReference.get() == null) {
                if (lVar.f17916a.get() != null) {
                    return false;
                }
            } else if (!this.f17916a.get().equals(lVar.f17916a.get())) {
                return false;
            }
        }
        return true;
    }

    public Context getContext() {
        return this.f17916a.get();
    }

    public int hashCode() {
        WeakReference<Context> weakReference = this.f17916a;
        return 31 + ((weakReference == null || weakReference.get() == null) ? 0 : this.f17916a.get().hashCode());
    }
}
