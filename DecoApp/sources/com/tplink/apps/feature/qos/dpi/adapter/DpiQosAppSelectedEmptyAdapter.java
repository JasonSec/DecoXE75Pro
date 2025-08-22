package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.blank.TPBlankView;
import k8.v;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\u0010\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppSelectedEmptyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/content/Context;", "context", "Landroid/text/SpannableStringBuilder;", "e", "Landroid/view/ViewGroup;", "parent", "", "position", "onCreateViewHolder", "viewHolder", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "Landroid/view/View$OnClickListener;", "l", "f", "", "show", "g", "a", "Landroid/view/View$OnClickListener;", "mAppAddClickListener", "b", "Z", "mShowBlankView", "<init>", "()V", "EmptyViewHolder", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosAppSelectedEmptyAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f38289a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f38290b;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppSelectedEmptyAdapter$EmptyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/v;", "I", "Lkotlin/p;", "S", "()Lk8/v;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class EmptyViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public EmptyViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            this.I = r.a(new DpiQosAppSelectedEmptyAdapter$EmptyViewHolder$itemBinding$2(view));
        }

        @NotNull
        public final v S() {
            return (v) this.I.getValue();
        }
    }

    private final SpannableStringBuilder e(Context context) {
        a aVar = a.f29779a;
        String string = context.getString(c.k.parent_control_add_apps);
        f0.o(string, "context.getString(com.tp….parent_control_add_apps)");
        return aVar.z(context, string, c.f.mp_svg_add, true);
    }

    public final void f(@Nullable View.OnClickListener onClickListener) {
        this.f38289a = onClickListener;
    }

    public final void g(boolean z10) {
        this.f38290b = z10;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f38290b ? 1 : 0;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "viewHolder");
        EmptyViewHolder emptyViewHolder = (EmptyViewHolder) a0Var;
        emptyViewHolder.S().f48606b.setBlankLabel(c.g.qos_add_app_accelerate);
        emptyViewHolder.S().f48606b.setBlankActionTextVisibility(true);
        Context context = emptyViewHolder.f13134a.getContext();
        f0.o(context, "emptyHolder.itemView.context");
        SpannableStringBuilder e10 = e(context);
        if (e10 != null) {
            emptyViewHolder.S().f48606b.setBlankActionText((CharSequence) e10);
        }
        TPBlankView tPBlankView = emptyViewHolder.S().f48606b;
        String string = emptyViewHolder.f13134a.getContext().getString(c.k.parent_control_add_apps);
        f0.o(string, "emptyHolder.itemView.con….parent_control_add_apps)");
        tPBlankView.setBlankActionContentDescription(string);
        emptyViewHolder.S().f48606b.setBlankActionClickListener(this.f38289a);
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_blank_view, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…lank_view, parent, false)");
        return new EmptyViewHolder(inflate);
    }
}
