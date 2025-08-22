package com.tplink.tpm5.component.antivirus.tm.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.HistoryInfoBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class HistoryListResult implements Serializable {
    @SerializedName("history_list")
    private List<HistoryInfoBean> historyList = new ArrayList();

    public void clear() {
        this.historyList.clear();
    }

    public List<HistoryInfoBean> getHistoryList() {
        return this.historyList;
    }

    public void remove(List<Integer> list) {
        for (Integer next : list) {
            Iterator<HistoryInfoBean> it2 = this.historyList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                HistoryInfoBean next2 = it2.next();
                if (next2.getEventId() == next.intValue()) {
                    this.historyList.remove(next2);
                    break;
                }
            }
        }
    }

    public void setHistoryList(List<HistoryInfoBean> list) {
        this.historyList = list;
    }
}
