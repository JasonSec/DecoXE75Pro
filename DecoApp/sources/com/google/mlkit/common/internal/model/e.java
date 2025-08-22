package com.google.mlkit.common.internal.model;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.model.f;

public final /* synthetic */ class e implements SuccessContinuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f26311a;

    public /* synthetic */ e(f fVar) {
        this.f26311a = fVar;
    }

    public final Task then(Object obj) {
        return this.f26311a.a();
    }
}
