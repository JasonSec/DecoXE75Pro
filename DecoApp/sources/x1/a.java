package x1;

import chip.devicecontroller.model.ClusterState;
import chip.devicecontroller.model.EventState;
import java.util.function.Consumer;

public final /* synthetic */ class a implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StringBuilder f22341a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Long f22342b;

    public /* synthetic */ a(StringBuilder sb2, Long l10) {
        this.f22341a = sb2;
        this.f22342b = l10;
    }

    public final void accept(Object obj) {
        ClusterState.lambda$toString$1(this.f22341a, this.f22342b, (EventState) obj);
    }
}
