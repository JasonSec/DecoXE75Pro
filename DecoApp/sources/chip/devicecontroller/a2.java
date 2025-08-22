package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class a2 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.ScenesCluster) baseChipCluster).storeScene((ChipClusters.ScenesCluster.StoreSceneResponseCallback) obj, (Integer) map.get("groupId"), (Integer) map.get("sceneId"));
    }
}
