package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class f4 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.UnitTestingCluster) baseChipCluster).testAddArguments((ChipClusters.UnitTestingCluster.TestAddArgumentsResponseCallback) obj, (Integer) map.get("arg1"), (Integer) map.get("arg2"));
    }
}
