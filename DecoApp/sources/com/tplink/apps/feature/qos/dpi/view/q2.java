package com.tplink.apps.feature.qos.dpi.view;

import android.view.View;
import java.util.List;

public final /* synthetic */ class q2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosSelectCategoryFragment f38648a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f38649b;

    public /* synthetic */ q2(DpiQosSelectCategoryFragment dpiQosSelectCategoryFragment, List list) {
        this.f38648a = dpiQosSelectCategoryFragment;
        this.f38649b = list;
    }

    public final void onClick(View view) {
        DpiQosSelectCategoryFragment.f2(this.f38648a, this.f38649b, view);
    }
}
