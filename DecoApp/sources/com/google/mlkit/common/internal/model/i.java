package com.google.mlkit.common.internal.model;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class i implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f26318a;

    public /* synthetic */ i(j jVar) {
        this.f26318a = jVar;
    }

    public final void onComplete(Task task) {
        this.f26318a.h(task);
    }
}
