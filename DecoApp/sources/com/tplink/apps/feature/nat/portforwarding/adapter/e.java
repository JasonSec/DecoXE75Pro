package com.tplink.apps.feature.nat.portforwarding.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.nat.portforwarding.model.AddressType;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.list.c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B'\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0010j\b\u0012\u0004\u0012\u00020\u0003`\u0011\u0012\u0006\u0010+\u001a\u00020\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0005H\u0016R$\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0010j\b\u0012\u0004\u0012\u00020\u0003`\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/adapter/e;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "", "type", "", "f", "Landroid/view/ViewGroup;", "parent", "viewType", "l", "getItemCount", "holder", "position", "Lkotlin/d1;", "j", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "addressTypeList", "b", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", "selectType", "c", "I", "h", "()I", "n", "(I)V", "lastChoose", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/e$a;", "d", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/e$a;", "g", "()Lcom/tplink/apps/feature/nat/portforwarding/adapter/e$a;", "m", "(Lcom/tplink/apps/feature/nat/portforwarding/adapter/e$a;)V", "callback", "addressType", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class e extends RecyclerView.Adapter<c> {

    /* renamed from: e  reason: collision with root package name */
    private static sb.c f32702e;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<String> f32703a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f32704b;

    /* renamed from: c  reason: collision with root package name */
    private int f32705c = -1;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private a f32706d;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/adapter/e$a;", "", "", "position", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i10);
    }

    public e(@NotNull ArrayList<String> arrayList, @NotNull String str) {
        f0.p(arrayList, "addressTypeList");
        f0.p(str, "addressType");
        this.f32703a = arrayList;
        this.f32704b = str;
    }

    private final int f(String str) {
        return f0.g(str, AddressType.IP_ADDRESS.getAddressType()) ? c.e.mp_wl_port_forwarding_ip_address : f0.g(str, AddressType.MAC_ADDRESS.getAddressType()) ? c.e.mp_wl_port_forwarding_mac_address : c.k.common_unknown;
    }

    /* access modifiers changed from: private */
    public static final void k(e eVar, com.tplink.design.list.c cVar, View view) {
        if (f32702e == null) {
            f32702e = new sb.c();
        }
        if (!f32702e.b(d.b("com/tplink/apps/feature/nat/portforwarding/adapter/PortForwardingAddressTypeAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(eVar, "this$0");
            f0.p(cVar, "$holder");
            String str = eVar.f32703a.get(cVar.j());
            f0.o(str, "addressTypeList[holder.absoluteAdapterPosition]");
            eVar.f32704b = str;
            eVar.notifyItemChanged(cVar.j());
            int i10 = eVar.f32705c;
            if (i10 >= 0 && i10 < eVar.f32703a.size()) {
                eVar.notifyItemChanged(eVar.f32705c);
            }
            eVar.f32705c = cVar.j();
        }
    }

    @Nullable
    public final a g() {
        return this.f32706d;
    }

    public int getItemCount() {
        return this.f32703a.size();
    }

    public final int h() {
        return this.f32705c;
    }

    @NotNull
    public final String i() {
        return this.f32704b;
    }

    /* renamed from: j */
    public void onBindViewHolder(@NotNull com.tplink.design.list.c cVar, int i10) {
        f0.p(cVar, "holder");
        String str = this.f32703a.get(i10);
        f0.o(str, "addressTypeList[position]");
        String str2 = str;
        cVar.T().setActionMode(1);
        cVar.T().K(i10 != this.f32703a.size() - 1);
        cVar.T().getActionRadio().setClickable(false);
        if (f0.g(str2, this.f32704b)) {
            int j10 = cVar.j();
            this.f32705c = j10;
            a aVar = this.f32706d;
            if (aVar != null) {
                aVar.a(j10);
            }
            cVar.T().getActionRadio().setChecked(true);
        } else {
            cVar.T().getActionRadio().setChecked(false);
        }
        cVar.T().setTitleText(f(str2));
        cVar.f13134a.setOnClickListener(new d(this, cVar));
    }

    @NotNull
    /* renamed from: l */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return com.tplink.design.list.c.J.a(viewGroup);
    }

    public final void m(@Nullable a aVar) {
        this.f32706d = aVar;
    }

    public final void n(int i10) {
        this.f32705c = i10;
    }

    public final void o(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f32704b = str;
    }
}
