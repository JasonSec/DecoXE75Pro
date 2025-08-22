package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import k8.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u001aB'\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001c\u001a\u00020\n\u0012\u0006\u0010\u001e\u001a\u00020\n\u0012\u0006\u0010 \u001a\u00020\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\nR\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010 \u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u0018\u0010#\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/z;", "viewBinding", "Lkotlin/d1;", "i", "o", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "onBindViewHolder", "getItemCount", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter$a;", "l", "m", "count", "n", "", "a", "Ljava/lang/String;", "mSceneName", "b", "I", "mSceneIconRes", "c", "mSelectedAppCount", "d", "mSceneIconName", "e", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter$a;", "onSceneBaseInfoClickListener", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosCustomSceneBaseInfoAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: f  reason: collision with root package name */
    private static c f38291f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f38292a;

    /* renamed from: b  reason: collision with root package name */
    private int f38293b;

    /* renamed from: c  reason: collision with root package name */
    private int f38294c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public String f38295d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private a f38296e;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter$a;", "", "Lkotlin/d1;", "c", "b", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();

        void b();

        void c();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/z;", "I", "Lk8/z;", "S", "()Lk8/z;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final z I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            z a10 = z.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final z S() {
            return this.I;
        }
    }

    public DpiQosCustomSceneBaseInfoAdapter(@NotNull String str, int i10, int i11, @NotNull String str2) {
        f0.p(str, "mSceneName");
        f0.p(str2, "mSceneIconName");
        this.f38292a = str;
        this.f38293b = i10;
        this.f38294c = i11;
        this.f38295d = str2;
    }

    private final void i(z zVar) {
        zVar.f48623c.setContentText(this.f38292a);
        zVar.f48622b.setEndIcon(this.f38293b);
        zVar.f48623c.setOnClickListener(new f(this));
        zVar.f48622b.setOnClickListener(new g(this));
        zVar.f48625e.getAction().setOnClickListener(new h(this));
        o(zVar);
        TPTwoLineItemView tPTwoLineItemView = zVar.f48622b;
        f0.o(tPTwoLineItemView, "viewBinding.itemSceneIcon");
        g.g(tPTwoLineItemView).r(new DpiQosCustomSceneBaseInfoAdapter$initView$4(zVar, this));
        g.g(zVar.f48625e.getTitle()).t();
    }

    /* access modifiers changed from: private */
    public static final void j(DpiQosCustomSceneBaseInfoAdapter dpiQosCustomSceneBaseInfoAdapter, View view) {
        if (f38291f == null) {
            f38291f = new c();
        }
        if (!f38291f.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter", "initView$lambda$0", new Object[]{view}))) {
            f0.p(dpiQosCustomSceneBaseInfoAdapter, "this$0");
            a aVar = dpiQosCustomSceneBaseInfoAdapter.f38296e;
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void k(DpiQosCustomSceneBaseInfoAdapter dpiQosCustomSceneBaseInfoAdapter, View view) {
        if (f38291f == null) {
            f38291f = new c();
        }
        if (!f38291f.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter", "initView$lambda$1", new Object[]{view}))) {
            f0.p(dpiQosCustomSceneBaseInfoAdapter, "this$0");
            a aVar = dpiQosCustomSceneBaseInfoAdapter.f38296e;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void l(DpiQosCustomSceneBaseInfoAdapter dpiQosCustomSceneBaseInfoAdapter, View view) {
        if (f38291f == null) {
            f38291f = new c();
        }
        if (!f38291f.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiQosCustomSceneBaseInfoAdapter", "initView$lambda$2", new Object[]{view}))) {
            f0.p(dpiQosCustomSceneBaseInfoAdapter, "this$0");
            a aVar = dpiQosCustomSceneBaseInfoAdapter.f38296e;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    private final void o(z zVar) {
        zVar.f48625e.getTitle().setText(zVar.getRoot().getContext().getString(c.g.qos_apps_count, new Object[]{Integer.valueOf(this.f38294c)}));
    }

    public int getItemCount() {
        return 1;
    }

    public final void m(@Nullable a aVar) {
        this.f38296e = aVar;
    }

    public final void n(int i10) {
        this.f38294c = i10;
        notifyItemChanged(0);
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        i(((b) a0Var).S());
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_custom_scene_base_info, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…base_info, parent, false)");
        return new b(inflate);
    }
}
