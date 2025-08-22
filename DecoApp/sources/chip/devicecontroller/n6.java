package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class n6 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.OtaSoftwareUpdateRequestorCluster) baseChipCluster).announceOtaProvider((ChipClusters.DefaultClusterCallback) obj, (Long) map.get("providerNodeId"), (Integer) map.get("vendorId"), (Integer) map.get("announcementReason"), (Optional) map.get("metadataForNode"), (Integer) map.get("endpoint"));
    }
}
