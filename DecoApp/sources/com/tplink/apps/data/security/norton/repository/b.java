package com.tplink.apps.data.security.norton.repository;

import com.tplink.apps.data.security.norton.model.d;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H&J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&J\u0010\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H&J\b\u0010\u000f\u001a\u00020\u000eH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/security/norton/repository/b;", "", "", "b", "", "ouis", "Lio/reactivex/z;", "Lcom/tplink/apps/data/security/norton/model/d;", "d", "Lcom/tplink/apps/data/security/norton/model/b;", "history", "Lio/reactivex/a;", "e", "c", "", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
public interface b {
    int a();

    @NotNull
    String b();

    @NotNull
    z<com.tplink.apps.data.security.norton.model.b> c();

    @NotNull
    z<d> d(@NotNull List<String> list);

    @NotNull
    a e(@NotNull com.tplink.apps.data.security.norton.model.b bVar);
}
