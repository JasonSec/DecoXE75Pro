package com.tplink.tpm5.component.quicksetup.viewmodel.ap;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupSetResult;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanAssignedType;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6LanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv6WanBean;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.ComponentExtraInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DialType;
import com.tplink.tpm5.component.quicksetup.repository.bo.DsLiteType;
import com.tplink.tpm5.component.quicksetup.repository.bo.DsLiteTypeAftr;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsCloudAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDateTimeBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIpInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsTssReDeviceInfo;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.EponymousParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsMasterParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.EponymousResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsWifiStatusResult;
import com.tplink.tpm5.component.quicksetup.repository.c;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.netty.util.internal.StringUtil;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import mb.d;
import yf.e;

public class k0 extends a {
    public static final int V1 = 300;

    /* renamed from: b1  reason: collision with root package name */
    public static final int f78593b1 = 0;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f78594b2 = 60;

    /* renamed from: i1  reason: collision with root package name */
    public static final int f78595i1 = 1;

    /* renamed from: i2  reason: collision with root package name */
    private static final long f78596i2 = 27000;

    /* renamed from: v1  reason: collision with root package name */
    public static final int f78597v1 = 2;

    /* renamed from: v2  reason: collision with root package name */
    private static final long f78598v2 = 1000;

    /* renamed from: w2  reason: collision with root package name */
    private static final long f78599w2 = 3;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f78600x1 = 3;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f78601y1 = 180;
    private QsNickNameBean A;
    private QsDslWanBean B;
    private QsWanBean C;
    private QsIspBean D;
    private QsVlanBean E;
    private QsMacCloneBean F;
    private QsDateTimeBean G;
    private QsWirelessBean H;
    private boolean I;
    private AutoUpdateBean J;
    private MeshInfoBean K;
    private boolean L = false;
    private boolean M = false;
    private ConfigBackupSetResult P;
    private boolean Q = false;
    private c S;
    private final io.reactivex.disposables.a W = new io.reactivex.disposables.a();
    private final SingleLiveEvent2<Integer> X = new SingleLiveEvent2<>();
    private final SingleLiveEvent2<Integer> Y = new SingleLiveEvent2<>();
    private final SingleLiveEvent2<k<QsMasterResult>> Z = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private Integer f78602g;

    /* renamed from: h  reason: collision with root package name */
    private Integer f78603h;

    /* renamed from: i  reason: collision with root package name */
    private int f78604i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f78605j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f78606k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f78607l;

    /* renamed from: m  reason: collision with root package name */
    private String f78608m = null;

    /* renamed from: n  reason: collision with root package name */
    private boolean f78609n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f78610o;

    /* renamed from: p  reason: collision with root package name */
    private int f78611p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f78612q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f78613r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f78614s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f78615t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f78616u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f78617v;

    /* renamed from: w  reason: collision with root package name */
    private String f78618w;

    /* renamed from: x  reason: collision with root package name */
    private EnumOperationMode f78619x;

    /* renamed from: y  reason: collision with root package name */
    private CpeProfileBean f78620y;

    /* renamed from: z  reason: collision with root package name */
    private Integer f78621z;

    public k0(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
        if (meshOnboardingCriteria != null) {
            this.f78619x = meshOnboardingCriteria.getAppOnboardingMode();
            MeshInfoBean meshInfoBean = meshOnboardingCriteria.getMeshInfoBean();
            this.K = meshInfoBean;
            if (!(meshInfoBean == null || meshInfoBean.getNegotiationResult() == null)) {
                U(this.K);
            }
            this.A = meshOnboardingCriteria.getNickNameBean();
            this.C = meshOnboardingCriteria.getWanBean();
            this.D = meshOnboardingCriteria.getWanIspBean();
            this.E = meshOnboardingCriteria.getVlanBean();
            this.F = meshOnboardingCriteria.getMacCloneBean();
            this.f78620y = meshOnboardingCriteria.getCpeWan();
            this.B = meshOnboardingCriteria.getDslWan();
            if (meshOnboardingCriteria.isTssSyncGatewayConfigSetup() && meshOnboardingCriteria.getTssWirelessInfo() != null) {
                QsWirelessBean tssWirelessInfo = meshOnboardingCriteria.getTssWirelessInfo();
                u(tssWirelessInfo.getSsid(), tssWirelessInfo.getPassword(), tssWirelessInfo.getSsidMlo(), tssWirelessInfo.getPasswordMlo(), tssWirelessInfo.getSsid6g(), tssWirelessInfo.getPassword6g());
            }
            this.L = meshOnboardingCriteria.isConfigImport();
            this.M = meshOnboardingCriteria.isAppLocalConfigImport();
            this.P = meshOnboardingCriteria.getConfigBackupBean();
        }
    }

