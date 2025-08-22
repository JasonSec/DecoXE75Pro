package com.tplink.lib.networktoolsbox.common.utils.extend;

import android.content.Context;
import com.tplink.base.util.c0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\b\u001a\u0015\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\b¨\u0006\u0006"}, d2 = {"", "Landroid/content/Context;", "context", "", "b", "a", "libNetworkToolsBox_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    @NotNull
    public static final String a(long j10, @NotNull Context context) {
        f0.p(context, "context");
        String i10 = c0.i(context, Long.valueOf(j10));
        f0.o(i10, "longToSimpleDateMs(context,this)");
        return i10;
    }

    @NotNull
    public static final String b(long j10, @NotNull Context context) {
        f0.p(context, "context");
        String h10 = c0.h(context, Long.valueOf(j10));
        f0.o(h10, "longToDateMs(context,this)");
        return h10;
    }
}
