package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class r9 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.OperationalCredentialsCluster) baseChipCluster).CSRRequest((ChipClusters.OperationalCredentialsCluster.CSRResponseCallback) obj, (byte[]) map.get("CSRNonce"), (Optional) map.get("isForUpdateNOC"));
    }
}
