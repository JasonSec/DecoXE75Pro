package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class NumberRemoveResult {
    @SerializedName("number_list")
    private List<Number> numberList;

    public static class Number {
        @SerializedName("error_code")
        private int errorCode;

        /* renamed from: id  reason: collision with root package name */
        private String f68785id;

        public int getErrorCode() {
            return this.errorCode;
        }

        public String getId() {
            return this.f68785id;
        }

        public void setErrorCode(int i10) {
            this.errorCode = i10;
        }

        public void setId(String str) {
            this.f68785id = str;
        }
    }

    public List<Number> getNumberList() {
        return this.numberList;
    }

    public void setNumberList(List<Number> list) {
        this.numberList = list;
    }
}
