package chip.devicecontroller.model;

import java.util.Map;
import javax.annotation.Nullable;
import x1.d;

public final class EndpointState {
    private Map<Long, ClusterState> clusters;

    public EndpointState(Map<Long, ClusterState> map) {
        this.clusters = map;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$toString$0(StringBuilder sb2, Long l10, ClusterState clusterState) {
        sb2.append("Cluster ");
        sb2.append(l10);
        sb2.append(": {\n");
        sb2.append(clusterState.toString());
        sb2.append("}\n");
    }

    @Nullable
    public ClusterState getClusterState(long j10) {
        return this.clusters.get(Long.valueOf(j10));
    }

    public Map<Long, ClusterState> getClusterStates() {
        return this.clusters;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        this.clusters.forEach(new d(sb2));
        return sb2.toString();
    }
}
