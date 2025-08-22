package x1;

import chip.devicecontroller.model.ClusterState;
import chip.devicecontroller.model.EndpointState;
import java.util.function.BiConsumer;

public final /* synthetic */ class d implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StringBuilder f22345a;

    public /* synthetic */ d(StringBuilder sb2) {
        this.f22345a = sb2;
    }

    public final void accept(Object obj, Object obj2) {
        EndpointState.lambda$toString$0(this.f22345a, (Long) obj, (ClusterState) obj2);
    }
}
