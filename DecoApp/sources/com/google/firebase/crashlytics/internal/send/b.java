package com.google.firebase.crashlytics.internal.send;

import com.google.android.datatransport.i;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;

public final /* synthetic */ class b implements i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ReportQueue f25921a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f25922b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f25923c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CrashlyticsReportWithSessionId f25924d;

    public /* synthetic */ b(ReportQueue reportQueue, TaskCompletionSource taskCompletionSource, boolean z10, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId) {
        this.f25921a = reportQueue;
        this.f25922b = taskCompletionSource;
        this.f25923c = z10;
        this.f25924d = crashlyticsReportWithSessionId;
    }

    public final void a(Exception exc) {
        this.f25921a.lambda$sendReport$1(this.f25922b, this.f25923c, this.f25924d, exc);
    }
}
