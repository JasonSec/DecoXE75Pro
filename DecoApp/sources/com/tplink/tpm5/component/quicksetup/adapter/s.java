package com.tplink.tpm5.component.quicksetup.adapter;

import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import java.util.Comparator;

public final /* synthetic */ class s implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f76427a;

    public /* synthetic */ s(v vVar) {
        this.f76427a = vVar;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f76427a.k((DiscoveredDeviceAliasBean) obj, (DiscoveredDeviceAliasBean) obj2);
    }
}
