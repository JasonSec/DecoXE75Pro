package com.tplink.apps.feature.report.viewmodel;

import com.tplink.apps.data.report.model.DpiReportAppInfo;
import java.util.Comparator;

public final /* synthetic */ class k implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f39015a;

    public /* synthetic */ k(boolean z10) {
        this.f39015a = z10;
    }

    public final int compare(Object obj, Object obj2) {
        return HomecareAviraReportViewModel.K0(this.f39015a, (DpiReportAppInfo) obj, (DpiReportAppInfo) obj2);
    }
}
