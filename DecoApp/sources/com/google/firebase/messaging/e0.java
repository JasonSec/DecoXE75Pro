package com.google.firebase.messaging;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.WithinAppServiceConnection;

public final /* synthetic */ class e0 implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WithinAppServiceConnection.BindRequest f25958a;

    public /* synthetic */ e0(WithinAppServiceConnection.BindRequest bindRequest) {
        this.f25958a = bindRequest;
    }

    public final void onComplete(Task task) {
        this.f25958a.finish();
    }
}
