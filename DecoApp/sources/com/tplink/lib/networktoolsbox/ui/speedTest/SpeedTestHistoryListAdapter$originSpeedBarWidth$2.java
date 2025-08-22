package com.tplink.lib.networktoolsbox.ui.speedTest;

import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Float;"}, k = 3, mv = {1, 7, 1})
final class SpeedTestHistoryListAdapter$originSpeedBarWidth$2 extends Lambda implements a<Float> {
    final /* synthetic */ SpeedTestHistoryListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryListAdapter$originSpeedBarWidth$2(SpeedTestHistoryListAdapter speedTestHistoryListAdapter) {
        super(0);
        this.this$0 = speedTestHistoryListAdapter;
    }

    @NotNull
    /* renamed from: a */
    public final Float invoke() {
        return Float.valueOf(this.this$0.f54635a.getResources().getDimension(c.g.tools_speed_bar_width));
    }
}
