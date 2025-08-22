package com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel;

import android.app.Application;
import android.graphics.Color;
import androidx.collection.a;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.WifiInterferRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestInfo;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ChannelInterferResult;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.InterferResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.random.Random;
import org.apache.commons.net.ftp.l;
import org.apache.commons.net.telnet.f;
import org.jetbrains.annotations.NotNull;
import org.xbill.DNS.WKSRecord;
import yb.g;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010F\u001a\u00020(\u0012\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\u0014\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0006\u0010\u0011\u001a\u00020\u0002J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J6\u0010\u001f\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020\u001c \u001e*\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001`\u001d0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0\u0018J\u001c\u0010 \u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00150\u001bj\b\u0012\u0004\u0012\u00020\u0015`\u001d0\u0018J\u0018\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020!0\u0018J\u0018\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020#0\u0018R\u0014\u0010&\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R'\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u001bj\b\u0012\u0004\u0012\u00020\u0002`\u001d8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R'\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u001bj\b\u0012\u0004\u0012\u00020\u0002`\u001d8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R'\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u001bj\b\u0012\u0004\u0012\u00020\u0002`\u001d8\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.R\u0014\u00104\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105R\"\u00106\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010>\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010,RD\u0010?\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020\u001c \u001e*\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001`\u001d0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d0\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010=R$\u0010@\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u001bj\b\u0012\u0004\u0012\u00020\u0015`\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010,R*\u0010A\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00150\u001bj\b\u0012\u0004\u0012\u00020\u0015`\u001d0\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010=R \u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR&\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020!0\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010=R&\u0010E\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020#0\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010=¨\u0006K"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferHistoryViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "", "level", "Lkotlin/d1;", "renderColor", "result", "", "getApTestResultTitle", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestResult;", "apTestResult", "getApTestResultContent", "getChannels", "band", "calMaxChannel", "calMinChannel", "channelLabelCount", "getApDirtyLevelColumns", "getApTestHistoryToView", "getAllHistory", "clearHistory", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/InterferResult;", "item", "deleteOneHistory", "Landroidx/lifecycle/f0;", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestInfo;", "getApTestInfo", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ChannelInterferResult;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "getApTestAllData", "getHistoryList", "Landroidx/collection/a;", "getApDirtyLevelList", "Lkotlin/Pair;", "getGradientColor", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiInterferRepository;", "wifiInterferRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiInterferRepository;", "Landroid/app/Application;", "context", "Landroid/app/Application;", "minChannels", "Ljava/util/ArrayList;", "getMinChannels", "()Ljava/util/ArrayList;", "maxChannels", "getMaxChannels", "labelCount", "getLabelCount", "", "colors", "[I", "currentBand", "I", "getCurrentBand", "()I", "setCurrentBand", "(I)V", "apTestInfo", "Landroidx/lifecycle/f0;", "originalApTestAllData", "apTestAllData", "originalHistoryList", "historyList", "originalApDirtyLevelList", "Landroidx/collection/a;", "apDirtyLevelList", "gradientColor", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class WifiInterferHistoryViewModel extends BaseViewModel {
    @NotNull
    private final f0<a<Integer, Integer>> apDirtyLevelList;
    @NotNull
    private final f0<ArrayList<ChannelInterferResult>> apTestAllData;
    @NotNull
    private final f0<ApTestInfo> apTestInfo;
    @NotNull
    private final int[] colors;
    /* access modifiers changed from: private */
    @NotNull
    public final Application context;
    private int currentBand;
    @NotNull
    private final f0<Pair<Integer, Integer>> gradientColor;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<ArrayList<InterferResult>> historyList;
    @NotNull
    private final ArrayList<Integer> labelCount;
    @NotNull
    private final ArrayList<Integer> maxChannels;
    @NotNull
    private final ArrayList<Integer> minChannels;
    @NotNull
    private final a<Integer, Integer> originalApDirtyLevelList;
    @NotNull
    private final ArrayList<ChannelInterferResult> originalApTestAllData;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<InterferResult> originalHistoryList;
    /* access modifiers changed from: private */
    @NotNull
    public final WifiInterferRepository wifiInterferRepository = ((WifiInterferRepository) getKoin().y().t(n0.d(WifiInterferRepository.class), (up.a) null, (gm.a<tp.a>) null));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WifiInterferHistoryViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        Application application2 = application;
        kotlin.jvm.internal.f0.p(application2, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.context = application2;
        this.minChannels = new ArrayList<>();
        this.maxChannels = new ArrayList<>();
        this.labelCount = new ArrayList<>();
        this.colors = new int[]{Color.rgb(255, 62, 128), Color.rgb(84, 97, 240), Color.rgb(WKSRecord.Service.STATSRV, 174, 68), Color.rgb(255, 115, 184), Color.rgb(61, 121, 242), Color.rgb(77, 214, 64), Color.rgb(f.f95303t, 27, 167), Color.rgb(25, 148, 255), Color.rgb(148, l.f94880h, 0), Color.rgb(f.f95296m, 77, f.f95296m), Color.rgb(0, 182, 242), Color.rgb(240, 180, 0), Color.rgb(192, 0, 230), Color.rgb(27, 179, 173), Color.rgb(255, tj.a.L, 0), Color.rgb(202, 120, 255), Color.rgb(0, 204, 204), Color.rgb(217, WKSRecord.Service.BL_IDM, 76), Color.rgb(166, 103, 230), Color.rgb(0, 153, 97), Color.rgb(255, 128, 0), Color.rgb(168, 140, 255), Color.rgb(38, 191, 89), Color.rgb(245, 98, 0), Color.rgb(WKSRecord.Service.STATSRV, 83, 204), Color.rgb(20, 204, 143), Color.rgb(235, 51, 14), Color.rgb(115, 115, 255), Color.rgb(63, 179, 40), Color.rgb(255, 101, 101)};
        this.apTestInfo = new f0<>();
        ArrayList<ChannelInterferResult> arrayList = new ArrayList<>();
        this.originalApTestAllData = arrayList;
        this.apTestAllData = new f0<>(arrayList);
        this.originalHistoryList = new ArrayList<>();
        this.historyList = new f0<>();
        this.originalApDirtyLevelList = new a<>();
        this.apDirtyLevelList = new f0<>();
        this.gradientColor = new f0<>();
        getChannels();
    }

    private final int calMaxChannel(int i10) {
        if (i10 == 0) {
            return 13;
        }
        if (i10 != 1) {
            return i10 != 2 ? 13 : 165;
        }
        return 64;
    }

    private final int calMinChannel(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 != 1) {
            return i10 != 2 ? 0 : 145;
        }
        return 32;
    }

    private final int channelLabelCount(int i10) {
        if (i10 == 0) {
            return 14;
        }
        if (i10 != 1) {
            return i10 != 2 ? 14 : 6;
        }
        return 9;
    }

    private final String getApTestResultContent(ApTestResult apTestResult) {
        if (apTestResult == null) {
            return "";
        }
        int currentChannelLevel = apTestResult.getCurrentChannelLevel();
        return getString(currentChannelLevel != 0 ? (currentChannelLevel == 1 || currentChannelLevel != 2) ? c.r.tools_ap_test_content_medium : c.r.tools_ap_test_content_high : c.r.tools_ap_test_content_low);
    }

    static /* synthetic */ String getApTestResultContent$default(WifiInterferHistoryViewModel wifiInterferHistoryViewModel, ApTestResult apTestResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            apTestResult = null;
        }
        return wifiInterferHistoryViewModel.getApTestResultContent(apTestResult);
    }

    private final String getApTestResultTitle(int i10) {
        return getString(i10 != 0 ? (i10 == 1 || i10 != 2) ? c.r.tools_ap_test_normal : c.r.tools_ap_test_bad : c.r.tools_ap_test_good);
    }

    private final void getChannels() {
        this.minChannels.add(Integer.valueOf(calMinChannel(0)));
        this.minChannels.add(Integer.valueOf(calMinChannel(1)));
        this.minChannels.add(Integer.valueOf(calMinChannel(2)));
        this.maxChannels.add(Integer.valueOf(calMaxChannel(0)));
        this.maxChannels.add(Integer.valueOf(calMaxChannel(1)));
        this.maxChannels.add(Integer.valueOf(calMaxChannel(2)));
        this.labelCount.add(Integer.valueOf(channelLabelCount(0)));
        this.labelCount.add(Integer.valueOf(channelLabelCount(1)));
        this.labelCount.add(Integer.valueOf(channelLabelCount(2)));
    }

    private final void renderColor(int i10) {
        f0<Pair<Integer, Integer>> f0Var;
        Pair pair;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    if (g.f53357a.f()) {
                        f0Var = this.gradientColor;
                        int i11 = c.f.tools_ap_interfer_bad_gradient_high_contrast;
                        pair = new Pair(Integer.valueOf(getColor(i11)), Integer.valueOf(getColor(i11)));
                    } else {
                        f0Var = this.gradientColor;
                        pair = new Pair(Integer.valueOf(getColor(c.f.tools_ap_interfer_bad_gradient_start)), Integer.valueOf(getColor(c.f.tools_ap_interfer_bad_gradient_end)));
                    }
                } else {
                    return;
                }
            } else if (g.f53357a.f()) {
                f0Var = this.gradientColor;
                int i12 = c.f.tools_ap_interfer_normal_gradient_high_contrast;
                pair = new Pair(Integer.valueOf(getColor(i12)), Integer.valueOf(getColor(i12)));
            } else {
                f0Var = this.gradientColor;
                pair = new Pair(Integer.valueOf(getColor(c.f.tools_ap_interfer_normal_gradient_start)), Integer.valueOf(getColor(c.f.tools_ap_interfer_normal_gradient_end)));
            }
        } else if (g.f53357a.f()) {
            f0Var = this.gradientColor;
            int i13 = c.f.tools_ap_interfer_good_gradient_high_contrast;
            pair = new Pair(Integer.valueOf(getColor(i13)), Integer.valueOf(getColor(i13)));
        } else {
            f0Var = this.gradientColor;
            pair = new Pair(Integer.valueOf(getColor(c.f.tools_ap_interfer_good_gradient_start)), Integer.valueOf(getColor(c.f.tools_ap_interfer_good_gradient_end)));
        }
        f0Var.n(pair);
    }

    public final void clearHistory() {
        CoroutineLaunchExtensionKt.l(v0.a(this), new WifiInterferHistoryViewModel$clearHistory$1(this, (kotlin.coroutines.c<? super WifiInterferHistoryViewModel$clearHistory$1>) null), WifiInterferHistoryViewModel$clearHistory$2.INSTANCE);
    }

    public final void deleteOneHistory(@NotNull InterferResult interferResult) {
        kotlin.jvm.internal.f0.p(interferResult, "item");
        CoroutineLaunchExtensionKt.l(v0.a(this), new WifiInterferHistoryViewModel$deleteOneHistory$1(this, interferResult, (kotlin.coroutines.c<? super WifiInterferHistoryViewModel$deleteOneHistory$1>) null), WifiInterferHistoryViewModel$deleteOneHistory$2.INSTANCE);
    }

    public final void getAllHistory() {
        CoroutineLaunchExtensionKt.l(v0.a(this), new WifiInterferHistoryViewModel$getAllHistory$1(this, (kotlin.coroutines.c<? super WifiInterferHistoryViewModel$getAllHistory$1>) null), WifiInterferHistoryViewModel$getAllHistory$2.INSTANCE);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0039, code lost:
        if (r5 < 14) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        if (r4 < 166) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0065, code lost:
        if (r4 < 65) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0077, code lost:
        if (r5 < 14) goto L_0x007b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getApDirtyLevelColumns() {
        /*
            r9 = this;
            int r0 = r9.currentBand
            androidx.collection.a<java.lang.Integer, java.lang.Integer> r1 = r9.originalApDirtyLevelList
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0011:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0089
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            r4 = 14
            java.lang.String r5 = "it.key"
            r6 = 1
            r7 = 0
            if (r0 == 0) goto L_0x0068
            if (r0 == r6) goto L_0x0052
            r8 = 2
            if (r0 == r8) goto L_0x003c
            java.lang.Object r8 = r3.getKey()
            kotlin.jvm.internal.f0.o(r8, r5)
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            if (r5 < 0) goto L_0x007a
            if (r5 >= r4) goto L_0x007a
            goto L_0x007b
        L_0x003c:
            java.lang.Object r4 = r3.getKey()
            kotlin.jvm.internal.f0.o(r4, r5)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r5 = 145(0x91, float:2.03E-43)
            if (r5 > r4) goto L_0x007a
            r5 = 166(0xa6, float:2.33E-43)
            if (r4 >= r5) goto L_0x007a
            goto L_0x007b
        L_0x0052:
            java.lang.Object r4 = r3.getKey()
            kotlin.jvm.internal.f0.o(r4, r5)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r5 = 32
            if (r5 > r4) goto L_0x007a
            r5 = 65
            if (r4 >= r5) goto L_0x007a
            goto L_0x007b
        L_0x0068:
            java.lang.Object r8 = r3.getKey()
            kotlin.jvm.internal.f0.o(r8, r5)
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            if (r5 < 0) goto L_0x007a
            if (r5 >= r4) goto L_0x007a
            goto L_0x007b
        L_0x007a:
            r6 = r7
        L_0x007b:
            if (r6 == 0) goto L_0x0011
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            r2.put(r4, r3)
            goto L_0x0011
        L_0x0089:
            int r0 = r2.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferHistoryViewModel.getApDirtyLevelColumns():int");
    }

    @NotNull
    public final f0<a<Integer, Integer>> getApDirtyLevelList() {
        return this.apDirtyLevelList;
    }

    @NotNull
    public final f0<ArrayList<ChannelInterferResult>> getApTestAllData() {
        return this.apTestAllData;
    }

    public final void getApTestHistoryToView(@NotNull ApTestResult apTestResult) {
        String str;
        kotlin.jvm.internal.f0.p(apTestResult, "apTestResult");
        String apTestResultTitle = getApTestResultTitle(apTestResult.getLevel());
        String apTestResultContent = getApTestResultContent(apTestResult);
        String ssid = apTestResult.getSsid();
        String bssid = apTestResult.getBssid();
        String testTime = apTestResult.getTestTime();
        s0 s0Var = s0.f92571a;
        String format = String.format(getString(c.r.tools_ap_signal), Arrays.copyOf(new Object[]{String.valueOf(apTestResult.getAverageSignalRssi())}, 1));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        String str2 = "-";
        if (apTestResult.getIdenticalTrigger()) {
            str = String.format(getString(c.r.tools_ap_iden_channel_interfer), Arrays.copyOf(new Object[]{Integer.valueOf(apTestResult.getIdenticalFrequenciesNum())}, 1));
            kotlin.jvm.internal.f0.o(str, "format(format, *args)");
        } else {
            str = str2;
        }
        if (apTestResult.getAdjacentTrigger()) {
            String format2 = String.format(getString(c.r.tools_ap_adj_channel_interfer), Arrays.copyOf(new Object[]{Integer.valueOf(apTestResult.getAdjacentFrequenciesNum())}, 1));
            kotlin.jvm.internal.f0.o(format2, "format(format, *args)");
            str2 = format2;
        }
        this.apTestInfo.n(new ApTestInfo(apTestResultTitle, apTestResultContent, ssid, bssid, testTime, format, str, str2));
        this.originalApTestAllData.clear();
        Iterator<ChannelInterferResult> it2 = apTestResult.getChartData().iterator();
        while (it2.hasNext()) {
            ChannelInterferResult next = it2.next();
            ArrayList<ChannelInterferResult> arrayList = this.originalApTestAllData;
            kotlin.jvm.internal.f0.o(next, "item");
            arrayList.add(ChannelInterferResult.copy$default(next, 0, (String) null, 0, 0, 0, this.colors[u.g1(new kotlin.ranges.l(0, 29), Random.Default)], false, 95, (Object) null));
        }
        this.apTestAllData.n(this.originalApTestAllData);
        this.originalApDirtyLevelList.clear();
        this.originalApDirtyLevelList.putAll(apTestResult.getChannelDirtyLevel());
        this.apDirtyLevelList.n(this.originalApDirtyLevelList);
        this.currentBand = apTestResult.getCurrentBand();
        renderColor(apTestResult.getLevel());
    }

    @NotNull
    public final f0<ApTestInfo> getApTestInfo() {
        return this.apTestInfo;
    }

    public final int getCurrentBand() {
        return this.currentBand;
    }

    @NotNull
    public final f0<Pair<Integer, Integer>> getGradientColor() {
        return this.gradientColor;
    }

    @NotNull
    public final f0<ArrayList<InterferResult>> getHistoryList() {
        return this.historyList;
    }

    @NotNull
    public final ArrayList<Integer> getLabelCount() {
        return this.labelCount;
    }

    @NotNull
    public final ArrayList<Integer> getMaxChannels() {
        return this.maxChannels;
    }

    @NotNull
    public final ArrayList<Integer> getMinChannels() {
        return this.minChannels;
    }

    public final void setCurrentBand(int i10) {
        this.currentBand = i10;
    }
}
