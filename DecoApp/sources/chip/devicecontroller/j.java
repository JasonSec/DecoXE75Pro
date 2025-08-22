package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class j implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.DoorLockCluster) baseChipCluster).unlockWithTimeout((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get(RtspHeaders.Values.TIMEOUT), (Optional) map.get("pinCode"), 10000);
    }
}
