package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.onboarding.model.b;
import com.tplink.apps.data.iot.onboarding.model.c;
import com.tplink.apps.data.iot.onboarding.model.d;
import com.tplink.apps.data.iot.onboarding.model.e;
import com.tplink.apps.data.iot.onboarding.model.i;
import com.tplink.apps.data.iot.onboarding.model.j;
import com.tplink.apps.data.iot.onboarding.model.k;
import com.tplink.apps.data.iot.onboarding.model.o;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import com.tplink.apps.network.tapo.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.apps.network.tapo.bean.quicksetup.result.QuickSetupInfoResult;
import io.reactivex.a;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\n\u001a\u00020\tH&J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H&J&\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00180\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\rH&J&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00022\u0006\u0010\u0014\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rH&J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\u0006\u0010\u0014\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001fH&J\u0010\u0010$\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\"H&J\b\u0010%\u001a\u00020\u0011H&J\b\u0010&\u001a\u00020\u0011H&J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00022\u0006\u0010(\u001a\u00020'H&J\b\u0010+\u001a\u00020\rH&J\b\u0010,\u001a\u00020\u000fH&J\u0010\u0010-\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\rH&J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020)0\u00022\u0006\u0010(\u001a\u00020.H&¨\u00060À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/repository/c0;", "", "Lio/reactivex/z;", "Lcom/tplink/apps/data/iot/onboarding/model/k;", "d", "Lcom/tplink/apps/data/iot/onboarding/model/j;", "request", "Lcom/tplink/apps/data/iot/onboarding/model/i;", "o", "Lcom/tplink/apps/network/tapo/bean/quicksetup/params/QuickSetupInfoParams;", "qsInfoParams", "Lcom/tplink/apps/network/tapo/bean/quicksetup/result/QuickSetupInfoResult;", "n", "", "bleDeviceAddress", "", "isKasaRemodelDevice", "Lkotlin/d1;", "k", "Lcom/tplink/apps/network/tapo/TPIoTDeviceContext;", "deviceContext", "i", "iotDeviceSSID", "deviceType", "Lcom/tplink/apps/extensions/resource/k;", "j", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "apSSID", "apEncryptionMode", "Lcom/tplink/apps/data/iot/onboarding/model/c;", "a", "Lcom/tplink/apps/data/iot/onboarding/model/d;", "deviceInfo", "c", "Lcom/tplink/apps/data/iot/onboarding/model/o;", "Lio/reactivex/a;", "p", "e", "h", "Lcom/tplink/apps/data/iot/onboarding/model/e;", "iotFindRequestBean", "Lcom/tplink/apps/data/iot/onboarding/model/b;", "l", "g", "b", "f", "Lcom/tplink/apps/data/iot/onboarding/model/a;", "m", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public interface c0 {
    @NotNull
    z<c> a(@NotNull DeviceContext deviceContext, @NotNull String str, @NotNull String str2);

    boolean b();

    @NotNull
    z<Boolean> c(@NotNull DeviceContext deviceContext, @NotNull d dVar);

    @NotNull
    z<k> d();

    void e();

    @NotNull
    a f(@NotNull String str);

    @NotNull
    String g();

    void h();

    void i(@NotNull TPIoTDeviceContext tPIoTDeviceContext);

    @NotNull
    z<com.tplink.apps.extensions.resource.k<TPIoTDeviceContext>> j(@Nullable String str, @NotNull String str2);

    void k(@NotNull String str, boolean z10);

    @NotNull
    z<b> l(@NotNull e eVar);

    @NotNull
    z<b> m(@NotNull com.tplink.apps.data.iot.onboarding.model.a aVar);

    @NotNull
    z<QuickSetupInfoResult> n(@NotNull QuickSetupInfoParams quickSetupInfoParams);

    @NotNull
    z<i> o(@NotNull j jVar);

    @NotNull
    a p(@NotNull o oVar);
}
