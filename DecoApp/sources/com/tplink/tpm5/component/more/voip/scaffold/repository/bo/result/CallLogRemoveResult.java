package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class CallLogRemoveResult {
    @SerializedName("call_log_list")
    private List<CallLogRemoveBean> callLogList;

    public static class CallLogRemoveBean {
        @SerializedName("error_code")
        private int errorCode;

        /* renamed from: id  reason: collision with root package name */
        private String f68783id;

        public int getErrorCode() {
            return this.errorCode;
        }

        public String getId() {
            return this.f68783id;
        }

        public void setErrorCode(int i10) {
            this.errorCode = i10;
        }

        public void setId(String str) {
            this.f68783id = str;
        }
    }

    public List<CallLogRemoveBean> getCallLogList() {
        return this.callLogList;
    }

    public void setCallLogList(List<CallLogRemoveBean> list) {
        this.callLogList = list;
    }
}
