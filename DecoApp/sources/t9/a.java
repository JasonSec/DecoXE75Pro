package t9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.telephony.model.TelephonyFeatureCategory;
import com.tplink.apps.design.c;
import com.tplink.design.list.TPTwoLineItemView;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import s6.b;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b%\u0010&J\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0014\u0010\u0015\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013J\u001a\u0010\u001a\u001a\u00020\u00072\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lt9/a;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lt9/a$a;", "", "position", "Ls6/a;", "featureBean", "Lkotlin/d1;", "e", "Landroid/view/ViewGroup;", "parent", "viewType", "g", "holder", "f", "getItemCount", "Landroid/view/View$OnClickListener;", "itemClickListener", "h", "", "telephonyFeatureBeans", "i", "", "Lcom/tplink/apps/data/telephony/model/TelephonyFeatureCategory;", "Ls6/b;", "tipBeanMap", "j", "", "a", "Ljava/util/List;", "telephonyFeatureBeanList", "", "b", "Ljava/util/Map;", "telephonyFeatureTipBeanMap", "c", "Landroid/view/View$OnClickListener;", "<init>", "()V", "telephony_release"}, k = 1, mv = {1, 7, 1})
public final class a extends RecyclerView.Adapter<C0422a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<s6.a> f51923a = new ArrayList();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<TelephonyFeatureCategory, b> f51924b = new EnumMap(TelephonyFeatureCategory.class);
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f51925c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lt9/a$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Ls9/b;", "I", "Ls9/b;", "S", "()Ls9/b;", "binding", "<init>", "(Ls9/b;)V", "telephony_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: t9.a$a  reason: collision with other inner class name */
    public static final class C0422a extends RecyclerView.a0 {
        @NotNull
        private final s9.b I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0422a(@NotNull s9.b bVar) {
            super(bVar.getRoot());
            f0.p(bVar, "binding");
            this.I = bVar;
        }

        @NotNull
        public final s9.b S() {
            return this.I;
        }
    }

    private final void e(C0422a aVar, int i10, s6.a aVar2) {
        TPTwoLineItemView tPTwoLineItemView;
        int i11;
        int i12;
        int i13;
        TPTwoLineItemView tPTwoLineItemView2;
        ViewGroup.LayoutParams layoutParams = aVar.S().f51908b.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        int dimensionPixelSize = aVar.S().f51908b.getResources().getDimensionPixelSize(b.f.tpds_card_view_spacing);
        layoutParams2.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
        if (i10 >= getItemCount() - 1 || aVar2.r() != this.f51923a.get(i10 + 1).r()) {
            layoutParams2.bottomMargin = dimensionPixelSize;
            aVar.S().f51908b.K(false);
            if (i10 == 0 || ((i12 = i10 - 1) >= 0 && aVar2.r() != this.f51923a.get(i12).r())) {
                tPTwoLineItemView = aVar.S().f51908b;
                i11 = c.f.mp_shape_card_background_both_corner;
            } else {
                tPTwoLineItemView = aVar.S().f51908b;
                i11 = c.f.mp_shape_card_background_bottom_corner;
            }
            tPTwoLineItemView.setBackgroundResource(i11);
            s6.b bVar = this.f51924b.get(aVar2.r());
            if (bVar != null) {
                Integer g10 = bVar.g();
                if (g10 != null) {
                    aVar.S().f51909c.setText(g10.intValue());
                }
                if (bVar.g() == null) {
                    aVar.S().f51909c.setText(bVar.h());
                    d1 d1Var = d1.f92397a;
                }
                TextView textView = aVar.S().f51909c;
                f0.o(textView, "binding.mpFeatureTipTv");
                textView.setVisibility(0);
            }
            if (this.f51924b.get(aVar2.r()) == null) {
                TextView textView2 = aVar.S().f51909c;
                f0.o(textView2, "binding.mpFeatureTipTv");
                textView2.setVisibility(8);
                d1 d1Var2 = d1.f92397a;
            }
        } else {
            layoutParams2.bottomMargin = 0;
            aVar.S().f51908b.K(true);
            int i14 = i10 - 1;
            if (i14 < 0 || aVar2.r() == this.f51923a.get(i14).r()) {
                tPTwoLineItemView2 = aVar.S().f51908b;
                i13 = c.f.mp_shape_card_background_no_corner;
            } else {
                tPTwoLineItemView2 = aVar.S().f51908b;
                i13 = c.f.mp_shape_card_background_top_corner;
            }
            tPTwoLineItemView2.setBackgroundResource(i13);
            TextView textView3 = aVar.S().f51909c;
            f0.o(textView3, "binding.mpFeatureTipTv");
            textView3.setVisibility(8);
        }
        aVar.S().f51908b.setLayoutParams(layoutParams2);
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull C0422a aVar, int i10) {
        f0.p(aVar, "holder");
        s6.a aVar2 = this.f51923a.get(i10);
        s9.b S = aVar.S();
        S.f51908b.setTag(aVar2);
        Integer x10 = aVar2.x();
        if (x10 != null) {
            S.f51908b.setTitleText(x10.intValue());
        }
        if (aVar2.s() != null) {
            TPTwoLineItemView tPTwoLineItemView = S.f51908b;
            Integer s10 = aVar2.s();
            f0.m(s10);
            tPTwoLineItemView.setContentText(s10.intValue());
        } else {
            S.f51908b.setContentText(aVar2.t());
        }
        S.f51908b.setOnClickListener(this.f51925c);
        S.f51908b.setEnabled(!f0.g(aVar2.y(), Boolean.TRUE));
        e(aVar, i10, aVar2);
    }

    @NotNull
    /* renamed from: g */
    public C0422a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        s9.b d10 = s9.b.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(\n            Lay…, parent, false\n        )");
        return new C0422a(d10);
    }

    public int getItemCount() {
        return this.f51923a.size();
    }

    public final void h(@Nullable View.OnClickListener onClickListener) {
        this.f51925c = onClickListener;
    }

    public final void i(@NotNull List<s6.a> list) {
        f0.p(list, "telephonyFeatureBeans");
        this.f51923a.clear();
        this.f51923a.addAll(list);
        y.k0(this.f51923a);
        notifyDataSetChanged();
    }

    public final void j(@NotNull Map<TelephonyFeatureCategory, s6.b> map) {
        f0.p(map, "tipBeanMap");
        this.f51924b.clear();
        this.f51924b.putAll(map);
        notifyDataSetChanged();
    }
}
