package com.tplink.tpm5.component.more.internetbackup.repository;

import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import java.util.Comparator;

public final /* synthetic */ class j implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f63216a;

    public /* synthetic */ j(String str) {
        this.f63216a = str;
    }

    public final int compare(Object obj, Object obj2) {
        return k.F(this.f63216a, (HotspotBean) obj, (HotspotBean) obj2);
    }
}
