package com.tplink.apps.feature.ecomode.advanced.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.util.accessibility.g;
import j7.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0016\u001aB)\u0012\u0018\b\u0002\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0014j\b\u0012\u0004\u0012\u00020\b`\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0016\u0010\n\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007J\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u001c\u0010\u0013\u001a\u00020\u00052\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0016R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0014j\b\u0012\u0004\u0012\u00020\b`\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter$b;", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter$a;", "listener", "Lkotlin/d1;", "i", "", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "list", "j", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h", "getItemCount", "holder", "position", "f", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "deviceStatusList", "Landroid/content/Context;", "b", "Landroid/content/Context;", "context", "c", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter$a;", "mListener", "<init>", "(Ljava/util/ArrayList;Landroid/content/Context;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class EcoDeviceStatusAdapter extends RecyclerView.Adapter<b> {

    /* renamed from: d  reason: collision with root package name */
    private static c f30283d;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<EcoModeDeviceItem> f30284a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Context f30285b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private a f30286c;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter$a;", "", "", "deviceId", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@Nullable String str);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter$b;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Lj7/z;", "I", "Lj7/z;", "S", "()Lj7/z;", "T", "(Lj7/z;)V", "binding", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter;Landroid/view/View;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public final class b extends RecyclerView.a0 {
        @NotNull
        private z I;
        final /* synthetic */ EcoDeviceStatusAdapter J;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull EcoDeviceStatusAdapter ecoDeviceStatusAdapter, View view) {
            super(view);
            f0.p(view, "itemView");
            this.J = ecoDeviceStatusAdapter;
            z a10 = z.a(view);
            f0.o(a10, "bind(itemView)");
            this.I = a10;
        }

        @NotNull
        public final z S() {
            return this.I;
        }

        public final void T(@NotNull z zVar) {
            f0.p(zVar, "<set-?>");
            this.I = zVar;
        }
    }

    public EcoDeviceStatusAdapter(@NotNull ArrayList<EcoModeDeviceItem> arrayList, @NotNull Context context) {
        f0.p(arrayList, "deviceStatusList");
        f0.p(context, "context");
        this.f30284a = arrayList;
        this.f30285b = context;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EcoDeviceStatusAdapter(ArrayList arrayList, Context context, int i10, u uVar) {
        this((i10 & 1) != 0 ? new ArrayList() : arrayList, context);
    }

    /* access modifiers changed from: private */
    public static final void g(EcoDeviceStatusAdapter ecoDeviceStatusAdapter, EcoModeDeviceItem ecoModeDeviceItem, View view) {
        if (f30283d == null) {
            f30283d = new c();
        }
        if (!f30283d.b(d.b("com/tplink/apps/feature/ecomode/advanced/adapter/EcoDeviceStatusAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(ecoDeviceStatusAdapter, "this$0");
            f0.p(ecoModeDeviceItem, "$item");
            a aVar = ecoDeviceStatusAdapter.f30286c;
            if (aVar != null) {
                aVar.a(ecoModeDeviceItem.getDeviceId());
            }
        }
    }

    /* renamed from: f */
    public void onBindViewHolder(@NotNull b bVar, int i10) {
        f0.p(bVar, "holder");
        EcoModeDeviceItem ecoModeDeviceItem = this.f30284a.get(i10);
        f0.o(ecoModeDeviceItem, "deviceStatusList[position]");
        EcoModeDeviceItem ecoModeDeviceItem2 = ecoModeDeviceItem;
        bVar.S().f33637b.setTitleText(ecoModeDeviceItem2.getDeviceName());
        bVar.S().f33637b.setContentText(com.tplink.apps.feature.ecomode.advanced.widget.a.i(ecoModeDeviceItem2, this.f30285b));
        bVar.S().f33637b.getContent().setSingleLine(false);
        bVar.S().f33637b.setLabelText(ecoModeDeviceItem2.isMaster() ? this.f30285b.getString(c.k.common_main_deco) : null);
        if (f0.g(ecoModeDeviceItem2.isActive(), Boolean.FALSE)) {
            if (ecoModeDeviceItem2.getDeviceModelResId() != -1) {
                bVar.S().f33637b.setStartIcon(ecoModeDeviceItem2.getDeviceModelResId());
            }
        } else if (ecoModeDeviceItem2.getDeviceModelResId() != -1) {
            bVar.S().f33637b.setStartIcon((Drawable) new tb.a(e.a.b(this.f30285b, ecoModeDeviceItem2.getDeviceModelResId()), e.a.b(this.f30285b, c.d.mp_ad_device_in_eco), com.tplink.libtputility.platform.a.b(this.f30285b, 24.0f)));
        }
        bVar.S().getRoot().setOnClickListener(new d(this, ecoModeDeviceItem2));
        LinearLayout b10 = bVar.S().getRoot();
        f0.o(b10, "holder.binding.root");
        g.g(b10).h(new EcoDeviceStatusAdapter$onBindViewHolder$2(bVar));
    }

    public int getItemCount() {
        return this.f30284a.size();
    }

    @NotNull
    /* renamed from: h */
    public b onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        z d10 = z.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        f0.o(d10, "inflate(LayoutInflater.f….context), parent, false)");
        LinearLayout b10 = d10.getRoot();
        f0.o(b10, "binding.root");
        return new b(this, b10);
    }

    public final void i(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f30286c = aVar;
    }

    public final void j(@Nullable List<EcoModeDeviceItem> list) {
        if (list != null) {
            this.f30284a.clear();
            this.f30284a.addAll(list);
            notifyDataSetChanged();
        }
    }
}
