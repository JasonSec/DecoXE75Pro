package com.tplink.design.list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import pb.b;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/tplink/design/list/c;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/design/list/TPSingleLineItemView;", "I", "Lcom/tplink/design/list/TPSingleLineItemView;", "T", "()Lcom/tplink/design/list/TPSingleLineItemView;", "lineItem", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "J", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class c extends RecyclerView.a0 {
    @NotNull
    public static final a J = new a((u) null);
    @NotNull
    private final TPSingleLineItemView I;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/design/list/c$a;", "", "Landroid/view/ViewGroup;", "parent", "Lcom/tplink/design/list/c;", "a", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final c a(@NotNull ViewGroup viewGroup) {
            f0.p(viewGroup, "parent");
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_layout_list_item_single_line, viewGroup, false);
            f0.o(inflate, "from(parent.context)\n   …ngle_line, parent, false)");
            return new c(inflate);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull View view) {
        super(view);
        f0.p(view, "itemView");
        this.I = (TPSingleLineItemView) view;
    }

    @JvmStatic
    @NotNull
    public static final c S(@NotNull ViewGroup viewGroup) {
        return J.a(viewGroup);
    }

    @NotNull
    public final TPSingleLineItemView T() {
        return this.I;
    }
}
