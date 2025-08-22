package com.tplink.apps.feature.security.norton.adapter;

import android.content.Context;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import p8.d;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class NortonTabEntryAdapter$onBindViewHolder$1$1 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ d $entry;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NortonTabEntryAdapter$onBindViewHolder$1$1(Context context, d dVar) {
        super(0);
        this.$context = context;
        this.$entry = dVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$context.getString(this.$entry.i());
        f0.o(string, "context.getString(entry.name)");
        String string2 = this.$context.getString(c.g.mp_hs_security_norton_security_active);
        f0.o(string2, "context.getString(R.stri…y_norton_security_active)");
        return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
    }
}
