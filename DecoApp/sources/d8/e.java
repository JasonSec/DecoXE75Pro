package d8;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Ld8/e;", "Landroidx/recyclerview/widget/t;", "Le8/b;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "m", "holder", "position", "Lkotlin/d1;", "k", "Ld8/e$a;", "listener", "n", "c", "Ld8/e$a;", "itemClickListener", "<init>", "()V", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class e extends t<e8.b, c> {

    /* renamed from: d  reason: collision with root package name */
    private static sb.c f33087d;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private a f33088c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Ld8/e$a;", "", "Le8/b;", "bean", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull e8.b bVar);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Ld8/e$b;", "Landroidx/recyclerview/widget/j$f;", "Le8/b;", "oldBean", "newBean", "", "e", "d", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends j.f<e8.b> {
        /* renamed from: d */
        public boolean a(@NotNull e8.b bVar, @NotNull e8.b bVar2) {
            f0.p(bVar, "oldBean");
            f0.p(bVar2, "newBean");
            return f0.g(bVar, bVar2);
        }

        /* renamed from: e */
        public boolean b(@NotNull e8.b bVar, @NotNull e8.b bVar2) {
            f0.p(bVar, "oldBean");
            f0.p(bVar2, "newBean");
            return f0.g(bVar.g(), bVar2.g());
        }
    }

    public e() {
        super(new b());
    }

    /* access modifiers changed from: private */
    public static final void l(e eVar, e8.b bVar, View view) {
        if (f33087d == null) {
            f33087d = new sb.c();
        }
        if (!f33087d.b(d.b("com/tplink/apps/feature/nat/porttriggering/adapter/PortTriggeringProtocolAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(eVar, "this$0");
            f0.p(bVar, "$bean");
            a aVar = eVar.f33088c;
            if (aVar != null) {
                aVar.a(bVar);
            }
        }
    }

    /* renamed from: k */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        e8.b bVar = (e8.b) f(i10);
        if (bVar != null) {
            cVar.T().getTitle().setText(bVar.g());
            cVar.T().getActionRadio().setClickable(false);
            cVar.T().getActionRadio().setChecked(bVar.h());
            cVar.T().setOnClickListener(new d(this, bVar));
        }
    }

    @NotNull
    /* renamed from: m */
    public c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        c a10 = c.J.a(viewGroup);
        a10.T().setActionMode(1);
        return a10;
    }

    public final void n(@Nullable a aVar) {
        this.f33088c = aVar;
    }
}
