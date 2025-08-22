package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import chip.platform.ConfigurationManager;
import java.util.Map;

public final /* synthetic */ class i9 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.AdministratorCommissioningCluster) baseChipCluster).openCommissioningWindow((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get("commissioningTimeout"), (byte[]) map.get("PAKEVerifier"), (Integer) map.get(ConfigurationManager.kConfigKey_SetupDiscriminator), (Long) map.get("iterations"), (byte[]) map.get(ConfigurationManager.kConfigKey_Spake2pSalt), 10000);
    }
}
