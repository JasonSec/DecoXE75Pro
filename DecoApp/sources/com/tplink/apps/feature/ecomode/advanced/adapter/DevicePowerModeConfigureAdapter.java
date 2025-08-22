package com.tplink.apps.feature.ecomode.advanced.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.d;
import com.tplink.design.util.accessibility.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB)\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b&\u0010'J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u001e\u0010\u000e\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/adapter/DevicePowerModeConfigureAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/d;", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "item", "Landroid/content/Context;", "context", "", "h", "holder", "Lkotlin/d1;", "n", "", "list", "m", "Landroid/view/ViewGroup;", "parent", "", "viewType", "k", "getItemCount", "position", "i", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/DevicePowerModeConfigureAdapter$a;", "listener", "l", "a", "Ljava/util/List;", "deviceList", "b", "Landroid/content/Context;", "", "c", "Z", "isShow", "d", "Lcom/tplink/apps/feature/ecomode/advanced/adapter/DevicePowerModeConfigureAdapter$a;", "mDeviceClickLister", "<init>", "(Ljava/util/List;Landroid/content/Context;Z)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class DevicePowerModeConfigureAdapter extends RecyclerView.Adapter<d> {

    /* renamed from: e  reason: collision with root package name */
    private static c f30278e;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<EcoModeDeviceItem> f30279a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public Context f30280b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f30281c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private a f30282d;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/adapter/DevicePowerModeConfigureAdapter$a;", "", "", "deviceId", "Lkotlin/d1;", "a", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@Nullable String str);
    }

    public DevicePowerModeConfigureAdapter(@NotNull List<EcoModeDeviceItem> list, @Nullable Context context, boolean z10) {
        f0.p(list, "deviceList");
        this.f30279a = list;
        this.f30280b = context;
        this.f30281c = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DevicePowerModeConfigureAdapter(List list, Context context, boolean z10, int i10, u uVar) {
        this(list, context, (i10 & 4) != 0 ? false : z10);
    }

    /* access modifiers changed from: private */
    public final String h(EcoModeDeviceItem ecoModeDeviceItem, Context context) {
        String w10;
        PowerModeBean powerMode;
        String B;
        if (!f0.g(ecoModeDeviceItem.getEnable(), Boolean.TRUE)) {
            return context.getString(c.h.mp_ad_eco_mode_is_off);
        }
        PowerModeBean powerMode2 = ecoModeDeviceItem.getPowerMode();
        if (powerMode2 == null || (w10 = com.tplink.apps.feature.ecomode.advanced.widget.a.w(powerMode2, context)) == null) {
            return null;
        }
        String string = context.getString(c.h.mp_ad_eco_mode_accessibility_power_saving_mode_str_mode, new Object[]{w10});
        f0.o(string, "context.getString(\n     …           mode\n        )");
        PowerModeBean powerMode3 = ecoModeDeviceItem.getPowerMode();
        if (f0.g(powerMode3 != null ? powerMode3.getType() : null, "auto_power") || (powerMode = ecoModeDeviceItem.getPowerMode()) == null || (B = com.tplink.apps.feature.ecomode.advanced.widget.a.B(powerMode, context)) == null) {
            return string;
        }
        String string2 = context.getString(c.k.common_placeholder_within_blank, new Object[]{context.getString(c.h.mp_ad_eco_mode_effective_time), B});
        f0.o(string2, "context.getString(\n     …cheduleType\n            )");
        return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void j(EcoModeDeviceItem ecoModeDeviceItem, DevicePowerModeConfigureAdapter devicePowerModeConfigureAdapter, View view) {
        a aVar;
        if (f30278e == null) {
            f30278e = new sb.c();
        }
        if (!f30278e.b(sb.d.b("com/tplink/apps/feature/ecomode/advanced/adapter/DevicePowerModeConfigureAdapter", "onBindViewHolder$lambda$0", new Object[]{view}))) {
            f0.p(ecoModeDeviceItem, "$item");
            f0.p(devicePowerModeConfigureAdapter, "this$0");
            if (f0.g(ecoModeDeviceItem.getSupportAutoMode(), Boolean.TRUE) && (aVar = devicePowerModeConfigureAdapter.f30282d) != null) {
                aVar.a(ecoModeDeviceItem.getDeviceId());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0051, code lost:
        r5 = r8.getPowerMode();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n(com.tplink.design.list.d r7, com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem r8) {
        /*
            r6 = this;
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            android.widget.TextView r0 = r0.getContent()
            android.content.Context r1 = r6.f30280b
            r2 = 1086324736(0x40c00000, float:6.0)
            int r1 = com.tplink.libtputility.platform.a.b(r1, r2)
            r0.setCompoundDrawablePadding(r1)
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            android.widget.TextView r0 = r0.getDetail()
            android.content.Context r1 = r6.f30280b
            int r1 = com.tplink.libtputility.platform.a.b(r1, r2)
            r0.setCompoundDrawablePadding(r1)
            boolean r0 = r6.f30281c
            r1 = 0
            if (r0 == 0) goto L_0x0031
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            r0.setEndIcon((android.graphics.drawable.Drawable) r1)
            goto L_0x003a
        L_0x0031:
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            int r2 = com.tplink.apps.design.c.f.mp_svg_arrow_end
            r0.setEndIcon((int) r2)
        L_0x003a:
            java.lang.Boolean r0 = r8.getEnable()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            r2 = 8
            r3 = 0
            if (r0 == 0) goto L_0x00b5
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            android.content.Context r4 = r6.f30280b
            if (r4 == 0) goto L_0x005c
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r5 = r8.getPowerMode()
            if (r5 == 0) goto L_0x005c
            java.lang.String r4 = com.tplink.apps.feature.ecomode.advanced.widget.a.w(r5, r4)
            goto L_0x005d
        L_0x005c:
            r4 = r1
        L_0x005d:
            r0.setContentText((java.lang.String) r4)
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            android.widget.TextView r0 = r0.getContent()
            int r4 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_mode_on_leaf
            r0.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r3, r3, r3)
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r0 = r8.getPowerMode()
            if (r0 == 0) goto L_0x0078
            java.lang.String r0 = r0.getType()
            goto L_0x0079
        L_0x0078:
            r0 = r1
        L_0x0079:
            java.lang.String r4 = "auto_power"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            if (r0 == 0) goto L_0x0082
            goto L_0x00cb
        L_0x0082:
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            android.widget.TextView r0 = r0.getDetail()
            r0.setVisibility(r3)
            com.tplink.design.list.TPThreeLineItemView r0 = r7.T()
            android.widget.TextView r0 = r0.getDetail()
            android.content.Context r2 = r6.f30280b
            if (r2 == 0) goto L_0x00a4
            com.tplink.apps.data.ecomode.advanced.model.PowerModeBean r8 = r8.getPowerMode()
            if (r8 == 0) goto L_0x00a4
            java.lang.String r8 = com.tplink.apps.feature.ecomode.advanced.widget.a.B(r8, r2)
            r1 = r8
        L_0x00a4:
            r0.setText(r1)
            com.tplink.design.list.TPThreeLineItemView r7 = r7.T()
            android.widget.TextView r7 = r7.getDetail()
            int r8 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_schedule
            r7.setCompoundDrawablesRelativeWithIntrinsicBounds(r8, r3, r3, r3)
            goto L_0x00d6
        L_0x00b5:
            com.tplink.design.list.TPThreeLineItemView r8 = r7.T()
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.h.mp_ad_eco_mode_is_off
            r8.setContentText((int) r0)
            com.tplink.design.list.TPThreeLineItemView r8 = r7.T()
            android.widget.TextView r8 = r8.getContent()
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.d.mp_ad_svg_eco_mode_off_leaf
            r8.setCompoundDrawablesRelativeWithIntrinsicBounds(r0, r3, r3, r3)
        L_0x00cb:
            com.tplink.design.list.TPThreeLineItemView r7 = r7.T()
            android.widget.TextView r7 = r7.getDetail()
            r7.setVisibility(r2)
        L_0x00d6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.ecomode.advanced.adapter.DevicePowerModeConfigureAdapter.n(com.tplink.design.list.d, com.tplink.apps.data.ecomode.advanced.model.EcoModeDeviceItem):void");
    }

    public int getItemCount() {
        return this.f30279a.size();
    }

    /* renamed from: i */
    public void onBindViewHolder(@NotNull d dVar, int i10) {
        Context context;
        f0.p(dVar, "holder");
        EcoModeDeviceItem ecoModeDeviceItem = this.f30279a.get(i10);
        TPThreeLineItemView T = dVar.T();
        String str = null;
        if (ecoModeDeviceItem.isMaster() && (context = this.f30280b) != null) {
            str = context.getString(c.k.common_main_deco);
        }
        T.setLabelText(str);
        if (ecoModeDeviceItem.getDeviceModelResId() != -1 && !this.f30281c) {
            dVar.T().setStartIcon(ecoModeDeviceItem.getDeviceModelResId());
        }
        dVar.T().getTitle().setTextSize(14.0f);
        dVar.T().setTitleText(ecoModeDeviceItem.getDeviceName());
        if (f0.g(ecoModeDeviceItem.getSupportAutoMode(), Boolean.TRUE)) {
            n(dVar, ecoModeDeviceItem);
        } else {
            dVar.T().getContent().setVisibility(8);
            dVar.T().getDetail().setVisibility(8);
        }
        dVar.T().setOnClickListener(new c(ecoModeDeviceItem, this));
        TPThreeLineItemView T2 = dVar.T();
        boolean z10 = true;
        if (i10 == this.f30279a.size() - 1) {
            z10 = false;
        }
        T2.K(z10);
        if (!this.f30281c) {
            b7.a.p(dVar, i10, getItemCount(), 0, 4, (Object) null);
        }
        View rootView = dVar.T().getRootView();
        f0.o(rootView, "holder.lineItem.rootView");
        g.g(rootView).r(new DevicePowerModeConfigureAdapter$onBindViewHolder$2(ecoModeDeviceItem, this, dVar));
    }

    @NotNull
    /* renamed from: k */
    public d onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        return d.J.a(viewGroup);
    }

    public final void l(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f30282d = aVar;
    }

    public final void m(@NotNull List<EcoModeDeviceItem> list, @Nullable Context context) {
        f0.p(list, "list");
        y.k0(list);
        this.f30279a.clear();
        this.f30279a.addAll(list);
        this.f30280b = context;
        notifyDataSetChanged();
    }
}
