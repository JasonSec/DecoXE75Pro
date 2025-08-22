package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.LinesFlexBoxLayoutManager;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import k8.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001d %B\u0015\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\u0006\u0010\u001c\u001a\u00020\u0005R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/y;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "", "isSelected", "", "h", "Landroid/view/View;", "view", "", "des", "Lkotlin/d1;", "o", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "holder", "position", "onBindViewHolder", "getItemCount", "getItemViewType", "Lcom/tplink/apps/feature/qos/dpi/adapter/y$b;", "l", "n", "", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "j", "i", "a", "Ljava/util/List;", "sceneModeList", "b", "Lcom/tplink/apps/feature/qos/dpi/adapter/y$b;", "mSceneItemClickListener", "<init>", "(Ljava/util/List;)V", "c", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class y extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f38378c = new a((u) null);

    /* renamed from: d  reason: collision with root package name */
    public static final int f38379d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final int f38380e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f38381f = 2;

    /* renamed from: g  reason: collision with root package name */
    private static sb.c f38382g;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<SceneModeAdapterInfo> f38383a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private b f38384b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/y$a;", "", "", "VIEW_TYPE_CREATE", "I", "VIEW_TYPE_SCENE_CUSTOM", "VIEW_TYPE_SCENE_DEFAULT", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/y$b;", "", "Landroid/view/View;", "v", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "scene", "", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        boolean a(@NotNull View view, @Nullable SceneModeAdapterInfo sceneModeAdapterInfo);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/y$c;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/i0;", "I", "Lk8/i0;", "S", "()Lk8/i0;", "customItemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends RecyclerView.a0 {
        @NotNull
        private final i0 I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            i0 a10 = i0.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final i0 S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/qos/dpi/adapter/y$d", "Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager$a;", "", "lines", "width", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements LinesFlexBoxLayoutManager.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecyclerView.a0 f38385a;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/apps/feature/qos/dpi/adapter/y$d$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/d1;", "onGlobalLayout", "dpi_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ RecyclerView.a0 f38386a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f38387b;

            a(RecyclerView.a0 a0Var, int i10) {
                this.f38386a = a0Var;
                this.f38387b = i10;
            }

            public void onGlobalLayout() {
                TextView textView = ((c) this.f38386a).S().f48478d;
                f0.o(textView, "holder.customItemBinding.omitTv");
                textView.setPaddingRelative(this.f38387b, textView.getPaddingTop(), textView.getPaddingEnd(), textView.getPaddingBottom());
                ((c) this.f38386a).S().f48478d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }

        d(RecyclerView.a0 a0Var) {
            this.f38385a = a0Var;
        }

        public void a(int i10, int i11) {
            ((c) this.f38385a).S().f48478d.setVisibility(i10 > 1 ? 0 : 4);
            ((c) this.f38385a).S().f48478d.getViewTreeObserver().addOnGlobalLayoutListener(new a(this.f38385a, i11));
        }
    }

    public y(@NotNull List<SceneModeAdapterInfo> list) {
        f0.p(list, "sceneModeList");
        this.f38383a = list;
    }

    private final int h(boolean z10) {
        return z10 ? c.b.shape_qos_scene : c.f.mp_shape_card_background_both_corner;
    }

    /* access modifiers changed from: private */
    public static final void k(y yVar, View view) {
        if (f38382g == null) {
            f38382g = new sb.c();
        }
        if (!f38382g.b(sb.d.b("com/tplink/apps/feature/qos/dpi/adapter/SceneModeListAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(yVar, "this$0");
            b bVar = yVar.f38384b;
            if (bVar != null) {
                f0.o(view, "it");
                bVar.a(view, (SceneModeAdapterInfo) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void l(y yVar, int i10, SceneModeAdapterInfo sceneModeAdapterInfo, com.tplink.design.list.c cVar, View view) {
        if (f38382g == null) {
            f38382g = new sb.c();
        }
        boolean z10 = false;
        if (!f38382g.b(sb.d.b("com/tplink/apps/feature/qos/dpi/adapter/SceneModeListAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(yVar, "this$0");
            f0.p(sceneModeAdapterInfo, "$item");
            f0.p(cVar, "$viewHolder");
            yVar.f38383a.get(i10).setSelected(!sceneModeAdapterInfo.isSelected());
            b bVar = yVar.f38384b;
            if (bVar != null) {
                f0.o(view, "it");
                if (bVar.a(view, sceneModeAdapterInfo)) {
                    z10 = true;
                }
            }
            if (z10) {
                cVar.T().setBackgroundResource(yVar.h(sceneModeAdapterInfo.isSelected()));
                cVar.T().setSelected(sceneModeAdapterInfo.isSelected());
                return;
            }
            yVar.f38383a.get(i10).setSelected(!sceneModeAdapterInfo.isSelected());
        }
    }

    /* access modifiers changed from: private */
    public static final void m(y yVar, int i10, SceneModeAdapterInfo sceneModeAdapterInfo, c cVar, View view) {
        if (f38382g == null) {
            f38382g = new sb.c();
        }
        boolean z10 = false;
        if (!f38382g.b(sb.d.b("com/tplink/apps/feature/qos/dpi/adapter/SceneModeListAdapter", "onBindViewHolder$lambda$2", new Object[]{view}))) {
            f0.p(yVar, "this$0");
            f0.p(sceneModeAdapterInfo, "$item");
            f0.p(cVar, "$viewHolder");
            yVar.f38383a.get(i10).setSelected(!sceneModeAdapterInfo.isSelected());
            b bVar = yVar.f38384b;
            if (bVar != null) {
                f0.o(view, "it");
                if (bVar.a(view, sceneModeAdapterInfo)) {
                    z10 = true;
                }
            }
            if (z10) {
                cVar.S().getRoot().setBackgroundResource(yVar.h(sceneModeAdapterInfo.isSelected()));
                cVar.S().getRoot().setSelected(sceneModeAdapterInfo.isSelected());
                return;
            }
            yVar.f38383a.get(i10).setSelected(!sceneModeAdapterInfo.isSelected());
        }
    }

    private final void o(View view, boolean z10, String str) {
        if (z10) {
            String string = view.getContext().getString(c.k.talkback_selected);
            f0.o(string, "view.context.getString(c…string.talkback_selected)");
            str = g.u(new String[]{string, str}, (Boolean) null, 2, (Object) null);
        }
        view.setContentDescription(str);
    }

    public int getItemCount() {
        return this.f38383a.size() + 1;
    }

    public int getItemViewType(int i10) {
        if (i10 == getItemCount() - 1) {
            return 0;
        }
        return f0.g(this.f38383a.get(i10).getSceneMode(), "custom") ? 2 : 1;
    }

    public final int i() {
        int i10 = 0;
        for (SceneModeAdapterInfo isSelected : this.f38383a) {
            if (isSelected.isSelected()) {
                i10++;
            }
        }
        return i10;
    }

    @NotNull
    public final List<SceneModeAdapterInfo> j() {
        ArrayList arrayList = new ArrayList();
        for (SceneModeAdapterInfo next : this.f38383a) {
            if (next.isSelected()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void n(@Nullable b bVar) {
        this.f38384b = bVar;
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        f0.p(a0Var, "holder");
        Context context = a0Var.f13134a.getContext();
        int o10 = a0Var.o();
        if (o10 == 0) {
            e eVar = (e) a0Var;
            eVar.T().getContent().setMaxLines(Integer.MAX_VALUE);
            eVar.T().setTitleText(c.g.qos_scene_create);
            eVar.T().setContentText(c.g.qos_scene_create_content);
            eVar.T().setStartIcon(c.b.svg_scene_add);
            eVar.T().setTag(0);
            eVar.T().setOnClickListener(new v(this));
            eVar.T().setBackgroundResource(c.f.mp_shape_card_background_both_corner);
            eVar.T().K(false);
            ViewGroup.LayoutParams layoutParams = eVar.T().getStartIcon().getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.H = 0.0f;
            bVar.topMargin = context.getResources().getDimensionPixelOffset(b.f.tpds_all_dp_16);
        } else if (o10 != 1) {
            c cVar = (c) a0Var;
            SceneModeAdapterInfo sceneModeAdapterInfo = this.f38383a.get(i10);
            cVar.S().getRoot().setBackgroundResource(h(sceneModeAdapterInfo.isSelected()));
            cVar.S().f48480f.setImageResource(sceneModeAdapterInfo.getSceneIconRes());
            cVar.S().f48481g.setText(sceneModeAdapterInfo.getSceneName());
            cVar.S().f48479e.setText(context.getString(sceneModeAdapterInfo.getAppCount() == 1 ? c.g.qos_single_app : c.g.qos_multi_apps, new Object[]{String.valueOf(sceneModeAdapterInfo.getAppCount())}));
            cVar.S().f48477c.setText(c.g.qos_scene_custom_content);
            cVar.S().getRoot().setTag(2);
            cVar.S().getRoot().setSelected(sceneModeAdapterInfo.isSelected());
            cVar.S().getRoot().setOnClickListener(new x(this, i10, sceneModeAdapterInfo, cVar));
            List appMetaDataList = sceneModeAdapterInfo.getAppMetaDataList();
            if (appMetaDataList == null) {
                appMetaDataList = new ArrayList();
            }
            if (appMetaDataList.size() > 10) {
                appMetaDataList = appMetaDataList.subList(0, 10);
            }
            f0.o(context, "context");
            LinesFlexBoxLayoutManager linesFlexBoxLayoutManager = new LinesFlexBoxLayoutManager(context, 0, 0, 6, (u) null);
            linesFlexBoxLayoutManager.setFlexDirection(0);
            linesFlexBoxLayoutManager.d0(1);
            cVar.S().f48476b.setLayoutManager(linesFlexBoxLayoutManager);
            linesFlexBoxLayoutManager.c0(new d(a0Var));
            cVar.S().f48476b.setAdapter(new a(appMetaDataList, true));
        } else {
            com.tplink.design.list.c cVar2 = (com.tplink.design.list.c) a0Var;
            SceneModeAdapterInfo sceneModeAdapterInfo2 = this.f38383a.get(i10);
            cVar2.T().setStartIcon(sceneModeAdapterInfo2.getSceneIconRes());
            cVar2.T().setTitleText(sceneModeAdapterInfo2.getSceneName());
            cVar2.T().setBackgroundResource(h(sceneModeAdapterInfo2.isSelected()));
            cVar2.T().setTag(1);
            cVar2.T().setSelected(sceneModeAdapterInfo2.isSelected());
            cVar2.T().setOnClickListener(new w(this, i10, sceneModeAdapterInfo2, cVar2));
            cVar2.T().K(false);
        }
        ViewGroup.LayoutParams layoutParams2 = a0Var.f13134a.getLayoutParams();
        f0.n(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((RecyclerView.m) layoutParams2).setMargins(0, 0, 0, com.tplink.libtputility.platform.a.b(context, 16.0f));
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == 1) {
            return com.tplink.design.list.c.J.a(viewGroup);
        }
        if (i10 != 2) {
            return e.J.a(viewGroup);
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_scene_custom, viewGroup, false);
        f0.o(inflate, "from(parent.context).inf…ne_custom, parent, false)");
        return new c(inflate);
    }
}
