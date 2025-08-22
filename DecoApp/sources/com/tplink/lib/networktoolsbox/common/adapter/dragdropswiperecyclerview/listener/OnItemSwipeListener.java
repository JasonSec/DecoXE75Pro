package com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.listener;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000bJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener;", "T", "", "", "position", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener$SwipeDirection;", "direction", "item", "", "a", "(ILcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener$SwipeDirection;Ljava/lang/Object;)Z", "SwipeDirection", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public interface OnItemSwipeListener<T> {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnItemSwipeListener$SwipeDirection;", "", "(Ljava/lang/String;I)V", "RIGHT_TO_LEFT", "LEFT_TO_RIGHT", "DOWN_TO_UP", "UP_TO_DOWN", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum SwipeDirection {
        RIGHT_TO_LEFT,
        LEFT_TO_RIGHT,
        DOWN_TO_UP,
        UP_TO_DOWN
    }

    boolean a(int i10, @NotNull SwipeDirection swipeDirection, T t10);
}
