package x1;

import chip.devicecontroller.model.EndpointState;
import chip.devicecontroller.model.NodeState;
import java.util.function.BiConsumer;

public final /* synthetic */ class e implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StringBuilder f22346a;

    public /* synthetic */ e(StringBuilder sb2) {
        this.f22346a = sb2;
    }

    public final void accept(Object obj, Object obj2) {
        NodeState.lambda$toString$0(this.f22346a, (Integer) obj, (EndpointState) obj2);
    }
}
