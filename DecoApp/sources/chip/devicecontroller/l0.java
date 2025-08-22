package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class l0 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.ScenesCluster) baseChipCluster).viewScene((ChipClusters.ScenesCluster.ViewSceneResponseCallback) obj, (Integer) map.get("groupId"), (Integer) map.get("sceneId"));
    }
}
