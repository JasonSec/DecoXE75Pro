package com.tplink.apps.data.parentalcontrols.onthego.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tplink.nbu.bean.kidshield.ProfileAppLimitRule;
import com.tplink.nbu.bean.kidshield.ProfileAppMetaData;
import com.tplink.nbu.bean.kidshield.ProfileBean;
import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import xd.b;

public class ProfileSummaryBean implements Parcelable {
    public static final Parcelable.Creator<ProfileSummaryBean> CREATOR = new a();
    private ProfileBean profileBean;
    private ProfileDetailBean profileDetailBean;
    private long profileTodayInUtcMilliseconds;

    class a implements Parcelable.Creator<ProfileSummaryBean> {
        a() {
        }

        /* renamed from: a */
        public ProfileSummaryBean createFromParcel(Parcel parcel) {
            return new ProfileSummaryBean(parcel);
        }

        /* renamed from: b */
        public ProfileSummaryBean[] newArray(int i10) {
            return new ProfileSummaryBean[i10];
        }
    }

    public ProfileSummaryBean() {
    }

    protected ProfileSummaryBean(Parcel parcel) {
        this.profileBean = (ProfileBean) parcel.readParcelable(ProfileBean.class.getClassLoader());
        this.profileDetailBean = (ProfileDetailBean) parcel.readParcelable(ProfileDetailBean.class.getClassLoader());
    }

    public ProfileSummaryBean(ProfileBean profileBean2, ProfileDetailBean profileDetailBean2) {
        this.profileBean = profileBean2;
        this.profileDetailBean = profileDetailBean2;
    }

    private List<String> filterDuplicateWebsite(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = new ArrayList(list).iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public int describeContents() {
        return 0;
    }

    public int getAdjustTime() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        Integer adjustTime = profileDetailBean2 != null ? profileDetailBean2.getTimeRestriction().getAdjustTime() : this.profileBean.getTerminalInfo().get(0).getAdjustTime();
        if (adjustTime == null) {
            return 0;
        }
        return adjustTime.intValue();
    }

