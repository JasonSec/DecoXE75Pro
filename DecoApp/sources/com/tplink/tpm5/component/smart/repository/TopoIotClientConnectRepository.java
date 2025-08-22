package com.tplink.tpm5.component.smart.repository;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException;
import com.tplink.apps.data.iot.onboarding.model.e;
import com.tplink.apps.data.iot.onboarding.model.k;
import com.tplink.apps.data.iot.onboarding.model.o;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.DeviceType;
import com.tplink.apps.network.kasa.base.devices.TimeZoneInfo;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import com.tplink.apps.network.tapo.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupComponentBean;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupComponentExtraInfoBean;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupInfoResult;
import com.tplink.apps.network.tapo.repository.i;
import com.tplink.libtpnetwork.KasaNetwork.discovery.j;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.component.smart.iotonboarding.bean.IoTOnboardingDeviceSpecs;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import dagger.hilt.android.qualifiers.ApplicationContext;
import gm.l;
import io.reactivex.b0;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import jd.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import oa.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 62\u00020\u0001:\u0001DB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0007\u001a\u00020X\u0012\u0006\u0010\\\u001a\u00020Z¢\u0006\u0004\br\u0010sJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J@\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J.\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J\u0018\u0010\"\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\nH\u0002J\u0018\u0010#\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\nH\u0002J\u0010\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0002J\u0010\u0010(\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0002J\u0012\u0010)\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002J\u001a\u0010+\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010*\u001a\u00020\u0004H\u0002J&\u0010/\u001a\u00020&2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&\u0018\u00010,2\u0006\u0010.\u001a\u00020\u0004H\u0002J$\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0,2\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100H\u0002J\u0010\u00106\u001a\u00020\u00022\u0006\u00105\u001a\u000204H\u0016J\u0018\u00109\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\nH\u0016J\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\rH\u0016J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0006\u0010=\u001a\u00020<H\u0016J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\r2\u0006\u0010@\u001a\u00020?H\u0016J&\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\u0006\u00105\u001a\u00020C2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\u001e\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u00105\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0016J\u0010\u0010J\u001a\u00020I2\u0006\u0010=\u001a\u00020HH\u0016J\b\u0010K\u001a\u00020\u0002H\u0016J\b\u0010L\u001a\u00020\u0002H\u0016J\b\u0010M\u001a\u00020\u0004H\u0016J\b\u0010N\u001a\u00020\nH\u0016J&\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040P0\r2\b\u0010O\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016J\u0010\u0010R\u001a\u00020I2\u0006\u0010\t\u001a\u00020\u0004H\u0016J\u0016\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010T\u001a\u00020SH\u0016J\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010T\u001a\u00020VH\u0016R\u0014\u0010\u0007\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010YR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010[R\u001c\u0010_\u001a\n ]*\u0004\u0018\u00010\u00040\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u0010^R#\u0010d\u001a\n ]*\u0004\u0018\u00010`0`8BX\u0002¢\u0006\f\n\u0004\b;\u0010a\u001a\u0004\bb\u0010cR#\u0010h\u001a\n ]*\u0004\u0018\u00010e0e8BX\u0002¢\u0006\f\n\u0004\bK\u0010a\u001a\u0004\bf\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010jR\u0018\u0010n\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010mR\u0018\u0010q\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010p¨\u0006t"}, d2 = {"Lcom/tplink/tpm5/component/smart/repository/TopoIotClientConnectRepository;", "Lcom/tplink/apps/data/iot/onboarding/repository/c0;", "Lkotlin/d1;", "n0", "", "bleAddress", "Landroid/app/Application;", "context", "originaldeviceType", "deviceType", "", "isClassADevice", "deviceSSIDPrefix", "Lio/reactivex/z;", "Lcom/tplink/apps/data/iot/onboarding/model/b;", "T", "Lcom/tplink/apps/network/kasa/bean/DeviceContextImpl;", "deviceContextImpl", "R", "t0", "q0", "isBoundToCloud", "boundEmail", "apSSID", "apEncryptionMode", "Lcom/tplink/apps/data/iot/onboarding/model/c;", "a0", "Lcom/tplink/apps/data/iot/onboarding/model/i;", "j0", "originalType", "m0", "Lcom/tplink/apps/network/tapo/bean/quicksetup/result/QuickSetupComponentExtraInfoBean;", "bean", "isWifiOnBoarding", "r0", "s0", "Lcom/tplink/apps/network/tapo/bean/quicksetup/result/QuickSetupComponentResult;", "componentResult", "", "Y", "g0", "f0", "component", "V", "Ljava/util/HashMap;", "componentVersionMap", "componentName", "W", "", "Lcom/tplink/apps/network/tapo/bean/quicksetup/result/QuickSetupComponentBean;", "componentBeanList", "X", "Lcom/tplink/apps/network/tapo/TPIoTDeviceContext;", "deviceContext", "i", "bleDeviceAddress", "isKasaRemodelDevice", "k", "Lcom/tplink/apps/data/iot/onboarding/model/k;", "d", "Lcom/tplink/apps/data/iot/onboarding/model/j;", "request", "o", "Lcom/tplink/apps/network/tapo/bean/quicksetup/params/QuickSetupInfoParams;", "qsInfoParams", "Lcom/tplink/apps/network/tapo/bean/quicksetup/result/QuickSetupInfoResult;", "n", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "a", "Lcom/tplink/apps/data/iot/onboarding/model/d;", "deviceInfo", "c", "Lcom/tplink/apps/data/iot/onboarding/model/o;", "Lio/reactivex/a;", "p", "e", "h", "g", "b", "iotDeviceSSID", "Lcom/tplink/apps/extensions/resource/k;", "j", "f", "Lcom/tplink/apps/data/iot/onboarding/model/a;", "iotFindRequestBean", "m", "Lcom/tplink/apps/data/iot/onboarding/model/e;", "l", "Landroid/content/Context;", "Landroid/content/Context;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "Lcom/tplink/tpm5/component/smart/tss/repository/TssAccountRepository;", "Lkotlin/p;", "e0", "()Lcom/tplink/tpm5/component/smart/tss/repository/TssAccountRepository;", "mTssCloudRepository", "Lcom/tplink/tpm5/component/smart/client/repository/r;", "d0", "()Lcom/tplink/tpm5/component/smart/client/repository/r;", "mMeshIoTDeviceRepository", "Lcom/tplink/apps/network/tapo/repository/i;", "Lcom/tplink/apps/network/tapo/repository/i;", "mQuickSetupRepository", "Lcom/tplink/apps/network/kasa/repository/b;", "Lcom/tplink/apps/network/kasa/repository/b;", "mKasaIoTRepository", "Loa/d;", "Loa/d;", "onboardingDiscovery", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoIotClientConnectRepository implements c0 {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f79204i = new a((u) null);

    /* renamed from: j  reason: collision with root package name */
    private static final long f79205j = 120;

    /* renamed from: k  reason: collision with root package name */
    private static final int f79206k = 35;

    /* renamed from: l  reason: collision with root package name */
    private static final long f79207l = 3;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f79208a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final c f79209b;

    /* renamed from: c  reason: collision with root package name */
    private final String f79210c = TopoIotClientConnectRepository.class.getSimpleName();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f79211d = r.a(new TopoIotClientConnectRepository$mTssCloudRepository$2(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f79212e = r.a(new TopoIotClientConnectRepository$mMeshIoTDeviceRepository$2(this));
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private i f79213f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private com.tplink.apps.network.kasa.repository.b f79214g;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public d f79215h;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XD¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/smart/repository/TopoIotClientConnectRepository$a;", "", "", "CONNECT_IOT_DEVICE_TIME_OUT", "J", "IOT_WIFI_SCAN_COUNT", "", "TDP_BROADCAST_COUNT", "I", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0012\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u000e\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r¨\u0006\u0019"}, d2 = {"com/tplink/tpm5/component/smart/repository/TopoIotClientConnectRepository$b", "Loa/d$a;", "", "isMatchingMacAddress", "", "deviceMac", "Landroid/app/Application;", "context", "isCorrectDeviceType", "g", "Lkotlin/d1;", "i", "f", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "deviceContext", "iotDeviceType", "h", "e", "foundDeviceContext", "c", "b", "", "throwable", "a", "d", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements d.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f79216a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f79217b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f79218c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Application f79219d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ TopoIotClientConnectRepository f79220e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ b0<com.tplink.apps.data.iot.onboarding.model.b> f79221f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ boolean f79222g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f79223h;

        b(boolean z10, String str, String str2, Application application, TopoIotClientConnectRepository topoIotClientConnectRepository, b0<com.tplink.apps.data.iot.onboarding.model.b> b0Var, boolean z11, String str3) {
            this.f79216a = z10;
            this.f79217b = str;
            this.f79218c = str2;
            this.f79219d = application;
            this.f79220e = topoIotClientConnectRepository;
            this.f79221f = b0Var;
            this.f79222g = z11;
            this.f79223h = str3;
        }

        private final boolean c(DeviceContext deviceContext, String str) {
            return f0.g(DeviceType.getDeviceTypeFrom(deviceContext).getValue(), str);
        }

        private final boolean e(DeviceContext deviceContext) {
            String deviceAlias = deviceContext.getDeviceAlias();
            if (deviceAlias.length() == 0) {
                return false;
            }
            f0.o(deviceAlias, "deviceAlias");
            Locale locale = Locale.getDefault();
            f0.o(locale, "getDefault()");
            String lowerCase = deviceAlias.toLowerCase(locale);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (u.u2(lowerCase, this.f79223h, false, 2, (Object) null)) {
                return false;
            }
            Locale locale2 = Locale.getDefault();
            f0.o(locale2, "getDefault()");
            String lowerCase2 = deviceAlias.toLowerCase(locale2);
            f0.o(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            Locale locale3 = Locale.getDefault();
            f0.o(locale3, "getDefault()");
            String lowerCase3 = "Kasa_Smart Plug_".toLowerCase(locale3);
            f0.o(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            return !u.u2(lowerCase2, lowerCase3, false, 2, (Object) null);
        }

        private final boolean f(Application application) {
            return Build.VERSION.SDK_INT >= 27 && ContextCompat.checkSelfPermission(application, "android.permission.ACCESS_FINE_LOCATION") != 0;
        }

        private final boolean g(boolean z10, String str, Application application, boolean z11) {
            return z10 || (!TextUtils.isEmpty(str) && f(application) && z11);
        }

        private final void h(DeviceContext deviceContext, String str) {
            if (this.f79222g && d(deviceContext)) {
                f0.n(deviceContext, "null cannot be cast to non-null type com.tplink.apps.network.kasa.bean.DeviceContextImpl");
                ((DeviceContextImpl) deviceContext).setDeviceAlias("MY_" + str);
            }
        }

        private final void i() {
            if (this.f79220e.f79215h != null) {
                d N = this.f79220e.f79215h;
                f0.m(N);
                N.j();
            }
        }

        public void a(@Nullable Throwable th2) {
            d N = this.f79220e.f79215h;
            if (N != null) {
                N.f();
            }
            this.f79221f.onError(new IoTOnboardingException(1));
        }

        public void b(@NotNull DeviceContext deviceContext) {
            f0.p(deviceContext, "deviceContext");
            if (deviceContext.isParent() == null || deviceContext.isParent().booleanValue()) {
                String deviceAddress = deviceContext.getDeviceAddress();
                if (g(this.f79216a ? com.tplink.apps.feature.smart.onboarding.bean.d.n(deviceAddress) : com.tplink.apps.feature.smart.onboarding.bean.d.o(deviceAddress, this.f79217b), deviceAddress, this.f79219d, c(deviceContext, this.f79218c))) {
                    i();
                    h(deviceContext, this.f79218c);
                    if (deviceContext instanceof DeviceContextImpl) {
                        this.f79220e.R((DeviceContextImpl) deviceContext);
                    }
                    String deviceAddress2 = deviceContext.getDeviceAddress();
                    f0.o(deviceAddress2, "deviceContext.deviceAddress");
                    this.f79221f.onNext(new com.tplink.apps.data.iot.onboarding.model.b(deviceAddress2, deviceContext));
                    return;
                }
                d N = this.f79220e.f79215h;
                if (N != null) {
                    N.f();
                }
                this.f79221f.onError(new IoTOnboardingException(1));
            }
        }

        public final boolean d(@NotNull DeviceContext deviceContext) {
            f0.p(deviceContext, "deviceContext");
            if (deviceContext.isBoundToCloud() != null) {
                Boolean isBoundToCloud = deviceContext.isBoundToCloud();
                f0.o(isBoundToCloud, "deviceContext.isBoundToCloud");
                if (isBoundToCloud.booleanValue()) {
                    return true;
                }
            }
            if (this.f79222g) {
                List<DeviceContext> childDevices = deviceContext.getChildDevices();
                if (childDevices == null || childDevices.isEmpty()) {
                    return e(deviceContext);
                }
                for (DeviceContext next : childDevices) {
                    f0.o(next, "child");
                    if (e(next)) {
                        return true;
                    }
                }
            }
            return e(deviceContext);
        }
    }

    @Inject
    public TopoIotClientConnectRepository(@ApplicationContext @NotNull Context context, @NotNull c cVar) {
        f0.p(context, "context");
        f0.p(cVar, "networkContext");
        this.f79208a = context;
        this.f79209b = cVar;
        n0();
    }

    /* access modifiers changed from: private */
    public final void R(DeviceContextImpl deviceContextImpl) {
        if (q0(deviceContextImpl)) {
            td.a.e(this.f79210c, "adjustKlapInfo:isKlapV2");
            deviceContextImpl.setKlap(Boolean.TRUE);
            deviceContextImpl.setKlapVer(1);
        }
        if (t0(deviceContextImpl)) {
            td.a.e(this.f79210c, "adjustKlapInfo:needUseKasaNonKlapProtocol");
            deviceContextImpl.setKlap(Boolean.FALSE);
            deviceContextImpl.setKlapVer((Integer) null);
        }
    }

    /* access modifiers changed from: private */
    public static final e0 S(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<com.tplink.apps.data.iot.onboarding.model.b> T(String str, Application application, String str2, String str3, boolean z10, String str4) {
        z<com.tplink.apps.data.iot.onboarding.model.b> timeout = z.create(new b1(application, this, TextUtils.isEmpty(str), str, str2, str3, z10, str4)).take(1).timeout(f79205j, TimeUnit.SECONDS);
        f0.o(timeout, "create<IoTFindResultBean…ME_OUT, TimeUnit.SECONDS)");
        return timeout;
    }

    /* access modifiers changed from: private */
    public static final void U(Application application, TopoIotClientConnectRepository topoIotClientConnectRepository, boolean z10, String str, String str2, String str3, boolean z11, String str4, b0 b0Var) {
        Application application2 = application;
        TopoIotClientConnectRepository topoIotClientConnectRepository2 = topoIotClientConnectRepository;
        String str5 = str2;
        f0.p(application, "$context");
        f0.p(topoIotClientConnectRepository2, "this$0");
        f0.p(str5, "$originaldeviceType");
        String str6 = str3;
        f0.p(str6, "$deviceType");
        String str7 = str4;
        f0.p(str7, "$deviceSSIDPrefix");
        b0 b0Var2 = b0Var;
        f0.p(b0Var2, "emmiter");
        j jVar = new j(application);
        jVar.E0(new oa.c());
        d dVar = new d(new b(z10, str, str6, application, topoIotClientConnectRepository, b0Var2, z11, str7), jVar);
        topoIotClientConnectRepository2.f79215h = dVar;
        f0.m(dVar);
        boolean d10 = dVar.d();
        if (z10) {
            if (!d10) {
                d dVar2 = topoIotClientConnectRepository2.f79215h;
                f0.m(dVar2);
                dVar2.h(application);
            }
        } else if (!d10) {
            d dVar3 = topoIotClientConnectRepository2.f79215h;
            f0.m(dVar3);
            dVar3.i(application, str, str5);
        }
    }

    private final int V(QuickSetupComponentResult quickSetupComponentResult, String str) {
        List<QuickSetupComponentBean> componentList;
        if (quickSetupComponentResult == null || (componentList = quickSetupComponentResult.getComponentList()) == null || componentList.isEmpty()) {
            return 0;
        }
        return W(X(componentList), str);
    }

    private final int W(HashMap<String, Integer> hashMap, String str) {
        Integer num;
        if (hashMap == null || TextUtils.isEmpty(str) || !hashMap.containsKey(str) || (num = hashMap.get(str)) == null) {
            return 0;
        }
        return (int) Math.max((double) num.intValue(), 0.0d);
    }

    private final HashMap<String, Integer> X(List<? extends QuickSetupComponentBean> list) {
        HashMap<String, Integer> hashMap = new HashMap<>();
        if (list != null && !list.isEmpty()) {
            for (QuickSetupComponentBean quickSetupComponentBean : list) {
                String id2 = quickSetupComponentBean.getId();
                f0.o(id2, "componentBean.id");
                hashMap.put(id2, Integer.valueOf(quickSetupComponentBean.getVerCode()));
            }
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public final int Y(QuickSetupComponentResult quickSetupComponentResult) {
        return V(quickSetupComponentResult, com.tplink.tpm5.component.quicksetup.view.common.c.f77935m);
    }

    /* access modifiers changed from: private */
    public static final e0 Z(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<com.tplink.apps.data.iot.onboarding.model.c> a0(boolean z10, String str, String str2, String str3) {
        z<R> error;
        String str4;
        com.tplink.apps.network.kasa.repository.b bVar = this.f79214g;
        if (bVar != null) {
            error = bVar.k().retry(f79207l).flatMap(new c1(new TopoIotClientConnectRepository$getKasaWirelessScanInfo$1$1(str2, z10, str, this, str3))).onErrorResumeNext(new d1(new TopoIotClientConnectRepository$getKasaWirelessScanInfo$1$2(z10, str, this, str3)));
            str4 = "private fun getKasaWirel…ATUS_COMMON_ERROR))\n    }";
        } else {
            error = z.error((Throwable) new IoTOnboardingException(1));
            str4 = "error(IoTOnboardingExcep…nts.STATUS_COMMON_ERROR))";
        }
        f0.o(error, str4);
        return error;
    }

    /* access modifiers changed from: private */
    public static final e0 b0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 c0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final r d0() {
        return (r) this.f79212e.getValue();
    }

    private final TssAccountRepository e0() {
        return (TssAccountRepository) this.f79211d.getValue();
    }

    /* access modifiers changed from: private */
    public final int f0(QuickSetupComponentResult quickSetupComponentResult) {
        return V(quickSetupComponentResult, com.tplink.tpm5.component.quicksetup.view.common.c.f77932j);
    }

    /* access modifiers changed from: private */
    public final int g0(QuickSetupComponentResult quickSetupComponentResult) {
        return V(quickSetupComponentResult, com.tplink.tpm5.component.quicksetup.view.common.c.f77933k);
    }

    /* access modifiers changed from: private */
    public static final e0 h0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 i0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<com.tplink.apps.data.iot.onboarding.model.i> j0(String str, String str2) {
        z<R> error;
        String str3;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        i iVar = this.f79213f;
        if (iVar != null) {
            error = iVar.q().retry(f79207l).flatMap(new u0(new TopoIotClientConnectRepository$getTapoWirelessScanInfo$1$1(str, objectRef, this, str2))).onErrorResumeNext(new v0(new TopoIotClientConnectRepository$getTapoWirelessScanInfo$1$2(objectRef, this, str2)));
            str3 = "private fun getTapoWirel…ATUS_COMMON_ERROR))\n    }";
        } else {
            error = z.error((Throwable) new IoTOnboardingException(1));
            str3 = "error(IoTOnboardingExcep…nts.STATUS_COMMON_ERROR))";
        }
        f0.o(error, str3);
        return error;
    }

    /* access modifiers changed from: private */
    public static final e0 k0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 l0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final String m0(String str) {
        String str2;
        int hashCode = str.hashCode();
        if (hashCode == 3387192) {
            return !str.equals("none") ? com.tplink.tpm5.component.quicksetup.view.common.c.f77940r : "none";
        }
        if (hashCode == 3655818) {
            str2 = "wpa2";
        } else if (hashCode != 381799463) {
            return com.tplink.tpm5.component.quicksetup.view.common.c.f77940r;
        } else {
            str2 = "wpa2+wpa";
        }
        str.equals(str2);
        return com.tplink.tpm5.component.quicksetup.view.common.c.f77940r;
    }

    private final void n0() {
        com.tplink.tpm5.component.smart.iotonboarding.view.utils.c.d().i().map(new z0(TopoIotClientConnectRepository$initIoTModelInfo$1.f79225a)).doOnNext(new a1(TopoIotClientConnectRepository$initIoTModelInfo$2.f79226a)).subscribe();
    }

    /* access modifiers changed from: private */
    public static final ArrayList o0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r3.getKlapVer();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean q0(com.tplink.apps.network.kasa.bean.DeviceContextImpl r3) {
        /*
            r2 = this;
            java.lang.Integer r0 = r3.getKlapVer()
            r1 = 1
            if (r0 == 0) goto L_0x0014
            java.lang.Integer r0 = r3.getKlapVer()
            if (r0 != 0) goto L_0x000e
            goto L_0x0014
        L_0x000e:
            int r0 = r0.intValue()
            if (r0 == r1) goto L_0x001c
        L_0x0014:
            java.lang.Integer r3 = r3.getLnkOn()
            if (r3 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r1 = 0
        L_0x001c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.repository.TopoIotClientConnectRepository.q0(com.tplink.apps.network.kasa.bean.DeviceContextImpl):boolean");
    }

    private final boolean r0(QuickSetupComponentExtraInfoBean quickSetupComponentExtraInfoBean, boolean z10) {
        return !z10 && quickSetupComponentExtraInfoBean != null && quickSetupComponentExtraInfoBean.isKlap() && !this.f79209b.K5();
    }

    private final boolean s0(QuickSetupComponentExtraInfoBean quickSetupComponentExtraInfoBean, boolean z10) {
        return !z10 && (quickSetupComponentExtraInfoBean == null || !quickSetupComponentExtraInfoBean.isKlap()) && this.f79209b.K5() && !d0().O0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001d, code lost:
        r3 = r3.getLnkOn();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean t0(com.tplink.apps.network.kasa.bean.DeviceContextImpl r3) {
        /*
            r2 = this;
            java.lang.Boolean r0 = r3.getKlap()
            java.lang.String r1 = "deviceContextImpl.klap"
            kotlin.jvm.internal.f0.o(r0, r1)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x002c
            com.tplink.libtpnetwork.mesh.context.c r0 = r2.f79209b
            boolean r0 = r0.L5()
            if (r0 != 0) goto L_0x002c
            java.lang.Integer r0 = r3.getLnkOn()
            if (r0 == 0) goto L_0x002c
            java.lang.Integer r3 = r3.getLnkOn()
            if (r3 != 0) goto L_0x0024
            goto L_0x002c
        L_0x0024:
            int r3 = r3.intValue()
            r0 = 1
            if (r3 != r0) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r0 = 0
        L_0x002d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.repository.TopoIotClientConnectRepository.t0(com.tplink.apps.network.kasa.bean.DeviceContextImpl):boolean");
    }

    /* access modifiers changed from: private */
    public static final e0 u0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 v0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 w0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g x0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 y0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    @NotNull
    public z<com.tplink.apps.data.iot.onboarding.model.c> a(@NotNull DeviceContext deviceContext, @NotNull String str, @NotNull String str2) {
        z<R> error;
        String str3;
        f0.p(deviceContext, "deviceContext");
        f0.p(str, "apSSID");
        f0.p(str2, "apEncryptionMode");
        if (this.f79214g == null) {
            this.f79214g = new com.tplink.apps.network.kasa.repository.b(deviceContext);
        }
        com.tplink.apps.network.kasa.repository.b bVar = this.f79214g;
        if (bVar != null) {
            error = bVar.j().flatMap(new y0(new TopoIotClientConnectRepository$getKasaDeviceInfo$1$1(this, str, str2)));
            str3 = "override fun getKasaDevi…ATUS_COMMON_ERROR))\n    }";
        } else {
            error = z.error((Throwable) new IoTOnboardingException(1));
            str3 = "error(IoTOnboardingExcep…nts.STATUS_COMMON_ERROR))";
        }
        f0.o(error, str3);
        return error;
    }

    public boolean b() {
        return RegionCode.JP == RegionCode.fromSymbol(Locale.getDefault().getCountry());
    }

    @NotNull
    public z<Boolean> c(@NotNull DeviceContext deviceContext, @NotNull com.tplink.apps.data.iot.onboarding.model.d dVar) {
        z<Boolean> error;
        String str;
        f0.p(deviceContext, "deviceContext");
        f0.p(dVar, "deviceInfo");
        if (this.f79214g == null) {
            this.f79214g = new com.tplink.apps.network.kasa.repository.b(deviceContext);
        }
        com.tplink.apps.network.kasa.repository.b bVar = this.f79214g;
        if (bVar != null) {
            error = bVar.o(dVar.e()).u0(new f1(TopoIotClientConnectRepository$setKasaAccountAndNetwork$1$1.f79229a)).o(bVar.q(dVar.f()));
            str = "repository.setBindInfo(d…o(deviceInfo.deviceInfo))";
        } else {
            error = z.error((Throwable) new IoTOnboardingException(1));
            str = "error(IoTOnboardingExcep…nts.STATUS_COMMON_ERROR))";
        }
        f0.o(error, str);
        return error;
    }

    @NotNull
    public z<k> d() {
        z<R> error;
        String str;
        i iVar = this.f79213f;
        if (iVar != null) {
            error = iVar.w().flatMap(new g1(new TopoIotClientConnectRepository$getTapoDeviceComponent$1$1(this)));
            str = "override fun getTapoDevi…ATUS_COMMON_ERROR))\n    }";
        } else {
            error = z.error((Throwable) new IoTOnboardingException(1));
            str = "error(IoTOnboardingExcep…nts.STATUS_COMMON_ERROR))";
        }
        f0.o(error, str);
        return error;
    }

    public void e() {
        com.tplink.apps.network.kasa.repository.b bVar = this.f79214g;
        if (bVar != null) {
            bVar.c();
        }
        this.f79214g = null;
        i iVar = this.f79213f;
        if (iVar != null) {
            iVar.o();
        }
    }

    @NotNull
    public io.reactivex.a f(@NotNull String str) {
        f0.p(str, "deviceType");
        Context applicationContext = this.f79208a.getApplicationContext();
        f0.n(applicationContext, "null cannot be cast to non-null type android.app.Application");
        io.reactivex.a ignoreElements = f.j((Application) applicationContext, (String) null, f79206k, (String) null, str).flatMap(new e1(TopoIotClientConnectRepository$checkIoTDeviceWifiConnected$1.f79224a)).ignoreElements();
        f0.o(ignoreElements, "sendTDPBroadcastResult(\n…       }.ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public String g() {
        String name = IoTOnboardingDeviceSpecs.getDeviceSpec().getName();
        f0.o(name, "getDeviceSpec().getName()");
        return name;
    }

    public void h() {
        d dVar = this.f79215h;
        if (dVar != null) {
            dVar.f();
        }
    }

    public void i(@NotNull TPIoTDeviceContext tPIoTDeviceContext) {
        f0.p(tPIoTDeviceContext, "deviceContext");
        i iVar = (i) com.tplink.apps.network.tapo.repository.base.d.a(tPIoTDeviceContext, i.class);
        this.f79213f = iVar;
        if (iVar != null) {
            iVar.p(tPIoTDeviceContext, AppCloudNetworkService.k().d().getCloudUserName(), AppCloudNetworkService.k().d().getPassword());
        }
    }

    @NotNull
    public z<com.tplink.apps.extensions.resource.k<TPIoTDeviceContext>> j(@Nullable String str, @NotNull String str2) {
        f0.p(str2, "deviceType");
        if (!com.tplink.apps.feature.smart.onboarding.bean.d.g(this.f79208a.getApplicationContext()) || TextUtils.isEmpty(str)) {
            str = null;
        }
        Context applicationContext = this.f79208a.getApplicationContext();
        f0.n(applicationContext, "null cannot be cast to non-null type android.app.Application");
        z<R> flatMap = f.j((Application) applicationContext, str, f79206k, (String) null, str2).flatMap(new x0(TopoIotClientConnectRepository$searchTapoDeviceByWifi$1.f79228a));
        f0.o(flatMap, "observable.flatMap { res…)\n            }\n        }");
        return flatMap;
    }

    public void k(@NotNull String str, boolean z10) {
        f0.p(str, "bleDeviceAddress");
        i iVar = (i) com.tplink.apps.network.tapo.repository.base.d.a(new TPIoTDeviceContext(str, this.f79209b.f44350a), i.class);
        this.f79213f = iVar;
        if (iVar != null) {
            iVar.H(str, z10);
        }
    }

    @NotNull
    public z<com.tplink.apps.data.iot.onboarding.model.b> l(@NotNull e eVar) {
        f0.p(eVar, "iotFindRequestBean");
        Context applicationContext = this.f79208a.getApplicationContext();
        f0.n(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return T((String) null, (Application) applicationContext, eVar.i(), eVar.h(), eVar.j(), eVar.g());
    }

    @NotNull
    public z<com.tplink.apps.data.iot.onboarding.model.b> m(@NotNull com.tplink.apps.data.iot.onboarding.model.a aVar) {
        z<R> flatMap;
        String str;
        f0.p(aVar, "iotFindRequestBean");
        if (aVar.n()) {
            com.tplink.tpble.z d10 = com.tplink.tpble.z.d();
            Context applicationContext = this.f79208a.getApplicationContext();
            f0.n(applicationContext, "null cannot be cast to non-null type android.app.Application");
            flatMap = d10.h((Application) applicationContext, new com.tplink.tpble.u(aVar.l())).flatMap(new h1(TopoIotClientConnectRepository$searchIoTDeviceByBLE$1.f79227a));
            str = "getInstance()\n          …      }\n                }";
        } else {
            com.tplink.tpble.z d11 = com.tplink.tpble.z.d();
            Context applicationContext2 = this.f79208a.getApplicationContext();
            f0.n(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            flatMap = d11.h((Application) applicationContext2, new com.tplink.tpble.u(aVar.l())).flatMap(new t0(new TopoIotClientConnectRepository$searchIoTDeviceByBLE$2(this, aVar)));
            str = "override fun searchIoTDe…       }\n        }\n\n    }";
        }
        f0.o(flatMap, str);
        return flatMap;
    }

    @NotNull
    public z<QuickSetupInfoResult> n(@NotNull QuickSetupInfoParams quickSetupInfoParams) {
        z<QuickSetupInfoResult> error;
        String str;
        f0.p(quickSetupInfoParams, "qsInfoParams");
        i iVar = this.f79213f;
        if (iVar != null) {
            error = iVar.I(quickSetupInfoParams);
            str = "repository.setQsInfo(qsInfoParams)";
        } else {
            error = z.error((Throwable) new IoTOnboardingException(1));
            str = "error(IoTOnboardingExcep…nts.STATUS_COMMON_ERROR))";
        }
        f0.o(error, str);
        return error;
    }

    @NotNull
    public z<com.tplink.apps.data.iot.onboarding.model.i> o(@NotNull com.tplink.apps.data.iot.onboarding.model.j jVar) {
        z<R> error;
        String str;
        f0.p(jVar, "request");
        i iVar = this.f79213f;
        if (iVar != null) {
            error = iVar.v().flatMap(new s0(new TopoIotClientConnectRepository$getTapoAllInfo$1$1(this, jVar)));
            str = "override fun getTapoAllI…ATUS_COMMON_ERROR))\n    }";
        } else {
            error = z.error((Throwable) new IoTOnboardingException(1));
            str = "error(IoTOnboardingExcep…nts.STATUS_COMMON_ERROR))";
        }
        f0.o(error, str);
        return error;
    }

    @NotNull
    public io.reactivex.a p(@NotNull o oVar) {
        io.reactivex.a T;
        String str;
        io.reactivex.a n10;
        f0.p(oVar, "request");
        if (this.f79214g == null) {
            this.f79214g = new com.tplink.apps.network.kasa.repository.b(oVar.f());
        }
        com.tplink.apps.network.kasa.repository.b bVar = this.f79214g;
        if (bVar != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(bVar.r().d1());
            arrayList.add(bVar.f().d1());
            arrayList.add(bVar.h().d1());
            arrayList.add(bVar.p(new TimeZoneInfo(this.f79208a.getApplicationContext()).getTimezoneId()).flatMap(new w0(new TopoIotClientConnectRepository$unbindKasaDevice$1$1(bVar))));
            if (oVar.h()) {
                n10 = bVar.g();
            } else {
                arrayList.add(bVar.g().d1());
                if (oVar.g()) {
                    n10 = bVar.n();
                }
                T = z.mergeDelayError(arrayList).ignoreElements();
                str = "mergeDelayError(observableList).ignoreElements()";
            }
            arrayList.add(n10.d1());
            T = z.mergeDelayError(arrayList).ignoreElements();
            str = "mergeDelayError(observableList).ignoreElements()";
        } else {
            T = io.reactivex.a.T(new IoTOnboardingException(1));
            str = "error(IoTOnboardingExcep…nts.STATUS_COMMON_ERROR))";
        }
        f0.o(T, str);
        return T;
    }
}
