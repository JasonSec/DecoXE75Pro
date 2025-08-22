package ej;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.list.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import sb.d;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B#\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lej/b;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "getItemCount", "holder", "position", "Lkotlin/d1;", "f", "Lej/b$a;", "listener", "i", "", "", "a", "Ljava/util/List;", "list", "b", "actions", "c", "Lej/b$a;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends RecyclerView.Adapter<c> {

    /* renamed from: d  reason: collision with root package name */
    private static sb.c f80303d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f80304a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f80305b;

    /* renamed from: c  reason: collision with root package name */
    private a f80306c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lej/b$a;", "", "", "action", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i10);
    }

    public b(@NotNull List<String> list, @NotNull List<Integer> list2) {
        f0.p(list, "list");
        f0.p(list2, "actions");
        this.f80304a = list;
        this.f80305b = list2;
    }

    /* access modifiers changed from: private */
    public static final void g(b bVar, int i10, View view) {
        if (f80303d == null) {
            f80303d = new sb.c();
        }
        if (!f80303d.b(d.b("com/tplink/tpm5/component/more/vpn/adapter/VPNTypeSelectAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            a aVar = bVar.f80306c;
            if (aVar != null) {
                if (aVar == null) {
                    f0.S(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                    aVar = null;
                }
                aVar.a(bVar.f80305b.get(i10).intValue());
            }
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        TextView textView;
        int i11;
        f0.p(cVar, "holder");
        cVar.T().K(false);
        cVar.T().setTitleText(this.f80304a.get(i10));
        Context context = cVar.T().getContext();
        if (this.f80305b.get(i10).intValue() == -1) {
            textView = cVar.T().getTitle();
            i11 = ContextCompat.getColor(context, nk.b.q(context));
        } else {
            textView = cVar.T().getTitle();
            i11 = ik.b.c(context, nk.b.i(context));
        }
        textView.setTextColor(i11);
        cVar.T().setOnClickListener(new a(this, i10));
    }

    public int getItemCount() {
        return this.f80304a.size();
    }

    @NotNull
    /* renamed from: h */
    public c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return c.J.a(viewGroup);
    }

    public final void i(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f80306c = aVar;
    }
}
