package com.tplink.tpm5.component.more.mounting.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gk.ck;

public class d extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final OnboardingDeviceModel f63974a;

    /* renamed from: b  reason: collision with root package name */
    private CharSequence[][] f63975b = new CharSequence[0][];

    /* renamed from: c  reason: collision with root package name */
    private int[] f63976c = new int[0];

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f63977a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag[] r0 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f63977a = r0
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_POE_WALL_CEILING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f63977a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_POE_JUNCTION_BOX     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f63977a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_OUTDOOR_POLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f63977a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag.TAG_OUTDOOR_WALL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.mounting.adapter.d.a.<clinit>():void");
        }
    }

    public static class b extends RecyclerView.a0 {
        ck I;

        public b(@NonNull View view) {
            super(view);
            this.I = ck.a(view);
        }
    }

    public d(OnboardingDeviceModel onboardingDeviceModel) {
        this.f63974a = onboardingDeviceModel;
    }

    @NonNull
    private CharSequence f(@NonNull String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), 0, str.length() + 0, 33);
        return spannableString;
    }

    private CharSequence g(String str, Context context) {
        return com.tplink.tpm5.util.spannable.d.H().F(context, str, R.drawable.shape_circle_text_color_primary, true);
    }

    public int getItemCount() {
        return this.f63976c.length;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        Context context = bVar.I.getRoot().getContext();
        bVar.I.f81075d.setText(String.valueOf(i10 + 1));
        bVar.I.f81082k.setImageResource(this.f63976c[i10]);
        CharSequence[] charSequenceArr = this.f63975b[i10];
        bVar.I.f81076e.setText(charSequenceArr[0]);
        if (!TextUtils.isEmpty(charSequenceArr[1])) {
            bVar.I.f81077f.setText(charSequenceArr[1]);
            bVar.I.f81077f.setVisibility(0);
        } else {
            bVar.I.f81077f.setVisibility(8);
        }
        if (!TextUtils.isEmpty(charSequenceArr[2])) {
            bVar.I.f81078g.setText(charSequenceArr[2]);
            bVar.I.f81078g.setVisibility(0);
        } else {
            bVar.I.f81078g.setVisibility(8);
        }
        if (!TextUtils.isEmpty(charSequenceArr[3])) {
            bVar.I.f81079h.setText(charSequenceArr[3]);
            bVar.I.f81079h.setVisibility(0);
        } else {
            bVar.I.f81079h.setVisibility(8);
        }
        if (!TextUtils.isEmpty(charSequenceArr[4])) {
            bVar.I.f81080i.setText(charSequenceArr[4]);
            bVar.I.f81080i.setVisibility(0);
        } else {
            bVar.I.f81080i.setVisibility(8);
        }
        if (!TextUtils.isEmpty(charSequenceArr[5])) {
            bVar.I.f81081j.setText(charSequenceArr[5]);
            bVar.I.f81081j.setVisibility(0);
        } else {
            bVar.I.f81081j.setVisibility(8);
        }
        g.g(bVar.I.f81075d).t().r(new c(context, i10));
    }

    @NonNull
    /* renamed from: j */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(ck.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false).getRoot());
    }

    public void k(@NonNull EnumMountingDetailTag enumMountingDetailTag, Context context) {
        Context context2 = context;
        int i10 = a.f63977a[enumMountingDetailTag.ordinal()];
        if (i10 == 1) {
            this.f63975b = new CharSequence[][]{new CharSequence[]{context2.getString(R.string.poe_mounting_on_the_wall_ceiling_tip1), context2.getString(R.string.poe_mounting_on_the_wall_ceiling_tip2), "", "", "", ""}, new CharSequence[]{context2.getString(R.string.poe_mounting_on_the_wall_ceiling_tip3), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.poe_mounting_on_the_wall_ceiling_tip4), context2.getString(R.string.poe_mounting_on_the_wall_ceiling_tip5), "", "", "", ""}, new CharSequence[]{context2.getString(R.string.poe_mounting_on_the_wall_ceiling_tip6), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.poe_mounting_on_the_wall_ceiling_tip7), "", "", "", "", ""}};
            this.f63976c = new int[]{R.mipmap.ill_poe_mounting_wall_ceiling_spot_1, R.mipmap.ill_poe_mounting_wall_ceiling_spot_2, R.mipmap.ill_poe_mounting_wall_ceiling_spot_3, R.mipmap.ill_poe_mounting_wall_ceiling_spot_4, R.mipmap.ill_poe_mounting_wall_ceiling_spot_5};
        } else if (i10 == 2) {
            this.f63975b = new CharSequence[][]{new CharSequence[]{context2.getString(R.string.poe_mounting_on_the_junction_box_tip1), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.poe_mounting_on_the_junction_box_tip3), context2.getString(R.string.fast_roaming_hint_note), g(context2.getString(R.string.poe_mounting_on_the_junction_box_tip4), context2), g(context2.getString(R.string.poe_mounting_on_the_junction_box_tip5), context2), "", ""}, new CharSequence[]{context2.getString(R.string.poe_mounting_on_the_wall_ceiling_tip6), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.poe_mounting_on_the_junction_box_tip7), "", "", "", "", ""}};
            this.f63976c = new int[]{R.mipmap.ill_poe_mounting_junction_box_spot_1, R.mipmap.ill_poe_mounting_junction_box_spot_2, R.mipmap.ill_poe_mounting_junction_box_spot_3, R.mipmap.ill_poe_mounting_junction_box_spot_4};
        } else if (i10 == 3) {
            int[] outdoorMountPoleGuideTips = this.f63974a.getOutdoorMountPoleGuideTips();
            this.f63975b = new CharSequence[][]{new CharSequence[]{context2.getString(R.string.outdoor_mounting_waterproof_tip1), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.outdoor_mounting_waterproof_tip2), f(context2.getString(R.string.outdoor_mounting_waterproof_tip2_poe)), context2.getString(R.string.outdoor_mounting_waterproof_tip2_poe_ethernet), f(context2.getString(R.string.outdoor_mounting_waterproof_tip2_ac)), context2.getString(R.string.outdoor_mounting_waterproof_tip2_ac_wireless), context2.getString(R.string.outdoor_mounting_waterproof_tip2_ac_wired)}, new CharSequence[]{context2.getString(R.string.outdoor_mounting_waterproof_tip3), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.outdoor_mounting_waterproof_tip4), "", "", "", "", ""}, new CharSequence[]{context2.getString(outdoorMountPoleGuideTips[0]), "", "", "", "", ""}, new CharSequence[]{context2.getString(outdoorMountPoleGuideTips[1]), "", "", "", "", ""}};
            this.f63976c = this.f63974a.getOutdoorMountPoleGuide();
        } else if (i10 == 4) {
            this.f63975b = new CharSequence[][]{new CharSequence[]{context2.getString(R.string.outdoor_mounting_waterproof_tip1), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.outdoor_mounting_waterproof_tip2), f(context2.getString(R.string.outdoor_mounting_waterproof_tip2_poe)), context2.getString(R.string.outdoor_mounting_waterproof_tip2_poe_ethernet), f(context2.getString(R.string.outdoor_mounting_waterproof_tip2_ac)), context2.getString(R.string.outdoor_mounting_waterproof_tip2_ac_wireless), context2.getString(R.string.outdoor_mounting_waterproof_tip2_ac_wired)}, new CharSequence[]{context2.getString(R.string.outdoor_mounting_waterproof_tip3), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.outdoor_mounting_waterproof_tip4), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.outdoor_mounting_wall_tip1_1), context2.getString(R.string.outdoor_mounting_wall_tip1_2), "", "", "", ""}, new CharSequence[]{context2.getString(R.string.outdoor_mounting_wall_tip2), "", "", "", "", ""}, new CharSequence[]{context2.getString(R.string.outdoor_mounting_wall_tip3), "", "", "", "", ""}};
            this.f63976c = this.f63974a.getOutdoorMountWallGuide();
        }
        notifyDataSetChanged();
    }
}
