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
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007H\u0016J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u001cH\u0016J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\rH\u0016J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!H\u0016J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00072\u0006\u0010%\u001a\u00020$H\u0016J\u0018\u0010*\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u0014H\u0016J&\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0,0\u00072\b\u0010+\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001e\u001a\u00020\rH\u0016J\u0010\u0010/\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020.H\u0016¨\u00062"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/repository/e0;", "Lcom/tplink/apps/data/iot/onboarding/repository/c0;", "Lkotlin/d1;", "e", "h", "Lcom/tplink/apps/data/iot/onboarding/model/e;", "iotFindRequestBean", "Lio/reactivex/z;", "Lcom/tplink/apps/data/iot/onboarding/model/b;", "l", "Lcom/tplink/apps/network/tapo/TPIoTDeviceContext;", "deviceContext", "i", "", "g", "Lcom/tplink/apps/network/kasa/base/common/DeviceContext;", "apSSID", "apEncryptionMode", "Lcom/tplink/apps/data/iot/onboarding/model/c;", "a", "", "b", "Lcom/tplink/apps/data/iot/onboarding/model/k;", "d", "Lcom/tplink/apps/data/iot/onboarding/model/j;", "request", "Lcom/tplink/apps/data/iot/onboarding/model/i;", "o", "Lcom/tplink/apps/data/iot/onboarding/model/a;", "m", "deviceType", "Lio/reactivex/a;", "f", "Lcom/tplink/apps/data/iot/onboarding/model/d;", "deviceInfo", "c", "Lcom/tplink/apps/network/tapo/bean/quicksetup/params/QuickSetupInfoParams;", "qsInfoParams", "Lcom/tplink/apps/network/tapo/bean/quicksetup/result/QuickSetupInfoResult;", "n", "bleDeviceAddress", "isKasaRemodelDevice", "k", "iotDeviceSSID", "Lcom/tplink/apps/extensions/resource/k;", "j", "Lcom/tplink/apps/data/iot/onboarding/model/o;", "p", "<init>", "()V", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public class e0 implements c0 {
    @NotNull
    public z<c> a(@NotNull DeviceContext deviceContext, @NotNull String str, @NotNull String str2) {
        f0.p(deviceContext, "deviceContext");
        f0.p(str, "apSSID");
        f0.p(str2, "apEncryptionMode");
        z<c> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    public boolean b() {
        return false;
    }

    @NotNull
    public z<Boolean> c(@NotNull DeviceContext deviceContext, @NotNull d dVar) {
        f0.p(deviceContext, "deviceContext");
        f0.p(dVar, "deviceInfo");
        z<Boolean> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    public z<k> d() {
        z<k> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    public void e() {
    }

    @NotNull
    public a f(@NotNull String str) {
        f0.p(str, "deviceType");
        a w10 = a.w();
        f0.o(w10, "complete()");
        return w10;
    }

    @NotNull
    public String g() {
        return "";
    }

    public void h() {
    }

    public void i(@NotNull TPIoTDeviceContext tPIoTDeviceContext) {
        f0.p(tPIoTDeviceContext, "deviceContext");
    }

    @NotNull
    public z<com.tplink.apps.extensions.resource.k<TPIoTDeviceContext>> j(@Nullable String str, @NotNull String str2) {
        f0.p(str2, "deviceType");
        z<com.tplink.apps.extensions.resource.k<TPIoTDeviceContext>> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    public void k(@NotNull String str, boolean z10) {
        f0.p(str, "bleDeviceAddress");
    }

    @NotNull
    public z<b> l(@NotNull e eVar) {
        f0.p(eVar, "iotFindRequestBean");
        z<b> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    public z<b> m(@NotNull com.tplink.apps.data.iot.onboarding.model.a aVar) {
        f0.p(aVar, "iotFindRequestBean");
        z<b> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    public z<QuickSetupInfoResult> n(@NotNull QuickSetupInfoParams quickSetupInfoParams) {
        f0.p(quickSetupInfoParams, "qsInfoParams");
        z<QuickSetupInfoResult> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    public z<i> o(@NotNull j jVar) {
        f0.p(jVar, "request");
        z<i> empty = z.empty();
        f0.o(empty, "empty()");
        return empty;
    }

    @NotNull
    public a p(@NotNull o oVar) {
        f0.p(oVar, "request");
        a w10 = a.w();
        f0.o(w10, "complete()");
        return w10;
    }
}
