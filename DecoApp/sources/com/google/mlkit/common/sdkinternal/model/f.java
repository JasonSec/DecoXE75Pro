package com.google.mlkit.common.sdkinternal.model;

import android.app.DownloadManager;
import android.content.IntentFilter;
import android.database.Cursor;
import android.os.ParcelFileDescriptor;
import android.util.LongSparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzle;
import com.google.android.gms.internal.mlkit_common.zzlk;
import com.google.android.gms.internal.mlkit_common.zzpi;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.b;
import com.google.mlkit.common.model.d;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.h;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.l;
import com.google.mlkit.common.sdkinternal.o;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
public class f {
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static final GmsLogger f26424m = new GmsLogger("ModelDownloadManager", "");
    @GuardedBy("RemoteModelDownloadManager.class")

    /* renamed from: n  reason: collision with root package name */
    private static final Map f26425n = new HashMap();
    /* access modifiers changed from: private */
    @GuardedBy("this")

    /* renamed from: a  reason: collision with root package name */
    public final LongSparseArray f26426a = new LongSparseArray();
    /* access modifiers changed from: private */
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    public final LongSparseArray f26427b = new LongSparseArray();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final j f26428c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final DownloadManager f26429d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final d f26430e;

    /* renamed from: f  reason: collision with root package name */
    private final ModelType f26431f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final zzpr f26432g;

    /* renamed from: h  reason: collision with root package name */
    private final o f26433h;

    /* renamed from: i  reason: collision with root package name */
    private final d f26434i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private final e f26435j;

    /* renamed from: k  reason: collision with root package name */
    private final g f26436k;

    /* renamed from: l  reason: collision with root package name */
    private b f26437l;

    @VisibleForTesting
    f(@NonNull j jVar, @NonNull d dVar, @NonNull d dVar2, @NonNull g gVar, @Nullable e eVar, @NonNull zzpr zzpr) {
        this.f26428c = jVar;
        this.f26431f = dVar.e();
        this.f26430e = dVar;
        DownloadManager downloadManager = (DownloadManager) jVar.b().getSystemService("download");
        this.f26429d = downloadManager;
        this.f26432g = zzpr;
        if (downloadManager == null) {
            f26424m.d("ModelDownloadManager", "Download manager service is not available in the service.");
        }
        this.f26434i = dVar2;
        this.f26433h = o.g(jVar);
        this.f26435j = eVar;
        this.f26436k = gVar;
    }

    @WorkerThread
    @Nullable
    private final synchronized Long A(@NonNull l lVar, @NonNull b bVar) throws MlKitException {
        Preconditions.checkNotNull(bVar, "DownloadConditions can not be null");
        String d10 = this.f26433h.d(this.f26430e);
        Integer e10 = e();
        if (d10 == null || !d10.equals(lVar.a()) || e10 == null) {
            GmsLogger gmsLogger = f26424m;
            gmsLogger.d("ModelDownloadManager", "Need to download a new model.");
            j();
            DownloadManager.Request request = new DownloadManager.Request(lVar.d());
            if (this.f26434i.i(lVar.b(), lVar.c())) {
                gmsLogger.d("ModelDownloadManager", "Model update is enabled and have a previous downloaded model, use download condition");
                this.f26432g.zzf(zzpu.zzg(), this.f26430e, zzle.NO_ERROR, false, lVar.c(), zzlk.UPDATE_AVAILABLE);
            }
            request.setRequiresCharging(bVar.a());
            if (bVar.b()) {
                request.setAllowedNetworkTypes(2);
            }
            return z(request, lVar);
        }
        Integer e11 = e();
        if (e11 == null || !(e11.intValue() == 8 || e11.intValue() == 16)) {
            zzpr zzpr = this.f26432g;
            zzpi zzg = zzpu.zzg();
            d dVar = this.f26430e;
            zzpr.zzf(zzg, dVar, zzle.NO_ERROR, false, dVar.e(), zzlk.DOWNLOADING);
        }
        f26424m.d("ModelDownloadManager", "New model is already in downloading, do nothing.");
        return null;
    }

    @NonNull
    @KeepForSdk
    public static synchronized f g(@NonNull j jVar, @NonNull d dVar, @NonNull d dVar2, @NonNull g gVar, @Nullable e eVar) {
        f fVar;
        synchronized (f.class) {
            Map map = f26425n;
            if (!map.containsKey(dVar)) {
                map.put(dVar, new f(jVar, dVar, dVar2, gVar, eVar, zzqc.zzb("common")));
            }
            fVar = (f) map.get(dVar);
        }
        return fVar;
    }

