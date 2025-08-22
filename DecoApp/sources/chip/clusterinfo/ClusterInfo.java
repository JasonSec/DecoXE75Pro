package chip.clusterinfo;

import chip.devicecontroller.ChipClusters;
import java.util.Map;

public class ClusterInfo {
    private final Map<String, InteractionInfo> commands;
    private final ClusterConstructor createClusterFunction;

    @FunctionalInterface
    public interface ClusterConstructor {
        ChipClusters.BaseChipCluster create(Long l10, int i10);
    }

    public ClusterInfo(ClusterConstructor clusterConstructor, Map<String, InteractionInfo> map) {
        this.createClusterFunction = clusterConstructor;
        this.commands = map;
    }

    public void combineCommands(Map<String, InteractionInfo> map) {
        this.commands.putAll(map);
    }

    public Map<String, InteractionInfo> getCommands() {
        return this.commands;
    }

    public ClusterConstructor getCreateClusterFunction() {
        return this.createClusterFunction;
    }
}
