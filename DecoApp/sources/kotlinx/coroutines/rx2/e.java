package kotlinx.coroutines.rx2;

import kotlin.jvm.internal.Ref;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f92991a;

    public /* synthetic */ e(Ref.ObjectRef objectRef) {
        this.f92991a = objectRef;
    }

    public final void run() {
        RxSchedulerKt.m97scheduleTask$lambda0(this.f92991a);
    }
}
