package x1;

import chip.devicecontroller.model.AttributeState;
import chip.devicecontroller.model.ClusterState;
import java.util.function.BiConsumer;

public final /* synthetic */ class b implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StringBuilder f22343a;

    public /* synthetic */ b(StringBuilder sb2) {
        this.f22343a = sb2;
    }

    public final void accept(Object obj, Object obj2) {
        ClusterState.lambda$toString$0(this.f22343a, (Long) obj, (AttributeState) obj2);
    }
}
