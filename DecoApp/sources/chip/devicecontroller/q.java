package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;

public final /* synthetic */ class q implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.DoorLockCluster) baseChipCluster).getYearDaySchedule((ChipClusters.DoorLockCluster.GetYearDayScheduleResponseCallback) obj, (Integer) map.get("yearDayIndex"), (Integer) map.get("userIndex"));
    }
}
