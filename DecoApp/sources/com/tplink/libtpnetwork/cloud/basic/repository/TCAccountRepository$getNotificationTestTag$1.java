package com.tplink.libtpnetwork.cloud.basic.repository;

import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "firstRequest", "Lio/reactivex/e0;", "", "kotlin.jvm.PlatformType", "a", "(Z)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TCAccountRepository$getNotificationTestTag$1 extends Lambda implements l<Boolean, e0<? extends String>> {
    final /* synthetic */ TCAccountRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TCAccountRepository$getNotificationTestTag$1(TCAccountRepository tCAccountRepository) {
        super(1);
        this.this$0 = tCAccountRepository;
    }

    public final e0<? extends String> a(boolean z10) {
        if (z10) {
            return this.this$0.f56006l.M();
        }
        this.this$0.f56010p.n(Boolean.FALSE);
        return z.empty();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a(((Boolean) obj).booleanValue());
    }
}
