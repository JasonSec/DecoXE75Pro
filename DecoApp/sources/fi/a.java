package fi;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.design.list.c;
import com.tplink.tpm5.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b#\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006$"}, d2 = {"Lfi/a;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "g", "holder", "position", "Lkotlin/d1;", "f", "getItemCount", "", "getItemId", "Landroid/view/View$OnClickListener;", "listener", "h", "", "type", "j", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "i", "(Ljava/lang/String;)V", "b", "Landroid/view/View$OnClickListener;", "", "c", "Ljava/util/List;", "keyList", "d", "titleList", "<init>", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends RecyclerView.Adapter<c> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f66144a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f66145b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f66146c = CollectionsKt__CollectionsKt.M("auto", "vertical", "horizontal");
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<Integer> f66147d = CollectionsKt__CollectionsKt.M(Integer.valueOf(R.string.advanced_ipv6_address_type_auto), Integer.valueOf(R.string.smart_antenna_vertical_polarization), Integer.valueOf(R.string.smart_antenna_horizontal_polarization));

    public a(@NotNull String str) {
        f0.p(str, "type");
        this.f66144a = str;
    }

    @NotNull
    public final String e() {
        return this.f66144a;
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        cVar.T().setTitleText(this.f66147d.get(i10).intValue());
        cVar.T().setActionChecked(f0.g(this.f66146c.get(i10), this.f66144a));
        cVar.T().setTag(this.f66146c.get(i10));
        cVar.T().setOnClickListener(this.f66145b);
        if (i10 == getItemCount() - 1) {
            cVar.T().K(false);
        }
    }

    @NotNull
    /* renamed from: g */
    public c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        c a10 = c.J.a(viewGroup);
        a10.T().setActionMode(1);
        a10.T().getActionRadio().setClickable(false);
        return a10;
    }

    public int getItemCount() {
        return this.f66146c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public final void h(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f66145b = onClickListener;
    }

    public final void i(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f66144a = str;
    }

    public final void j(@NotNull String str) {
        f0.p(str, "type");
        this.f66144a = str;
        notifyItemRangeChanged(0, getItemCount());
    }
}
