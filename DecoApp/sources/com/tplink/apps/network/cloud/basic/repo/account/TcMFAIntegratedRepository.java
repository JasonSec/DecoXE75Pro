package com.tplink.apps.network.cloud.basic.repo.account;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.network.cloud.basic.model.account.MFAInfoBean;
import com.tplink.apps.network.cloud.basic.model.account.MFAStatusBean;
import com.tplink.apps.network.cloud.basic.repo.AbstractCloudStoreRepository;
import com.tplink.cloud.bean.account.params.TerminalBindParam;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.params.ChangeMfaEmailParams;
import com.tplink.cloud.bean.mfa.params.CheckOldMfaEmailParams;
import com.tplink.cloud.bean.mfa.params.GetNewMfaEmailCodeParams;
import com.tplink.cloud.bean.mfa.params.MfaDisableParams;
import com.tplink.cloud.bean.mfa.params.MfaEnableParams;
import com.tplink.cloud.bean.mfa.params.TerminalInfoListByPageParams;
import com.tplink.cloud.bean.mfa.params.TerminalListParams;
import com.tplink.cloud.bean.mfa.params.TerminalParams;
import com.tplink.cloud.bean.mfa.params.TrustCandidateListParams;
import com.tplink.cloud.bean.mfa.params.TrustedTerminalRemoveParams;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfoResult;
import com.tplink.cloud.bean.mfa.result.CheckOldMFAEmailResult;
import com.tplink.cloud.bean.mfa.result.MfaResult;
import com.tplink.cloud.bean.mfa.result.TerminalInfoListByPageResult;
import com.tplink.cloud.bean.webservice.VersionConfigBean;
import com.tplink.cloud.bean.webservice.params.MultiVersionConfigParams;
import com.tplink.cloud.bean.webservice.result.MultiVersionConfigResult;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import gm.l;
import io.reactivex.e0;
import io.reactivex.j;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.u;
import lb.k;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001kB\u0017\u0012\u0006\u0010e\u001a\u00020d\u0012\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bh\u0010iJ\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J6\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002J\u001c\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0002J\u0010\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0016J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0016J\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016J\u0014\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0015H\u0016J6\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J.\u0010 \u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010!\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010\"\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010#\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010$\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010%\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016J2\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u001a0\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010*\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0003H\u0016J&\u0010+\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u00032\b\u0010(\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J.\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u001a0\u00152\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0003H\u0016J(\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u001a0\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016J,\u00104\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nH\u0016JG\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00152\b\u00105\u001a\u0004\u0018\u00010\u00032\b\u00106\u001a\u0004\u0018\u00010\u00032\b\u00107\u001a\u0004\u0018\u00010\u00032\b\u00108\u001a\u0004\u0018\u00010\u000b2\b\u00109\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00020\u001d2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nH\u0016J\u0018\u0010>\u001a\u00020\u001d2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nH\u0016J\u0010\u0010A\u001a\u00020@2\b\u0010?\u001a\u0004\u0018\u00010\u0003J\b\u0010B\u001a\u0004\u0018\u00010\u0003J\u0017\u0010D\u001a\u00020@2\b\u0010C\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bD\u0010EJ+\u0010I\u001a\u00020@2\b\u0010F\u001a\u0004\u0018\u00010\u00122\b\u0010G\u001a\u0004\u0018\u00010\u00122\b\u0010H\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bI\u0010JR\u001c\u0010O\u001a\n L*\u0004\u0018\u00010K0K8\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001c\u0010S\u001a\n L*\u0004\u0018\u00010P0P8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001c\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00120^8\u0002X\u0004¢\u0006\u0006\n\u0004\bb\u0010`¨\u0006l"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/account/TcMFAIntegratedRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/AbstractCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/account/e1;", "", "filepath", "Lio/reactivex/j;", "Z2", "cloudUserName", "cloudPassword", "code", "", "", "enabledMFATypes", "Lcom/tplink/cloud/bean/mfa/params/MfaEnableParams;", "c3", "Lcom/tplink/cloud/bean/mfa/params/TerminalParams;", "d3", "Landroidx/lifecycle/LiveData;", "", "Q1", "e3", "Lio/reactivex/z;", "Lcom/tplink/apps/network/cloud/basic/model/account/MFAInfoBean;", "N1", "r", "y", "Lcom/tplink/cloud/bean/common/CloudResult;", "Lcom/tplink/cloud/bean/mfa/result/MfaResult;", "H", "Lio/reactivex/a;", "B", "mfaType", "B0", "N0", "v", "y1", "r1", "w", "Lcom/tplink/cloud/bean/mfa/result/CheckOldMFAEmailResult;", "S", "newMFAEmail", "mfaEmailChangeId", "U0", "g0", "index", "limit", "queryType", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfoListByPageResult;", "h0", "Lcom/tplink/cloud/bean/mfa/result/CandidateTerminalInfoResult;", "X0", "terminalList", "J", "appType", "grayFieldType", "grayFieldValue", "configVersion", "configFileName", "Lcom/tplink/cloud/bean/webservice/result/MultiVersionConfigResult;", "F1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lio/reactivex/z;", "W0", "J0", "email", "Lkotlin/d1;", "y3", "n3", "accountRisk", "z3", "(Ljava/lang/Boolean;)V", "guideShown", "riskShown", "closed", "A3", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Llb/k;", "kotlin.jvm.PlatformType", "b", "Llb/k;", "mMultiFactorAuthApi", "Llb/u;", "c", "Llb/u;", "mWebServiceApi", "d", "Ljava/lang/String;", "mMfaEmail", "Lcom/tplink/apps/network/cloud/basic/model/account/MFAStatusBean;", "e", "Lcom/tplink/apps/network/cloud/basic/model/account/MFAStatusBean;", "mfaStatus", "f", "Lcom/tplink/apps/network/cloud/basic/model/account/MFAInfoBean;", "mfaInfoBean", "Landroidx/lifecycle/f0;", "g", "Landroidx/lifecycle/f0;", "mAccountRiskData", "h", "mAccountMfaInfoData", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "i", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public class TcMFAIntegratedRepository extends AbstractCloudStoreRepository implements e1 {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f43640i = new a((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f43641j = "ANDROID";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final String f43642k = "mfa_status";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f43643l = "multi_factor_auth_info_";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f43644m = "multi_factor_auth_config_";
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static final int f43645n = 3;

    /* renamed from: b  reason: collision with root package name */
    private final k f43646b;

    /* renamed from: c  reason: collision with root package name */
    private final lb.u f43647c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f43648d;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public MFAStatusBean f43649e;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public MFAInfoBean f43650f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final f0<Boolean> f43651g = new f0<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final f0<Boolean> f43652h = new f0<>();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R \u0010\u000f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00128\u0002XD¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0015\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/account/TcMFAIntegratedRepository$a;", "", "", "MOBILE_OS", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "getMOBILE_OS$annotations", "()V", "MFA_STATUS", "b", "getMFA_STATUS$annotations", "MULTI_FACTOR_AUTH_INFO", "h", "getMULTI_FACTOR_AUTH_INFO$annotations", "MULTI_FACTOR_AUTH_CONFIG", "f", "getMULTI_FACTOR_AUTH_CONFIG$annotations", "", "MAX_ACCOUNT_RISK_CLOSE_COUNT", "I", "getMAX_ACCOUNT_RISK_CLOSE_COUNT$annotations", "<init>", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }

        @JvmStatic
        public static /* synthetic */ void c() {
        }

        @JvmStatic
        public static /* synthetic */ void e() {
        }

        @JvmStatic
        public static /* synthetic */ void g() {
        }

        @JvmStatic
        public static /* synthetic */ void i() {
        }

        @NotNull
        public final String b() {
            return TcMFAIntegratedRepository.f43642k;
        }

        @NotNull
        public final String d() {
            return TcMFAIntegratedRepository.f43641j;
        }

        @NotNull
        public final String f() {
            return TcMFAIntegratedRepository.f43644m;
        }

        @NotNull
        public final String h() {
            return TcMFAIntegratedRepository.f43643l;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TcMFAIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "cloudStore");
        this.f43646b = (k) dVar.h().m(k.class);
        this.f43647c = (lb.u) dVar.h().m(lb.u.class);
    }

    /* access modifiers changed from: private */
    public final j<String> Z2(String str) {
        j<R> E4 = this.f43647c.b(str, new HashMap(16)).L3(new t0(TcMFAIntegratedRepository$downloadString$1.f43653a)).E4("");
        kotlin.jvm.internal.f0.o(E4, "mWebServiceApi.downloadF…  }.onErrorReturnItem(\"\")");
        return E4;
    }

    /* access modifiers changed from: private */
    public static final String a3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b3(TcMFAIntegratedRepository tcMFAIntegratedRepository) {
        kotlin.jvm.internal.f0.p(tcMFAIntegratedRepository, "this$0");
        tcMFAIntegratedRepository.f43651g.n(null);
    }

    private final MfaEnableParams c3(String str, String str2, String str3, List<Integer> list) {
        MfaEnableParams mfaEnableParams = new MfaEnableParams();
        mfaEnableParams.setCloudUserName(str);
        mfaEnableParams.setCloudPassword(str2);
        mfaEnableParams.setAppType(this.mAccountContext.i().d());
        mfaEnableParams.setAppVersion(this.mAccountContext.i().f());
        mfaEnableParams.setEnabledMFATypes(list);
        mfaEnableParams.setCode(str3);
        mfaEnableParams.setTerminalBindEnabled(true);
        TerminalBindParam terminalBindParam = new TerminalBindParam();
        terminalBindParam.setTerminalUUID(this.mAccountContext.i().v());
        terminalBindParam.setTerminalName(this.mAccountContext.i().x());
        terminalBindParam.setTerminalMeta(TerminalMeta.ANDROID);
        mfaEnableParams.setTerminalBindParams(terminalBindParam);
        return mfaEnableParams;
    }

    private final TerminalParams d3(String str, String str2) {
        TerminalParams terminalParams = new TerminalParams();
        terminalParams.setCloudUserName(str);
        terminalParams.setCloudPassword(str2);
        terminalParams.setAppType(this.mAccountContext.i().d());
        terminalParams.setTerminalUUID(this.mAccountContext.i().v());
        return terminalParams;
    }

    /* access modifiers changed from: private */
    public static final Boolean f3(TcMFAIntegratedRepository tcMFAIntegratedRepository) {
        kotlin.jvm.internal.f0.p(tcMFAIntegratedRepository, "this$0");
        boolean z10 = true;
        if (tcMFAIntegratedRepository.mAccountContext.d().getRiskDetected() != 1) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    /* access modifiers changed from: private */
    public static final boolean g3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final MFAInfoBean h3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (MFAInfoBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void i3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public static final String j3() {
        return f43640i.b();
    }

    @NotNull
    public static final String k3() {
        return f43640i.d();
    }

    @NotNull
    public static final String l3() {
        return f43640i.f();
    }

    @NotNull
    public static final String m3() {
        return f43640i.h();
    }

    /* access modifiers changed from: private */
    public static final e0 o3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 p3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final MultiVersionConfigResult q3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (MultiVersionConfigResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 r3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean s3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean t3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final e0 u3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean v3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final e0 w3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Boolean x3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    public final void A3(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        MFAInfoBean mFAInfoBean;
        MFAInfoBean mFAInfoBean2;
        MFAInfoBean mFAInfoBean3;
        if (this.f43650f == null) {
            this.f43650f = new MFAInfoBean(true, true, 0);
        }
        if (!(bool == null || (mFAInfoBean3 = this.f43650f) == null)) {
            mFAInfoBean3.setFirstUpdateMfa(false);
        }
        if (!(bool2 == null || (mFAInfoBean2 = this.f43650f) == null)) {
            mFAInfoBean2.setFirstAccountRisk(false);
        }
        if (!(bool3 == null || (mFAInfoBean = this.f43650f) == null)) {
            mFAInfoBean.setCloseRiskCardCount(mFAInfoBean.getCloseRiskCardCount() + 1);
        }
        t2(f43643l, b.a().z(this.f43650f));
    }

    @NotNull
    public io.reactivex.a B(@Nullable String str, @Nullable String str2, @Nullable List<Integer> list, @Nullable String str3) {
        io.reactivex.a ignoreElements = this.f43646b.w(this.mAccountContext.g(), c3(str, str2, str3, list)).doOnComplete(new o0(this)).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.enab…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a B0(@Nullable String str, @Nullable String str2, int i10, @Nullable String str3) {
        MfaDisableParams mfaDisableParams = new MfaDisableParams();
        mfaDisableParams.setCloudUserName(str);
        mfaDisableParams.setCloudPassword(str2);
        mfaDisableParams.setAppType(this.mAccountContext.i().d());
        mfaDisableParams.setMfaType(i10);
        MfaDisableParams.MfaParam mfaParam = new MfaDisableParams.MfaParam();
        mfaParam.setCode(str3);
        if (i10 == 2) {
            mfaParam.setTerminalUUID(this.mAccountContext.i().v());
        }
        mfaDisableParams.setMfaParams(mfaParam);
        io.reactivex.a ignoreElements = this.f43646b.d(this.mAccountContext.g(), mfaDisableParams).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.secu… params).ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public z<MultiVersionConfigResult> F1(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4) {
        MultiVersionConfigParams multiVersionConfigParams = new MultiVersionConfigParams();
        multiVersionConfigParams.setAppType(str);
        multiVersionConfigParams.setOs(f43641j);
        multiVersionConfigParams.setGrayFieldType(str2);
        multiVersionConfigParams.setGrayFieldValue(str3);
        VersionConfigBean versionConfigBean = new VersionConfigBean();
        versionConfigBean.setType(f43642k);
        if (!(str4 == null || str4.length() == 0)) {
            versionConfigBean.setName(str4);
        }
        if (num != null) {
            versionConfigBean.setVersion(num.intValue());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(versionConfigBean);
        multiVersionConfigParams.setCurrentConfigs(arrayList);
        z<R> map = this.f43647c.g(this.mAccountContext.g(), multiVersionConfigParams).map(new u0(TcMFAIntegratedRepository$getMultiVersionConfig$4.f43655a));
        kotlin.jvm.internal.f0.o(map, "mWebServiceApi.getMultiV…map { obj -> obj.result }");
        return map;
    }

    @NotNull
    public z<CloudResult<MfaResult>> H() {
        z<CloudResult<MfaResult>> doOnNext = this.f43646b.e(this.mAccountContext.g()).doOnNext(new s0(new TcMFAIntegratedRepository$getMFAFeatureStatus$1(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun getMFAFeatu…    }\n            }\n    }");
        return doOnNext;
    }

    @NotNull
    public io.reactivex.a J(@Nullable String str, @Nullable String str2, @Nullable List<String> list) {
        TrustCandidateListParams trustCandidateListParams = new TrustCandidateListParams();
        trustCandidateListParams.setCloudUserName(str);
        trustCandidateListParams.setCloudPassword(str2);
        trustCandidateListParams.setTrustedTerminalList(list);
        trustCandidateListParams.setAppType(this.mAccountContext.i().d());
        trustCandidateListParams.setTerminalUUID(this.mAccountContext.i().v());
        io.reactivex.a ignoreElements = this.f43646b.i(this.mAccountContext.g(), trustCandidateListParams).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.trus…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a J0(@Nullable List<String> list) {
        TerminalListParams terminalListParams = new TerminalListParams();
        terminalListParams.setTerminalList(list);
        io.reactivex.a ignoreElements = this.f43646b.b(this.mAccountContext.g(), terminalListParams).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.remo…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a N0(@Nullable String str, @Nullable String str2) {
        io.reactivex.a ignoreElements = this.f43646b.o(this.mAccountContext.g(), d3(str, str2)).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.getP…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public z<MFAInfoBean> N1() {
        z<MFAInfoBean> map = z.fromCallable(new p0(this)).filter(new q0(TcMFAIntegratedRepository$getAccountRiskInfo$2.f43654a)).map(new r0(new TcMFAIntegratedRepository$getAccountRiskInfo$3(this)));
        kotlin.jvm.internal.f0.o(map, "override fun getAccountR…oBean\n            }\n    }");
        return map;
    }

    @NotNull
    public LiveData<Boolean> Q1() {
        return this.f43651g;
    }

    @NotNull
    public z<CloudResult<CheckOldMFAEmailResult>> S(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        z<CloudResult<CheckOldMFAEmailResult>> x10 = this.f43646b.x(this.mAccountContext.g(), new CheckOldMfaEmailParams(str, str2, this.mAccountContext.i().d(), str3, this.mAccountContext.i().v()));
        kotlin.jvm.internal.f0.o(x10, "mMultiFactorAuthApi.chec…ServerUrlNonNull, params)");
        return x10;
    }

    @NotNull
    public io.reactivex.a U0(@Nullable String str, @Nullable String str2) {
        io.reactivex.a ignoreElements = this.f43646b.h(this.mAccountContext.g(), new GetNewMfaEmailCodeParams(str, this.mAccountContext.i().d(), str2, this.mAccountContext.i().v(), this.mAccountContext.i().o())).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.getN… params).ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a W0(@Nullable List<String> list) {
        TrustedTerminalRemoveParams trustedTerminalRemoveParams = new TrustedTerminalRemoveParams();
        trustedTerminalRemoveParams.setTerminalList(list);
        trustedTerminalRemoveParams.setTerminalUUID(this.mAccountContext.i().v());
        io.reactivex.a ignoreElements = this.f43646b.u(this.mAccountContext.g(), trustedTerminalRemoveParams).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.remo…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public z<CloudResult<CandidateTerminalInfoResult>> X0(@Nullable String str, @Nullable String str2) {
        z<CloudResult<CandidateTerminalInfoResult>> g10 = this.f43646b.g(this.mAccountContext.g(), d3(str, str2));
        kotlin.jvm.internal.f0.o(g10, "mMultiFactorAuthApi.getC…ServerUrlNonNull, params)");
        return g10;
    }

    @NotNull
    public final LiveData<Boolean> e3() {
        return this.f43652h;
    }

    @NotNull
    public io.reactivex.a g0(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ChangeMfaEmailParams changeMfaEmailParams = new ChangeMfaEmailParams();
        changeMfaEmailParams.setMfaEmailChangeID(str);
        changeMfaEmailParams.setNewMfaEmail(str2);
        changeMfaEmailParams.setAppType(this.mAccountContext.i().d());
        changeMfaEmailParams.setCode(str3);
        changeMfaEmailParams.setTerminalUUID(this.mAccountContext.i().v());
        io.reactivex.a ignoreElements = this.f43646b.k(this.mAccountContext.g(), changeMfaEmailParams).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.chan… params).ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public z<CloudResult<TerminalInfoListByPageResult>> h0(int i10, int i11, @Nullable String str) {
        TerminalInfoListByPageParams terminalInfoListByPageParams = new TerminalInfoListByPageParams();
        terminalInfoListByPageParams.setIndex(i10);
        terminalInfoListByPageParams.setLimit(Math.min(i11, 20));
        terminalInfoListByPageParams.setQueryType(str);
        z<CloudResult<TerminalInfoListByPageResult>> v10 = this.f43646b.v(this.mAccountContext.g(), terminalInfoListByPageParams);
        kotlin.jvm.internal.f0.o(v10, "mMultiFactorAuthApi.getT…ServerUrlNonNull, params)");
        return v10;
    }

    @Nullable
    public final String n3() {
        return this.f43648d;
    }

    @NotNull
    public z<Boolean> r() {
        z<Boolean> map = p2(f43643l, b.a().z(new MFAInfoBean(true, true, 0))).map(new y0(new TcMFAIntegratedRepository$isFirstUpdateMfa$1(this))).filter(new z0(TcMFAIntegratedRepository$isFirstUpdateMfa$2.f43656a)).flatMap(new a1(new TcMFAIntegratedRepository$isFirstUpdateMfa$3(this))).filter(new b1(TcMFAIntegratedRepository$isFirstUpdateMfa$4.f43657a)).flatMap(new c1(new TcMFAIntegratedRepository$isFirstUpdateMfa$5(this))).map(new d1(TcMFAIntegratedRepository$isFirstUpdateMfa$6.f43658a));
        kotlin.jvm.internal.f0.o(map, "override fun isFirstUpda…reEnabled\n        }\n    }");
        return map;
    }

    @NotNull
    public io.reactivex.a r1(@Nullable String str, @Nullable String str2) {
        TerminalParams d32 = d3(str, str2);
        d32.setLocale(this.mAccountContext.i().o());
        io.reactivex.a ignoreElements = this.f43646b.t(this.mAccountContext.g(), d32).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.getE…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a v(@Nullable String str, @Nullable String str2) {
        TerminalParams d32 = d3(str, str2);
        d32.setLocale(this.mAccountContext.i().o());
        io.reactivex.a ignoreElements = this.f43646b.r(this.mAccountContext.g(), d32).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.getE…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a w(@Nullable String str, @Nullable String str2) {
        TerminalParams d32 = d3(str, str2);
        d32.setLocale(this.mAccountContext.i().o());
        io.reactivex.a ignoreElements = this.f43646b.p(this.mAccountContext.g(), d32).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.getO… params).ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public z<Boolean> y(@Nullable String str) {
        z<Boolean> flatMap = r2(f43644m, b.a().z(new MFAStatusBean(0, "", true))).flatMap(new v0(new TcMFAIntegratedRepository$getMultiVersionConfig$1(this, str))).flatMap(new w0(new TcMFAIntegratedRepository$getMultiVersionConfig$2(this))).flatMap(new x0(new TcMFAIntegratedRepository$getMultiVersionConfig$3(this)));
        kotlin.jvm.internal.f0.o(flatMap, "override fun getMultiVer…Rollback)\n        }\n    }");
        return flatMap;
    }

    @NotNull
    public io.reactivex.a y1(@Nullable String str, @Nullable String str2) {
        TerminalParams d32 = d3(str, str2);
        d32.setLocale(this.mAccountContext.i().o());
        io.reactivex.a ignoreElements = this.f43646b.a(this.mAccountContext.g(), d32).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mMultiFactorAuthApi.getE…        .ignoreElements()");
        return ignoreElements;
    }

    public final void y3(@Nullable String str) {
        this.f43648d = str;
    }

    public final void z3(@Nullable Boolean bool) {
        this.f43651g.n(bool);
    }
}
