package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.HashMap;

@Deprecated
public abstract class JobIntentService extends Service {

    /* renamed from: h  reason: collision with root package name */
    static final String f8119h = "JobIntentService";

    /* renamed from: i  reason: collision with root package name */
    static final boolean f8120i = false;

    /* renamed from: j  reason: collision with root package name */
    static final Object f8121j = new Object();

    /* renamed from: k  reason: collision with root package name */
    static final HashMap<ComponentName, h> f8122k = new HashMap<>();

    /* renamed from: a  reason: collision with root package name */
    b f8123a;

    /* renamed from: b  reason: collision with root package name */
    h f8124b;

    /* renamed from: c  reason: collision with root package name */
    a f8125c;

    /* renamed from: d  reason: collision with root package name */
    boolean f8126d = false;

    /* renamed from: e  reason: collision with root package name */
    boolean f8127e = false;

    /* renamed from: f  reason: collision with root package name */
    boolean f8128f = false;

    /* renamed from: g  reason: collision with root package name */
    final ArrayList<d> f8129g;

    final class a extends AsyncTask<Void, Void, Void> {
        a() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                e a10 = JobIntentService.this.a();
                if (a10 == null) {
                    return null;
                }
                JobIntentService.this.h(a10.getIntent());
                a10.complete();
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onCancelled(Void voidR) {
            JobIntentService.this.j();
        }

        /* access modifiers changed from: protected */
        /* renamed from: c */
        public void onPostExecute(Void voidR) {
            JobIntentService.this.j();
        }
    }

    interface b {
        IBinder a();

        e b();
    }

    static final class c extends h {

        /* renamed from: d  reason: collision with root package name */
        private final Context f8131d;

        /* renamed from: e  reason: collision with root package name */
        private final PowerManager.WakeLock f8132e;

        /* renamed from: f  reason: collision with root package name */
        private final PowerManager.WakeLock f8133f;

        /* renamed from: g  reason: collision with root package name */
        boolean f8134g;

        /* renamed from: h  reason: collision with root package name */
        boolean f8135h;

        c(Context context, ComponentName componentName) {
            super(componentName);
            this.f8131d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f8132e = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f8133f = newWakeLock2;
            newWakeLock2.setReferenceCounted(false);
        }

