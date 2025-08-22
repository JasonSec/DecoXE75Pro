package com.tplink.lib.networktoolsbox.common.utils;

import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import um.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/i;", "", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f54094a = new a((u) null);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002¨\u0006\t"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/i$a;", "", "", "str", "b", "newCharset", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final String a(@NotNull String str, @NotNull String str2) {
            f0.p(str, "str");
            f0.p(str2, "newCharset");
            byte[] bytes = str.getBytes(d.f92868b);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            Charset forName = Charset.forName(str2);
            f0.o(forName, "forName(newCharset)");
            return new String(bytes, forName);
        }

        @NotNull
        public final String b(@NotNull String str) {
            f0.p(str, "str");
            return a(str, c.f98360b);
        }
    }
}
