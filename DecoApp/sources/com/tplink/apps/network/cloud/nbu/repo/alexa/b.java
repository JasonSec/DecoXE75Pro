package com.tplink.apps.network.cloud.nbu.repo.alexa;

import androidx.lifecycle.f0;
import com.tplink.nbu.bean.alexa.AccountLinkStatusResult;
import com.tplink.nbu.bean.alexa.ActivateParams;
import io.reactivex.a;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/alexa/b;", "", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/alexa/AccountLinkStatusResult;", "Y1", "Lcom/tplink/nbu/bean/alexa/ActivateParams;", "params", "Lio/reactivex/a;", "P1", "Landroidx/lifecycle/f0;", "Y", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface b {
    @NotNull
    a P1(@NotNull ActivateParams activateParams);

    @NotNull
    f0<AccountLinkStatusResult> Y();

    @NotNull
    z<AccountLinkStatusResult> Y1();
}
