package com.tplink.apps.feature.iptv.wan.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.design.extentions.b;
import com.tplink.design.list.d;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b,\u0010-J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u001a\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J \u0010\u0016\u001a\u00020\u00062\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011J\u0014\u0010\u0018\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013J\u000e\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019R$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00040\u001cj\b\u0012\u0004\u0012\u00020\u0004`\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/adapter/c;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/d;", "holder", "Lcom/tplink/apps/data/iptv/model/a;", "device", "Lkotlin/d1;", "i", "h", "Landroid/view/ViewGroup;", "parent", "", "viewType", "f", "position", "e", "getItemCount", "", "", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "map", "k", "iptvPortDeviceItemList", "g", "Landroid/view/View$OnClickListener;", "listener", "j", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "mData", "", "b", "Z", "mIsGatewayDeviceOffline", "", "c", "Ljava/util/Map;", "usedPortMap", "d", "Landroid/view/View$OnClickListener;", "mOnClickListener", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class c extends RecyclerView.Adapter<d> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<com.tplink.apps.data.iptv.model.a> f31866a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f31867b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<PortItem>> f31868c = new HashMap();
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f31869d;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/iptv/wan/adapter/c$a", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f31870a;

        a(d dVar) {
            this.f31870a = dVar;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z10 && z11) {
                this.f31870a.T().performClick();
            }
        }
    }

    private final void h(d dVar, com.tplink.apps.data.iptv.model.a aVar) {
        if (aVar == null || !f0.g(aVar.F(), Boolean.TRUE)) {
            dVar.T().getLabel().setVisibility(8);
            return;
        }
        dVar.T().getLabel().setVisibility(0);
        dVar.T().getLabel().setText(c.k.common_main_deco);
        TextViewCompat.E(dVar.T().getLabel(), b.p.Widget_TPDesign_TextView_Surface_Body2);
        dVar.T().getLabel().setBackgroundResource(c.f.mp_shape_rect_label_yellow_bg);
    }

    private final void i(d dVar, com.tplink.apps.data.iptv.model.a aVar) {
        int i10;
        TextView textView;
        Context context = dVar.T().getContext();
        if (aVar != null) {
            Boolean B = aVar.B();
            Boolean bool = Boolean.TRUE;
            if (f0.g(B, bool)) {
                if (f0.g(aVar.D(), bool) && !f0.g(aVar.H(), bool)) {
                    TextViewCompat.E(dVar.T().getContent(), b.p.Widget_TPDesign_TextView_Primary_Body1);
                    if (f0.g(aVar.E(), bool) || f0.g(aVar.G(), bool)) {
                        String string = context.getString(f0.g(aVar.E(), bool) ? c.C0298c.mp_wl_common_3g_4g : c.C0298c.mp_wl_common_4g_5g);
                        f0.o(string, "if (device.isLteBackupOn…tring.mp_wl_common_4g_5g)");
                        dVar.T().getContent().setText(context.getString(c.C0298c.mp_wl_common_brackets_placeholder_format, new Object[]{context.getString(c.k.common_online), string}));
                        return;
                    }
                    dVar.T().getContent().setText(dVar.f13134a.getContext().getString(c.k.common_online));
                    return;
                }
                TextViewCompat.E(dVar.T().getContent(), b.p.Widget_TPDesign_TextView_Error_Body1);
                textView = dVar.T().getContent();
                i10 = c.C0298c.mp_wl_deco_device_status_no_internet;
                textView.setText(i10);
            }
        }
        if (aVar == null || !f0.g(aVar.H(), Boolean.TRUE)) {
            if (aVar != null && !f0.g(aVar.C(), Boolean.TRUE)) {
                TextViewCompat.E(dVar.T().getContent(), b.p.Widget_TPDesign_TextView_Error_Body1);
                textView = dVar.T().getContent();
                i10 = c.C0298c.mp_wl_deco_device_status_re_disconnected;
                textView.setText(i10);
            } else if (aVar == null || !f0.g(aVar.D(), Boolean.TRUE)) {
                TextViewCompat.E(dVar.T().getContent(), b.p.Widget_TPDesign_TextView_Error_Body1);
                boolean z10 = this.f31867b;
                textView = dVar.T().getContent();
                if (!z10) {
                    i10 = c.k.common_offline;
                    textView.setText(i10);
                }
                i10 = c.C0298c.mp_wl_deco_device_status_no_internet;
                textView.setText(i10);
            } else if (!this.f31867b) {
                TextViewCompat.E(dVar.T().getContent(), b.p.Widget_TPDesign_TextView_Primary_Body1);
                textView = dVar.T().getContent();
                i10 = c.k.common_online;
                textView.setText(i10);
            }
        }
        TextViewCompat.E(dVar.T().getContent(), b.p.Widget_TPDesign_TextView_Error_Body1);
        textView = dVar.T().getContent();
        i10 = c.C0298c.mp_wl_deco_device_status_no_internet;
        textView.setText(i10);
    }

    /* renamed from: e */
    public void onBindViewHolder(@NotNull d dVar, int i10) {
        f0.p(dVar, "holder");
        com.tplink.apps.data.iptv.model.a aVar = this.f31866a.get(i10);
        f0.o(aVar, "mData[position]");
        com.tplink.apps.data.iptv.model.a aVar2 = aVar;
        dVar.T().setTag(aVar2);
        dVar.T().K(i10 + 1 != getItemCount());
        dVar.T().setOnClickListener(this.f31869d);
        dVar.T().setActionCheckedChangeListener(new a(dVar));
        dVar.T().getStartIcon().setVisibility(0);
        List list = this.f31868c.get(aVar2.v());
        if (list != null && (!list.isEmpty())) {
            dVar.T().getTag().setText(String.valueOf(list.size()));
            dVar.T().getTag().setVisibility(0);
        }
        i(dVar, aVar2);
        h(dVar, aVar2);
        dVar.T().getTitle().setText(aVar2.x());
        dVar.T().getDetail().setText(aVar2.w());
        dVar.T().getStartIcon().setImageResource(aVar2.s());
        b7.a.o(dVar, i10, getItemCount(), 0);
        dVar.T().getBackground().setTint(ContextCompat.getColor(dVar.T().getContext(), b.e.tpds_color_bottom_sheet_card_background));
    }

    @NotNull
    /* renamed from: f */
    public d onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return d.J.a(viewGroup);
    }

    public final void g(@NotNull List<com.tplink.apps.data.iptv.model.a> list) {
        f0.p(list, "iptvPortDeviceItemList");
        this.f31866a.clear();
        this.f31867b = false;
        for (com.tplink.apps.data.iptv.model.a next : list) {
            Boolean B = next.B();
            Boolean bool = Boolean.TRUE;
            if (f0.g(B, bool) && !f0.g(next.D(), bool)) {
                this.f31867b = true;
            }
            this.f31866a.add(next);
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f31866a.size();
    }

    public final void j(@NotNull View.OnClickListener onClickListener) {
        f0.p(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f31869d = onClickListener;
    }

    public final void k(@NotNull Map<String, ? extends List<PortItem>> map) {
        f0.p(map, a.c.f59462w);
        this.f31868c.clear();
        this.f31868c.putAll(map);
        notifyDataSetChanged();
    }
}
