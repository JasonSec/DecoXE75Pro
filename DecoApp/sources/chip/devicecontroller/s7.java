package chip.devicecontroller;

import chip.clusterinfo.ClusterInfo;
import chip.devicecontroller.ChipClusters;

public final /* synthetic */ class s7 implements ClusterInfo.ClusterConstructor {
    public final ChipClusters.BaseChipCluster create(Long l10, int i10) {
        return ClusterInfoMapping.lambda$initializeClusterMap$4(l10, i10);
    }
}
