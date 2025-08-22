package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class q2 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.ScenesCluster) baseChipCluster).recallScene((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get("groupId"), (Integer) map.get("sceneId"), (Optional) map.get("transitionTime"));
    }
}
