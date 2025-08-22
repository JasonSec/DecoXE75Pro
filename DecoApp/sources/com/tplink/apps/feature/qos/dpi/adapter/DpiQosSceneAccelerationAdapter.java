package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.LinesFlexBoxLayoutManager;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.layout.TPContrastLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.util.ArrayList;
import java.util.List;
import k8.h0;
import k8.v;
import k8.w;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003#&)B\u0015\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b.\u0010/J \u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u001b\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u001c\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017J\u0014\u0010 \u001a\u00020\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dR$\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u001e0!j\b\u0012\u0004\u0012\u00020\u001e`\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010'¨\u00060"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneAccelerationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/content/Context;", "context", "", "isAllAppApply", "", "count", "", "e", "Landroid/text/SpannableStringBuilder;", "f", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "viewHolder", "position", "Lkotlin/d1;", "onBindViewHolder", "getItemCount", "getItemViewType", "Landroid/view/View$OnClickListener;", "l", "g", "Landroid/view/View$OnLongClickListener;", "i", "h", "", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "list", "j", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mSceneList", "b", "Landroid/view/View$OnClickListener;", "mSceneItemClickListener", "c", "Landroid/view/View$OnLongClickListener;", "mSceneItemLongClickListener", "d", "mSceneItemEmptyClickListener", "<init>", "(Ljava/util/List;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSceneAccelerationAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<SceneModeAdapterInfo> f38303a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f38304b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private View.OnLongClickListener f38305c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f38306d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneAccelerationAdapter$a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/v;", "I", "Lk8/v;", "S", "()Lk8/v;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends RecyclerView.a0 {
        @NotNull
        private final v I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            v a10 = v.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final v S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneAccelerationAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/h0;", "I", "Lk8/h0;", "S", "()Lk8/h0;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends RecyclerView.a0 {
        @NotNull
        private final h0 I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            h0 a10 = h0.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final h0 S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneAccelerationAdapter$c;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/w;", "I", "Lk8/w;", "S", "()Lk8/w;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends RecyclerView.a0 {
        @NotNull
        private final w I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            w a10 = w.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final w S() {
            return this.I;
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneAccelerationAdapter$d", "Lcom/tplink/apps/feature/qos/dpi/adapter/LinesFlexBoxLayoutManager$a;", "", "lines", "width", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements LinesFlexBoxLayoutManager.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f38307a;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneAccelerationAdapter$d$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/d1;", "onGlobalLayout", "dpi_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f38308a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f38309b;

            a(b bVar, int i10) {
                this.f38308a = bVar;
                this.f38309b = i10;
            }

            public void onGlobalLayout() {
                TextView textView = this.f38308a.S().f48458d;
                f0.o(textView, "sceneHolder.itemBinding.omitTv");
                textView.setPaddingRelative(this.f38309b, textView.getPaddingTop(), textView.getPaddingEnd(), textView.getPaddingBottom());
                this.f38308a.S().f48458d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }

        d(b bVar) {
            this.f38307a = bVar;
        }

        public void a(int i10, int i11) {
            this.f38307a.S().f48458d.setVisibility(i10 > 1 ? 0 : 4);
            this.f38307a.S().f48458d.getViewTreeObserver().addOnGlobalLayoutListener(new a(this.f38307a, i11));
        }
    }

    public DpiQosSceneAccelerationAdapter(@NotNull List<SceneModeAdapterInfo> list) {
        f0.p(list, "list");
        ArrayList<SceneModeAdapterInfo> arrayList = new ArrayList<>();
        this.f38303a = arrayList;
        arrayList.addAll(list);
    }

    private final String e(Context context, boolean z10, int i10) {
        String string;
        String str;
        if (z10) {
            string = context.getString(c.g.qos_all_apps);
            str = "{\n            context.ge…g.qos_all_apps)\n        }";
        } else if (i10 == 1) {
            string = context.getString(c.g.qos_single_app, new Object[]{TerminalMeta.ANDROID});
            str = "{\n            context.ge…ingle_app, \"1\")\n        }";
        } else {
            string = context.getString(c.g.qos_multi_apps, new Object[]{String.valueOf(i10)});
            str = "{\n            context.ge…unt.toString())\n        }";
        }
        f0.o(string, str);
        return string;
    }

    private final SpannableStringBuilder f(Context context) {
        com.tplink.apps.extensions.spannable.a aVar = com.tplink.apps.extensions.spannable.a.f29779a;
        String string = context.getString(c.g.qos_scene_select_title);
        f0.o(string, "context.getString(R.string.qos_scene_select_title)");
        return aVar.z(context, string, c.f.mp_svg_add, true);
    }

    public final void g(@Nullable View.OnClickListener onClickListener) {
        this.f38304b = onClickListener;
    }

    public int getItemCount() {
        return this.f38303a.size() + 1;
    }

    public int getItemViewType(int i10) {
        if (getItemCount() == 1) {
            return 2;
        }
        if (i10 == getItemCount() - 1) {
            return 1;
        }
        return super.getItemViewType(i10);
    }

    public final void h(@Nullable View.OnClickListener onClickListener) {
        this.f38306d = onClickListener;
    }

    public final void i(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f38305c = onLongClickListener;
    }

    public final void j(@NotNull List<SceneModeAdapterInfo> list) {
        f0.p(list, "list");
        this.f38303a.clear();
        this.f38303a.addAll(list);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        TextView textView;
        int i11;
        f0.p(a0Var, "viewHolder");
        if (a0Var.o() == 2) {
            a aVar = (a) a0Var;
            aVar.S().f48606b.setBlankImage(c.e.ill_scene_empty);
            aVar.S().f48606b.setBlankLabel(c.g.qos_scene_blank_tip);
            Context context = a0Var.f13134a.getContext();
            f0.o(context, "viewHolder.itemView.context");
            SpannableStringBuilder f10 = f(context);
            if (f10 != null) {
                aVar.S().f48606b.setBlankActionText((CharSequence) f10);
            }
            TPBlankView tPBlankView = aVar.S().f48606b;
            String string = a0Var.f13134a.getContext().getString(c.g.qos_scene_select_title);
            f0.o(string, "viewHolder.itemView.cont…g.qos_scene_select_title)");
            tPBlankView.setBlankActionContentDescription(string);
            aVar.S().f48606b.setBlankActionClickListener(this.f38306d);
        } else if (a0Var.o() == 1) {
            c cVar = (c) a0Var;
            cVar.S().f48608b.setTag((Object) null);
            cVar.S().f48608b.setText(c.g.qos_scene_settings);
            cVar.S().f48608b.setOnClickListener(this.f38304b);
        } else {
            b bVar = (b) a0Var;
            Context context2 = a0Var.f13134a.getContext();
            SceneModeAdapterInfo sceneModeAdapterInfo = this.f38303a.get(i10);
            f0.o(sceneModeAdapterInfo, "mSceneList[position]");
            SceneModeAdapterInfo sceneModeAdapterInfo2 = sceneModeAdapterInfo;
            bVar.S().f48461g.setImageResource(sceneModeAdapterInfo2.getSceneIconRes());
            bVar.S().f48462h.setText(sceneModeAdapterInfo2.getSceneName());
            TPTextView tPTextView = bVar.S().f48460f;
            f0.o(context2, "context");
            tPTextView.setText(e(context2, sceneModeAdapterInfo2.isAllAppApply(), sceneModeAdapterInfo2.getAppCount()));
            if (sceneModeAdapterInfo2.isSpeedUpMode()) {
                TPContrastLayout b10 = bVar.S().getRoot();
                f0.o(b10, "sceneHolder.itemBinding.root");
                g.g(b10).r(new DpiQosSceneAccelerationAdapter$onBindViewHolder$2(sceneModeAdapterInfo2, bVar, context2)).g().h(new DpiQosSceneAccelerationAdapter$onBindViewHolder$3(context2));
                bVar.S().f48459e.setVisibility(0);
                bVar.S().getRoot().setBackgroundResource(c.b.shape_qos_accelerate_bg);
                bVar.S().getRoot().setBackgroundResourceHighContrast(c.b.shape_qos_accelerate_bg_high_contrast);
                TextView textView2 = bVar.S().f48462h;
                int i12 = b.e.tpds_color_surface;
                textView2.setTextColor(ContextCompat.getColor(context2, i12));
                bVar.S().f48460f.setTextColor(ContextCompat.getColor(context2, c.d.mp_color_surface_alpha_60));
                bVar.S().f48460f.setTextColorResourceHighContrast(ColorStateList.valueOf(ContextCompat.getColor(context2, i12)));
                bVar.S().f48457c.setImageTintList(ContextCompat.getColorStateList(context2, i12));
                textView = bVar.S().f48458d;
                i11 = ContextCompat.getColor(context2, i12);
            } else {
                TPContrastLayout b11 = bVar.S().getRoot();
                f0.o(b11, "sceneHolder.itemBinding.root");
                g.g(b11).r(new DpiQosSceneAccelerationAdapter$onBindViewHolder$4(sceneModeAdapterInfo2, bVar)).g().h(new DpiQosSceneAccelerationAdapter$onBindViewHolder$5(context2));
                bVar.S().f48459e.setVisibility(8);
                bVar.S().getRoot().setBackgroundResource(c.f.mp_shape_card_background_both_corner);
                TextView textView3 = bVar.S().f48462h;
                int i13 = b.e.tpds_text_color_primary;
                textView3.setTextColor(ContextCompat.getColor(context2, i13));
                bVar.S().f48460f.setTextColor(ContextCompat.getColor(context2, b.e.tpds_text_color_secondary));
                bVar.S().f48457c.setImageTintList((ColorStateList) null);
                textView = bVar.S().f48458d;
                i11 = ContextCompat.getColor(context2, i13);
            }
            textView.setTextColor(i11);
            List appMetaDataList = sceneModeAdapterInfo2.getAppMetaDataList();
            if (appMetaDataList == null) {
                appMetaDataList = new ArrayList();
            }
            if (appMetaDataList.size() > 40) {
                appMetaDataList = appMetaDataList.subList(0, 40);
            }
            a aVar2 = new a(appMetaDataList, true);
            LinesFlexBoxLayoutManager linesFlexBoxLayoutManager = new LinesFlexBoxLayoutManager(context2, 0, 0, 6, (u) null);
            linesFlexBoxLayoutManager.setFlexDirection(0);
            linesFlexBoxLayoutManager.d0(1);
            bVar.S().f48456b.setLayoutManager(linesFlexBoxLayoutManager);
            bVar.S().f48456b.setAdapter(aVar2);
            bVar.S().f48456b.suppressLayout(true);
            bVar.S().f48458d.setVisibility(4);
            linesFlexBoxLayoutManager.c0(new d(bVar));
            bVar.f13134a.setTag(sceneModeAdapterInfo2);
            bVar.f13134a.setOnClickListener(this.f38304b);
            if (f0.g(sceneModeAdapterInfo2.getSceneMode(), "custom")) {
                bVar.f13134a.setOnLongClickListener(this.f38305c);
            }
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (i10 == 1) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_btn_card, viewGroup, false);
            f0.o(inflate, "from(parent.context).inf…_btn_card, parent, false)");
            return new c(inflate);
        } else if (i10 != 2) {
            View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_scene_acceleration, viewGroup, false);
            f0.o(inflate2, "from(parent.context).inf…eleration, parent, false)");
            return new b(inflate2);
        } else {
            View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_blank_view, viewGroup, false);
            f0.o(inflate3, "from(parent.context).inf…lank_view, parent, false)");
            return new a(inflate3);
        }
    }
}