    private AutoUpdateBean C() {
        AutoUpdateBean autoUpdateBean = new AutoUpdateBean();
        autoUpdateBean.setEnableAutoUpdate(Boolean.TRUE);
        autoUpdateBean.setTimeBegin(180);
        autoUpdateBean.setTimeEnd(300);
        return autoUpdateBean;
    }

    private EponymousResult F() {
        c cVar = this.S;
        if (cVar == null) {
            return null;
        }
        return cVar.m();
    }

    private void J0(QsMasterResult qsMasterResult, QsWirelessBean qsWirelessBean) {
        if (this.f78612q && this.K.getWirelessVersion() < 1) {
            qsWirelessBean = new QsWirelessBean(this.K.getExtraInfoBean().getSsid(), this.K.getExtraInfoBean().getPassword());
        }
        qsMasterResult.setWireless(qsWirelessBean);
        this.Z.n(k.m(qsMasterResult));
    }

    private QsMasterParams K() {
        QsMasterParams qsMasterParams = new QsMasterParams();
        QsCloudAccountBean z10 = z(this.f78604i >= 3);
        QsDateTimeBean qsDateTimeBean = this.G;
        if (qsDateTimeBean == null) {
            this.G = B();
        } else {
            qsDateTimeBean.setTime(System.currentTimeMillis() / 1000);
        }
        qsMasterParams.setCloudAccount(z10);
        qsMasterParams.setDateTime(this.G);
        qsMasterParams.setAutoUpdate(this.J);
        qsMasterParams.setWireless(this.H);
        qsMasterParams.setConfigImport(Boolean.TRUE);
        qsMasterParams.setEnableAutoBackup(Boolean.valueOf(this.Q));
        return qsMasterParams;
    }

    private QsMasterParams L() {
        QsWanIPv6Bean qsWanIPv6Bean;
        QsCloudAccountBean z10 = z(this.f78604i >= 3);
        QsDateTimeBean qsDateTimeBean = this.G;
        if (qsDateTimeBean == null) {
            this.G = B();
        } else {
            qsDateTimeBean.setTime(System.currentTimeMillis() / 1000);
        }
        QsVlanBean qsVlanBean = new QsVlanBean();
        qsVlanBean.setEnable(false);
        Boolean bool = Boolean.FALSE;
        qsVlanBean.setIptvEnable(bool);
        QsMacCloneBean qsMacCloneBean = new QsMacCloneBean();
        qsMacCloneBean.setEnable(false);
        QsWanBean qsWanBean = this.C;
        if (qsWanBean != null) {
            qsWanBean.setVlan(this.E);
            this.C.setMacClone(this.F);
        }
        QsWanBean qsWanBean2 = new QsWanBean();
        if (!f0() || this.P.getIpv6() == null) {
            qsWanIPv6Bean = null;
        } else {
            qsWanIPv6Bean = new QsWanIPv6Bean();
            qsWanIPv6Bean.setEnableIpv6(Boolean.valueOf(this.P.getIpv6().isEnableIPv6()));
            if (this.P.getIpv6().isEnableIPv6()) {
                r(qsWanIPv6Bean, this.P.getIpv6().getIPv6WanBean(), this.P.getIpv6().getIPv6LanBean());
            }
        }
        qsWanBean2.setVlan(qsVlanBean);
        qsWanBean2.setMacClone(qsMacCloneBean);
        qsWanBean2.setIpv6(qsWanIPv6Bean);
        if (this.P.getIpv4() == null || this.P.getIpv4().getIPv4WanBean() == null) {
            qsWanBean2.setDialType("dynamic_ip");
            qsWanBean2.setEnableAutoDns(Boolean.TRUE);
        } else {
            q(qsWanBean2, this.P.getIpv4().getIPv4WanBean());
        }
        QsMasterParams qsMasterParams = new QsMasterParams(qsWanBean2, this.f78621z, this.A, this.H, z10, this.G, this.J, (this.f78613r || this.f78614s) ? Locale.getDefault().getCountry() : null, A());
        if (this.P.getIsp() != null) {
            qsMasterParams.setIsp(this.P.getIsp());
        }
        if (this.f78617v) {
            AccountRegionBean accountRegionBean = new AccountRegionBean();
            accountRegionBean.setAccount(x());
            accountRegionBean.setPhone(P());
            qsMasterParams.setRegion(accountRegionBean);
        }
        qsMasterParams.setConfigImport((Boolean) null);
        if (this.f78607l) {
            qsMasterParams.setConfigImport(bool);
            qsMasterParams.setEnableAutoBackup(Boolean.valueOf(this.Q));
        } else {
            qsMasterParams.setConfigImport((Boolean) null);
        }
        return qsMasterParams;
    }

