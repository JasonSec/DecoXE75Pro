package com.tplink.apps.feature.internet.multiwan.view;

import com.tplink.apps.feature.internet.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p7.g;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lp7/g;", "a", "()Lp7/g;"}, k = 3, mv = {1, 7, 1})
final class InternetMultiWanProfileActivity$mCustomTitleAdapter$2 extends Lambda implements a<g> {
    final /* synthetic */ InternetMultiWanProfileActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InternetMultiWanProfileActivity$mCustomTitleAdapter$2(InternetMultiWanProfileActivity internetMultiWanProfileActivity) {
        super(0);
        this.this$0 = internetMultiWanProfileActivity;
    }

    @NotNull
    /* renamed from: a */
    public final g invoke() {
        return new g(this.this$0.getString(c.d.mp_wl_multiwan_custom_profile), true);
    }
}
