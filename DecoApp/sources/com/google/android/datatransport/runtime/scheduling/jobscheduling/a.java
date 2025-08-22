package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.r;
import com.google.android.datatransport.runtime.scheduling.persistence.d;

public class a implements x {

    /* renamed from: f  reason: collision with root package name */
    private static final String f21249f = "AlarmManagerScheduler";

    /* renamed from: g  reason: collision with root package name */
    static final String f21250g = "attemptNumber";

    /* renamed from: h  reason: collision with root package name */
    static final String f21251h = "backendName";

    /* renamed from: i  reason: collision with root package name */
    static final String f21252i = "priority";

    /* renamed from: j  reason: collision with root package name */
    static final String f21253j = "extras";

    /* renamed from: a  reason: collision with root package name */
    private final Context f21254a;

    /* renamed from: b  reason: collision with root package name */
    private final d f21255b;

    /* renamed from: c  reason: collision with root package name */
    private AlarmManager f21256c;

    /* renamed from: d  reason: collision with root package name */
    private final SchedulerConfig f21257d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f21258e;

    @VisibleForTesting
    a(Context context, d dVar, AlarmManager alarmManager, com.google.android.datatransport.runtime.time.a aVar, SchedulerConfig schedulerConfig) {
        this.f21254a = context;
        this.f21255b = dVar;
        this.f21256c = alarmManager;
        this.f21258e = aVar;
        this.f21257d = schedulerConfig;
    }

    public a(Context context, d dVar, com.google.android.datatransport.runtime.time.a aVar, SchedulerConfig schedulerConfig) {
        this(context, dVar, (AlarmManager) context.getSystemService("alarm"), aVar, schedulerConfig);
    }

    public void a(r rVar, int i10) {
        b(rVar, i10, false);
    }

    public void b(r rVar, int i10, boolean z10) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter(f21251h, rVar.b());
        builder.appendQueryParameter(f21252i, String.valueOf(u2.a.a(rVar.d())));
        if (rVar.c() != null) {
            builder.appendQueryParameter(f21253j, Base64.encodeToString(rVar.c(), 0));
        }
        Intent intent = new Intent(this.f21254a, AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra(f21250g, i10);
        if (z10 || !c(intent)) {
            long r12 = this.f21255b.r1(rVar);
            long h10 = this.f21257d.h(rVar.d(), r12, i10);
            r2.a.e(f21249f, "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", rVar, Long.valueOf(h10), Long.valueOf(r12), Integer.valueOf(i10));
            this.f21256c.set(3, this.f21258e.a() + h10, PendingIntent.getBroadcast(this.f21254a, 0, intent, 67108864));
            return;
        }
        r2.a.c(f21249f, "Upload for context %s is already scheduled. Returning...", rVar);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean c(Intent intent) {
        return PendingIntent.getBroadcast(this.f21254a, 0, intent, 603979776) != null;
    }
}
