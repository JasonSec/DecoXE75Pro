package com.tplink.nbu.bean.homecare;

import java.io.Serializable;
import java.util.List;

public class AdFilteringBean implements Serializable {
    private static final long serialVersionUID = -7942023439367744741L;
    private int adFilterCount;
    private List<Integer> dailyCountList;
    private int previousAdFilterCount;

    public int getAdFilterCount() {
        return this.adFilterCount;
    }

    public List<Integer> getDailyCountList() {
        return this.dailyCountList;
    }

    public int getPreviousAdFilterCount() {
        return this.previousAdFilterCount;
    }

    public void setAdFilterCount(int i10) {
        this.adFilterCount = i10;
    }

    public void setAdFilterCountList(List<Integer> list) {
        this.dailyCountList = list;
    }

    public void setPreviousAdFilterCount(int i10) {
        this.previousAdFilterCount = i10;
    }
}
