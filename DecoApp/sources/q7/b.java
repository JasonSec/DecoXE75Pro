package q7;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.c;
import com.tplink.design.radio.TPRadioButton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r7.a;
import sb.d;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b&\u0010'J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0010\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0019j\b\u0012\u0004\u0012\u00020\u000e`\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR0\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u001ej\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0005`\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lq7/b;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/c;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "getItemCount", "holder", "position", "Lkotlin/d1;", "f", "", "", "list", "i", "param", "k", "Landroid/view/View$OnClickListener;", "listener", "j", "a", "Ljava/lang/String;", "selectedType", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mConnectionTypeList", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "c", "Ljava/util/HashMap;", "mConnectTypeMap", "d", "Landroid/view/View$OnClickListener;", "connectionTypeList", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class b extends RecyclerView.Adapter<c> {

    /* renamed from: e  reason: collision with root package name */
    private static sb.c f34721e;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f34722a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<String> f34723b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, Integer> f34724c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f34725d;

    public b(@NotNull List<String> list, @Nullable String str) {
        f0.p(list, "connectionTypeList");
        this.f34722a = str;
        ArrayList<String> arrayList = new ArrayList<>();
        this.f34723b = arrayList;
        HashMap<String, Integer> hashMap = new HashMap<>();
        this.f34724c = hashMap;
        int i10 = c.d.mp_wl_dynamic_ip;
        hashMap.put("dynamic_ip", Integer.valueOf(i10));
        hashMap.put("static_ip", Integer.valueOf(c.d.mp_wl_static_ip));
        int i11 = c.d.mp_wl_pppoe;
        hashMap.put("pppoe", Integer.valueOf(i11));
        hashMap.put("l2tp", Integer.valueOf(c.d.mp_wl_l2tp));
        hashMap.put("pptp", Integer.valueOf(c.d.mp_wl_pptp));
        hashMap.put("dslite", Integer.valueOf(c.d.mp_wl_dslite));
        hashMap.put("v6_plus", Integer.valueOf(c.d.mp_wl_v6_plus));
        hashMap.put("dynamic_ipv6", Integer.valueOf(i10));
        hashMap.put("pppoev6", Integer.valueOf(i11));
        hashMap.put("6to4", Integer.valueOf(c.d.mp_wl_ipv6_to_ipv4));
        hashMap.put("bridge", Integer.valueOf(c.d.mp_wl_bridge));
        hashMap.put("ocn", Integer.valueOf(c.d.mp_wl_ocn));
        arrayList.addAll(list);
    }

    /* access modifiers changed from: private */
    public static final void g(b bVar, String str, View view) {
        if (f34721e == null) {
            f34721e = new sb.c();
        }
        if (!f34721e.b(d.b("com/tplink/apps/feature/internet/wan/adapter/InternetConnectionTypeAdapter", "onBindViewHolder$lambda$1$lambda$0", new Object[]{view}))) {
            f0.p(bVar, "this$0");
            f0.p(str, "$param");
            bVar.f34722a = str;
            View.OnClickListener onClickListener = bVar.f34725d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            bVar.notifyDataSetChanged();
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull com.tplink.design.list.c cVar, int i10) {
        f0.p(cVar, "holder");
        String str = this.f34723b.get(i10);
        f0.o(str, "mConnectionTypeList[position]");
        String str2 = str;
        TPSingleLineItemView T = cVar.T();
        T.setTag(str2);
        T.setActionChecked(f0.g(str2, this.f34722a));
        Context context = T.getContext();
        Integer num = this.f34724c.get(str2);
        if (num == null) {
            num = Integer.valueOf(c.d.mp_wl_dynamic_ip);
        }
        f0.o(num, "mConnectTypeMap[param] ?…R.string.mp_wl_dynamic_ip");
        T.setTitleText(context.getString(num.intValue()));
        T.setOnClickListener(new a(this, str2));
        TPRadioButton actionRadio = T.getActionRadio();
        boolean z10 = false;
        actionRadio.setClickable(false);
        a.e(cVar, i10, getItemCount(), 0);
        TPSingleLineItemView T2 = cVar.T();
        if (i10 != getItemCount() - 1) {
            z10 = true;
        }
        T2.K(z10);
    }

    public int getItemCount() {
        return this.f34723b.size();
    }

    @NotNull
    /* renamed from: h */
    public com.tplink.design.list.c onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        com.tplink.design.list.c a10 = com.tplink.design.list.c.J.a(viewGroup);
        a10.T().setActionMode(1);
        return a10;
    }

    public final void i(@NotNull List<String> list) {
        f0.p(list, "list");
        this.f34723b.clear();
        this.f34723b.addAll(list);
        notifyDataSetChanged();
    }

    public final void j(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f34725d = onClickListener;
    }

    public final void k(@Nullable String str) {
        this.f34722a = str;
        notifyDataSetChanged();
    }
}
