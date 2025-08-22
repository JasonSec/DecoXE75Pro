package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.util.accessibility.g;
import k8.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u001aB!\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u000b\u0012\u0006\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000bR\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0018\u0010!\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/l;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/b0;", "viewBinding", "Lkotlin/d1;", "n", "h", "o", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "onBindViewHolder", "getItemCount", "Lcom/tplink/apps/feature/qos/dpi/adapter/l$a;", "l", "count", "m", "", "a", "Z", "mIsApplyAll", "b", "I", "mAppCount", "c", "mSelectedAppCount", "d", "Lcom/tplink/apps/feature/qos/dpi/adapter/l$a;", "mDefaultSceneModifyListener", "<init>", "(ZII)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class l extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: e  reason: collision with root package name */
    private static c f38341e;

    /* renamed from: a  reason: collision with root package name */
    private boolean f38342a;

    /* renamed from: b  reason: collision with root package name */
    private final int f38343b;

    /* renamed from: c  reason: collision with root package name */
    private int f38344c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private a f38345d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/l$a;", "", "Lkotlin/d1;", "b", "c", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();

        void b();

        void c();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/l$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/b0;", "I", "Lk8/b0;", "S", "()Lk8/b0;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final b0 I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            b0 a10 = b0.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final b0 S() {
            return this.I;
        }
    }

    public l(boolean z10, int i10, int i11) {
        this.f38342a = z10;
        this.f38343b = i10;
        this.f38344c = i11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(boolean z10, int i10, int i11, int i12, u uVar) {
        this((i12 & 1) != 0 ? true : z10, i10, i11);
    }

    private final void h(b0 b0Var) {
        b0Var.f48397e.getContent().setMaxLines(Integer.MAX_VALUE);
        b0Var.f48396d.getContent().setMaxLines(Integer.MAX_VALUE);
        b0Var.f48397e.getActionRadio().setClickable(false);
        b0Var.f48396d.getActionRadio().setClickable(false);
        b0Var.f48397e.setContentText(b0Var.getRoot().getContext().getString(c.g.qos_apply_all_apps_content, new Object[]{Integer.valueOf(this.f38343b)}));
        b0Var.f48397e.setOnClickListener(new i(this, b0Var));
        b0Var.f48396d.setOnClickListener(new j(this, b0Var));
        b0Var.f48398f.getAction().setOnClickListener(new k(this));
        o(b0Var);
        TPListSectionView tPListSectionView = b0Var.f48394b;
        f0.o(tPListSectionView, "viewBinding.applyAppSubtitle");
        g.g(tPListSectionView).t();
        g.g(b0Var.f48398f.getTitle()).t();
    }

    /* access modifiers changed from: private */
    public static final void i(l lVar, b0 b0Var, View view) {
        if (f38341e == null) {
            f38341e = new sb.c();
        }
        if (!f38341e.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosDefaultSceneApplyAdapter", "initView$lambda$0", new Object[]{view}))) {
            f0.p(lVar, "this$0");
            f0.p(b0Var, "$viewBinding");
            lVar.f38342a = true;
            a aVar = lVar.f38345d;
            if (aVar != null) {
                aVar.b();
            }
            lVar.o(b0Var);
        }
    }

    /* access modifiers changed from: private */
    public static final void j(l lVar, b0 b0Var, View view) {
        if (f38341e == null) {
            f38341e = new sb.c();
        }
        if (!f38341e.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosDefaultSceneApplyAdapter", "initView$lambda$1", new Object[]{view}))) {
            f0.p(lVar, "this$0");
            f0.p(b0Var, "$viewBinding");
            lVar.f38342a = false;
            a aVar = lVar.f38345d;
            if (aVar != null) {
                aVar.c();
            }
            lVar.o(b0Var);
        }
    }

    /* access modifiers changed from: private */
    public static final void k(l lVar, View view) {
        if (f38341e == null) {
            f38341e = new sb.c();
        }
        if (!f38341e.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosDefaultSceneApplyAdapter", "initView$lambda$2", new Object[]{view}))) {
            f0.p(lVar, "this$0");
            a aVar = lVar.f38345d;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    private final void n(b0 b0Var) {
        b0Var.f48398f.getTitle().setText(b0Var.getRoot().getContext().getString(c.g.qos_apps_count, new Object[]{Integer.valueOf(this.f38344c)}));
    }

    private final void o(b0 b0Var) {
        b0Var.f48397e.setActionChecked(this.f38342a);
        b0Var.f48396d.setActionChecked(!this.f38342a);
        b0Var.f48398f.setVisibility(this.f38342a ? 8 : 0);
        n(b0Var);
    }

    public int getItemCount() {
        return 1;
    }

    public final void l(@Nullable a aVar) {
        this.f38345d = aVar;
    }

    public final void m(int i10) {
        this.f38344c = i10;
        notifyItemChanged(0);
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        h(((b) a0Var).S());
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_default_scene_apply, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…ene_apply, parent, false)");
        return new b(inflate);
    }
}
