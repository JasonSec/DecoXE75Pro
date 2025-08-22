package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class k3 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.ContentLauncherCluster) baseChipCluster).launchURL((ChipClusters.ContentLauncherCluster.LaunchResponseCallback) obj, (String) map.get("contentURL"), (Optional) map.get("displayString"), (Optional) map.get("brandingInformation"));
    }
}
