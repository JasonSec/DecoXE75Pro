package com.tplink.tpm5.component.more.scaffold.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.util.spannable.d;
import gk.eg;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

public class ToolsAdapter extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    private List<Integer> f64723a = Collections.emptyList();

    /* renamed from: b  reason: collision with root package name */
    private View.OnClickListener f64724b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f64725c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f64726d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f64727e = -1;

    /* renamed from: f  reason: collision with root package name */
    private Context f64728f;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ToolsType {
        public static final int ALEXA_VOICE_SERVICE = 12;
        public static final int AVIRA_REPORTS = 5;
        public static final int BLOCK_LIST = 19;
        public static final int CONNECTIVITY_CHECK = 8;
        public static final int DATA_SETTING = 18;
        public static final int DISCOVER = 23;
        public static final int ECO_MODE = 21;
        public static final int ECO_MODE_ADVANCED = 20;
        public static final int GUEST_NETWORK = 17;
        public static final int MONTHLY_REPORT = 3;
        public static final int MONTHLY_REPORT_MGR = 4;
        public static final int NETWORK_SCAN = 2;
        public static final int PAIR = 15;
        public static final int QOS = 9;
        public static final int QOS_AVIRA = 10;
        public static final int QOS_DPI = 11;
        public static final int SMS = 13;
        public static final int SPEED_TEST = 7;
        public static final int TRAFFIC_USAGE = 1;
        public static final int VOICE_MAIL = 14;
        public static final int WHITE_LIST = 22;
        public static final int WIFI = 16;
        public static final int WIFI_ASSISTANCE = 6;
    }

    public static class a extends RecyclerView.a0 {
        eg I;

        public a(@NonNull View view) {
            super(view);
            this.I = eg.a(view);
        }
    }

    private CharSequence f() {
        if (!this.f64725c) {
            return this.f64728f.getString(R.string.m6_setting_sms_title);
        }
        d H = d.H();
        Context context = this.f64728f;
        return H.B(context, context.getString(R.string.m6_setting_sms_title), R.drawable.shape_circle_red_sms, false, false, (d.s) null);
    }

    private int g(int i10) {
        int i11 = i10 % 4;
        boolean l10 = AccessibilityManager.f58274a.l();
        return i11 == 0 ? l10 ? R.color.colorful_card_bg_first_high_contrast : R.color.colorful_card_bg_first : i11 == 1 ? l10 ? R.color.colorful_card_bg_second_high_contrast : R.color.colorful_card_bg_second : i11 == 2 ? l10 ? R.color.colorful_card_bg_third_high_contrast : R.color.colorful_card_bg_third : l10 ? R.color.colorful_card_bg_fourth_high_contrast : R.color.colorful_card_bg_fourth;
    }

    private int h(int i10) {
        switch (i10) {
            case 1:
                return R.drawable.svg_more_traffic_usage;
            case 2:
                return R.mipmap.ic_more_network_optimization;
            case 3:
            case 4:
            case 5:
                return R.mipmap.ic_more_reports;
            case 7:
            case 8:
                return R.mipmap.ic_more_test_internet_speed;
            case 9:
            case 10:
            case 11:
                return R.mipmap.ic_more_qos;
            case 12:
                return R.mipmap.ic_more_avs;
            case 13:
                return R.mipmap.ic_more_sms;
            case 14:
                return R.mipmap.ic_more_voice_mail;
            case 15:
                return R.mipmap.ic_more_pair;
            case 16:
                return R.mipmap.ic_more_wifi_settings;
            case 17:
                return R.mipmap.ic_more_guest_network;
            case 18:
                return R.mipmap.ic_more_data_setting;
            case 19:
                return R.mipmap.ic_more_block_list;
            case 20:
            case 21:
                return R.mipmap.ic_more_eco_mode;
            case 22:
                return R.mipmap.ic_more_wifi_access_control;
            case 23:
                return R.mipmap.ic_more_discover;
            default:
                return R.mipmap.ic_more_deco_lab;
        }
    }

    private CharSequence i(int i10) {
        Context context;
        int i11;
        switch (i10) {
            case 1:
                context = this.f64728f;
                i11 = R.string.mp_gc_traffic_usage;
                break;
            case 2:
                context = this.f64728f;
                i11 = R.string.network_diagnostics;
                break;
            case 3:
            case 4:
                context = this.f64728f;
                i11 = R.string.m6_setting_setting_monthly_report;
                break;
            case 5:
                context = this.f64728f;
                i11 = R.string.common_reports;
                break;
            case 6:
                context = this.f64728f;
                i11 = R.string.laboratory_title;
                break;
            case 7:
                context = this.f64728f;
                i11 = R.string.m6_speed_test_title_new;
                break;
            case 8:
                context = this.f64728f;
                i11 = R.string.connectivity_check_title;
                break;
            case 9:
            case 10:
            case 11:
                context = this.f64728f;
                i11 = R.string.qos_main_title;
                break;
            case 12:
                context = this.f64728f;
                i11 = R.string.avs_title;
                break;
            case 13:
                return f();
            case 14:
                context = this.f64728f;
                i11 = R.string.voip_voice_mail;
                break;
            case 15:
                context = this.f64728f;
                i11 = R.string.setting_pair;
                break;
            case 16:
                context = this.f64728f;
                i11 = R.string.wireless_settings;
                break;
            case 17:
                context = this.f64728f;
                i11 = R.string.wireless_guest_network;
                break;
            case 18:
                context = this.f64728f;
                i11 = R.string.advanced_data_setting_title;
                break;
            case 19:
                context = this.f64728f;
                i11 = R.string.block_list_title;
                break;
            case 20:
            case 21:
                context = this.f64728f;
                i11 = R.string.eco_mode_title;
                break;
            case 22:
                context = this.f64728f;
                i11 = R.string.wifi_access_control_title;
                break;
            case 23:
                context = this.f64728f;
                i11 = R.string.common_discover;
                break;
            default:
                context = this.f64728f;
                i11 = R.string.common_other;
                break;
        }
        return context.getString(i11);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String j(a aVar) {
        if (aVar.I.f81661f.getVisibility() != 0) {
            return aVar.I.f81659d.getText().toString();
        }
        return g.s(aVar.I.f81659d.getText().toString(), aVar.I.f81661f.getText().toString());
    }

    public int getItemCount() {
        List<Integer> list = this.f64723a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: k */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        int intValue = this.f64723a.get(i10).intValue();
        aVar.I.f81660e.setBackgroundResource(g(i10));
        aVar.I.f81658c.setImageResource(h(intValue));
        aVar.I.f81659d.setText(i(intValue));
        aVar.I.f81661f.setVisibility((!this.f64726d || intValue != 23) ? 8 : 0);
        TextView textView = aVar.I.f81661f;
        int i11 = this.f64727e;
        textView.setText(i11 > 1 ? this.f64728f.getString(R.string.common_updates_with_placeholders, new Object[]{Integer.valueOf(i11)}) : this.f64728f.getString(R.string.common_one_update));
        aVar.f13134a.setTag(Integer.valueOf(intValue));
        aVar.f13134a.setOnClickListener(this.f64724b);
        g.g(aVar.f13134a).g().r(new e(aVar));
    }

    @NonNull
    /* renamed from: l */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        this.f64728f = viewGroup.getContext();
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_more_tools, viewGroup, false));
    }

    public void m(boolean z10, int i10) {
        this.f64726d = z10;
        this.f64727e = i10;
        notifyDataSetChanged();
    }

    public void n(boolean z10) {
        this.f64725c = z10;
        notifyDataSetChanged();
    }

    public void o(View.OnClickListener onClickListener) {
        this.f64724b = onClickListener;
    }

    public void p(List<Integer> list) {
        this.f64723a = list;
        notifyDataSetChanged();
    }
}
