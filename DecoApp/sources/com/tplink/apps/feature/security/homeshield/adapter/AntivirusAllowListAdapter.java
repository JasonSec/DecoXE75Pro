package com.tplink.apps.feature.security.homeshield.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.list.e;
import java.util.List;
import o8.g;

public class AntivirusAllowListAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private List<n8.b> f39109a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f39110b;

    /* renamed from: c  reason: collision with root package name */
    private final AntivirusSecurityType f39111c;

    private @interface ItemViewType {
        public static final int ALLOW_LIST_ITEM = 1;
        public static final int ALLOW_LIST_TIP = 0;
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39112a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39112a = r0
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39112a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39112a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.adapter.AntivirusAllowListAdapter.a.<clinit>():void");
        }
    }

    static class b extends RecyclerView.a0 {
        g I;

        public b(@NonNull g gVar) {
            super(gVar.getRoot());
            this.I = gVar;
        }
    }

    public AntivirusAllowListAdapter(List<n8.b> list, AntivirusSecurityType antivirusSecurityType) {
        this.f39109a = list;
        this.f39111c = antivirusSecurityType;
    }

    private int f(AntivirusSecurityType antivirusSecurityType) {
        int i10 = a.f39112a[antivirusSecurityType.ordinal()];
        if (i10 == 1) {
            return c.f.security_scan_web_protection_title;
        }
        if (i10 == 2) {
            return c.f.home_care_antivirus_intrusion_prevention;
        }
        if (i10 != 3) {
            return 0;
        }
        return c.f.homecare_guide_item_iot_protection_title;
    }

    private void g(@NonNull e eVar, int i10) {
        boolean z10 = true;
        b7.a.o(eVar, i10, getItemCount() - 1, 0);
        n8.b bVar = this.f39109a.get(i10);
        AntivirusWhitelistClient c10 = bVar.c();
        TPTwoLineItemView T = eVar.T();
        T.setTag(c10);
        T.setOnClickListener(this.f39110b);
        if (i10 + 1 >= getItemCount()) {
            z10 = false;
        }
        T.K(z10);
        if (xd.b.i(c10.getName())) {
            T.setTitleText(c10.getMac());
            T.setContentText((String) null);
        } else {
            T.setTitleText(c10.getName());
            T.setContentText(c10.getMac());
        }
        if (bVar.l()) {
            T.setLabelText(c.k.common_me);
        } else {
            T.setLabelText((String) null);
        }
        T.getStartIcon().setVisibility(0);
        j(T, bVar);
        T.getStartIcon().setImportantForAccessibility(2);
        T.setEndIcon(c.f.mp_svg_nav_more_secondary);
        T.getEndIcon().setContentDescription(T.getContext().getString(c.k.common_remove));
        com.tplink.design.util.accessibility.g.g(T).r(new a(bVar, T, c10));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String h(n8.b bVar, TPTwoLineItemView tPTwoLineItemView, AntivirusWhitelistClient antivirusWhitelistClient) {
        Context context;
        int i10;
        String str;
        if (bVar.m()) {
            context = tPTwoLineItemView.getContext();
            i10 = c.k.common_online;
        } else {
            context = tPTwoLineItemView.getContext();
            i10 = c.k.common_offline;
        }
        String string = context.getString(i10);
        if (xd.b.i(antivirusWhitelistClient.getName())) {
            str = com.tplink.design.util.accessibility.g.s(tPTwoLineItemView.getLabel().getText().toString(), tPTwoLineItemView.getContext().getString(c.f.mp_security_device_content_mac, new Object[]{tPTwoLineItemView.getTitle().getText().toString().replace("-", "")}));
        } else {
            str = com.tplink.design.util.accessibility.g.s(antivirusWhitelistClient.getName(), tPTwoLineItemView.getLabel().getText().toString(), tPTwoLineItemView.getContext().getString(c.f.mp_security_device_content_mac, new Object[]{tPTwoLineItemView.getContent().getText().toString().replace("-", "")}));
        }
        return com.tplink.design.util.accessibility.g.s(str, string);
    }

    private void j(TPTwoLineItemView tPTwoLineItemView, n8.b bVar) {
        AntivirusWhitelistClient c10 = bVar.c();
        boolean iot = c10.getIot();
        String type = c10.getType();
        tPTwoLineItemView.setStartIcon(iot ? b7.a.f(type, bVar.m()) : b7.a.d(type, bVar.m()));
        if (bVar.g() != null) {
            tPTwoLineItemView.setStartIcon((Drawable) new tb.a(tPTwoLineItemView.getStartIcon().getDrawable(), e.a.b(tPTwoLineItemView.getContext(), bVar.g().intValue()), com.tplink.libtputility.platform.a.b(tPTwoLineItemView.getContext(), 24.0f)));
        }
    }

    public int getItemCount() {
        List<n8.b> list = this.f39109a;
        return (list == null ? 0 : list.size()) + 1;
    }

    public int getItemViewType(int i10) {
        return i10 == 0 ? 0 : 1;
    }

    public void i(View.OnClickListener onClickListener) {
        this.f39110b = onClickListener;
    }

    public void k(List<n8.b> list) {
        this.f39109a = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (getItemViewType(i10) == 0) {
            Context context = a0Var.f13134a.getContext();
            ((b) a0Var).I.f49337b.setText(context.getString(c.f.exceptions_note, new Object[]{context.getString(f(this.f39111c))}));
            return;
        }
        g((e) a0Var, i10 - 1);
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return i10 == 0 ? new b(g.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : e.S(viewGroup);
    }
}
