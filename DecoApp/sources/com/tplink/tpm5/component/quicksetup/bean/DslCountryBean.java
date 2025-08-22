package com.tplink.tpm5.component.quicksetup.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DslCountryBean {
    @SerializedName("region_list")
    private List<CountryBean> regionList;

    public static class CountryBean implements Parcelable {
        public static final Parcelable.Creator<CountryBean> CREATOR = new Parcelable.Creator<CountryBean>() {
            public CountryBean createFromParcel(Parcel parcel) {
                return new CountryBean(parcel);
            }

            public CountryBean[] newArray(int i10) {
                return new CountryBean[i10];
            }
        };
        private String country;
        private String name;
        private String timezone;

        public CountryBean() {
        }

        protected CountryBean(Parcel parcel) {
            this.country = parcel.readString();
            this.name = parcel.readString();
            this.timezone = parcel.readString();
        }

        public int describeContents() {
            return 0;
        }

        public String getCountry() {
            return this.country;
        }

        public String getName() {
            return this.name;
        }

        public String getTimezone() {
            return this.timezone;
        }

        public void setCountry(String str) {
            this.country = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setTimezone(String str) {
            this.timezone = str;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.country);
            parcel.writeString(this.name);
            parcel.writeString(this.timezone);
        }
    }

    public List<CountryBean> getRegionList() {
        return this.regionList;
    }

    public void setRegionList(List<CountryBean> list) {
        this.regionList = list;
    }
}
