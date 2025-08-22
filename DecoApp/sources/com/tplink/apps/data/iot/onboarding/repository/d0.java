package com.tplink.apps.data.iot.onboarding.repository;

import com.tplink.apps.data.iot.onboarding.model.h;
import com.tplink.apps.network.matter.bean.IotMatterInfoBean;
import io.reactivex.a;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import va.b;
import va.d;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\f\u001a\u00020\u000bH&J\b\u0010\u0010\u001a\u00020\u000fH&J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H&J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\bH&J\b\u0010\u0017\u001a\u00020\u0002H&J\b\u0010\u0018\u001a\u00020\u0002H&J\b\u0010\u001a\u001a\u00020\u0019H&¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/iot/onboarding/repository/d0;", "", "Lio/reactivex/a;", "d", "", "discriminator", "", "hasShortDiscriminator", "Lio/reactivex/z;", "Lva/d;", "e", "Lva/b;", "initBean", "", "h", "Lkotlin/d1;", "g", "", "code", "isQrcode", "Lcom/tplink/apps/network/matter/bean/IotMatterInfoBean;", "c", "i", "b", "f", "Lcom/tplink/apps/data/iot/onboarding/model/h;", "a", "onboarding_release"}, k = 1, mv = {1, 7, 1})
public interface d0 {
    @NotNull
    h a();

    @NotNull
    a b();

    @Nullable
    IotMatterInfoBean c(@NotNull String str, boolean z10);

    @NotNull
    a d();

    @NotNull
    z<d> e(long j10, boolean z10);

    @NotNull
    a f();

    void g();

    @NotNull
    z<Integer> h(@NotNull b bVar);

    @NotNull
    z<Integer> i();
}
