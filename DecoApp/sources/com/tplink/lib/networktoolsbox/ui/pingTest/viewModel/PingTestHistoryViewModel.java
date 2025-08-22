package com.tplink.lib.networktoolsbox.ui.pingTest.viewModel;

import android.app.Application;
import android.text.format.DateUtils;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestHistoryItem;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestRecord;
import gm.l;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import up.a;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010$\u001a\u00020\u0017\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\fJ\u0014\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\fJ\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0006R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\r0\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestHistoryViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "", "id", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/model/PingTestRecord;", "record", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/model/PingTestHistoryItem;", "convertToHistoryItem", "", "ping", "", "pingToStr", "Landroidx/lifecycle/f0;", "Ljava/util/ArrayList;", "getHistoryList", "", "kotlin.jvm.PlatformType", "getShowEmptyView", "Lkotlin/d1;", "getPingTestHistory", "clearPingTestHistory", "item", "deleteHistoryItem", "Landroid/app/Application;", "context", "Landroid/app/Application;", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "dataBaseStorageRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "showEmptyView", "Landroidx/lifecycle/f0;", "historyList", "originalHistoryList", "Ljava/util/ArrayList;", "getOriginalHistoryList", "()Ljava/util/ArrayList;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PingTestHistoryViewModel extends BaseViewModel {
    @NotNull
    private final Application context;
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository dataBaseStorageRepository = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final f0<ArrayList<PingTestHistoryItem>> historyList = new f0<>();
    @NotNull
    private final ArrayList<PingTestHistoryItem> originalHistoryList = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> showEmptyView = new f0<>(Boolean.FALSE);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PingTestHistoryViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.context = application;
    }

    /* access modifiers changed from: private */
    public final PingTestHistoryItem convertToHistoryItem(long j10, PingTestRecord pingTestRecord) {
        long timeStamp = pingTestRecord.getTimeStamp();
        boolean z10 = true;
        String formatDateTime = DateUtils.formatDateTime(this.context, timeStamp, 1);
        String formatDateTime2 = DateUtils.formatDateTime(this.context, timeStamp, 524304);
        String format = new SimpleDateFormat("yyyy", Locale.getDefault()).format(Long.valueOf(timeStamp));
        long timeStamp2 = pingTestRecord.getTimeStamp();
        kotlin.jvm.internal.f0.o(format, "year");
        kotlin.jvm.internal.f0.o(formatDateTime, "hourTime");
        kotlin.jvm.internal.f0.o(formatDateTime2, "month");
        String host = pingTestRecord.getHost();
        String pingToStr = pingToStr(pingTestRecord.getAvgPing());
        String packetLoss = pingTestRecord.getPacketLoss();
        String ipType = pingTestRecord.getIpType();
        if (ipType == null) {
            ipType = getString(c.r.tools_common_ipv4);
        }
        String str = ipType;
        Boolean isShowDate = pingTestRecord.isShowDate();
        if (isShowDate != null) {
            z10 = isShowDate.booleanValue();
        }
        return new PingTestHistoryItem(j10, timeStamp2, format, formatDateTime, formatDateTime2, host, pingToStr, packetLoss, str, z10, false, false, 3072, (u) null);
    }

    private final String pingToStr(float f10) {
        if (f10 <= 0.0f) {
            return getString(c.r.tools_ping_timeout);
        }
        s0 s0Var = s0.f92571a;
        String format = String.format("%.0f ms", Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        return format;
    }

    public final void clearPingTestHistory() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new PingTestHistoryViewModel$clearPingTestHistory$1(this, (kotlin.coroutines.c<? super PingTestHistoryViewModel$clearPingTestHistory$1>) null), (l) null, 2, (Object) null);
    }

    public final void deleteHistoryItem(@NotNull PingTestHistoryItem pingTestHistoryItem) {
        kotlin.jvm.internal.f0.p(pingTestHistoryItem, "item");
        CoroutineLaunchExtensionKt.m(v0.a(this), new PingTestHistoryViewModel$deleteHistoryItem$1(this, pingTestHistoryItem, (kotlin.coroutines.c<? super PingTestHistoryViewModel$deleteHistoryItem$1>) null), (l) null, 2, (Object) null);
    }

    @NotNull
    public final f0<ArrayList<PingTestHistoryItem>> getHistoryList() {
        return this.historyList;
    }

    @NotNull
    public final ArrayList<PingTestHistoryItem> getOriginalHistoryList() {
        return this.originalHistoryList;
    }

    public final void getPingTestHistory() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new PingTestHistoryViewModel$getPingTestHistory$1(this, (kotlin.coroutines.c<? super PingTestHistoryViewModel$getPingTestHistory$1>) null), (l) null, 2, (Object) null);
    }

    @NotNull
    public final f0<Boolean> getShowEmptyView() {
        return this.showEmptyView;
    }
}