    public String getAdvancedStatus() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 != null ? profileDetailBean2.getTerminalInfo() : this.profileBean.getTerminalInfo().get(0)).getAdvancedSetupStatus();
    }

    public String getAvatarId() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 != null ? profileDetailBean2.getProfileInfo() : this.profileBean.getProfileInfo()).getAvatarId();
    }

    public int getBlockDuration() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        Integer blockDuration = profileDetailBean2 != null ? profileDetailBean2.getTimeRestriction().getBlockDuration() : this.profileBean.getTerminalInfo().get(0).getBlockDuration();
        if (blockDuration == null) {
            return 0;
        }
        return blockDuration.intValue();
    }

    public String getBlockReason() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 == null || profileDetailBean2.getTimeRestriction() == null) ? this.profileBean.getTerminalInfo().get(0).getBlockReason() : this.profileDetailBean.getTimeRestriction().getBlockReason();
    }

    public long getBlockTime() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        Long blockTime = profileDetailBean2 != null ? profileDetailBean2.getTimeRestriction().getBlockTime() : this.profileBean.getTerminalInfo().get(0).getBlockTime();
        if (blockTime == null) {
            return 0;
        }
        return blockTime.longValue();
    }

    public Map<String, List<String>> getInstalledAppCategoryIdMap() {
        HashMap hashMap = new HashMap();
        for (ProfileAppMetaData next : getInstalledAppList()) {
            if (!b.i(next.getCategory())) {
                List list = (List) hashMap.get(next.getCategory());
                if (list == null) {
                    list = new ArrayList();
                    hashMap.put(next.getCategory(), list);
                }
                list.add(next.getAppId());
            }
        }
        return hashMap;
    }

    public List<ProfileAppMetaData> getInstalledAppList() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 == null || profileDetailBean2.getAppManagement() == null || this.profileDetailBean.getAppManagement().getInstalledAppList() == null) ? new ArrayList() : this.profileDetailBean.getAppManagement().getInstalledAppList();
    }

    public ProfileAppLimitRule getLimitRuleFromId(String str) {
        if (this.profileDetailBean == null || TextUtils.isEmpty(str)) {
            return null;
        }
        for (ProfileAppLimitRule next : this.profileDetailBean.getAppManagement().getAppLimit().getAppLimitRule()) {
            if (next.getLimitRuleId().equals(str)) {
                return next;
            }
        }
        return null;
    }

    public String getOnlineStatus() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return ((profileDetailBean2 == null || profileDetailBean2.getTerminalInfo() == null) ? this.profileBean.getTerminalInfo().get(0) : this.profileDetailBean.getTerminalInfo()).getOnlineStatus();
    }

    public ProfileBean getProfileBean() {
        return this.profileBean;
    }

    public List<String> getProfileBlackWebsiteList() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 == null || profileDetailBean2.getInternetContent().getBlackWebSiteList() == null) ? new ArrayList() : filterDuplicateWebsite(this.profileDetailBean.getInternetContent().getBlackWebSiteList());
    }

    public ProfileDetailBean getProfileDetailBean() {
        return this.profileDetailBean;
    }

    public String getProfileId() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 != null ? profileDetailBean2.getProfileInfo() : this.profileBean.getProfileInfo()).getProfileId();
    }

    public String getProfileName() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 != null ? profileDetailBean2.getProfileInfo() : this.profileBean.getProfileInfo()).getName();
    }

    public long getProfileTodayInUtcMilliseconds() {
        return this.profileTodayInUtcMilliseconds;
    }

    public List<String> getProfileWhiteWebsiteList() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 == null || profileDetailBean2.getInternetContent().getWhiteWebSiteList() == null) ? new ArrayList() : filterDuplicateWebsite(this.profileDetailBean.getInternetContent().getWhiteWebSiteList());
    }

    public String getTerminalId() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return ((profileDetailBean2 == null || profileDetailBean2.getTerminalInfo() == null) ? this.profileBean.getTerminalInfo().get(0) : this.profileDetailBean.getTerminalInfo()).getTerminalId();
    }

    public TerminalInfoBean getTerminalInfoBean() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 == null || profileDetailBean2.getTerminalInfo() == null) ? this.profileBean.getTerminalInfo().get(0) : this.profileDetailBean.getTerminalInfo();
    }

    public String getTerminalModel() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return ((profileDetailBean2 == null || profileDetailBean2.getTerminalInfo() == null) ? this.profileBean.getTerminalInfo().get(0) : this.profileDetailBean.getTerminalInfo()).getModel();
    }

    public String getTerminalName() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return ((profileDetailBean2 == null || profileDetailBean2.getTerminalInfo() == null) ? this.profileBean.getTerminalInfo().get(0) : this.profileDetailBean.getTerminalInfo()).getTerminalName();
    }

    public String getTerminalPlatform() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return ((profileDetailBean2 == null || profileDetailBean2.getTerminalInfo() == null) ? this.profileBean.getTerminalInfo().get(0) : this.profileDetailBean.getTerminalInfo()).getTerminalPlatform();
    }

    public String getTerminalStatus() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return ((profileDetailBean2 == null || profileDetailBean2.getTerminalInfo() == null) ? this.profileBean.getTerminalInfo().get(0) : this.profileDetailBean.getTerminalInfo()).getTerminalStatus();
    }

    public String getTerminalSystemVersion() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return ((profileDetailBean2 == null || profileDetailBean2.getTerminalInfo() == null) ? this.profileBean.getTerminalInfo().get(0) : this.profileDetailBean.getTerminalInfo()).getSystemVersion();
    }

    public String getTerminalTimeZone() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        String terminalZoneId = (profileDetailBean2 != null ? profileDetailBean2.getTerminalInfo() : this.profileBean.getTerminalInfo().get(0)).getTerminalZoneId();
        return terminalZoneId == null ? TimeZone.getDefault().getID() : terminalZoneId;
    }

    public String getTerminalType() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 != null ? profileDetailBean2.getTerminalInfo() : this.profileBean.getTerminalInfo().get(0)).getTerminalType();
    }

    public Integer getTodayScreenTimeLimit() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 == null || profileDetailBean2.getTimeRestriction() == null) ? (this.profileBean.getTerminalInfo().get(0).getAdjustTime() == null || this.profileBean.getTerminalInfo().get(0).getAdjustTime().intValue() != -1440) ? this.profileBean.getTerminalInfo().get(0).getTodayScreenTimeLimit() : this.profileBean.getTerminalInfo().get(0).getTodayScreenTimeUsed() : (this.profileDetailBean.getTimeRestriction().getAdjustTime() == null || this.profileDetailBean.getTimeRestriction().getAdjustTime().intValue() != -1440) ? this.profileDetailBean.getTimeRestriction().getTodayScreenTimeLimit() : this.profileDetailBean.getTimeRestriction().getTodayScreenTimeUsed();
    }

    public Integer getTodayScreenTimeUsed() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 == null || profileDetailBean2.getTimeRestriction() == null) ? this.profileBean.getTerminalInfo().get(0).getTodayScreenTimeUsed() : this.profileDetailBean.getTimeRestriction().getTodayScreenTimeUsed();
    }

    public boolean isAdvancedDevice() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return profileDetailBean2 != null ? "iOS".equalsIgnoreCase(profileDetailBean2.getTerminalInfo().getTerminalPlatform()) && (TerminalInfoBean.AdvancedStatus.SUPERVISED.equalsIgnoreCase(this.profileDetailBean.getTerminalInfo().getAdvancedSetupStatus()) || TerminalInfoBean.AdvancedStatus.PRESUPERVISED.equalsIgnoreCase(this.profileDetailBean.getTerminalInfo().getAdvancedSetupStatus()) || TerminalInfoBean.AdvancedStatus.PRE_UNCONTROLL.equalsIgnoreCase(this.profileDetailBean.getTerminalInfo().getAdvancedSetupStatus()) || TerminalInfoBean.AdvancedStatus.SUPERVISED_UNCONTROLL.equalsIgnoreCase(this.profileDetailBean.getTerminalInfo().getAdvancedSetupStatus())) : "iOS".equalsIgnoreCase(this.profileBean.getTerminalInfo().get(0).getTerminalPlatform()) && (TerminalInfoBean.AdvancedStatus.SUPERVISED.equalsIgnoreCase(this.profileBean.getTerminalInfo().get(0).getAdvancedSetupStatus()) || TerminalInfoBean.AdvancedStatus.PRESUPERVISED.equalsIgnoreCase(this.profileBean.getTerminalInfo().get(0).getAdvancedSetupStatus()) || TerminalInfoBean.AdvancedStatus.PRE_UNCONTROLL.equalsIgnoreCase(this.profileBean.getTerminalInfo().get(0).getAdvancedSetupStatus()) || TerminalInfoBean.AdvancedStatus.SUPERVISED_UNCONTROLL.equalsIgnoreCase(this.profileBean.getTerminalInfo().get(0).getAdvancedSetupStatus()));
    }

    public boolean isDeleted() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return profileDetailBean2 != null ? Boolean.TRUE.equals(profileDetailBean2.getTerminalInfo().getDeleted()) : Boolean.TRUE.equals(this.profileBean.getTerminalInfo().get(0).getDeleted());
    }

    public boolean isIOSPlatform() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return "iOS".equalsIgnoreCase((profileDetailBean2 != null ? profileDetailBean2.getTerminalInfo() : this.profileBean.getTerminalInfo().get(0)).getTerminalPlatform());
    }

    public boolean isShowAdvanced() {
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return profileDetailBean2 != null ? "iOS".equalsIgnoreCase(profileDetailBean2.getTerminalInfo().getTerminalPlatform()) && !TerminalInfoBean.AdvancedStatus.SUPERVISED.equalsIgnoreCase(this.profileDetailBean.getTerminalInfo().getAdvancedSetupStatus()) && !TerminalInfoBean.AdvancedStatus.PRE_UNCONTROLL.equalsIgnoreCase(this.profileDetailBean.getTerminalInfo().getAdvancedSetupStatus()) : "iOS".equalsIgnoreCase(this.profileBean.getTerminalInfo().get(0).getTerminalPlatform()) && !TerminalInfoBean.AdvancedStatus.SUPERVISED.equalsIgnoreCase(this.profileBean.getTerminalInfo().get(0).getAdvancedSetupStatus()) && !TerminalInfoBean.AdvancedStatus.PRE_UNCONTROLL.equalsIgnoreCase(this.profileBean.getTerminalInfo().get(0).getAdvancedSetupStatus());
    }

    public void readFromParcel(Parcel parcel) {
        this.profileBean = (ProfileBean) parcel.readParcelable(ProfileBean.class.getClassLoader());
        this.profileDetailBean = (ProfileDetailBean) parcel.readParcelable(ProfileDetailBean.class.getClassLoader());
        this.profileTodayInUtcMilliseconds = parcel.readLong();
    }

    public void setProfileBean(ProfileBean profileBean2) {
        this.profileBean = profileBean2;
    }

    public void setProfileDetailBean(ProfileDetailBean profileDetailBean2) {
        this.profileDetailBean = profileDetailBean2;
    }

    public void setProfileTodayInUtcMilliseconds(long j10) {
        this.profileTodayInUtcMilliseconds = j10;
    }

    public boolean timeLimitEnabled() {
        ProfileBean profileBean2 = this.profileBean;
        if (profileBean2 == null || profileBean2.getTerminalInfo() == null || this.profileBean.getTerminalInfo().isEmpty()) {
            return false;
        }
        ProfileDetailBean profileDetailBean2 = this.profileDetailBean;
        return (profileDetailBean2 == null || profileDetailBean2.getTimeRestriction() == null || this.profileDetailBean.getTimeRestriction().getTimeLimit() == null) ? Boolean.TRUE.equals(this.profileBean.getTerminalInfo().get(0).getTimeLimitEnable()) : this.profileDetailBean.getTimeRestriction().getTimeLimit().getEnable().booleanValue();
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.profileBean, i10);
        parcel.writeParcelable(this.profileDetailBean, i10);
        parcel.writeLong(this.profileTodayInUtcMilliseconds);
    }
}
