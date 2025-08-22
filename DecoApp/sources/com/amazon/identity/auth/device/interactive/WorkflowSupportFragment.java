package com.amazon.identity.auth.device.interactive;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;

public final class WorkflowSupportFragment extends Fragment implements h {

    /* renamed from: a  reason: collision with root package name */
    private b f17893a = new b(this);

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<Context> f17894b;

    public Object K() {
        return this.f17894b.get();
    }

    public Object X(Bundle bundle) {
        return getFragmentManager().E0(bundle, g.f17910a);
    }

    public g getState() {
        return this.f17893a;
    }

    public Object n0() {
        return getActivity();
    }

    public void o0(Context context) {
        this.f17894b = new WeakReference<>(context);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f17893a.h(bundle);
    }

    public void onSaveInstanceState(Bundle bundle) {
        this.f17893a.j(bundle);
        super.onSaveInstanceState(bundle);
    }

    /* access modifiers changed from: package-private */
    public void p0(b bVar) {
        this.f17893a = bVar;
    }
}
