package chip.devicecontroller.model;

import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import kl.a;
import x1.b;
import x1.c;

public final class ClusterState {
    private Map<Long, AttributeState> attributes;
    private Optional<Integer> dataVersion = Optional.empty();
    private Map<Long, ArrayList<EventState>> events;

    public ClusterState(Map<Long, AttributeState> map, Map<Long, ArrayList<EventState>> map2) {
        this.attributes = map;
        this.events = map2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toString$0(StringBuilder sb2, Long l10, AttributeState attributeState) {
        sb2.append("Attribute ");
        sb2.append(l10);
        sb2.append(a.f87086c);
        sb2.append(attributeState.getValue() == null ? "null" : attributeState.getValue().toString());
        sb2.append("\n");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toString$1(StringBuilder sb2, Long l10, EventState eventState) {
        sb2.append("Event ");
        sb2.append(l10);
        sb2.append(a.f87086c);
        sb2.append(eventState.getValue() == null ? "null" : eventState.getValue().toString());
        sb2.append("\n");
    }

    @Nullable
    public AttributeState getAttributeState(long j10) {
        return this.attributes.get(Long.valueOf(j10));
    }

    public Map<Long, AttributeState> getAttributeStates() {
        return this.attributes;
    }

    public Optional<Integer> getDataVersion() {
        return this.dataVersion;
    }

    @Nullable
    public ArrayList<EventState> getEventState(long j10) {
        return this.events.get(Long.valueOf(j10));
    }

    public Map<Long, ArrayList<EventState>> getEventStates() {
        return this.events;
    }

    public void setDataVersion(int i10) {
        this.dataVersion = Optional.of(Integer.valueOf(i10));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        this.attributes.forEach(new b(sb2));
        this.events.forEach(new c(sb2));
        return sb2.toString();
    }
}