    private void N0(QsWanBean qsWanBean) {
        int i10;
        String str;
        String dialType = qsWanBean.getDialType();
        if (DialType.DS_LITE_TRANSIX.equals(dialType)) {
            qsWanBean.setDialType("dslite");
            qsWanBean.setAftrType("manual");
            qsWanBean.setDsliteType(DsLiteType.TRANSIX);
            str = DsLiteTypeAftr.TRANSIX_AFTR;
        } else if (DialType.DS_LITE_XPASS.equals(dialType)) {
            qsWanBean.setDialType("dslite");
            qsWanBean.setAftrType("manual");
            qsWanBean.setDsliteType(DsLiteType.XPASS);
            str = DsLiteTypeAftr.XPASS_AFTR;
        } else if (DialType.DS_LITE_V6_CONNECT.equals(dialType)) {
            qsWanBean.setDialType("dslite");
            qsWanBean.setAftrType("manual");
            qsWanBean.setDsliteType(DsLiteType.V6_CONNECT);
            str = DsLiteTypeAftr.V6_CONNECT_AFTR;
        } else if (DialType.DS_LITE_OTHER.equals(dialType)) {
            qsWanBean.setDialType("dslite");
            qsWanBean.setDsliteType("other");
            return;
        } else {
            if (DialType.MAP_E_V6_PLUS.equals(dialType)) {
                qsWanBean.setDialType("v6_plus");
                i10 = 1;
            } else if (DialType.MAP_E_IPV6_OPTION.equals(dialType)) {
                qsWanBean.setDialType("v6_plus");
                i10 = 2;
            } else if (DialType.MAP_E_OCN.equals(dialType)) {
                qsWanBean.setDialType("ocn");
                return;
            } else {
                return;
            }
            qsWanBean.setCarrier(Integer.valueOf(i10));
            return;
        }
        qsWanBean.setAftrName(str);
    }

    private String P() {
        RegionCode region = RegionCode.getRegion(getApplication());
        String regionCode = region == null ? null : region.getRegionCode();
        return regionCode == null ? Locale.getDefault().getCountry() : regionCode;
    }

    private QsMasterParams R() {
        if (!this.L) {
            QsMasterParams w10 = w();
            if (this.f78607l) {
                w10.setEnableAutoBackup(Boolean.FALSE);
            }
            return w10;
        } else if (this.M) {
            return L();
        } else {
            if (!this.f78607l) {
                return null;
            }
            return K();
        }
    }

    private void U(MeshInfoBean meshInfoBean) {
        this.f78604i = meshInfoBean.getOnBoardingVersion();
        this.f78606k = meshInfoBean.isEnableAutoUpdate();
        this.f78607l = meshInfoBean.isConfigBackupSupport();
        ComponentExtraInfoBean extraInfo = meshInfoBean.getNegotiationResult().getExtraInfo();
        if (extraInfo != null) {
            this.f78605j = extraInfo.isRequireStrongPassword();
            boolean isIspStrongPsw = extraInfo.isIspStrongPsw();
            this.f78609n = isIspStrongPsw;
            if (this.f78605j && isIspStrongPsw) {
                this.f78602g = Integer.valueOf(extraInfo.getWirelessSpec().getPswRequisite().getMinDigits());
                this.f78603h = Integer.valueOf(extraInfo.getWirelessSpec().getPswRequisite().getMaxDigits());
                this.f78608m = extraInfo.getWirelessSpec().getPswValidRegx();
            }
            OnboardingDeviceModel fromModel = OnboardingDeviceModel.fromModel(extraInfo.getDeviceModel());
            this.f78618w = fromModel == null ? extraInfo.getDeviceModel() : fromModel.getModel();
        }
        this.f78613r = meshInfoBean.isTelephonySupport();
        this.f78614s = meshInfoBean.isDectSupport();
        this.f78615t = meshInfoBean.isWirelessMloSupport();
        this.f78616u = meshInfoBean.isWirelessBand6gSupport();
        this.f78617v = meshInfoBean.isRegionSupport();
        this.f78611p = meshInfoBean.getWirelessVersion();
        boolean z10 = false;
        boolean z11 = meshInfoBean.isIspOnBoarding() && this.f78619x == EnumOperationMode.MODE_ROUTER;
        this.f78612q = z11;
        if (z11) {
            if (this.f78611p < 1) {
                z10 = true;
            }
            this.f78610o = z10;
        }
    }

