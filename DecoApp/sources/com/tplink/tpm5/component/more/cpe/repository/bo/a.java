package com.tplink.tpm5.component.more.cpe.repository.bo;

import java.util.Comparator;

public final /* synthetic */ class a implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CellLockNrBean f61995a;

    public /* synthetic */ a(CellLockNrBean cellLockNrBean) {
        this.f61995a = cellLockNrBean;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f61995a.compareBand((String) obj, (String) obj2);
    }
}
