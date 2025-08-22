package com.skydoves.progressview;

import gm.l;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/skydoves/progressview/ProgressView$setOnProgressChangeListener$1", "Lcom/skydoves/progressview/OnProgressChangeListener;", "", "progress", "Lkotlin/d1;", "onChange", "progressview_release"}, k = 1, mv = {1, 4, 0})
public final class ProgressView$setOnProgressChangeListener$1 implements OnProgressChangeListener {
    final /* synthetic */ l $block;

    ProgressView$setOnProgressChangeListener$1(l lVar) {
        this.$block = lVar;
    }

    public void onChange(float f10) {
        this.$block.invoke(Float.valueOf(f10));
    }
}
