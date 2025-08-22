package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AutoInfantLoopContentV2 implements Serializable {
    @SerializedName("exc_task_list")
    private List<TriggerNotifyContentV2> executedTaskList = new ArrayList();

    public List<TriggerNotifyContentV2> getExecutedTaskList() {
        return this.executedTaskList;
    }

    public void setExecutedTaskList(List<TriggerNotifyContentV2> list) {
        this.executedTaskList = list;
    }
}
