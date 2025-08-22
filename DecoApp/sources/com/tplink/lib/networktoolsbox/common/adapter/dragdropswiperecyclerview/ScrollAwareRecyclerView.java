package com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.lib.networktoolsbox.common.adapter.dragdropswiperecyclerview.listener.OnListScrollListener;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u000e\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/ScrollAwareRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView$q;", "listener", "Lkotlin/d1;", "addOnScrollListener", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnListScrollListener;", "a", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnListScrollListener;", "getScrollListener", "()Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnListScrollListener;", "setScrollListener", "(Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/listener/OnListScrollListener;)V", "scrollListener", "com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/ScrollAwareRecyclerView$a", "b", "Lcom/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/ScrollAwareRecyclerView$a;", "internalListScrollListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public class ScrollAwareRecyclerView extends RecyclerView {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private OnListScrollListener f53884a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f53885b;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/lib/networktoolsbox/common/adapter/dragdropswiperecyclerview/ScrollAwareRecyclerView$a", "Landroidx/recyclerview/widget/RecyclerView$q;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "newState", "Lkotlin/d1;", "onScrollStateChanged", "dx", "dy", "onScrolled", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ScrollAwareRecyclerView f53886a;

        a(ScrollAwareRecyclerView scrollAwareRecyclerView) {
            this.f53886a = scrollAwareRecyclerView;
        }

        public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i10) {
            OnListScrollListener.ScrollState scrollState;
            OnListScrollListener onListScrollListener;
            f0.p(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 0) {
                onListScrollListener = this.f53886a.getScrollListener();
                if (onListScrollListener != null) {
                    scrollState = OnListScrollListener.ScrollState.IDLE;
                } else {
                    return;
                }
            } else if (i10 == 1) {
                onListScrollListener = this.f53886a.getScrollListener();
                if (onListScrollListener != null) {
                    scrollState = OnListScrollListener.ScrollState.DRAGGING;
                } else {
                    return;
                }
            } else if (i10 == 2 && (onListScrollListener = this.f53886a.getScrollListener()) != null) {
                scrollState = OnListScrollListener.ScrollState.SETTLING;
            } else {
                return;
            }
            onListScrollListener.b(scrollState);
        }

        public void onScrolled(@NotNull RecyclerView recyclerView, int i10, int i11) {
            OnListScrollListener scrollListener;
            OnListScrollListener.ScrollDirection scrollDirection;
            OnListScrollListener scrollListener2;
            OnListScrollListener.ScrollDirection scrollDirection2;
            f0.p(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (i11 > 0) {
                scrollListener2 = this.f53886a.getScrollListener();
                if (scrollListener2 != null) {
                    scrollDirection2 = OnListScrollListener.ScrollDirection.DOWN;
                } else {
                    return;
                }
            } else if (i11 < 0) {
                scrollListener2 = this.f53886a.getScrollListener();
                if (scrollListener2 != null) {
                    scrollDirection2 = OnListScrollListener.ScrollDirection.UP;
                    i11 = -i11;
                } else {
                    return;
                }
            } else {
                if (i10 > 0) {
                    scrollListener = this.f53886a.getScrollListener();
                    if (scrollListener != null) {
                        scrollDirection = OnListScrollListener.ScrollDirection.RIGHT;
                    } else {
                        return;
                    }
                } else if (i10 < 0 && (scrollListener = this.f53886a.getScrollListener()) != null) {
                    scrollDirection = OnListScrollListener.ScrollDirection.LEFT;
                    i10 = -i10;
                } else {
                    return;
                }
                scrollListener.a(scrollDirection, i10);
                return;
            }
            scrollListener2.a(scrollDirection2, i11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScrollAwareRecyclerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScrollAwareRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScrollAwareRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        a aVar = new a(this);
        this.f53885b = aVar;
        super.addOnScrollListener(aVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ScrollAwareRecyclerView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Deprecated(message = "Use the property scrollListener instead.", replaceWith = @ReplaceWith(expression = "scrollListener", imports = {}))
    public void addOnScrollListener(@NotNull RecyclerView.q qVar) {
        f0.p(qVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        throw new UnsupportedOperationException("Only the property scrollListener can be used to add a scroll listener here.");
    }

    @Nullable
    public final OnListScrollListener getScrollListener() {
        return this.f53884a;
    }

    public final void setScrollListener(@Nullable OnListScrollListener onListScrollListener) {
        this.f53884a = onListScrollListener;
    }
}
