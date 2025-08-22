package com.tplink.nbu.bean.kidshield;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class ProfileInternetContentBean implements Parcelable {
    public static final Parcelable.Creator<ProfileInternetContentBean> CREATOR = new Parcelable.Creator<ProfileInternetContentBean>() {
        public ProfileInternetContentBean createFromParcel(Parcel parcel) {
            return new ProfileInternetContentBean(parcel);
        }

        public ProfileInternetContentBean[] newArray(int i10) {
            return new ProfileInternetContentBean[i10];
        }
    };
    private List<String> blackWebSiteList;
    private List<String> categoryList;
    private Boolean safeSearch;
    private WebFilteringBean webFiltering;
    private List<String> whiteWebSiteList;
    private Boolean youTubeRestricted;

    public static class WebFilteringBean implements Parcelable {
        public static final Parcelable.Creator<WebFilteringBean> CREATOR = new Parcelable.Creator<WebFilteringBean>() {
            public WebFilteringBean createFromParcel(Parcel parcel) {
                return new WebFilteringBean(parcel);
            }

            public WebFilteringBean[] newArray(int i10) {
                return new WebFilteringBean[i10];
            }
        };
        private Boolean explicitContent;

        public WebFilteringBean() {
        }

        protected WebFilteringBean(Parcel parcel) {
            this.explicitContent = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        }

        public int describeContents() {
            return 0;
        }

        public Boolean getExplicitContent() {
            return this.explicitContent;
        }

        public void readFromParcel(Parcel parcel) {
            this.explicitContent = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        }

        public void setExplicitContent(Boolean bool) {
            this.explicitContent = bool;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeValue(this.explicitContent);
        }
    }

    public ProfileInternetContentBean() {
    }

    protected ProfileInternetContentBean(Parcel parcel) {
        this.blackWebSiteList = parcel.createStringArrayList();
        this.whiteWebSiteList = parcel.createStringArrayList();
        this.categoryList = parcel.createStringArrayList();
        this.webFiltering = (WebFilteringBean) parcel.readParcelable(WebFilteringBean.class.getClassLoader());
        Class<Boolean> cls = Boolean.class;
        this.safeSearch = (Boolean) parcel.readValue(cls.getClassLoader());
        this.youTubeRestricted = (Boolean) parcel.readValue(cls.getClassLoader());
    }

    public int describeContents() {
        return 0;
    }

    public List<String> getBlackWebSiteList() {
        return this.blackWebSiteList;
    }

    public List<String> getCategoryList() {
        return this.categoryList;
    }

    public Boolean getSafeSearch() {
        return this.safeSearch;
    }

    public WebFilteringBean getWebFiltering() {
        return this.webFiltering;
    }

    public List<String> getWhiteWebSiteList() {
        return this.whiteWebSiteList;
    }

    public Boolean getYouTubeRestricted() {
        return this.youTubeRestricted;
    }

    public void readFromParcel(Parcel parcel) {
        this.blackWebSiteList = parcel.createStringArrayList();
        this.whiteWebSiteList = parcel.createStringArrayList();
        this.categoryList = parcel.createStringArrayList();
        this.webFiltering = (WebFilteringBean) parcel.readParcelable(WebFilteringBean.class.getClassLoader());
        Class<Boolean> cls = Boolean.class;
        this.safeSearch = (Boolean) parcel.readValue(cls.getClassLoader());
        this.youTubeRestricted = (Boolean) parcel.readValue(cls.getClassLoader());
    }

    public void setBlackWebSiteList(List<String> list) {
        this.blackWebSiteList = list;
    }

    public void setCategoryList(List<String> list) {
        this.categoryList = list;
    }

    public void setSafeSearch(Boolean bool) {
        this.safeSearch = bool;
    }

    public void setWebFiltering(WebFilteringBean webFilteringBean) {
        this.webFiltering = webFilteringBean;
    }

    public void setWhiteWebSiteList(List<String> list) {
        this.whiteWebSiteList = list;
    }

    public void setYouTubeRestricted(Boolean bool) {
        this.youTubeRestricted = bool;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.blackWebSiteList);
        parcel.writeStringList(this.whiteWebSiteList);
        parcel.writeStringList(this.categoryList);
        parcel.writeParcelable(this.webFiltering, i10);
        parcel.writeValue(this.safeSearch);
        parcel.writeValue(this.youTubeRestricted);
    }
}
