package com.tplink.lib.networktoolsbox.ui.port_checker.viewModel;

import android.app.Application;
import android.util.ArrayMap;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.google.gson.Gson;
import com.tplink.base.entity.operator.PortScanResult;
import com.tplink.base.entity.operator.PortScanSetting;
import com.tplink.base.module.d;
import com.tplink.base.util.operator.PortScanUtil;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.WifiRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAOpenPortCheckResult;
import com.tplink.lib.networktoolsbox.ui.port_checker.PortsDescUtils;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortCheckRecord;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortInfoItem;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortItemViewType;
import ec.a;
import gm.l;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 h2\u00020\u0001:\u0001hB\u0017\u0012\u0006\u0010c\u001a\u00020+\u0012\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\nJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\nJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\nJ\u001c\u0010\u0013\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00120\nJ\u0014\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\nJ\u0014\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00040\u00040\nJ\u0014\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00040\u00040\nJ\u0014\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00040\u00040\nJ\u000e\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u000bJ\u0010\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u0006J\u0010\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u001f\u001a\u00020\u0006J\u0006\u0010 \u001a\u00020\u0006J\u000e\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!J\u0006\u0010$\u001a\u00020\u0004R\u0014\u0010&\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0016\u00106\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010<\u001a\u0002088BX\u0002¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b:\u0010;R*\u0010=\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00120\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010?\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010>R\"\u0010@\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00040\u00040\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\"\u0010A\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00040\u00040\n8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010>R\"\u0010B\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00040\u00040\n8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010>R\"\u0010C\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010I\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR\"\u0010L\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bL\u0010D\u001a\u0004\bM\u0010F\"\u0004\bN\u0010HR\"\u0010O\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bO\u0010D\u001a\u0004\bP\u0010F\"\u0004\bQ\u0010HR\"\u0010R\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010_\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006i"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "", "getScanRange", "", "isSucceed", "Lkotlin/d1;", "reportCheckResult", "url", "isUrlValid", "Landroidx/lifecycle/f0;", "Lcom/tplink/base/entity/operator/PortScanResult;", "getPortOpenResultLiveData", "getPortScanFinishLiveData", "getScanResultLiveData", "getConnectChangeLiveData", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortInfoItem;", "Lkotlin/collections/ArrayList;", "getOpenPortInfoList", "", "kotlin.jvm.PlatformType", "getScanProgress", "getIsScanning", "getShowScanContent", "getShowWarning", "it", "handlePortOpenResult", "onScanFinish", "startCheckPort", "host", "scanCurrentDevice", "stopScan", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortCheckRecord;", "record", "saveHistory", "checkHostValid", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "wifiRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/WifiRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "dataBaseStorageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Landroid/app/Application;", "context", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "Lcom/tplink/base/module/d;", "portScanModule$delegate", "Lkotlin/p;", "getPortScanModule", "()Lcom/tplink/base/module/d;", "portScanModule", "portCheckRecord", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortCheckRecord;", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortsDescUtils;", "portsDescUtils$delegate", "getPortsDescUtils", "()Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortsDescUtils;", "portsDescUtils", "openPortInfoList", "Landroidx/lifecycle/f0;", "scanProgress", "isScanning", "showScanContent", "showWarning", "targetHost", "Ljava/lang/String;", "getTargetHost", "()Ljava/lang/String;", "setTargetHost", "(Ljava/lang/String;)V", "btnText", "getBtnText", "setBtnText", "scanningHostName", "getScanningHostName", "setScanningHostName", "scanningDetailInfo", "getScanningDetailInfo", "setScanningDetailInfo", "noOpenPorts", "Z", "getNoOpenPorts", "()Z", "setNoOpenPorts", "(Z)V", "", "startTime", "J", "getStartTime", "()J", "setStartTime", "(J)V", "tempOpenPortInfoList", "Ljava/util/ArrayList;", "maxPortNum", "I", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    public static final int END_PORT = 65535;
    public static final int START_PORT = 0;
    @NotNull
    private String btnText;
    @NotNull
    private final Application context;
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository dataBaseStorageRepo = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final f0<Boolean> isScanning;
    private int maxPortNum;
    private boolean noOpenPorts;
    @NotNull
    private final f0<ArrayList<PortInfoItem>> openPortInfoList;
    @NotNull
    private PortCheckRecord portCheckRecord;
    @NotNull
    private final p portScanModule$delegate;
    @NotNull
    private final p portsDescUtils$delegate;
    @NotNull
    private final f0<Integer> scanProgress;
    @NotNull
    private String scanningDetailInfo;
    @NotNull
    private String scanningHostName;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> showScanContent;
    @NotNull
    private final f0<Boolean> showWarning;
    private long startTime;
    @NotNull
    private String targetHost;
    @NotNull
    private final ArrayList<PortInfoItem> tempOpenPortInfoList;
    /* access modifiers changed from: private */
    @NotNull
    public final WifiRepository wifiRepo = ((WifiRepository) getKoin().y().t(n0.d(WifiRepository.class), (a) null, (gm.a<tp.a>) null));

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerViewModel$Companion;", "", "()V", "END_PORT", "", "START_PORT", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PortCheckerViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.context = application;
        this.portScanModule$delegate = r.a(new PortCheckerViewModel$portScanModule$2(application));
        this.portCheckRecord = new PortCheckRecord("", new ArrayList());
        this.portsDescUtils$delegate = r.a(new PortCheckerViewModel$portsDescUtils$2(application));
        this.openPortInfoList = new f0<>();
        this.scanProgress = new f0<>(0);
        Boolean bool = Boolean.FALSE;
        this.isScanning = new f0<>(bool);
        this.showScanContent = new f0<>(bool);
        this.showWarning = new f0<>(bool);
        this.targetHost = "";
        this.btnText = getString(c.r.tools_port_checker_scan_for_open_port);
        this.scanningHostName = "";
        this.scanningDetailInfo = "";
        this.tempOpenPortInfoList = new ArrayList<>();
    }

    private final d getPortScanModule() {
        return (d) this.portScanModule$delegate.getValue();
    }

    private final PortsDescUtils getPortsDescUtils() {
        return (PortsDescUtils) this.portsDescUtils$delegate.getValue();
    }

    private final String getScanRange() {
        s0 s0Var = s0.f92571a;
        String format = String.format("%d-%d", Arrays.copyOf(new Object[]{0, 65535}, 2));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        return format;
    }

    private final boolean isUrlValid(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Pattern compile = Pattern.compile("^(http(s)?://)?(www\\.)?[a-zA-Z0-9][-a-zA-Z0-9]{0,62}(\\.[a-zA-Z0-9][-a-zA-Z0-9]{0,62})+(:\\d+)*(/.*)*$");
        kotlin.jvm.internal.f0.o(compile, "compile(regex)");
        Matcher matcher = compile.matcher(str);
        kotlin.jvm.internal.f0.o(matcher, "pattern.matcher(url)");
        return matcher.find();
    }

    public static /* synthetic */ void onScanFinish$default(PortCheckerViewModel portCheckerViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        portCheckerViewModel.onScanFinish(z10);
    }

    private final void reportCheckResult(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis() - this.startTime;
        if (z10) {
            int size = this.portCheckRecord.getOpenPortList().size();
            String str = "";
            for (PortScanResult portNumber : this.portCheckRecord.getOpenPortList()) {
                str = str + portNumber.getPortNumber().intValue() + StringUtil.COMMA;
            }
            if (str.length() > 0) {
                str = str.substring(0, str.length() - 1);
                kotlin.jvm.internal.f0.o(str, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            sk.c.k().v(a.b.f66007m, "ActionScanSucceeded", new Gson().z(new GAOpenPortCheckResult(size, str, currentTimeMillis)));
            return;
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("time", Long.valueOf(currentTimeMillis));
        sk.c.k().v(a.b.f66007m, "ActionStop", new Gson().z(arrayMap));
    }

    public final boolean checkHostValid() {
        boolean isUrlValid = isUrlValid(this.targetHost);
        this.showWarning.q(Boolean.valueOf(!isUrlValid));
        return isUrlValid;
    }

    @NotNull
    public final String getBtnText() {
        return this.btnText;
    }

    @NotNull
    public final f0<Boolean> getConnectChangeLiveData() {
        f0<Boolean> f0Var = getPortScanModule().f45176l;
        kotlin.jvm.internal.f0.o(f0Var, "portScanModule.connectChangeResultMutableLiveData");
        return f0Var;
    }

    @NotNull
    public final Application getContext() {
        return this.context;
    }

    @NotNull
    public final f0<Boolean> getIsScanning() {
        return this.isScanning;
    }

    public final boolean getNoOpenPorts() {
        return this.noOpenPorts;
    }

    @NotNull
    public final f0<ArrayList<PortInfoItem>> getOpenPortInfoList() {
        return this.openPortInfoList;
    }

    @NotNull
    public final f0<PortScanResult> getPortOpenResultLiveData() {
        f0<PortScanResult> f0Var = getPortScanModule().f45177m;
        kotlin.jvm.internal.f0.o(f0Var, "portScanModule.portOpenResultMutableLiveData");
        return f0Var;
    }

    @NotNull
    public final f0<Boolean> getPortScanFinishLiveData() {
        f0<Boolean> f0Var = getPortScanModule().f45178n;
        kotlin.jvm.internal.f0.o(f0Var, "portScanModule.portScanFinishResultMutableLiveData");
        return f0Var;
    }

    @NotNull
    public final f0<Integer> getScanProgress() {
        return this.scanProgress;
    }

    @NotNull
    public final f0<String> getScanResultLiveData() {
        f0<String> f0Var = getPortScanModule().f45175k;
        kotlin.jvm.internal.f0.o(f0Var, "portScanModule.scanResultMutableLiveData");
        return f0Var;
    }

    @NotNull
    public final String getScanningDetailInfo() {
        return this.scanningDetailInfo;
    }

    @NotNull
    public final String getScanningHostName() {
        return this.scanningHostName;
    }

    @NotNull
    public final f0<Boolean> getShowScanContent() {
        return this.showScanContent;
    }

    @NotNull
    public final f0<Boolean> getShowWarning() {
        return this.showWarning;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String getTargetHost() {
        return this.targetHost;
    }

    public final void handlePortOpenResult(@NotNull PortScanResult portScanResult) {
        kotlin.jvm.internal.f0.p(portScanResult, "it");
        Boolean f10 = this.isScanning.f();
        kotlin.jvm.internal.f0.m(f10);
        if (f10.booleanValue()) {
            Integer portNumber = portScanResult.getPortNumber();
            kotlin.jvm.internal.f0.o(portNumber, "it.portNumber");
            if (portNumber.intValue() > this.maxPortNum) {
                Integer portNumber2 = portScanResult.getPortNumber();
                kotlin.jvm.internal.f0.o(portNumber2, "it.portNumber");
                int intValue = portNumber2.intValue();
                this.maxPortNum = intValue;
                PortInfoItem portInfoItem = new PortInfoItem(PortItemViewType.FOOTER, String.valueOf(intValue), "");
                if (this.tempOpenPortInfoList.size() != 0) {
                    ArrayList<PortInfoItem> arrayList = this.tempOpenPortInfoList;
                    arrayList.remove(arrayList.size() - 1);
                }
                this.tempOpenPortInfoList.add(portInfoItem);
            }
            Boolean open = portScanResult.getOpen();
            kotlin.jvm.internal.f0.o(open, "it.open");
            if (open.booleanValue()) {
                this.portCheckRecord.getOpenPortList().add(portScanResult);
                PortInfoItem b10 = getPortsDescUtils().b(portScanResult);
                ArrayList<PortInfoItem> arrayList2 = this.tempOpenPortInfoList;
                arrayList2.add(arrayList2.size() == 0 ? 0 : this.tempOpenPortInfoList.size() - 1, b10);
            }
            this.openPortInfoList.q(this.tempOpenPortInfoList);
            int intValue2 = (portScanResult.getPortNumber().intValue() * 100) / 65535;
            Integer f11 = this.scanProgress.f();
            kotlin.jvm.internal.f0.m(f11);
            if (f11.intValue() < intValue2) {
                Boolean f12 = this.isScanning.f();
                kotlin.jvm.internal.f0.m(f12);
                if (f12.booleanValue()) {
                    this.scanProgress.q(Integer.valueOf(intValue2));
                }
            }
        }
    }

    public final void onScanFinish(boolean z10) {
        String str;
        Boolean f10 = this.isScanning.f();
        kotlin.jvm.internal.f0.m(f10);
        if (f10.booleanValue()) {
            this.scanProgress.q(0);
            this.btnText = getString(c.r.tools_port_checker_scan_for_open_port);
            if (this.tempOpenPortInfoList.size() > 0) {
                ArrayList<PortInfoItem> arrayList = this.tempOpenPortInfoList;
                if (arrayList.get(arrayList.size() - 1).getType() == PortItemViewType.FOOTER) {
                    ArrayList<PortInfoItem> arrayList2 = this.tempOpenPortInfoList;
                    arrayList2.remove(arrayList2.size() - 1);
                }
            }
            this.openPortInfoList.q(this.tempOpenPortInfoList);
            int size = this.tempOpenPortInfoList.size();
            this.scanningDetailInfo = size == 0 ? getString(c.r.tools_port_checker_no_open_ports_found) : getFormatString(c.r.tools_port_checker_open_ports_found, String.valueOf(size));
            String f11 = getPortScanModule().f45175k.f();
            if (kotlin.jvm.internal.f0.g(f11, PortScanUtil.PortScanStatus.URL_INVALID.getValue())) {
                this.showWarning.q(Boolean.TRUE);
                this.showScanContent.q(Boolean.FALSE);
                str = f11;
            } else if (kotlin.jvm.internal.f0.g(f11, PortScanUtil.PortScanStatus.NETWORK_ERROR.getValue())) {
                this.showScanContent.q(Boolean.FALSE);
                f0<com.tplink.lib.networktoolsbox.common.utils.c<TpToolsErrMsg>> b10 = getUiEvent().b();
                str = f11;
                TpToolsErrMsg tpToolsErrMsg = r4;
                TpToolsErrMsg tpToolsErrMsg2 = new TpToolsErrMsg((String) null, (String) null, TpToolsErrorCode.ERROR_CODE_TARGET_HOST_UNREACHABLE, (String) null, (String) null, (Integer) null, (Integer) null, (gm.a) null, (gm.a) null, v.g.f6260o, (u) null);
                b10.n(new com.tplink.lib.networktoolsbox.common.utils.c(tpToolsErrMsg));
            } else {
                str = f11;
                if (this.tempOpenPortInfoList.size() == 0) {
                    this.noOpenPorts = true;
                }
            }
            if (!kotlin.jvm.internal.f0.g(str, PortScanUtil.PortScanStatus.NETWORK_ERROR.getValue())) {
                saveHistory(this.portCheckRecord);
            }
            reportCheckResult(z10);
            this.isScanning.q(Boolean.FALSE);
        }
    }

    public final void saveHistory(@NotNull PortCheckRecord portCheckRecord2) {
        kotlin.jvm.internal.f0.p(portCheckRecord2, "record");
        CoroutineLaunchExtensionKt.m(v0.a(this), new PortCheckerViewModel$saveHistory$1(this, portCheckRecord2, (kotlin.coroutines.c<? super PortCheckerViewModel$saveHistory$1>) null), (l) null, 2, (Object) null);
    }

    public final void scanCurrentDevice() {
        CoroutineLaunchExtensionKt.l(v0.a(this), new PortCheckerViewModel$scanCurrentDevice$1(this, (kotlin.coroutines.c<? super PortCheckerViewModel$scanCurrentDevice$1>) null), new PortCheckerViewModel$scanCurrentDevice$2(this));
    }

    public final void setBtnText(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.btnText = str;
    }

    public final void setNoOpenPorts(boolean z10) {
        this.noOpenPorts = z10;
    }

    public final void setScanningDetailInfo(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.scanningDetailInfo = str;
    }

    public final void setScanningHostName(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.scanningHostName = str;
    }

    public final void setStartTime(long j10) {
        this.startTime = j10;
    }

    public final void setTargetHost(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.targetHost = str;
    }

    public final void startCheckPort() {
        startCheckPort(this.targetHost);
    }

    public final void startCheckPort(@Nullable String str) {
        if (str == null || str.length() == 0) {
            this.showScanContent.q(Boolean.FALSE);
            this.showWarning.q(Boolean.TRUE);
            return;
        }
        this.scanProgress.q(0);
        this.maxPortNum = 0;
        f0<Boolean> f0Var = this.showScanContent;
        Boolean bool = Boolean.TRUE;
        f0Var.q(bool);
        this.noOpenPorts = false;
        this.portCheckRecord = new PortCheckRecord(str, new ArrayList());
        this.btnText = getString(c.r.tools_common_stop);
        this.scanningDetailInfo = getString(c.r.tools_port_checker_checking_open_port);
        this.scanningHostName = str;
        this.tempOpenPortInfoList.clear();
        this.openPortInfoList.q(this.tempOpenPortInfoList);
        this.startTime = System.currentTimeMillis();
        getPortScanModule().t(new PortScanSetting(str, getScanRange()));
        this.isScanning.q(bool);
    }

    public final void stopScan() {
        getPortScanModule().w();
        onScanFinish(false);
    }
}
