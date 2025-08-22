package com.tplink.lib.networktoolsbox.ui.ipLookUp.viewModel;

import android.app.Application;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.base.module.q;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.repository.CloudRepository;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;
import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010.\u001a\u00020\u0019\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002J\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\u0004J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\rJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\rJ\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\rR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010#\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010&\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b&\u0010%R\"\u0010'\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010$\u001a\u0004\b(\u0010%\"\u0004\b)\u0010*R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\"\u0010-\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010,¨\u00063"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/viewModel/PublicIpLookUpViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/model/PublicIpLookupResult;", "result", "Lkotlin/d1;", "setLookupResult", "lookupResult", "saveLookupRecord", "getCurrentIPLocation", "", "ip", "getIPLocation", "getCurrentIP", "Landroidx/lifecycle/f0;", "getEditTextIp", "getResult", "", "kotlin.jvm.PlatformType", "getShowResult", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "storageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "cloudRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/CloudRepository;", "Landroid/app/Application;", "context", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "currentIP", "Ljava/lang/String;", "()Ljava/lang/String;", "setCurrentIP", "(Ljava/lang/String;)V", "isIndependentApp", "Z", "()Z", "isVPNSupported", "showVPNCard", "getShowVPNCard", "setShowVPNCard", "(Z)V", "editTextIp", "Landroidx/lifecycle/f0;", "showResult", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PublicIpLookUpViewModel extends BaseViewModel {
    /* access modifiers changed from: private */
    @NotNull
    public final CloudRepository cloudRepo = ((CloudRepository) getKoin().y().t(n0.d(CloudRepository.class), (a) null, (gm.a<tp.a>) null));
    @NotNull
    private final Application context;
    @Nullable
    private String currentIP;
    @NotNull
    private final f0<String> editTextIp;
    private final boolean isIndependentApp;
    private final boolean isVPNSupported;
    @NotNull
    private final f0<PublicIpLookupResult> result;
    @NotNull
    private final f0<Boolean> showResult;
    private boolean showVPNCard;
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository storageRepo = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PublicIpLookUpViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.context = application;
        this.isIndependentApp = NetworkToolsBox.Companion.d();
        this.isVPNSupported = q.n();
        this.editTextIp = new f0<>();
        this.result = new f0<>();
        this.showResult = new f0<>(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public final void saveLookupRecord(PublicIpLookupResult publicIpLookupResult) {
        CoroutineLaunchExtensionKt.m(v0.a(this), new PublicIpLookUpViewModel$saveLookupRecord$1(this, publicIpLookupResult, (c<? super PublicIpLookUpViewModel$saveLookupRecord$1>) null), (l) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void setLookupResult(PublicIpLookupResult publicIpLookupResult) {
        this.showResult.q(Boolean.TRUE);
        this.result.q(publicIpLookupResult);
    }

    @NotNull
    public final Application getContext() {
        return this.context;
    }

    @Nullable
    public final String getCurrentIP() {
        return this.currentIP;
    }

    /* renamed from: getCurrentIP  reason: collision with other method in class */
    public final void m1getCurrentIP() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new PublicIpLookUpViewModel$getCurrentIP$1(this, (c<? super PublicIpLookUpViewModel$getCurrentIP$1>) null), (l) null, 2, (Object) null);
    }

    public final void getCurrentIPLocation() {
        if (this.currentIP == null) {
            getUiEvent().b().n(new com.tplink.lib.networktoolsbox.common.utils.c(new TpToolsErrMsg((String) null, (String) null, TpToolsErrorCode.ERROR_CODE_NO_NETWORK, (String) null, (String) null, (Integer) null, (Integer) null, (gm.a) null, (gm.a) null, v.g.f6260o, (u) null)));
        }
        String str = this.currentIP;
        if (str != null) {
            this.editTextIp.n(str);
            getIPLocation(str);
        }
    }

    @NotNull
    public final f0<String> getEditTextIp() {
        return this.editTextIp;
    }

    public final void getIPLocation(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        if (!(str.length() == 0)) {
            loading();
            CoroutineLaunchExtensionKt.l(v0.a(this), new PublicIpLookUpViewModel$getIPLocation$1(this, str, "--", (c<? super PublicIpLookUpViewModel$getIPLocation$1>) null), new PublicIpLookUpViewModel$getIPLocation$2(this, str, "--"));
        }
    }

    @NotNull
    public final f0<PublicIpLookupResult> getResult() {
        return this.result;
    }

    @NotNull
    public final f0<Boolean> getShowResult() {
        return this.showResult;
    }

    public final boolean getShowVPNCard() {
        return this.showVPNCard;
    }

    public final boolean isIndependentApp() {
        return this.isIndependentApp;
    }

    public final boolean isVPNSupported() {
        return this.isVPNSupported;
    }

    public final void setCurrentIP(@Nullable String str) {
        this.currentIP = str;
    }

    public final void setShowVPNCard(boolean z10) {
        this.showVPNCard = z10;
    }
}
