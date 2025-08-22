package chip.devicecontroller;

import chip.clusterinfo.ClusterInfo;
import chip.devicecontroller.ChipClusters;

public final /* synthetic */ class i7 implements ClusterInfo.ClusterConstructor {
    public final ChipClusters.BaseChipCluster create(Long l10, int i10) {
        return ClusterInfoMapping.lambda$initializeClusterMap$41(l10, i10);
    }
}
