package com.tplink.lib.networktoolsbox.ui.speedTest;

import android.content.Context;
import com.tplink.lib.networktoolsbox.c;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/g;", "", "<init>", "()V", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f54651a = new a((u) null);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/g$a;", "", "", "speed", "Landroid/content/Context;", "context", "", "b", "ping", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final String a(float f10, @NotNull Context context) {
            String str;
            String str2;
            f0.p(context, "context");
            if (f10 <= 0.0f) {
                str2 = context.getString(c.r.tools_ping_timeout);
                str = "{\n                contex…ng_timeout)\n            }";
            } else {
                s0 s0Var = s0.f92571a;
                str2 = String.format("%.0f %s", Arrays.copyOf(new Object[]{Float.valueOf(f10), context.getString(c.r.tools_common_ms)}, 2));
                str = "format(format, *args)";
            }
            f0.o(str2, str);
            return str2;
        }

        @NotNull
        public final String b(float f10, @NotNull Context context) {
            f0.p(context, "context");
            s0 s0Var = s0.f92571a;
            String format = String.format("%.1f %s", Arrays.copyOf(new Object[]{Float.valueOf(f10), context.getString(c.r.tools_Mbps)}, 2));
            f0.o(format, "format(format, *args)");
            return format;
        }
    }
}
