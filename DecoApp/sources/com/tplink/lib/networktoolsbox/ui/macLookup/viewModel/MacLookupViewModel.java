package com.tplink.lib.networktoolsbox.ui.macLookup.viewModel;

import android.app.Application;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.ui.macLookup.model.MacLookupResult;
import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import up.a;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0001!B\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\fJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\""}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/viewModel/MacLookupViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "", "mac", "manufacture", "manufactureLocation", "Lkotlin/d1;", "setLookupResult", "Lcom/tplink/cloud/bean/tool/MacVendorBean;", "vendor", "saveLookupHistory", "lookupMacInfo", "Landroidx/lifecycle/f0;", "", "kotlin.jvm.PlatformType", "getShowResult", "Lcom/tplink/lib/networktoolsbox/ui/macLookup/model/MacLookupResult;", "getMacVendorData", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "dataBaseStorageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "cloudRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "macVendorData", "Landroidx/lifecycle/f0;", "showResult", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MacLookupViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    @NotNull
    public static final String MAC_LOOKUP_HISTORY_TYPE = "mac_lookup_history";
    /* access modifiers changed from: private */
    @NotNull
    public final CloudRepository cloudRepo = ((CloudRepository) getKoin().y().t(n0.d(CloudRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository dataBaseStorageRepo = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final f0<MacLookupResult> macVendorData = new f0<>();
    @NotNull
    private final f0<Boolean> showResult = new f0<>(Boolean.FALSE);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/viewModel/MacLookupViewModel$Companion;", "", "()V", "MAC_LOOKUP_HISTORY_TYPE", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MacLookupViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
    }

    /* access modifiers changed from: private */
    public final void saveLookupHistory(MacVendorBean macVendorBean) {
        CoroutineLaunchExtensionKt.m(v0.a(this), new MacLookupViewModel$saveLookupHistory$1(this, macVendorBean, (c<? super MacLookupViewModel$saveLookupHistory$1>) null), (l) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void setLookupResult(String str, String str2, String str3) {
        this.showResult.n(Boolean.TRUE);
        this.macVendorData.n(new MacLookupResult(str, str2, str3));
    }

    @NotNull
    public final f0<MacLookupResult> getMacVendorData() {
        return this.macVendorData;
    }

    @NotNull
    public final f0<Boolean> getShowResult() {
        return this.showResult;
    }

    public final void lookupMacInfo(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "mac");
        CoroutineLaunchExtensionKt.l(v0.a(this), new MacLookupViewModel$lookupMacInfo$1(this, str, (c<? super MacLookupViewModel$lookupMacInfo$1>) null), new MacLookupViewModel$lookupMacInfo$2(this, str));
    }
}
