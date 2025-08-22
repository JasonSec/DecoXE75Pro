package com.tplink.apps.network.manager.repo;

import com.tplink.apps.network.manager.model.TmpGenericDevice;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0005H&J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H&J\b\u0010\u000b\u001a\u00020\u0005H&J\b\u0010\r\u001a\u00020\fH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/manager/repo/k1;", "", "Lio/reactivex/a;", "c", "g", "Lkotlin/d1;", "h", "Lio/reactivex/z;", "", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "b", "f", "", "k", "manager_release"}, k = 1, mv = {1, 7, 1})
public interface k1 {
    @NotNull
    z<List<TmpGenericDevice>> b();

    @NotNull
    a c();

    void f();

    @NotNull
    a g();

    void h();

    boolean k();
}
