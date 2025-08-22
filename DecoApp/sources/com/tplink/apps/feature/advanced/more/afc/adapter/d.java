package com.tplink.apps.feature.advanced.more.afc.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b)\u0010*J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0006\u0010\u0014\u001a\u00020\u0005J\u0006\u0010\u0016\u001a\u00020\u0015J7\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00182\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010(\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/adapter/d;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/content/Context;", "context", "", "channelOption", "", "f", "Landroid/view/ViewGroup;", "parent", "viewType", "k", "holder", "position", "Lkotlin/d1;", "i", "getItemCount", "", "getItemId", "g", "", "h", "channel", "", "afcChannels", "supportChannels", "m", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/d$a;", "itemUpdateListener", "l", "a", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/d$a;", "b", "Ljava/util/List;", "channelItems", "c", "d", "I", "currentChannel", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class d extends RecyclerView.Adapter<c> {

    /* renamed from: e  reason: collision with root package name */
    private static sb.c f29889e;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private a f29890a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f29891b = new ArrayList();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<Integer> f29892c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private int f29893d;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/adapter/d$a;", "", "", "channel", "Lkotlin/d1;", "a", "more_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i10);
    }

    private final String f(Context context, int i10) {
        if (!this.f29892c.contains(Integer.valueOf(i10))) {
            return String.valueOf(i10);
        }
        s0 s0Var = s0.f92571a;
        String format = String.format(Locale.getDefault(), "%d (%s)", Arrays.copyOf(new Object[]{Integer.valueOf(i10), context.getString(c.g.mp_ad_afc_title)}, 2));
        f0.o(format, "format(locale, format, *args)");
        return format;
    }

    /* access modifiers changed from: private */
    public static final void j(d dVar, int i10, View view) {
        if (f29889e == null) {
            f29889e = new sb.c();
        }
        if (!f29889e.b(sb.d.b("com/tplink/apps/feature/advanced/more/afc/adapter/ChannelAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(dVar, "this$0");
            dVar.f29893d = i10;
            a aVar = dVar.f29890a;
            if (aVar != null) {
                aVar.a(i10);
            }
            dVar.notifyDataSetChanged();
        }
    }

    public final int g() {
        return this.f29893d;
    }

    public int getItemCount() {
        return this.f29891b.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public final boolean h() {
        return this.f29892c.contains(Integer.valueOf(this.f29893d));
    }

    /* renamed from: i */
    public void onBindViewHolder(@NotNull com.tplink.design.list.c cVar, int i10) {
        f0.p(cVar, "holder");
        int intValue = this.f29891b.get(i10).intValue();
        boolean z10 = false;
        cVar.T().setActionChecked(this.f29893d == intValue);
        TPSingleLineItemView T = cVar.T();
        Context context = cVar.T().getContext();
        f0.o(context, "holder.lineItem.context");
        T.setTitleText(f(context, intValue));
        cVar.T().setOnClickListener(new c(this, intValue));
        b7.a.p(cVar, i10, getItemCount(), 0, 4, (Object) null);
        TPSingleLineItemView T2 = cVar.T();
        if (i10 + 1 > getItemCount()) {
            z10 = true;
        }
        T2.K(z10);
    }

    @NotNull
    /* renamed from: k */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        com.tplink.design.list.c a10 = com.tplink.design.list.c.J.a(viewGroup);
        a10.T().setActionMode(1);
        a10.T().getActionRadio().setClickable(false);
        return a10;
    }

    public final void l(@NotNull a aVar) {
        f0.p(aVar, "itemUpdateListener");
        this.f29890a = aVar;
    }

    public final void m(@Nullable Integer num, @Nullable List<Integer> list, @Nullable List<Integer> list2) {
        this.f29892c.clear();
        if (list != null) {
            this.f29892c.addAll(list);
        }
        this.f29891b.clear();
        if (list2 != null) {
            this.f29891b.addAll(list2);
            y.k0(this.f29891b);
        }
        this.f29893d = 0;
        if (num != null) {
            int intValue = num.intValue();
            if (this.f29891b.contains(Integer.valueOf(intValue))) {
                this.f29893d = intValue;
            }
        }
        notifyDataSetChanged();
    }
}
