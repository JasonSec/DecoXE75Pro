package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class u3 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.AccountLoginCluster) baseChipCluster).getSetupPIN((ChipClusters.AccountLoginCluster.GetSetupPINResponseCallback) obj, (String) map.get("tempAccountIdentifier"), 10000);
    }
}
