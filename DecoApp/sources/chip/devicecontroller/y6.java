package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class y6 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.NetworkCommissioningCluster) baseChipCluster).addOrUpdateWiFiNetwork((ChipClusters.NetworkCommissioningCluster.NetworkConfigResponseCallback) obj, (byte[]) map.get(SmartBulb.KEY_SSID), (byte[]) map.get("credentials"), (Optional) map.get("breadcrumb"));
    }
}
