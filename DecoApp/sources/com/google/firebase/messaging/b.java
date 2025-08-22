package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class b implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EnhancedIntentService f25945a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f25946b;

    public /* synthetic */ b(EnhancedIntentService enhancedIntentService, Intent intent) {
        this.f25945a = enhancedIntentService;
        this.f25946b = intent;
    }

    public final void onComplete(Task task) {
        this.f25945a.lambda$onStartCommand$1(this.f25946b, task);
    }
}
