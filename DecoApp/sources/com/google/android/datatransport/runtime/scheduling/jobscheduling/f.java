package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JobInfoSchedulerService f21275a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JobParameters f21276b;

    public /* synthetic */ f(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        this.f21275a = jobInfoSchedulerService;
        this.f21276b = jobParameters;
    }

    public final void run() {
        this.f21275a.b(this.f21276b);
    }
}
