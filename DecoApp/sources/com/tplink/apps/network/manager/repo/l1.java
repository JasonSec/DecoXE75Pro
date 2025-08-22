package com.tplink.apps.network.manager.repo;

import android.content.Context;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import io.reactivex.z;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J2\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J,\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b0\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J0\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&J\u001a\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u00130\u0006H&J\b\u0010\u0016\u001a\u00020\u0015H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/manager/repo/l1;", "", "Landroid/content/Context;", "context", "", "accountKey", "Lio/reactivex/z;", "Lcom/tplink/apps/extensions/resource/k;", "", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "f", "c", "wifiSsid", "deviceIdMd5", "", "count", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "d", "e", "", "a", "Lkotlin/d1;", "b", "manager_release"}, k = 1, mv = {1, 7, 1})
public interface l1 {
    @NotNull
    z<Map<String, TDPGenericDevice>> a();

    void b();

    @NotNull
    z<Map<String, GenericNetwork>> c(@NotNull Context context, @Nullable String str);

    @NotNull
    z<TDPGenericDevice> d(@NotNull Context context, @NotNull String str, @Nullable String str2, int i10);

    @NotNull
    z<TDPGenericDevice> e(@NotNull Context context);

    @NotNull
    z<k<Map<String, GenericNetwork>>> f(@NotNull Context context, @Nullable String str);
}
