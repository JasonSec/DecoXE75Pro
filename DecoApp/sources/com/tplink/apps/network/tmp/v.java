package com.tplink.apps.network.tmp;

import com.tplink.tmp.business.g;
import com.tplink.tmp.business.h;
import com.tplink.tmp.tmp.i0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0006H&J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/tmp/v;", "", "", "getClientId", "Lcom/tplink/tmp/business/h;", "b", "Lcom/tplink/tmp/tmp/i0;", "e", "Lcom/tplink/apps/network/tmp/x;", "f", "Lcom/tplink/tmp/business/g$a;", "d", "tmp_release"}, k = 1, mv = {1, 7, 1})
public interface v {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @Nullable
        @Deprecated
        public static g.a a(@NotNull v vVar) {
            return v.super.d();
        }

        @Nullable
        @Deprecated
        public static x b(@NotNull v vVar) {
            return v.super.f();
        }
    }

    @NotNull
    h b();

    @Nullable
    g.a d() {
        return null;
    }

    @NotNull
    i0 e();

    @Nullable
    x f() {
        return null;
    }

    @NotNull
    String getClientId();
}
