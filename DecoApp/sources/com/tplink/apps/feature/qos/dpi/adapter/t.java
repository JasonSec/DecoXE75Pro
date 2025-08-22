package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/t;", "Lcom/tplink/apps/feature/qos/dpi/adapter/a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "viewHolder", "", "position", "Lkotlin/d1;", "onBindViewHolder", "", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "mAppList", "<init>", "(Ljava/util/List;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class t extends a {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t(@NotNull List<SceneAppMetadata> list) {
        super(list, false, 2, (u) null);
        f0.p(list, "mAppList");
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "viewHolder");
        ViewGroup.LayoutParams layoutParams = a0Var.f13134a.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((RecyclerView.m) layoutParams).width = -1;
        super.onBindViewHolder(a0Var, i10);
    }
}
