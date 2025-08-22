package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class OwnerBean implements Comparable<OwnerBean> {
    @SerializedName("app_block")
    private AppBlockBean appBlockBean;
    private Boolean available;
    @SerializedName("bed_time")
    private BedTimeBean bedTimeBean;
    @SerializedName("categories_list")
    private List<String> categoriesList;
    @SerializedName("client_list")
    private List<String> clientList;
    @SerializedName("dpi_app_allow")
    private DpiAppAllowBean dpiAppAllow;
    @SerializedName("dpi_app_limit")
    private DpiAppLimitBean dpiAppLimit;
    @SerializedName("dpi_filter_category")
    private DpiFilterCategoryBean dpiFilterCategory;
    @SerializedName("internet_blocked")
    private Boolean internetBlocked;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("off_time")
    private OffTimeBean offTimeBean;
    @SerializedName("online_time_difference")
    private Integer onlineTimeDiff;
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("safe_search")
    private SafeSearchBean safeSearchBean;
    @SerializedName("time_limits")
    private TimeLimitsBean timeLimitsBean;
    @SerializedName("today_allow_max_time")
    private Integer todayAllowMaxTime;
    @SerializedName("today_online_time")
    private Integer todayOnlineTime;
    @SerializedName("tp_filter_category")
    private TpFilterCategoryBean tpFilterCategoryBean;
    @SerializedName("website_list")
    private List<String> websiteList;
    @SerializedName("white_list")
    private List<String> whiteList;
    private Byte workday;
    @SerializedName("youtube_restricted")
    private YoutubeRestrictedBean youtubeRestrictedBean;

    public OwnerBean() {
    }

    public OwnerBean(String str) {
        this.ownerId = str;
    }

    public OwnerBean(String str, int i10) {
        this.ownerId = str;
        this.todayAllowMaxTime = Integer.valueOf(i10);
    }

    public OwnerBean(String str, AppBlockBean appBlockBean2) {
        this.ownerId = str;
        this.appBlockBean = appBlockBean2;
    }

    public OwnerBean(String str, BedTimeBean bedTimeBean2) {
        this.ownerId = str;
        this.bedTimeBean = bedTimeBean2;
    }

    public OwnerBean(String str, DpiAppAllowBean dpiAppAllowBean) {
        this.ownerId = str;
        this.dpiAppAllow = dpiAppAllowBean;
    }

    public OwnerBean(String str, DpiAppLimitBean dpiAppLimitBean) {
        this.ownerId = str;
        this.dpiAppLimit = dpiAppLimitBean;
    }

    public OwnerBean(String str, DpiFilterCategoryBean dpiFilterCategoryBean) {
        this.ownerId = str;
        this.dpiFilterCategory = dpiFilterCategoryBean;
    }

    public OwnerBean(String str, OffTimeBean offTimeBean2) {
        this.ownerId = str;
        this.offTimeBean = offTimeBean2;
    }

    public OwnerBean(String str, SafeSearchBean safeSearchBean2) {
        this.ownerId = str;
        this.safeSearchBean = safeSearchBean2;
    }

    public OwnerBean(String str, TimeLimitsBean timeLimitsBean2) {
        this.ownerId = str;
        this.timeLimitsBean = timeLimitsBean2;
    }

    public OwnerBean(String str, YoutubeRestrictedBean youtubeRestrictedBean2) {
        this.ownerId = str;
        this.youtubeRestrictedBean = youtubeRestrictedBean2;
    }

    public OwnerBean(String str, String str2) {
        this.ownerId = str;
        this.name = str2;
    }

    public OwnerBean(String str, List<String> list) {
        this.ownerId = str;
        this.clientList = list;
    }

    public OwnerBean(String str, boolean z10) {
        this.ownerId = str;
        this.internetBlocked = Boolean.valueOf(z10);
    }

    private boolean handleConflictApp(Map<Integer, List<Integer>> map, List<Integer> list, List<Integer> list2, List<Integer> list3, List<Integer> list4) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        if (list3 == null) {
            list3 = new ArrayList<>();
        }
        if (list4 == null) {
            list4 = new ArrayList<>();
        }
        boolean z10 = false;
        for (Integer next : list) {
            if (list3.contains(next)) {
                list3.remove(next);
                z10 = true;
            }
            Iterator<Integer> it2 = list4.iterator();
            while (it2.hasNext()) {
                Integer next2 = it2.next();
                List list5 = map.get(next);
                if (list5 != null && list5.contains(next2)) {
                    it2.remove();
                }
            }
        }
        for (Integer num : new ArrayList(list3)) {
            if (isAppInCategory(map, num, list4, list2)) {
                list3.remove(num);
                z10 = true;
            }
        }
        ArrayList arrayList = new ArrayList(list4);
        for (Integer next3 : list2) {
            if (arrayList.contains(next3)) {
                list4.remove(next3);
                z10 = true;
            }
        }
        return z10;
    }

    private boolean isAppInCategory(Map<Integer, List<Integer>> map, Integer num, List<Integer> list, List<Integer> list2) {
        List list3 = map.get(num);
        boolean z10 = false;
        if (list3 != null) {
            ArrayList arrayList = new ArrayList(list3);
            for (Integer next : list2) {
                if (list3.contains(next)) {
                    arrayList.remove(next);
                    z10 = true;
                }
            }
            if (z10) {
                list.addAll(arrayList);
            }
        }
        return z10;
    }

    private boolean isAppListNotEmpty(List<Integer> list, List<Integer> list2) {
        return (list != null && !list.isEmpty()) || (list2 != null && !list2.isEmpty());
    }

    public int compareTo(OwnerBean ownerBean) {
        if (getName() == null && ownerBean.getName() == null) {
            return 0;
        }
        if (getName() == null) {
            return 1;
        }
        if (ownerBean.getName() == null) {
            return -1;
        }
        if (!getName().equals(ownerBean.getName())) {
            return getName().compareTo(ownerBean.getName());
        }
        if (getRealOnlineTime() != ownerBean.getRealOnlineTime()) {
            return ownerBean.getRealOnlineTime() - getRealOnlineTime();
        }
        if (!this.available.equals(ownerBean.available)) {
            return this.available.compareTo(ownerBean.available);
        }
        if (getOwnerId() == null && ownerBean.getOwnerId() == null) {
            return 0;
        }
        if (getOwnerId() == null) {
            return 1;
        }
        if (ownerBean.getOwnerId() == null) {
            return -1;
        }
        return getOwnerId().compareTo(ownerBean.getOwnerId());
    }

    public void filterBlock(Map<Integer, List<Integer>> map) {
        DpiAppLimitBean dpiAppLimitBean = this.dpiAppLimit;
        List<Integer> list = null;
        List<DpiAppLimitItemBean> limitList = dpiAppLimitBean != null ? dpiAppLimitBean.getLimitList() : null;
        if (limitList != null) {
            DpiFilterCategoryBean dpiFilterCategoryBean = this.dpiFilterCategory;
            List<Integer> categoryList = dpiFilterCategoryBean == null ? null : dpiFilterCategoryBean.getCategoryList();
            DpiFilterCategoryBean dpiFilterCategoryBean2 = this.dpiFilterCategory;
            if (dpiFilterCategoryBean2 != null) {
                list = dpiFilterCategoryBean2.getAppList();
            }
            for (DpiAppLimitItemBean next : limitList) {
                handleConflictApp(map, next.getCategoryList(), next.getAppList(), categoryList, list);
            }
        }
    }

    public void filterLimit(Map<Integer, List<Integer>> map, List<Integer> list, List<Integer> list2) {
        Iterator<DpiAppLimitItemBean> it2 = this.dpiAppLimit.getLimitList().iterator();
        while (it2.hasNext()) {
            DpiAppLimitItemBean next = it2.next();
            handleConflictApp(map, list, list2, next.getCategoryList(), next.getAppList());
            if ((next.getAppList() == null || next.getAppList().isEmpty()) && (next.getCategoryList() == null || next.getCategoryList().isEmpty())) {
                it2.remove();
            }
        }
    }

    public AppBlockBean getAppBlockBean() {
        return this.appBlockBean;
    }

    public Boolean getAvailable() {
        return this.available;
    }

    public boolean getAvailableStatus() {
        Boolean bool = this.available;
        return bool == null || bool.booleanValue();
    }

    public BedTimeBean getBedTimeBean() {
        return this.bedTimeBean;
    }

    public List<String> getCategoriesList() {
        return this.categoriesList;
    }

    public List<String> getClientList() {
        return this.clientList;
    }

    public DpiAppAllowBean getDpiAppAllow() {
        return this.dpiAppAllow;
    }

    public DpiAppLimitBean getDpiAppLimit() {
        return this.dpiAppLimit;
    }

    public DpiFilterCategoryBean getDpiFilterCategory() {
        return this.dpiFilterCategory;
    }

    public Boolean getInternetBlocked() {
        return this.internetBlocked;
    }

    public boolean getInternetBlockedStatus() {
        Boolean bool = this.internetBlocked;
        return bool != null && bool.booleanValue();
    }

    public String getName() {
        return this.name;
    }

    public OffTimeBean getOffTimeBean() {
        return this.offTimeBean;
    }

    public Integer getOnlineTimeDiff() {
        return this.onlineTimeDiff;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public int getRealOnlineTime() {
        Integer num = this.todayOnlineTime;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public SafeSearchBean getSafeSearchBean() {
        return this.safeSearchBean;
    }

    public TimeLimitsBean getTimeLimitsBean() {
        return this.timeLimitsBean;
    }

    public Integer getTodayAllowMaxTime() {
        return this.todayAllowMaxTime;
    }

    public Integer getTodayOnlineTime() {
        return this.todayOnlineTime;
    }

    public TpFilterCategoryBean getTpFilterCategoryBean() {
        return this.tpFilterCategoryBean;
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

    public YoutubeRestrictedBean getYoutubeRestrictedBean() {
        return this.youtubeRestrictedBean;
    }

    public boolean isEnableAdvancedFeatures() {
        Boolean bool = this.available;
        if (bool != null && !bool.booleanValue()) {
            return false;
        }
        BedTimeBean bedTimeBean2 = this.bedTimeBean;
        if (bedTimeBean2 != null && bedTimeBean2.getEnable() != null && this.bedTimeBean.getEnable().booleanValue() && !"daily".equals(this.bedTimeBean.getMode())) {
            return true;
        }
        TimeLimitsBean timeLimitsBean2 = this.timeLimitsBean;
        if (timeLimitsBean2 != null && timeLimitsBean2.getEnable() != null && this.timeLimitsBean.getEnable().booleanValue()) {
            return true;
        }
        OffTimeBean offTimeBean2 = this.offTimeBean;
        if (offTimeBean2 != null && offTimeBean2.getEnable() != null && this.offTimeBean.getEnable().booleanValue()) {
            return true;
        }
        SafeSearchBean safeSearchBean2 = this.safeSearchBean;
        if (safeSearchBean2 != null && safeSearchBean2.isEnable()) {
            return true;
        }
        YoutubeRestrictedBean youtubeRestrictedBean2 = this.youtubeRestrictedBean;
        if (youtubeRestrictedBean2 != null && youtubeRestrictedBean2.isEnable()) {
            return true;
        }
        DpiAppLimitBean dpiAppLimitBean = this.dpiAppLimit;
        if (dpiAppLimitBean != null && dpiAppLimitBean.getEnable() != null && this.dpiAppLimit.getEnable().booleanValue()) {
            return true;
        }
        DpiAppAllowBean dpiAppAllowBean = this.dpiAppAllow;
        if (dpiAppAllowBean != null && isAppListNotEmpty(dpiAppAllowBean.getCategoryList(), this.dpiAppAllow.getAppList())) {
            return true;
        }
        DpiFilterCategoryBean dpiFilterCategoryBean = this.dpiFilterCategory;
        return dpiFilterCategoryBean != null && isAppListNotEmpty(dpiFilterCategoryBean.getCategoryList(), this.dpiFilterCategory.getAppList());
    }

    public boolean isSafeSearchEnable() {
        SafeSearchBean safeSearchBean2 = this.safeSearchBean;
        return safeSearchBean2 != null && safeSearchBean2.isEnable();
    }

    public boolean isYoutubeRestrictedEnable() {
        YoutubeRestrictedBean youtubeRestrictedBean2 = this.youtubeRestrictedBean;
        return youtubeRestrictedBean2 != null && youtubeRestrictedBean2.isEnable();
    }

    public void setAppBlockBean(AppBlockBean appBlockBean2) {
        this.appBlockBean = appBlockBean2;
    }

    public void setAvailable(Boolean bool) {
        this.available = bool;
    }

    public void setBedTimeBean(BedTimeBean bedTimeBean2) {
        this.bedTimeBean = bedTimeBean2;
    }

    public void setCategoriesList(List<String> list) {
        this.categoriesList = list;
    }

    public void setClientList(List<String> list) {
        this.clientList = list;
    }

    public void setDpiAppAllow(DpiAppAllowBean dpiAppAllowBean) {
        this.dpiAppAllow = dpiAppAllowBean;
    }

    public void setDpiAppLimit(DpiAppLimitBean dpiAppLimitBean) {
        this.dpiAppLimit = dpiAppLimitBean;
    }

    public void setDpiFilterCategory(DpiFilterCategoryBean dpiFilterCategoryBean) {
        this.dpiFilterCategory = dpiFilterCategoryBean;
    }

    public void setInternetBlocked(Boolean bool) {
        this.internetBlocked = bool;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOffTimeBean(OffTimeBean offTimeBean2) {
        this.offTimeBean = offTimeBean2;
    }

    public void setOnlineTimeDiff(Integer num) {
        this.onlineTimeDiff = num;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setSafeSearchBean(SafeSearchBean safeSearchBean2) {
        this.safeSearchBean = safeSearchBean2;
    }

    public void setTimeLimitsBean(TimeLimitsBean timeLimitsBean2) {
        this.timeLimitsBean = timeLimitsBean2;
    }

    public void setTodayAllowMaxTime(Integer num) {
        this.todayAllowMaxTime = num;
    }

    public void setTodayOnlineTime(Integer num) {
        this.todayOnlineTime = num;
    }

    public void setTpFilterCategoryBean(TpFilterCategoryBean tpFilterCategoryBean2) {
        this.tpFilterCategoryBean = tpFilterCategoryBean2;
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

    public void setYoutubeRestrictedBean(YoutubeRestrictedBean youtubeRestrictedBean2) {
        this.youtubeRestrictedBean = youtubeRestrictedBean2;
    }
}
