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
import com.tplink.apps.data.trafficusage.model.DetailTrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageAppCategoryBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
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
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v6.c;
import v6.e;
import v6.f;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B\u0019\b\u0007\u0012\u0006\u0010w\u001a\u00020v\u0012\u0006\u0010@\u001a\u00020=¢\u0006\u0004\bx\u0010yJ\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0002J\b\u0010\u0011\u001a\u00020\bH\u0014J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0012J\u0006\u0010\u0015\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\bJ1\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001b\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u001aJ\u0018\u0010 \u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\u000fJ\u0006\u0010\"\u001a\u00020\u000fJ\u0006\u0010#\u001a\u00020\u000fJ\u0006\u0010$\u001a\u00020\bJ\u0006\u0010%\u001a\u00020\nJ\u0006\u0010'\u001a\u00020&J\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0012J\u0006\u0010)\u001a\u00020\u000fJ\u0006\u0010*\u001a\u00020\nJ\u0006\u0010+\u001a\u00020\u000fJ\u0006\u0010,\u001a\u00020\nJ\u0018\u0010-\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0016\u0010/\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000fJ\u000e\u00100\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u00101\u001a\u00020\bJ\u000e\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020\nJ\u0006\u00104\u001a\u00020\bJ\u000e\u00105\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\u001e\u00107\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\u0006\u00106\u001a\u00020\u000fJ\u000e\u00108\u001a\u00020\b2\u0006\u00106\u001a\u00020\u000fJ\u000e\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000fJ\u001e\u0010<\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010;\u001a\u00020&R\u0014\u0010@\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010G\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010O\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010V\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000f0W8\u0002X\u0004¢\u0006\u0006\n\u0004\bX\u0010YR!\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000f0W8FX\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u000f0W8\u0002X\u0004¢\u0006\u0006\n\u0004\b`\u0010YR!\u0010d\u001a\b\u0012\u0004\u0012\u00020\u000f0W8FX\u0002¢\u0006\f\n\u0004\bb\u0010\\\u001a\u0004\bc\u0010^R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\u000f0W8\u0002X\u0004¢\u0006\u0006\n\u0004\be\u0010YR!\u0010i\u001a\b\u0012\u0004\u0012\u00020\u000f0W8FX\u0002¢\u0006\f\n\u0004\bg\u0010\\\u001a\u0004\bh\u0010^R\u001c\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060j8\u0002X\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\n0j8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010lR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010u\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010r¨\u0006|"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageClientViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Landroid/app/Application;", "application", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/net/Uri;", "q0", "Lkotlin/d1;", "D", "", "periodMode", "", "startDate", "clientMac", "", "l0", "onCleared", "Landroidx/lifecycle/LiveData;", "W", "b0", "V", "n0", "E", "endDate", "O", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;)V", "I", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "clientBean", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageAppCategoryBean;", "appCategoryBean", "B", "i0", "h0", "k0", "F", "a0", "", "G", "H", "m0", "U", "j0", "Z", "r0", "isClickArrow", "C0", "z0", "F0", "countType", "E0", "y0", "B0", "isFilterByApp", "A0", "D0", "isClickAppItem", "x0", "chooseHour", "c0", "Lw6/a;", "c", "Lw6/a;", "trafficRepository", "d", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "d0", "()Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "v0", "(Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;)V", "trafficUsageClientBean", "Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;", "e", "Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;", "e0", "()Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;", "w0", "(Lcom/tplink/apps/data/trafficusage/model/DetailTrafficUsageBean;)V", "trafficUsageClientDetailBean", "f", "Ljava/lang/Long;", "X", "()Ljava/lang/Long;", "u0", "(Ljava/lang/Long;)V", "deviceTime", "Landroidx/lifecycle/f0;", "g", "Landroidx/lifecycle/f0;", "_trafficUsageInfoGetEvent", "h", "Lkotlin/p;", "f0", "()Landroidx/lifecycle/f0;", "trafficUsageInfoGetEvent", "i", "_trafficUsageInfoLoadingEvent", "j", "g0", "trafficUsageInfoLoadingEvent", "k", "_deviceTimeRequestEvent", "l", "Y", "deviceTimeRequestEvent", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "m", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "bitmapFilePathData", "n", "showParentControlGuideEvent", "Lio/reactivex/disposables/b;", "o", "Lio/reactivex/disposables/b;", "mDisposable", "p", "mParentControlGuideDisposable", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lw6/a;)V", "q", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class TrafficUsageClientViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f43358q = new a((u) null);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private static HashMap<String, Long> f43359r = new HashMap<>();
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private static HashMap<String, Long> f43360s = new HashMap<>();

    /* renamed from: t  reason: collision with root package name */
    private static final int f43361t = 60;

    /* renamed from: u  reason: collision with root package name */
    private static final int f43362u = 24;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final w6.a f43363c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private TrafficUsageClientBean f43364d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private DetailTrafficUsageBean f43365e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Long f43366f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final f0<Boolean> f43367g = new f0<>();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f43368h = r.a(new TrafficUsageClientViewModel$trafficUsageInfoGetEvent$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final f0<Boolean> f43369i = new f0<>();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f43370j = r.a(new TrafficUsageClientViewModel$trafficUsageInfoLoadingEvent$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final f0<Boolean> f43371k = new f0<>();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final p f43372l = r.a(new TrafficUsageClientViewModel$deviceTimeRequestEvent$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final SingleLiveEvent<Uri> f43373m = new SingleLiveEvent<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final SingleLiveEvent<String> f43374n = new SingleLiveEvent<>();
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private b f43375o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private b f43376p;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R2\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR2\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageClientViewModel$a;", "", "", "DAY_TO_HOUR", "I", "HOUR_TO_MINUTE", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "curDayUpdateTimeMap", "Ljava/util/HashMap;", "curWeekUpdateTimeMap", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TrafficUsageClientViewModel(@NotNull m0 m0Var, @NotNull w6.a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        kotlin.jvm.internal.f0.p(aVar, "trafficRepository");
        this.f43363c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void C(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void D() {
        b bVar = this.f43375o;
        if (bVar != null) {
            bVar.dispose();
            this.f43375o = null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003a, code lost:
        if (r5 == null) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
        if (r5 == null) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void J(java.lang.String r2, long r3, java.lang.String r5) {
        /*
            java.lang.String r0 = "$periodMode"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "day"
            boolean r0 = kotlin.jvm.internal.f0.g(r2, r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0028
            com.tplink.apps.feature.trafficusage.helper.a$a r0 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            boolean r0 = r0.v(r3)
            if (r0 == 0) goto L_0x0028
            java.util.HashMap<java.lang.String, java.lang.Long> r2 = f43359r
            if (r5 != 0) goto L_0x001c
        L_0x001b:
            r5 = r1
        L_0x001c:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r2.put(r5, r3)
            goto L_0x003d
        L_0x0028:
            java.lang.String r0 = "week"
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r0)
            if (r2 == 0) goto L_0x003d
            com.tplink.apps.feature.trafficusage.helper.a$a r2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            boolean r2 = r2.w(r3)
            if (r2 == 0) goto L_0x003d
            java.util.HashMap<java.lang.String, java.lang.Long> r2 = f43360s
            if (r5 != 0) goto L_0x001c
            goto L_0x001b
        L_0x003d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel.J(java.lang.String, long, java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public static final void K(TrafficUsageClientViewModel trafficUsageClientViewModel) {
        kotlin.jvm.internal.f0.p(trafficUsageClientViewModel, "this$0");
        trafficUsageClientViewModel.f43369i.n(Boolean.FALSE);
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
    public static final void P(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void R(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003a, code lost:
        if (r5 == null) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
        if (r5 == null) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void S(java.lang.String r2, long r3, java.lang.String r5) {
        /*
            java.lang.String r0 = "$periodMode"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "day"
            boolean r0 = kotlin.jvm.internal.f0.g(r2, r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0028
            com.tplink.apps.feature.trafficusage.helper.a$a r0 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            boolean r0 = r0.v(r3)
            if (r0 == 0) goto L_0x0028
            java.util.HashMap<java.lang.String, java.lang.Long> r2 = f43359r
            if (r5 != 0) goto L_0x001c
        L_0x001b:
            r5 = r1
        L_0x001c:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r2.put(r5, r3)
            goto L_0x003d
        L_0x0028:
            java.lang.String r0 = "week"
            boolean r2 = kotlin.jvm.internal.f0.g(r2, r0)
            if (r2 == 0) goto L_0x003d
            com.tplink.apps.feature.trafficusage.helper.a$a r2 = com.tplink.apps.feature.trafficusage.helper.a.f43219a
            boolean r2 = r2.w(r3)
            if (r2 == 0) goto L_0x003d
            java.util.HashMap<java.lang.String, java.lang.Long> r2 = f43360s
            if (r5 != 0) goto L_0x001c
            goto L_0x001b
        L_0x003d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel.S(java.lang.String, long, java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public static final void T(TrafficUsageClientViewModel trafficUsageClientViewModel) {
        kotlin.jvm.internal.f0.p(trafficUsageClientViewModel, "this$0");
        trafficUsageClientViewModel.f43369i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public final boolean l0(String str, long j10, String str2) {
        Long l10 = 0L;
        if (kotlin.jvm.internal.f0.g(str, "day")) {
            if (com.tplink.apps.feature.trafficusage.helper.a.f43219a.v(j10)) {
                long currentTimeMillis = System.currentTimeMillis();
                Long l11 = f43359r.get(str2);
                if (l11 != null) {
                    l10 = l11;
                }
                if (currentTimeMillis - l10.longValue() < 3600000) {
                    return false;
                }
            }
        } else if (com.tplink.apps.feature.trafficusage.helper.a.f43219a.w(j10)) {
            long currentTimeMillis2 = System.currentTimeMillis();
            Long l12 = f43360s.get(str2);
            if (l12 != null) {
                l10 = l12;
            }
            if (currentTimeMillis2 - l10.longValue() < 3600000) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final void o0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final Uri q0(Application application, Bitmap bitmap) {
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
    public static final Uri s0(TrafficUsageClientViewModel trafficUsageClientViewModel, Application application, Bitmap bitmap) {
        kotlin.jvm.internal.f0.p(trafficUsageClientViewModel, "this$0");
        kotlin.jvm.internal.f0.p(application, "$application");
        return trafficUsageClientViewModel.q0(application, bitmap);
    }

    /* access modifiers changed from: private */
    public static final void t0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        if (r7.equals(r6) == false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0047, code lost:
        if (r7.equals(r6) == false) goto L_0x004b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A0(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, boolean r8) {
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
            if (r8 == 0) goto L_0x0050
            java.lang.String r6 = "app"
            goto L_0x0052
        L_0x0050:
            java.lang.String r6 = "category"
        L_0x0052:
            r1.<init>(r2, r4, r6)
            java.lang.String r6 = r0.z(r1)
            java.lang.String r7 = "CategoryTrafficUsage"
            java.lang.String r8 = "ActionShare"
            r5.e(r7, r8, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel.A0(java.lang.String, java.lang.String, boolean):void");
    }

    public final void B(@Nullable TrafficUsageClientBean trafficUsageClientBean, @NotNull TrafficUsageAppCategoryBean trafficUsageAppCategoryBean) {
        kotlin.jvm.internal.f0.p(trafficUsageAppCategoryBean, "appCategoryBean");
        b bVar = this.f43376p;
        if (bVar != null) {
            if (!bVar.isDisposed()) {
                bVar.dispose();
            }
            this.f43376p = null;
        }
        if (trafficUsageClientBean != null && this.f43363c.E(trafficUsageClientBean, trafficUsageAppCategoryBean)) {
            this.f43376p = z.timer(3, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new f(new TrafficUsageClientViewModel$checkShowParentControlGuide$2$1(this, trafficUsageClientBean)));
        }
    }

    public final void B0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        Gson a10 = rd.b.a();
        String str2 = "day";
        if (!kotlin.jvm.internal.f0.g(str, str2)) {
            str2 = "week";
        }
        e(v6.a.f35134b, "ActionShare", a10.z(new e(str2, "total", "clientDetail")));
    }

    public final void C0(@NotNull String str, boolean z10) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        Gson a10 = rd.b.a();
        String str2 = "day";
        if (!kotlin.jvm.internal.f0.g(str, str2)) {
            str2 = "week";
        }
        e(v6.a.f35134b, v6.a.f35139g, a10.z(new c(str2, z10 ? v6.a.f35145m : v6.a.f35147o)));
    }

    public final void D0(boolean z10) {
        e(v6.a.f35134b, v6.a.f35142j, rd.b.a().z(new f(z10 ? "app" : "category")));
    }

    public final void E() {
        f43359r.clear();
        f43360s.clear();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        if (r6.equals(r2) == false) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0027, code lost:
        if (r6.equals(r2) == false) goto L_0x003b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E0(@org.jetbrains.annotations.NotNull java.lang.String r6) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel.E0(java.lang.String):void");
    }

    public final void F() {
        this.f43363c.q(System.currentTimeMillis());
    }

    public final void F0() {
        e(v6.a.f35134b, v6.a.f35140h, rd.b.a().z(new c("week", (String) null, 2, (u) null)));
    }

    public final int G() {
        return this.f43363c.A();
    }

    @NotNull
    public final LiveData<Uri> H() {
        return this.f43373m;
    }

    public final void I(@NotNull String str, long j10, @Nullable Long l10, @Nullable String str2) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        D();
        String str3 = str;
        long j11 = j10;
        this.f43375o = this.f43363c.a(str3, j11, l10, str2 == null ? "" : str2).doOnSubscribe(new j(new TrafficUsageClientViewModel$getClientTrafficUsageDetailInfo$1(this, str3, j11, str2))).doOnNext(new k(new TrafficUsageClientViewModel$getClientTrafficUsageDetailInfo$2(this))).doOnError(new l(new TrafficUsageClientViewModel$getClientTrafficUsageDetailInfo$3(this))).doOnComplete(new m(str, j10, str2)).doFinally(new n(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public final void O(@NotNull String str, long j10, @Nullable Long l10, @Nullable String str2) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        D();
        String str3 = str;
        long j11 = j10;
        this.f43375o = this.f43363c.e(str3, j11, l10, str2 == null ? "" : str2).doOnSubscribe(new o(new TrafficUsageClientViewModel$getClientTrafficUsageInfo$1(this, str3, j11, str2))).doOnNext(new b(new TrafficUsageClientViewModel$getClientTrafficUsageInfo$2(this))).doOnError(new c(new TrafficUsageClientViewModel$getClientTrafficUsageInfo$3(this))).doOnComplete(new d(str, j10, str2)).doFinally(new e(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    @NotNull
    public final String U() {
        return this.f43363c.i();
    }

    public final void V() {
        this.f43363c.y().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    @NotNull
    public final LiveData<Boolean> W() {
        return this.f43363c.I();
    }

    @Nullable
    public final Long X() {
        return this.f43366f;
    }

    @NotNull
    public final f0<Boolean> Y() {
        return (f0) this.f43372l.getValue();
    }

    @NotNull
    public final String Z() {
        return this.f43363c.k();
    }

    @NotNull
    public final String a0() {
        return this.f43363c.m();
    }

    @NotNull
    public final LiveData<String> b0() {
        return this.f43374n;
    }

    @NotNull
    public final String c0(@NotNull String str, long j10, int i10) {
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
    public final TrafficUsageClientBean d0() {
        return this.f43364d;
    }

    @Nullable
    public final DetailTrafficUsageBean e0() {
        return this.f43365e;
    }

    @NotNull
    public final f0<Boolean> f0() {
        return (f0) this.f43368h.getValue();
    }

    @NotNull
    public final f0<Boolean> g0() {
        return (f0) this.f43370j.getValue();
    }

    public final boolean h0() {
        return this.f43363c.l();
    }

    public final boolean i0() {
        return this.f43363c.s();
    }

    public final boolean j0() {
        return this.f43363c.L();
    }

    public final boolean k0() {
        return pd.a.b(new java.sql.Date(this.f43363c.p()), new java.sql.Date(System.currentTimeMillis())) >= 7 && this.f43363c.s() && !this.f43363c.l();
    }

    public final boolean m0() {
        return this.f43363c.j();
    }

    public final void n0() {
        this.f43363c.n().doOnNext(new h(new TrafficUsageClientViewModel$requestDeviceTime$1(this))).doOnError(new i(new TrafficUsageClientViewModel$requestDeviceTime$2(this))).subscribe();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        D();
    }

    public final void r0(@NotNull Application application, @Nullable Bitmap bitmap) {
        kotlin.jvm.internal.f0.p(application, "application");
        z.fromCallable(new a(this, application, bitmap)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new g(new TrafficUsageClientViewModel$saveBitmapAsync$2(this)));
    }

    public final void u0(@Nullable Long l10) {
        this.f43366f = l10;
    }

    public final void v0(@Nullable TrafficUsageClientBean trafficUsageClientBean) {
        this.f43364d = trafficUsageClientBean;
    }

    public final void w0(@Nullable DetailTrafficUsageBean detailTrafficUsageBean) {
        this.f43365e = detailTrafficUsageBean;
    }

    public final void x0(boolean z10) {
        e(v6.a.f35134b, "ActionClick", z10 ? "app" : "category");
    }

    public final void y0() {
        BaseSavedStateViewModel.f(this, v6.a.f35134b, v6.a.f35136d, (String) null, 4, (Object) null);
    }

    public final void z0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        Gson a10 = rd.b.a();
        String str2 = "day";
        if (!kotlin.jvm.internal.f0.g(str, str2)) {
            str2 = "week";
        }
        e(v6.a.f35134b, v6.a.f35139g, a10.z(new c(str2, v6.a.f35146n)));
    }
}
