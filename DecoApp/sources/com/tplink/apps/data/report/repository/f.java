package com.tplink.apps.data.report.repository;

import java.util.concurrent.Callable;

public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ReportIntegratedCloudRepository f28990a;

    public /* synthetic */ f(ReportIntegratedCloudRepository reportIntegratedCloudRepository) {
        this.f28990a = reportIntegratedCloudRepository;
    }

    public final Object call() {
        return ReportIntegratedCloudRepository.W(this.f28990a);
    }
}
