package com.tplink.apps.feature.trafficusage.viewmodel;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.google.gson.Gson;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.trafficusage.model.TrafficUsageBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v6.c;
import v6.d;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 d2\u00020\u0001:\u0001eB\u0019\b\u0007\u0012\u0006\u0010a\u001a\u00020`\u0012\u0006\u00103\u001a\u000200¢\u0006\u0004\bb\u0010cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0014J\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0013J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0004J'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0002J\u0006\u0010\u001d\u001a\u00020\u0002J\u0006\u0010\u001e\u001a\u00020\u0002J\u0006\u0010\u001f\u001a\u00020\u0002J\u0006\u0010 \u001a\u00020\u0004J\u0006\u0010!\u001a\u00020\rJ\u0006\u0010#\u001a\u00020\"J\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0013J\u0018\u0010%\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0016\u0010'\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0002J\u000e\u0010(\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010)\u001a\u00020\u0004J\u000e\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\rJ\u0006\u0010,\u001a\u00020\u0004J\u0016\u0010-\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rJ\u001e\u0010/\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\"R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010B\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER!\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00020C8FX\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010ER!\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00020C8FX\u0002¢\u0006\f\n\u0004\bN\u0010H\u001a\u0004\bO\u0010JR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010ER!\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00020C8FX\u0002¢\u0006\f\n\u0004\bS\u0010H\u001a\u0004\bT\u0010JR\u001c\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0V8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001c\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020V8\u0002X\u0004¢\u0006\u0006\n\u0004\bZ\u0010XR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006f"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageDetailViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "enable", "Lkotlin/d1;", "o0", "Landroid/app/Application;", "application", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/net/Uri;", "a0", "y", "", "periodMode", "", "startDate", "V", "onCleared", "Landroidx/lifecycle/LiveData;", "J", "D", "e0", "C", "X", "endDate", "K", "(Ljava/lang/String;JLjava/lang/Long;)V", "W", "T", "S", "U", "z", "G", "", "A", "B", "b0", "isClickArrow", "n0", "l0", "q0", "countType", "p0", "k0", "m0", "chooseHour", "H", "Lw6/a;", "c", "Lw6/a;", "trafficRepository", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "d", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "I", "()Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "j0", "(Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;)V", "trafficUsageBean", "e", "Ljava/lang/Long;", "E", "()Ljava/lang/Long;", "i0", "(Ljava/lang/Long;)V", "deviceTime", "Landroidx/lifecycle/f0;", "f", "Landroidx/lifecycle/f0;", "_trafficUsageInfoGetEvent", "g", "Lkotlin/p;", "Q", "()Landroidx/lifecycle/f0;", "trafficUsageInfoGetEvent", "h", "_trafficUsageInfoLoadingEvent", "i", "R", "trafficUsageInfoLoadingEvent", "j", "_deviceTimeRequestEvent", "k", "F", "deviceTimeRequestEvent", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "l", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "bitmapFilePathData", "m", "mTrafficUsageDetailSettingEvent", "Lio/reactivex/disposables/b;", "n", "Lio/reactivex/disposables/b;", "mDisposable", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lw6/a;)V", "o", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class TrafficUsageDetailViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f43377o = new a((u) null);

    /* renamed from: p  reason: collision with root package name */
    private static long f43378p = 0;

    /* renamed from: q  reason: collision with root package name */
    private static long f43379q = 0;

    /* renamed from: r  reason: collision with root package name */
    private static final int f43380r = 60;

    /* renamed from: s  reason: collision with root package name */
    private static final int f43381s = 24;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final w6.a f43382c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private TrafficUsageBean f43383d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Long f43384e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<Boolean> f43385f = new f0<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f43386g = r.a(new TrafficUsageDetailViewModel$trafficUsageInfoGetEvent$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final f0<Boolean> f43387h = new f0<>();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final p f43388i = r.a(new TrafficUsageDetailViewModel$trafficUsageInfoLoadingEvent$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final f0<Boolean> f43389j = new f0<>();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final p f43390k = r.a(new TrafficUsageDetailViewModel$deviceTimeRequestEvent$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final SingleLiveEvent<Uri> f43391l = new SingleLiveEvent<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f43392m = new SingleLiveEvent<>();
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private b f43393n;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageDetailViewModel$a;", "", "", "DAY_TO_HOUR", "I", "HOUR_TO_MINUTE", "", "curDayUpdateTime", "J", "curWeekUpdateTime", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TrafficUsageDetailViewModel(@NotNull m0 m0Var, @NotNull w6.a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        kotlin.jvm.internal.f0.p(aVar, "trafficRepository");
        this.f43382c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void L(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void N(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void O(String str, long j10) {
        kotlin.jvm.internal.f0.p(str, "$periodMode");
        if (kotlin.jvm.internal.f0.g(str, "day") && com.tplink.apps.feature.trafficusage.helper.a.f43219a.v(j10)) {
            f43378p = System.currentTimeMillis();
        } else if (kotlin.jvm.internal.f0.g(str, "week") && com.tplink.apps.feature.trafficusage.helper.a.f43219a.w(j10)) {
            f43379q = System.currentTimeMillis();
        }
    }

    /* access modifiers changed from: private */
    public static final void P(TrafficUsageDetailViewModel trafficUsageDetailViewModel) {
        kotlin.jvm.internal.f0.p(trafficUsageDetailViewModel, "this$0");
        trafficUsageDetailViewModel.f43387h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public final boolean V(String str, long j10) {
        if (kotlin.jvm.internal.f0.g(str, "day")) {
            if (com.tplink.apps.feature.trafficusage.helper.a.f43219a.v(j10) && System.currentTimeMillis() - f43378p < 3600000) {
                return false;
            }
        } else if (com.tplink.apps.feature.trafficusage.helper.a.f43219a.w(j10) && System.currentTimeMillis() - f43379q < 3600000) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void Y(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final Uri a0(Application application, Bitmap bitmap) {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        Uri uri = null;
        if (bitmap == null) {
            return null;
        }
        File file = new File(application.getCacheDir().toString() + "/image_cache/");
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file.toString() + File.separator + ("share_" + System.currentTimeMillis() + ".png"));
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    fileOutputStream.flush();
                    Uri f10 = FileProvider.f(application, application.getPackageName() + ".provider", file2);
                    try {
                        d1 d1Var = d1.f92397a;
                        try {
                            kotlin.io.b.a(bufferedOutputStream, (Throwable) null);
                            try {
                                kotlin.io.b.a(fileOutputStream, (Throwable) null);
                                return f10;
                            } catch (Exception e10) {
                                e = e10;
                                uri = f10;
                                td.a.f(e.getMessage());
                                return uri;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            uri = f10;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        uri = f10;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
            td.a.f(e.getMessage());
            return uri;
        } catch (Throwable th6) {
            kotlin.io.b.a(fileOutputStream, th);
            throw th6;
        }
    }

    /* access modifiers changed from: private */
    public static final Uri c0(TrafficUsageDetailViewModel trafficUsageDetailViewModel, Application application, Bitmap bitmap) {
        kotlin.jvm.internal.f0.p(trafficUsageDetailViewModel, "this$0");
        kotlin.jvm.internal.f0.p(application, "$application");
        return trafficUsageDetailViewModel.a0(application, bitmap);
    }

    /* access modifiers changed from: private */
    public static final void d0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g0(TrafficUsageDetailViewModel trafficUsageDetailViewModel) {
        kotlin.jvm.internal.f0.p(trafficUsageDetailViewModel, "this$0");
        trafficUsageDetailViewModel.f43392m.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void h0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void o0(boolean z10) {
        e(v6.a.f35134b, v6.a.f35137e, rd.b.a().z(new d(z10)));
    }

    private final void y() {
        b bVar = this.f43393n;
        if (bVar != null) {
            bVar.dispose();
            this.f43393n = null;
        }
    }

    public final int A() {
        return this.f43382c.A();
    }

    @NotNull
    public final LiveData<Uri> B() {
        return this.f43391l;
    }

    public final void C() {
        this.f43382c.y().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    @NotNull
    public final LiveData<Boolean> D() {
        return this.f43382c.I();
    }

    @Nullable
    public final Long E() {
        return this.f43384e;
    }

    @NotNull
    public final f0<Boolean> F() {
        return (f0) this.f43390k.getValue();
    }

    @NotNull
    public final String G() {
        return this.f43382c.m();
    }

    @NotNull
    public final String H(@NotNull String str, long j10, int i10) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        instance.setTimeInMillis(j10);
        if (kotlin.jvm.internal.f0.g(str, "week")) {
            String format = new SimpleDateFormat("EEEE, MMM dd, yyyy", Locale.getDefault()).format(new Date(b7.b.I(instance, i10).getTimeInMillis()));
            kotlin.jvm.internal.f0.o(format, "SimpleDateFormat(\"EEEE, …      )\n                )");
            return format;
        } else if (i10 == 24) {
            return "";
        } else {
            return b7.b.y(i10 * 60) + " - " + b7.b.y((i10 + 1) * 60);
        }
    }

    @Nullable
    public final TrafficUsageBean I() {
        return this.f43383d;
    }

    @NotNull
    public final LiveData<Boolean> J() {
        return this.f43392m;
    }

    public final void K(@NotNull String str, long j10, @Nullable Long l10) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        y();
        this.f43393n = this.f43382c.b(str, j10, l10).doOnSubscribe(new b0(new TrafficUsageDetailViewModel$getTrafficUsageInfo$1(this, str, j10))).doOnNext(new c0(new TrafficUsageDetailViewModel$getTrafficUsageInfo$2(this))).doOnError(new d0(new TrafficUsageDetailViewModel$getTrafficUsageInfo$3(this))).doOnComplete(new t(str, j10)).doFinally(new u(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    @NotNull
    public final f0<Boolean> Q() {
        return (f0) this.f43386g.getValue();
    }

    @NotNull
    public final f0<Boolean> R() {
        return (f0) this.f43388i.getValue();
    }

    public final boolean S() {
        return this.f43382c.d();
    }

    public final boolean T() {
        return this.f43382c.s();
    }

    public final boolean U() {
        return pd.a.b(new java.sql.Date(this.f43382c.p()), new java.sql.Date(System.currentTimeMillis())) >= 7 && this.f43382c.s() && !this.f43382c.l();
    }

    public final boolean W() {
        return this.f43382c.g();
    }

    public final void X() {
        this.f43382c.n().doOnNext(new w(new TrafficUsageDetailViewModel$requestDeviceTime$1(this))).doOnError(new x(new TrafficUsageDetailViewModel$requestDeviceTime$2(this))).subscribe();
    }

    public final void b0(@NotNull Application application, @Nullable Bitmap bitmap) {
        kotlin.jvm.internal.f0.p(application, "application");
        z.fromCallable(new s(this, application, bitmap)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new v(new TrafficUsageDetailViewModel$saveBitmapAsync$2(this)));
    }

    public final void e0(boolean z10) {
        this.f43382c.c(z10).R(new y(new TrafficUsageDetailViewModel$setDetailStatisticsSetting$1(this))).M(new z(this)).O(new a0(new TrafficUsageDetailViewModel$setDetailStatisticsSetting$3(this))).N0(io.reactivex.schedulers.b.d()).J0();
        o0(z10);
    }

    public final void i0(@Nullable Long l10) {
        this.f43384e = l10;
    }

    public final void j0(@Nullable TrafficUsageBean trafficUsageBean) {
        this.f43383d = trafficUsageBean;
    }

    public final void k0() {
        BaseSavedStateViewModel.f(this, v6.a.f35134b, v6.a.f35136d, (String) null, 4, (Object) null);
    }

    public final void l0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        Gson a10 = rd.b.a();
        String str2 = "day";
        if (!kotlin.jvm.internal.f0.g(str, str2)) {
            str2 = "week";
        }
        e(v6.a.f35134b, v6.a.f35139g, a10.z(new c(str2, v6.a.f35146n)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        if (r7.equals(r6) == false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0047, code lost:
        if (r7.equals(r6) == false) goto L_0x004b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m0(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "periodMode"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "countType"
            kotlin.jvm.internal.f0.p(r7, r0)
            com.google.gson.Gson r0 = rd.b.a()
            v6.e r1 = new v6.e
            java.lang.String r2 = "day"
            boolean r6 = kotlin.jvm.internal.f0.g(r6, r2)
            if (r6 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            java.lang.String r2 = "week"
        L_0x001b:
            int r6 = r7.hashCode()
            r3 = -838595071(0xffffffffce040e01, float:-5.5387757E8)
            java.lang.String r4 = "total"
            if (r6 == r3) goto L_0x0041
            r3 = 96673(0x179a1, float:1.35468E-40)
            if (r6 == r3) goto L_0x003a
            r3 = 1427818632(0x551ac888, float:1.06366291E13)
            if (r6 == r3) goto L_0x0031
            goto L_0x004b
        L_0x0031:
            java.lang.String r6 = "download"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x004a
            goto L_0x004b
        L_0x003a:
            java.lang.String r6 = "all"
            boolean r6 = r7.equals(r6)
            goto L_0x004b
        L_0x0041:
            java.lang.String r6 = "upload"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x004a
            goto L_0x004b
        L_0x004a:
            r4 = r6
        L_0x004b:
            java.lang.String r6 = "clientList"
            r1.<init>(r2, r4, r6)
            java.lang.String r6 = r0.z(r1)
            java.lang.String r7 = "CategoryTrafficUsage"
            java.lang.String r0 = "ActionShare"
            r5.e(r7, r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel.m0(java.lang.String, java.lang.String):void");
    }

    public final void n0(@NotNull String str, boolean z10) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        Gson a10 = rd.b.a();
        String str2 = "day";
        if (!kotlin.jvm.internal.f0.g(str, str2)) {
            str2 = "week";
        }
        e(v6.a.f35134b, v6.a.f35139g, a10.z(new c(str2, z10 ? v6.a.f35145m : v6.a.f35147o)));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        y();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        if (r6.equals(r2) == false) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0027, code lost:
        if (r6.equals(r2) == false) goto L_0x003b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p0(@org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "countType"
            kotlin.jvm.internal.f0.p(r6, r0)
            com.google.gson.Gson r0 = rd.b.a()
            v6.g r1 = new v6.g
            int r2 = r6.hashCode()
            r3 = -838595071(0xffffffffce040e01, float:-5.5387757E8)
            java.lang.String r4 = "total"
            if (r2 == r3) goto L_0x0031
            r3 = 96673(0x179a1, float:1.35468E-40)
            if (r2 == r3) goto L_0x002a
            r3 = 1427818632(0x551ac888, float:1.06366291E13)
            if (r2 == r3) goto L_0x0021
            goto L_0x003b
        L_0x0021:
            java.lang.String r2 = "download"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto L_0x003a
            goto L_0x003b
        L_0x002a:
            java.lang.String r2 = "all"
            boolean r6 = r6.equals(r2)
            goto L_0x003b
        L_0x0031:
            java.lang.String r2 = "upload"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r4 = r2
        L_0x003b:
            r1.<init>(r4)
            java.lang.String r6 = r0.z(r1)
            java.lang.String r0 = "CategoryTrafficUsage"
            java.lang.String r1 = "ActionSwitchTrafficType"
            r5.e(r0, r1, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel.p0(java.lang.String):void");
    }

    public final void q0() {
        e(v6.a.f35134b, v6.a.f35140h, rd.b.a().z(new c("week", (String) null, 2, (u) null)));
    }

    public final void z() {
        this.f43382c.q(System.currentTimeMillis());
    }
}
