package com.tplink.apps.feature.smart.onboarding.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.onboarding.bean.IotBrandProfileBean;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.list.TPSingleLineItemView;
import java.util.List;
import sb.c;
import sb.d;
import y8.y0;

public class q0 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final List<IotBrandProfileBean> f40877a;

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f40878b = null;

    /* renamed from: c  reason: collision with root package name */
    private c f40879c;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f40880a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotModuleType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f40880a = r0
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TPRA     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f40880a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f40880a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.NEST     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f40880a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.HUE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f40880a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r1 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.MATTER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.adapter.q0.a.<clinit>():void");
        }
    }

    static class b extends RecyclerView.a0 {
        y0 I;

        public b(y0 y0Var) {
            super(y0Var.getRoot());
            this.I = y0Var;
        }
    }

    public q0(List<IotBrandProfileBean> list) {
        this.f40877a = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(IotBrandProfileBean iotBrandProfileBean, View view) {
        if (this.f40879c == null) {
            this.f40879c = new c();
        }
        if (!this.f40879c.b(d.b("com/tplink/apps/feature/smart/onboarding/adapter/IotBrandProfileAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            view.setTag(iotBrandProfileBean);
            this.f40878b.onClick(view);
        }
    }

    private void j(b bVar, IotBrandProfileBean iotBrandProfileBean) {
        y0 y0Var = bVar.I;
        ShapeableImageView shapeableImageView = y0Var.f53324b;
        TextView textView = y0Var.f53326d;
        if (iotBrandProfileBean.getBadgeNumber() > 0) {
            shapeableImageView.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(String.valueOf(iotBrandProfileBean.getBadgeNumber()));
            return;
        }
        shapeableImageView.setVisibility(8);
        textView.setVisibility(8);
    }

    /* renamed from: g */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        int i11;
        IotBrandProfileBean iotBrandProfileBean = this.f40877a.get(i10);
        TPSingleLineItemView b10 = bVar.I.getRoot();
        ImageView j10 = b10.getItemViewHelper().j();
        boolean z10 = false;
        j10.setPaddingRelative(0, j10.getPaddingTop(), j10.getPaddingEnd(), j10.getPaddingBottom());
        if (iotBrandProfileBean != null) {
            int i12 = a.f40880a[iotBrandProfileBean.getModuleType().ordinal()];
            if (i12 == 1) {
                b10.setStartIcon(c.C0348c.mp_iot_svg_brand_kasa);
                i11 = c.i.mp_iot_kasa_text;
            } else if (i12 == 2) {
                b10.setStartIcon(c.C0348c.mp_iot_svg_brand_tapo);
                i11 = c.i.mp_iot_tapo_text;
            } else if (i12 == 3) {
                b10.setStartIcon(c.h.mp_iot_ic_iotbrand_nest_product);
                i11 = c.i.mp_iot_iot_profile_nest_title;
            } else if (i12 == 4) {
                b10.setStartIcon(c.h.mp_iot_ic_brand_hue);
                i11 = c.i.mp_iot_iot_profile_philips_title;
            } else if (i12 != 5) {
                b10.setStartIcon(c.C0348c.mp_iot_svg_brand_other);
                i11 = c.k.client_type_other;
            } else {
                b10.setStartIcon(c.C0348c.mp_iot_svg_brand_matter);
                i11 = c.i.mp_iot_text_matter;
            }
            b10.setTitleText(i11);
            if (i10 + 1 != getItemCount()) {
                z10 = true;
            }
            b10.K(z10);
            j(bVar, iotBrandProfileBean);
        }
        if (this.f40878b != null) {
            b10.setOnClickListener(new p0(this, iotBrandProfileBean));
        }
    }

    public int getItemCount() {
        List<IotBrandProfileBean> list = this.f40877a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @NonNull
    /* renamed from: h */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(y0.a(LayoutInflater.from(viewGroup.getContext()).inflate(c.f.mp_iot_item_iot_brand, viewGroup, false)));
    }

    public void i(View.OnClickListener onClickListener) {
        this.f40878b = onClickListener;
    }
}
