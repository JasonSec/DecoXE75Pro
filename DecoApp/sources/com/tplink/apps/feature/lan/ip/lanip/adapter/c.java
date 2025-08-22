package com.tplink.apps.feature.lan.ip.lanip.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.lanip.view.SubnetMaskFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b+\u0010,J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/adapter/c;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "holder", "", "isSelected", "Lkotlin/d1;", "i", "Landroid/view/ViewGroup;", "parent", "", "viewType", "l", "getItemCount", "position", "j", "Landroid/content/Context;", "a", "Landroid/content/Context;", "f", "()Landroid/content/Context;", "context", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/c$a;", "b", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/c$a;", "g", "()Lcom/tplink/apps/feature/lan/ip/lanip/adapter/c$a;", "listener", "", "c", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "selectedItem", "d", "Ljava/lang/Integer;", "oldPosition", "", "e", "Ljava/util/List;", "list", "<init>", "(Landroid/content/Context;Lcom/tplink/apps/feature/lan/ip/lanip/adapter/c$a;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class c extends RecyclerView.Adapter<com.tplink.design.list.c> {

    /* renamed from: f  reason: collision with root package name */
    private static sb.c f32027f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f32028a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f32029b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f32030c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Integer f32031d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f32032e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/adapter/c$a;", "", "Lkotlin/d1;", "b", "", "mask", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull String str);

        void b();
    }

    public c(@NotNull Context context, @NotNull a aVar) {
        f0.p(context, "context");
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f32028a = context;
        this.f32029b = aVar;
        String string = context.getString(c.e.mp_wl_lan_custom);
        f0.o(string, "context.getString(\n     …p_wl_lan_custom\n        )");
        this.f32032e = CollectionsKt__CollectionsKt.Q(SubnetMaskFragment.f32174v, SubnetMaskFragment.f32176x, SubnetMaskFragment.f32177y, string);
    }

    private final void i(com.tplink.design.list.c cVar, boolean z10) {
        cVar.T().setSelected(z10);
    }

    /* access modifiers changed from: private */
    public static final void k(int i10, c cVar, View view) {
        if (f32027f == null) {
            f32027f = new sb.c();
        }
        if (!f32027f.b(d.b("com/tplink/apps/feature/lan/ip/lanip/adapter/LanSettingSubnetMaskAdapter", "onBindViewHolder$lambda$1", new Object[]{view}))) {
            f0.p(cVar, "this$0");
            if (i10 == cVar.getItemCount() - 1) {
                cVar.f32029b.b();
            } else {
                cVar.f32029b.a(cVar.f32032e.get(i10));
            }
            cVar.f32030c = cVar.f32032e.get(i10);
            Integer num = cVar.f32031d;
            if (num != null) {
                cVar.notifyItemChanged(num.intValue());
            }
            cVar.notifyItemChanged(i10);
        }
    }

    @NotNull
    public final Context f() {
        return this.f32028a;
    }

    @NotNull
    public final a g() {
        return this.f32029b;
    }

    public int getItemCount() {
        return this.f32032e.size();
    }

    @Nullable
    public final String h() {
        return this.f32030c;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NotNull com.tplink.design.list.c cVar, int i10) {
        f0.p(cVar, "holder");
        b7.a.p(cVar, i10, getItemCount(), 0, 4, (Object) null);
        cVar.T().K(i10 != getItemCount() - 1);
        cVar.T().setTitleText(this.f32032e.get(i10));
        if (f0.g(this.f32032e.get(i10), this.f32030c)) {
            cVar.T().setEndIcon(c.f.mp_svg_hook);
            cVar.T().setSelected(true);
            this.f32031d = Integer.valueOf(i10);
        } else {
            cVar.T().setEndIcon((Drawable) null);
            cVar.T().setSelected(false);
        }
        if (!CollectionsKt___CollectionsKt.R1(this.f32032e, this.f32030c) && i10 == getItemCount() - 1) {
            cVar.T().setEndIcon(c.f.mp_svg_hook);
            cVar.T().setSelected(true);
            this.f32031d = Integer.valueOf(i10);
        }
        cVar.T().setOnClickListener(new b(i10, this));
        i(cVar, f0.g(this.f32032e.get(i10), this.f32030c));
    }

    @NotNull
    /* renamed from: l */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    public final void m(@Nullable String str) {
        this.f32030c = str;
    }
}
