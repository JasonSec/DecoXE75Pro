package com.tplink.apps.feature.lan.ip.lanip.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u001bj\b\u0012\u0004\u0012\u00020\u0003`\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/adapter/ConnectionTypeSelectAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "", "type", "i", "Landroid/view/ViewGroup;", "parent", "", "viewType", "l", "getItemCount", "holder", "position", "Lkotlin/d1;", "j", "m", "Landroid/content/Context;", "a", "Landroid/content/Context;", "h", "()Landroid/content/Context;", "context", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/ConnectionTypeSelectAdapter$a;", "b", "Lcom/tplink/apps/feature/lan/ip/lanip/adapter/ConnectionTypeSelectAdapter$a;", "listener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "lanTypeList", "d", "Ljava/lang/String;", "curLanType", "e", "Ljava/lang/Integer;", "oldPosition", "<init>", "(Landroid/content/Context;Lcom/tplink/apps/feature/lan/ip/lanip/adapter/ConnectionTypeSelectAdapter$a;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class ConnectionTypeSelectAdapter extends RecyclerView.Adapter<c> {

    /* renamed from: f  reason: collision with root package name */
    private static sb.c f32017f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f32018a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f32019b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<String> f32020c = CollectionsKt__CollectionsKt.s("dynamic", "static");
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public String f32021d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Integer f32022e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/adapter/ConnectionTypeSelectAdapter$a;", "", "", "type", "Lkotlin/d1;", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull String str);
    }

    public ConnectionTypeSelectAdapter(@NotNull Context context, @NotNull a aVar) {
        f0.p(context, "context");
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f32018a = context;
        this.f32019b = aVar;
    }

    /* access modifiers changed from: private */
    public final String i(String str) {
        String str2;
        String str3;
        if (f0.g(str, "dynamic")) {
            str2 = this.f32018a.getString(c.e.mp_wl_dynamic_ip);
            str3 = "{\n                contex…dynamic_ip)\n            }";
        } else {
            str2 = this.f32018a.getString(c.e.mp_wl_static_ip);
            str3 = "{\n                contex…_static_ip)\n            }";
        }
        f0.o(str2, str3);
        return str2;
    }

    /* access modifiers changed from: private */
    public static final void k(ConnectionTypeSelectAdapter connectionTypeSelectAdapter, String str, View view) {
        if (f32017f == null) {
            f32017f = new sb.c();
        }
        if (!f32017f.b(d.b("com/tplink/apps/feature/lan/ip/lanip/adapter/ConnectionTypeSelectAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(connectionTypeSelectAdapter, "this$0");
            f0.p(str, "$lanType");
            connectionTypeSelectAdapter.f32019b.a(str);
            connectionTypeSelectAdapter.m(str);
        }
    }

    public int getItemCount() {
        return this.f32020c.size();
    }

    @NotNull
    public final Context h() {
        return this.f32018a;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NotNull com.tplink.design.list.c cVar, int i10) {
        f0.p(cVar, "holder");
        String str = this.f32020c.get(i10);
        f0.o(str, "lanTypeList[position]");
        String str2 = str;
        b7.a.p(cVar, i10, getItemCount(), 0, 4, (Object) null);
        TPSingleLineItemView T = cVar.T();
        boolean z10 = true;
        if (i10 == getItemCount() - 1) {
            z10 = false;
        }
        T.K(z10);
        cVar.T().setTitleText(i(str2));
        if (f0.g(this.f32021d, str2)) {
            cVar.T().setEndIcon(c.f.mp_svg_hook);
            this.f32022e = Integer.valueOf(i10);
        } else {
            cVar.T().setEndIcon((Drawable) null);
        }
        cVar.T().setOnClickListener(new a(this, str2));
        g.g(cVar.T()).r(new ConnectionTypeSelectAdapter$onBindViewHolder$2(this, str2)).f(new ConnectionTypeSelectAdapter$onBindViewHolder$3(this, str2)).g();
    }

    @NotNull
    /* renamed from: l */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    public final void m(@Nullable String str) {
        Object obj;
        this.f32021d = str;
        Iterator it2 = CollectionsKt__CollectionsKt.G(this.f32020c).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (f0.g(this.f32020c.get(((Number) obj).intValue()), str)) {
                break;
            }
        }
        Integer num = (Integer) obj;
        Integer num2 = this.f32022e;
        if (num2 != null) {
            notifyItemChanged(num2.intValue());
        }
        if (num != null) {
            notifyItemChanged(num.intValue());
        }
    }
}
