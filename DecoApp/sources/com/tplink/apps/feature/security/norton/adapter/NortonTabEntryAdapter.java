package com.tplink.apps.feature.security.norton.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.feature.security.norton.bean.NortonTabEntryType;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p8.d;
import q8.v;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0019\u001b B\u001d\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0004J\u0014\u0010\u0018\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u001ej\b\u0012\u0004\u0012\u00020\u0016`\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter$c;", "holder", "", "isNortonSecurityServicePro", "Lkotlin/d1;", "i", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "getItemCount", "position", "f", "Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter$b;", "listener", "j", "newStatus", "l", "", "Lp8/d;", "list", "k", "a", "Z", "b", "Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter$b;", "onItemClickListener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "items", "<init>", "(Ljava/util/List;Z)V", "d", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class NortonTabEntryAdapter extends RecyclerView.Adapter<c> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f39648d = new a((u) null);

    /* renamed from: e  reason: collision with root package name */
    public static final float f39649e = 25.0f;

    /* renamed from: f  reason: collision with root package name */
    public static final float f39650f = 12.0f;

    /* renamed from: g  reason: collision with root package name */
    public static final float f39651g = 6.0f;

    /* renamed from: h  reason: collision with root package name */
    private static sb.c f39652h;

    /* renamed from: a  reason: collision with root package name */
    private boolean f39653a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private b f39654b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<d> f39655c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter$a;", "", "", "LAY_INSET_12", "F", "LAY_INSET_25", "LAY_INSET_6", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter$b;", "", "Lp8/d;", "entry", "Lkotlin/d1;", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull d dVar);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter$c;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lq8/v;", "I", "Lq8/v;", "S", "()Lq8/v;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "J", "a", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends RecyclerView.a0 {
        @NotNull
        public static final a J = new a((u) null);
        @NotNull
        private final v I;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter$c$a;", "", "Landroid/content/Context;", "mContext", "Landroid/view/ViewGroup;", "root", "Lcom/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter$c;", "a", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }

            @NotNull
            public final c a(@NotNull Context context, @Nullable ViewGroup viewGroup) {
                f0.p(context, "mContext");
                View inflate = LayoutInflater.from(context).inflate(c.d.mp_hs_security_norton_item_norton_tap_item, viewGroup, false);
                f0.o(inflate, "from(mContext)\n         …on_tap_item, root, false)");
                return new c(inflate);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            v a10 = v.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final v S() {
            return this.I;
        }
    }

    public NortonTabEntryAdapter(@NotNull List<d> list, boolean z10) {
        f0.p(list, "list");
        this.f39653a = z10;
        ArrayList<d> arrayList = new ArrayList<>();
        this.f39655c = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    /* access modifiers changed from: private */
    public static final void g(d dVar, c cVar, NortonTabEntryAdapter nortonTabEntryAdapter, View view) {
        if (f39652h == null) {
            f39652h = new sb.c();
        }
        if (!f39652h.b(sb.d.b("com/tplink/apps/feature/security/norton/adapter/NortonTabEntryAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(dVar, "$entry");
            f0.p(cVar, "$holder");
            f0.p(nortonTabEntryAdapter, "this$0");
            if (dVar.g()) {
                dVar.k(false);
                cVar.S().f51802c.setVisibility(8);
            }
            b bVar = nortonTabEntryAdapter.f39654b;
            if (bVar != null) {
                bVar.a(dVar);
            }
        }
    }

    private final void i(c cVar, boolean z10) {
        LayerDrawable layerDrawable;
        Drawable b10 = e.a.b(cVar.S().f51801b.getContext(), c.b.mp_hs_security_norton_svg_subscribe);
        if (b10 != null) {
            if (z10) {
                Drawable drawable = cVar.S().f51801b.getStartIcon().getDrawable();
                f0.o(drawable, "holder.itemBinding.item.getStartIcon().drawable");
                Drawable[] drawableArr = {b10, drawable};
                layerDrawable.setLayerInsetBottom(0, com.tplink.libtputility.platform.a.b(cVar.S().f51801b.getContext(), 25.0f));
                layerDrawable.setLayerInsetStart(0, com.tplink.libtputility.platform.a.b(cVar.S().f51801b.getContext(), 25.0f));
            } else {
                Drawable drawable2 = cVar.S().f51801b.getStartIcon().getDrawable();
                f0.o(drawable2, "holder.itemBinding.item.getStartIcon().drawable");
                layerDrawable = new LayerDrawable(new Drawable[]{drawable2});
            }
            layerDrawable.setLayerInset(z10 ? 1 : 0, 0, com.tplink.libtputility.platform.a.b(cVar.S().f51801b.getContext(), 6.0f), com.tplink.libtputility.platform.a.b(cVar.S().f51801b.getContext(), 12.0f), com.tplink.libtputility.platform.a.b(cVar.S().f51801b.getContext(), 6.0f));
            cVar.S().f51801b.setStartIcon((Drawable) layerDrawable);
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull c cVar, int i10) {
        f0.p(cVar, "holder");
        d dVar = this.f39655c.get(i10);
        Context context = cVar.S().f51801b.getContext();
        NortonTabEntryType j10 = dVar.j();
        NortonTabEntryType nortonTabEntryType = NortonTabEntryType.REALTIME_PROTECTION;
        int i11 = 8;
        if (j10 != nortonTabEntryType || !this.f39653a) {
            cVar.S().f51801b.getTitle().setText(dVar.i());
            cVar.S().f51801b.getLabel().setVisibility(8);
            cVar.S().f51801b.setStartIcon(dVar.h());
            i(cVar, false);
        } else {
            cVar.S().f51801b.getTitle().setText(dVar.i());
            cVar.S().f51801b.getLabel().setText(c.g.mp_hs_security_norton_security_active);
            cVar.S().f51801b.getLabel().setVisibility(0);
            cVar.S().f51801b.setStartIcon(dVar.h());
            i(cVar, true);
            TPTwoLineItemView tPTwoLineItemView = cVar.S().f51801b;
            f0.o(tPTwoLineItemView, "holder.itemBinding.item");
            g.g(tPTwoLineItemView).r(new NortonTabEntryAdapter$onBindViewHolder$1$1(context, dVar));
        }
        if (!dVar.g() || dVar.j() != nortonTabEntryType) {
            cVar.S().f51802c.setVisibility(8);
        } else {
            cVar.S().f51802c.setVisibility(0);
            TPTwoLineItemView tPTwoLineItemView2 = cVar.S().f51801b;
            f0.o(tPTwoLineItemView2, "holder.itemBinding.item");
            g.g(tPTwoLineItemView2).r(new NortonTabEntryAdapter$onBindViewHolder$1$2(context, dVar));
        }
        MaterialDivider divider = cVar.S().f51801b.getDivider();
        if (i10 != CollectionsKt__CollectionsKt.H(this.f39655c)) {
            i11 = 0;
        }
        divider.setVisibility(i11);
        cVar.S().f51801b.setOnClickListener(new o(dVar, cVar, this));
    }

    public int getItemCount() {
        return this.f39655c.size();
    }

    @NotNull
    /* renamed from: h */
    public c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        c.a aVar = c.J;
        Context context = viewGroup.getContext();
        f0.o(context, "parent.context");
        c a10 = aVar.a(context, viewGroup);
        TPTwoLineItemView tPTwoLineItemView = a10.S().f51801b;
        f0.o(tPTwoLineItemView, "viewHolder.itemBinding.item");
        g.g(tPTwoLineItemView).g();
        return a10;
    }

    public final void j(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f39654b = bVar;
    }

    public final void k(@NotNull List<d> list) {
        f0.p(list, "list");
        this.f39655c.clear();
        this.f39655c.addAll(list);
        notifyDataSetChanged();
    }

    public final void l(boolean z10) {
        if (this.f39653a != z10) {
            this.f39653a = z10;
            Iterator<d> it2 = this.f39655c.iterator();
            boolean z11 = false;
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                }
                if (it2.next().j() == NortonTabEntryType.REALTIME_PROTECTION) {
                    break;
                }
                i10++;
            }
            if (i10 >= 0 && i10 < this.f39655c.size()) {
                z11 = true;
            }
            if (z11) {
                notifyItemChanged(i10);
            }
        }
    }
}
