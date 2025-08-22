package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.List;

public class TerminalInsightsBean {
    private List<AppUsedTimeBean> appUsedTimeList;
    private Long elapsedTime;
    private List<Long> elapsedTimeList;
    private List<WebsiteBean> filterWebsiteList;
    private String terminalZoneId;
    private long timestamp;
    private List<WebsiteBean> visitWebsiteList;

    public static class AppUsedTimeBean {
        private String appId;
        private String appName;
        private long screenTime;

        public AppUsedTimeBean() {
        }

        public AppUsedTimeBean(String str, String str2, long j10) {
            this.appId = str;
            this.appName = str2;
            this.screenTime = j10;
        }

        public String getAppId() {
            return this.appId;
        }

        public String getAppName() {
            return this.appName;
        }

        public long getScreenTime() {
            return this.screenTime;
        }

        public void setAppId(String str) {
            this.appId = str;
        }

        public void setAppName(String str) {
            this.appName = str;
        }

        public void setScreenTime(long j10) {
            this.screenTime = j10;
        }
    }

    public static class WebsiteBean implements Parcelable, Comparable<WebsiteBean>, Serializable {
        public static final Parcelable.Creator<WebsiteBean> CREATOR = new Parcelable.Creator<WebsiteBean>() {
            public WebsiteBean createFromParcel(Parcel parcel) {
                return new WebsiteBean(parcel);
            }

            public WebsiteBean[] newArray(int i10) {
                return new WebsiteBean[i10];
            }
        };
        private int count;
        private int flow;
        private int spendTime;
        private String url;

        public WebsiteBean() {
        }

        private WebsiteBean(Parcel parcel) {
            this.url = parcel.readString();
            this.count = parcel.readInt();
            this.spendTime = parcel.readInt();
            this.flow = parcel.readInt();
        }

        public WebsiteBean(String str, int i10, int i11) {
            this.url = str;
            this.count = i10;
            this.spendTime = i11;
        }

        public WebsiteBean(String str, int i10, int i11, int i12) {
            this.url = str;
            this.count = i10;
            this.spendTime = i11;
            this.flow = i12;
        }

        public int compareTo(WebsiteBean websiteBean) {
            if (getCount() > websiteBean.getCount()) {
                return -1;
            }
            if (getCount() < websiteBean.getCount()) {
                return 1;
            }
            if (getSpendTime() > websiteBean.getSpendTime()) {
                return -1;
            }
            if (getSpendTime() < websiteBean.getSpendTime()) {
                return 1;
            }
            return Integer.compare(websiteBean.getFlow(), getFlow());
        }

        public int describeContents() {
            return 0;
        }

        public int getCount() {
            return this.count;
        }

        public int getFlow() {
            return this.flow;
        }

        public int getSpendTime() {
            return this.spendTime;
        }

        public String getUrl() {
            return this.url;
        }

        public void setCount(int i10) {
            this.count = i10;
        }

        public void setFlow(int i10) {
            this.flow = i10;
        }

        public void setSpendTime(int i10) {
            this.spendTime = i10;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.url);
            parcel.writeInt(this.count);
            parcel.writeInt(this.spendTime);
            parcel.writeInt(this.flow);
        }
    }

    public List<AppUsedTimeBean> getAppUsedTimeList() {
        return this.appUsedTimeList;
    }

    public Long getElapsedTime() {
        return this.elapsedTime;
    }

    public List<Long> getElapsedTimeList() {
        return this.elapsedTimeList;
    }

    public List<WebsiteBean> getFilterWebsiteList() {
        return this.filterWebsiteList;
    }

    public String getTerminalZoneId() {
        return this.terminalZoneId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public List<WebsiteBean> getVisitWebsiteList() {
        return this.visitWebsiteList;
    }

    public void setAppUsedTimeList(List<AppUsedTimeBean> list) {
        this.appUsedTimeList = list;
    }

    public void setElapsedTime(Long l10) {
        this.elapsedTime = l10;
    }

    public void setElapsedTimeList(List<Long> list) {
        this.elapsedTimeList = list;
    }

    public void setFilterWebsiteList(List<WebsiteBean> list) {
        this.filterWebsiteList = list;
    }

    public void setTerminalZoneId(String str) {
        this.terminalZoneId = str;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setVisitWebsiteList(List<WebsiteBean> list) {
        this.visitWebsiteList = list;
    }
}
