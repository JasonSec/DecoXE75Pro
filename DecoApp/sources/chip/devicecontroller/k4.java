package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.ArrayList;
import java.util.Map;

public final /* synthetic */ class k4 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.UnitTestingCluster) baseChipCluster).testListStructArgumentRequest((ChipClusters.UnitTestingCluster.BooleanResponseCallback) obj, (ArrayList) map.get("arg1"));
    }
}
