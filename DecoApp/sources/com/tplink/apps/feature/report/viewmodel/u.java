package com.tplink.apps.feature.report.viewmodel;

import com.tplink.apps.data.report.model.DpiReportAppInfo;
import java.util.Comparator;
import java.util.List;

public final /* synthetic */ class u implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f39025a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f39026b;

    public /* synthetic */ u(boolean z10, List list) {
        this.f39025a = z10;
        this.f39026b = list;
    }

    public final int compare(Object obj, Object obj2) {
        return HomecareAviraReportViewModel.J0(this.f39025a, this.f39026b, (DpiReportAppInfo) obj, (DpiReportAppInfo) obj2);
    }
}
