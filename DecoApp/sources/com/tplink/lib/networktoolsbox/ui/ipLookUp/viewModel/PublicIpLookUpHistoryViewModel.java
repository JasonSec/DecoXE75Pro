package com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel;

import android.app.Application;
import androidx.collection.a;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
import ec.a;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005J\u001c\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n0\bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\n0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/viewModel/PublicIpLookUpHistoryViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lkotlin/d1;", "getLookupHistoryList", "clearLookupHistory", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/model/PublicIpLookupResult;", "item", "deleteHistoryItem", "Landroidx/lifecycle/f0;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getHistoryList", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "storageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "originalHistoryList", "Ljava/util/ArrayList;", "Landroidx/collection/a;", "", "historyMap", "Landroidx/collection/a;", "historyList", "Landroidx/lifecycle/f0;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PublicIpLookUpHistoryViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    @NotNull
    public static final String PUBLIC_IP_LOOKUP_HISTORY_TYPE = "public_ip_lookup_history";
    /* access modifiers changed from: private */
    @NotNull
    public final f0<ArrayList<PublicIpLookupResult>> historyList = new f0<>();
    /* access modifiers changed from: private */
    @NotNull
    public a<Long, PublicIpLookupResult> historyMap = new a<>();
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<PublicIpLookupResult> originalHistoryList = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository storageRepo = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (up.a) null, (gm.a<tp.a>) null));

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/viewModel/PublicIpLookUpHistoryViewModel$Companion;", "", "()V", "PUBLIC_IP_LOOKUP_HISTORY_TYPE", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PublicIpLookUpHistoryViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
    }

    public final void clearLookupHistory() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new PublicIpLookUpHistoryViewModel$clearLookupHistory$1(this, (c<? super PublicIpLookUpHistoryViewModel$clearLookupHistory$1>) null), (l) null, 2, (Object) null);
        sk.c.k().v(a.b.f66004j, "ActionHistoryClear", "HistoryClear");
    }

    public final void deleteHistoryItem(@NotNull PublicIpLookupResult publicIpLookupResult) {
        kotlin.jvm.internal.f0.p(publicIpLookupResult, "item");
        CoroutineLaunchExtensionKt.m(v0.a(this), new PublicIpLookUpHistoryViewModel$deleteHistoryItem$1(this, publicIpLookupResult, (c<? super PublicIpLookUpHistoryViewModel$deleteHistoryItem$1>) null), (l) null, 2, (Object) null);
    }

    @NotNull
    public final f0<ArrayList<PublicIpLookupResult>> getHistoryList() {
        return this.historyList;
    }

    public final void getLookupHistoryList() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new PublicIpLookUpHistoryViewModel$getLookupHistoryList$1(this, (c<? super PublicIpLookUpHistoryViewModel$getLookupHistoryList$1>) null), (l) null, 2, (Object) null);
    }
}
