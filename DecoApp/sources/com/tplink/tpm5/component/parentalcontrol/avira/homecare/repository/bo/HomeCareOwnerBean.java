package com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class HomeCareOwnerBean implements Comparable<HomeCareOwnerBean> {
    @SerializedName("categories_list")
    private List<String> categoriesList;
    @SerializedName("client_list")
    private List<String> clientList;
    @SerializedName("dpi_app_allow")
    private HomeCareAppAllowBean dpiAppAllow;
    @SerializedName("dpi_app_limit")
    private HomeCareAppLimitBean dpiAppLimit;
    @SerializedName("dpi_filter_category")
    private HomeCareFilterCategoryBean dpiFilterCategory;
    @SerializedName("bed_time")
    private HomeCareBedTimeBean homeCareBedTimeBean;
    @SerializedName("off_time")
    private HomeCareOffTimeBean homeCareOffTimeBean;
    @SerializedName("safe_search")
    private HomeCareSafeSearchBean homeCareSafeSearchBean;
    @SerializedName("time_limits")
    private HomeCareTimeLimitsBean homeCareTimeLimitsBean;
    @SerializedName("youtube_restricted")
    private HomeCareYoutubeRestrictedBean homeCareYoutubeRestrictedBean;
    @SerializedName("internet_blocked")
    private Boolean internetBlocked;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("owner_id")
    private String ownerId;
    @SerializedName("today_allow_max_time")
    private Integer todayAllowMaxTime;
    @SerializedName("today_online_time")
    private Integer todayOnlineTime;
    @SerializedName("website_list")
    private List<String> websiteList;
    private Byte weekend;
    @SerializedName("white_list")
    private List<String> whiteList;
    private Byte workday;

    public HomeCareOwnerBean() {
    }

    public HomeCareOwnerBean(String str) {
        this.ownerId = str;
    }

    public HomeCareOwnerBean(String str, HomeCareAppAllowBean homeCareAppAllowBean) {
        this.ownerId = str;
        this.dpiAppAllow = homeCareAppAllowBean;
    }

    public HomeCareOwnerBean(String str, HomeCareAppLimitBean homeCareAppLimitBean) {
        this.ownerId = str;
        this.dpiAppLimit = homeCareAppLimitBean;
    }

    public HomeCareOwnerBean(String str, HomeCareBedTimeBean homeCareBedTimeBean2) {
        this.ownerId = str;
        this.homeCareBedTimeBean = homeCareBedTimeBean2;
    }

    public HomeCareOwnerBean(String str, HomeCareFilterCategoryBean homeCareFilterCategoryBean) {
        this.ownerId = str;
        this.dpiFilterCategory = homeCareFilterCategoryBean;
    }

    public HomeCareOwnerBean(String str, HomeCareOffTimeBean homeCareOffTimeBean2) {
        this.ownerId = str;
        this.homeCareOffTimeBean = homeCareOffTimeBean2;
    }

    public HomeCareOwnerBean(String str, HomeCareSafeSearchBean homeCareSafeSearchBean2) {
        this.ownerId = str;
        this.homeCareSafeSearchBean = homeCareSafeSearchBean2;
    }

    public HomeCareOwnerBean(String str, HomeCareTimeLimitsBean homeCareTimeLimitsBean2) {
        this.ownerId = str;
        this.homeCareTimeLimitsBean = homeCareTimeLimitsBean2;
    }

    public HomeCareOwnerBean(String str, HomeCareYoutubeRestrictedBean homeCareYoutubeRestrictedBean2) {
        this.ownerId = str;
        this.homeCareYoutubeRestrictedBean = homeCareYoutubeRestrictedBean2;
    }

    public HomeCareOwnerBean(String str, String str2) {
        this.ownerId = str;
        this.name = str2;
    }

    public HomeCareOwnerBean(String str, List<String> list) {
        this.ownerId = str;
        this.clientList = list;
    }

    public HomeCareOwnerBean(String str, boolean z10) {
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

    public int compareTo(HomeCareOwnerBean homeCareOwnerBean) {
        if (getName() == null && homeCareOwnerBean.getName() == null) {
            return 0;
        }
        if (getName() == null) {
            return 1;
        }
        if (homeCareOwnerBean.getName() == null) {
            return -1;
        }
        if (!getName().equals(homeCareOwnerBean.getName())) {
            return getName().compareTo(homeCareOwnerBean.getName());
        }
        if (getRealOnlineTime() != homeCareOwnerBean.getRealOnlineTime()) {
            return homeCareOwnerBean.getRealOnlineTime() - getRealOnlineTime();
        }
        if (getOwnerId() == null && homeCareOwnerBean.getOwnerId() == null) {
            return 0;
        }
        if (getOwnerId() == null) {
            return 1;
        }
        if (homeCareOwnerBean.getOwnerId() == null) {
            return -1;
        }
        return getOwnerId().compareTo(homeCareOwnerBean.getOwnerId());
    }

    public void filterBlock(Map<Integer, List<Integer>> map) {
        HomeCareAppLimitBean homeCareAppLimitBean = this.dpiAppLimit;
        List<Integer> list = null;
        List<HomeCareAppLimitItemBean> limitList = homeCareAppLimitBean != null ? homeCareAppLimitBean.getLimitList() : null;
        if (limitList != null) {
            HomeCareFilterCategoryBean homeCareFilterCategoryBean = this.dpiFilterCategory;
            List<Integer> categoryList = homeCareFilterCategoryBean == null ? null : homeCareFilterCategoryBean.getCategoryList();
            HomeCareFilterCategoryBean homeCareFilterCategoryBean2 = this.dpiFilterCategory;
            if (homeCareFilterCategoryBean2 != null) {
                list = homeCareFilterCategoryBean2.getAppList();
            }
            for (HomeCareAppLimitItemBean next : limitList) {
                handleConflictApp(map, next.getCategoryList(), next.getAppList(), categoryList, list);
            }
        }
    }

    public void filterLimit(Map<Integer, List<Integer>> map, List<Integer> list, List<Integer> list2) {
        Iterator<HomeCareAppLimitItemBean> it2 = this.dpiAppLimit.getLimitList().iterator();
        while (it2.hasNext()) {
            HomeCareAppLimitItemBean next = it2.next();
            handleConflictApp(map, list, list2, next.getCategoryList(), next.getAppList());
            if ((next.getAppList() == null || next.getAppList().isEmpty()) && (next.getCategoryList() == null || next.getCategoryList().isEmpty())) {
                it2.remove();
            }
        }
    }

    public HomeCareBedTimeBean getBedTimeBean() {
        return this.homeCareBedTimeBean;
    }

    public List<String> getCategoriesList() {
        return this.categoriesList;
    }

    public List<String> getClientList() {
        return this.clientList;
    }

    public HomeCareAppAllowBean getDpiAppAllow() {
        return this.dpiAppAllow;
    }

    public HomeCareAppLimitBean getDpiAppLimit() {
        return this.dpiAppLimit;
    }

    public HomeCareFilterCategoryBean getDpiFilterCategory() {
        return this.dpiFilterCategory;
    }

    public Boolean getInternetBlocked() {
        return this.internetBlocked;
    }

    public String getName() {
        return this.name;
    }

    public HomeCareOffTimeBean getOffTimeBean() {
        return this.homeCareOffTimeBean;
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

    public HomeCareSafeSearchBean getSafeSearchBean() {
        return this.homeCareSafeSearchBean;
    }

    public HomeCareTimeLimitsBean getTimeLimitsBean() {
        return this.homeCareTimeLimitsBean;
    }

    public Integer getTodayAllowMaxTime() {
        return this.todayAllowMaxTime;
    }

    public Integer getTodayOnlineTime() {
        return this.todayOnlineTime;
    }

    public List<String> getWebsiteList() {
        return this.websiteList;
    }

    public Byte getWeekend() {
        return this.weekend;
    }

    public List<String> getWhiteList() {
        return this.whiteList;
    }

    public Byte getWorkday() {
        return this.workday;
    }

    public HomeCareYoutubeRestrictedBean getYoutubeRestrictedBean() {
        return this.homeCareYoutubeRestrictedBean;
    }

    public boolean isEnableAdvancedFeatures() {
        HomeCareBedTimeBean homeCareBedTimeBean2 = this.homeCareBedTimeBean;
        if (homeCareBedTimeBean2 != null && homeCareBedTimeBean2.getEnable() != null && this.homeCareBedTimeBean.getEnable().booleanValue() && !"daily".equals(this.homeCareBedTimeBean.getMode())) {
            return true;
        }
        HomeCareTimeLimitsBean homeCareTimeLimitsBean2 = this.homeCareTimeLimitsBean;
        if (homeCareTimeLimitsBean2 != null && homeCareTimeLimitsBean2.getEnable() != null && this.homeCareTimeLimitsBean.getEnable().booleanValue()) {
            return true;
        }
        HomeCareOffTimeBean homeCareOffTimeBean2 = this.homeCareOffTimeBean;
        if (homeCareOffTimeBean2 != null && homeCareOffTimeBean2.getEnable() != null && this.homeCareOffTimeBean.getEnable().booleanValue()) {
            return true;
        }
        HomeCareSafeSearchBean homeCareSafeSearchBean2 = this.homeCareSafeSearchBean;
        if (homeCareSafeSearchBean2 != null && homeCareSafeSearchBean2.isEnable()) {
            return true;
        }
        HomeCareYoutubeRestrictedBean homeCareYoutubeRestrictedBean2 = this.homeCareYoutubeRestrictedBean;
        if (homeCareYoutubeRestrictedBean2 != null && homeCareYoutubeRestrictedBean2.isEnable()) {
            return true;
        }
        HomeCareAppLimitBean homeCareAppLimitBean = this.dpiAppLimit;
        if (homeCareAppLimitBean != null && homeCareAppLimitBean.getEnable() != null && this.dpiAppLimit.getEnable().booleanValue()) {
            return true;
        }
        HomeCareAppAllowBean homeCareAppAllowBean = this.dpiAppAllow;
        if (homeCareAppAllowBean != null && isAppListNotEmpty(homeCareAppAllowBean.getCategoryList(), this.dpiAppAllow.getAppList())) {
            return true;
        }
        HomeCareFilterCategoryBean homeCareFilterCategoryBean = this.dpiFilterCategory;
        return homeCareFilterCategoryBean != null && isAppListNotEmpty(homeCareFilterCategoryBean.getCategoryList(), this.dpiFilterCategory.getAppList());
    }

    public boolean isInternetBlocked() {
        Boolean bool = this.internetBlocked;
        return bool != null && bool.booleanValue();
    }

    public boolean isSafeSearchEnable() {
        HomeCareSafeSearchBean homeCareSafeSearchBean2 = this.homeCareSafeSearchBean;
        return homeCareSafeSearchBean2 != null && homeCareSafeSearchBean2.isEnable();
    }

    public boolean isYoutubeRestrictedEnable() {
        HomeCareYoutubeRestrictedBean homeCareYoutubeRestrictedBean2 = this.homeCareYoutubeRestrictedBean;
        return homeCareYoutubeRestrictedBean2 != null && homeCareYoutubeRestrictedBean2.isEnable();
    }

    public void setBedTimeBean(HomeCareBedTimeBean homeCareBedTimeBean2) {
        this.homeCareBedTimeBean = homeCareBedTimeBean2;
    }

    public void setCategoriesList(List<String> list) {
        this.categoriesList = list;
    }

    public void setClientList(List<String> list) {
        this.clientList = list;
    }

    public void setDpiAppAllow(HomeCareAppAllowBean homeCareAppAllowBean) {
        this.dpiAppAllow = homeCareAppAllowBean;
    }

    public void setDpiAppLimit(HomeCareAppLimitBean homeCareAppLimitBean) {
        this.dpiAppLimit = homeCareAppLimitBean;
    }

    public void setDpiFilterCategory(HomeCareFilterCategoryBean homeCareFilterCategoryBean) {
        this.dpiFilterCategory = homeCareFilterCategoryBean;
    }

    public void setInternetBlocked(Boolean bool) {
        this.internetBlocked = bool;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOffTimeBean(HomeCareOffTimeBean homeCareOffTimeBean2) {
        this.homeCareOffTimeBean = homeCareOffTimeBean2;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setSafeSearchBean(HomeCareSafeSearchBean homeCareSafeSearchBean2) {
        this.homeCareSafeSearchBean = homeCareSafeSearchBean2;
    }

    public void setTimeLimitsBean(HomeCareTimeLimitsBean homeCareTimeLimitsBean2) {
        this.homeCareTimeLimitsBean = homeCareTimeLimitsBean2;
    }

    public void setTodayAllowMaxTime(Integer num) {
        this.todayAllowMaxTime = num;
    }

    public void setTodayOnlineTime(Integer num) {
        this.todayOnlineTime = num;
    }

    public void setWebsiteList(List<String> list) {
        this.websiteList = list;
    }

    public void setWeekend(Byte b10) {
        this.weekend = b10;
    }

    public void setWhiteList(List<String> list) {
        this.whiteList = list;
    }

    public void setWorkday(Byte b10) {
        this.workday = b10;
    }

    public void setYoutubeRestrictedBean(HomeCareYoutubeRestrictedBean homeCareYoutubeRestrictedBean2) {
        this.homeCareYoutubeRestrictedBean = homeCareYoutubeRestrictedBean2;
    }
}
