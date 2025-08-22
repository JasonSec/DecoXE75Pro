package com.tplink.lib.networktoolsbox.ui.macLookup.view;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MacLookupActivity$initAccessibility$4 extends Lambda implements a<String> {
    final /* synthetic */ MacLookupActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupActivity$initAccessibility$4(MacLookupActivity macLookupActivity) {
        super(0);
        this.this$0 = macLookupActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String k22 = u.k2(MacLookupActivity.S2(this.this$0).f66433r.getText().toString(), AppInfo.f17638o, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, false, 4, (Object) null);
        String string = this.this$0.getString(c.r.tools_accessibility_incorporated);
        f0.o(string, "getString(R.string.tools…cessibility_incorporated)");
        return g.u(new String[]{MacLookupActivity.S2(this.this$0).f66432q.getText().toString(), u.k2(k22, "Inc", string, false, 4, (Object) null)}, (Boolean) null, 2, (Object) null);
    }
}
