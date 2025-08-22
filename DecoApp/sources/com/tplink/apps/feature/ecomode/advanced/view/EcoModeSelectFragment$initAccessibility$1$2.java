package com.tplink.apps.feature.ecomode.advanced.view;

import com.tplink.design.util.accessibility.g;
import gm.a;
import j7.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class EcoModeSelectFragment$initAccessibility$1$2 extends Lambda implements a<String> {
    final /* synthetic */ s $this_apply;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EcoModeSelectFragment$initAccessibility$1$2(s sVar) {
        super(0);
        this.$this_apply = sVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return g.u(new String[]{this.$this_apply.f33528n.getTitle().getText().toString(), this.$this_apply.f33525k.getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}
