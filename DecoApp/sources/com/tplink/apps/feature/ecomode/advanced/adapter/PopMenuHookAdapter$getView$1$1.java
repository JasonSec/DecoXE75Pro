package com.tplink.apps.feature.ecomode.advanced.adapter;

import android.view.View;
import android.widget.TextView;
import com.tplink.apps.design.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class PopMenuHookAdapter$getView$1$1 extends Lambda implements a<String> {
    final /* synthetic */ e $item;
    final /* synthetic */ TextView $titleTv;
    final /* synthetic */ View $view;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PopMenuHookAdapter$getView$1$1(e eVar, View view, TextView textView) {
        super(0);
        this.$item = eVar;
        this.$view = view;
        this.$titleTv = textView;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        if (!this.$item.h()) {
            return this.$titleTv.getText().toString();
        }
        String string = this.$view.getContext().getString(c.k.talkback_selected);
        f0.o(string, "view.context.getString(c…string.talkback_selected)");
        return g.u(new String[]{string, this.$titleTv.getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}
