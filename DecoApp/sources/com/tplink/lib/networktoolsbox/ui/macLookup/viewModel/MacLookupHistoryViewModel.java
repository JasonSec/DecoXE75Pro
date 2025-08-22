package com.tplink.lib.networktoolsbox.ui.macLookup.viewModel;

import android.app.Application;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import up.a;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005J\u001c\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n0\bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\"\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/viewModel/MacLookupHistoryViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lkotlin/d1;", "clearLookupHistory", "getLookupHistory", "Lcom/tplink/cloud/bean/tool/MacVendorBean;", "item", "deleteHistoryItem", "Landroidx/lifecycle/f0;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getHistoryList", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "dataBaseStorageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Landroidx/collection/a;", "", "historyMap", "Landroidx/collection/a;", "originalHistoryList", "Ljava/util/ArrayList;", "historyList", "Landroidx/lifecycle/f0;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MacLookupHistoryViewModel extends BaseViewModel {
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository dataBaseStorageRepo = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final f0<ArrayList<MacVendorBean>> historyList = new f0<>();
    /* access modifiers changed from: private */
    @NotNull
    public androidx.collection.a<Long, MacVendorBean> historyMap = new androidx.collection.a<>();
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<MacVendorBean> originalHistoryList = new ArrayList<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MacLookupHistoryViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
    }

    public final void clearLookupHistory() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new MacLookupHistoryViewModel$clearLookupHistory$1(this, (c<? super MacLookupHistoryViewModel$clearLookupHistory$1>) null), (l) null, 2, (Object) null);
    }

    public final void deleteHistoryItem(@NotNull MacVendorBean macVendorBean) {
        kotlin.jvm.internal.f0.p(macVendorBean, "item");
        CoroutineLaunchExtensionKt.m(v0.a(this), new MacLookupHistoryViewModel$deleteHistoryItem$1(this, macVendorBean, (c<? super MacLookupHistoryViewModel$deleteHistoryItem$1>) null), (l) null, 2, (Object) null);
    }

    @NotNull
    public final f0<ArrayList<MacVendorBean>> getHistoryList() {
        return this.historyList;
    }

    public final void getLookupHistory() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new MacLookupHistoryViewModel$getLookupHistory$1(this, (c<? super MacLookupHistoryViewModel$getLookupHistory$1>) null), (l) null, 2, (Object) null);
    }
}
