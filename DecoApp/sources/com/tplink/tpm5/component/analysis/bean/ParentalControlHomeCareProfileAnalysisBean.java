package com.tplink.tpm5.component.analysis.bean;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.DpiMostUsedFragment;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareBedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOffTimeBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareTimeLimitsBean;
import com.tplink.tpm5.util.extensions.b;
import java.util.ArrayList;
import java.util.List;

public class ParentalControlHomeCareProfileAnalysisBean {
    private boolean isPurchased;
    private HomeCareProfileInfo profileInfo;
    @SerializedName("saveResult")
    private SaveResultType result;
    private String version;

    public static class HomeCareProfileInfo {
        private String age;
        private Integer avatar;
        @SerializedName("bed_time")
        private HomeCareBedTimeBean bedTimeBean;
        @SerializedName("categories_list")
        private List<String> categoriesList;
        @SerializedName("client_list")
        private List<ProfileClientBean> clientList;
        @SerializedName("off_time")
        private HomeCareOffTimeBean offTimeBean;
        @SerializedName("time_limits")
        private HomeCareTimeLimitsBean timeLimitsBean;
        @SerializedName("website_list")
        private List<String> websiteList;
        @SerializedName("white_list")
        private List<String> whiteList;
        private Byte workday;

        public static class ProfileClientBean {
            @SerializedName("client_type")
            private String clientType;
            private String mac;

            public ProfileClientBean() {
            }

            public ProfileClientBean(String str, String str2) {
                this.mac = str;
                this.clientType = str2;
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

        public HomeCareProfileInfo() {
        }

        public HomeCareProfileInfo(HomeCareOwnerBean homeCareOwnerBean, List<ClientBean> list, String str, Integer num) {
            this.avatar = generateAvatar(str);
            this.age = generateAge(num);
            this.clientList = generateClientList(list, homeCareOwnerBean.getClientList());
            this.workday = homeCareOwnerBean.getWorkday();
            this.categoriesList = homeCareOwnerBean.getCategoriesList();
            this.bedTimeBean = homeCareOwnerBean.getBedTimeBean();
            this.timeLimitsBean = homeCareOwnerBean.getTimeLimitsBean();
            this.offTimeBean = homeCareOwnerBean.getOffTimeBean();
            this.websiteList = homeCareOwnerBean.getWebsiteList();
            this.whiteList = homeCareOwnerBean.getWhiteList();
        }

        private String generateAge(Integer num) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 1; i10 < 18; i10++) {
                arrayList.add(Integer.toString(i10));
            }
            arrayList.add("18+");
            arrayList.add(DpiMostUsedFragment.M);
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

        private List<ProfileClientBean> generateClientList(List<ClientBean> list, List<String> list2) {
            ArrayList arrayList = new ArrayList();
            if (!(list == null || list2 == null || list2.isEmpty())) {
                for (ClientBean next : list) {
                    if (list2.contains(next.getMac())) {
                        arrayList.add(new ProfileClientBean(next.getMac(), b.Q(next)));
                    }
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

        public HomeCareBedTimeBean getBedTimeBean() {
            return this.bedTimeBean;
        }

        public List<String> getCategoriesList() {
            return this.categoriesList;
        }

        public List<ProfileClientBean> getClientList() {
            return this.clientList;
        }

        public HomeCareOffTimeBean getOffTimeBean() {
            return this.offTimeBean;
        }

        public HomeCareTimeLimitsBean getTimeLimitsBean() {
            return this.timeLimitsBean;
        }

        public List<String> getWebsiteList() {
            return this.websiteList;
        }

        public List<String> getWhiteList() {
            return this.whiteList;
        }

        public Byte getWorkday() {
            return this.workday;
        }

        public void setAge(String str) {
            this.age = str;
        }

        public void setAvatar(Integer num) {
            this.avatar = num;
        }

        public void setBedTimeBean(HomeCareBedTimeBean homeCareBedTimeBean) {
            this.bedTimeBean = homeCareBedTimeBean;
        }

        public void setCategoriesList(List<String> list) {
            this.categoriesList = list;
        }

        public void setClientList(List<ProfileClientBean> list) {
            this.clientList = list;
        }

        public void setOffTimeBean(HomeCareOffTimeBean homeCareOffTimeBean) {
            this.offTimeBean = homeCareOffTimeBean;
        }

        public void setTimeLimitsBean(HomeCareTimeLimitsBean homeCareTimeLimitsBean) {
            this.timeLimitsBean = homeCareTimeLimitsBean;
        }

        public void setWebsiteList(List<String> list) {
            this.websiteList = list;
        }

        public void setWhiteList(List<String> list) {
            this.whiteList = list;
        }

        public void setWorkday(Byte b10) {
            this.workday = b10;
        }
    }

    public HomeCareProfileInfo getProfileInfo() {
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

    public void setProfileInfo(HomeCareProfileInfo homeCareProfileInfo) {
        this.profileInfo = homeCareProfileInfo;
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
