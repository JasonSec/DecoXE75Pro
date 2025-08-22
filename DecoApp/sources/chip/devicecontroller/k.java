package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class k implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.DoorLockCluster) baseChipCluster).setWeekDaySchedule((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get("weekDayIndex"), (Integer) map.get("userIndex"), (Integer) map.get("daysMask"), (Integer) map.get("startHour"), (Integer) map.get("startMinute"), (Integer) map.get("endHour"), (Integer) map.get("endMinute"));
    }
}
