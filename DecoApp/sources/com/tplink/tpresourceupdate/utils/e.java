package com.tplink.tpresourceupdate.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/tpresourceupdate/utils/e;", "", "<init>", "()V", "a", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f80154a = new a((u) null);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpresourceupdate/utils/e$a;", "", "", "message", "Lkotlin/d1;", "a", "", "tr", "b", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public final void a(@NotNull String str) {
            f0.p(str, "message");
            td.a.e("TPResourceUpdate", "[TPResourceUpdate] " + str);
        }

        public final void b(@Nullable Throwable th2) {
            td.a.h("TPResourceUpdate", th2, "[TPResourceUpdate] Exception", th2);
        }
    }
}
