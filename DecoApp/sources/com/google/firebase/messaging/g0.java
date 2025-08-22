package com.google.firebase.messaging;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledFuture;

public final /* synthetic */ class g0 implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ScheduledFuture f25963a;

    public /* synthetic */ g0(ScheduledFuture scheduledFuture) {
        this.f25963a = scheduledFuture;
    }

    public final void onComplete(Task task) {
        this.f25963a.cancel(false);
    }
}
