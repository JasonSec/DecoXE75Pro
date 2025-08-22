package d8;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.tplink.design.list.TPSingleLineItemView;
import e8.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Ld8/f;", "Landroidx/recyclerview/widget/t;", "Le8/c;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "position", "k", "holder", "Lkotlin/d1;", "j", "Landroid/view/View$OnClickListener;", "itemClickListener", "l", "c", "Landroid/view/View$OnClickListener;", "<init>", "()V", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class f extends t<c, com.tplink.design.list.c> {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f33089c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Ld8/f$a;", "Landroidx/recyclerview/widget/j$f;", "Le8/c;", "oldBean", "newBean", "", "e", "d", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends j.f<c> {
        /* renamed from: d */
        public boolean a(@NotNull c cVar, @NotNull c cVar2) {
            f0.p(cVar, "oldBean");
            f0.p(cVar2, "newBean");
            return f0.g(cVar, cVar2);
        }

        /* renamed from: e */
        public boolean b(@NotNull c cVar, @NotNull c cVar2) {
            f0.p(cVar, "oldBean");
            f0.p(cVar2, "newBean");
            return f0.g(cVar.e(), cVar2.e());
        }
    }

    public f() {
        super(new a());
    }

    /* renamed from: j */
    public void onBindViewHolder(@NotNull com.tplink.design.list.c cVar, int i10) {
        f0.p(cVar, "holder");
        List e10 = e();
        f0.o(e10, "currentList");
        c cVar2 = (c) CollectionsKt___CollectionsKt.R2(e10, i10);
        if (cVar2 != null) {
            TPSingleLineItemView T = cVar.T();
            boolean z10 = true;
            if (i10 == getItemCount() - 1) {
                z10 = false;
            }
            T.K(z10);
            cVar.T().getTitle().setText(cVar2.e());
            cVar.T().getActionRadio().setChecked(cVar2.f());
            cVar.T().getActionRadio().setClickable(false);
            cVar.f13134a.setTag(cVar2);
            cVar.f13134a.setOnClickListener(this.f33089c);
        }
    }

    @NotNull
    /* renamed from: k */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        com.tplink.design.list.c a10 = com.tplink.design.list.c.J.a(viewGroup);
        a10.T().setActionMode(1);
        return a10;
    }

    public final void l(@Nullable View.OnClickListener onClickListener) {
        this.f33089c = onClickListener;
    }
}
