package com.tplink.tpm5.component.more.cpe.viewmodel;

import com.tplink.tpm5.component.more.cpe.repository.bo.results.BandSearchResult;
import java.util.Comparator;

public final /* synthetic */ class j implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f62225a;

    public /* synthetic */ j(m mVar) {
        this.f62225a = mVar;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f62225a.v((BandSearchResult.SearchedBean) obj, (BandSearchResult.SearchedBean) obj2);
    }
}
