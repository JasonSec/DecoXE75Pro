package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import chip.devicecontroller.ChipStructs;
import java.util.Map;

public final /* synthetic */ class g0 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.DoorLockCluster) baseChipCluster).getCredentialStatus((ChipClusters.DoorLockCluster.GetCredentialStatusResponseCallback) obj, (ChipStructs.DoorLockClusterDlCredential) map.get("credential"));
    }
}
