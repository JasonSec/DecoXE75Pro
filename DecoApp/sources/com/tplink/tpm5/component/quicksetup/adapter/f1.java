package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.ak;
import java.util.List;

public class f1 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private final List<EnumOperationMode> f76348a;

    /* renamed from: b  reason: collision with root package name */
    private final OnboardingDeviceModel f76349b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f76350c;

    public static class a extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final ak I;

        public a(@NonNull View view) {
            super(view);
            this.I = ak.a(view);
        }
    }

    public f1(@NonNull OnboardingDeviceModel onboardingDeviceModel) {
        this.f76348a = onboardingDeviceModel.getSupportedOperationMode();
        this.f76349b = onboardingDeviceModel;
    }

    /* renamed from: e */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        TextView textView;
        TextView textView2;
        int i11;
        EnumOperationMode enumOperationMode = this.f76348a.get(i10);
        EnumOperationMode enumOperationMode2 = EnumOperationMode.MODE_MOBILE_5G;
        int i12 = R.string.mesh_onboarding_mode_lte_tip;
        if (enumOperationMode == enumOperationMode2) {
            aVar.I.f80557b.setImageResource(R.drawable.svg_cpe_router_mode);
            textView2 = aVar.I.f80558c;
            i11 = R.string.mesh_onboarding_mode_5g_subtitle;
        } else if (enumOperationMode == EnumOperationMode.MODE_LTE) {
            aVar.I.f80557b.setImageResource(R.drawable.svg_cpe_router_mode);
            textView2 = aVar.I.f80558c;
            i11 = R.string.mesh_onboarding_mode_lte_subtitle;
        } else {
            EnumOperationMode enumOperationMode3 = EnumOperationMode.MODE_DSL_MODEM;
            if (enumOperationMode == enumOperationMode3) {
                aVar.I.f80557b.setImageResource(R.drawable.svg_dsl_mode);
                aVar.I.f80558c.setText(R.string.mesh_onboarding_mode_dsl_subtitle);
                textView = aVar.I.f80559d;
                i12 = R.string.mesh_onboarding_mode_dsl_tip;
                textView.setText(i12);
                aVar.f13134a.setTag(enumOperationMode);
                aVar.f13134a.setOnClickListener(this.f76350c);
            }
            aVar.I.f80558c.setText(R.string.mesh_onboarding_mode_wireless_subtitle_new);
            aVar.I.f80559d.setText(R.string.mesh_onboarding_mode_wireless_tip);
            aVar.I.f80557b.setImageResource(this.f76349b.getRecommendOperationMode() == enumOperationMode3 ? R.drawable.svg_dsl_wifi_router_mode : R.drawable.svg_cpe_wifi_router_mode);
            aVar.f13134a.setTag(enumOperationMode);
            aVar.f13134a.setOnClickListener(this.f76350c);
        }
        textView2.setText(i11);
        textView = aVar.I.f80559d;
        textView.setText(i12);
        aVar.f13134a.setTag(enumOperationMode);
        aVar.f13134a.setOnClickListener(this.f76350c);
    }

    @NonNull
    /* renamed from: f */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_onboarding_mode, viewGroup, false));
    }

    public void g(View.OnClickListener onClickListener) {
        this.f76350c = onClickListener;
    }

    public int getItemCount() {
        List<EnumOperationMode> list = this.f76348a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
