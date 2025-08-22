package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class g5 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.OnOffCluster) baseChipCluster).onWithTimedOff((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get("onOffControl"), (Integer) map.get("onTime"), (Integer) map.get("offWaitTime"));
    }
}
