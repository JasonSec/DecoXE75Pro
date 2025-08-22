package com.tplink.lib.networktoolsbox.common.utils;

import android.content.Context;
import com.tplink.base.entity.storage.StorageSPMessage;
import com.tplink.base.module.n;
import com.tplink.base.util.q;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import sk.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/b;", "", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f54049a = new a((u) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f54050b = "enable_user_experience";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/b$a;", "", "Landroid/content/Context;", "context", "", "enable", "b", "a", "", "ENABLE_USER_EXPERIENCE", "Ljava/lang/String;", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public final boolean a(@NotNull Context context) {
            f0.p(context, "context");
            return new n(context).j(q.b(new StorageSPMessage(b.f54050b, Boolean.FALSE)));
        }

        public final boolean b(@NotNull Context context, boolean z10) {
            f0.p(context, "context");
            c.k().j(z10);
            return new n(context).w(q.b(new StorageSPMessage(b.f54050b, Boolean.valueOf(z10))));
        }
    }
}
