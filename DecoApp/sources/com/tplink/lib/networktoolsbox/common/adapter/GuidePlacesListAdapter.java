package com.tplink.lib.networktoolsbox.common.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014BX\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\"\u00125\b\u0002\u0010\u001e\u001a/\u0012#\u0012!\u0012\u0004\u0012\u00020\u00100\u0018j\b\u0012\u0004\u0012\u00020\u0010`\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017¢\u0006\u0004\b#\u0010$J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0014\u0010\u0012\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015RA\u0010\u001e\u001a/\u0012#\u0012!\u0012\u0004\u0012\u00020\u00100\u0018j\b\u0012\u0004\u0012\u00020\u0010`\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n\u0018\u00010\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u0018j\b\u0012\u0004\u0012\u00020\u0010`\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006%"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter$a;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "i", "holder", "position", "Lkotlin/d1;", "g", "getItemCount", "", "getItemId", "", "Lcom/tplink/lib/networktoolsbox/ui/guiding/model/GuideListItem;", "list", "j", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Lkotlin/ParameterName;", "name", "b", "Lgm/l;", "clickBlock", "c", "Ljava/util/ArrayList;", "mList", "", "<init>", "(Landroid/content/Context;Ljava/util/List;Lgm/l;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GuidePlacesListAdapter extends RecyclerView.Adapter<a> {

    /* renamed from: d  reason: collision with root package name */
    private static c f53826d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f53827a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final l<ArrayList<GuideListItem>, d1> f53828b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<GuideListItem> f53829c;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/design/list/TPSingleLineItemView;", "I", "Lcom/tplink/design/list/TPSingleLineItemView;", "S", "()Lcom/tplink/design/list/TPSingleLineItemView;", "guidePlaceIv", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final TPSingleLineItemView I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            View findViewById = view.findViewById(c.i.guide_place_iv);
            f0.o(findViewById, "itemView.findViewById(R.id.guide_place_iv)");
            this.I = (TPSingleLineItemView) findViewById;
        }

        @NotNull
        public final TPSingleLineItemView S() {
            return this.I;
        }
    }

    public GuidePlacesListAdapter(@NotNull Context context, @Nullable List<GuideListItem> list, @Nullable l<? super ArrayList<GuideListItem>, d1> lVar) {
        f0.p(context, "context");
        this.f53827a = context;
        this.f53828b = lVar;
        ArrayList<GuideListItem> arrayList = new ArrayList<>();
        this.f53829c = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GuidePlacesListAdapter(Context context, List list, l lVar, int i10, u uVar) {
        this(context, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : lVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void h(int r4, com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter r5, com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter.a r6, android.view.View r7) {
        /*
            sb.c r0 = f53826d
            if (r0 != 0) goto L_0x000b
            sb.c r0 = new sb.c
            r0.<init>()
            f53826d = r0
        L_0x000b:
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r7
            java.lang.String r7 = "com/tplink/lib/networktoolsbox/common/adapter/GuidePlacesListAdapter"
            java.lang.String r3 = "onBindViewHolder$lambda$4"
            sb.d r7 = sb.d.b(r7, r3, r1)
            sb.c r1 = f53826d
            boolean r7 = r1.b(r7)
            if (r7 == 0) goto L_0x0022
            return
        L_0x0022:
            java.lang.String r7 = "this$0"
            kotlin.jvm.internal.f0.p(r5, r7)
            java.lang.String r7 = "$holder"
            kotlin.jvm.internal.f0.p(r6, r7)
            int r7 = r5.getItemCount()
            int r7 = r7 - r0
            if (r4 != r7) goto L_0x0067
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r7 = r5.f53829c
            java.lang.Object r7 = kotlin.collections.CollectionsKt___CollectionsKt.k3(r7)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r7 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r7
            boolean r7 = r7.getChecked()
            if (r7 != 0) goto L_0x0067
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r4 = r5.f53829c
            java.util.Iterator r4 = r4.iterator()
        L_0x0047:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x0057
            java.lang.Object r6 = r4.next()
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r6 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r6
            r6.setChecked(r2)
            goto L_0x0047
        L_0x0057:
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r4 = r5.f53829c
            java.lang.Object r4 = kotlin.collections.CollectionsKt___CollectionsKt.k3(r4)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r4 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r4
            r4.setChecked(r0)
        L_0x0062:
            r5.notifyDataSetChanged()
            goto L_0x00fa
        L_0x0067:
            int r7 = r5.getItemCount()
            int r7 = r7 - r0
            if (r4 == r7) goto L_0x0098
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r7 = r5.f53829c
            java.lang.Object r7 = kotlin.collections.CollectionsKt___CollectionsKt.k3(r7)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r7 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r7
            boolean r7 = r7.getChecked()
            if (r7 == 0) goto L_0x0098
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r6 = r5.f53829c
            java.lang.Object r6 = kotlin.collections.CollectionsKt___CollectionsKt.k3(r6)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r6 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r6
            r6.setChecked(r2)
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r6 = r5.f53829c
            java.lang.Object r4 = r6.get(r4)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r4 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r4
            boolean r6 = r4.getChecked()
            r6 = r6 ^ r0
            r4.setChecked(r6)
            goto L_0x0062
        L_0x0098:
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r7 = r5.f53829c
            java.lang.Object r7 = r7.get(r4)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r7 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r7
            boolean r1 = r7.getChecked()
            r0 = r0 ^ r1
            r7.setChecked(r0)
            com.tplink.design.list.TPSingleLineItemView r7 = r6.S()
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r0 = r5.f53829c
            java.lang.Object r0 = r0.get(r4)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r0 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r0
            boolean r0 = r0.getChecked()
            if (r0 == 0) goto L_0x00c7
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r0 = r5.f53829c
            java.lang.Object r0 = r0.get(r4)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r0 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r0
            int r0 = r0.getDrawableIdChecked()
            goto L_0x00d3
        L_0x00c7:
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r0 = r5.f53829c
            java.lang.Object r0 = r0.get(r4)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r0 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r0
            int r0 = r0.getDrawableIdUncheck()
        L_0x00d3:
            r7.setBackgroundResource(r0)
            com.tplink.design.list.TPSingleLineItemView r6 = r6.S()
            android.widget.TextView r6 = r6.getTitle()
            android.content.Context r7 = r5.f53827a
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r0 = r5.f53829c
            java.lang.Object r4 = r0.get(r4)
            com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem r4 = (com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem) r4
            boolean r4 = r4.getChecked()
            if (r4 == 0) goto L_0x00f1
            int r4 = com.tplink.lib.networktoolsbox.c.f.tools_color_white
            goto L_0x00f3
        L_0x00f1:
            int r4 = com.tplink.lib.networktoolsbox.c.f.tools_textColorPrimary
        L_0x00f3:
            int r4 = androidx.core.content.ContextCompat.getColor(r7, r4)
            r6.setTextColor(r4)
        L_0x00fa:
            gm.l<java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem>, kotlin.d1> r4 = r5.f53828b
            if (r4 == 0) goto L_0x0103
            java.util.ArrayList<com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem> r5 = r5.f53829c
            r4.invoke(r5)
        L_0x0103:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter.h(int, com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter, com.tplink.lib.networktoolsbox.common.adapter.GuidePlacesListAdapter$a, android.view.View):void");
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull a aVar, int i10) {
        f0.p(aVar, "holder");
        GuideListItem guideListItem = this.f53829c.get(i10);
        f0.o(guideListItem, "mList[position]");
        GuideListItem guideListItem2 = guideListItem;
        aVar.S().setTitleText(guideListItem2.getTitle());
        aVar.S().setStartIcon(guideListItem2.getDrawableId());
        aVar.S().getTitle().setTextColor(ContextCompat.getColor(this.f53827a, guideListItem2.getChecked() ? c.f.tools_color_white : c.f.tools_textColorPrimary));
        aVar.S().setBackgroundResource(guideListItem2.getChecked() ? guideListItem2.getDrawableIdChecked() : guideListItem2.getDrawableIdUncheck());
        aVar.S().K(false);
        aVar.S().setOnClickListener(new b(i10, this, aVar));
        g.g(aVar.S()).f(new GuidePlacesListAdapter$onBindViewHolder$2(this, i10));
    }

    public int getItemCount() {
        return this.f53829c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NotNull
    /* renamed from: i */
    public a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f53827a).inflate(c.l.tools_item_guide, viewGroup, false);
        f0.o(inflate, "from(context)\n          …tem_guide, parent, false)");
        return new a(inflate);
    }

    public final void j(@NotNull List<GuideListItem> list) {
        f0.p(list, "list");
        this.f53829c.clear();
        this.f53829c.addAll(list);
        notifyDataSetChanged();
    }
}
