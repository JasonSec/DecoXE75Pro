package com.tplink.tpm5.component.analysis.bean;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.FilterLevelDetailBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.TimeLimitBean;
import com.tplink.tpm5.util.extensions.b;
import java.util.ArrayList;
import java.util.List;

public class ParentalControlTmProfileAnalysisBean {
    private boolean isPurchased;
    private TmProfileInfo profileInfo;
    @SerializedName("saveResult")
    private SaveResultType result;
    private String version;

    public static class ProfileClientBean {
        @SerializedName("client_type")
        private String clientType;
        private String mac;

        public ProfileClientBean() {
        }

        public ProfileClientBean(String str, String str2) {
            this.mac = str;
            this.clientType = b.S(str2);
        }

        public String getClientType() {
            return this.clientType;
        }

        public String getMac() {
            return this.mac;
        }

        public void setClientType(String str) {
            this.clientType = str;
        }

        public void setMac(String str) {
            this.mac = str;
        }
    }

    public static class TmProfileInfo {
        private String age;
        private Integer avatar;
        @SerializedName("bed_time")
        private BedTimeBean bedTimeBean;
        @SerializedName("client_list")
        private List<ProfileClientBean> clientBean = new ArrayList();
        @SerializedName("filter_level")
        private EnumTMPParentalControlFilterLevel filterLevel;
        @SerializedName("filter_level_detail")
        private FilterLevelDetailBean filterLevelDetailBean;
        @SerializedName("time_limits")
        private TimeLimitBean timeLimitBean;
        private Integer workday;

        public TmProfileInfo() {
        }

        public TmProfileInfo(OwnerBean ownerBean, String str, Integer num) {
            this.avatar = generateAvatar(str);
            this.age = generateAge(num);
            this.clientBean = generateClientList(ownerBean.getClientBean());
            this.filterLevel = ownerBean.getFilterLevel();
            this.filterLevelDetailBean = ownerBean.getFilterLevelDetailBean();
            this.timeLimitBean = ownerBean.getTimeLimitBean();
            this.bedTimeBean = ownerBean.getBedTimeBean();
            this.workday = ownerBean.getWorkday();
        }

        private String generateAge(Integer num) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("0-7");
            arrayList.add("8-12");
            arrayList.add("13-17");
            arrayList.add("18+");
            if (num == null || num.intValue() < 0 || num.intValue() >= arrayList.size()) {
                return null;
            }
            return (String) arrayList.get(num.intValue());
        }

        private Integer generateAvatar(String str) {
            char c10 = 65535;
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            str.hashCode();
            switch (str.hashCode()) {
                case -1838436441:
                    if (str.equals("teenageBoy")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1156811743:
                    if (str.equals("teenageGirl")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 97740:
                    if (str.equals("boy")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 107866:
                    if (str.equals("man")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 3173020:
                    if (str.equals("girl")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 113313666:
                    if (str.equals("woman")) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    return 4;
                case 1:
                    return 3;
                case 2:
                    return 2;
                case 3:
                    return 6;
                case 4:
                    return 1;
                case 5:
                    return 5;
                default:
                    return -1;
            }
        }

        private List<ProfileClientBean> generateClientList(List<OwnerClientBean> list) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (OwnerClientBean next : list) {
                    arrayList.add(new ProfileClientBean(next.getMacAddress(), next.getClientType().getName()));
                }
            }
            return arrayList;
        }

        public String getAge() {
            return this.age;
        }

        public Integer getAvatar() {
            return this.avatar;
        }

        public BedTimeBean getBedTimeBean() {
            return this.bedTimeBean;
        }

        public List<ProfileClientBean> getClientBean() {
            return this.clientBean;
        }

        public EnumTMPParentalControlFilterLevel getFilterLevel() {
            return this.filterLevel;
        }

        public FilterLevelDetailBean getFilterLevelDetailBean() {
            return this.filterLevelDetailBean;
        }

        public TimeLimitBean getTimeLimitBean() {
            return this.timeLimitBean;
        }

        public Integer getWorkday() {
            return this.workday;
        }

        public void setAge(String str) {
            this.age = str;
        }

        public void setAvatar(Integer num) {
            this.avatar = num;
        }

        public void setBedTimeBean(BedTimeBean bedTimeBean2) {
            this.bedTimeBean = bedTimeBean2;
        }

        public void setClientBean(List<ProfileClientBean> list) {
            this.clientBean = list;
        }

        public void setFilterLevel(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
            this.filterLevel = enumTMPParentalControlFilterLevel;
        }

        public void setFilterLevelDetailBean(FilterLevelDetailBean filterLevelDetailBean2) {
            this.filterLevelDetailBean = filterLevelDetailBean2;
        }

        public void setTimeLimitBean(TimeLimitBean timeLimitBean2) {
            this.timeLimitBean = timeLimitBean2;
        }

        public void setWorkday(Integer num) {
            this.workday = num;
        }
    }

    public ParentalControlTmProfileAnalysisBean() {
    }

    public ParentalControlTmProfileAnalysisBean(OwnerBean ownerBean, boolean z10, String str, Integer num, boolean z11) {
        transVersion(z10);
        this.profileInfo = new TmProfileInfo(ownerBean, str, num);
        this.result = z11 ? SaveResultType.SUCCESS : SaveResultType.FAIL;
    }

    private void transVersion(boolean z10) {
        this.version = z10 ? "homecare" : "tm";
    }

    public TmProfileInfo getProfileInfo() {
        return this.profileInfo;
    }

    public SaveResultType getResult() {
        return this.result;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isPurchased() {
        return this.isPurchased;
    }

    public void setProfileInfo(TmProfileInfo tmProfileInfo) {
        this.profileInfo = tmProfileInfo;
    }

    public void setPurchased(boolean z10) {
        this.isPurchased = z10;
    }

    public void setResult(SaveResultType saveResultType) {
        this.result = saveResultType;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    @NonNull
    public String toString() {
        return rd.b.a().z(this);
    }
}
