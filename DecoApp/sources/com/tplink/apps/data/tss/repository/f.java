package com.tplink.apps.data.tss.repository;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.apps.data.tss.model.b;
import com.tplink.apps.data.tss.model.c;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00030\u0002H&J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0004H&J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0002H&J\b\u0010\r\u001a\u00020\fH&J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010\u000f\u001a\u00020\u000eH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/tss/repository/f;", "Lcom/tplink/apps/data/tss/repository/g;", "Lio/reactivex/z;", "", "", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "c", "mac", "Lcom/tplink/apps/data/tss/model/TssNetworkBean;", "s", "e", "Lio/reactivex/a;", "m", "Lcom/tplink/apps/data/tss/model/c;", "params", "Lcom/tplink/apps/data/tss/model/b;", "f", "tss_release"}, k = 1, mv = {1, 7, 1})
public interface f extends g {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@NotNull f fVar) {
            return f.super.r();
        }

        @Deprecated
        public static void b(@NotNull f fVar) {
            f.super.o();
        }
    }

    @NotNull
    z<Map<String, List<TssDeviceBean>>> c();

    @NotNull
    z<List<String>> e();

    @NotNull
    z<b> f(@NotNull c cVar);

    @NotNull
    io.reactivex.a m();

    @Nullable
    TssNetworkBean s(@NotNull String str);
}
