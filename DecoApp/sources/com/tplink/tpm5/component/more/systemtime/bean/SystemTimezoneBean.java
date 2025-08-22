package com.tplink.tpm5.component.more.systemtime.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.systemtime.repository.bo.SystemRegionAdapter;
import java.io.Serializable;
import java.util.List;

@Keep
public class SystemTimezoneBean {
    @SerializedName("timezone_list")
    private List<TimezoneInfo> TimezoneInfoList;
    private long timestamp;
    private int version;

    @Keep
    public static class TimezoneInfo implements Serializable {
        private static final long serialVersionUID = -5506731869445527384L;
        @JsonAdapter(SystemRegionAdapter.class)
        private String name;
        private int timezone;

        public String getName() {
            return this.name;
        }

        public int getTimezone() {
            return this.timezone;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setTimezone(int i10) {
            this.timezone = i10;
        }
    }

    public List<TimezoneInfo> getTimeZoneInfoList() {
        return this.TimezoneInfoList;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getVersion() {
        return this.version;
    }

    public void setTimeZoneInfoList(List<TimezoneInfo> list) {
        this.TimezoneInfoList = list;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setVersion(int i10) {
        this.version = i10;
    }
}
