package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class t8 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.NetworkCommissioningCluster) baseChipCluster).connectNetwork((ChipClusters.NetworkCommissioningCluster.ConnectNetworkResponseCallback) obj, (byte[]) map.get("networkID"), (Optional) map.get("breadcrumb"));
    }
}
