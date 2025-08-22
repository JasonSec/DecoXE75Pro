package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import chip.devicecontroller.ChipStructs;
import java.util.Map;

public final /* synthetic */ class e0 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.DoorLockCluster) baseChipCluster).setCredential((ChipClusters.DoorLockCluster.SetCredentialResponseCallback) obj, (Integer) map.get("operationType"), (ChipStructs.DoorLockClusterDlCredential) map.get("credential"), (byte[]) map.get("credentialData"), (Integer) map.get("userIndex"), (Integer) map.get("userStatus"), (Integer) map.get("userType"), 10000);
    }
}
