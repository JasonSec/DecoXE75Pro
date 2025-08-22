package jc;

import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.guiding.model.PrivacyItem;
import gm.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012:\b\u0002\u0010\u0018\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rRF\u0010\u0018\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0019j\b\u0012\u0004\u0012\u00020\u000e`\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b¨\u0006\u001f"}, d2 = {"Ljc/b;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "holder", "position", "Lkotlin/d1;", "f", "getItemCount", "", "Lcom/tplink/lib/networktoolsbox/ui/guiding/model/PrivacyItem;", "list", "i", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "b", "a", "Lgm/p;", "onCheckBlock", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "mList", "<init>", "(Ljava/util/List;Lgm/p;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class b extends RecyclerView.Adapter<c> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final p<Boolean, Integer, d1> f67056a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<PrivacyItem> f67057b;

    public b() {
        this((List) null, (p) null, 3, (u) null);
    }

    public b(@Nullable List<PrivacyItem> list, @Nullable p<? super Boolean, ? super Integer, d1> pVar) {
        this.f67056a = pVar;
        ArrayList<PrivacyItem> arrayList = new ArrayList<>();
        this.f67057b = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(List list, p pVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : pVar);
    }

    /* access modifiers changed from: private */
    public static final void g(b bVar, int i10, CompoundButton compoundButton, boolean z10) {
        f0.p(bVar, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        p<Boolean, Integer, d1> pVar = bVar.f67056a;
        if (pVar != null) {
            pVar.invoke(Boolean.valueOf(z10), Integer.valueOf(i10));
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        PrivacyItem privacyItem = this.f67057b.get(i10);
        f0.o(privacyItem, "mList[position]");
        TPSingleLineItemView T = cVar.T();
        T.setClickable(false);
        T.getTitle().setText(privacyItem.getTitle());
        T.getTitle().setTextSize(14.0f);
        T.getActionCheckbox().setOnCheckedChangeListener(new a(this, i10));
        T.setActionMode(2);
        T.K(false);
        T.setBackgroundResource(c.f.tools_color_card_background);
    }

    public int getItemCount() {
        return this.f67057b.size();
    }

    @NotNull
    /* renamed from: h */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    public final void i(@NotNull List<PrivacyItem> list) {
        f0.p(list, "list");
        this.f67057b.clear();
        this.f67057b.addAll(list);
        notifyDataSetChanged();
    }
}
