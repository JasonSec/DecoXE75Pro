package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlinx.coroutines.Job;

public final /* synthetic */ class r implements u {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f12035a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Job f12036b;

    public /* synthetic */ r(s sVar, Job job) {
        this.f12035a = sVar;
        this.f12036b = job;
    }

    public final void h(x xVar, Lifecycle.Event event) {
        s.d(this.f12035a, this.f12036b, xVar, event);
    }
}
