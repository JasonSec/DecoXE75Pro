package com.tplink.apps.feature.advanced.more.afc.adapter;

import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class AfcAdapter$bindAccessibility$1 extends Lambda implements a<String> {
    final /* synthetic */ com.tplink.apps.data.advanced.more.afc.model.a $afcDevice;
    final /* synthetic */ String $labelDescription;
    final /* synthetic */ String $statusDescription;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AfcAdapter$bindAccessibility$1(com.tplink.apps.data.advanced.more.afc.model.a aVar, String str, String str2) {
        super(0);
        this.$afcDevice = aVar;
        this.$labelDescription = str;
        this.$statusDescription = str2;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return g.u(new String[]{this.$afcDevice.v(), this.$labelDescription, this.$statusDescription}, (Boolean) null, 2, (Object) null);
    }
}
