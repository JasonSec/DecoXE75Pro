package com.tplink.lib.networktoolsbox.ui.pingTest;

import com.alibaba.android.arouter.utils.b;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TPTagAdapter$getView$1 extends Lambda implements a<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ TPTagAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TPTagAdapter$getView$1(TPTagAdapter tPTagAdapter, int i10) {
        super(0);
        this.this$0 = tPTagAdapter;
        this.$position = i10;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        if (Pattern.compile(this.this$0.f54482d).matcher((CharSequence) ((Pair) this.this$0.f54480b.get(this.$position)).getFirst()).matches()) {
            str = u.k2((String) ((Pair) this.this$0.f54480b.get(this.$position)).getFirst(), b.f17338h, ' ' + this.this$0.f54481c.getString(c.r.tools_accessibility_dot) + ' ', false, 4, (Object) null);
        } else {
            str = (String) ((Pair) this.this$0.f54480b.get(this.$position)).getFirst();
        }
        return g.u(new String[]{(String) ((Pair) this.this$0.f54480b.get(this.$position)).getSecond(), str}, (Boolean) null, 2, (Object) null);
    }
}
