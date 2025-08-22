package com.tplink.apps.network.manager.repo;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import io.reactivex.z;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&Jd\u0010\u0011\u001a\u00020\u00102\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/manager/repo/m1;", "", "Lcom/tplink/apps/network/manager/repo/n1;", "connectPreference", "", "filterDeviceKey", "Lio/reactivex/z;", "a", "b", "Lcom/tplink/apps/extensions/resource/k;", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "localNetworks", "cloudNetworks", "accountNetworkMap", "unspecifiedLocalNetworkMap", "Lkotlin/d1;", "c", "manager_release"}, k = 1, mv = {1, 7, 1})
public interface m1 {
    @NotNull
    z<n1> a(@NotNull n1 n1Var, @Nullable String str);

    @NotNull
    z<n1> b(@NotNull n1 n1Var, @Nullable String str);

    void c(@NotNull k<Map<String, GenericNetwork>> kVar, @NotNull k<Map<String, GenericNetwork>> kVar2, @NotNull Map<String, GenericNetwork> map, @NotNull Map<String, GenericNetwork> map2);
}
