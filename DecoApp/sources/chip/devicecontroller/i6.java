package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class i6 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.OtaSoftwareUpdateProviderCluster) baseChipCluster).queryImage((ChipClusters.OtaSoftwareUpdateProviderCluster.QueryImageResponseCallback) obj, (Integer) map.get("vendorId"), (Integer) map.get("productId"), (Long) map.get("softwareVersion"), (ArrayList) map.get("protocolsSupported"), (Optional) map.get("hardwareVersion"), (Optional) map.get("location"), (Optional) map.get("requestorCanConsent"), (Optional) map.get("metadataForProvider"));
    }
}
