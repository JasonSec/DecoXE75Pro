package u7;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.feature.iptv.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001f"}, d2 = {"Lu7/g;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "getItemCount", "holder", "position", "Lkotlin/d1;", "g", "", "", "list", "m", "Landroid/view/View$OnClickListener;", "listener", "k", "l", "", "a", "Ljava/util/List;", "mIDList", "b", "Landroid/view/View$OnClickListener;", "c", "longClickListener", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class g extends RecyclerView.Adapter<e> {

    /* renamed from: d  reason: collision with root package name */
    private static c f35111d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f35112a = new ArrayList();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f35113b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f35114c;

    /* access modifiers changed from: private */
    public static final void h(g gVar, int i10, View view) {
        if (f35111d == null) {
            f35111d = new c();
        }
        if (!f35111d.b(d.b("com/tplink/apps/feature/iptv/multiwan/adapter/IPTVVendorIDAdapter", "onBindViewHolder$lambda$2$lambda$0", new Object[]{view}))) {
            f0.p(gVar, "this$0");
            view.setTag(gVar.f35112a.get(i10));
            View.OnClickListener onClickListener = gVar.f35113b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean i(g gVar, int i10, View view) {
        f0.p(gVar, "this$0");
        view.setTag(gVar.f35112a.get(i10));
        View.OnClickListener onClickListener = gVar.f35114c;
        if (onClickListener == null) {
            return true;
        }
        onClickListener.onClick(view);
        return true;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        TPTwoLineItemView T = eVar.T();
        T.setTitleText(T.getContext().getString(c.C0298c.mp_wl_iptv_vendor_id_title, new Object[]{Integer.valueOf(i10 + 1)}));
        T.setContentText(this.f35112a.get(i10));
        T.setOnClickListener(new e(this, i10));
        T.setOnLongClickListener(new f(this, i10));
    }

    public int getItemCount() {
        return this.f35112a.size();
    }

    @NotNull
    /* renamed from: j */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void k(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f35113b = onClickListener;
    }

    public final void l(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f35114c = onClickListener;
    }

    public final void m(@NotNull List<String> list) {
        f0.p(list, "list");
        this.f35112a.clear();
        this.f35112a.addAll(list);
        notifyDataSetChanged();
    }
}
