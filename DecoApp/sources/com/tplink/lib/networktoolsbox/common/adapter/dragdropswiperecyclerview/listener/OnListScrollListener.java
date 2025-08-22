package com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.listener;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\u000b\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¨\u0006\r"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnListScrollListener;", "", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnListScrollListener$ScrollDirection;", "scrollDirection", "", "distance", "Lkotlin/d1;", "a", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnListScrollListener$ScrollState;", "scrollState", "b", "ScrollDirection", "ScrollState", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public interface OnListScrollListener {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnListScrollListener$ScrollDirection;", "", "(Ljava/lang/String;I)V", "UP", "DOWN", "LEFT", "RIGHT", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ScrollDirection {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnListScrollListener$ScrollState;", "", "(Ljava/lang/String;I)V", "IDLE", "DRAGGING", "SETTLING", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ScrollState {
        IDLE,
        DRAGGING,
        SETTLING
    }

    void a(@NotNull ScrollDirection scrollDirection, int i10);

    void b(@NotNull ScrollState scrollState);
}
