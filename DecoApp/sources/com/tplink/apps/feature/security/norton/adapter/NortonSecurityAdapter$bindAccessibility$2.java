package com.tplink.apps.feature.security.norton.adapter;

import android.widget.ImageView;
import com.tplink.apps.data.security.norton.model.NortonSecurityTip;
import com.tplink.apps.feature.security.norton.adapter.NortonSecurityAdapter;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class NortonSecurityAdapter$bindAccessibility$2 extends Lambda implements a<d1> {
    final /* synthetic */ NortonSecurityAdapter.h $holder;
    final /* synthetic */ NortonSecurityTip $type;
    final /* synthetic */ NortonSecurityAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NortonSecurityAdapter$bindAccessibility$2(NortonSecurityAdapter nortonSecurityAdapter, NortonSecurityAdapter.h hVar, NortonSecurityTip nortonSecurityTip) {
        super(0);
        this.this$0 = nortonSecurityAdapter;
        this.$holder = hVar;
        this.$type = nortonSecurityTip;
    }

    public final void invoke() {
        NortonSecurityAdapter nortonSecurityAdapter = this.this$0;
        ImageView imageView = this.$holder.S().f51795d;
        f0.o(imageView, "holder.itemBinding.tipCloseIv");
        nortonSecurityAdapter.O(imageView, this.$type);
    }
}
