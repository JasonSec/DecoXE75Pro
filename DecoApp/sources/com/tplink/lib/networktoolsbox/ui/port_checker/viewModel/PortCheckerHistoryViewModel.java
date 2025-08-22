package com.tplink.lib.networktoolsbox.ui.port_checker.viewModel;

import android.app.Application;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.base.entity.operator.PortScanResult;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.ui.port_checker.PortsDescUtils;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortCheckHistoryItem;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortCheckRecord;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortInfoItem;
import gm.l;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 .2\u00020\u0001:\u0001.B\u0017\u0012\u0006\u0010)\u001a\u00020\u0016\u0012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\r\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eJ\u001c\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0013j\b\u0012\u0004\u0012\u00020\u0004`\u00140\u0012R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0013j\b\u0012\u0004\u0012\u00020\u0004`\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R*\u0010%\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0013j\b\u0012\u0004\u0012\u00020\u0004`\u00140\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006/"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerHistoryViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortCheckRecord;", "record", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortCheckHistoryItem;", "convertToHistoryItem", "Lkotlin/d1;", "getHistoryList", "deleteHistoryItem", "clearHistory", "", "position", "setSelectedItem", "getSelectedItem", "Lcom/tplink/base/entity/operator/PortScanResult;", "scanResult", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/model/PortInfoItem;", "convertToPortInfoItem", "Landroidx/lifecycle/f0;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getHistoryItemList", "Landroid/app/Application;", "context", "Landroid/app/Application;", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "dataBaseStorageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortsDescUtils;", "portsDescUtils", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortsDescUtils;", "Landroidx/collection/a;", "", "historyMap", "Landroidx/collection/a;", "originalHistoryItemList", "Ljava/util/ArrayList;", "historyItemList", "Landroidx/lifecycle/f0;", "selectedPosition", "I", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerHistoryViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    @NotNull
    public static final String PORT_CHECK_HISTORY_TYPE = "port_check_history_type";
    @NotNull
    private final Application context;
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository dataBaseStorageRepo = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final f0<ArrayList<PortCheckHistoryItem>> historyItemList;
    /* access modifiers changed from: private */
    @NotNull
    public androidx.collection.a<Long, PortCheckRecord> historyMap;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<PortCheckHistoryItem> originalHistoryItemList;
    @NotNull
    private final PortsDescUtils portsDescUtils;
    private int selectedPosition;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerHistoryViewModel$Companion;", "", "()V", "PORT_CHECK_HISTORY_TYPE", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PortCheckerHistoryViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.context = application;
        this.portsDescUtils = new PortsDescUtils(application);
        this.historyMap = new androidx.collection.a<>();
        this.originalHistoryItemList = new ArrayList<>();
        this.historyItemList = new f0<>();
        getHistoryList();
    }

    /* access modifiers changed from: private */
    public final PortCheckHistoryItem convertToHistoryItem(PortCheckRecord portCheckRecord) {
        ArrayList<PortScanResult> openPortList = portCheckRecord.getOpenPortList();
        boolean z10 = true;
        if (openPortList.size() > 1) {
            y.n0(openPortList, new PortCheckerHistoryViewModel$convertToHistoryItem$$inlined$sortBy$1());
        }
        Iterator<PortScanResult> it2 = portCheckRecord.getOpenPortList().iterator();
        String str = "";
        while (true) {
            boolean z11 = false;
            if (!it2.hasNext()) {
                break;
            }
            PortScanResult next = it2.next();
            kotlin.jvm.internal.f0.o(next, "record.openPortList");
            PortScanResult portScanResult = next;
            if (str.length() == 0) {
                z11 = true;
            }
            if (z11) {
                str = String.valueOf(portScanResult.getPortNumber());
            } else {
                str = str + StringUtil.COMMA + portScanResult.getPortNumber();
            }
        }
        if (str.length() != 0) {
            z10 = false;
        }
        if (z10) {
            str = getString(c.r.tools_port_checker_no_open_ports_found);
        }
        return new PortCheckHistoryItem(portCheckRecord.getHostName(), str);
    }

    public final void clearHistory() {
        loading();
        CoroutineLaunchExtensionKt.m(v0.a(this), new PortCheckerHistoryViewModel$clearHistory$1(this, (kotlin.coroutines.c<? super PortCheckerHistoryViewModel$clearHistory$1>) null), (l) null, 2, (Object) null);
    }

    @NotNull
    public final PortInfoItem convertToPortInfoItem(@NotNull PortScanResult portScanResult) {
        kotlin.jvm.internal.f0.p(portScanResult, "scanResult");
        return this.portsDescUtils.b(portScanResult);
    }

    public final void deleteHistoryItem() {
        PortCheckHistoryItem portCheckHistoryItem = this.originalHistoryItemList.get(this.selectedPosition);
        kotlin.jvm.internal.f0.o(portCheckHistoryItem, "originalHistoryItemList[selectedPosition]");
        CoroutineLaunchExtensionKt.m(v0.a(this), new PortCheckerHistoryViewModel$deleteHistoryItem$1(this, portCheckHistoryItem, (kotlin.coroutines.c<? super PortCheckerHistoryViewModel$deleteHistoryItem$1>) null), (l) null, 2, (Object) null);
    }

    @NotNull
    public final f0<ArrayList<PortCheckHistoryItem>> getHistoryItemList() {
        return this.historyItemList;
    }

    public final void getHistoryList() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new PortCheckerHistoryViewModel$getHistoryList$1(this, new ArrayList(), (kotlin.coroutines.c<? super PortCheckerHistoryViewModel$getHistoryList$1>) null), (l) null, 2, (Object) null);
    }

    @Nullable
    public final PortCheckRecord getSelectedItem() {
        Object obj = null;
        for (Map.Entry next : this.historyMap.entrySet()) {
            if (kotlin.jvm.internal.f0.g(((PortCheckRecord) next.getValue()).getHostName(), this.originalHistoryItemList.get(this.selectedPosition).getHostName())) {
                obj = next.getValue();
            }
        }
        return (PortCheckRecord) obj;
    }

    public final void setSelectedItem(int i10) {
        this.selectedPosition = i10;
    }
}
