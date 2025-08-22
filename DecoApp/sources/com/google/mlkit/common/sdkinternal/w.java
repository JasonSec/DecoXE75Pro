package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class w implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ w f26507a = new w();

    private /* synthetic */ w() {
    }

    public final Object then(Task task) {
        return (Task) task.getResult();
    }
}
