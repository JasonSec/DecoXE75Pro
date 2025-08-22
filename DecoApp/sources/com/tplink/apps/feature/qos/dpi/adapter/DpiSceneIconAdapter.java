package com.tplink.apps.feature.qos.dpi.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.List;
import k8.d0;
import k8.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002/0B\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010$\u001a\u00020!¢\u0006\u0004\b-\u0010.J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u0014\u0010\u0019\u001a\u00020\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00050%j\b\u0012\u0004\u0012\u00020\u0005`&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00061"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiSceneIconAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/content/Context;", "context", "", "icon", "g", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "viewHolder", "position", "Lkotlin/d1;", "onBindViewHolder", "", "getItemId", "getItemCount", "Landroid/view/View$OnClickListener;", "l", "j", "", "icons", "k", "a", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "i", "(Ljava/lang/String;)V", "mSelectIconTag", "", "b", "Z", "mClickable", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "mIconTagList", "d", "Landroid/view/View$OnClickListener;", "mIconChangedListener", "<init>", "(Ljava/lang/String;Z)V", "GridViewHolder", "ViewHolder", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiSceneIconAdapter extends RecyclerView.Adapter<RecyclerView.a0> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f38314a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f38315b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<String> f38316c;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public View.OnClickListener f38317d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiSceneIconAdapter$GridViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/e0;", "I", "Lkotlin/p;", "S", "()Lk8/e0;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class GridViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public GridViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            this.I = r.a(new DpiSceneIconAdapter$GridViewHolder$itemBinding$2(view));
        }

        @NotNull
        public final e0 S() {
            return (e0) this.I.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0007\u001a\u00020\u00028FX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/adapter/DpiSceneIconAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lk8/d0;", "I", "Lkotlin/p;", "S", "()Lk8/d0;", "itemBinding", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.a0 {
        @NotNull
        private final p I;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            f0.p(view, "itemView");
            this.I = r.a(new DpiSceneIconAdapter$ViewHolder$itemBinding$2(view));
        }

        @NotNull
        public final d0 S() {
            return (d0) this.I.getValue();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/qos/dpi/adapter/DpiSceneIconAdapter$a", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lkotlin/d1;", "onClick", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiSceneIconAdapter f38318a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f38319b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ImageView f38320c;

        /* renamed from: d  reason: collision with root package name */
        private c f38321d;

        a(DpiSceneIconAdapter dpiSceneIconAdapter, String str, ImageView imageView) {
            this.f38318a = dpiSceneIconAdapter;
            this.f38319b = str;
            this.f38320c = imageView;
        }

        public void onClick(@Nullable View view) {
            if (this.f38321d == null) {
                this.f38321d = new c();
            }
            if (!this.f38321d.b(d.b("com/tplink/apps/feature/qos/dpi/adapter/DpiSceneIconAdapter$onBindViewHolder$3", "onClick", new Object[]{view}))) {
                this.f38318a.i(this.f38319b);
                View.OnClickListener f10 = this.f38318a.f38317d;
                if (f10 != null) {
                    f10.onClick(this.f38320c);
                }
                this.f38318a.notifyDataSetChanged();
            }
        }
    }

    public DpiSceneIconAdapter() {
        this((String) null, false, 3, (u) null);
    }

    public DpiSceneIconAdapter(@Nullable String str, boolean z10) {
        this.f38314a = str;
        this.f38315b = z10;
        ArrayList<String> arrayList = new ArrayList<>();
        this.f38316c = arrayList;
        arrayList.add("game");
        arrayList.add("media");
        arrayList.add("social");
        arrayList.add("read");
        arrayList.add("music");
        arrayList.add("meeting");
        arrayList.add("file");
        arrayList.add("audio");
        arrayList.add("light");
        arrayList.add("like");
        arrayList.add("home");
        arrayList.add("sleep");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DpiSceneIconAdapter(String str, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? true : z10);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ed, code lost:
        kotlin.jvm.internal.f0.o(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f1, code lost:
        return "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String g(android.content.Context r2, java.lang.String r3) {
        /*
            r1 = this;
            int r0 = r3.hashCode()
            switch(r0) {
                case -897050771: goto L_0x00dc;
                case 3143036: goto L_0x00ca;
                case 3165170: goto L_0x00b8;
                case 3208415: goto L_0x00a6;
                case 3321751: goto L_0x0094;
                case 3496342: goto L_0x0081;
                case 93166550: goto L_0x006d;
                case 102970646: goto L_0x0059;
                case 103772132: goto L_0x0045;
                case 104263205: goto L_0x0031;
                case 109522647: goto L_0x001d;
                case 942033467: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x00f1
        L_0x0009:
            java.lang.String r0 = "meeting"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0013
            goto L_0x00f1
        L_0x0013:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_meeting
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.stri….mp_qos_dpi_icon_meeting)"
            goto L_0x00ed
        L_0x001d:
            java.lang.String r0 = "sleep"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0027
            goto L_0x00f1
        L_0x0027:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_sleep
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_sleep)"
            goto L_0x00ed
        L_0x0031:
            java.lang.String r0 = "music"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x003b
            goto L_0x00f1
        L_0x003b:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_music
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_music)"
            goto L_0x00ed
        L_0x0045:
            java.lang.String r0 = "media"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x004f
            goto L_0x00f1
        L_0x004f:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_media
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_media)"
            goto L_0x00ed
        L_0x0059:
            java.lang.String r0 = "light"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0063
            goto L_0x00f1
        L_0x0063:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_light
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_light)"
            goto L_0x00ed
        L_0x006d:
            java.lang.String r0 = "audio"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0077
            goto L_0x00f1
        L_0x0077:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_audio
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_audio)"
            goto L_0x00ed
        L_0x0081:
            java.lang.String r0 = "read"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x008b
            goto L_0x00f1
        L_0x008b:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_read
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_read)"
            goto L_0x00ed
        L_0x0094:
            java.lang.String r0 = "like"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x009d
            goto L_0x00f1
        L_0x009d:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_like
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_like)"
            goto L_0x00ed
        L_0x00a6:
            java.lang.String r0 = "home"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x00af
            goto L_0x00f1
        L_0x00af:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_home
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_home)"
            goto L_0x00ed
        L_0x00b8:
            java.lang.String r0 = "game"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x00c1
            goto L_0x00f1
        L_0x00c1:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_game
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_game)"
            goto L_0x00ed
        L_0x00ca:
            java.lang.String r0 = "file"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x00d3
            goto L_0x00f1
        L_0x00d3:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_file
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_file)"
            goto L_0x00ed
        L_0x00dc:
            java.lang.String r0 = "social"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x00e5
            goto L_0x00f1
        L_0x00e5:
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.mp_qos_dpi_icon_social
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "context.getString(R.string.mp_qos_dpi_icon_social)"
        L_0x00ed:
            kotlin.jvm.internal.f0.o(r2, r3)
            goto L_0x00f3
        L_0x00f1:
            java.lang.String r2 = ""
        L_0x00f3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.adapter.DpiSceneIconAdapter.g(android.content.Context, java.lang.String):java.lang.String");
    }

    public int getItemCount() {
        return this.f38316c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @Nullable
    public final String h() {
        return this.f38314a;
    }

    public final void i(@Nullable String str) {
        this.f38314a = str;
    }

    public final void j(@Nullable View.OnClickListener onClickListener) {
        this.f38317d = onClickListener;
    }

    public final void k(@NotNull List<String> list) {
        f0.p(list, "icons");
        this.f38316c.clear();
        this.f38316c.addAll(list);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.a0 a0Var, int i10) {
        ImageView imageView;
        ImageView imageView2;
        ConstraintLayout constraintLayout;
        f0.p(a0Var, "viewHolder");
        if (this.f38315b) {
            GridViewHolder gridViewHolder = (GridViewHolder) a0Var;
            imageView2 = gridViewHolder.S().f48432c;
            imageView = gridViewHolder.S().f48433d;
            constraintLayout = gridViewHolder.S().f48431b;
        } else {
            ViewHolder viewHolder = (ViewHolder) a0Var;
            imageView2 = viewHolder.S().f48425c;
            imageView = viewHolder.S().f48426d;
            constraintLayout = viewHolder.S().f48424b;
        }
        String str = this.f38316c.get(i10);
        f0.o(str, "mIconTagList[position]");
        String str2 = str;
        Context context = a0Var.f13134a.getContext();
        a0Var.f13134a.setClickable(this.f38315b);
        a0Var.f13134a.setEnabled(this.f38315b);
        imageView2.setImageResource(com.tplink.apps.feature.qos.dpi.bean.a.f(str2));
        imageView.setVisibility(f0.g(this.f38314a, str2) ? 0 : 4);
        imageView2.setTag(str2);
        g.g(constraintLayout).g().r(new DpiSceneIconAdapter$onBindViewHolder$1(this, context, str2)).f(new DpiSceneIconAdapter$onBindViewHolder$2(this, str2));
        if (this.f38315b) {
            constraintLayout.setOnClickListener(new a(this, str2, imageView2));
        }
    }

    @NotNull
    public RecyclerView.a0 onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        if (this.f38315b) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_dpi_scene_icon_grid, viewGroup, false);
            f0.o(inflate, "from(parent.context).inf…icon_grid, parent, false)");
            return new GridViewHolder(inflate);
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(c.d.item_dpi_scene_icon, viewGroup, false);
        f0.o(inflate2, "from(parent.context).inf…cene_icon, parent, false)");
        return new ViewHolder(inflate2);
    }
}
