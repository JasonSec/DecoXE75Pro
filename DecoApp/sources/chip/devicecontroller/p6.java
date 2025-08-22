package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class p6 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.GeneralCommissioningCluster) baseChipCluster).armFailSafe((ChipClusters.GeneralCommissioningCluster.ArmFailSafeResponseCallback) obj, (Integer) map.get("expiryLengthSeconds"), (Long) map.get("breadcrumb"));
    }
}
