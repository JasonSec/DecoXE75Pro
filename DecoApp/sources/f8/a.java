package f8;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0015J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lf8/a;", "Landroidx/recyclerview/widget/t;", "Ld6/a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Lcom/tplink/design/list/e;", "j", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "Landroid/content/Context;", "c", "Landroid/content/Context;", "context", "<init>", "()V", "(Landroid/content/Context;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class a extends t<d6.a, RecyclerView.a0> {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Context f33122c;

    public a() {
        super(new b());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context) {
        this();
        f0.p(context, "context");
        this.f33122c = context;
    }

    public int getItemCount() {
        return e().size();
    }

    @NotNull
    /* renamed from: j */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        String str;
        f0.p(a0Var, "holder");
        d6.a aVar = (d6.a) e().get(i10);
        if (a0Var instanceof e) {
            b7.a.p(a0Var, i10, getItemCount(), 0, 4, (Object) null);
            if (i10 == e().size() - 1) {
                ((e) a0Var).T().K(false);
            } else {
                ((e) a0Var).T().K(true);
            }
            e eVar = (e) a0Var;
            TPTwoLineItemView T = eVar.T();
            Context context = this.f33122c;
            if (context != null) {
                str = context.getString(c.e.mp_wl_port_map_content, new Object[]{aVar.i(), aVar.j()});
            } else {
                str = null;
            }
            T.setContentText(str);
            eVar.T().setTitleText(aVar.k());
            eVar.T().setTagText(aVar.n());
            eVar.T().setVisibility(0);
        }
    }
}
