package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class CellLockBean implements Serializable {
    @SerializedName("cell_id")
    private String cellId;
    private Integer earfcn;
    private Boolean enable;
    private Integer nrarfcn;
    private Integer pci;

    public String getCellId() {
        return this.cellId;
    }

    public Integer getEarfcn() {
        return this.earfcn;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Integer getNrarfcn() {
        return this.nrarfcn;
    }

    public Integer getPci() {
        return this.pci;
    }

    public void setCellId(String str) {
        this.cellId = str;
    }

    public void setEarfcn(Integer num) {
        this.earfcn = num;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setNrarfcn(Integer num) {
        this.nrarfcn = num;
    }

    public void setPci(Integer num) {
        this.pci = num;
    }
}
