package com.tplink.tpm5.base;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.reactivex.k0;

public final /* synthetic */ class a implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f21618a;

    public /* synthetic */ a(k0 k0Var) {
        this.f21618a = k0Var;
    }

    public final void onComplete(Task task) {
        e.x(this.f21618a, task);
    }
}
