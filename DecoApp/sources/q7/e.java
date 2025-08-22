package q7;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r7.a;
import sb.d;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0014\u0010\u000f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00050\u001cj\b\u0012\u0004\u0012\u00020\u0005`\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lq7/e;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "i", "getItemCount", "holder", "position", "Lkotlin/d1;", "g", "", "list", "j", "param", "l", "(Ljava/lang/Integer;)V", "f", "()Ljava/lang/Integer;", "Landroid/view/View$OnClickListener;", "listener", "k", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mIPv6InfoTypeList", "c", "Ljava/lang/Integer;", "selectedType", "d", "Landroid/view/View$OnClickListener;", "<init>", "(Landroid/content/Context;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class e extends RecyclerView.Adapter<c> {

    /* renamed from: e  reason: collision with root package name */
    private static sb.c f34730e;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f34731a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<Integer> f34732b = new ArrayList<>();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f34733c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f34734d;

    public e(@NotNull Context context) {
        f0.p(context, "mContext");
        this.f34731a = context;
    }

    /* access modifiers changed from: private */
    public static final void h(e eVar, int i10, View view) {
        if (f34730e == null) {
            f34730e = new sb.c();
        }
        if (!f34730e.b(d.b("com/tplink/apps/feature/internet/wan/adapter/InternetIPv6InfoTypeAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(eVar, "this$0");
            eVar.f34733c = Integer.valueOf(i10);
            View.OnClickListener onClickListener = eVar.f34734d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            eVar.notifyDataSetChanged();
        }
    }

    @Nullable
    public final Integer f() {
        return this.f34733c;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        Integer num = this.f34732b.get(i10);
        f0.o(num, "mIPv6InfoTypeList[position]");
        int intValue = num.intValue();
        TPSingleLineItemView T = cVar.T();
        T.setTag(Integer.valueOf(intValue));
        boolean z10 = true;
        T.setActionMode(1);
        Integer num2 = this.f34733c;
        T.setActionChecked(num2 != null && intValue == num2.intValue());
        T.setTitleText(this.f34731a.getString(intValue));
        T.setOnClickListener(new d(this, intValue));
        T.getActionRadio().setClickable(false);
        a.e(cVar, i10, getItemCount(), 0);
        TPSingleLineItemView T2 = cVar.T();
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T2.K(z10);
    }

    public int getItemCount() {
        return this.f34732b.size();
    }

    @NotNull
    /* renamed from: i */
    public c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return c.J.a(viewGroup);
    }

    public final void j(@NotNull List<Integer> list) {
        f0.p(list, "list");
        this.f34732b.clear();
        this.f34732b.addAll(list);
        notifyDataSetChanged();
    }

    public final void k(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f34734d = onClickListener;
    }

    public final void l(@Nullable Integer num) {
        this.f34733c = num;
        notifyDataSetChanged();
    }
}
