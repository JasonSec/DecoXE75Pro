package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class u implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.DoorLockCluster) baseChipCluster).setHolidaySchedule((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get("holidayIndex"), (Long) map.get("localStartTime"), (Long) map.get("localEndTime"), (Integer) map.get("operatingMode"));
    }
}
