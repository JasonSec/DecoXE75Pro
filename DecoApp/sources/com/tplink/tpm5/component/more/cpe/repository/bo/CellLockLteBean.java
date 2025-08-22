package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

public class CellLockLteBean {
    @SerializedName("band_couple_info")
    private Map<String, List<Integer>> bandCoupleInfo;
    private Integer earfcn;
    private Boolean enable;
    private Integer pci;
    @SerializedName("pci_range")
    private List<Integer> pciRange;

    public Map<String, List<Integer>> getBandCoupleInfo() {
        return this.bandCoupleInfo;
    }

    public Integer getEarfcn() {
        return this.earfcn;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Integer getPci() {
        return this.pci;
    }

    public List<Integer> getPciRange() {
        return this.pciRange;
    }

    public boolean isCellLockLteEnable() {
        return Boolean.TRUE.equals(this.enable);
    }

    public void setBandCoupleInfo(Map<String, List<Integer>> map) {
        this.bandCoupleInfo = map;
    }

    public void setEarfcn(Integer num) {
        this.earfcn = num;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setPci(Integer num) {
        this.pci = num;
    }

    public void setPciRange(List<Integer> list) {
        this.pciRange = list;
    }
}
