package q7;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.internet.wan.model.a;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\"\u0010#J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0014\u0010\u0013\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0017j\b\u0012\u0004\u0012\u00020\u0011`\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lq7/g;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "holder", "position", "Lkotlin/d1;", "f", "getItemCount", "", "mac", "k", "", "Lcom/tplink/apps/data/internet/wan/model/a;", "list", "i", "Landroid/view/View$OnClickListener;", "listener", "j", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mClients", "b", "Landroid/view/View$OnClickListener;", "mClickListener", "c", "Ljava/lang/String;", "mSelectedMac", "<init>", "()V", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class g extends RecyclerView.Adapter<e> {

    /* renamed from: d  reason: collision with root package name */
    private static c f34737d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<a> f34738a = new ArrayList<>();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f34739b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f34740c;

    /* access modifiers changed from: private */
    public static final void g(g gVar, a aVar, View view) {
        if (f34737d == null) {
            f34737d = new c();
        }
        if (!f34737d.b(d.b("com/tplink/apps/feature/internet/wan/adapter/InternetMacCloneClientAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(gVar, "this$0");
            f0.p(aVar, "$bean");
            gVar.f34740c = aVar.g();
            gVar.notifyDataSetChanged();
            View.OnClickListener onClickListener = gVar.f34739b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        a aVar = this.f34738a.get(i10);
        f0.o(aVar, "mClients[position]");
        a aVar2 = aVar;
        TPTwoLineItemView T = eVar.T();
        T.setTag(aVar2.g());
        T.getTitle().setText(aVar2.h());
        T.setContentText(aVar2.g());
        T.setStartIcon(aVar2.f());
        boolean z10 = true;
        T.setActionMode(1);
        T.setActionChecked(f0.g(aVar2.g(), this.f34740c));
        T.getActionRadio().setClickable(false);
        T.setOnClickListener(new f(this, aVar2));
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        r7.a.e(eVar, i10, getItemCount(), 0);
    }

    public int getItemCount() {
        return this.f34738a.size();
    }

    @NotNull
    /* renamed from: h */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void i(@NotNull List<a> list) {
        f0.p(list, "list");
        this.f34738a.clear();
        this.f34738a.addAll(list);
        notifyDataSetChanged();
    }

    public final void j(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f34739b = onClickListener;
    }

    public final void k(@Nullable String str) {
        this.f34740c = str;
        notifyDataSetChanged();
    }
}
