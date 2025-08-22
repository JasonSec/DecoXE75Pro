package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class CellLockNrBean {
    private String band;
    @SerializedName("band_couple_info")
    private Map<String, Map<Integer, List<Integer>>> bandCoupleInfo;
    private Boolean enable;
    private Integer nrarfcn;
    @SerializedName("nrarfcn_range")
    private List<Integer> nrarfcnRange;
    private Integer pci;
    @SerializedName("pci_range")
    private List<Integer> pciRange;
    private Integer scs;

    /* access modifiers changed from: private */
    public int compareBand(String str, String str2) {
        boolean z10 = false;
        if (str.charAt(0) < str2.charAt(0) || str.length() < str2.length() || (str.length() == str2.length() && str.compareTo(str2) < 0)) {
            z10 = true;
        }
        return z10 ? -1 : 1;
    }

    public String getBand() {
        return this.band;
    }

    public Map<String, Map<Integer, List<Integer>>> getBandCoupleInfo() {
        return this.bandCoupleInfo;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Integer getNrarfcn() {
        return this.nrarfcn;
    }

    public List<Integer> getNrarfcnRange() {
        return this.nrarfcnRange;
    }

    public Integer getPci() {
        return this.pci;
    }

    public List<Integer> getPciRange() {
        return this.pciRange;
    }

    public Integer getScs() {
        return this.scs;
    }

    public List<String> getSortedBandList() {
        ArrayList arrayList = new ArrayList();
        Map<String, Map<Integer, List<Integer>>> map = this.bandCoupleInfo;
        if (map != null) {
            arrayList.addAll(map.keySet());
        }
        Collections.sort(arrayList, new a(this));
        return arrayList;
    }

    public List<Integer> getSortedScsList(String str) {
        ArrayList arrayList = new ArrayList();
        Map<String, Map<Integer, List<Integer>>> map = this.bandCoupleInfo;
        if (!(map == null || map.get(str) == null)) {
            arrayList.addAll(this.bandCoupleInfo.get(str).keySet());
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public boolean isCellLockNrEnable() {
        return Boolean.TRUE.equals(this.enable);
    }

    public void setBand(String str) {
        this.band = str;
    }

    public void setBandCoupleInfo(Map<String, Map<Integer, List<Integer>>> map) {
        this.bandCoupleInfo = map;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setNrarfcn(Integer num) {
        this.nrarfcn = num;
    }

    public void setNrarfcnRange(List<Integer> list) {
        this.nrarfcnRange = list;
    }

    public void setPci(Integer num) {
        this.pci = num;
    }

    public void setPciRange(List<Integer> list) {
        this.pciRange = list;
    }

    public void setScs(Integer num) {
        this.scs = num;
    }
}
