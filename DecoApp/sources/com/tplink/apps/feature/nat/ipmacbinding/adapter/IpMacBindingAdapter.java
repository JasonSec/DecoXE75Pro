package com.tplink.apps.feature.nat.ipmacbinding.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007&)./012B\u0015\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b,\u0010-J\u001c\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u001c\u0010\n\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\tR\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0014\u0010\u0010\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u000fR\u00020\u0000H\u0002J\u001c\u0010\u0015\u001a\u00020\u00052\n\u0010\u0013\u001a\u00060\u0011R\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0014\u0010 \u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ\u000e\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u001e0$j\b\u0012\u0004\u0012\u00020\u001e`%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00063"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$g;", "holder", "", "position", "Lkotlin/d1;", "w", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$f;", "u", "Lcom/tplink/design/list/d;", "m", "Lcom/tplink/design/list/e;", "p", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$e;", "s", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "attrResId", "l", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "getItemCount", "getItemViewType", "onBindViewHolder", "", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/IpMacBindingCategoryBean;", "ipMacBindingCategoryList", "y", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$d;", "listener", "x", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mIPMacBindingCategoryList", "b", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$d;", "mListener", "<init>", "(Ljava/util/List;)V", "c", "d", "e", "f", "g", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class IpMacBindingAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f32555c = new a((u) null);

    /* renamed from: d  reason: collision with root package name */
    private static final int f32556d = 0;

    /* renamed from: e  reason: collision with root package name */
    private static final int f32557e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f32558f = 2;

    /* renamed from: g  reason: collision with root package name */
    private static final int f32559g = 3;

    /* renamed from: h  reason: collision with root package name */
    private static final int f32560h = 4;

    /* renamed from: i  reason: collision with root package name */
    private static final int f32561i = 5;

    /* renamed from: j  reason: collision with root package name */
    private static sb.c f32562j;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<IpMacBindingCategoryBean> f32563a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public d f32564b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$a;", "", "", "ITEM_VIEW_TYPE_CLIENT", "I", "ITEM_VIEW_TYPE_CUSTOM", "ITEM_VIEW_TYPE_EMPTY", "ITEM_VIEW_TYPE_NOTE", "ITEM_VIEW_TYPE_SUBTITLE", "ITEM_VIEW_TYPE_TITLE", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter;Landroid/view/View;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends RecyclerView.a0 {
        final /* synthetic */ IpMacBindingAdapter I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull IpMacBindingAdapter ipMacBindingAdapter, View view) {
            super(view);
            f0.p(view, "itemView");
            this.I = ipMacBindingAdapter;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$c;", "Landroidx/recyclerview/widget/j$b;", "", "e", "d", "oldItemPosition", "newItemPosition", "", "b", "a", "", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/IpMacBindingCategoryBean;", "Ljava/util/List;", "mOldList", "mNewList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends j.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<IpMacBindingCategoryBean> f32565a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final List<IpMacBindingCategoryBean> f32566b;

        public c(@NotNull List<IpMacBindingCategoryBean> list, @NotNull List<IpMacBindingCategoryBean> list2) {
            f0.p(list, "mOldList");
            f0.p(list2, "mNewList");
            this.f32565a = list;
            this.f32566b = list2;
        }

        public boolean a(int i10, int i11) {
            IpMacBindingCategoryBean ipMacBindingCategoryBean = this.f32565a.get(i10);
            IpMacBindingCategoryBean ipMacBindingCategoryBean2 = this.f32566b.get(i11);
            IpMacBindingItem bindingItem = ipMacBindingCategoryBean.getBindingItem();
            IpMacBindingItem bindingItem2 = ipMacBindingCategoryBean2.getBindingItem();
            if (bindingItem == null && bindingItem2 == null) {
                return ipMacBindingCategoryBean.getItemCount() == ipMacBindingCategoryBean2.getItemCount() && ipMacBindingCategoryBean.isExpand() == ipMacBindingCategoryBean2.isExpand() && ipMacBindingCategoryBean.isFirst() == ipMacBindingCategoryBean2.isFirst() && ipMacBindingCategoryBean.isLast() == ipMacBindingCategoryBean2.isLast();
            }
            if (ipMacBindingCategoryBean.isFirst() == ipMacBindingCategoryBean2.isFirst() && ipMacBindingCategoryBean.isLast() == ipMacBindingCategoryBean2.isLast()) {
                String str = null;
                if (f0.g(bindingItem != null ? bindingItem.getMac() : null, bindingItem2 != null ? bindingItem2.getMac() : null)) {
                    if (f0.g(bindingItem != null ? bindingItem.getName() : null, bindingItem2 != null ? bindingItem2.getName() : null)) {
                        if (f0.g(bindingItem != null ? bindingItem.getIpAddress() : null, bindingItem2 != null ? bindingItem2.getIpAddress() : null)) {
                            String type = bindingItem != null ? bindingItem.getType() : null;
                            if (bindingItem2 != null) {
                                str = bindingItem2.getType();
                            }
                            if (f0.g(type, str)) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        public boolean b(int i10, int i11) {
            IpMacBindingCategoryBean ipMacBindingCategoryBean = this.f32565a.get(i10);
            IpMacBindingCategoryBean ipMacBindingCategoryBean2 = this.f32566b.get(i11);
            IpMacBindingItem bindingItem = ipMacBindingCategoryBean.getBindingItem();
            IpMacBindingItem bindingItem2 = ipMacBindingCategoryBean2.getBindingItem();
            if (bindingItem == null && bindingItem2 == null) {
                return ipMacBindingCategoryBean.isEmpty() == ipMacBindingCategoryBean2.isEmpty() && ipMacBindingCategoryBean.isTitle() == ipMacBindingCategoryBean2.isTitle() && ipMacBindingCategoryBean.isSubTitle() == ipMacBindingCategoryBean2.isSubTitle() && ipMacBindingCategoryBean.isNote() == ipMacBindingCategoryBean2.isNote();
            }
            if (bindingItem == null || bindingItem2 == null) {
                return false;
            }
            return f0.g(bindingItem.getIpAddress(), bindingItem2.getIpAddress());
        }

        public int d() {
            return this.f32566b.size();
        }

        public int e() {
            return this.f32565a.size();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\"\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH&J\b\u0010\u000e\u001a\u00020\u0004H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$d;", "", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/IpMacBindingCategoryBean;", "bindingCategory", "Lkotlin/d1;", "c", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "item", "b", "Landroid/view/View;", "view", "", "isShowMenu", "d", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface d {
        void a();

        void b(@Nullable IpMacBindingItem ipMacBindingItem);

        void c(@NotNull IpMacBindingCategoryBean ipMacBindingCategoryBean);

        void d(@NotNull View view, @Nullable IpMacBindingItem ipMacBindingItem, boolean z10);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$e;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "I", "Landroid/widget/TextView;", "S", "()Landroid/widget/TextView;", "noteTv", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter;Landroid/view/View;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public final class e extends RecyclerView.a0 {
        @NotNull
        private final TextView I;
        final /* synthetic */ IpMacBindingAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(@NotNull IpMacBindingAdapter ipMacBindingAdapter, View view) {
            super(view);
            f0.p(view, "itemView");
            this.J = ipMacBindingAdapter;
            View findViewById = view.findViewById(c.b.ip_mac_binding_note_tv);
            f0.o(findViewById, "itemView.findViewById(R.id.ip_mac_binding_note_tv)");
            this.I = (TextView) findViewById;
        }

        @NotNull
        public final TextView S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$f;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "I", "Landroidx/constraintlayout/widget/ConstraintLayout;", "T", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "rootView", "Landroid/widget/TextView;", "J", "Landroid/widget/TextView;", "U", "()Landroid/widget/TextView;", "subTitleTv", "Landroid/widget/ImageView;", "K", "Landroid/widget/ImageView;", "S", "()Landroid/widget/ImageView;", "listCollapseIv", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter;Landroid/view/View;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public final class f extends RecyclerView.a0 {
        @NotNull
        private final ConstraintLayout I;
        @NotNull
        private final TextView J;
        @NotNull
        private final ImageView K;
        final /* synthetic */ IpMacBindingAdapter L;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(@NotNull IpMacBindingAdapter ipMacBindingAdapter, View view) {
            super(view);
            f0.p(view, "itemView");
            this.L = ipMacBindingAdapter;
            View findViewById = view.findViewById(c.b.root_view);
            f0.o(findViewById, "itemView.findViewById(R.id.root_view)");
            this.I = (ConstraintLayout) findViewById;
            View findViewById2 = view.findViewById(c.b.ip_mac_binding_sub_title_tv);
            f0.o(findViewById2, "itemView.findViewById(R.…mac_binding_sub_title_tv)");
            this.J = (TextView) findViewById2;
            View findViewById3 = view.findViewById(c.b.list_collapse_iv);
            f0.o(findViewById3, "itemView.findViewById(R.id.list_collapse_iv)");
            this.K = (ImageView) findViewById3;
        }

        @NotNull
        public final ImageView S() {
            return this.K;
        }

        @NotNull
        public final ConstraintLayout T() {
            return this.I;
        }

        @NotNull
        public final TextView U() {
            return this.J;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$g;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/TextView;", "I", "Landroid/widget/TextView;", "S", "()Landroid/widget/TextView;", "titleTv", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter;Landroid/view/View;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public final class g extends RecyclerView.a0 {
        @NotNull
        private final TextView I;
        final /* synthetic */ IpMacBindingAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(@NotNull IpMacBindingAdapter ipMacBindingAdapter, View view) {
            super(view);
            f0.p(view, "itemView");
            this.J = ipMacBindingAdapter;
            View findViewById = view.findViewById(c.b.ip_mac_binding_title_tv);
            f0.o(findViewById, "itemView.findViewById(R.….ip_mac_binding_title_tv)");
            this.I = (TextView) findViewById;
        }

        @NotNull
        public final TextView S() {
            return this.I;
        }
    }

    public IpMacBindingAdapter(@NotNull List<IpMacBindingCategoryBean> list) {
        f0.p(list, "ipMacBindingCategoryList");
        ArrayList<IpMacBindingCategoryBean> arrayList = new ArrayList<>();
        this.f32563a = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    private final int l(Resources.Theme theme, int i10) {
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    private final void m(com.tplink.design.list.d dVar, int i10) {
        TPThreeLineItemView T;
        int i11;
        TPThreeLineItemView T2;
        int i12;
        IpMacBindingCategoryBean ipMacBindingCategoryBean = this.f32563a.get(i10);
        f0.o(ipMacBindingCategoryBean, "mIPMacBindingCategoryList[position]");
        IpMacBindingCategoryBean ipMacBindingCategoryBean2 = ipMacBindingCategoryBean;
        IpMacBindingItem bindingItem = ipMacBindingCategoryBean2.getBindingItem();
        if (bindingItem != null) {
            dVar.T().getStartIcon().setVisibility(0);
            String type = bindingItem.getType();
            if (type != null) {
                dVar.T().getStartIcon().setImageResource(b7.a.c(type));
            }
            String name = bindingItem.getName();
            if (name == null) {
                name = dVar.f13134a.getContext().getString(c.k.unknown_client_name);
                f0.o(name, "holder.itemView.context.…ring.unknown_client_name)");
            }
            dVar.T().setTitleText(name);
            dVar.T().getContent().setText(dVar.f13134a.getContext().getString(c.e.mp_wl_binding_client_item_ip, new Object[]{bindingItem.getIpAddress()}));
            dVar.T().getDetail().setText(dVar.f13134a.getContext().getString(c.e.mp_wl_binding_client_item_mac, new Object[]{bindingItem.getMac()}));
            if (!ipMacBindingCategoryBean2.isFirst() || !ipMacBindingCategoryBean2.isLast()) {
                if (ipMacBindingCategoryBean2.isFirst()) {
                    T = dVar.T();
                    i11 = c.f.mp_shape_card_background_top_corner;
                } else if (ipMacBindingCategoryBean2.isLast()) {
                    T2 = dVar.T();
                    i12 = c.f.mp_shape_card_background_bottom_corner;
                } else {
                    T = dVar.T();
                    i11 = c.f.mp_shape_card_background_no_corner;
                }
                T.setBackgroundResource(i11);
                dVar.T().K(true);
                dVar.T().setOnClickListener(new f(this, ipMacBindingCategoryBean2));
                dVar.T().setOnLongClickListener(new g(this, ipMacBindingCategoryBean2));
                com.tplink.design.util.accessibility.d r10 = com.tplink.design.util.accessibility.g.g(dVar.T()).r(new IpMacBindingAdapter$onBindClientViewHolder$4(name, dVar, bindingItem));
                int i13 = c.k.common_remove;
                String string = dVar.f13134a.getContext().getString(i13);
                f0.o(string, "holder.itemView.context.…n.R.string.common_remove)");
                r10.q(i13, string, new IpMacBindingAdapter$onBindClientViewHolder$5(this, dVar, ipMacBindingCategoryBean2));
            }
            T2 = dVar.T();
            i12 = c.f.mp_shape_card_background_both_corner;
            T2.setBackgroundResource(i12);
            dVar.T().K(false);
            dVar.T().setOnClickListener(new f(this, ipMacBindingCategoryBean2));
            dVar.T().setOnLongClickListener(new g(this, ipMacBindingCategoryBean2));
            com.tplink.design.util.accessibility.d r102 = com.tplink.design.util.accessibility.g.g(dVar.T()).r(new IpMacBindingAdapter$onBindClientViewHolder$4(name, dVar, bindingItem));
            int i132 = c.k.common_remove;
            String string2 = dVar.f13134a.getContext().getString(i132);
            f0.o(string2, "holder.itemView.context.…n.R.string.common_remove)");
            r102.q(i132, string2, new IpMacBindingAdapter$onBindClientViewHolder$5(this, dVar, ipMacBindingCategoryBean2));
        }
    }

    /* access modifiers changed from: private */
    public static final void n(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean, View view) {
        if (f32562j == null) {
            f32562j = new sb.c();
        }
        if (!f32562j.b(sb.d.b("com/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter", "onBindClientViewHolder$lambda$2", new Object[]{view}))) {
            f0.p(ipMacBindingAdapter, "this$0");
            f0.p(ipMacBindingCategoryBean, "$ipMacBindingCategory");
            d dVar = ipMacBindingAdapter.f32564b;
            if (dVar != null) {
                dVar.b(ipMacBindingCategoryBean.getBindingItem());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean o(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean, View view) {
        f0.p(ipMacBindingAdapter, "this$0");
        f0.p(ipMacBindingCategoryBean, "$ipMacBindingCategory");
        f0.p(view, "view");
        d dVar = ipMacBindingAdapter.f32564b;
        if (dVar != null) {
            dVar.d(view, ipMacBindingCategoryBean.getBindingItem(), true);
        }
        return true;
    }

    private final void p(com.tplink.design.list.e eVar, int i10) {
        TPTwoLineItemView T;
        int i11;
        TPTwoLineItemView T2;
        int i12;
        IpMacBindingCategoryBean ipMacBindingCategoryBean = this.f32563a.get(i10);
        f0.o(ipMacBindingCategoryBean, "mIPMacBindingCategoryList[position]");
        IpMacBindingCategoryBean ipMacBindingCategoryBean2 = ipMacBindingCategoryBean;
        IpMacBindingItem bindingItem = ipMacBindingCategoryBean2.getBindingItem();
        if (bindingItem != null) {
            eVar.T().getStartIcon().setVisibility(0);
            String type = bindingItem.getType();
            if (type != null) {
                eVar.T().getStartIcon().setImageResource(b7.a.c(type));
            }
            eVar.T().setTitleText(bindingItem.getMac());
            eVar.T().getContent().setVisibility(0);
            eVar.T().getContent().setText(eVar.f13134a.getContext().getString(c.e.mp_wl_binding_client_item_ip, new Object[]{bindingItem.getIpAddress()}));
            if (!ipMacBindingCategoryBean2.isFirst() || !ipMacBindingCategoryBean2.isLast()) {
                if (ipMacBindingCategoryBean2.isFirst()) {
                    T = eVar.T();
                    i11 = c.f.mp_shape_card_background_top_corner;
                } else if (ipMacBindingCategoryBean2.isLast()) {
                    T2 = eVar.T();
                    i12 = c.f.mp_shape_card_background_bottom_corner;
                } else {
                    T = eVar.T();
                    i11 = c.f.mp_shape_card_background_no_corner;
                }
                T.setBackgroundResource(i11);
                eVar.T().K(true);
                eVar.T().setOnClickListener(new d(this, ipMacBindingCategoryBean2));
                eVar.T().setOnLongClickListener(new e(this, ipMacBindingCategoryBean2));
                com.tplink.design.util.accessibility.d r10 = com.tplink.design.util.accessibility.g.g(eVar.T()).r(new IpMacBindingAdapter$onBindCustomViewHolder$4(bindingItem, eVar));
                int i13 = c.k.common_remove;
                String string = eVar.f13134a.getContext().getString(i13);
                f0.o(string, "holder.itemView.context.…n.R.string.common_remove)");
                r10.q(i13, string, new IpMacBindingAdapter$onBindCustomViewHolder$5(this, eVar, ipMacBindingCategoryBean2));
            }
            T2 = eVar.T();
            i12 = c.f.mp_shape_card_background_both_corner;
            T2.setBackgroundResource(i12);
            eVar.T().K(false);
            eVar.T().setOnClickListener(new d(this, ipMacBindingCategoryBean2));
            eVar.T().setOnLongClickListener(new e(this, ipMacBindingCategoryBean2));
            com.tplink.design.util.accessibility.d r102 = com.tplink.design.util.accessibility.g.g(eVar.T()).r(new IpMacBindingAdapter$onBindCustomViewHolder$4(bindingItem, eVar));
            int i132 = c.k.common_remove;
            String string2 = eVar.f13134a.getContext().getString(i132);
            f0.o(string2, "holder.itemView.context.…n.R.string.common_remove)");
            r102.q(i132, string2, new IpMacBindingAdapter$onBindCustomViewHolder$5(this, eVar, ipMacBindingCategoryBean2));
        }
    }

    /* access modifiers changed from: private */
    public static final void q(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean, View view) {
        if (f32562j == null) {
            f32562j = new sb.c();
        }
        if (!f32562j.b(sb.d.b("com/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter", "onBindCustomViewHolder$lambda$5", new Object[]{view}))) {
            f0.p(ipMacBindingAdapter, "this$0");
            f0.p(ipMacBindingCategoryBean, "$ipMacBindingCategory");
            d dVar = ipMacBindingAdapter.f32564b;
            if (dVar != null) {
                dVar.b(ipMacBindingCategoryBean.getBindingItem());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final boolean r(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean, View view) {
        f0.p(ipMacBindingAdapter, "this$0");
        f0.p(ipMacBindingCategoryBean, "$ipMacBindingCategory");
        f0.p(view, "view");
        d dVar = ipMacBindingAdapter.f32564b;
        if (dVar != null) {
            dVar.d(view, ipMacBindingCategoryBean.getBindingItem(), true);
        }
        return true;
    }

    private final void s(e eVar) {
        Context context = eVar.f13134a.getContext();
        TextView S = eVar.S();
        com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
        f0.o(context, "context");
        int i10 = c.e.mp_wl_ip_mac_binding_notes;
        String string = context.getString(c.e.mp_wl_address_reservation_link_text);
        f0.o(string, "context.getString(R.stri…ss_reservation_link_text)");
        Resources.Theme theme = context.getTheme();
        f0.o(theme, "context.theme");
        int l10 = l(theme, 16842907);
        Resources.Theme theme2 = context.getTheme();
        f0.o(theme2, "context.theme");
        S.setText(H.r(context, i10, string, false, l10, l(theme2, b.c.textColorLinkVariant), new h(this)));
        eVar.S().setMovementMethod(com.tplink.apps.extensions.spannable.a.H().I());
    }

    /* access modifiers changed from: private */
    public static final void t(IpMacBindingAdapter ipMacBindingAdapter, View view) {
        f0.p(ipMacBindingAdapter, "this$0");
        d dVar = ipMacBindingAdapter.f32564b;
        if (dVar != null) {
            dVar.a();
        }
    }

    private final void u(f fVar, int i10) {
        String str;
        TextView textView;
        int i11;
        ImageView imageView;
        int i12;
        ConstraintLayout constraintLayout;
        IpMacBindingCategoryBean ipMacBindingCategoryBean = this.f32563a.get(i10);
        f0.o(ipMacBindingCategoryBean, "mIPMacBindingCategoryList[position]");
        IpMacBindingCategoryBean ipMacBindingCategoryBean2 = ipMacBindingCategoryBean;
        if (ipMacBindingCategoryBean2.isCustom()) {
            textView = fVar.U();
            str = fVar.f13134a.getContext().getString(c.e.mp_wl_binding_custom_with_brackets, new Object[]{Integer.valueOf(ipMacBindingCategoryBean2.getItemCount())});
        } else {
            textView = fVar.U();
            str = fVar.f13134a.getContext().getString(c.e.mp_wl_binding_client_with_brackets, new Object[]{Integer.valueOf(ipMacBindingCategoryBean2.getItemCount())});
        }
        textView.setText(str);
        if (ipMacBindingCategoryBean2.isExpand()) {
            imageView = fVar.S();
            i11 = c.f.mp_svg_arrow_down;
        } else {
            imageView = fVar.S();
            i11 = c.f.mp_svg_arrow_end;
        }
        imageView.setImageResource(i11);
        fVar.T().setOnClickListener(new c(this, ipMacBindingCategoryBean2));
        if (ipMacBindingCategoryBean2.isFirst() && ipMacBindingCategoryBean2.isLast()) {
            constraintLayout = fVar.T();
            i12 = c.f.mp_shape_card_background_both_corner;
        } else if (ipMacBindingCategoryBean2.isFirst()) {
            constraintLayout = fVar.T();
            i12 = c.f.mp_shape_card_background_top_corner;
        } else if (ipMacBindingCategoryBean2.isLast()) {
            constraintLayout = fVar.T();
            i12 = c.f.mp_shape_card_background_bottom_corner;
        } else {
            constraintLayout = fVar.T();
            i12 = c.f.mp_shape_card_background_no_corner;
        }
        constraintLayout.setBackgroundResource(i12);
        com.tplink.design.util.accessibility.g.g(fVar.T()).r(new IpMacBindingAdapter$onBindSubtitleViewHolder$2(ipMacBindingCategoryBean2, fVar)).h(new IpMacBindingAdapter$onBindSubtitleViewHolder$3(ipMacBindingCategoryBean2, fVar)).g();
    }

    /* access modifiers changed from: private */
    public static final void v(IpMacBindingAdapter ipMacBindingAdapter, IpMacBindingCategoryBean ipMacBindingCategoryBean, View view) {
        if (f32562j == null) {
            f32562j = new sb.c();
        }
        if (!f32562j.b(sb.d.b("com/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter", "onBindSubtitleViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(ipMacBindingAdapter, "this$0");
            f0.p(ipMacBindingCategoryBean, "$ipMacBindingCategory");
            d dVar = ipMacBindingAdapter.f32564b;
            if (dVar != null) {
                dVar.c(ipMacBindingCategoryBean);
            }
        }
    }

    private final void w(g gVar, int i10) {
        IpMacBindingCategoryBean ipMacBindingCategoryBean = this.f32563a.get(i10);
        f0.o(ipMacBindingCategoryBean, "mIPMacBindingCategoryList[position]");
        IpMacBindingCategoryBean ipMacBindingCategoryBean2 = ipMacBindingCategoryBean;
        gVar.S().setText(gVar.f13134a.getContext().getString(c.e.mp_wl_binding_list_with_brackets, new Object[]{Integer.valueOf(ipMacBindingCategoryBean2.getItemCount())}));
        com.tplink.design.util.accessibility.g.g(gVar.S()).r(new IpMacBindingAdapter$onBindTitleViewHolder$1(gVar, ipMacBindingCategoryBean2)).t();
    }

    public int getItemCount() {
        return this.f32563a.size();
    }

    public int getItemViewType(int i10) {
        IpMacBindingCategoryBean ipMacBindingCategoryBean = this.f32563a.get(i10);
        f0.o(ipMacBindingCategoryBean, "mIPMacBindingCategoryList[position]");
        IpMacBindingCategoryBean ipMacBindingCategoryBean2 = ipMacBindingCategoryBean;
        if (ipMacBindingCategoryBean2.isEmpty()) {
            return 0;
        }
        if (ipMacBindingCategoryBean2.isTitle()) {
            return 1;
        }
        if (ipMacBindingCategoryBean2.isSubTitle()) {
            return 2;
        }
        if (ipMacBindingCategoryBean2.isNote()) {
            return 5;
        }
        return ipMacBindingCategoryBean2.isCustom() ? 4 : 3;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        int o10 = a0Var.o();
        if (o10 == 1) {
            w((g) a0Var, i10);
        } else if (o10 == 2) {
            u((f) a0Var, i10);
        } else if (o10 == 3) {
            m((com.tplink.design.list.d) a0Var, i10);
        } else if (o10 == 4) {
            p((com.tplink.design.list.e) a0Var, i10);
        } else if (o10 == 5) {
            s((e) a0Var);
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (i10 == 1) {
            View inflate = from.inflate(c.C0303c.mp_wl_item_ip_mac_binding_title, viewGroup, false);
            f0.o(inflate, "layoutInflater.inflate(\n…  false\n                )");
            return new g(this, inflate);
        } else if (i10 == 2) {
            View inflate2 = from.inflate(c.C0303c.mp_wl_item_ip_mac_binding_sub_title, viewGroup, false);
            f0.o(inflate2, "layoutInflater.inflate(\n…  false\n                )");
            return new f(this, inflate2);
        } else if (i10 == 3) {
            return com.tplink.design.list.d.J.a(viewGroup);
        } else {
            if (i10 == 4) {
                return com.tplink.design.list.e.J.a(viewGroup);
            }
            if (i10 != 5) {
                View inflate3 = from.inflate(c.C0303c.mp_wl_item_ip_mac_binding_empty, viewGroup, false);
                f0.o(inflate3, "layoutInflater.inflate(\n…  false\n                )");
                return new b(this, inflate3);
            }
            View inflate4 = from.inflate(c.C0303c.mp_wl_item_ip_mac_binding_note, viewGroup, false);
            f0.o(inflate4, "layoutInflater.inflate(\n…  false\n                )");
            return new e(this, inflate4);
        }
    }

    public final void x(@NotNull d dVar) {
        f0.p(dVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f32564b = dVar;
    }

    public final void y(@NotNull List<IpMacBindingCategoryBean> list) {
        List<IpMacBindingCategoryBean> list2 = list;
        f0.p(list2, "ipMacBindingCategoryList");
        ArrayList arrayList = new ArrayList();
        for (IpMacBindingCategoryBean copy$default : this.f32563a) {
            arrayList.add(IpMacBindingCategoryBean.copy$default(copy$default, false, false, false, false, false, false, false, false, 0, (IpMacBindingItem) null, org.apache.commons.net.bsd.a.A, (Object) null));
        }
        this.f32563a.clear();
        for (IpMacBindingCategoryBean copy$default2 : list2) {
            this.f32563a.add(IpMacBindingCategoryBean.copy$default(copy$default2, false, false, false, false, false, false, false, false, 0, (IpMacBindingItem) null, org.apache.commons.net.bsd.a.A, (Object) null));
        }
        j.e c10 = j.c(new c(arrayList, this.f32563a), false);
        f0.o(c10, "calculateDiff(\n         …       ), false\n        )");
        c10.e(this);
    }
}
