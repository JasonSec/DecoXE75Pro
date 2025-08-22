package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class e3 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.KeypadInputCluster) baseChipCluster).sendKey((ChipClusters.KeypadInputCluster.SendKeyResponseCallback) obj, (Integer) map.get("keyCode"));
    }
}
