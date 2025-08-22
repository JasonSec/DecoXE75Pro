package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import java.util.Comparator;

public final /* synthetic */ class m implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f76399a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f76400b;

    public /* synthetic */ m(n nVar, Context context) {
        this.f76399a = nVar;
        this.f76400b = context;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f76399a.h(this.f76400b, (DiscoveredDeviceAliasBean) obj, (DiscoveredDeviceAliasBean) obj2);
    }
}
