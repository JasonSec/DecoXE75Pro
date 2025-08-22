package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.r;
import com.google.android.datatransport.runtime.scheduling.persistence.d;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import u2.a;

@RequiresApi(api = 21)
public class e implements x {

    /* renamed from: d  reason: collision with root package name */
    private static final String f21267d = "JobInfoScheduler";

    /* renamed from: e  reason: collision with root package name */
    static final String f21268e = "attemptNumber";

    /* renamed from: f  reason: collision with root package name */
    static final String f21269f = "backendName";

    /* renamed from: g  reason: collision with root package name */
    static final String f21270g = "priority";

    /* renamed from: h  reason: collision with root package name */
    static final String f21271h = "extras";

    /* renamed from: a  reason: collision with root package name */
    private final Context f21272a;

    /* renamed from: b  reason: collision with root package name */
    private final d f21273b;

    /* renamed from: c  reason: collision with root package name */
    private final SchedulerConfig f21274c;

    public e(Context context, d dVar, SchedulerConfig schedulerConfig) {
        this.f21272a = context;
        this.f21273b = dVar;
        this.f21274c = schedulerConfig;
    }

    private boolean d(JobScheduler jobScheduler, int i10, int i11) {
        for (JobInfo next : jobScheduler.getAllPendingJobs()) {
            int i12 = next.getExtras().getInt(f21268e);
            if (next.getId() == i10) {
                return i12 >= i11;
            }
        }
        return false;
    }

    public void a(r rVar, int i10) {
        b(rVar, i10, false);
    }

    public void b(r rVar, int i10, boolean z10) {
        ComponentName componentName = new ComponentName(this.f21272a, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f21272a.getSystemService("jobscheduler");
        int c10 = c(rVar);
        if (z10 || !d(jobScheduler, c10, i10)) {
            long r12 = this.f21273b.r1(rVar);
            JobInfo.Builder c11 = this.f21274c.c(new JobInfo.Builder(c10, componentName), rVar.d(), r12, i10);
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt(f21268e, i10);
            persistableBundle.putString(f21269f, rVar.b());
            persistableBundle.putInt(f21270g, a.a(rVar.d()));
            if (rVar.c() != null) {
                persistableBundle.putString(f21271h, Base64.encodeToString(rVar.c(), 0));
            }
            c11.setExtras(persistableBundle);
            r2.a.e(f21267d, "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", rVar, Integer.valueOf(c10), Long.valueOf(this.f21274c.h(rVar.d(), r12, i10)), Long.valueOf(r12), Integer.valueOf(i10));
            jobScheduler.schedule(c11.build());
            return;
        }
        r2.a.c(f21267d, "Upload for context %s is already scheduled. Returning...", rVar);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public int c(r rVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f21272a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(rVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(a.a(rVar.d())).array());
        if (rVar.c() != null) {
            adler32.update(rVar.c());
        }
        return (int) adler32.getValue();
    }
}
