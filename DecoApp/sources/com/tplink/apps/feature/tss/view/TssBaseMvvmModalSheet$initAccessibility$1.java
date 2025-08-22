package com.tplink.apps.feature.tss.view;

import com.tplink.apps.feature.tss.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class TssBaseMvvmModalSheet$initAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ TssBaseMvvmModalSheet this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TssBaseMvvmModalSheet$initAccessibility$1(TssBaseMvvmModalSheet tssBaseMvvmModalSheet) {
        super(0);
        this.this$0 = tssBaseMvvmModalSheet;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String[] strArr = new String[4];
        String string = this.this$0.getString(c.f.mp_tss_v2_ada_model);
        f0.o(string, "getString(R.string.mp_tss_v2_ada_model)");
        strArr[0] = string;
        String str = (String) TssBaseMvvmModalSheet.w3(this.this$0).f52618d.getText();
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        strArr[1] = str;
        String string2 = this.this$0.getString(c.f.mp_tss_v2_ada_mac_address);
        f0.o(string2, "getString(R.string.mp_tss_v2_ada_mac_address)");
        strArr[2] = string2;
        String str3 = (String) TssBaseMvvmModalSheet.w3(this.this$0).f52617c.getText();
        if (str3 != null) {
            str2 = str3;
        }
        strArr[3] = str2;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
