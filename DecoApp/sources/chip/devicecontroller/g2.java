package chip.devicecontroller;

import androidx.constraintlayout.core.motion.utils.v;
import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import java.util.Map;
import java.util.Optional;

public final /* synthetic */ class g2 implements InteractionInfo.ClusterCommandFunction {
    public final void invokeCommand(ChipClusters.BaseChipCluster baseChipCluster, Object obj, Map map) {
        ((ChipClusters.TargetNavigatorCluster) baseChipCluster).navigateTarget((ChipClusters.TargetNavigatorCluster.NavigateTargetResponseCallback) obj, (Integer) map.get(v.a.M), (Optional) map.get("data"));
    }
}
