package com.tplink.tpm5.component.antivirus.norton.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.data.security.norton.model.EncryptionMode;
import com.tplink.apps.data.security.norton.model.NetworkEncryption;
import com.tplink.apps.data.security.norton.model.NetworkPsw;
import com.tplink.apps.data.security.norton.model.NortonSecurity2FAInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityLoginInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityNetworkInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityPswInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityScanInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTPLinkIdBindInfo;
import com.tplink.apps.data.security.norton.model.NortonSecurityTip;
import com.tplink.apps.data.security.norton.model.PswStrengthLevel;
import com.tplink.apps.data.security.norton.model.WirelessType;
import com.tplink.apps.data.security.norton.repository.c;
import com.tplink.apps.network.cloud.basic.repo.account.TcMFAIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import dagger.hilt.android.qualifiers.ApplicationContext;
import gm.l;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 .2\u00020\u0001:\u0001$B\u001b\b\u0007\u0012\b\b\u0001\u00108\u001a\u000206\u0012\u0006\u0010;\u001a\u000209¢\u0006\u0004\bW\u0010XJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0002JB\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00100\fj\b\u0012\u0004\u0012\u00020\u0010`\u000eH\u0002JN\u0010\u0018\u001a\u00020\u00122\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00142\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00100\fj\b\u0012\u0004\u0012\u00020\u0010`\u000eH\u0002J\b\u0010\u0019\u001a\u00020\u0012H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\u0018\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002J\u0018\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0 H\u0016J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\"H\u0016J\b\u0010$\u001a\u00020\u0002H\u0016J\b\u0010%\u001a\u00020\u0002H\u0016J\b\u0010'\u001a\u00020&H\u0016J\b\u0010(\u001a\u00020\u0012H\u0016J\u0010\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0016J\u0010\u0010,\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0016J\b\u0010-\u001a\u00020\u0002H\u0016J\b\u0010.\u001a\u00020\u0015H\u0016J\b\u0010/\u001a\u00020\u0002H\u0016J\b\u00100\u001a\u00020\u0012H\u0016J\b\u00101\u001a\u00020\u0015H\u0016J\b\u00102\u001a\u00020\u0015H\u0016J\b\u00103\u001a\u00020&H\u0016J\b\u00104\u001a\u00020\u0002H\u0016J\b\u00105\u001a\u00020\u0012H\u0016R\u0014\u00108\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0002¢\u0006\f\n\u0004\b!\u0010=\u001a\u0004\b>\u0010?R\u001b\u0010D\u001a\u00020A8BX\u0002¢\u0006\f\n\u0004\b(\u0010=\u001a\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020E8BX\u0002¢\u0006\f\n\u0004\b#\u0010=\u001a\u0004\bF\u0010GR\u001b\u0010L\u001a\u00020I8BX\u0002¢\u0006\f\n\u0004\b5\u0010=\u001a\u0004\bJ\u0010KR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\b0M8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010NR\u0016\u0010Q\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010PR\u0016\u0010R\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010PR\u0016\u0010S\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010PR\u0016\u0010T\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010PR\u0016\u0010V\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010\u001e¨\u0006Y"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/TopoNortonSecurityRepository;", "Lcom/tplink/apps/data/security/norton/repository/c;", "", "b0", "a0", "Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessInfoBean;", "wirelessInfoBean", "mfaEnable", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityScanInfo;", "M", "Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessGuestBean;", "wirelessGuestBean", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/security/norton/model/NetworkEncryption;", "Lkotlin/collections/ArrayList;", "networkEncryptionList", "Lcom/tplink/apps/data/security/norton/model/NetworkPsw;", "networkPswList", "Lkotlin/d1;", "K", "Landroid/util/Pair;", "", "Lcom/tplink/tpm5/component/more/wireless/repository/bo/WirelessHostBean;", "wirelessHostBeanPair", "L", "Q", "P", "", "lastMillis", "curMillis", "Z", "O", "Landroidx/lifecycle/LiveData;", "e", "Lio/reactivex/z;", "g", "a", "i", "", "r", "f", "Lcom/tplink/apps/data/security/norton/model/NortonSecurityTip;", "type", "d", "p", "k", "o", "j", "c", "m", "l", "b", "q", "h", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "Lkotlin/p;", "Y", "()Lcom/tplink/tpm5/component/more/wireless/repository/MeshWirelessRepository;", "wirelessRepository", "Lcom/tplink/apps/network/cloud/basic/repo/account/TcMFAIntegratedRepository;", "X", "()Lcom/tplink/apps/network/cloud/basic/repo/account/TcMFAIntegratedRepository;", "tcAccountRepository", "Lcom/tplink/tpm5/component/antivirus/norton/repository/b;", "W", "()Lcom/tplink/tpm5/component/antivirus/norton/repository/b;", "nortonSecurityRepository", "Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "N", "()Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "billingRepository", "Landroidx/lifecycle/f0;", "Landroidx/lifecycle/f0;", "scanInfoLiveData", "J", "mLastTime", "mRealTimeLastEnterTime", "mSecurityVPNLastEnterTime", "mSmartFirewallLastEnterTime", "n", "mFirstAccessNortonRealTimeProtection", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoNortonSecurityRepository implements c {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f59807o = new a((u) null);

    /* renamed from: p  reason: collision with root package name */
    private static final int f59808p = 15;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Context f59809c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final com.tplink.libtpnetwork.mesh.context.c f59810d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f59811e = r.a(new TopoNortonSecurityRepository$wirelessRepository$2(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f59812f = r.a(new TopoNortonSecurityRepository$tcAccountRepository$2(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f59813g = r.a(new TopoNortonSecurityRepository$nortonSecurityRepository$2(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f59814h = r.a(new TopoNortonSecurityRepository$billingRepository$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final f0<NortonSecurityScanInfo> f59815i = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public long f59816j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public long f59817k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public long f59818l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public long f59819m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f59820n = true;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/TopoNortonSecurityRepository$a;", "", "", "NORTON_SECURITY_CLOSE_TIP_FIFTEEN_DAYS", "I", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Inject
    public TopoNortonSecurityRepository(@ApplicationContext @NotNull Context context, @NotNull com.tplink.libtpnetwork.mesh.context.c cVar) {
        kotlin.jvm.internal.f0.p(context, "context");
        kotlin.jvm.internal.f0.p(cVar, "networkContext");
        this.f59809c = context;
        this.f59810d = cVar;
        W().i().map(new o(new l<NortonSecurityScanInfo, NortonSecurityScanInfo>(this) {
            final /* synthetic */ TopoNortonSecurityRepository this$0;

            {
                this.this$0 = r1;
            }

            /* renamed from: a */
            public final NortonSecurityScanInfo invoke(@NotNull NortonSecurityScanInfo nortonSecurityScanInfo) {
                kotlin.jvm.internal.f0.p(nortonSecurityScanInfo, "it");
                this.this$0.f59815i.n(nortonSecurityScanInfo);
                return nortonSecurityScanInfo;
            }
        })).subscribe();
        Q();
    }

    /* access modifiers changed from: private */
    public static final NortonSecurityScanInfo A(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (NortonSecurityScanInfo) lVar.invoke(obj);
    }

    private final void K(WirelessGuestBean wirelessGuestBean, ArrayList<NetworkEncryption> arrayList, ArrayList<NetworkPsw> arrayList2) {
        PswStrengthLevel pswStrengthLevel;
        if (wirelessGuestBean != null) {
            EncryptionMode c10 = e.c(wirelessGuestBean);
            if (c10 == EncryptionMode.NONE || c10 == EncryptionMode.WPA3_OWE) {
                pswStrengthLevel = PswStrengthLevel.NO_PSW;
            } else {
                String password = wirelessGuestBean.getPassword();
                if (password == null) {
                    password = "";
                } else {
                    kotlin.jvm.internal.f0.o(password, "it.password ?: \"\"");
                }
                PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(password);
                kotlin.jvm.internal.f0.o(r10, "getPswLevel(it.password ?: \"\")");
                pswStrengthLevel = e.e(r10);
            }
            WirelessType wirelessType = WirelessType._GUEST;
            arrayList.add(new NetworkEncryption(wirelessType, c10));
            if (pswStrengthLevel != null) {
                arrayList2.add(kotlin.jvm.internal.f0.g(wirelessGuestBean.getPassword(), "") ? new NetworkPsw(wirelessType, PswStrengthLevel.NO_PSW) : new NetworkPsw(wirelessType, pswStrengthLevel));
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00b3 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0088 A[EDGE_INSN: B:67:0x0088->B:43:0x0088 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:73:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void L(android.util.Pair<java.lang.String, com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean> r9, java.util.ArrayList<com.tplink.apps.data.security.norton.model.NetworkEncryption> r10, java.util.ArrayList<com.tplink.apps.data.security.norton.model.NetworkPsw> r11) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L_0x0008
            java.lang.Object r1 = r9.first
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x0009
        L_0x0008:
            r1 = r0
        L_0x0009:
            if (r9 == 0) goto L_0x0010
            java.lang.Object r9 = r9.second
            com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean r9 = (com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean) r9
            goto L_0x0011
        L_0x0010:
            r9 = r0
        L_0x0011:
            if (r9 == 0) goto L_0x00d3
            if (r1 == 0) goto L_0x0019
            com.tplink.apps.data.security.norton.model.WirelessType r0 = com.tplink.tpm5.component.antivirus.norton.repository.e.f(r1)
        L_0x0019:
            com.tplink.apps.data.security.norton.model.EncryptionMode r1 = com.tplink.apps.data.security.norton.model.EncryptionMode.NONE
            boolean r2 = r8.b0()
            if (r2 == 0) goto L_0x0038
            boolean r2 = r8.a0()
            if (r2 == 0) goto L_0x0033
            boolean r2 = r9.isEnableWPA3()
            if (r2 == 0) goto L_0x0030
            com.tplink.apps.data.security.norton.model.EncryptionMode r2 = com.tplink.apps.data.security.norton.model.EncryptionMode.WPA3_OWE
            goto L_0x0039
        L_0x0030:
            com.tplink.apps.data.security.norton.model.EncryptionMode r2 = com.tplink.apps.data.security.norton.model.EncryptionMode.WPA_WPA2
            goto L_0x0039
        L_0x0033:
            com.tplink.apps.data.security.norton.model.EncryptionMode r2 = com.tplink.tpm5.component.antivirus.norton.repository.e.d(r9)
            goto L_0x0039
        L_0x0038:
            r2 = r1
        L_0x0039:
            if (r2 == r1) goto L_0x0052
            com.tplink.apps.data.security.norton.model.EncryptionMode r1 = com.tplink.apps.data.security.norton.model.EncryptionMode.WPA3_OWE
            if (r2 != r1) goto L_0x0040
            goto L_0x0052
        L_0x0040:
            java.lang.String r1 = r9.getPassword()
            com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil$Level r1 = com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil.r(r1)
            java.lang.String r3 = "getPswLevel(it.password)"
            kotlin.jvm.internal.f0.o(r1, r3)
            com.tplink.apps.data.security.norton.model.PswStrengthLevel r1 = com.tplink.tpm5.component.antivirus.norton.repository.e.e(r1)
            goto L_0x0054
        L_0x0052:
            com.tplink.apps.data.security.norton.model.PswStrengthLevel r1 = com.tplink.apps.data.security.norton.model.PswStrengthLevel.NO_PSW
        L_0x0054:
            boolean r3 = r10 instanceof java.util.Collection
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0062
            boolean r3 = r10.isEmpty()
            if (r3 == 0) goto L_0x0062
        L_0x0060:
            r3 = r5
            goto L_0x007e
        L_0x0062:
            java.util.Iterator r3 = r10.iterator()
        L_0x0066:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x0060
            java.lang.Object r6 = r3.next()
            com.tplink.apps.data.security.norton.model.NetworkEncryption r6 = (com.tplink.apps.data.security.norton.model.NetworkEncryption) r6
            com.tplink.apps.data.security.norton.model.WirelessType r6 = r6.k()
            if (r6 != r0) goto L_0x007a
            r6 = r4
            goto L_0x007b
        L_0x007a:
            r6 = r5
        L_0x007b:
            if (r6 == 0) goto L_0x0066
            r3 = r4
        L_0x007e:
            boolean r6 = r11 instanceof java.util.Collection
            if (r6 == 0) goto L_0x008a
            boolean r6 = r11.isEmpty()
            if (r6 == 0) goto L_0x008a
        L_0x0088:
            r4 = r5
            goto L_0x00a5
        L_0x008a:
            java.util.Iterator r6 = r11.iterator()
        L_0x008e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0088
            java.lang.Object r7 = r6.next()
            com.tplink.apps.data.security.norton.model.NetworkPsw r7 = (com.tplink.apps.data.security.norton.model.NetworkPsw) r7
            com.tplink.apps.data.security.norton.model.WirelessType r7 = r7.k()
            if (r7 != r0) goto L_0x00a2
            r7 = r4
            goto L_0x00a3
        L_0x00a2:
            r7 = r5
        L_0x00a3:
            if (r7 == 0) goto L_0x008e
        L_0x00a5:
            if (r0 == 0) goto L_0x00b1
            if (r3 != 0) goto L_0x00b1
            com.tplink.apps.data.security.norton.model.NetworkEncryption r3 = new com.tplink.apps.data.security.norton.model.NetworkEncryption
            r3.<init>(r0, r2)
            r10.add(r3)
        L_0x00b1:
            if (r0 == 0) goto L_0x00d3
            if (r1 == 0) goto L_0x00d3
            if (r4 != 0) goto L_0x00d3
            java.lang.String r9 = r9.getPassword()
            java.lang.String r10 = ""
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r10)
            if (r9 == 0) goto L_0x00cb
            com.tplink.apps.data.security.norton.model.NetworkPsw r9 = new com.tplink.apps.data.security.norton.model.NetworkPsw
            com.tplink.apps.data.security.norton.model.PswStrengthLevel r10 = com.tplink.apps.data.security.norton.model.PswStrengthLevel.NO_PSW
            r9.<init>(r0, r10)
            goto L_0x00d0
        L_0x00cb:
            com.tplink.apps.data.security.norton.model.NetworkPsw r9 = new com.tplink.apps.data.security.norton.model.NetworkPsw
            r9.<init>(r0, r1)
        L_0x00d0:
            r11.add(r9)
        L_0x00d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.antivirus.norton.repository.TopoNortonSecurityRepository.L(android.util.Pair, java.util.ArrayList, java.util.ArrayList):void");
    }

    /* access modifiers changed from: private */
    public final NortonSecurityScanInfo M(WirelessInfoBean wirelessInfoBean, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        L(e.b(wirelessInfoBean), arrayList, arrayList2);
        K(e.a(wirelessInfoBean), arrayList, arrayList2);
        return new NortonSecurityScanInfo(b0() ? new NortonSecurityNetworkInfo(arrayList) : null, new NortonSecurityPswInfo(arrayList2), (NortonSecurityTPLinkIdBindInfo) null, new NortonSecurity2FAInfo(z10), new NortonSecurityLoginInfo(true));
    }

    private final NbuBillingIntegratedRepository N() {
        return (NbuBillingIntegratedRepository) this.f59814h.getValue();
    }

    private final long O(long j10, long j11) {
        return pd.a.b(new Date(j10), new Date(j11));
    }

    private final String P() {
        return this.f59810d.z();
    }

    private final void Q() {
        W().g(P()).subscribe(new h(new TopoNortonSecurityRepository$getNortonSecurityLocalData$1(this)));
        W().f(P(), NortonSecurityTip.RealTimeThreatProtection.getDescription()).subscribe(new i(new TopoNortonSecurityRepository$getNortonSecurityLocalData$2(this)));
        W().f(P(), NortonSecurityTip.SecurityVPN.getDescription()).subscribe(new j(new TopoNortonSecurityRepository$getNortonSecurityLocalData$3(this)));
        W().f(P(), NortonSecurityTip.SmartFirewall.getDescription()).subscribe(new k(new TopoNortonSecurityRepository$getNortonSecurityLocalData$4(this)));
        W().e().subscribe(new l(new TopoNortonSecurityRepository$getNortonSecurityLocalData$5(this)));
    }

    /* access modifiers changed from: private */
    public static final void R(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void S(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void T(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void U(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void V(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final b W() {
        Object value = this.f59813g.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-nortonSecurityRepository>(...)");
        return (b) value;
    }

    private final TcMFAIntegratedRepository X() {
        return (TcMFAIntegratedRepository) this.f59812f.getValue();
    }

    private final MeshWirelessRepository Y() {
        Object value = this.f59811e.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-wirelessRepository>(...)");
        return (MeshWirelessRepository) value;
    }

    private final boolean Z(long j10, long j11) {
        return O(j10, j11) <= 15;
    }

    private final boolean a0() {
        return this.f59810d.z9() && !this.f59810d.o9();
    }

    private final boolean b0() {
        return this.f59810d.z9() || this.f59810d.o9();
    }

    /* access modifiers changed from: private */
    public static final Boolean c0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final NortonSecurityScanInfo d0(gm.p pVar, Object obj, Object obj2) {
        kotlin.jvm.internal.f0.p(pVar, "$tmp0");
        return (NortonSecurityScanInfo) pVar.invoke(obj, obj2);
    }

    public boolean a() {
        return N().A1();
    }

    public int b() {
        ProductGroupInfoBean K0 = N().K0();
        if (K0 != null) {
            return K0.getState();
        }
        return 0;
    }

    public void c() {
        W().k();
    }

    public boolean d(@NotNull NortonSecurityTip nortonSecurityTip) {
        kotlin.jvm.internal.f0.p(nortonSecurityTip, "type");
        String description = nortonSecurityTip.getDescription();
        return !Z(kotlin.jvm.internal.f0.g(description, NortonSecurityTip.RealTimeThreatProtection.getDescription()) ? this.f59817k : kotlin.jvm.internal.f0.g(description, NortonSecurityTip.SecurityVPN.getDescription()) ? this.f59818l : kotlin.jvm.internal.f0.g(description, NortonSecurityTip.SmartFirewall.getDescription()) ? this.f59819m : 0, System.currentTimeMillis());
    }

    @NotNull
    public LiveData<NortonSecurityScanInfo> e() {
        return this.f59815i;
    }

    public void f() {
        W().l(P(), System.currentTimeMillis());
    }

    @NotNull
    public z<NortonSecurityScanInfo> g() {
        z<R> subscribeOn = z.zip(Y().n0().onErrorReturnItem(new WirelessInfoBean()), X().H().onErrorReturnItem(new CloudResult()).map(new m(TopoNortonSecurityRepository$requestScanInfo$mfaFeatureObservable$1.f59821a)), new n(new TopoNortonSecurityRepository$requestScanInfo$1(this))).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun requestScan…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    public void h() {
    }

    public boolean i() {
        long j10 = this.f59816j;
        return j10 != 0 && !Z(j10, System.currentTimeMillis());
    }

    public boolean j() {
        return this.f59820n;
    }

    public boolean k() {
        return false;
    }

    @NotNull
    public String l() {
        String r10 = this.f59810d.r();
        return r10 == null ? "" : r10;
    }

    @NotNull
    public String m() {
        TCAccountBean d10 = this.f59810d.f44350a.d();
        String countryCode = d10 != null ? d10.getCountryCode() : null;
        return countryCode == null ? "" : countryCode;
    }

    @NotNull
    public String o() {
        return "tplink://modular.platform/feature/more/wireless_guest";
    }

    public void p(@NotNull NortonSecurityTip nortonSecurityTip) {
        kotlin.jvm.internal.f0.p(nortonSecurityTip, "type");
        long currentTimeMillis = System.currentTimeMillis();
        W().h(P(), nortonSecurityTip.getDescription(), currentTimeMillis);
        String description = nortonSecurityTip.getDescription();
        if (kotlin.jvm.internal.f0.g(description, NortonSecurityTip.RealTimeThreatProtection.getDescription())) {
            this.f59817k = currentTimeMillis;
        } else if (kotlin.jvm.internal.f0.g(description, NortonSecurityTip.SecurityVPN.getDescription())) {
            this.f59818l = currentTimeMillis;
        } else if (kotlin.jvm.internal.f0.g(description, NortonSecurityTip.SmartFirewall.getDescription())) {
            this.f59819m = currentTimeMillis;
        }
    }

    public boolean q() {
        return false;
    }

    public int r() {
        return (int) O(this.f59816j, System.currentTimeMillis());
    }
}
