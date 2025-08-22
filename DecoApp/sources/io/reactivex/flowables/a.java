package io.reactivex.flowables;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.b;
import io.reactivex.h0;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.flowable.FlowablePublishAlt;
import io.reactivex.internal.operators.flowable.FlowableRefCount;
import io.reactivex.internal.operators.flowable.s0;
import io.reactivex.internal.util.e;
import io.reactivex.j;
import java.util.concurrent.TimeUnit;
import ol.g;

public abstract class a<T> extends j<T> {
    private a<T> S8() {
        if (!(this instanceof s0)) {
            return this;
        }
        s0 s0Var = (s0) this;
        return io.reactivex.plugins.a.T(new FlowablePublishAlt(s0Var.a(), s0Var.b()));
    }

    @NonNull
    public j<T> N8() {
        return O8(1);
    }

    @NonNull
    public j<T> O8(int i10) {
        return P8(i10, Functions.h());
    }

    @NonNull
    public j<T> P8(int i10, @NonNull g<? super b> gVar) {
        if (i10 > 0) {
            return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.g(this, i10, gVar));
        }
        R8(gVar);
        return io.reactivex.plugins.a.T(this);
    }

    public final b Q8() {
        e eVar = new e();
        R8(eVar);
        return eVar.f90342a;
    }

    public abstract void R8(@NonNull g<? super b> gVar);

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    @SchedulerSupport("none")
    public j<T> T8() {
        return io.reactivex.plugins.a.P(new FlowableRefCount(S8()));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final j<T> U8(int i10) {
        return W8(i10, 0, TimeUnit.NANOSECONDS, io.reactivex.schedulers.b.i());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> V8(int i10, long j10, TimeUnit timeUnit) {
        return W8(i10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    public final j<T> W8(int i10, long j10, TimeUnit timeUnit, h0 h0Var) {
        io.reactivex.internal.functions.a.h(i10, "subscriberCount");
        io.reactivex.internal.functions.a.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.g(h0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new FlowableRefCount(S8(), i10, j10, timeUnit, h0Var));
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("io.reactivex:computation")
    public final j<T> X8(long j10, TimeUnit timeUnit) {
        return W8(1, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    public final j<T> Y8(long j10, TimeUnit timeUnit, h0 h0Var) {
        return W8(1, j10, timeUnit, h0Var);
    }
}
