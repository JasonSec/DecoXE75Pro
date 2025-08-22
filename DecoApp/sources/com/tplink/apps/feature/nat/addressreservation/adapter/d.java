package com.tplink.apps.feature.nat.addressreservation.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.t;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import y7.o;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 62\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u000478\u001e$B%\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010#¢\u0006\u0004\b4\u00105J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aR\u0019\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010(\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00069"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/d;", "Landroidx/recyclerview/widget/t;", "Lcom/tplink/apps/feature/nat/addressreservation/bean/IpReservationItem;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/design/list/d;", "holder", "", "position", "Lkotlin/d1;", "q", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/d$b;", "p", "o", "item", "x", "t", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "getItemViewType", "viewHolder", "onBindViewHolder", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/d$d;", "itemClickListener", "w", "Landroid/view/View$OnLongClickListener;", "itemLongClickListener", "y", "Landroid/content/Context;", "c", "Landroid/content/Context;", "n", "()Landroid/content/Context;", "context", "", "d", "Ljava/lang/Boolean;", "s", "()Ljava/lang/Boolean;", "isReadOnly", "Landroid/util/SparseBooleanArray;", "e", "Landroid/util/SparseBooleanArray;", "checkStateArray", "f", "I", "itemViewType", "g", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/d$d;", "h", "Landroid/view/View$OnLongClickListener;", "<init>", "(Landroid/content/Context;ILjava/lang/Boolean;)V", "i", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class d extends t<IpReservationItem, RecyclerView.a0> {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f32335i = new a((u) null);

    /* renamed from: j  reason: collision with root package name */
    public static final int f32336j = 0;

    /* renamed from: k  reason: collision with root package name */
    public static final int f32337k = 1;

    /* renamed from: l  reason: collision with root package name */
    public static final int f32338l = 2;

    /* renamed from: m  reason: collision with root package name */
    public static final int f32339m = 3;

    /* renamed from: n  reason: collision with root package name */
    private static sb.c f32340n;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Context f32341c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Boolean f32342d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final SparseBooleanArray f32343e;

    /* renamed from: f  reason: collision with root package name */
    private int f32344f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private C0302d f32345g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private View.OnLongClickListener f32346h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/d$a;", "", "", "VIEW_TYPE_CHECKED", "I", "VIEW_TYPE_CHECKED_CUSTOM", "VIEW_TYPE_CHECKED_TITLE", "VIEW_TYPE_UNCHECKED", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/d$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Ly7/o;", "I", "Ly7/o;", "S", "()Ly7/o;", "T", "(Ly7/o;)V", "binding", "itemBinding", "<init>", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private o I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull o oVar) {
            super(oVar.getRoot());
            f0.p(oVar, "itemBinding");
            this.I = oVar;
        }

        @NotNull
        public final o S() {
            return this.I;
        }

        public final void T(@NotNull o oVar) {
            f0.p(oVar, "<set-?>");
            this.I = oVar;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0017¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/d$c;", "Landroidx/recyclerview/widget/j$f;", "Lcom/tplink/apps/feature/nat/addressreservation/bean/IpReservationItem;", "oldItem", "newItem", "", "e", "d", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends j.f<IpReservationItem> {
        @SuppressLint({"DiffUtilEquals"})
        /* renamed from: d */
        public boolean a(@NotNull IpReservationItem ipReservationItem, @NotNull IpReservationItem ipReservationItem2) {
            f0.p(ipReservationItem, "oldItem");
            f0.p(ipReservationItem2, "newItem");
            return (ipReservationItem.V() == null && ipReservationItem2.V() == null) ? ipReservationItem == ipReservationItem2 : f0.g(ipReservationItem, ipReservationItem2);
        }

        /* renamed from: e */
        public boolean b(@NotNull IpReservationItem ipReservationItem, @NotNull IpReservationItem ipReservationItem2) {
            f0.p(ipReservationItem, "oldItem");
            f0.p(ipReservationItem2, "newItem");
            return f0.g(ipReservationItem.V(), ipReservationItem2.V());
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/adapter/d$d;", "", "Landroid/view/View;", "v", "Lkotlin/d1;", "b", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.feature.nat.addressreservation.adapter.d$d  reason: collision with other inner class name */
    public interface C0302d {
        void a(@Nullable View view);

        void b(@Nullable View view);
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/addressreservation/adapter/d$e", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f32347a;

        e(d dVar) {
            this.f32347a = dVar;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            Object tag = compoundButton.getTag();
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                d dVar = this.f32347a;
                int intValue = num.intValue();
                if (z10) {
                    dVar.f32343e.put(intValue, true);
                } else {
                    dVar.f32343e.delete(intValue);
                }
            }
        }
    }

    public d(@Nullable Context context, int i10, @Nullable Boolean bool) {
        super(new c());
        this.f32341c = context;
        this.f32342d = bool;
        this.f32343e = new SparseBooleanArray();
        this.f32344f = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Context context, int i10, Boolean bool, int i11, u uVar) {
        this(context, i10, (i11 & 4) != 0 ? Boolean.FALSE : bool);
    }

    private final void o(com.tplink.design.list.d dVar, int i10) {
        int i11;
        ImageView imageView;
        Object f10 = f(i10);
        f0.o(f10, "getItem(position)");
        IpReservationItem ipReservationItem = (IpReservationItem) f10;
        dVar.T().setActionMode(0);
        if (getItemViewType(i10) == 2) {
            imageView = dVar.T().getStartIcon();
            i11 = b7.a.c(ipReservationItem.L());
        } else {
            imageView = dVar.T().getStartIcon();
            i11 = b7.a.d(ipReservationItem.L(), ipReservationItem.Y());
        }
        imageView.setImageResource(i11);
        dVar.T().getStartIcon().setVisibility(0);
        if (getItemViewType(i10) != 2) {
            if (ipReservationItem.K() == null) {
                dVar.T().getTitle().setText(c.k.client_type_other);
            } else {
                dVar.T().getTitle().setText(ipReservationItem.K());
            }
            dVar.T().getContent().setText(dVar.f13134a.getContext().getString(c.e.mp_wl_address_reservation_ip_with_placeholder, new Object[]{ipReservationItem.S()}));
            dVar.T().getDetail().setText(dVar.f13134a.getContext().getString(c.e.mp_wl_address_reservation_mac_with_placeholder, new Object[]{ipReservationItem.Q()}));
            dVar.T().getDetail().setVisibility(0);
        } else {
            dVar.T().getTitle().setText(ipReservationItem.Q());
            dVar.T().getContent().setText(ipReservationItem.S());
            dVar.T().getDetail().setVisibility(8);
        }
        x(dVar, ipReservationItem);
        dVar.T().setTag(ipReservationItem);
        t(dVar);
    }

    private final void p(b bVar, int i10) {
        Integer num;
        Resources resources;
        Resources resources2;
        ViewGroup.LayoutParams layoutParams = bVar.S().f35447b.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Context context = this.f32341c;
        Integer num2 = null;
        if (context == null || (resources2 = context.getResources()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(resources2.getDimensionPixelOffset(i10 == 0 ? b.f.tpds_card_view_tip_spacing : b.f.tpds_card_view_tip_spacing_width));
        }
        Context context2 = this.f32341c;
        if (!(context2 == null || (resources = context2.getResources()) == null)) {
            num2 = Integer.valueOf(resources.getDimensionPixelOffset(b.f.tpds_card_view_tip_spacing));
        }
        if (!(num == null || num2 == null)) {
            marginLayoutParams.setMargins(0, num.intValue(), 0, num2.intValue());
        }
        bVar.S().f35447b.setLayoutParams(marginLayoutParams);
    }

    private final void q(com.tplink.design.list.d dVar, int i10) {
        Object f10 = f(i10);
        f0.o(f10, "getItem(position)");
        IpReservationItem ipReservationItem = (IpReservationItem) f10;
        if (i10 >= getItemCount() - 1 || getItemCount() < 2) {
            dVar.T().K(i10 != getItemCount() - 1);
        } else if (getItemViewType(i10 + 1) == 3) {
            dVar.T().K(false);
        } else {
            dVar.T().K(true);
        }
        dVar.T().setActionMode(2);
        dVar.T().getStartIcon().setImageResource(b7.a.c(ipReservationItem.L()));
        dVar.T().getStartIcon().setVisibility(0);
        if (ipReservationItem.K() == null) {
            dVar.T().getTitle().setText(c.k.client_type_other);
        } else {
            dVar.T().getTitle().setText(ipReservationItem.K());
        }
        dVar.T().getContent().setText(dVar.f13134a.getContext().getString(c.e.mp_wl_address_reservation_ip_with_placeholder, new Object[]{ipReservationItem.S()}));
        dVar.T().getDetail().setText(dVar.f13134a.getContext().getString(c.e.mp_wl_address_reservation_mac_with_placeholder, new Object[]{ipReservationItem.Q()}));
        dVar.T().getDetail().setVisibility(0);
        dVar.T().setTag(ipReservationItem);
        dVar.T().setOnClickListener(new c(this));
        dVar.T().setOnLongClickListener((View.OnLongClickListener) null);
        dVar.T().getActionCheckbox().setTag(Integer.valueOf(i10));
        dVar.T().getActionCheckbox().setOnUserCheckedChangeListener((com.tplink.design.extentions.b) null);
        dVar.T().getActionCheckbox().setClickable(false);
        dVar.T().getActionCheckbox().setOnUserCheckedChangeListener(new e(this));
        dVar.T().getActionCheckbox().setChecked(this.f32343e.get(i10, false));
    }

    /* access modifiers changed from: private */
    public static final void r(d dVar, View view) {
        TPCheckbox actionCheckbox;
        TPCheckbox actionCheckbox2;
        if (f32340n == null) {
            f32340n = new sb.c();
        }
        boolean z10 = true;
        if (!f32340n.b(sb.d.b("com/tplink/apps/feature/nat/addressreservation/adapter/IpReservationRecyclerAdapter", "handleUncheckedViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(dVar, "this$0");
            f0.p(view, "v");
            boolean z11 = view instanceof TPThreeLineItemView;
            TPThreeLineItemView tPThreeLineItemView = null;
            TPThreeLineItemView tPThreeLineItemView2 = z11 ? (TPThreeLineItemView) view : null;
            if (tPThreeLineItemView2 == null || (actionCheckbox2 = tPThreeLineItemView2.getActionCheckbox()) == null || !actionCheckbox2.isChecked()) {
                z10 = false;
            }
            if (z10) {
                if (z11) {
                    tPThreeLineItemView = (TPThreeLineItemView) view;
                }
                if (!(tPThreeLineItemView == null || (actionCheckbox = tPThreeLineItemView.getActionCheckbox()) == null)) {
                    actionCheckbox.toggle();
                }
                C0302d dVar2 = dVar.f32345g;
                if (dVar2 != null) {
                    dVar2.b(view);
                }
            }
        }
    }

    private final void t(com.tplink.design.list.d dVar) {
        dVar.T().setOnClickListener(new a(dVar, this));
        dVar.T().setOnLongClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void u(com.tplink.design.list.d dVar, d dVar2, View view) {
        C0302d dVar3;
        if (f32340n == null) {
            f32340n = new sb.c();
        }
        if (!f32340n.b(sb.d.b("com/tplink/apps/feature/nat/addressreservation/adapter/IpReservationRecyclerAdapter", "setHolderItemClickListener$lambda$1", new Object[]{view}))) {
            f0.p(dVar, "$holder");
            f0.p(dVar2, "this$0");
            Object tag = dVar.T().getTag();
            String str = null;
            IpReservationItem ipReservationItem = tag instanceof IpReservationItem ? (IpReservationItem) tag : null;
            if ((ipReservationItem != null ? ipReservationItem.K() : null) != null) {
                C0302d dVar4 = dVar2.f32345g;
                if (dVar4 != null) {
                    dVar4.b(view);
                    return;
                }
                return;
            }
            if (ipReservationItem != null) {
                str = ipReservationItem.S();
            }
            if (str != null && (dVar3 = dVar2.f32345g) != null) {
                dVar3.a(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean v(d dVar, View view) {
        f0.p(dVar, "this$0");
        View.OnLongClickListener onLongClickListener = dVar.f32346h;
        return onLongClickListener != null && onLongClickListener.onLongClick(view);
    }

    private final void x(com.tplink.design.list.d dVar, IpReservationItem ipReservationItem) {
        int i10;
        TPThreeLineItemView tPThreeLineItemView;
        Boolean Z = ipReservationItem.Z();
        Boolean bool = Boolean.TRUE;
        if (f0.g(Z, bool) && f0.g(ipReservationItem.W(), bool)) {
            dVar.T().K(false);
            tPThreeLineItemView = dVar.T();
            i10 = c.f.mp_shape_card_background_both_corner;
        } else if (f0.g(ipReservationItem.Z(), bool)) {
            dVar.T().K(true);
            tPThreeLineItemView = dVar.T();
            i10 = c.f.mp_shape_card_background_top_corner;
        } else if (f0.g(ipReservationItem.W(), bool)) {
            dVar.T().K(false);
            tPThreeLineItemView = dVar.T();
            i10 = c.f.mp_shape_card_background_bottom_corner;
        } else {
            dVar.T().K(true);
            tPThreeLineItemView = dVar.T();
            i10 = c.f.mp_shape_card_background_no_corner;
        }
        tPThreeLineItemView.setBackgroundResource(i10);
    }

    public int getItemViewType(int i10) {
        if (this.f32344f == 1) {
            return 1;
        }
        Object f10 = f(i10);
        f0.o(f10, "getItem(position)");
        IpReservationItem ipReservationItem = (IpReservationItem) f10;
        if (ipReservationItem.K() != null) {
            return 0;
        }
        return ipReservationItem.S() != null ? 2 : 3;
    }

    @Nullable
    public final Context n() {
        return this.f32341c;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "viewHolder");
        if (this.f32344f == 1) {
            q((com.tplink.design.list.d) a0Var, i10);
        } else if (getItemViewType(i10) == 3) {
            p((b) a0Var, i10);
        } else {
            o((com.tplink.design.list.d) a0Var, i10);
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 != 3) {
            return com.tplink.design.list.d.J.a(viewGroup);
        }
        o d10 = o.d(LayoutInflater.from(this.f32341c), viewGroup, false);
        f0.o(d10, "inflate(LayoutInflater.f…(context), parent, false)");
        return new b(d10);
    }

    @Nullable
    public final Boolean s() {
        return this.f32342d;
    }

    public final void w(@Nullable C0302d dVar) {
        this.f32345g = dVar;
    }

    public final void y(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f32346h = onLongClickListener;
    }
}
