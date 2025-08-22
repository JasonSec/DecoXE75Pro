package com.tplink.lib.networktoolsbox.ui.macLookup.view;

import android.text.Editable;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class MacLookupActivity$initAccessibility$3 extends Lambda implements a<String> {
    final /* synthetic */ MacLookupActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupActivity$initAccessibility$3(MacLookupActivity macLookupActivity) {
        super(0);
        this.this$0 = macLookupActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        Editable text = MacLookupActivity.S2(this.this$0).f66421f.getText();
        if (text == null || text.length() == 0) {
            String string = this.this$0.getString(c.r.tools_accessibility_first_six_digits_of_mac);
            f0.o(string, "getString(R.string.tools…_first_six_digits_of_mac)");
            String string2 = this.this$0.getString(c.r.tpds_textfield_empty);
            f0.o(string2, "getString(R.string.tpds_textfield_empty)");
            return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
        }
        String string3 = this.this$0.getString(c.r.tools_accessibility_first_six_digits_of_mac);
        f0.o(string3, "getString(R.string.tools…_first_six_digits_of_mac)");
        return g.u(new String[]{string3, text.toString()}, (Boolean) null, 2, (Object) null);
    }
}
