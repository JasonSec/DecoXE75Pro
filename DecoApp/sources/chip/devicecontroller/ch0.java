package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class ch0 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.BasicInformationCluster) baseChipCluster).writeNodeLabelAttribute((ChipClusters.DefaultClusterCallback) obj, (String) map.get("value"));
    }
}
