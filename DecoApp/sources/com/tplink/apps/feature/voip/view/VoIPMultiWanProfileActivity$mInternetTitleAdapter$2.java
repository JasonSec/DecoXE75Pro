package com.tplink.apps.feature.voip.view;

import com.tplink.apps.feature.voip.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import z9.h;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lz9/h;", "a", "()Lz9/h;"}, k = 3, mv = {1, 7, 1})
final class VoIPMultiWanProfileActivity$mInternetTitleAdapter$2 extends Lambda implements a<h> {
    final /* synthetic */ VoIPMultiWanProfileActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VoIPMultiWanProfileActivity$mInternetTitleAdapter$2(VoIPMultiWanProfileActivity voIPMultiWanProfileActivity) {
        super(0);
        this.this$0 = voIPMultiWanProfileActivity;
    }

    @NotNull
    /* renamed from: a */
    public final h invoke() {
        return new h(this.this$0.getString(c.C0369c.mp_wl_internet_profile), false);
    }
}
