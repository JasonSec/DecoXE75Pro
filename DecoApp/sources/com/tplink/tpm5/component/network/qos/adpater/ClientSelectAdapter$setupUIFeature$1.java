package com.tplink.tpm5.component.network.qos.adpater;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ClientSelectAdapter$setupUIFeature$1 extends Lambda implements a<String> {
    final /* synthetic */ Ref.ObjectRef<String> $accessibilityLabel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClientSelectAdapter$setupUIFeature$1(Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$accessibilityLabel = objectRef;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return (String) this.$accessibilityLabel.element;
    }
}
