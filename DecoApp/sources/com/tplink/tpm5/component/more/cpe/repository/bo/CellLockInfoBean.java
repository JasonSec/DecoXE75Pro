package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;

public class CellLockInfoBean {
    @SerializedName("cell_lock_lte")
    private CellLockLteBean cellLockLte;
    @SerializedName("cell_lock_nr")
    private CellLockNrBean cellLockNr;

    public CellLockLteBean getCellLockLte() {
        return this.cellLockLte;
    }

    public CellLockNrBean getCellLockNr() {
        return this.cellLockNr;
    }

    public void setCellLockLte(CellLockLteBean cellLockLteBean) {
        this.cellLockLte = cellLockLteBean;
    }

    public void setCellLockNr(CellLockNrBean cellLockNrBean) {
        this.cellLockNr = cellLockNrBean;
    }
}
