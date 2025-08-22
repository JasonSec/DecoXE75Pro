package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class BandBean implements Serializable {
    private Boolean auto;
    @SerializedName("result_error_code")
    private Integer resultErrorCode;
    @SerializedName("selected_list")
    private List<String> selectedList;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int CONFLICT_WITH_CELL_LOCK_BOTH = 3;
        public static final int CONFLICT_WITH_CELL_LOCK_BOTH_NO_RANGE = 7;
        public static final int CONFLICT_WITH_CELL_LOCK_LTE = 1;
        public static final int CONFLICT_WITH_CELL_LOCK_LTE_NO_RANGE = 5;
        public static final int CONFLICT_WITH_CELL_LOCK_NR = 2;
        public static final int CONFLICT_WITH_CELL_LOCK_NR_NO_RANGE = 6;
        public static final int NO_CONFLICT = 0;
        public static final int NO_CONFLICT_NO_RANGE = 4;
    }

    public Boolean getAuto() {
        return this.auto;
    }

    public Integer getResultErrorCode() {
        return this.resultErrorCode;
    }

    public List<String> getSelectedList() {
        return this.selectedList;
    }

    public void setAuto(Boolean bool) {
        this.auto = bool;
    }

    public void setResultErrorCode(Integer num) {
        this.resultErrorCode = num;
    }

    public void setSelectedList(List<String> list) {
        this.selectedList = list;
    }
}
