package com.tplink.tpm5.component.network.client.viewmodel;

import com.tplink.tpm5.component.network.client.bean.ClientCategoryBean;
import java.util.Comparator;

public final /* synthetic */ class a2 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o3 f72925a;

    public /* synthetic */ a2(o3 o3Var) {
        this.f72925a = o3Var;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f72925a.E1((ClientCategoryBean) obj, (ClientCategoryBean) obj2);
    }
}
