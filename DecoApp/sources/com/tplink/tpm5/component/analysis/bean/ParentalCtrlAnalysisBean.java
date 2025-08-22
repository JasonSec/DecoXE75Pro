package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.analysis.bean.ParentalControlAviraProfileAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ParentalControlHomeCareProfileAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.ParentalControlTmProfileAnalysisBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ParentalCtrlAnalysisBean {
    private String guideStatus;
    @SerializedName("profileInfo")
    private List<Object> profileInfo;

    public ParentalCtrlAnalysisBean() {
    }

    public ParentalCtrlAnalysisBean(List<OwnerBean> list, List<ClientBean> list2, Map<String, String> map, Map<String, Integer> map2) {
        ArrayList arrayList = new ArrayList();
        this.profileInfo = arrayList;
        arrayList.addAll(getAviraProfileInfo(list, list2, map, map2));
        this.guideStatus = this.profileInfo.isEmpty() ? "shown" : "no_show";
    }

    public ParentalCtrlAnalysisBean(List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> list, Map<String, String> map, Map<String, Integer> map2) {
        ArrayList arrayList = new ArrayList();
        this.profileInfo = arrayList;
        arrayList.addAll(getTmProfileInfo(list, map, map2));
        this.guideStatus = this.profileInfo.isEmpty() ? "shown" : "no_show";
    }

    public ParentalCtrlAnalysisBean(List<HomeCareOwnerBean> list, Map<String, String> map, Map<String, Integer> map2, List<ClientBean> list2) {
        ArrayList arrayList = new ArrayList();
        this.profileInfo = arrayList;
        arrayList.addAll(getHomeCareProfileInfo(list, list2, map, map2));
        this.guideStatus = this.profileInfo.isEmpty() ? "shown" : "no_show";
    }

    public static List<ParentalControlAviraProfileAnalysisBean.AviraProfileInfo> getAviraProfileInfo(List<OwnerBean> list, List<ClientBean> list2, Map<String, String> map, Map<String, Integer> map2) {
        ArrayList arrayList = new ArrayList();
        for (OwnerBean next : list) {
            arrayList.add(new ParentalControlAviraProfileAnalysisBean.AviraProfileInfo(next, list2, map.get(next.getOwnerId()), map2.get(next.getOwnerId())));
        }
        return arrayList;
    }

    public static List<ParentalControlHomeCareProfileAnalysisBean.HomeCareProfileInfo> getHomeCareProfileInfo(List<HomeCareOwnerBean> list, List<ClientBean> list2, Map<String, String> map, Map<String, Integer> map2) {
        ArrayList arrayList = new ArrayList();
        for (HomeCareOwnerBean next : list) {
            arrayList.add(new ParentalControlHomeCareProfileAnalysisBean.HomeCareProfileInfo(next, list2, map.get(next.getOwnerId()), map2.get(next.getOwnerId())));
        }
        return arrayList;
    }

    public String getGuideStatus() {
        return this.guideStatus;
    }

    public List<Object> getProfileInfo() {
        return this.profileInfo;
    }

    public List<ParentalControlTmProfileAnalysisBean.TmProfileInfo> getTmProfileInfo(List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> list, Map<String, String> map, Map<String, Integer> map2) {
        ArrayList arrayList = new ArrayList();
        for (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean next : list) {
            arrayList.add(new ParentalControlTmProfileAnalysisBean.TmProfileInfo(next, map.get(next.getOwnerId()), map2.get(next.getOwnerId())));
        }
        return arrayList;
    }

    public void setGuideStatus(String str) {
        this.guideStatus = str;
    }

    public void setProfileInfo(List<Object> list) {
        this.profileInfo = list;
    }
}
