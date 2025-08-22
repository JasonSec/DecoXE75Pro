package com.tplink.apps.feature.security.norton.viewmodel;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.security.norton.model.NetworkEncryption;
import com.tplink.apps.data.security.norton.model.NetworkPsw;
import com.tplink.apps.data.security.norton.model.NortonSecurity2FAInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityLoginInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityNetworkInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityPswInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTPLinkIdBindInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTip;
import com.tplink.apps.data.security.norton.repository.c;
import com.tplink.apps.feature.security.norton.analysis.NortonChooseTip;
import com.tplink.apps.feature.security.norton.analysis.NortonCommonInfo;
import com.tplink.apps.feature.security.norton.analysis.NortonLableScanDetail;
import com.tplink.apps.feature.security.norton.analysis.NortonLableScanTip;
import com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderIconType;
import com.tplink.apps.feature.security.norton.bean.NortonSecurityViewHolderType;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.view.NortonSecurityActivity;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001PB\u0019\b\u0007\u0012\u0006\u0010L\u001a\u00020K\u0012\u0006\u00107\u001a\u000204¢\u0006\u0004\bM\u0010NJ@\u0010\n\u001a\u00020\t2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J@\u0010\u000b\u001a\u00020\t2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J@\u0010\f\u001a\u00020\t2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J@\u0010\r\u001a\u00020\t2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J@\u0010\u000e\u001a\u00020\t2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J \u0010\u0010\u001a\u00020\t2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002Jh\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002J\u0006\u0010\u0014\u001a\u00020\tJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019J\u0006\u0010\u001b\u001a\u00020\u0017J\u0006\u0010\u001c\u001a\u00020\u0017J\u0006\u0010\u001d\u001a\u00020\tJ\u000e\u0010 \u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001eJ\u000e\u0010!\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010\"\u001a\u00020\u0017J\u0006\u0010$\u001a\u00020#J\u0006\u0010&\u001a\u00020%J\u000e\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020'J\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030*2\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010-\u001a\u00020,2\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010.\u001a\u00020\u0017J\b\u0010/\u001a\u00020\tH\u0014J\u0014\u00101\u001a\u00020#2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030*J\u0010\u00102\u001a\u00020#2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eJ\u0006\u00103\u001a\u00020#R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010=\u001a\u0002088FX\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00170>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\"\u0010J\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006Q"}, d2 = {"Lcom/tplink/apps/feature/security/norton/viewmodel/NortonSecurityViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Ljava/util/ArrayList;", "Lp8/b;", "Lkotlin/collections/ArrayList;", "risksList", "noRisksList", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "bean", "Lkotlin/d1;", "p", "q", "r", "o", "n", "tipsList", "x", "Landroid/content/Context;", "context", "v", "I", "Landroidx/lifecycle/LiveData;", "w", "", "F", "Lio/reactivex/z;", "M", "C", "P", "N", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "type", "G", "z", "H", "", "s", "", "y", "Landroid/content/Intent;", "intent", "A", "", "u", "Lcom/tplink/apps/feature/security/norton/analysis/NortonLableScanDetail;", "m", "B", "onCleared", "beanList", "l", "t", "k", "Lcom/tplink/apps/data/security/norton/repository/c;", "c", "Lcom/tplink/apps/data/security/norton/repository/c;", "nortonSecurityRepository", "Lio/reactivex/disposables/a;", "d", "Lkotlin/p;", "j", "()Lio/reactivex/disposables/a;", "compositeDisposable", "Landroidx/lifecycle/f0;", "e", "Landroidx/lifecycle/f0;", "E", "()Landroidx/lifecycle/f0;", "isScanningLiveData", "f", "Z", "D", "()Z", "O", "(Z)V", "isScanImmediately", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/security/norton/repository/c;)V", "g", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class NortonSecurityViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f39910g = new a((u) null);

    /* renamed from: h  reason: collision with root package name */
    private static final int f39911h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static final int f39912i = 2;

    /* renamed from: j  reason: collision with root package name */
    private static final int f39913j = 3;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final c f39914c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f39915d = r.a(NortonSecurityViewModel$compositeDisposable$2.f39919a);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final f0<Boolean> f39916e = new f0<>();

    /* renamed from: f  reason: collision with root package name */
    private boolean f39917f;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/security/norton/viewmodel/NortonSecurityViewModel$a;", "", "", "REAL_TIME", "I", "SECURITY_VPN", "SMART_FIRE_WALL", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39918a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.tplink.apps.data.security.norton.model.NortonSecurityTip[] r0 = com.tplink.apps.data.security.norton.model.NortonSecurityTip.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.security.norton.model.NortonSecurityTip r1 = com.tplink.apps.data.security.norton.model.NortonSecurityTip.RealTimeThreatProtection     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.data.security.norton.model.NortonSecurityTip r1 = com.tplink.apps.data.security.norton.model.NortonSecurityTip.SecurityVPN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.data.security.norton.model.NortonSecurityTip r1 = com.tplink.apps.data.security.norton.model.NortonSecurityTip.SmartFirewall     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f39918a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.viewmodel.NortonSecurityViewModel.b.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public NortonSecurityViewModel(@NotNull m0 m0Var, @NotNull c cVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        kotlin.jvm.internal.f0.p(cVar, "nortonSecurityRepository");
        this.f39914c = cVar;
    }

    /* access modifiers changed from: private */
    public static final void J(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void K(NortonSecurityViewModel nortonSecurityViewModel) {
        kotlin.jvm.internal.f0.p(nortonSecurityViewModel, "this$0");
        nortonSecurityViewModel.N();
    }

    /* access modifiers changed from: private */
    public static final void L(NortonSecurityViewModel nortonSecurityViewModel) {
        kotlin.jvm.internal.f0.p(nortonSecurityViewModel, "this$0");
        nortonSecurityViewModel.f39916e.n(Boolean.FALSE);
    }

    private final void n(ArrayList<p8.b> arrayList, ArrayList<p8.b> arrayList2, NortonSecurityScanInfo nortonSecurityScanInfo) {
        NortonSecurity2FAInfo s10 = nortonSecurityScanInfo.s();
        if (s10 == null) {
            return;
        }
        if (s10.f()) {
            arrayList2.add(new p8.b(NortonSecurityViewHolderType.NO_RISKS, new p8.c(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, s10, (NortonSecurityLoginInfo) null, 23, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.TWOFA_TYPE)));
        } else {
            arrayList.add(new p8.b(NortonSecurityViewHolderType.RISKS, new p8.c(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, s10, (NortonSecurityLoginInfo) null, 23, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.TWOFA_TYPE)));
        }
    }

    private final void o(ArrayList<p8.b> arrayList, ArrayList<p8.b> arrayList2, NortonSecurityScanInfo nortonSecurityScanInfo) {
        NortonSecurityLoginInfo t10 = nortonSecurityScanInfo.t();
        if (t10 == null) {
            return;
        }
        if (t10.f()) {
            n(arrayList, arrayList2, nortonSecurityScanInfo);
        } else {
            arrayList.add(new p8.b(NortonSecurityViewHolderType.RISKS, new p8.c(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, t10, 15, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.LOGIN_TYPE)));
        }
    }

    private final void p(ArrayList<p8.b> arrayList, ArrayList<p8.b> arrayList2, NortonSecurityScanInfo nortonSecurityScanInfo) {
        NortonSecurityNetworkInfo u10 = nortonSecurityScanInfo.u();
        if (u10 == null) {
            return;
        }
        if (u10.i().isEmpty()) {
            arrayList2.add(new p8.b(NortonSecurityViewHolderType.NO_RISKS, new p8.c(new NortonSecurityScanInfo(u10, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 30, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.NETWORK_TYPE)));
        } else {
            arrayList.add(u10.i().size() == 1 ? new p8.b(NortonSecurityViewHolderType.RISKS, new p8.c(new NortonSecurityScanInfo(u10, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 30, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.NETWORK_TYPE)) : new p8.b(NortonSecurityViewHolderType.RISK_ENCRYPTION, new p8.c(new NortonSecurityScanInfo(u10, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 30, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.NETWORK_TYPE)));
        }
    }

    private final void q(ArrayList<p8.b> arrayList, ArrayList<p8.b> arrayList2, NortonSecurityScanInfo nortonSecurityScanInfo) {
        NortonSecurityPswInfo v10 = nortonSecurityScanInfo.v();
        if (v10 == null) {
            return;
        }
        if (v10.i().isEmpty()) {
            arrayList2.add(new p8.b(NortonSecurityViewHolderType.NO_RISKS, new p8.c(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, v10, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 29, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.PSW_TYPE)));
        } else {
            arrayList.add(v10.i().size() == 1 ? new p8.b(NortonSecurityViewHolderType.RISKS, new p8.c(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, v10, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 29, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.PSW_TYPE)) : new p8.b(NortonSecurityViewHolderType.RISK_PSW, new p8.c(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, v10, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 29, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.PSW_TYPE)));
        }
    }

    private final void r(ArrayList<p8.b> arrayList, ArrayList<p8.b> arrayList2, NortonSecurityScanInfo nortonSecurityScanInfo) {
        NortonSecurityTPLinkIdBindInfo w10 = nortonSecurityScanInfo.w();
        if (w10 == null) {
            return;
        }
        if (w10.f()) {
            arrayList2.add(new p8.b(NortonSecurityViewHolderType.NO_RISKS, new p8.c(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, w10, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 27, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.TPLINK_ID_BIND_TYPE)));
        } else {
            arrayList.add(new p8.b(NortonSecurityViewHolderType.RISKS, new p8.c(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, w10, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 27, (u) null), (NortonSecurityTip) null, (String) null, NortonSecurityViewHolderIconType.TPLINK_ID_BIND_TYPE)));
        }
    }

    private final ArrayList<p8.b> v(Context context, ArrayList<p8.b> arrayList, ArrayList<p8.b> arrayList2, ArrayList<p8.b> arrayList3) {
        String str;
        Context context2 = context;
        ArrayList<p8.b> arrayList4 = new ArrayList<>();
        if (!arrayList.isEmpty()) {
            if (!arrayList2.isEmpty()) {
                NortonSecurityViewHolderType nortonSecurityViewHolderType = NortonSecurityViewHolderType.SUB_TITLE;
                NortonSecurityScanInfo nortonSecurityScanInfo = r8;
                NortonSecurityScanInfo nortonSecurityScanInfo2 = new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 31, (u) null);
                arrayList4.add(new p8.b(nortonSecurityViewHolderType, new p8.c(nortonSecurityScanInfo, (NortonSecurityTip) null, context2.getString(c.g.mp_hs_security_norton_security_subtitle_risk, new Object[]{Integer.valueOf(arrayList.size())}), (NortonSecurityViewHolderIconType) null)));
            }
            arrayList4.addAll(arrayList);
        } else {
            ArrayList<p8.b> arrayList5 = arrayList;
        }
        if (!arrayList2.isEmpty()) {
            if (!arrayList.isEmpty()) {
                NortonSecurityViewHolderType nortonSecurityViewHolderType2 = NortonSecurityViewHolderType.SUB_TITLE;
                NortonSecurityScanInfo nortonSecurityScanInfo3 = r8;
                NortonSecurityScanInfo nortonSecurityScanInfo4 = new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 31, (u) null);
                arrayList4.add(new p8.b(nortonSecurityViewHolderType2, new p8.c(nortonSecurityScanInfo3, (NortonSecurityTip) null, context2.getString(c.g.mp_hs_security_norton_security_subtitle_good, new Object[]{Integer.valueOf(arrayList2.size())}), (NortonSecurityViewHolderIconType) null)));
            }
            arrayList4.addAll(arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            if (arrayList3.size() == 1) {
                str = context2.getString(c.g.mp_hs_security_norton_security_scan_result_tip, new Object[]{1});
            } else {
                str = context2.getString(c.g.mp_hs_security_norton_security_scan_result_tips, new Object[]{Integer.valueOf(arrayList3.size())});
            }
            kotlin.jvm.internal.f0.o(str, "if (tipsList.size == 1) …      )\n                }");
            arrayList4.add(new p8.b(NortonSecurityViewHolderType.TIPS_SUB_TITLE, new p8.c(new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 31, (u) null), (NortonSecurityTip) null, str, (NortonSecurityViewHolderIconType) null)));
            arrayList4.addAll(arrayList3);
        }
        return arrayList4;
    }

    private final void x(ArrayList<p8.b> arrayList) {
        NortonSecurityTip[] nortonSecurityTipArr;
        NortonSecurityTip[] values = NortonSecurityTip.values();
        int length = values.length;
        int i10 = 0;
        while (i10 < length) {
            NortonSecurityTip nortonSecurityTip = values[i10];
            if (!C()) {
                if (G(nortonSecurityTip)) {
                    NortonSecurityViewHolderType nortonSecurityViewHolderType = NortonSecurityViewHolderType.TIPS;
                    nortonSecurityTipArr = values;
                    NortonSecurityScanInfo nortonSecurityScanInfo = r8;
                    NortonSecurityScanInfo nortonSecurityScanInfo2 = new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null, 31, (u) null);
                    arrayList.add(new p8.b(nortonSecurityViewHolderType, new p8.c(nortonSecurityScanInfo, nortonSecurityTip, (String) null, (NortonSecurityViewHolderIconType) null)));
                    i10++;
                    values = nortonSecurityTipArr;
                }
            }
            nortonSecurityTipArr = values;
            ArrayList<p8.b> arrayList2 = arrayList;
            i10++;
            values = nortonSecurityTipArr;
        }
    }

    public final void A(@NotNull Intent intent) {
        kotlin.jvm.internal.f0.p(intent, "intent");
        this.f39917f = intent.getBooleanExtra(NortonSecurityActivity.f39779x1, false);
    }

    public final boolean B() {
        return kotlin.jvm.internal.f0.g(F().f(), Boolean.TRUE);
    }

    public final boolean C() {
        return this.f39914c.a();
    }

    public final boolean D() {
        return this.f39917f;
    }

    @NotNull
    public final f0<Boolean> E() {
        return this.f39916e;
    }

    @NotNull
    public final LiveData<Boolean> F() {
        return this.f39916e;
    }

    public final boolean G(@NotNull NortonSecurityTip nortonSecurityTip) {
        kotlin.jvm.internal.f0.p(nortonSecurityTip, "type");
        return this.f39914c.d(nortonSecurityTip);
    }

    public final boolean H() {
        return this.f39914c.k();
    }

    public final void I() {
        j().b(M().doOnSubscribe(new i(new NortonSecurityViewModel$requestData$1(this))).doOnComplete(new j(this)).doFinally(new k(this)).subscribe());
    }

    @NotNull
    public final z<NortonSecurityScanInfo> M() {
        return this.f39914c.g();
    }

    public final void N() {
        this.f39914c.f();
    }

    public final void O(boolean z10) {
        this.f39917f = z10;
    }

    public final boolean P() {
        return this.f39914c.i();
    }

    @NotNull
    public final io.reactivex.disposables.a j() {
        return (io.reactivex.disposables.a) this.f39915d.getValue();
    }

    @NotNull
    public final String k() {
        return new NortonCommonInfo(this.f39914c.m(), this.f39914c.l()).toString();
    }

    @NotNull
    public final String l(@NotNull List<p8.b> list) {
        kotlin.jvm.internal.f0.p(list, "beanList");
        ArrayList arrayList = new ArrayList();
        for (p8.b bVar : list) {
            if (bVar.f() == NortonSecurityViewHolderType.TIPS) {
                NortonSecurityTip i10 = bVar.e().i();
                int i11 = i10 == null ? -1 : b.f39918a[i10.ordinal()];
                int i12 = 1;
                if (i11 != 1) {
                    i12 = 2;
                    if (i11 != 2) {
                        i12 = 3;
                        if (i11 != 3) {
                        }
                    }
                }
                arrayList.add(Integer.valueOf(i12));
            }
        }
        return new NortonLableScanTip(arrayList.size(), arrayList).toString();
    }

    @NotNull
    public final NortonLableScanDetail m(@NotNull NortonSecurityScanInfo nortonSecurityScanInfo) {
        kotlin.jvm.internal.f0.p(nortonSecurityScanInfo, "bean");
        ArrayList arrayList = new ArrayList();
        NortonSecurityPswInfo v10 = nortonSecurityScanInfo.v();
        if (v10 != null) {
            for (NetworkPsw k10 : v10.i()) {
                arrayList.add(k10.k().toString());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        NortonSecurityNetworkInfo u10 = nortonSecurityScanInfo.u();
        if (u10 != null) {
            for (NetworkEncryption k11 : u10.i()) {
                arrayList2.add(k11.k().toString());
            }
        }
        NortonSecurityTPLinkIdBindInfo w10 = nortonSecurityScanInfo.w();
        boolean z10 = w10 != null && w10.f();
        NortonSecurityLoginInfo t10 = nortonSecurityScanInfo.t();
        boolean z11 = t10 != null && t10.f();
        NortonSecurity2FAInfo s10 = nortonSecurityScanInfo.s();
        return new NortonLableScanDetail(nortonSecurityScanInfo.H(), arrayList, arrayList2, !z10, z11 && !(s10 != null && s10.f()));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        if (!j().isDisposed()) {
            j().e();
        }
    }

    @NotNull
    public final String s() {
        return this.f39914c.o();
    }

    @NotNull
    public final String t(@Nullable NortonSecurityTip nortonSecurityTip) {
        int i10 = nortonSecurityTip == null ? -1 : b.f39918a[nortonSecurityTip.ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 0;
                }
            }
        }
        return new NortonChooseTip(i11).toString();
    }

    @NotNull
    public final List<p8.b> u(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        NortonSecurityScanInfo f10 = w().f();
        if (f10 == null) {
            f10 = new NortonSecurityScanInfo((NortonSecurityNetworkInfo) null, (NortonSecurityPswInfo) null, (NortonSecurityTPLinkIdBindInfo) null, (NortonSecurity2FAInfo) null, (NortonSecurityLoginInfo) null);
        }
        p(arrayList, arrayList2, f10);
        q(arrayList, arrayList2, f10);
        if (H()) {
            r(arrayList, arrayList2, f10);
        }
        o(arrayList, arrayList2, f10);
        if (!C()) {
            x(arrayList3);
        }
        return v(context, arrayList, arrayList2, arrayList3);
    }

    @NotNull
    public final LiveData<NortonSecurityScanInfo> w() {
        return this.f39914c.e();
    }

    public final int y() {
        int i10 = 0;
        for (NortonSecurityTip nortonSecurityTip : NortonSecurityTip.values()) {
            if (!C() && G(nortonSecurityTip)) {
                i10++;
            }
        }
        return i10;
    }

    public final void z(@NotNull NortonSecurityTip nortonSecurityTip) {
        kotlin.jvm.internal.f0.p(nortonSecurityTip, "type");
        this.f39914c.p(nortonSecurityTip);
    }
}
