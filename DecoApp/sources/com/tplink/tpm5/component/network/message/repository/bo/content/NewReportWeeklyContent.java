package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class NewReportWeeklyContent implements Serializable {
    @SerializedName("date_range")
    private String dateRange;

    public String getDateRange() {
        return this.dateRange;
    }

    public void setDateRange(String str) {
        this.dateRange = str;
    }
}
