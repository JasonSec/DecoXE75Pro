package com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl;

import android.content.Context;
import android.location.LocationManager;
import androidx.core.app.FrameMetricsAggregator;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.f0;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData;
import com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceScanResult;
import com.tplink.base.lib.b;
import com.tplink.base.module.w;
import com.tplink.base.util.WifiUtil;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.ui.monitor.model.InterfereData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001HB\u001f\u0012\u0006\u0010D\u001a\u00020\u001e\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010E\u001a\u00020#¢\u0006\u0004\bF\u0010GJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u0010\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0011\u001a\u00020\nH\u0016J\f\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0016J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0012R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u00060*j\b\u0012\u0004\u0012\u00020\u0006`+8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u00108R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u00108R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010@¨\u0006I"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl;", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/a;", "Lcom/tplink/base/entity/wireless/wirelessdata/interference/InterferenceData;", "interferenceData", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "v", "", "t", "data", "u", "Lkotlin/d1;", "A", "Landroid/content/Context;", "context", "", "z", "y", "n", "Landroidx/lifecycle/f0;", "d", "", "f", "info", "e", "o", "b", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl$a;", "x", "w", "Ljava/lang/ref/WeakReference;", "Lcom/tplink/base/module/w;", "Ljava/lang/ref/WeakReference;", "mWirelessModule", "g", "mContext", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "h", "mWifiRepo", "", "i", "F", "averageSignalRssi", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "signalRssiArray", "Lkotlinx/coroutines/Job;", "k", "Lkotlinx/coroutines/Job;", "dataJob", "l", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "mData", "", "m", "Ljava/lang/String;", "interferenceContent", "interferenceContentSub1", "interferenceContentSub2", "p", "I", "interfereLevel", "q", "Landroidx/lifecycle/f0;", "interfereTestViewData", "r", "interfereHistoryViewData", "module", "wifiRepository", "<init>", "(Lcom/tplink/base/module/w;Landroid/content/Context;Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;)V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class InterferenceTestControl extends a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final WeakReference<w> f54922f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final WeakReference<Context> f54923g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final WeakReference<WifiRepository> f54924h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public float f54925i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList<Integer> f54926j = new ArrayList<>();
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Job f54927k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private InterfereData f54928l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private String f54929m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private String f54930n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private String f54931o;

    /* renamed from: p  reason: collision with root package name */
    private int f54932p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final f0<a> f54933q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final f0<a> f54934r;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\"\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/testControl/InterferenceTestControl$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "a", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;", "e", "(Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;)V", "interfereData", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "interferenceContent", "c", "g", "interferenceContentSub1", "d", "h", "interferenceContentSub2", "<init>", "(Lcom/tplink/lib/networktoolsbox/ui/monitor/model/InterfereData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private InterfereData f54935a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private String f54936b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private String f54937c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private String f54938d;

        public a() {
            this((InterfereData) null, (String) null, (String) null, (String) null, 15, (u) null);
        }

        public a(@Nullable InterfereData interfereData, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            kotlin.jvm.internal.f0.p(str, "interferenceContent");
            kotlin.jvm.internal.f0.p(str2, "interferenceContentSub1");
            kotlin.jvm.internal.f0.p(str3, "interferenceContentSub2");
            this.f54935a = interfereData;
            this.f54936b = str;
            this.f54937c = str2;
            this.f54938d = str3;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(InterfereData interfereData, String str, String str2, String str3, int i10, u uVar) {
            this((i10 & 1) != 0 ? null : interfereData, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3);
        }

        @Nullable
        public final InterfereData a() {
            return this.f54935a;
        }

        @NotNull
        public final String b() {
            return this.f54936b;
        }

        @NotNull
        public final String c() {
            return this.f54937c;
        }

        @NotNull
        public final String d() {
            return this.f54938d;
        }

        public final void e(@Nullable InterfereData interfereData) {
            this.f54935a = interfereData;
        }

        public final void f(@NotNull String str) {
            kotlin.jvm.internal.f0.p(str, "<set-?>");
            this.f54936b = str;
        }

        public final void g(@NotNull String str) {
            kotlin.jvm.internal.f0.p(str, "<set-?>");
            this.f54937c = str;
        }

        public final void h(@NotNull String str) {
            kotlin.jvm.internal.f0.p(str, "<set-?>");
            this.f54938d = str;
        }
    }

    public InterferenceTestControl(@NotNull w wVar, @NotNull Context context, @NotNull WifiRepository wifiRepository) {
        kotlin.jvm.internal.f0.p(wVar, "module");
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(wifiRepository, "wifiRepository");
        this.f54922f = new WeakReference<>(wVar);
        this.f54923g = new WeakReference<>(context);
        this.f54924h = new WeakReference<>(wifiRepository);
        l(TestControlEnum.INTERFERENCE_TEST);
        this.f54929m = "";
        this.f54930n = "";
        this.f54931o = "";
        this.f54932p = -1;
        this.f54933q = new f0<>();
        this.f54934r = new f0<>();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0108, code lost:
        r6 = r6.getWifiData();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void A(com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData r8) {
        /*
            r7 = this;
            int r0 = r7.u(r8)
            r7.f54932p = r0
            r1 = 1
            if (r0 == 0) goto L_0x0036
            if (r0 == r1) goto L_0x001f
            java.lang.ref.WeakReference<android.content.Context> r0 = r7.f54923g
            java.lang.Object r0 = r0.get()
            kotlin.jvm.internal.f0.m(r0)
            android.content.Context r0 = (android.content.Context) r0
            int r2 = com.tplink.lib.networktoolsbox.c.r.tools_interfer_bad
            java.lang.String r0 = r0.getString(r2)
            java.lang.String r2 = "mContext.get()!!.getStri…tring.tools_interfer_bad)"
            goto L_0x0032
        L_0x001f:
            java.lang.ref.WeakReference<android.content.Context> r0 = r7.f54923g
            java.lang.Object r0 = r0.get()
            kotlin.jvm.internal.f0.m(r0)
            android.content.Context r0 = (android.content.Context) r0
            int r2 = com.tplink.lib.networktoolsbox.c.r.tools_interfer_normal
            java.lang.String r0 = r0.getString(r2)
            java.lang.String r2 = "{\n                    mC…normal)\n                }"
        L_0x0032:
            kotlin.jvm.internal.f0.o(r0, r2)
            goto L_0x0072
        L_0x0036:
            java.lang.Integer r0 = r8.getIdenticalFrequencyCount()
            if (r0 != 0) goto L_0x003d
            goto L_0x005e
        L_0x003d:
            int r0 = r0.intValue()
            if (r0 != 0) goto L_0x005e
            java.lang.Integer r0 = r8.getAdjacentFrequencyCount()
            if (r0 != 0) goto L_0x004a
            goto L_0x005e
        L_0x004a:
            int r0 = r0.intValue()
            if (r0 != 0) goto L_0x005e
            java.lang.ref.WeakReference<android.content.Context> r0 = r7.f54923g
            java.lang.Object r0 = r0.get()
            kotlin.jvm.internal.f0.m(r0)
            android.content.Context r0 = (android.content.Context) r0
            int r2 = com.tplink.lib.networktoolsbox.c.r.tools_interfer_no
            goto L_0x006b
        L_0x005e:
            java.lang.ref.WeakReference<android.content.Context> r0 = r7.f54923g
            java.lang.Object r0 = r0.get()
            kotlin.jvm.internal.f0.m(r0)
            android.content.Context r0 = (android.content.Context) r0
            int r2 = com.tplink.lib.networktoolsbox.c.r.tools_interfer_light
        L_0x006b:
            java.lang.String r0 = r0.getString(r2)
            java.lang.String r2 = "{\n                    if…      }\n                }"
            goto L_0x0032
        L_0x0072:
            r7.f54929m = r0
            int r0 = r7.f54932p
            java.lang.String r2 = "format(format, *args)"
            r3 = 0
            r4 = 2
            if (r0 != 0) goto L_0x00ad
            java.lang.Integer r0 = r8.getIdenticalFrequencyCount()
            if (r0 != 0) goto L_0x0083
            goto L_0x00ad
        L_0x0083:
            int r0 = r0.intValue()
            if (r0 != 0) goto L_0x00ad
            java.lang.Integer r0 = r8.getAdjacentFrequencyCount()
            if (r0 != 0) goto L_0x0090
            goto L_0x00ad
        L_0x0090:
            int r0 = r0.intValue()
            if (r0 != 0) goto L_0x00ad
            java.lang.ref.WeakReference<android.content.Context> r0 = r7.f54923g
            java.lang.Object r0 = r0.get()
            kotlin.jvm.internal.f0.m(r0)
            android.content.Context r0 = (android.content.Context) r0
            int r5 = com.tplink.lib.networktoolsbox.c.r.tools_wifi_interference_no_interfer_sub_content
            java.lang.String r0 = r0.getString(r5)
            java.lang.String r5 = "{\n                mConte…ub_content)\n            }"
            kotlin.jvm.internal.f0.o(r0, r5)
            goto L_0x00de
        L_0x00ad:
            kotlin.jvm.internal.s0 r0 = kotlin.jvm.internal.s0.f92571a
            java.lang.ref.WeakReference<android.content.Context> r0 = r7.f54923g
            java.lang.Object r0 = r0.get()
            kotlin.jvm.internal.f0.m(r0)
            android.content.Context r0 = (android.content.Context) r0
            int r5 = com.tplink.lib.networktoolsbox.c.r.tools_wifi_interference_sub_content1
            java.lang.String r0 = r0.getString(r5)
            java.lang.String r5 = "mContext.get()!!.getStri…nterference_sub_content1)"
            kotlin.jvm.internal.f0.o(r0, r5)
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.Integer r6 = r8.getIdenticalFrequencyCount()
            r5[r3] = r6
            java.lang.Integer r6 = r8.getAdjacentFrequencyCount()
            r5[r1] = r6
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r4)
            java.lang.String r0 = java.lang.String.format(r0, r5)
            kotlin.jvm.internal.f0.o(r0, r2)
        L_0x00de:
            r7.f54930n = r0
            int r8 = r7.t(r8)
            kotlin.jvm.internal.s0 r0 = kotlin.jvm.internal.s0.f92571a
            java.lang.ref.WeakReference<android.content.Context> r0 = r7.f54923g
            java.lang.Object r0 = r0.get()
            kotlin.jvm.internal.f0.m(r0)
            android.content.Context r0 = (android.content.Context) r0
            int r5 = com.tplink.lib.networktoolsbox.c.r.tools_wifi_interference_sub_content2
            java.lang.String r0 = r0.getString(r5)
            java.lang.String r5 = "mContext.get()!!.getStri…nterference_sub_content2)"
            kotlin.jvm.internal.f0.o(r0, r5)
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.ref.WeakReference<com.tplink.lib.networktoolsbox.common.repository.WifiRepository> r6 = r7.f54924h
            java.lang.Object r6 = r6.get()
            com.tplink.lib.networktoolsbox.common.repository.WifiRepository r6 = (com.tplink.lib.networktoolsbox.common.repository.WifiRepository) r6
            if (r6 == 0) goto L_0x0113
            com.tplink.base.entity.wireless.wirelessdata.WiFiData r6 = r6.getWifiData()
            if (r6 == 0) goto L_0x0113
            java.lang.String r6 = r6.getFrequency()
            goto L_0x0114
        L_0x0113:
            r6 = 0
        L_0x0114:
            r5[r3] = r6
            r3 = -1
            if (r8 != r3) goto L_0x011c
            java.lang.String r8 = ""
            goto L_0x0120
        L_0x011c:
            java.lang.String r8 = java.lang.String.valueOf(r8)
        L_0x0120:
            r5[r1] = r8
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r5, r4)
            java.lang.String r8 = java.lang.String.format(r0, r8)
            kotlin.jvm.internal.f0.o(r8, r2)
            r7.f54931o = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl.A(com.tplink.base.entity.wireless.wirelessdata.interference.InterferenceData):void");
    }

    private final int t(InterferenceData interferenceData) {
        int i10 = 10000;
        int i11 = -1;
        for (Map.Entry entry : interferenceData.getChannelDirtyLevel().entrySet()) {
            Object value = entry.getValue();
            kotlin.jvm.internal.f0.o(value, "it.value");
            if (((Number) value).intValue() < i10) {
                Object key = entry.getKey();
                kotlin.jvm.internal.f0.o(key, "it.key");
                Boolean d10 = WifiUtil.d(((Number) key).intValue());
                kotlin.jvm.internal.f0.o(d10, "channelSelect(it.key)");
                if (d10.booleanValue()) {
                    Object value2 = entry.getValue();
                    kotlin.jvm.internal.f0.o(value2, "it.value");
                    i10 = ((Number) value2).intValue();
                    Object key2 = entry.getKey();
                    kotlin.jvm.internal.f0.o(key2, "it.key");
                    i11 = ((Number) key2).intValue();
                }
            }
        }
        return i11;
    }

    private final int u(InterferenceData interferenceData) {
        Collection identicalFrequencies = interferenceData.getIdenticalFrequencies();
        boolean z10 = true;
        if (identicalFrequencies == null || identicalFrequencies.isEmpty()) {
            return 0;
        }
        Collection adjacentFrequencies = interferenceData.getAdjacentFrequencies();
        if (adjacentFrequencies != null && !adjacentFrequencies.isEmpty()) {
            z10 = false;
        }
        if (z10) {
            return 0;
        }
        Integer identicalFrequencyCount = interferenceData.getIdenticalFrequencyCount();
        kotlin.jvm.internal.f0.o(identicalFrequencyCount, "data.identicalFrequencyCount");
        if (identicalFrequencyCount.intValue() < 5) {
            List<InterferenceScanResult> identicalFrequencies2 = interferenceData.getIdenticalFrequencies();
            kotlin.jvm.internal.f0.o(identicalFrequencies2, "data.identicalFrequencies");
            int i10 = 0;
            for (InterferenceScanResult rssi : identicalFrequencies2) {
                Integer rssi2 = rssi.getRssi();
                kotlin.jvm.internal.f0.o(rssi2, "it.rssi");
                if (rssi2.intValue() > -50) {
                    i10++;
                }
            }
            if (i10 < 2) {
                return 0;
            }
        }
        return 2;
    }

    private final InterfereData v(InterferenceData interferenceData) {
        if (interferenceData != null) {
            Integer identicalFrequencyCount = interferenceData.getIdenticalFrequencyCount();
            Integer adjacentFrequencyCount = interferenceData.getAdjacentFrequencyCount();
            WifiRepository wifiRepository = this.f54924h.get();
            kotlin.jvm.internal.f0.m(wifiRepository);
            WiFiData wifiData = wifiRepository.getWifiData();
            return new InterfereData(-1, identicalFrequencyCount, adjacentFrequencyCount, wifiData != null ? wifiData.getFrequency() : null, Integer.valueOf(t(interferenceData)), interferenceData, interferenceData.getIdenticalFrequencies().isEmpty() && interferenceData.getAdjacentFrequencies().isEmpty(), !i(), false);
        }
        return new InterfereData(0, (Integer) null, (Integer) null, (String) null, (Integer) null, (InterferenceData) null, false, false, false, FrameMetricsAggregator.f8108u, (u) null);
    }

    private final boolean y(Context context) {
        if (context == null) {
            return false;
        }
        Object systemService = context.getSystemService("location");
        kotlin.jvm.internal.f0.n(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    private final boolean z(Context context) {
        return y(context) && (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0);
    }

    @NotNull
    public Object b() {
        InterfereData interfereData = this.f54928l;
        return interfereData == null ? new InterfereData(0, (Integer) null, (Integer) null, (String) null, (Integer) null, (InterferenceData) null, false, false, false, FrameMetricsAggregator.f8108u, (u) null) : interfereData;
    }

    @NotNull
    public f0<?> d() {
        w wVar = this.f54922f.get();
        kotlin.jvm.internal.f0.m(wVar);
        b<InterferenceData> v10 = wVar.v();
        kotlin.jvm.internal.f0.o(v10, "mWirelessModule.get()!!.interferenceTestLiveData");
        return v10;
    }

    public void e(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "info");
        InterfereData interfereData = (InterfereData) obj;
        if (interfereData.getSource() == null) {
            this.f54934r.n(new a((InterfereData) null, (String) null, (String) null, (String) null, 15, (u) null));
            return;
        }
        A(interfereData.getSource());
        this.f54934r.n(new a(interfereData, this.f54929m, this.f54930n, this.f54931o));
    }

    public void f(@NotNull Object obj) {
        kotlin.jvm.internal.f0.p(obj, "data");
        InterferenceData interferenceData = (InterferenceData) obj;
        this.f54928l = v(interferenceData);
        A(interferenceData);
        f0<a> f0Var = this.f54933q;
        InterfereData interfereData = this.f54928l;
        kotlin.jvm.internal.f0.m(interfereData);
        f0Var.n(new a(interfereData, this.f54929m, this.f54930n, this.f54931o));
        m(false);
        k();
    }

    public void n() {
        if (this.f54923g.get() != null) {
            Context context = this.f54923g.get();
            kotlin.jvm.internal.f0.m(context);
            if (z(context)) {
                this.f54926j.clear();
                this.f54925i = 0.0f;
                this.f54927k = CoroutineLaunchExtensionKt.k(this, 200, 3, (CoroutineContext) null, (CoroutineStart) null, new InterferenceTestControl$start$1(this, (c<? super InterferenceTestControl$start$1>) null), new InterferenceTestControl$start$2(this), 12, (Object) null);
                return;
            }
        }
        k();
    }

    public void o() {
        if (i()) {
            Job job = this.f54927k;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            w wVar = this.f54922f.get();
            if (wVar != null) {
                wVar.Y();
            }
            m(false);
        }
    }

    @NotNull
    public final f0<a> w() {
        return this.f54934r;
    }

    @NotNull
    public final f0<a> x() {
        return this.f54933q;
    }
}
