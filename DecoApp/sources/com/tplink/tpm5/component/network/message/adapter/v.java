package com.tplink.tpm5.component.network.message.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.message.bean.CenterMessage;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import gk.mg;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.d1;
import sb.d;

public class v extends RecyclerView.Adapter<c> {

    /* renamed from: a  reason: collision with root package name */
    private final HashSet<String> f74112a = new HashSet<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashSet<String> f74113b = new HashSet<>();

    /* renamed from: c  reason: collision with root package name */
    private List<MessageListItem> f74114c;

    /* renamed from: d  reason: collision with root package name */
    private b f74115d;

    /* renamed from: e  reason: collision with root package name */
    private Context f74116e;

    /* renamed from: f  reason: collision with root package name */
    private sb.c f74117f;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74118a;

        /* JADX WARNING: Can't wrap try/catch for region: R(58:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|(3:57|58|60)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(60:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|60) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x0108 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0120 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x0138 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0144 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x0150 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType[] r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74118a = r0
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_CLIENT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CLIENT_ACCESS_EVENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IOT_CLIENT_ALERT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.COORDINATOR_RESET     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.TRIGGER_NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTOMATION_INFANT_LOOP     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTO_UPDATE     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOADED     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOAD_FAILED     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.PARENTAL_CTRL_INSIGHTS     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.EXTRA_TIME_EVENT     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.WEBSITE_ACCESS_EVENT     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.REQUEST_SCREEN_TIME     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SKIP_TIME_CONTROL     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.UNLOCK_TERMINAL     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RELIEVE_APP_LIMIT     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_CERTIFICATE_EXPIRED     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_ONLINE_STATUS     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_ALERT     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_EVENTS     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_DATABASE_UPDATE     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SUBSCRIPTION_EXPIRED     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.LOW_CONNECTION     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V2     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r0 = f74118a     // Catch:{ NoSuchFieldError -> 0x015c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_WEEKLY     // Catch:{ NoSuchFieldError -> 0x015c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.adapter.v.a.<clinit>():void");
        }
    }

    public interface b {
        void a(View view);

        void b(View view);

        void c(View view);

        void d(View view);
    }

    static class c extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public mg I;

        public c(mg mgVar) {
            super(mgVar.getRoot());
            this.I = mgVar;
        }
    }

    public v(Context context, ArrayList<MessageListItem> arrayList) {
        this.f74114c = arrayList;
        this.f74116e = context;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 A(c cVar) {
        if (!cVar.I.f83715f.isEnabled()) {
            return null;
        }
        cVar.I.f83715f.getTag().performClick();
        return null;
    }

    private void H(c cVar) {
        cVar.I.f83715f.K(false);
        cVar.I.getRoot().setBackgroundResource(R.drawable.mp_shape_card_background_both_corner);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cVar.I.getRoot().getLayoutParams();
        marginLayoutParams.setMargins(0, 0, 0, this.f74116e.getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16));
        cVar.I.getRoot().setLayoutParams(marginLayoutParams);
    }

    private int o(EnumTMPMessageType enumTMPMessageType) {
        switch (a.f74118a[enumTMPMessageType.ordinal()]) {
            case 1:
            case 2:
                return R.drawable.svg_notification_new_device;
            case 3:
            case 4:
            case 5:
            case 6:
                return R.drawable.svg_notification_smart_home;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return R.drawable.svg_notification_update;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                return R.drawable.svg_notification_parental_controls;
            case 21:
            case 22:
            case 23:
                return R.drawable.svg_notification_network_security;
            case 24:
                return R.drawable.svg_notification_home_shield;
            case 25:
                return R.drawable.svg_notification_low_connection;
            case 26:
                return R.drawable.svg_notification_renewal_failed;
            default:
                return R.drawable.svg_notification_usage_report;
        }
    }

    private int p(EnumTMPMessageType enumTMPMessageType) {
        switch (a.f74118a[enumTMPMessageType.ordinal()]) {
            case 1:
            case 2:
                return R.string.m6_advanced_notify_new_device_title;
            case 3:
            case 4:
            case 5:
            case 6:
                return R.string.homecare_network_scanner_type_smart_home;
            case 7:
                return R.string.common_app_update;
            case 8:
            case 9:
            case 10:
            case 11:
                return R.string.advanced_notify_new_firmware;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                return R.string.m6_setting_setting_parent_control;
            case 21:
            case 22:
            case 23:
                return R.string.home_care_scan_network_security;
            case 24:
                return R.string.message_center_subscription_expired_title;
            case 25:
                return R.string.internet_unstable_connection;
            case 26:
                return R.string.message_center_renewal_failed_title;
            default:
                return R.string.common_usage_report;
        }
    }

    private boolean q(EnumTMPMessageType enumTMPMessageType) {
        return enumTMPMessageType == EnumTMPMessageType.REQUEST_SCREEN_TIME || enumTMPMessageType == EnumTMPMessageType.SKIP_TIME_CONTROL || enumTMPMessageType == EnumTMPMessageType.UNLOCK_TERMINAL || enumTMPMessageType == EnumTMPMessageType.RELIEVE_APP_LIMIT;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(c cVar, View view) {
        b bVar;
        if (this.f74117f == null) {
            this.f74117f = new sb.c();
        }
        if (!this.f74117f.b(d.b("com/tplink/tpm5/component/network/message/adapter/MessageOperationAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (bVar = this.f74115d) != null) {
            bVar.c(cVar.I.f83714e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(MessageListItem messageListItem, c cVar, View view) {
        if (this.f74117f == null) {
            this.f74117f = new sb.c();
        }
        if (!this.f74117f.b(d.b("com/tplink/tpm5/component/network/message/adapter/MessageOperationAdapter", "lambda$onBindViewHolder$1", new Object[]{view}))) {
            if (!q(messageListItem.centerMessage.getMessageType())) {
                cVar.I.f83711b.O();
            }
            b bVar = this.f74115d;
            if (bVar != null) {
                bVar.a(cVar.I.f83714e);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(MessageListItem messageListItem, c cVar, View view) {
        if (this.f74117f == null) {
            this.f74117f = new sb.c();
        }
        if (!this.f74117f.b(d.b("com/tplink/tpm5/component/network/message/adapter/MessageOperationAdapter", "lambda$onBindViewHolder$2", new Object[]{view}))) {
            if (!q(messageListItem.centerMessage.getMessageType())) {
                cVar.I.f83713d.O();
            }
            b bVar = this.f74115d;
            if (bVar != null) {
                bVar.b(cVar.I.f83714e);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(c cVar, View view) {
        View tag;
        if (this.f74117f == null) {
            this.f74117f = new sb.c();
        }
        if (!this.f74117f.b(d.b("com/tplink/tpm5/component/network/message/adapter/MessageOperationAdapter", "lambda$onBindViewHolder$3", new Object[]{view}))) {
            if (g.q(this.f74116e)) {
                if (cVar.I.f83712c.getVisibility() != 0) {
                    if (cVar.I.f83716g.getVisibility() == 0) {
                        if (cVar.I.f83716g.isEnabled()) {
                            tag = cVar.I.f83716g;
                        } else if (cVar.I.f83715f.getTag().getCompoundDrawablesRelative().length != 4 || cVar.I.f83715f.getTag().getCompoundDrawablesRelative()[2] == null) {
                            return;
                        }
                    } else if (cVar.I.f83715f.getTag().getCompoundDrawablesRelative().length != 4 || cVar.I.f83715f.getTag().getCompoundDrawablesRelative()[2] == null) {
                        return;
                    }
                    tag = cVar.I.f83715f.getTag();
                } else if (cVar.I.f83711b.isEnabled()) {
                    tag = cVar.I.f83711b;
                } else if (cVar.I.f83713d.isEnabled()) {
                    tag = cVar.I.f83713d;
                } else {
                    if (cVar.I.f83715f.getTag().getCompoundDrawablesRelative().length != 4 || cVar.I.f83715f.getTag().getCompoundDrawablesRelative()[2] == null) {
                        return;
                    }
                    tag = cVar.I.f83715f.getTag();
                }
                tag.performClick();
                return;
            }
            b bVar = this.f74115d;
            if (bVar != null) {
                bVar.c(cVar.I.f83714e);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(c cVar, View view) {
        b bVar;
        if (this.f74117f == null) {
            this.f74117f = new sb.c();
        }
        if (!this.f74117f.b(d.b("com/tplink/tpm5/component/network/message/adapter/MessageOperationAdapter", "lambda$onBindViewHolder$4", new Object[]{view})) && (bVar = this.f74115d) != null) {
            bVar.c(cVar.I.f83715f);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(c cVar, View view) {
        b bVar;
        if (this.f74117f == null) {
            this.f74117f = new sb.c();
        }
        if (!this.f74117f.b(d.b("com/tplink/tpm5/component/network/message/adapter/MessageOperationAdapter", "lambda$onBindViewHolder$5", new Object[]{view})) && (bVar = this.f74115d) != null) {
            bVar.d(cVar.I.f83715f);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String y(c cVar) {
        if (cVar.I.f83712c.getVisibility() == 0) {
            if (cVar.I.f83711b.isEnabled()) {
                return this.f74116e.getString(R.string.message_operation_default_hint, new Object[]{cVar.I.f83711b.getButtonText()});
            } else if (cVar.I.f83713d.isEnabled()) {
                return this.f74116e.getString(R.string.message_operation_default_hint, new Object[]{cVar.I.f83713d.getButtonText()});
            } else if (cVar.I.f83715f.getTag().getCompoundDrawablesRelative().length != 4 || cVar.I.f83715f.getTag().getCompoundDrawablesRelative()[2] == null) {
                return "";
            } else {
                Context context = this.f74116e;
                return context.getString(R.string.message_operation_default_hint, new Object[]{context.getString(R.string.common_delete)});
            }
        } else if (cVar.I.f83716g.getVisibility() == 0) {
            if (cVar.I.f83716g.isEnabled()) {
                return this.f74116e.getString(R.string.message_operation_default_hint, new Object[]{cVar.I.f83716g.getText()});
            } else if (cVar.I.f83715f.getTag().getCompoundDrawablesRelative().length != 4 || cVar.I.f83715f.getTag().getCompoundDrawablesRelative()[2] == null) {
                return "";
            } else {
                Context context2 = this.f74116e;
                return context2.getString(R.string.message_operation_default_hint, new Object[]{context2.getString(R.string.common_delete)});
            }
        } else if (cVar.I.f83715f.getTag().getCompoundDrawablesRelative().length != 4 || cVar.I.f83715f.getTag().getCompoundDrawablesRelative()[2] == null) {
            return "";
        } else {
            Context context3 = this.f74116e;
            return context3.getString(R.string.message_operation_default_hint, new Object[]{context3.getString(R.string.common_delete)});
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 z(c cVar) {
        if (!cVar.I.f83713d.isEnabled()) {
            return null;
        }
        cVar.I.f83713d.performClick();
        return null;
    }

    /* renamed from: B */
    public void onBindViewHolder(@NonNull c cVar, int i10) {
        int i11;
        TPTwoLineItemView tPTwoLineItemView;
        Button button;
        int i12;
        MessageListItem messageListItem = this.f74114c.get(i10);
        if (messageListItem != null && messageListItem.centerMessage != null) {
            cVar.I.f83714e.setTag(messageListItem);
            cVar.I.f83715f.setTag(messageListItem);
            if (TextUtils.isEmpty(messageListItem.centerMessage.getClientType())) {
                tPTwoLineItemView = cVar.I.f83715f;
                i11 = o(messageListItem.centerMessage.getMessageType());
            } else {
                tPTwoLineItemView = cVar.I.f83715f;
                i11 = com.tplink.tpm5.util.extensions.b.q(messageListItem.centerMessage.getClientType());
            }
            tPTwoLineItemView.setStartIcon(i11);
            cVar.I.f83715f.setTitleText(p(messageListItem.centerMessage.getMessageType()));
            CenterMessage centerMessage = messageListItem.centerMessage;
            cVar.I.f83715f.setContentText(centerMessage.getEntryContent());
            cVar.I.f83715f.getContent().setMaxLines(Integer.MAX_VALUE);
            cVar.I.f83715f.getContent().setEllipsize(TextUtils.TruncateAt.END);
            cVar.I.f83715f.getTag().setText(jk.a.k(this.f74116e, Long.valueOf(Long.parseLong(centerMessage.getRecvTime()))));
            cVar.I.f83715f.getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_nav_cross_small, 0);
            if (!centerMessage.isApproveLoading() || messageListItem.centerMessage.getMessageType() != EnumTMPMessageType.CLIENT_ACCESS_EVENT) {
                cVar.I.f83711b.O();
            } else {
                cVar.I.f83711b.setInProgress(true);
            }
            if (!centerMessage.isRejectLoading() || messageListItem.centerMessage.getMessageType() != EnumTMPMessageType.CLIENT_ACCESS_EVENT) {
                cVar.I.f83713d.O();
            } else {
                cVar.I.f83713d.setInProgress(true);
            }
            if (messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.EXTRA_TIME_EVENT || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.WEBSITE_ACCESS_EVENT || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.CLIENT_ACCESS_EVENT || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.REQUEST_SCREEN_TIME || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.SKIP_TIME_CONTROL || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.UNLOCK_TERMINAL || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.RELIEVE_APP_LIMIT) {
                cVar.I.f83712c.setVisibility(0);
                cVar.I.f83716g.setVisibility(8);
            } else {
                cVar.I.f83712c.setVisibility(8);
                cVar.I.f83716g.setVisibility(0);
            }
            if (messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.REQUEST_SCREEN_TIME || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.SKIP_TIME_CONTROL || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.UNLOCK_TERMINAL || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.RELIEVE_APP_LIMIT) {
                String messageId = messageListItem.centerMessage.getMessageId();
                cVar.I.f83711b.setInProgress(this.f74112a.contains(messageId));
                cVar.I.f83713d.setInProgress(this.f74113b.contains(messageId));
                cVar.I.f83711b.setEnabled(true);
                cVar.I.f83713d.setEnabled(true);
                if (this.f74113b.contains(messageId)) {
                    cVar.I.f83711b.setEnabled(false);
                }
                if (this.f74112a.contains(messageId)) {
                    cVar.I.f83713d.setEnabled(false);
                }
                cVar.I.f83715f.getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                cVar.I.f83715f.setEnabled(false);
            } else {
                cVar.I.f83715f.setEnabled(true);
                cVar.I.f83711b.setInProgress(false);
                cVar.I.f83713d.setInProgress(false);
                cVar.I.f83711b.setEnabled(true);
                cVar.I.f83713d.setEnabled(true);
            }
            if (messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.NEW_FIRMWARE) {
                button = cVar.I.f83716g;
                i12 = R.string.common_upgrade_now;
            } else if (messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.NEW_APP || messageListItem.centerMessage.getMessageType() == EnumTMPMessageType.RENEWAL_FAIL) {
                button = cVar.I.f83716g;
                i12 = R.string.common_update_now;
            } else {
                button = cVar.I.f83716g;
                i12 = R.string.common_view_report;
            }
            button.setText(i12);
            cVar.I.f83716g.setOnClickListener(new l(this, cVar));
            cVar.I.f83711b.setOnClickListener(new m(this, messageListItem, cVar));
            cVar.I.f83713d.setOnClickListener(new n(this, messageListItem, cVar));
            cVar.I.f83714e.setOnClickListener(new o(this, cVar));
            cVar.I.f83715f.setOnClickListener(new p(this, cVar));
            cVar.I.f83715f.getTag().setOnClickListener(new q(this, cVar));
            cVar.I.f83716g.setImportantForAccessibility(2);
            cVar.I.f83711b.setImportantForAccessibility(2);
            cVar.I.f83713d.setImportantForAccessibility(2);
            cVar.I.f83715f.getTag().setImportantForAccessibility(2);
            cVar.I.f83715f.setImportantForAccessibility(2);
            H(cVar);
            com.tplink.design.util.accessibility.d h10 = g.g(cVar.I.f83714e).g().r(new r(cVar)).h(new s(this, cVar));
            if (cVar.I.f83712c.getVisibility() == 0) {
                h10.q(R.string.common_reject, this.f74116e.getString(R.string.common_reject), new t(cVar));
            }
            h10.q(R.string.mp_hs_parent_control_common_dismiss_label, this.f74116e.getString(R.string.mp_hs_parent_control_common_dismiss_label), new u(cVar));
        }
    }

    @NonNull
    /* renamed from: C */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        c cVar = new c(mg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
        cVar.I.f83715f.getContent().setTextSize(17.0f);
        cVar.I.f83715f.getTitle().setTextSize(14.0f);
        return cVar;
    }

    public void D(HashSet<String> hashSet) {
        this.f74112a.clear();
        this.f74112a.addAll(hashSet);
        notifyDataSetChanged();
    }

    public void E(b bVar) {
        this.f74115d = bVar;
    }

    public void F(HashSet<String> hashSet) {
        this.f74113b.clear();
        this.f74113b.addAll(hashSet);
        notifyDataSetChanged();
    }

    public void G(List<MessageListItem> list) {
        this.f74114c = list;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        List<MessageListItem> list = this.f74114c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }
}
