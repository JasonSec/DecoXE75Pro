package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class v9 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.OperationalCredentialsCluster) baseChipCluster).updateNOC((ChipClusters.OperationalCredentialsCluster.NOCResponseCallback) obj, (byte[]) map.get("NOCValue"), (Optional) map.get("ICACValue"));
    }
}
