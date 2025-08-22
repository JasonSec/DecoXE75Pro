package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.cloud.context.TCAccountBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J(\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H&J(\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\u0010\u001a\u00020\u000fH&J\b\u0010\u0011\u001a\u00020\u000fH&J\b\u0010\u0013\u001a\u00020\u0012H&J\b\u0010\u0014\u001a\u00020\u0004H&J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u000bH&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/manager/repo/j1;", "", "Lcom/tplink/cloud/context/TCAccountBean;", "accountInfo", "Lkotlin/d1;", "g", "Lcom/tplink/apps/network/manager/model/a;", "accountExtras", "Lio/reactivex/z;", "Lcom/tplink/apps/extensions/resource/k;", "", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "e", "d", "", "a", "f", "Lio/reactivex/a;", "c", "h", "deviceToken", "b", "manager_release"}, k = 1, mv = {1, 7, 1})
public interface j1 {
    boolean a();

    void b(@NotNull String str);

    @NotNull
    a c();

    @NotNull
    z<k<Map<String, GenericNetwork>>> d(@NotNull com.tplink.apps.network.manager.model.a aVar);

    @NotNull
    z<k<Map<String, GenericNetwork>>> e(@NotNull com.tplink.apps.network.manager.model.a aVar);

    boolean f();

    void g(@NotNull TCAccountBean tCAccountBean);

    void h();
}