    private final Task v(long j10) {
        this.f26428c.b().registerReceiver(y(j10), new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), (String) null, h.b().a());
        return w(j10).getTask();
    }

    private final synchronized TaskCompletionSource w(long j10) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f26427b.get(j10);
        if (taskCompletionSource != null) {
            return taskCompletionSource;
        }
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        this.f26427b.put(j10, taskCompletionSource2);
        return taskCompletionSource2;
    }

    /* access modifiers changed from: private */
    public final MlKitException x(@Nullable Long l10) {
        DownloadManager downloadManager = this.f26429d;
        Cursor cursor = null;
        if (!(downloadManager == null || l10 == null)) {
            cursor = downloadManager.query(new DownloadManager.Query().setFilterById(new long[]{l10.longValue()}));
        }
        int i10 = 13;
        String str = "Model downloading failed";
        if (cursor != null && cursor.moveToFirst()) {
            int i11 = cursor.getInt(cursor.getColumnIndex("reason"));
            if (i11 == 1006) {
                str = "Model downloading failed due to insufficient space on the device.";
                i10 = 101;
            } else {
                str = "Model downloading failed due to error code: " + i11 + " from Android DownloadManager";
            }
        }
        return new MlKitException(str, i10);
    }

    private final synchronized p y(long j10) {
        p pVar = (p) this.f26426a.get(j10);
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(this, j10, w(j10), (o) null);
        this.f26426a.put(j10, pVar2);
        return pVar2;
    }

    @Nullable
    private final synchronized Long z(@NonNull DownloadManager.Request request, @NonNull l lVar) {
        DownloadManager downloadManager = this.f26429d;
        if (downloadManager == null) {
            return null;
        }
        long enqueue = downloadManager.enqueue(request);
        GmsLogger gmsLogger = f26424m;
        gmsLogger.d("ModelDownloadManager", "Schedule a new downloading task: " + enqueue);
        this.f26433h.m(enqueue, lVar);
        this.f26432g.zzf(zzpu.zzg(), this.f26430e, zzle.NO_ERROR, false, lVar.c(), zzlk.SCHEDULED);
        return Long.valueOf(enqueue);
    }

    @WorkerThread
    @NonNull
    @KeepForSdk
    public Task<Void> a() {
        MlKitException mlKitException;
        l lVar;
        this.f26432g.zzf(zzpu.zzg(), this.f26430e, zzle.NO_ERROR, false, ModelType.UNKNOWN, zzlk.EXPLICITLY_REQUESTED);
        Long l10 = null;
        try {
            lVar = s();
            mlKitException = null;
        } catch (MlKitException e10) {
            mlKitException = e10;
            lVar = null;
        }
        try {
            Integer e11 = e();
            Long c10 = c();
            if (!i()) {
                if (e11 == null || e11.intValue() != 8) {
                    if (e11 != null && e11.intValue() == 16) {
                        MlKitException x10 = x(c10);
                        j();
                        return Tasks.forException(x10);
                    } else if (e11 == null || (!(e11.intValue() == 4 || e11.intValue() == 2 || e11.intValue() == 1) || c10 == null || d() == null)) {
                        if (lVar != null) {
                            l10 = A(lVar, this.f26437l);
                        }
                        return l10 == null ? Tasks.forException(new MlKitException("Failed to schedule the download task", 13, mlKitException)) : v(l10.longValue());
                    } else {
                        zzpr zzpr = this.f26432g;
                        zzpi zzg = zzpu.zzg();
                        d dVar = this.f26430e;
                        zzpr.zzf(zzg, dVar, zzle.NO_ERROR, false, dVar.e(), zzlk.DOWNLOADING);
                        return v(c10.longValue());
                    }
                }
            }
            if (lVar != null) {
                Long A = A(lVar, this.f26437l);
                if (A != null) {
                    return v(A.longValue());
                }
                f26424m.i("ModelDownloadManager", "Didn't schedule download for the updated model");
            }
            return Tasks.forResult(null);
        } catch (MlKitException e12) {
            return Tasks.forException(new MlKitException("Failed to ensure the model is downloaded.", 13, e12));
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:8|9) */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0021, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        f26424m.e("ModelDownloadManager", "Downloaded file is not found");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0015 */
    @com.google.android.gms.common.annotation.KeepForSdk
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized android.os.ParcelFileDescriptor b() {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.Long r0 = r5.c()     // Catch:{ all -> 0x0022 }
            android.app.DownloadManager r1 = r5.f26429d     // Catch:{ all -> 0x0022 }
            r2 = 0
            if (r1 == 0) goto L_0x0020
            if (r0 == 0) goto L_0x0020
            long r3 = r0.longValue()     // Catch:{ FileNotFoundException -> 0x0015 }
            android.os.ParcelFileDescriptor r2 = r1.openDownloadedFile(r3)     // Catch:{ FileNotFoundException -> 0x0015 }
            goto L_0x001e
        L_0x0015:
            com.google.android.gms.common.internal.GmsLogger r0 = f26424m     // Catch:{ all -> 0x0022 }
            java.lang.String r1 = "ModelDownloadManager"
            java.lang.String r3 = "Downloaded file is not found"
            r0.e(r1, r3)     // Catch:{ all -> 0x0022 }
        L_0x001e:
            monitor-exit(r5)
            return r2
        L_0x0020:
            monitor-exit(r5)
            return r2
        L_0x0022:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.f.b():android.os.ParcelFileDescriptor");
    }

    @KeepForSdk
    @Nullable
    public synchronized Long c() {
        return this.f26433h.e(this.f26430e);
    }

    @KeepForSdk
    @Nullable
    public synchronized String d() {
        return this.f26433h.d(this.f26430e);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:43|44) */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0047, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x008f, code lost:
        return null;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x008d */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0048 A[SYNTHETIC, Splitter:B:20:0x0048] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:43:0x008d=Splitter:B:43:0x008d, B:33:0x006e=Splitter:B:33:0x006e} */
    @com.google.android.gms.common.annotation.KeepForSdk
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.lang.Integer e() {
        /*
            r8 = this;
            monitor-enter(r8)
            java.lang.Long r0 = r8.c()     // Catch:{ all -> 0x0090 }
            android.app.DownloadManager r1 = r8.f26429d     // Catch:{ all -> 0x0090 }
            r2 = 0
            if (r1 == 0) goto L_0x008e
            if (r0 != 0) goto L_0x000e
            goto L_0x008e
        L_0x000e:
            android.app.DownloadManager$Query r3 = new android.app.DownloadManager$Query     // Catch:{ all -> 0x0090 }
            r3.<init>()     // Catch:{ all -> 0x0090 }
            r4 = 1
            long[] r5 = new long[r4]     // Catch:{ all -> 0x0090 }
            long r6 = r0.longValue()     // Catch:{ all -> 0x0090 }
            r0 = 0
            r5[r0] = r6     // Catch:{ all -> 0x0090 }
            android.app.DownloadManager$Query r3 = r3.setFilterById(r5)     // Catch:{ all -> 0x0090 }
            android.database.Cursor r1 = r1.query(r3)     // Catch:{ all -> 0x0090 }
            if (r1 == 0) goto L_0x003e
            boolean r3 = r1.moveToFirst()     // Catch:{ all -> 0x003c }
            if (r3 == 0) goto L_0x003e
            java.lang.String r3 = "status"
            int r3 = r1.getColumnIndex(r3)     // Catch:{ all -> 0x003c }
            int r3 = r1.getInt(r3)     // Catch:{ all -> 0x003c }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x003c }
            goto L_0x003f
        L_0x003c:
            r2 = move-exception
            goto L_0x0073
        L_0x003e:
            r3 = r2
        L_0x003f:
            if (r3 != 0) goto L_0x0048
            if (r1 == 0) goto L_0x0046
            r1.close()     // Catch:{ all -> 0x0090 }
        L_0x0046:
            monitor-exit(r8)
            return r2
        L_0x0048:
            int r5 = r3.intValue()     // Catch:{ all -> 0x003c }
            r6 = 2
            if (r5 == r6) goto L_0x006d
            int r5 = r3.intValue()     // Catch:{ all -> 0x003c }
            r6 = 4
            if (r5 == r6) goto L_0x006d
            int r5 = r3.intValue()     // Catch:{ all -> 0x003c }
            if (r5 == r4) goto L_0x006d
            int r5 = r3.intValue()     // Catch:{ all -> 0x003c }
            r6 = 8
            if (r5 == r6) goto L_0x006d
            int r0 = r3.intValue()     // Catch:{ all -> 0x003c }
            r4 = 16
            if (r0 == r4) goto L_0x006d
            goto L_0x006e
        L_0x006d:
            r2 = r3
        L_0x006e:
            r1.close()     // Catch:{ all -> 0x0090 }
            monitor-exit(r8)
            return r2
        L_0x0073:
            r1.close()     // Catch:{ all -> 0x0077 }
            goto L_0x008d
        L_0x0077:
            r1 = move-exception
            java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
            java.lang.String r5 = "addSuppressed"
            java.lang.Class[] r6 = new java.lang.Class[r4]     // Catch:{ Exception -> 0x008d }
            java.lang.Class<java.lang.Throwable> r7 = java.lang.Throwable.class
            r6[r0] = r7     // Catch:{ Exception -> 0x008d }
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r5, r6)     // Catch:{ Exception -> 0x008d }
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x008d }
            r4[r0] = r1     // Catch:{ Exception -> 0x008d }
            r3.invoke(r2, r4)     // Catch:{ Exception -> 0x008d }
        L_0x008d:
            throw r2     // Catch:{ all -> 0x0090 }
        L_0x008e:
            monitor-exit(r8)
            return r2
        L_0x0090:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.f.e():java.lang.Integer");
    }

    @KeepForSdk
    public int f(@NonNull Long l10) {
        int columnIndex;
        DownloadManager downloadManager = this.f26429d;
        Cursor cursor = null;
        if (!(downloadManager == null || l10 == null)) {
            cursor = downloadManager.query(new DownloadManager.Query().setFilterById(new long[]{l10.longValue()}));
        }
        if (cursor == null || !cursor.moveToFirst() || (columnIndex = cursor.getColumnIndex("reason")) == -1) {
            return 0;
        }
        return cursor.getInt(columnIndex);
    }

    @WorkerThread
    @KeepForSdk
    public boolean h() throws MlKitException {
        try {
            if (i()) {
                return true;
            }
        } catch (MlKitException unused) {
            f26424m.d("ModelDownloadManager", "Failed to check if the model exist locally.");
        }
        Long c10 = c();
        String d10 = d();
        if (c10 == null || d10 == null) {
            f26424m.d("ModelDownloadManager", "No new model is downloading.");
            j();
            return false;
        }
        Integer e10 = e();
        f26424m.d("ModelDownloadManager", "Download Status code: ".concat(String.valueOf(e10)));
        if (e10 != null) {
            return Objects.equal(e10, 8) && u(d10) != null;
        }
        j();
        return false;
    }

    @KeepForSdk
    public boolean i() throws MlKitException {
        return this.f26434i.i(this.f26430e.f(), this.f26431f);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0053, code lost:
        return;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void j() throws com.google.mlkit.common.MlKitException {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.Long r0 = r5.c()     // Catch:{ all -> 0x0054 }
            android.app.DownloadManager r1 = r5.f26429d     // Catch:{ all -> 0x0054 }
            if (r1 == 0) goto L_0x0052
            if (r0 != 0) goto L_0x000c
            goto L_0x0052
        L_0x000c:
            com.google.android.gms.common.internal.GmsLogger r1 = f26424m     // Catch:{ all -> 0x0054 }
            java.lang.String r2 = "Cancel or remove existing downloading task: "
            java.lang.String r3 = r0.toString()     // Catch:{ all -> 0x0054 }
            java.lang.String r2 = r2.concat(r3)     // Catch:{ all -> 0x0054 }
            java.lang.String r3 = "ModelDownloadManager"
            r1.d(r3, r2)     // Catch:{ all -> 0x0054 }
            android.app.DownloadManager r1 = r5.f26429d     // Catch:{ all -> 0x0054 }
            r2 = 1
            long[] r2 = new long[r2]     // Catch:{ all -> 0x0054 }
            long r3 = r0.longValue()     // Catch:{ all -> 0x0054 }
            r0 = 0
            r2[r0] = r3     // Catch:{ all -> 0x0054 }
            int r0 = r1.remove(r2)     // Catch:{ all -> 0x0054 }
            if (r0 > 0) goto L_0x0038
            java.lang.Integer r0 = r5.e()     // Catch:{ all -> 0x0054 }
            if (r0 != 0) goto L_0x0036
            goto L_0x0038
        L_0x0036:
            monitor-exit(r5)
            return
        L_0x0038:
            com.google.mlkit.common.sdkinternal.model.d r0 = r5.f26434i     // Catch:{ all -> 0x0054 }
            com.google.mlkit.common.model.d r1 = r5.f26430e     // Catch:{ all -> 0x0054 }
            java.lang.String r1 = r1.f()     // Catch:{ all -> 0x0054 }
            com.google.mlkit.common.model.d r2 = r5.f26430e     // Catch:{ all -> 0x0054 }
            com.google.mlkit.common.sdkinternal.ModelType r2 = r2.e()     // Catch:{ all -> 0x0054 }
            r0.c(r1, r2)     // Catch:{ all -> 0x0054 }
            com.google.mlkit.common.sdkinternal.o r0 = r5.f26433h     // Catch:{ all -> 0x0054 }
            com.google.mlkit.common.model.d r1 = r5.f26430e     // Catch:{ all -> 0x0054 }
            r0.a(r1)     // Catch:{ all -> 0x0054 }
            monitor-exit(r5)
            return
        L_0x0052:
            monitor-exit(r5)
            return
        L_0x0054:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.f.j():void");
    }

    @KeepForSdk
    public void k(@NonNull b bVar) {
        Preconditions.checkNotNull(bVar, "DownloadConditions can not be null");
        this.f26437l = bVar;
    }

    @KeepForSdk
    public synchronized void l(@NonNull String str) throws MlKitException {
        this.f26433h.o(this.f26430e, str);
        j();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0086, code lost:
        return r1;
     */
    @androidx.annotation.WorkerThread
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.google.mlkit.common.sdkinternal.l s() throws com.google.mlkit.common.MlKitException {
        /*
            r9 = this;
            monitor-enter(r9)
            boolean r0 = r9.i()     // Catch:{ all -> 0x00be }
            if (r0 == 0) goto L_0x001b
            com.google.android.gms.internal.mlkit_common.zzpr r1 = r9.f26432g     // Catch:{ all -> 0x00be }
            com.google.android.gms.internal.mlkit_common.zzpi r2 = com.google.android.gms.internal.mlkit_common.zzpu.zzg()     // Catch:{ all -> 0x00be }
            com.google.mlkit.common.model.d r3 = r9.f26430e     // Catch:{ all -> 0x00be }
            com.google.android.gms.internal.mlkit_common.zzle r4 = com.google.android.gms.internal.mlkit_common.zzle.NO_ERROR     // Catch:{ all -> 0x00be }
            r5 = 0
            com.google.mlkit.common.sdkinternal.ModelType r6 = r3.e()     // Catch:{ all -> 0x00be }
            com.google.android.gms.internal.mlkit_common.zzlk r7 = com.google.android.gms.internal.mlkit_common.zzlk.LIVE     // Catch:{ all -> 0x00be }
            r1.zzf(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x00be }
        L_0x001b:
            com.google.mlkit.common.sdkinternal.model.e r1 = r9.f26435j     // Catch:{ all -> 0x00be }
            if (r1 == 0) goto L_0x00b4
            com.google.mlkit.common.model.d r2 = r9.f26430e     // Catch:{ all -> 0x00be }
            com.google.mlkit.common.sdkinternal.l r1 = r1.a(r2)     // Catch:{ all -> 0x00be }
            r2 = 0
            if (r1 != 0) goto L_0x002a
            monitor-exit(r9)
            return r2
        L_0x002a:
            com.google.mlkit.common.sdkinternal.j r3 = r9.f26428c     // Catch:{ all -> 0x00be }
            com.google.mlkit.common.model.d r4 = r9.f26430e     // Catch:{ all -> 0x00be }
            java.lang.String r5 = r1.a()     // Catch:{ all -> 0x00be }
            com.google.mlkit.common.sdkinternal.o r6 = com.google.mlkit.common.sdkinternal.o.g(r3)     // Catch:{ all -> 0x00be }
            java.lang.String r4 = r6.f(r4)     // Catch:{ all -> 0x00be }
            boolean r4 = r5.equals(r4)     // Catch:{ all -> 0x00be }
            r5 = 0
            r7 = 1
            if (r4 == 0) goto L_0x005f
            android.content.Context r3 = r3.b()     // Catch:{ all -> 0x00be }
            java.lang.String r3 = com.google.mlkit.common.sdkinternal.c.a(r3)     // Catch:{ all -> 0x00be }
            java.lang.String r4 = r6.l()     // Catch:{ all -> 0x00be }
            boolean r3 = r3.equals(r4)     // Catch:{ all -> 0x00be }
            if (r3 == 0) goto L_0x005f
            com.google.android.gms.common.internal.GmsLogger r3 = f26424m     // Catch:{ all -> 0x00be }
            java.lang.String r4 = "ModelDownloadManager"
            java.lang.String r6 = "The model is incompatible with TFLite and the app is not upgraded, do not download"
            r3.e(r4, r6)     // Catch:{ all -> 0x00be }
            r3 = r5
            goto L_0x0060
        L_0x005f:
            r3 = r7
        L_0x0060:
            if (r0 != 0) goto L_0x0069
            com.google.mlkit.common.sdkinternal.o r4 = r9.f26433h     // Catch:{ all -> 0x00be }
            com.google.mlkit.common.model.d r6 = r9.f26430e     // Catch:{ all -> 0x00be }
            r4.c(r6)     // Catch:{ all -> 0x00be }
        L_0x0069:
            com.google.mlkit.common.sdkinternal.j r4 = r9.f26428c     // Catch:{ all -> 0x00be }
            com.google.mlkit.common.model.d r6 = r9.f26430e     // Catch:{ all -> 0x00be }
            java.lang.String r8 = r1.a()     // Catch:{ all -> 0x00be }
            com.google.mlkit.common.sdkinternal.o r4 = com.google.mlkit.common.sdkinternal.o.g(r4)     // Catch:{ all -> 0x00be }
            java.lang.String r4 = r4.h(r6)     // Catch:{ all -> 0x00be }
            boolean r4 = r8.equals(r4)     // Catch:{ all -> 0x00be }
            r4 = r4 ^ r7
            if (r3 == 0) goto L_0x0087
            if (r0 == 0) goto L_0x0085
            if (r4 != 0) goto L_0x0085
            goto L_0x0088
        L_0x0085:
            monitor-exit(r9)
            return r1
        L_0x0087:
            r5 = r4
        L_0x0088:
            if (r0 == 0) goto L_0x0090
            r0 = r5 ^ r3
            if (r0 == 0) goto L_0x0090
            monitor-exit(r9)
            return r2
        L_0x0090:
            com.google.mlkit.common.MlKitException r0 = new com.google.mlkit.common.MlKitException     // Catch:{ all -> 0x00be }
            com.google.mlkit.common.model.d r1 = r9.f26430e     // Catch:{ all -> 0x00be }
            java.lang.String r1 = r1.c()     // Catch:{ all -> 0x00be }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00be }
            r2.<init>()     // Catch:{ all -> 0x00be }
            java.lang.String r3 = "The model "
            r2.append(r3)     // Catch:{ all -> 0x00be }
            r2.append(r1)     // Catch:{ all -> 0x00be }
            java.lang.String r1 = " is incompatible with TFLite runtime"
            r2.append(r1)     // Catch:{ all -> 0x00be }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x00be }
            r2 = 100
            r0.<init>(r1, r2)     // Catch:{ all -> 0x00be }
            throw r0     // Catch:{ all -> 0x00be }
        L_0x00b4:
            com.google.mlkit.common.MlKitException r0 = new com.google.mlkit.common.MlKitException     // Catch:{ all -> 0x00be }
            java.lang.String r1 = "Please include com.google.mlkit:linkfirebase sdk as your dependency when you try to download from Firebase."
            r2 = 14
            r0.<init>(r1, r2)     // Catch:{ all -> 0x00be }
            throw r0     // Catch:{ all -> 0x00be }
        L_0x00be:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.f.s():com.google.mlkit.common.sdkinternal.l");
    }

    @Nullable
    public final File u(@NonNull String str) throws MlKitException {
        GmsLogger gmsLogger = f26424m;
        gmsLogger.d("ModelDownloadManager", "Model downloaded successfully");
        this.f26432g.zzf(zzpu.zzg(), this.f26430e, zzle.NO_ERROR, true, this.f26431f, zzlk.SUCCEEDED);
        ParcelFileDescriptor b10 = b();
        if (b10 == null) {
            j();
            return null;
        }
        gmsLogger.d("ModelDownloadManager", "moving downloaded model from external storage to private folder.");
        try {
            return this.f26436k.b(b10, str, this.f26430e);
        } finally {
            j();
        }
    }
}
