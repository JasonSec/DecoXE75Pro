package com.amazon.identity.auth.device.interactive;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;

@SuppressLint({"NewApi"})
public final class p extends Fragment implements h {

    /* renamed from: a  reason: collision with root package name */
    private b f17924a = new b(this);

    public Object K() {
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return activity.getApplicationContext();
    }

    public Object X(Bundle bundle) {
        return getFragmentManager().getFragment(bundle, g.f17910a);
    }

    /* access modifiers changed from: package-private */
    public void a(b bVar) {
        this.f17924a = bVar;
    }

    public g getState() {
        return this.f17924a;
    }

    public Object n0() {
        return getActivity();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f17924a.h(bundle);
    }

    public void onSaveInstanceState(Bundle bundle) {
        this.f17924a.j(bundle);
        super.onSaveInstanceState(bundle);
    }
}
