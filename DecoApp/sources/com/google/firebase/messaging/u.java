package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class u implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GmsRpc f25982a;

    public /* synthetic */ u(GmsRpc gmsRpc) {
        this.f25982a = gmsRpc;
    }

    public final Object then(Task task) {
        return this.f25982a.lambda$extractResponseWhenComplete$0(task);
    }
}
