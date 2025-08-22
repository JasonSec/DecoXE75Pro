package chip.devicecontroller.model;

import java.util.Locale;
import java.util.Objects;

public class ChipEventPath {
    private ChipPathId clusterId;
    private ChipPathId endpointId;
    private ChipPathId eventId;

    private ChipEventPath(ChipPathId chipPathId, ChipPathId chipPathId2, ChipPathId chipPathId3) {
        this.endpointId = chipPathId;
        this.clusterId = chipPathId2;
        this.eventId = chipPathId3;
    }

    public static ChipEventPath newInstance(long j10, long j11, long j12) {
        return new ChipEventPath(ChipPathId.forId(j10), ChipPathId.forId(j11), ChipPathId.forId(j12));
    }

    public static ChipEventPath newInstance(ChipPathId chipPathId, ChipPathId chipPathId2, ChipPathId chipPathId3) {
        return new ChipEventPath(chipPathId, chipPathId2, chipPathId3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ChipEventPath)) {
            return false;
        }
        ChipEventPath chipEventPath = (ChipEventPath) obj;
        return Objects.equals(this.endpointId, chipEventPath.endpointId) && Objects.equals(this.clusterId, chipEventPath.clusterId) && Objects.equals(this.eventId, chipEventPath.eventId);
    }

    public ChipPathId getClusterId() {
        return this.clusterId;
    }

    public ChipPathId getEndpointId() {
        return this.endpointId;
    }

    public ChipPathId getEventId() {
        return this.eventId;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.endpointId, this.clusterId, this.eventId});
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Endpoint %s, cluster %s, event %s", new Object[]{this.endpointId, this.clusterId, this.eventId});
    }
}
