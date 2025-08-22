package chip.devicecontroller;

import chip.devicecontroller.model.ChipAttributePath;
import chip.devicecontroller.model.ChipEventPath;
import chip.devicecontroller.model.NodeState;

public interface ReportCallback {
    void onDone() {
    }

    void onError(ChipAttributePath chipAttributePath, ChipEventPath chipEventPath, Exception exc);

    void onReport(NodeState nodeState);
}
