package com.tplink.apps.feature.lan.ip.dhcp.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.ip.c;
import com.tplink.apps.feature.lan.ip.dhcp.view.DHCPModeFragment;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0013j\b\u0012\u0004\u0012\u00020\r`\u0014\u0012\u0006\u0010\u001a\u001a\u00020\r\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b)\u0010*J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010R$\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0013j\b\u0012\u0004\u0012\u00020\r`\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u0018\u0010(\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010'¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/adapter/b;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "holder", "position", "Lkotlin/d1;", "h", "getItemCount", "", "string", "g", "Landroid/view/View$OnClickListener;", "listener", "l", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "modeList", "b", "Ljava/lang/String;", "selectMode", "Landroid/content/Context;", "c", "Landroid/content/Context;", "context", "d", "f", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "chooseMode", "e", "lastChooseMode", "Landroid/view/View$OnClickListener;", "mListener", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;Landroid/content/Context;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class b extends RecyclerView.Adapter<e> {

    /* renamed from: g  reason: collision with root package name */
    private static c f31930g;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<String> f31931a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f31932b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Context f31933c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private String f31934d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private String f31935e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f31936f;

    public b(@NotNull ArrayList<String> arrayList, @NotNull String str, @NotNull Context context) {
        f0.p(arrayList, "modeList");
        f0.p(str, "selectMode");
        f0.p(context, "context");
        this.f31931a = arrayList;
        this.f31932b = str;
        this.f31933c = context;
        this.f31934d = str;
        this.f31935e = str;
    }

    /* access modifiers changed from: private */
    public static final void i(b bVar, int i10, e eVar, View view) {
        if (f31930g == null) {
            f31930g = new c();
        }
        if (!f31930g.b(d.b("com/tplink/apps/feature/lan/ip/dhcp/adapter/DHCPModeAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            f0.p(eVar, "$holder");
            bVar.f31935e = bVar.f31934d;
            String str = bVar.f31931a.get(i10);
            f0.o(str, "modeList[position]");
            bVar.f31934d = str;
            eVar.T().setEndIcon(c.f.mp_svg_hook);
            bVar.notifyItemChanged(bVar.f31931a.indexOf(bVar.f31935e));
            View.OnClickListener onClickListener = bVar.f31936f;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    @NotNull
    public final String f() {
        return this.f31934d;
    }

    @NotNull
    public final String g(@NotNull String str) {
        String string;
        String str2;
        f0.p(str, v.b.f6153e);
        if (f0.g(str, DHCPModeFragment.f31941s)) {
            string = this.f31933c.getString(c.e.mp_wl_dhcp_dhcp_server);
            str2 = "context.getString(R.string.mp_wl_dhcp_dhcp_server)";
        } else if (!f0.g(str, DHCPModeFragment.f31942t)) {
            return "";
        } else {
            string = this.f31933c.getString(c.e.mp_wl_dhcp_dhcp_relay);
            str2 = "context.getString(R.string.mp_wl_dhcp_dhcp_relay)";
        }
        f0.o(string, str2);
        return string;
    }

    public int getItemCount() {
        return this.f31931a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NotNull e eVar, int i10) {
        f0.p(eVar, "holder");
        TPTwoLineItemView T = eVar.T();
        String str = this.f31931a.get(i10);
        f0.o(str, "modeList[position]");
        T.setTitleText(g(str));
        boolean z10 = false;
        if (f0.g(this.f31931a.get(i10), this.f31934d)) {
            eVar.T().setEndIcon(c.f.mp_svg_hook);
            eVar.T().setSelected(true);
        } else {
            eVar.T().setEndIcon((Drawable) null);
            eVar.T().setSelected(false);
        }
        eVar.T().setOnClickListener(new a(this, i10, eVar));
        TPTwoLineItemView T2 = eVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T2.K(z10);
    }

    @NotNull
    /* renamed from: j */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return e.J.a(viewGroup);
    }

    public final void k(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f31934d = str;
    }

    public final void l(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31936f = onClickListener;
    }
}
