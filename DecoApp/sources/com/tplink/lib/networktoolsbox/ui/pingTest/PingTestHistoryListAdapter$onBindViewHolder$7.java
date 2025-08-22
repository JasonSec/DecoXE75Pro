package com.tplink.lib.networktoolsbox.ui.pingTest;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.pingTest.PingTestHistoryListAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PingTestHistoryListAdapter$onBindViewHolder$7 extends Lambda implements a<String> {
    final /* synthetic */ PingTestHistoryListAdapter.a $holder;
    final /* synthetic */ PingTestHistoryListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestHistoryListAdapter$onBindViewHolder$7(PingTestHistoryListAdapter.a aVar, PingTestHistoryListAdapter pingTestHistoryListAdapter) {
        super(0);
        this.$holder = aVar;
        this.this$0 = pingTestHistoryListAdapter;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.f54476a.getString(c.r.tools_ping_average_ping);
        f0.o(string, "context.getString(R.stri….tools_ping_average_ping)");
        String obj = this.$holder.X().getText().toString();
        String string2 = this.this$0.f54476a.getString(c.r.tools_wifi_interfer_ada_milliseconds);
        f0.o(string2, "context.getString(R.stri…nterfer_ada_milliseconds)");
        String obj2 = this.$holder.c0().getText().toString();
        String string3 = this.this$0.f54476a.getString(c.r.tools_ping_test_ada_percent);
        f0.o(string3, "context.getString(R.stri…ls_ping_test_ada_percent)");
        return g.u(new String[]{this.$holder.a0().getText().toString(), this.$holder.e0().getText().toString(), this.this$0.f54476a.getString(c.r.tools_ping_test_ada_at) + ' ' + this.$holder.d0().getText(), this.$holder.Y().getText().toString(), this.$holder.Z().getText().toString(), string, u.k2(obj, "ms", string2, false, 4, (Object) null), this.$holder.b0().getText().toString(), u.k2(obj2, "%", string3, false, 4, (Object) null)}, (Boolean) null, 2, (Object) null);
    }
}
