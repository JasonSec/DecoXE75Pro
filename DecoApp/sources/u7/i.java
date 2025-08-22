package u7;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.feature.iptv.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lu7/i;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "getItemCount", "holder", "position", "Lkotlin/d1;", "f", "Landroid/view/View$OnClickListener;", "listener", "i", "a", "Landroid/view/View$OnClickListener;", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class i extends RecyclerView.Adapter<c> {

    /* renamed from: b  reason: collision with root package name */
    private static sb.c f35116b;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private View.OnClickListener f35117a;

    /* access modifiers changed from: private */
    public static final void g(i iVar, View view) {
        if (f35116b == null) {
            f35116b = new sb.c();
        }
        if (!f35116b.b(d.b("com/tplink/apps/feature/iptv/multiwan/adapter/IPTVVendorIDAddAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(iVar, "this$0");
            View.OnClickListener onClickListener = iVar.f35117a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        TPSingleLineItemView T = cVar.T();
        T.setTitleText(c.C0298c.mp_wl_iptv_add_vendor_id_title);
        TextViewCompat.E(T.getTitle(), b.p.Widget_TPDesign_TextView_Highlight_Body1);
        T.setOnClickListener(new h(this));
        T.K(false);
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

    public final void i(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f35117a = onClickListener;
    }
}
