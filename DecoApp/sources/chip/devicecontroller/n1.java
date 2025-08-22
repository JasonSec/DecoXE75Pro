package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class n1 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.ColorControlCluster) baseChipCluster).moveColor((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get("rateX"), (Integer) map.get("rateY"), (Integer) map.get("optionsMask"), (Integer) map.get("optionsOverride"));
    }
}
