package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.ArrayList;
import java.util.Map;

public final /* synthetic */ class t implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.ScenesCluster) baseChipCluster).addScene((ChipClusters.ScenesCluster.AddSceneResponseCallback) obj, (Integer) map.get("groupId"), (Integer) map.get("sceneId"), (Integer) map.get("transitionTime"), (String) map.get("sceneName"), (ArrayList) map.get("extensionFieldSets"));
    }
}
