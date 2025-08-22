package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class w6 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.NetworkCommissioningCluster) baseChipCluster).scanNetworks((ChipClusters.NetworkCommissioningCluster.ScanNetworksResponseCallback) obj, (Optional) map.get(SmartBulb.KEY_SSID), (Optional) map.get("breadcrumb"));
    }
}
