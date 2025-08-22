package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import chip.devicecontroller.ChipStructs;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class i3 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.ContentLauncherCluster) baseChipCluster).launchContent((ChipClusters.ContentLauncherCluster.LaunchResponseCallback) obj, (ChipStructs.ContentLauncherClusterContentSearch) map.get("search"), (Boolean) map.get("autoPlay"), (Optional) map.get("data"));
    }
}
