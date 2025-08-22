package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import rd.b;

public class ActiveMoreSearchAnalysisBean {
    private List<String> history;
    @SerializedName("history_count")
    private int historyCount;

    public ActiveMoreSearchAnalysisBean() {
    }

    public ActiveMoreSearchAnalysisBean(List<String> list, int i10) {
        this.history = list;
        this.historyCount = i10;
    }

    public List<String> getHistory() {
        return this.history;
    }

    public int getHistoryCount() {
        return this.historyCount;
    }

    public void setHistory(List<String> list) {
        this.history = list;
    }

    public void setHistoryCount(int i10) {
        this.historyCount = i10;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
