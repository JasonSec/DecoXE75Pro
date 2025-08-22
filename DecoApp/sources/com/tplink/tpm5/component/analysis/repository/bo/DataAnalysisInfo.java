package com.tplink.tpm5.component.analysis.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DataAnalysisInfo extends BaseAnalysisBean {
    private String mode;
    @SerializedName("re_list")
    private List<BaseAnalysisBean> reList;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DataAnalysisInfo dataAnalysisInfo = (DataAnalysisInfo) obj;
        String str = this.mode;
        if (str == null ? dataAnalysisInfo.mode != null : !str.equals(dataAnalysisInfo.mode)) {
            return false;
        }
        List<BaseAnalysisBean> list = this.reList;
        List<BaseAnalysisBean> list2 = dataAnalysisInfo.reList;
        return list != null ? list.equals(list2) : list2 == null;
    }

    public String getMode() {
        return this.mode;
    }

    public List<BaseAnalysisBean> getReList() {
        return this.reList;
    }

    public int hashCode() {
        String str = this.mode;
        int i10 = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<BaseAnalysisBean> list = this.reList;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode + i10;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setReList(List<BaseAnalysisBean> list) {
        this.reList = list;
    }
}
