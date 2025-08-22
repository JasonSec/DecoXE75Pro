package com.tplink.apps.feature.trafficusage.viewmodel;

import android.content.Context;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import b7.b;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.trafficusage.model.TrafficUsageBean;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.design.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w6.a;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\bB\u0010CJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J'\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0018\u0010\u0015\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u0002J\u0016\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010,\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00180-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R!\u00105\u001a\b\u0012\u0004\u0012\u00020\u00180-8FX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00180-8\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u0010/R!\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180-8FX\u0002¢\u0006\f\n\u0004\b8\u00102\u001a\u0004\b9\u00104R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00180-8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010/R!\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00180-8FX\u0002¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\b>\u00104¨\u0006D"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "position", "E", "Lkotlin/d1;", "F", "", "periodMode", "", "startDate", "endDate", "v", "(Ljava/lang/String;JLjava/lang/Long;)V", "", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "list", "L", "Landroid/content/Context;", "context", "tag", "C", "curMillTime", "t", "", "D", "Lw6/a;", "c", "Lw6/a;", "trafficRepository", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "d", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "u", "()Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;", "K", "(Lcom/tplink/apps/data/trafficusage/model/TrafficUsageBean;)V", "trafficUsageBean", "e", "Ljava/lang/Long;", "r", "()Ljava/lang/Long;", "J", "(Ljava/lang/Long;)V", "deviceTime", "Landroidx/lifecycle/f0;", "f", "Landroidx/lifecycle/f0;", "_trafficUsageInfoGetEvent", "g", "Lkotlin/p;", "A", "()Landroidx/lifecycle/f0;", "trafficUsageInfoGetEvent", "h", "_trafficUsageInfoLoadingEvent", "i", "B", "trafficUsageInfoLoadingEvent", "j", "_deviceTimeRequestEvent", "k", "s", "deviceTimeRequestEvent", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lw6/a;)V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class TrafficUsageViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f43394c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private TrafficUsageBean f43395d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Long f43396e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<Boolean> f43397f = new f0<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f43398g = r.a(new TrafficUsageViewModel$trafficUsageInfoGetEvent$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final f0<Boolean> f43399h = new f0<>();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final p f43400i = r.a(new TrafficUsageViewModel$trafficUsageInfoLoadingEvent$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final f0<Boolean> f43401j = new f0<>();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final p f43402k = r.a(new TrafficUsageViewModel$deviceTimeRequestEvent$2(this));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TrafficUsageViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        kotlin.jvm.internal.f0.p(aVar, "trafficRepository");
        this.f43394c = aVar;
    }

    private final int E(int i10) {
        Calendar instance = Calendar.getInstance(Locale.US);
        int firstDayOfWeek = i10 + instance.getFirstDayOfWeek();
        return firstDayOfWeek > instance.getMaximum(7) ? firstDayOfWeek - instance.getMaximum(7) : firstDayOfWeek;
    }

    /* access modifiers changed from: private */
    public static final void G(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final int M(TrafficUsageClientBean trafficUsageClientBean, TrafficUsageClientBean trafficUsageClientBean2) {
        kotlin.jvm.internal.f0.p(trafficUsageClientBean, "o1");
        kotlin.jvm.internal.f0.p(trafficUsageClientBean2, "o2");
        int i10 = ((trafficUsageClientBean.getClientTrafficUsageDownload() + trafficUsageClientBean.getClientTrafficUsageUpload()) > (trafficUsageClientBean2.getClientTrafficUsageDownload() + trafficUsageClientBean2.getClientTrafficUsageUpload()) ? 1 : ((trafficUsageClientBean.getClientTrafficUsageDownload() + trafficUsageClientBean.getClientTrafficUsageUpload()) == (trafficUsageClientBean2.getClientTrafficUsageDownload() + trafficUsageClientBean2.getClientTrafficUsageUpload()) ? 0 : -1));
        if (i10 > 0) {
            return -1;
        }
        return i10 < 0 ? 1 : 0;
    }

    /* access modifiers changed from: private */
    public static final void w(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void z(TrafficUsageViewModel trafficUsageViewModel) {
        kotlin.jvm.internal.f0.p(trafficUsageViewModel, "this$0");
        trafficUsageViewModel.f43399h.n(Boolean.FALSE);
    }

    @NotNull
    public final f0<Boolean> A() {
        return (f0) this.f43398g.getValue();
    }

    @NotNull
    public final f0<Boolean> B() {
        return (f0) this.f43400i.getValue();
    }

    @NotNull
    public final String C(@Nullable Context context, int i10) {
        String str;
        Calendar L = b.L();
        L.set(7, E(i10));
        String str2 = "";
        if (context != null) {
            switch (L.get(7)) {
                case 1:
                    str2 = context.getString(c.k.week_abbreviation_sunday);
                    str = "context.getString(\n     …_sunday\n                )";
                    break;
                case 2:
                    str2 = context.getString(c.k.week_abbreviation_monday);
                    str = "context.getString(\n     …_monday\n                )";
                    break;
                case 3:
                    str2 = context.getString(c.k.week_abbreviation_tuesday);
                    str = "context.getString(\n     …tuesday\n                )";
                    break;
                case 4:
                    str2 = context.getString(c.k.week_abbreviation_wednesday);
                    str = "context.getString(\n     …dnesday\n                )";
                    break;
                case 5:
                    str2 = context.getString(c.k.week_abbreviation_thursday);
                    str = "context.getString(\n     …hursday\n                )";
                    break;
                case 6:
                    str2 = context.getString(c.k.week_abbreviation_friday);
                    str = "context.getString(\n     …_friday\n                )";
                    break;
                case 7:
                    str2 = context.getString(c.k.week_abbreviation_saturday);
                    str = "context.getString(\n     …aturday\n                )";
                    break;
            }
            kotlin.jvm.internal.f0.o(str2, str);
        }
        return str2;
    }

    public final boolean D() {
        return this.f43394c.g();
    }

    public final void F() {
        this.f43394c.n().doOnSubscribe(new m0(new TrafficUsageViewModel$requestDeviceTime$1(this))).doOnNext(new n0(new TrafficUsageViewModel$requestDeviceTime$2(this))).doOnError(new o0(new TrafficUsageViewModel$requestDeviceTime$3(this))).subscribe();
    }

    public final void J(@Nullable Long l10) {
        this.f43396e = l10;
    }

    public final void K(@Nullable TrafficUsageBean trafficUsageBean) {
        this.f43395d = trafficUsageBean;
    }

    public final void L(@NotNull List<TrafficUsageClientBean> list) {
        kotlin.jvm.internal.f0.p(list, "list");
        Collections.sort(list, new h0());
    }

    @Nullable
    public final Long r() {
        return this.f43396e;
    }

    @NotNull
    public final f0<Boolean> s() {
        return (f0) this.f43402k.getValue();
    }

    public final long t(long j10, @NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        Calendar L = b.L();
        L.setTimeInMillis(j10);
        Calendar I = kotlin.jvm.internal.f0.g(str, "day") ? b.I(L, -6) : b.J(b.I(L, 1), -1);
        I.set(11, 0);
        I.set(12, 0);
        I.set(13, 0);
        I.set(14, 0);
        return I.getTimeInMillis();
    }

    @Nullable
    public final TrafficUsageBean u() {
        return this.f43395d;
    }

    public final void v(@NotNull String str, long j10, @Nullable Long l10) {
        kotlin.jvm.internal.f0.p(str, "periodMode");
        this.f43394c.b(str, j10, l10).doOnSubscribe(new i0(new TrafficUsageViewModel$getTrafficUsageInfo$1(this))).doOnNext(new j0(new TrafficUsageViewModel$getTrafficUsageInfo$2(this))).doOnError(new k0(new TrafficUsageViewModel$getTrafficUsageInfo$3(this))).doFinally(new l0(this)).subscribe();
    }
}
