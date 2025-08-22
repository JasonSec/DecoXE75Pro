package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

public class VoipIspInfoBean {
    @SerializedName("country_isp")
    private Map<String, IspInfoBean> dslIspInfoMap;

    public static class IspInfoBean {
        @SerializedName("country_name")
        private String countryName;
        @SerializedName("isp_list")
        private List<VoipIspBean> ispList;

        public String getCountryName() {
            return this.countryName;
        }

        public List<VoipIspBean> getIspList() {
            return this.ispList;
        }

        public void setCountryName(String str) {
            this.countryName = str;
        }

        public void setIspList(List<VoipIspBean> list) {
            this.ispList = list;
        }
    }

    public Map<String, IspInfoBean> getDslIspInfoMap() {
        return this.dslIspInfoMap;
    }

    public void setDslIspInfoMap(Map<String, IspInfoBean> map) {
        this.dslIspInfoMap = map;
    }
}
