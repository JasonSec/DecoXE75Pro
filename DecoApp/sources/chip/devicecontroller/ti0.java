package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class ti0 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.ThermostatCluster) baseChipCluster).writeOccupiedCoolingSetpointAttribute((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get("value"));
    }
}
