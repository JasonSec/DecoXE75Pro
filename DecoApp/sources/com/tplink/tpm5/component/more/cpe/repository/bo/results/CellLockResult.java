package com.tplink.tpm5.component.more.cpe.repository.bo.results;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class CellLockResult {
    @SerializedName("result_error_code")
    private Integer resultErrorCode;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int SET_SUCCESS_NO_CONFLICT = 0;
        public static final int SET_SUCCESS_WITH_CONFLICT = 1;
    }

    public CellLockResult() {
    }

    public CellLockResult(Integer num) {
        this.resultErrorCode = num;
    }

    public Integer getResultErrorCode() {
        return this.resultErrorCode;
    }

    public void setResultErrorCode(Integer num) {
        this.resultErrorCode = num;
    }
}
