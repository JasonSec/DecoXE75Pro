package p7;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import b7.a;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lp7/e;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "getItemCount", "holder", "position", "Lkotlin/d1;", "f", "", "needHide", "i", "Landroid/view/View$OnClickListener;", "listener", "j", "a", "Landroid/view/View$OnClickListener;", "b", "Z", "isNeedHide", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class e extends RecyclerView.Adapter<c> {

    /* renamed from: c  reason: collision with root package name */
    private static sb.c f34696c;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f34697a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f34698b;

    /* access modifiers changed from: private */
    public static final void g(e eVar, View view) {
        if (f34696c == null) {
            f34696c = new sb.c();
        }
        if (!f34696c.b(d.b("com/tplink/apps/feature/internet/multiwan/adapter/InternetProfileAddAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(eVar, "this$0");
            View.OnClickListener onClickListener = eVar.f34697a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        TPSingleLineItemView T = cVar.T();
        T.setTitleText(c.d.mp_wl_add_profile);
        TextViewCompat.E(T.getTitle(), b.p.Widget_TPDesign_TextView_Highlight_Subtitle1);
        T.setStartIcon(c.f.mp_svg_add);
        T.setActionMode(0);
        T.setOnClickListener(new d(this));
        int dimensionPixelOffset = T.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_16);
        ViewGroup.LayoutParams layoutParams = T.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        T.setLayoutParams(marginLayoutParams);
        T.K(false);
        a.o(cVar, i10, getItemCount(), 0);
        r7.a.g(cVar, !this.f34698b);
    }

    public int getItemCount() {
        return 1;
    }

    @NotNull
    /* renamed from: h */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    public final void i(boolean z10) {
        if (this.f34698b != z10) {
            this.f34698b = z10;
            notifyDataSetChanged();
        }
    }

    public final void j(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f34697a = onClickListener;
    }
}
