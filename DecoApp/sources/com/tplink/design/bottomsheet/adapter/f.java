package com.tplink.design.bottomsheet.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 &2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0005\u0015\u0018\u001b\"&B'\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b$\u0010%J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u001c\u0010\u0011\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0019¨\u0006'"}, d2 = {"Lcom/tplink/design/bottomsheet/adapter/f;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/bottomsheet/adapter/f$e;", "", "width", "Lkotlin/d1;", "i", "Lcom/tplink/design/bottomsheet/adapter/g;", "listener", "j", "position", "getItemViewType", "Landroid/view/ViewGroup;", "parent", "viewType", "h", "holder", "g", "getItemCount", "", "Lcom/tplink/design/bottomsheet/adapter/e;", "a", "Ljava/util/List;", "mItems", "b", "I", "mMode", "c", "Lcom/tplink/design/bottomsheet/adapter/g;", "f", "()Lcom/tplink/design/bottomsheet/adapter/g;", "k", "(Lcom/tplink/design/bottomsheet/adapter/g;)V", "mListener", "d", "mItemWidth", "<init>", "(Ljava/util/List;ILcom/tplink/design/bottomsheet/adapter/g;)V", "e", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class f extends RecyclerView.Adapter<e> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f46058e = new a((u) null);

    /* renamed from: f  reason: collision with root package name */
    private static final int f46059f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static final int f46060g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static final int f46061h = 2;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final List<e> f46062a;

    /* renamed from: b  reason: collision with root package name */
    private final int f46063b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private g f46064c;

    /* renamed from: d  reason: collision with root package name */
    private int f46065d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/design/bottomsheet/adapter/f$a;", "", "", "TYPE_DIVIDER", "I", "TYPE_HEADER", "TYPE_ITEM", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/design/bottomsheet/adapter/f$b;", "Lcom/tplink/design/bottomsheet/adapter/f$e;", "Lcom/tplink/design/bottomsheet/adapter/f;", "Lcom/tplink/design/bottomsheet/adapter/c;", "item", "Lkotlin/d1;", "T", "Landroid/view/View;", "J", "Landroid/view/View;", "S", "()Landroid/view/View;", "U", "(Landroid/view/View;)V", "divider", "<init>", "(Lcom/tplink/design/bottomsheet/adapter/f;Landroid/view/View;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends e {
        @NotNull
        private View J;
        final /* synthetic */ f K;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull f fVar, View view) {
            super(view);
            f0.p(view, "divider");
            this.K = fVar;
            this.J = view;
        }

        @NotNull
        public final View S() {
            return this.J;
        }

        public final void T(@NotNull c cVar) {
            f0.p(cVar, "item");
            int a10 = cVar.a();
            if (a10 != 0) {
                this.J.setBackgroundResource(a10);
            }
        }

        public final void U(@NotNull View view) {
            f0.p(view, "<set-?>");
            this.J = view;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/design/bottomsheet/adapter/f$c;", "Lcom/tplink/design/bottomsheet/adapter/f$e;", "Lcom/tplink/design/bottomsheet/adapter/f;", "Lcom/tplink/design/bottomsheet/adapter/d;", "item", "Lkotlin/d1;", "T", "Landroid/widget/TextView;", "J", "Landroid/widget/TextView;", "S", "()Landroid/widget/TextView;", "U", "(Landroid/widget/TextView;)V", "textView", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/design/bottomsheet/adapter/f;Landroid/view/View;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public final class c extends e {
        @NotNull
        private TextView J;
        final /* synthetic */ f K;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(@NotNull f fVar, View view) {
            super(view);
            f0.p(view, "itemView");
            this.K = fVar;
            View findViewById = view.findViewById(b.h.textView);
            f0.o(findViewById, "itemView.findViewById(R.id.textView)");
            this.J = (TextView) findViewById;
        }

        @NotNull
        public final TextView S() {
            return this.J;
        }

        public final void T(@NotNull d dVar) {
            f0.p(dVar, "item");
            this.J.setText(dVar.getTitle());
            int a10 = dVar.a();
            if (a10 != 0) {
                this.J.setTextColor(a10);
            }
        }

        public final void U(@NotNull TextView textView) {
            f0.p(textView, "<set-?>");
            this.J = textView;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0004\u0018\u00002\u00060\u0001R\u00020\u00022\u00020\u0003B\u0011\b\u0000\u0012\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/design/bottomsheet/adapter/f$d;", "Lcom/tplink/design/bottomsheet/adapter/f$e;", "Lcom/tplink/design/bottomsheet/adapter/f;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/design/bottomsheet/adapter/h;", "item", "Lkotlin/d1;", "U", "Landroid/view/View;", "v", "onClick", "Landroidx/appcompat/widget/AppCompatImageView;", "J", "Landroidx/appcompat/widget/AppCompatImageView;", "S", "()Landroidx/appcompat/widget/AppCompatImageView;", "V", "(Landroidx/appcompat/widget/AppCompatImageView;)V", "imageView", "Landroid/widget/TextView;", "K", "Landroid/widget/TextView;", "T", "()Landroid/widget/TextView;", "W", "(Landroid/widget/TextView;)V", "textView", "itemView", "<init>", "(Lcom/tplink/design/bottomsheet/adapter/f;Landroid/view/View;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public final class d extends e implements View.OnClickListener {
        @NotNull
        private AppCompatImageView J;
        @NotNull
        private TextView K;
        final /* synthetic */ f L;
        private sb.c M;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(@NotNull f fVar, View view) {
            super(view);
            f0.p(view, "itemView");
            this.L = fVar;
            view.setOnClickListener(this);
            View findViewById = view.findViewById(b.h.imageView);
            f0.o(findViewById, "itemView.findViewById(R.id.imageView)");
            this.J = (AppCompatImageView) findViewById;
            View findViewById2 = view.findViewById(b.h.textView);
            f0.o(findViewById2, "itemView.findViewById(R.id.textView)");
            this.K = (TextView) findViewById2;
        }

        @NotNull
        public final AppCompatImageView S() {
            return this.J;
        }

        @NotNull
        public final TextView T() {
            return this.K;
        }

        public final void U(@NotNull h hVar) {
            f0.p(hVar, "item");
            this.J.setImageDrawable(hVar.b());
            this.K.setText(hVar.getTitle());
            int e10 = hVar.e();
            int a10 = hVar.a();
            if (e10 != 0) {
                this.K.setTextColor(e10);
            }
            if (a10 != 0) {
                this.f13134a.setBackgroundResource(a10);
            }
        }

        public final void V(@NotNull AppCompatImageView appCompatImageView) {
            f0.p(appCompatImageView, "<set-?>");
            this.J = appCompatImageView;
        }

        public final void W(@NotNull TextView textView) {
            f0.p(textView, "<set-?>");
            this.K = textView;
        }

        public void onClick(@NotNull View view) {
            if (this.M == null) {
                this.M = new sb.c();
            }
            if (!this.M.b(sb.d.b("com/tplink/design/bottomsheet/adapter/BottomSheetItemAdapter$ItemViewHolder", "onClick", new Object[]{view}))) {
                f0.p(view, "v");
                Object obj = this.L.f46062a.get(p());
                f0.n(obj, "null cannot be cast to non-null type com.tplink.design.bottomsheet.adapter.BottomSheetMenuItem");
                h hVar = (h) obj;
                if (this.L.f() != null) {
                    g f10 = this.L.f();
                    f0.m(f10);
                    f10.a(hVar.d());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/design/bottomsheet/adapter/f$e;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/design/bottomsheet/adapter/f;Landroid/view/View;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public class e extends RecyclerView.a0 {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(@Nullable View view) {
            super(view);
            f0.m(view);
        }
    }

    public f(@NotNull List<? extends e> list, int i10, @Nullable g gVar) {
        f0.p(list, "mItems");
        this.f46062a = list;
        this.f46063b = i10;
        this.f46064c = gVar;
    }

    @Nullable
    public final g f() {
        return this.f46064c;
    }

    /* renamed from: g */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        e eVar2 = this.f46062a.get(i10);
        if (this.f46063b != 0 || eVar.o() == 0) {
            f0.n(eVar2, "null cannot be cast to non-null type com.tplink.design.bottomsheet.adapter.BottomSheetMenuItem");
            ((d) eVar).U((h) eVar2);
        } else if (eVar.o() == 1) {
            f0.n(eVar2, "null cannot be cast to non-null type com.tplink.design.bottomsheet.adapter.BottomSheetHeader");
            ((c) eVar).T((d) eVar2);
        } else if (eVar.o() == 2) {
            f0.n(eVar2, "null cannot be cast to non-null type com.tplink.design.bottomsheet.adapter.BottomSheetDivider");
            ((b) eVar).T((c) eVar2);
        }
    }

    public int getItemCount() {
        return this.f46062a.size();
    }

    public int getItemViewType(int i10) {
        e eVar = this.f46062a.get(i10);
        if (eVar instanceof h) {
            return 0;
        }
        if (eVar instanceof c) {
            return 2;
        }
        if (eVar instanceof d) {
            return 1;
        }
        return super.getItemViewType(i10);
    }

    @NotNull
    /* renamed from: h */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        int i11 = this.f46063b;
        if (i11 == 1) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_bottomsheetbuilder_grid_item, viewGroup, false);
            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
            layoutParams.width = this.f46065d;
            inflate.setLayoutParams(layoutParams);
            f0.o(inflate, "layout");
            return new d(this, inflate);
        }
        if (i11 == 0) {
            if (i10 == 1) {
                View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_bottomsheetbuilder_list_header, viewGroup, false);
                f0.o(inflate2, "from(parent.context)\n   …st_header, parent, false)");
                return new c(this, inflate2);
            } else if (i10 == 0) {
                View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_bottomsheetbuilder_list_item, viewGroup, false);
                f0.o(inflate3, "from(parent.context)\n   …list_item, parent, false)");
                return new d(this, inflate3);
            } else if (i10 == 2) {
                View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_bottomsheetbuilder_list_divider, viewGroup, false);
                f0.o(inflate4, "from(parent.context)\n   …t_divider, parent, false)");
                return new b(this, inflate4);
            }
        }
        return new e(LayoutInflater.from(viewGroup.getContext()).inflate(b.k.tpds_bottomsheetbuilder_list_item, viewGroup, false));
    }

    public final void i(int i10) {
        this.f46065d = i10;
    }

    public final void j(@Nullable g gVar) {
        this.f46064c = gVar;
    }

    public final void k(@Nullable g gVar) {
        this.f46064c = gVar;
    }
}
