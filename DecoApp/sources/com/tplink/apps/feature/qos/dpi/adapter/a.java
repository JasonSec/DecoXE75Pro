package com.tplink.apps.feature.qos.dpi.adapter;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.bumptech.glide.k;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.request.h;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.feature.qos.dpi.c;
import java.util.List;
import k8.t;
import k8.u;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pb.b;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000f\u0013B\u001f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/a;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "viewHolder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "a", "Ljava/util/List;", "mAppList", "", "b", "Z", "mIsSmallIcon", "<init>", "(Ljava/util/List;Z)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public class a extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<SceneAppMetadata> f38323a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f38324b;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/a$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/t;", "I", "Lk8/t;", "S", "()Lk8/t;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.feature.qos.dpi.adapter.a$a  reason: collision with other inner class name */
    public static final class C0336a extends RecyclerView.a0 {
        @NotNull
        private final t I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0336a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            t a10 = t.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final t S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/a$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/u;", "I", "Lk8/u;", "S", "()Lk8/u;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final u I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            u a10 = u.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final u S() {
            return this.I;
        }
    }

    public a(@NotNull List<SceneAppMetadata> list, boolean z10) {
        f0.p(list, "mAppList");
        this.f38323a = list;
        this.f38324b = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, boolean z10, int i10, kotlin.jvm.internal.u uVar) {
        this(list, (i10 & 2) != 0 ? false : z10);
    }

    public int getItemCount() {
        return this.f38323a.size();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "viewHolder");
        ImageView imageView = this.f38324b ? ((b) a0Var).S().f48604b : ((C0336a) a0Var).S().f48602b;
        f0.o(imageView, "if (mIsSmallIcon) {\n    …emBinding.image\n        }");
        h Y0 = h.Y0(new h0(a0Var.f13134a.getContext().getResources().getDimensionPixelOffset(b.f.tpds_all_dp_6)));
        f0.o(Y0, "bitmapTransform(\n       …)\n            )\n        )");
        k<Drawable> M = c.E(a0Var.f13134a.getContext()).r(this.f38323a.get(i10).getAppIcon());
        int i11 = c.b.svg_app_sample;
        ((k) ((k) M.B0(i11)).z(i11)).a(Y0).u1(imageView);
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (this.f38324b) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_app_icon_small, viewGroup, false);
            f0.o(inflate, "from(parent.context).inf…con_small, parent, false)");
            return new b(inflate);
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_app_icon, viewGroup, false);
        f0.o(inflate2, "from(parent.context).inf…_app_icon, parent, false)");
        return new C0336a(inflate2);
    }
}
