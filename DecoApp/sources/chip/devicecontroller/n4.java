package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import chip.devicecontroller.ChipStructs;
import java.util.Map;

public final /* synthetic */ class n4 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.UnitTestingCluster) baseChipCluster).testNestedStructListArgumentRequest((ChipClusters.UnitTestingCluster.BooleanResponseCallback) obj, (ChipStructs.UnitTestingClusterNestedStructList) map.get("arg1"));
    }
}