        /* access modifiers changed from: package-private */
        public void a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f8148a);
            if (this.f8131d.startService(intent2) != null) {
                synchronized (this) {
                    if (!this.f8134g) {
                        this.f8134g = true;
                        if (!this.f8135h) {
                            this.f8132e.acquire(60000);
                        }
                    }
                }
            }
        }

        public void c() {
            synchronized (this) {
                if (this.f8135h) {
                    if (this.f8134g) {
                        this.f8132e.acquire(60000);
                    }
                    this.f8135h = false;
                    this.f8133f.release();
                }
            }
        }

        public void d() {
            synchronized (this) {
                if (!this.f8135h) {
                    this.f8135h = true;
                    this.f8133f.acquire(600000);
                    this.f8132e.release();
                }
            }
        }

        public void e() {
            synchronized (this) {
                this.f8134g = false;
            }
        }
    }

    final class d implements e {

        /* renamed from: a  reason: collision with root package name */
        final Intent f8136a;

        /* renamed from: b  reason: collision with root package name */
        final int f8137b;

        d(Intent intent, int i10) {
            this.f8136a = intent;
            this.f8137b = i10;
        }

        public void complete() {
            JobIntentService.this.stopSelf(this.f8137b);
        }

        public Intent getIntent() {
            return this.f8136a;
        }
    }

    interface e {
        void complete();

        Intent getIntent();
    }

    @RequiresApi(26)
    static final class f extends JobServiceEngine implements b {

        /* renamed from: d  reason: collision with root package name */
        static final String f8139d = "JobServiceEngineImpl";

        /* renamed from: e  reason: collision with root package name */
        static final boolean f8140e = false;

        /* renamed from: a  reason: collision with root package name */
        final JobIntentService f8141a;

        /* renamed from: b  reason: collision with root package name */
        final Object f8142b = new Object();

        /* renamed from: c  reason: collision with root package name */
        JobParameters f8143c;

        final class a implements e {

            /* renamed from: a  reason: collision with root package name */
            final JobWorkItem f8144a;

            a(JobWorkItem jobWorkItem) {
                this.f8144a = jobWorkItem;
            }

            public void complete() {
                synchronized (f.this.f8142b) {
                    JobParameters jobParameters = f.this.f8143c;
                    if (jobParameters != null) {
                        u.a(jobParameters, this.f8144a);
                    }
                }
            }

            public Intent getIntent() {
                return this.f8144a.getIntent();
            }
        }

        f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f8141a = jobIntentService;
        }

        public IBinder a() {
            return getBinder();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0011, code lost:
            androidx.core.app.t.a(r1).setExtrasClassLoader(r3.f8141a.getClassLoader());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0023, code lost:
            return new androidx.core.app.JobIntentService.f.a(r3, r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
            return null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x000f, code lost:
            if (r1 == null) goto L_0x0024;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public androidx.core.app.JobIntentService.e b() {
            /*
                r3 = this;
                java.lang.Object r0 = r3.f8142b
                monitor-enter(r0)
                android.app.job.JobParameters r1 = r3.f8143c     // Catch:{ all -> 0x0025 }
                r2 = 0
                if (r1 != 0) goto L_0x000a
                monitor-exit(r0)     // Catch:{ all -> 0x0025 }
                return r2
            L_0x000a:
                android.app.job.JobWorkItem r1 = r1.dequeueWork()     // Catch:{ all -> 0x0025 }
                monitor-exit(r0)     // Catch:{ all -> 0x0025 }
                if (r1 == 0) goto L_0x0024
                android.content.Intent r0 = r1.getIntent()
                androidx.core.app.JobIntentService r2 = r3.f8141a
                java.lang.ClassLoader r2 = r2.getClassLoader()
                r0.setExtrasClassLoader(r2)
                androidx.core.app.JobIntentService$f$a r0 = new androidx.core.app.JobIntentService$f$a
                r0.<init>(r1)
                return r0
            L_0x0024:
                return r2
            L_0x0025:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0025 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.JobIntentService.f.b():androidx.core.app.JobIntentService$e");
        }

        public boolean onStartJob(JobParameters jobParameters) {
            this.f8143c = jobParameters;
            this.f8141a.e(false);
            return true;
        }

        public boolean onStopJob(JobParameters jobParameters) {
            boolean b10 = this.f8141a.b();
            synchronized (this.f8142b) {
                this.f8143c = null;
            }
            return b10;
        }
    }

    @RequiresApi(26)
    static final class g extends h {

        /* renamed from: d  reason: collision with root package name */
        private final JobInfo f8146d;

        /* renamed from: e  reason: collision with root package name */
        private final JobScheduler f8147e;

        g(Context context, ComponentName componentName, int i10) {
            super(componentName);
            b(i10);
            this.f8146d = new JobInfo.Builder(i10, this.f8148a).setOverrideDeadline(0).build();
            this.f8147e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        /* access modifiers changed from: package-private */
        public void a(Intent intent) {
            int unused = this.f8147e.enqueue(this.f8146d, new JobWorkItem(intent));
        }
    }

    static abstract class h {

        /* renamed from: a  reason: collision with root package name */
        final ComponentName f8148a;

        /* renamed from: b  reason: collision with root package name */
        boolean f8149b;

        /* renamed from: c  reason: collision with root package name */
        int f8150c;

        h(ComponentName componentName) {
            this.f8148a = componentName;
        }

        /* access modifiers changed from: package-private */
        public abstract void a(Intent intent);

        /* access modifiers changed from: package-private */
        public void b(int i10) {
            if (!this.f8149b) {
                this.f8149b = true;
                this.f8150c = i10;
            } else if (this.f8150c != i10) {
                throw new IllegalArgumentException("Given job ID " + i10 + " is different than previous " + this.f8150c);
            }
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }
    }

    public JobIntentService() {
        this.f8129g = Build.VERSION.SDK_INT >= 26 ? null : new ArrayList<>();
    }

    public static void c(@NonNull Context context, @NonNull ComponentName componentName, int i10, @NonNull Intent intent) {
        if (intent != null) {
            synchronized (f8121j) {
                h f10 = f(context, componentName, true, i10);
                f10.b(i10);
                f10.a(intent);
            }
            return;
        }
        throw new IllegalArgumentException("work must not be null");
    }

    public static void d(@NonNull Context context, @NonNull Class<?> cls, int i10, @NonNull Intent intent) {
        c(context, new ComponentName(context, cls), i10, intent);
    }

    static h f(Context context, ComponentName componentName, boolean z10, int i10) {
        h hVar;
        HashMap<ComponentName, h> hashMap = f8122k;
        h hVar2 = hashMap.get(componentName);
        if (hVar2 != null) {
            return hVar2;
        }
        if (Build.VERSION.SDK_INT < 26) {
            hVar = new c(context, componentName);
        } else if (z10) {
            hVar = new g(context, componentName, i10);
        } else {
            throw new IllegalArgumentException("Can't be here without a job id");
        }
        h hVar3 = hVar;
        hashMap.put(componentName, hVar3);
        return hVar3;
    }

    /* access modifiers changed from: package-private */
    public e a() {
        b bVar = this.f8123a;
        if (bVar != null) {
            return bVar.b();
        }
        synchronized (this.f8129g) {
            if (this.f8129g.size() <= 0) {
                return null;
            }
            e remove = this.f8129g.remove(0);
            return remove;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean b() {
        a aVar = this.f8125c;
        if (aVar != null) {
            aVar.cancel(this.f8126d);
        }
        this.f8127e = true;
        return i();
    }

    /* access modifiers changed from: package-private */
    public void e(boolean z10) {
        if (this.f8125c == null) {
            this.f8125c = new a();
            h hVar = this.f8124b;
            if (hVar != null && z10) {
                hVar.d();
            }
            this.f8125c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public boolean g() {
        return this.f8127e;
    }

    /* access modifiers changed from: protected */
    public abstract void h(@NonNull Intent intent);

    public boolean i() {
        return true;
    }

    /* access modifiers changed from: package-private */
    public void j() {
        ArrayList<d> arrayList = this.f8129g;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f8125c = null;
                ArrayList<d> arrayList2 = this.f8129g;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    e(false);
                } else if (!this.f8128f) {
                    this.f8124b.c();
                }
            }
        }
    }

    public void k(boolean z10) {
        this.f8126d = z10;
    }

    public IBinder onBind(@NonNull Intent intent) {
        b bVar = this.f8123a;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8123a = new f(this);
            this.f8124b = null;
            return;
        }
        this.f8123a = null;
        this.f8124b = f(this, new ComponentName(this, getClass()), false, 0);
    }

    public void onDestroy() {
        super.onDestroy();
        ArrayList<d> arrayList = this.f8129g;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f8128f = true;
                this.f8124b.c();
            }
        }
    }

    public int onStartCommand(@Nullable Intent intent, int i10, int i11) {
        if (this.f8129g == null) {
            return 2;
        }
        this.f8124b.e();
        synchronized (this.f8129g) {
            ArrayList<d> arrayList = this.f8129g;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new d(intent, i11));
            e(true);
        }
        return 3;
    }
}