    private boolean Z() {
        MeshInfoBean meshInfoBean = this.K;
        return meshInfoBean != null && meshInfoBean.getDsLiteVersion() > 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(b bVar) throws Exception {
        this.Y.n(3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(boolean z10, EponymousResult eponymousResult) throws Exception {
        if (eponymousResult != null ? eponymousResult.isExist() : false) {
            this.Y.n(2);
            return;
        }
        this.f78610o = true;
        this.Y.n(0);
        if (z10) {
            D0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        this.Y.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(QsMasterResult qsMasterResult) throws Exception {
        J0(qsMasterResult, this.H);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(Throwable th2) throws Exception {
        this.Z.n(k.a(null, (Throwable) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(QsMasterResult qsMasterResult) throws Exception {
        J0(qsMasterResult, this.H);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(Throwable th2) throws Exception {
        this.Z.n(k.a(null, (Throwable) null));
    }

    private void q(QsWanBean qsWanBean, IPv4WanBean iPv4WanBean) {
        if (iPv4WanBean.getWanConnectType() != null) {
            qsWanBean.setDialType(gj.a.L(iPv4WanBean.getWanConnectType()));
            String dialType = qsWanBean.getDialType();
            dialType.hashCode();
            char c10 = 65535;
            switch (dialType.hashCode()) {
                case -2081758056:
                    if (dialType.equals("static_ip")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1322525251:
                    if (dialType.equals("dslite")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1011595271:
                    if (dialType.equals("v6_plus")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -520995594:
                    if (dialType.equals(DialType.DS_LITE_TRANSIX)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -285428441:
                    if (dialType.equals("dynamic_ip")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 109850:
                    if (dialType.equals("ocn")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 3269186:
                    if (dialType.equals("l2tp")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 3447932:
                    if (dialType.equals("pptp")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 106882118:
                    if (dialType.equals("pppoe")) {
                        c10 = 8;
                        break;
                    }
                    break;
                case 313284348:
                    if (dialType.equals(DialType.MAP_E_V6_PLUS)) {
                        c10 = 9;
                        break;
                    }
                    break;
                case 1238769324:
                    if (dialType.equals(DialType.DS_LITE_V6_CONNECT)) {
                        c10 = 10;
                        break;
                    }
                    break;
                case 1242019229:
                    if (dialType.equals(DialType.MAP_E_OCN)) {
                        c10 = 11;
                        break;
                    }
                    break;
                case 1496580591:
                    if (dialType.equals(DialType.DS_LITE_OTHER)) {
                        c10 = 12;
                        break;
                    }
                    break;
                case 1504766824:
                    if (dialType.equals(DialType.DS_LITE_XPASS)) {
                        c10 = StringUtil.CARRIAGE_RETURN;
                        break;
                    }
                    break;
                case 2125908816:
                    if (dialType.equals(DialType.MAP_E_IPV6_OPTION)) {
                        c10 = 14;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    qsWanBean.setEnableAutoDns(Boolean.FALSE);
                    qsWanBean.setIpInfo(new QsIpInfoBean(iPv4WanBean.getIpInfoBean()));
                    return;
                case 1:
                case 12:
                    qsWanBean.setEnableAutoDns(Boolean.TRUE);
                    if (Z()) {
                        qsWanBean.setAftrType(iPv4WanBean.getAftrType());
                    }
                    if (!Z() || !"auto".equals(qsWanBean.getAftrType())) {
                        qsWanBean.setAftrName(iPv4WanBean.getAftrName());
                        qsWanBean.setDsliteType(iPv4WanBean.getDsliteType());
                        return;
                    }
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 9:
                case 10:
                case 11:
                case 13:
                case 14:
                    qsWanBean.setEnableAutoDns(Boolean.valueOf("dynamic_ip".equals(qsWanBean.getDialType())));
                    qsWanBean.setCarrier(iPv4WanBean.getCarrier());
                    return;
                case 6:
                case 7:
                    if (EnumWanConnectType.STATIC_IP.equals(iPv4WanBean.getSecondaryConnection())) {
                        qsWanBean.setEnableAutoDns(Boolean.FALSE);
                        qsWanBean.setUserInfo(new QsIpAccountBean(iPv4WanBean.getUserInfoBean()));
                        qsWanBean.setSecondaryConnection("static_ip");
                        qsWanBean.setConnectionInfo(new QsIpInfoBean(iPv4WanBean.getConnectionInfo()));
                        return;
                    }
                    qsWanBean.setEnableAutoDns(Boolean.TRUE);
                    qsWanBean.setUserInfo(new QsIpAccountBean(iPv4WanBean.getUserInfoBean()));
                    qsWanBean.setSecondaryConnection("dynamic_ip");
                    return;
                case 8:
                    qsWanBean.setEnableAutoDns(Boolean.TRUE);
                    qsWanBean.setUserInfo(new QsIpAccountBean(iPv4WanBean.getUserInfoBean()));
                    if (h0()) {
                        qsWanBean.setServiceInfoBean(iPv4WanBean.getServiceInfoBean());
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(QsMasterResult qsMasterResult) throws Exception {
        J0(qsMasterResult, this.H);
    }

    private void r(QsWanIPv6Bean qsWanIPv6Bean, IPv6WanBean iPv6WanBean, IPv6LanBean iPv6LanBean) {
        if (iPv6WanBean != null) {
            qsWanIPv6Bean.setDialType(gj.a.L(iPv6WanBean.getWanConnectType()));
            qsWanIPv6Bean.setEnablePrefixDelegation(iPv6WanBean.getEnablePrefixDelegation());
            qsWanIPv6Bean.setAddressType(iPv6WanBean.getAddressType());
            qsWanIPv6Bean.setIpInfoBean(iPv6WanBean.getIpInfoBean());
            qsWanIPv6Bean.setUserInfoBean(iPv6WanBean.getUserInfoBean());
            qsWanIPv6Bean.setServiceInfoBean(iPv6WanBean.getServiceInfoBean());
            qsWanIPv6Bean.setEnableAutoDNS(iPv6WanBean.getEnableAutoDNS());
            qsWanIPv6Bean.setEnableShareIPv4UserInfo(iPv6WanBean.getEnableShareIPv4UserInfo());
            qsWanIPv6Bean.setLanAssignedType(iPv6LanBean != null ? iPv6LanBean.getAssignedType() : EnumWanAssignedType.ND_PROXY);
            return;
        }
        qsWanIPv6Bean.setEnableIpv6(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(Throwable th2) throws Exception {
        this.Z.n(k.a(null, (Throwable) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(QsMasterResult qsMasterResult) throws Exception {
        J0(qsMasterResult, this.H);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(Throwable th2) throws Exception {
        SingleLiveEvent2<k<QsMasterResult>> singleLiveEvent2 = this.Z;
        if (!this.L || this.M || !this.f78607l) {
            th2 = null;
        }
        singleLiveEvent2.n(k.a(null, th2));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean u0(long j10, QsWifiStatusResult qsWifiStatusResult) throws Exception {
        if (qsWifiStatusResult.isState()) {
            throw new AppException(0);
        } else if (qsWifiStatusResult.getErrorCode() != 1 && System.currentTimeMillis() - j10 <= ((long) qsWifiStatusResult.getWaitingTime()) * 1000) {
            return Boolean.FALSE;
        } else {
            throw new AppException(qsWifiStatusResult.getErrorCode(), qsWifiStatusResult.getErrorMsg());
        }
    }

    @NonNull
    private QsMasterParams w() {
        QsMasterParams qsMasterParams;
        QsCloudAccountBean z10 = z(this.f78604i >= 3);
        QsDateTimeBean qsDateTimeBean = this.G;
        if (qsDateTimeBean == null) {
            this.G = B();
        } else {
            qsDateTimeBean.setTime(System.currentTimeMillis() / 1000);
        }
        QsWanBean qsWanBean = null;
        String country = (this.f78613r || this.f78614s) ? Locale.getDefault().getCountry() : null;
        Boolean A2 = A();
        EnumOperationMode enumOperationMode = this.f78619x;
        if (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) {
            qsMasterParams = new QsMasterParams(this.f78620y, this.A, this.H, z10, this.G, this.J, enumOperationMode, A2);
        } else if (enumOperationMode == EnumOperationMode.MODE_DSL_MODEM) {
            qsMasterParams = new QsMasterParams(this.B, this.A, this.H, z10, this.G, this.J, enumOperationMode, country, A2);
        } else if (enumOperationMode == EnumOperationMode.MODE_AP) {
            qsMasterParams = new QsMasterParams(this.A, this.H, z10, this.G, this.J, enumOperationMode, country, A2);
        } else {
            QsWanBean qsWanBean2 = this.C;
            if (qsWanBean2 != null) {
                qsWanBean2.setVlan(this.E);
                this.C.setMacClone(this.F);
            }
            QsWanBean qsWanBean3 = this.C;
            if (qsWanBean3 != null) {
                qsWanBean = (QsWanBean) com.tplink.libtputility.serialize.a.a(qsWanBean3);
            }
            if (qsWanBean != null) {
                N0(qsWanBean);
            }
            qsMasterParams = new QsMasterParams(qsWanBean, this.f78621z, this.A, this.H, z10, this.G, this.J, country, A2);
            QsIspBean qsIspBean = this.D;
            if (qsIspBean != null) {
                qsMasterParams.setIsp(qsIspBean);
            }
            if (this.f78617v) {
                AccountRegionBean accountRegionBean = new AccountRegionBean();
                accountRegionBean.setAccount(x());
                accountRegionBean.setPhone(P());
                qsMasterParams.setRegion(accountRegionBean);
            }
        }
        if (this.K.isAfcSupport()) {
            qsMasterParams.setAfcEnable(Boolean.valueOf(this.I));
        }
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        if (!(meshOnboardingCriteria == null || meshOnboardingCriteria.getTssReDeviceList() == null)) {
            ArrayList arrayList = new ArrayList();
            for (DiscoveredDeviceAliasBean next : this.f78671f.getTssReDeviceList()) {
                arrayList.add(new QsTssReDeviceInfo(next.getMac(), next.getNickname()));
            }
            qsMasterParams.setDeviceList(arrayList);
        }
        if (this.f78607l) {
            qsMasterParams.setEnableAutoBackup(Boolean.valueOf(this.Q));
        }
        return qsMasterParams;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(Throwable th2) throws Exception {
        if (th2 instanceof AppException) {
            this.X.n(Integer.valueOf(((AppException) th2).getErrCode()));
        } else {
            this.X.n(Integer.valueOf(s.a.f56523d));
        }
    }

    private String x() {
        d dVar = this.f60392b;
        String str = null;
        String countryCode = (dVar == null || dVar.d() == null || this.f60392b.d().getCountryCode() == null) ? null : this.f60392b.d().getCountryCode();
        if (countryCode != null) {
            return countryCode;
        }
        RegionCode fromSymbol = RegionCode.fromSymbol(AppDataStoreDAO.A().W());
        if (fromSymbol != null) {
            str = fromSymbol.getRegionCode();
        }
        return str;
    }

    public Boolean A() {
        if (!this.K.isDataAnalysisEnableSupport()) {
            return null;
        }
        return Boolean.valueOf(this.S.l());
    }

    public void A0(ConfigBackupSetResult configBackupSetResult) {
        this.P = configBackupSetResult;
    }

    public QsDateTimeBean B() {
        TimeZone timeZone = TimeZone.getDefault();
        return new QsDateTimeBean(System.currentTimeMillis() / 1000, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
    }

    public void B0(boolean z10) {
        this.L = z10;
    }

    public void C0(EponymousParams eponymousParams, boolean z10) {
        c cVar = this.S;
        if (cVar == null) {
            this.Y.n(1);
        } else {
            cVar.A(eponymousParams).doOnSubscribe(new c0(this)).doOnNext(new d0(this, z10)).doOnError(new e0(this)).subscribe();
        }
    }

    public long D() {
        OnboardingDeviceModel onboardingDeviceModel = this.f78670e;
        return onboardingDeviceModel == null ? f78596i2 : onboardingDeviceModel.getCreateNetworkDelayTime();
    }

    public void D0() {
        EnumOperationMode enumOperationMode = this.f78619x;
        if (enumOperationMode == EnumOperationMode.MODE_MOBILE_5G || enumOperationMode == EnumOperationMode.MODE_LTE) {
            H0();
        } else if (enumOperationMode == EnumOperationMode.MODE_DSL_MODEM) {
            I0();
        } else if (enumOperationMode == EnumOperationMode.MODE_AP) {
            G0();
        } else {
            K0();
        }
    }

    public LiveData<Integer> E() {
        return this.X;
    }

    public void E0() {
        if (this.f78604i < 2 || this.f78610o) {
            D0();
        } else {
            v(true);
        }
    }

    public void F0(QsNickNameBean qsNickNameBean) {
        this.A = qsNickNameBean;
    }

    public LiveData<Integer> G() {
        return this.Y;
    }

    public void G0() {
        c cVar = this.S;
        if (cVar == null) {
            this.Z.n(k.a(null, (Throwable) null));
        } else {
            cVar.C(w(), 60).doOnNext(new x(this)).doOnError(new y(this)).subscribe();
        }
    }

    public String H() {
        int i10;
        Application application;
        boolean z10 = this.f78605j;
        if (!z10 || !this.f78609n) {
            if (z10) {
                application = getApplication();
                i10 = R.string.wireless_psw_length_isp_too_short_tip;
            } else {
                application = getApplication();
                i10 = R.string.wireless_psw_length_too_short;
            }
            return application.getString(i10);
        }
        return getApplication().getString(R.string.wireless_psw_length_isp_too_short_tip_strong, new Object[]{Integer.valueOf(N())});
    }

    public void H0() {
        c cVar = this.S;
        if (cVar == null) {
            this.Z.n(k.a(null, (Throwable) null));
        } else {
            cVar.C(w(), 60).doOnNext(new w(this)).doOnError(new b0(this)).subscribe();
        }
    }

    public String I() {
        return this.f78608m;
    }

    public void I0() {
        c cVar = this.S;
        if (cVar == null) {
            this.Z.n(k.a(null, (Throwable) null));
        } else {
            cVar.C(w(), 75).doOnNext(new z(this)).doOnError(new a0(this)).subscribe();
        }
    }

    public LiveData<k<QsMasterResult>> J() {
        return this.Z;
    }

    public void K0() {
        QsVlanBean qsVlanBean;
        if (this.S == null) {
            this.Z.n(k.a(null, (Throwable) null));
            return;
        }
        long j10 = OnboardingDeviceModel.fromModelOrDefault(this.f78618w).isHardwareConfigLow() ? 75 : 60;
        if (!(this.C == null || (qsVlanBean = this.E) == null || (!qsVlanBean.isEnable() && !this.E.isIptvEnable()))) {
            j10 += 15;
        }
        this.S.C(R(), j10).doOnNext(new f0(this)).doOnError(new g0(this)).subscribe();
    }

    public void L0() {
        M0();
        if (this.S == null) {
            this.X.n(null);
            return;
        }
        this.W.b(this.S.u().map(new h0(System.currentTimeMillis())).repeatWhen(new i0()).doOnError(new j0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public int M(boolean z10, String str) {
        if (!this.f78605j || !this.f78609n) {
            return (!z10 && Pattern.compile("^([0-9a-fA-F])+$").matcher(str).matches()) ? 64 : 63;
        }
        Integer num = this.f78603h;
        if (num == null) {
            return 63;
        }
        return num.intValue();
    }

    public void M0() {
        this.W.e();
    }

    public int N() {
        boolean z10 = this.f78605j;
        if (!z10 || !this.f78609n) {
            return z10 ? 12 : 8;
        }
        Integer num = this.f78602g;
        if (num == null) {
            return 14;
        }
        return num.intValue();
    }

    public String O() {
        int i10;
        Application application;
        if (this.f78605j && this.f78609n) {
            return getApplication().getString(R.string.wireless_psw_length_isp_tip_strong, new Object[]{Integer.valueOf(N())});
        } else if (Y()) {
            return getApplication().getString(R.string.wireless_password_biazil_warning);
        } else {
            if (this.f78605j) {
                application = getApplication();
                i10 = R.string.wireless_password_isp_tip;
            } else {
                application = getApplication();
                i10 = R.string.wireless_password_recommend_set_new;
            }
            return application.getString(i10);
        }
    }

    public QsWirelessBean Q() {
        return this.H;
    }

    public int S() {
        return this.f78611p;
    }

    public void T(Integer num) {
        this.f78621z = num;
    }

    public void V(com.tplink.libtpnetwork.mesh.context.c cVar) {
        if (cVar != null) {
            this.S = (c) t.a(cVar, c.class);
        }
    }

    public boolean W() {
        if (!RegionCode.US.getRegionCode().equals(x())) {
            return false;
        }
        t(C(), TimeZone.getDefault());
        return true;
    }

    public boolean X() {
        return this.f78607l;
    }

    public boolean Y() {
        return ExtensionsKt.D(this.f60392b, getApplication());
    }

    public boolean a0() {
        return this.f78606k;
    }

    public boolean b0() {
        return this.f78612q;
    }

    public boolean c0() {
        return this.f78609n;
    }

    public boolean d0() {
        return ExtensionsKt.M(this.f60392b);
    }

    public boolean e0(QsMasterResult qsMasterResult) {
        return (EnumOperationMode.MODE_AP.equals(this.f78619x) || EnumOperationMode.MODE_ROUTER.equals(this.f78619x)) && qsMasterResult.getRebootTime() != null && qsMasterResult.getRebootTime().intValue() > 0;
    }

    public boolean f0() {
        MeshInfoBean meshInfoBean = this.K;
        return meshInfoBean != null && meshInfoBean.isQuickSetupIPv6Support();
    }

    public boolean g0() {
        return this.f78605j;
    }

    public boolean h0() {
        MeshInfoBean meshInfoBean = this.K;
        return meshInfoBean != null && meshInfoBean.getPppoeServiceVersion() > 0;
    }

    public boolean i0() {
        return this.K.isWifiStatusSupport();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        M0();
    }

    public void s(boolean z10) {
        this.Q = z10;
    }

    public void t(AutoUpdateBean autoUpdateBean, TimeZone timeZone) {
        this.J = autoUpdateBean;
        if (timeZone != null) {
            this.G = new QsDateTimeBean(System.currentTimeMillis() / 1000, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
        }
    }

    public void u(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.H == null) {
            this.H = new QsWirelessBean();
        }
        this.H.setSsid(str);
        this.H.setPassword(str2);
        if (this.f78615t) {
            this.H.setSsidMlo(str3);
            this.H.setPasswordMlo(str4);
            this.H.setSuggestBandMlo(Arrays.asList(new String[]{"band2", "band5", "band6"}));
        }
        if (this.f78616u) {
            this.H.setSsid6g(str5);
            this.H.setPassword6g(str6);
        }
    }

    public void v(boolean z10) {
        EponymousParams.UserNetworkBean userNetworkBean = new EponymousParams.UserNetworkBean();
        QsWirelessBean qsWirelessBean = this.H;
        if (qsWirelessBean != null) {
            userNetworkBean.setSsid(qsWirelessBean.getSsid());
        }
        EponymousParams eponymousParams = new EponymousParams(userNetworkBean);
        EponymousResult F2 = F();
        if (F2 != null && F2.isExist()) {
            eponymousParams.setEponymousNetwork(F2.getEponymousNetwork());
        }
        C0(eponymousParams, z10);
    }

    public void x0() {
        yf.b.m().k(new yf.a(e.F, null), 0);
        yf.b.m().k(new yf.a(e.G, null), 0);
        yf.b.m().k(new yf.a(e.H, null), 0);
    }

    public boolean y() {
        return this.Q;
    }

    public void y0(boolean z10) {
        this.I = z10;
    }

    public QsCloudAccountBean z(boolean z10) {
        return com.tplink.tpm5.component.quicksetup.view.common.d.a(this.f60392b.d(), z10);
    }

    public void z0(boolean z10) {
        this.M = z10;
    }
}
