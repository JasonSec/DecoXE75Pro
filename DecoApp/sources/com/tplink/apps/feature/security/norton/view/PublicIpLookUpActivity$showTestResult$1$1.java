package com.tplink.apps.feature.security.norton.view;

import com.tplink.apps.data.security.norton.model.l;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PublicIpLookUpActivity$showTestResult$1$1 extends Lambda implements a<String> {
    final /* synthetic */ l $publicIpLookupResult;
    final /* synthetic */ String $title;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PublicIpLookUpActivity$showTestResult$1$1(String str, l lVar) {
        super(0);
        this.$title = str;
        this.$publicIpLookupResult = lVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return g.u(new String[]{this.$title, this.$publicIpLookupResult.f()}, (Boolean) null, 2, (Object) null);
    }
}
