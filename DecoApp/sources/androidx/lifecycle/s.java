package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\bJ\b\u0010\u0006\u001a\u00020\u0004H\u0007R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/lifecycle/s;", "", "Lkotlinx/coroutines/Job;", "parentJob", "Lkotlin/d1;", "c", "b", "Landroidx/lifecycle/Lifecycle;", "a", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/lifecycle/Lifecycle$State;", "Landroidx/lifecycle/Lifecycle$State;", "minState", "Landroidx/lifecycle/k;", "Landroidx/lifecycle/k;", "dispatchQueue", "Landroidx/lifecycle/u;", "d", "Landroidx/lifecycle/u;", "observer", "<init>", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Landroidx/lifecycle/k;Lkotlinx/coroutines/Job;)V", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 6, 0})
@MainThread
public final class s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Lifecycle f12045a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Lifecycle.State f12046b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final k f12047c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final u f12048d;

    public s(@NotNull Lifecycle lifecycle, @NotNull Lifecycle.State state, @NotNull k kVar, @NotNull Job job) {
        f0.p(lifecycle, "lifecycle");
        f0.p(state, "minState");
        f0.p(kVar, "dispatchQueue");
        f0.p(job, "parentJob");
        this.f12045a = lifecycle;
        this.f12046b = state;
        this.f12047c = kVar;
        r rVar = new r(this, job);
        this.f12048d = rVar;
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            b();
            return;
        }
        lifecycle.a(rVar);
    }

    private final void c(Job job) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        b();
    }

    /* access modifiers changed from: private */
    public static final void d(s sVar, Job job, x xVar, Lifecycle.Event event) {
        f0.p(sVar, "this$0");
        f0.p(job, "$parentJob");
        f0.p(xVar, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(event, "<anonymous parameter 1>");
        if (xVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            sVar.b();
            return;
        }
        int compareTo = xVar.getLifecycle().b().compareTo(sVar.f12046b);
        k kVar = sVar.f12047c;
        if (compareTo < 0) {
            kVar.h();
        } else {
            kVar.i();
        }
    }

    @MainThread
    public final void b() {
        this.f12045a.c(this.f12048d);
        this.f12047c.g();
    }
}
