package com.tplink.apps.feature.qos.dpi.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0016R$\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0010j\b\u0012\u0004\u0012\u00020\u0002`\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/SceneSortAdapter;", "Lcom/tplink/apps/feature/qos/dpi/adapter/r;", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Landroidx/recyclerview/widget/RecyclerView$a0;", "onCreateViewHolder", "holder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "", "e", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "sceneList", "list", "<init>", "(Ljava/util/List;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class SceneSortAdapter extends r<SceneModeAdapterInfo> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<SceneModeAdapterInfo> f38322a;

    public SceneSortAdapter(@NotNull List<SceneModeAdapterInfo> list) {
        f0.p(list, "list");
        ArrayList<SceneModeAdapterInfo> arrayList = new ArrayList<>();
        this.f38322a = arrayList;
        arrayList.addAll(list);
    }

    @NotNull
    public List<SceneModeAdapterInfo> e() {
        return this.f38322a;
    }

    public int getItemCount() {
        return this.f38322a.size();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        c cVar = (c) a0Var;
        SceneModeAdapterInfo sceneModeAdapterInfo = this.f38322a.get(i10);
        f0.o(sceneModeAdapterInfo, "sceneList[position]");
        SceneModeAdapterInfo sceneModeAdapterInfo2 = sceneModeAdapterInfo;
        cVar.T().setTitleText(sceneModeAdapterInfo2.getSceneName());
        cVar.T().setStartIcon(sceneModeAdapterInfo2.getSceneIconRes());
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setEndIcon(c.b.svg_list_drag);
        d g10 = g.g(cVar.T());
        int i11 = c.g.mp_qos_dpi_move_down;
        String string = cVar.T().getContext().getString(i11);
        f0.o(string, "viewHolder.lineItem.cont…ing.mp_qos_dpi_move_down)");
        d q10 = g10.q(i11, string, new SceneSortAdapter$onBindViewHolder$1(i10, this));
        int i12 = c.g.mp_qos_dpi_move_up;
        String string2 = cVar.T().getContext().getString(i12);
        f0.o(string2, "viewHolder.lineItem.cont…tring.mp_qos_dpi_move_up)");
        q10.q(i12, string2, new SceneSortAdapter$onBindViewHolder$2(i10, this));
        d h10 = g.g(cVar.T().getEndIcon()).r(new SceneSortAdapter$onBindViewHolder$3(cVar)).h(new SceneSortAdapter$onBindViewHolder$4(cVar));
        String string3 = cVar.T().getContext().getString(i11);
        f0.o(string3, "viewHolder.lineItem.cont…ing.mp_qos_dpi_move_down)");
        d q11 = h10.q(i11, string3, new SceneSortAdapter$onBindViewHolder$5(i10, this));
        String string4 = cVar.T().getContext().getString(i12);
        f0.o(string4, "viewHolder.lineItem.cont…tring.mp_qos_dpi_move_up)");
        q11.q(i12, string4, new SceneSortAdapter$onBindViewHolder$6(i10, this));
        cVar.T().getEndIcon().setOnClickListener((View.OnClickListener) null);
        g.g(cVar.T()).g();
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }
}
