package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiSceneIconAdapter$onBindViewHolder$1 extends Lambda implements a<String> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $iconTag;
    final /* synthetic */ DpiSceneIconAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiSceneIconAdapter$onBindViewHolder$1(DpiSceneIconAdapter dpiSceneIconAdapter, Context context, String str) {
        super(0);
        this.this$0 = dpiSceneIconAdapter;
        this.$context = context;
        this.$iconTag = str;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        DpiSceneIconAdapter dpiSceneIconAdapter = this.this$0;
        Context context = this.$context;
        f0.o(context, "context");
        return dpiSceneIconAdapter.g(context, this.$iconTag);
    }
}
