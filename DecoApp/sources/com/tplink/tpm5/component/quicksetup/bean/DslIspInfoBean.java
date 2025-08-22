package com.tplink.tpm5.component.quicksetup.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

public class DslIspInfoBean implements Serializable {
    private static final long serialVersionUID = 4474820895600141186L;
    @SerializedName("region_isp")
    private Map<String, IspInfoBean> dslIspInfoMap;

    public static class IspInfoBean {
        @SerializedName("iptv")
        private List<DslIspProfileBean> ispIptvList;
        @SerializedName("internet")
        private List<DslIspProfileBean> ispProfileList;
        @SerializedName("voip")
        private List<DslIspProfileBean> ispVoipList;

        public List<DslIspProfileBean> getIspIptvList() {
            return this.ispIptvList;
        }

        public List<DslIspProfileBean> getIspProfileList() {
            return this.ispProfileList;
        }

        public List<DslIspProfileBean> getIspVoipList() {
            return this.ispVoipList;
        }

        public void setIspIptvList(List<DslIspProfileBean> list) {
            this.ispIptvList = list;
        }

        public void setIspProfileList(List<DslIspProfileBean> list) {
            this.ispProfileList = list;
        }

        public void setIspVoipList(List<DslIspProfileBean> list) {
            this.ispVoipList = list;
        }
    }

    public Map<String, IspInfoBean> getDslIspInfoMap() {
        return this.dslIspInfoMap;
    }

    public void setDslIspInfoMap(Map<String, IspInfoBean> map) {
        this.dslIspInfoMap = map;
    }
}
