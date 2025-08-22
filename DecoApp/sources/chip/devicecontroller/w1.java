package chip.devicecontroller;

import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import com.tplink.lib.networktoolsbox.common.utils.h;
import java.util.Map;

public final /* synthetic */ class w1 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.ColorControlCluster) baseChipCluster).colorLoopSet((ChipClusters.DefaultClusterCallback) obj, (Integer) map.get("updateFlags"), (Integer) map.get(h.f54092e), (Integer) map.get("direction"), (Integer) map.get("time"), (Integer) map.get("startHue"), (Integer) map.get("optionsMask"), (Integer) map.get("optionsOverride"));
    }
}
