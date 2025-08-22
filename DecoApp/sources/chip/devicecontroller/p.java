package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class p implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.DoorLockCluster) baseChipCluster).setYearDaySchedule((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get("yearDayIndex"), (Integer) map.get("userIndex"), (Long) map.get("localStartTime"), (Long) map.get("localEndTime"));
    }
}
