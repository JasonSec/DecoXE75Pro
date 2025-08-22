package com.tplink.tpm5.component.network.message.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.message.bean.CenterMessage;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import gk.mg;
import gk.zh;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import kotlin.d1;

public class k extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private final HashSet<String> f74081a = new HashSet<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashSet<String> f74082b = new HashSet<>();

    /* renamed from: c  reason: collision with root package name */
    private Context f74083c;

    /* renamed from: d  reason: collision with root package name */
    private ArrayList<MessageListItem> f74084d;

    /* renamed from: e  reason: collision with root package name */
    private d f74085e;

    /* renamed from: f  reason: collision with root package name */
    private View.OnLongClickListener f74086f;

    /* renamed from: g  reason: collision with root package name */
    private b f74087g;

    /* renamed from: h  reason: collision with root package name */
    private SimpleDateFormat f74088h;

    /* renamed from: i  reason: collision with root package name */
    private sb.c f74089i;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74090a;

        /* JADX WARNING: Can't wrap try/catch for region: R(74:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|(3:73|74|76)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(76:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|76) */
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x015c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x0168 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x0174 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0180 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x018c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0198 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x01a4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x01b0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType[] r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74090a = r0
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SOME_ERROR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.INTERNET_DOWN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.TRIGGER_NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.COORDINATOR_RESET     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTO_PAIR     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.USAGE_ALERT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.BACKUP_ALERT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SUBSCRIPTION_EXPIRED     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CLIENT_ACCESS_EVENT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.UNLOCK_TERMINAL     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.REQUEST_SCREEN_TIME     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SKIP_TIME_CONTROL     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RELIEVE_APP_LIMIT     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.LOW_CONNECTION     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_CERTIFICATE_EXPIRED     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_ONLINE_STATUS     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IOT_CLIENT_ALERT     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTOMATION_INFANT_LOOP     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTO_UPDATE     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOADED     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOAD_FAILED     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.PARENTAL_CTRL_INSIGHTS     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.EXTRA_TIME_EVENT     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.WEBSITE_ACCESS_EVENT     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_ALERT     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x015c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_EVENTS     // Catch:{ NoSuchFieldError -> 0x015c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_DATABASE_UPDATE     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V2     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x018c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_WEEKLY     // Catch:{ NoSuchFieldError -> 0x018c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x0198 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.ABNORMAL_LOGIN     // Catch:{ NoSuchFieldError -> 0x0198 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0198 }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0198 }
            L_0x0198:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x01a4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CAMERA_SECURITY     // Catch:{ NoSuchFieldError -> 0x01a4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a4 }
                r2 = 35
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01a4 }
            L_0x01a4:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x01b0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IAC     // Catch:{ NoSuchFieldError -> 0x01b0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b0 }
                r2 = 36
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01b0 }
            L_0x01b0:
                int[] r0 = f74090a     // Catch:{ NoSuchFieldError -> 0x01bc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_CLIENT     // Catch:{ NoSuchFieldError -> 0x01bc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01bc }
                r2 = 37
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x01bc }
            L_0x01bc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.adapter.k.a.<clinit>():void");
        }
    }

    public interface b {
        void a(View view);
    }

    private interface c {

        /* renamed from: a  reason: collision with root package name */
        public static final int f74091a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f74092b = 1;
    }

    public interface d {
        void a(View view);

        void b(View view);

        void c(View view);

        void onClick(View view);
    }

    static class e extends RecyclerView.a0 {
        mg I;

        public e(mg mgVar) {
            super(mgVar.getRoot());
            this.I = mgVar;
        }
    }

    static class f extends RecyclerView.a0 {
        zh I;

        public f(zh zhVar) {
            super(zhVar.getRoot());
            this.I = zhVar;
        }
    }

    public k(Context context, ArrayList<MessageListItem> arrayList) {
        this.f74084d = arrayList;
        this.f74083c = context;
        this.f74088h = new SimpleDateFormat(DateFormat.is24HourFormat(context) ? "HH:mm" : "hh:mm a", Locale.getDefault());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 A(e eVar) {
        if (!eVar.I.f83713d.isEnabled()) {
            return null;
        }
        eVar.I.f83713d.performClick();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 B(e eVar) {
        b bVar = this.f74087g;
        if (bVar == null) {
            return null;
        }
        bVar.a(eVar.I.f83714e);
        return null;
    }

    private void E(e eVar, boolean z10, boolean z11) {
        int i10;
        TPConstraintCardView tPConstraintCardView;
        if (!z10 || !z11) {
            tPConstraintCardView = eVar.I.getRoot();
            i10 = z10 ? R.drawable.mp_shape_card_background_top_corner : z11 ? R.drawable.mp_shape_card_background_bottom_corner : R.drawable.mp_shape_card_background_no_corner;
        } else {
            tPConstraintCardView = eVar.I.getRoot();
            i10 = R.drawable.mp_shape_card_background_both_corner;
        }
        tPConstraintCardView.setBackgroundResource(i10);
    }

    private void F(e eVar, CenterMessage centerMessage) {
        Button button;
        int i10;
        if (centerMessage.getMessageType() == EnumTMPMessageType.CLIENT_ACCESS_EVENT) {
            if (centerMessage.isProcessed()) {
                eVar.I.f83712c.setVisibility(8);
                eVar.I.f83716g.setVisibility(0);
                if (centerMessage.isApproved()) {
                    button = eVar.I.f83716g;
                    i10 = R.string.common_approved;
                } else {
                    button = eVar.I.f83716g;
                    i10 = R.string.common_rejected;
                }
            } else if (jk.a.J(jk.a.L(), -30).getTimeInMillis() < Long.parseLong(centerMessage.getRecvTime())) {
                eVar.I.f83712c.setVisibility(0);
                eVar.I.f83716g.setVisibility(8);
                eVar.I.f83716g.setEnabled(true);
                return;
            } else {
                eVar.I.f83712c.setVisibility(8);
                eVar.I.f83716g.setVisibility(0);
                button = eVar.I.f83716g;
                i10 = R.string.home_care_expired;
            }
            button.setText(i10);
            eVar.I.f83716g.setEnabled(false);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0074, code lost:
        r9.I.f83712c.setVisibility(8);
        r9.I.f83716g.setVisibility(0);
        r9.I.f83716g.setText(com.tplink.tpm5.R.string.request_time_out);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00d5, code lost:
        if (jk.a.J(jk.a.L(), -1).getTimeInMillis() < java.lang.Long.parseLong(r10.getRecvTime())) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x005b, code lost:
        if (jk.a.J(jk.a.L(), -1).getTimeInMillis() < java.lang.Long.parseLong(r10.getRecvTime())) goto L_0x005d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void I(com.tplink.tpm5.component.network.message.adapter.k.e r9, com.tplink.tpm5.component.network.message.bean.CenterMessage r10) {
        /*
            r8 = this;
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r10.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.EXTRA_TIME_EVENT
            r2 = 2131959275(0x7f131deb, float:1.9555186E38)
            r3 = 2131953235(0x7f130653, float:1.9542935E38)
            r4 = -1
            r5 = 1
            r6 = 8
            r7 = 0
            if (r0 != r1) goto L_0x0092
            boolean r0 = r10.isProcessed()
            if (r0 == 0) goto L_0x0045
            gk.mg r0 = r9.I
            androidx.constraintlayout.widget.Group r0 = r0.f83712c
            r0.setVisibility(r6)
            gk.mg r0 = r9.I
            android.widget.Button r0 = r0.f83716g
            r0.setVisibility(r7)
            boolean r0 = r10.isApproved()
            if (r0 == 0) goto L_0x003d
            gk.mg r0 = r9.I
            android.widget.Button r0 = r0.f83716g
            int r10 = r10.getExtraTime()
            java.lang.String r10 = r8.p(r10)
            r0.setText(r10)
            goto L_0x0089
        L_0x003d:
            gk.mg r10 = r9.I
            android.widget.Button r10 = r10.f83716g
            r10.setText(r3)
            goto L_0x0089
        L_0x0045:
            java.util.Calendar r0 = jk.a.L()
            java.util.Calendar r0 = jk.a.J(r0, r4)
            long r0 = r0.getTimeInMillis()
            java.lang.String r10 = r10.getRecvTime()
            long r3 = java.lang.Long.parseLong(r10)
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 >= 0) goto L_0x0074
        L_0x005d:
            gk.mg r10 = r9.I
            androidx.constraintlayout.widget.Group r10 = r10.f83712c
            r10.setVisibility(r7)
            gk.mg r10 = r9.I
            android.widget.Button r10 = r10.f83716g
            r10.setVisibility(r6)
            gk.mg r9 = r9.I
            android.widget.Button r9 = r9.f83716g
            r9.setEnabled(r5)
            goto L_0x01c7
        L_0x0074:
            gk.mg r10 = r9.I
            androidx.constraintlayout.widget.Group r10 = r10.f83712c
            r10.setVisibility(r6)
            gk.mg r10 = r9.I
            android.widget.Button r10 = r10.f83716g
            r10.setVisibility(r7)
            gk.mg r10 = r9.I
            android.widget.Button r10 = r10.f83716g
            r10.setText(r2)
        L_0x0089:
            gk.mg r9 = r9.I
            android.widget.Button r9 = r9.f83716g
            r9.setEnabled(r7)
            goto L_0x01c7
        L_0x0092:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r10.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.WEBSITE_ACCESS_EVENT
            if (r0 != r1) goto L_0x00d8
            boolean r0 = r10.isProcessed()
            if (r0 == 0) goto L_0x00bf
            gk.mg r0 = r9.I
            androidx.constraintlayout.widget.Group r0 = r0.f83712c
            r0.setVisibility(r6)
            gk.mg r0 = r9.I
            android.widget.Button r0 = r0.f83716g
            r0.setVisibility(r7)
            boolean r10 = r10.isApproved()
            if (r10 == 0) goto L_0x003d
            gk.mg r10 = r9.I
            android.widget.Button r10 = r10.f83716g
            r0 = 2131953028(0x7f130584, float:1.9542515E38)
            r10.setText(r0)
            goto L_0x0089
        L_0x00bf:
            java.util.Calendar r0 = jk.a.L()
            java.util.Calendar r0 = jk.a.J(r0, r4)
            long r0 = r0.getTimeInMillis()
            java.lang.String r10 = r10.getRecvTime()
            long r3 = java.lang.Long.parseLong(r10)
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 >= 0) goto L_0x0074
            goto L_0x005d
        L_0x00d8:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r10.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.REQUEST_SCREEN_TIME
            if (r0 == r1) goto L_0x0117
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r10.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SKIP_TIME_CONTROL
            if (r0 == r1) goto L_0x0117
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r10.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.UNLOCK_TERMINAL
            if (r0 == r1) goto L_0x0117
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r10.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RELIEVE_APP_LIMIT
            if (r0 != r1) goto L_0x00f9
            goto L_0x0117
        L_0x00f9:
            gk.mg r10 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r10 = r10.f83711b
            r10.setInProgress(r7)
            gk.mg r10 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r10 = r10.f83713d
            r10.setInProgress(r7)
            gk.mg r10 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r10 = r10.f83711b
            r10.setEnabled(r5)
            gk.mg r9 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r9 = r9.f83713d
            r9.setEnabled(r5)
            goto L_0x01c7
        L_0x0117:
            java.lang.String r0 = r10.getMessageId()
            gk.mg r1 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f83711b
            java.util.HashSet<java.lang.String> r2 = r8.f74081a
            boolean r2 = r2.contains(r0)
            r1.setInProgress(r2)
            gk.mg r1 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f83713d
            java.util.HashSet<java.lang.String> r2 = r8.f74082b
            boolean r2 = r2.contains(r0)
            r1.setInProgress(r2)
            gk.mg r1 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f83711b
            r1.setEnabled(r5)
            gk.mg r1 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f83713d
            r1.setEnabled(r5)
            java.util.HashSet<java.lang.String> r1 = r8.f74082b
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L_0x0152
            gk.mg r1 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r1 = r1.f83711b
            r1.setEnabled(r7)
        L_0x0152:
            java.util.HashSet<java.lang.String> r1 = r8.f74081a
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L_0x0161
            gk.mg r0 = r9.I
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f83713d
            r0.setEnabled(r7)
        L_0x0161:
            boolean r0 = r10.isProcessed()
            if (r0 == 0) goto L_0x018e
            gk.mg r0 = r9.I
            androidx.constraintlayout.widget.Group r0 = r0.f83712c
            r0.setVisibility(r6)
            gk.mg r0 = r9.I
            android.widget.Button r0 = r0.f83716g
            r0.setVisibility(r7)
            gk.mg r0 = r9.I
            android.widget.Button r0 = r0.f83716g
            r0.setEnabled(r7)
            boolean r10 = r10.isApproved()
            gk.mg r9 = r9.I
            android.widget.Button r9 = r9.f83716g
            if (r10 == 0) goto L_0x018a
            r10 = 2131953029(0x7f130585, float:1.9542517E38)
            goto L_0x01c4
        L_0x018a:
            r9.setText(r3)
            goto L_0x01c7
        L_0x018e:
            java.util.Calendar r0 = jk.a.L()
            java.util.Calendar r0 = jk.a.J(r0, r4)
            long r0 = r0.getTimeInMillis()
            java.lang.String r10 = r10.getRecvTime()
            long r2 = java.lang.Long.parseLong(r10)
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 >= 0) goto L_0x01a8
            goto L_0x005d
        L_0x01a8:
            gk.mg r10 = r9.I
            androidx.constraintlayout.widget.Group r10 = r10.f83712c
            r10.setVisibility(r6)
            gk.mg r10 = r9.I
            android.widget.Button r10 = r10.f83716g
            r10.setVisibility(r7)
            gk.mg r10 = r9.I
            android.widget.Button r10 = r10.f83716g
            r10.setEnabled(r7)
            gk.mg r9 = r9.I
            android.widget.Button r9 = r9.f83716g
            r10 = 2131959271(0x7f131de7, float:1.9555178E38)
        L_0x01c4:
            r9.setText(r10)
        L_0x01c7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.adapter.k.I(com.tplink.tpm5.component.network.message.adapter.k$e, com.tplink.tpm5.component.network.message.bean.CenterMessage):void");
    }

    private void K(e eVar, EnumTMPMessageType enumTMPMessageType) {
        switch (a.f74090a[enumTMPMessageType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                eVar.I.f83715f.getTag().setVisibility(8);
                return;
            default:
                eVar.I.f83715f.getTag().setVisibility(0);
                eVar.I.f83715f.getTag().setText("");
                eVar.I.f83715f.getTag().setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_arrow_end, 0);
                return;
        }
    }

    private void N(e eVar) {
        eVar.I.f83715f.K(false);
        E(eVar, true, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) eVar.I.getRoot().getLayoutParams();
        marginLayoutParams.setMargins(0, 0, 0, this.f74083c.getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16));
        eVar.I.getRoot().setLayoutParams(marginLayoutParams);
    }

    private int o(EnumTMPMessageType enumTMPMessageType) {
        switch (a.f74090a[enumTMPMessageType.ordinal()]) {
            case 3:
            case 4:
            case 18:
            case 19:
                return R.drawable.svg_notification_smart_home;
            case 6:
                return R.drawable.svg_notification_data_usage_aletrs;
            case 7:
                return R.drawable.svg_notification_hybrid_mesh;
            case 8:
                return R.drawable.svg_notification_home_shield;
            case 10:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 25:
            case 26:
            case 27:
                return R.drawable.svg_notification_parental_controls;
            case 14:
                return R.drawable.svg_notification_low_connection;
            case 17:
                return R.drawable.svg_notification_renewal_failed;
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
                return R.drawable.svg_notification_update;
            case 28:
            case 29:
            case 30:
                return R.drawable.svg_notification_network_security;
            case 31:
            case 32:
            case 33:
                return R.drawable.svg_notification_usage_report;
            case 34:
                return R.drawable.svg_notification_home_abnormal_login;
            case 35:
                return R.drawable.svg_notification_camera_security;
            case 36:
                return R.drawable.svg_notification_iac;
            default:
                return R.drawable.svg_notification_new_device;
        }
    }

    private String p(int i10) {
        if (i10 == 30) {
            return this.f74083c.getString(R.string.hours_for_reward_time, new Object[]{String.valueOf(0.5d)});
        } else if (i10 == 60) {
            return this.f74083c.getString(R.string.hour_for_reward_time);
        } else {
            if (i10 != 120) {
                return this.f74083c.getString(R.string.no_limits_for_the_day);
            }
            return this.f74083c.getString(R.string.hours_for_reward_time, new Object[]{String.valueOf(2)});
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x016f  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01f6  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0201  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void q(com.tplink.tpm5.component.network.message.adapter.k.e r8, int r9) {
        /*
            r7 = this;
            java.util.ArrayList<com.tplink.tpm5.component.network.message.bean.MessageListItem> r0 = r7.f74084d
            java.lang.Object r0 = r0.get(r9)
            com.tplink.tpm5.component.network.message.bean.MessageListItem r0 = (com.tplink.tpm5.component.network.message.bean.MessageListItem) r0
            if (r0 == 0) goto L_0x0328
            com.tplink.tpm5.component.network.message.bean.CenterMessage r1 = r0.centerMessage
            if (r1 != 0) goto L_0x0010
            goto L_0x0328
        L_0x0010:
            gk.mg r1 = r8.I
            com.tplink.design.card.TPConstraintCardView r1 = r1.f83714e
            r1.setTag(r0)
            gk.mg r1 = r8.I
            com.tplink.design.list.TPTwoLineItemView r1 = r1.f83715f
            r1.setTag(r0)
            com.tplink.tpm5.component.network.message.bean.CenterMessage r1 = r0.centerMessage
            java.lang.String r2 = r1.getClientType()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L_0x0037
            gk.mg r2 = r8.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f83715f
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            int r3 = r7.o(r3)
            goto L_0x0043
        L_0x0037:
            gk.mg r2 = r8.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f83715f
            java.lang.String r3 = r1.getClientType()
            int r3 = com.tplink.tpm5.util.extensions.b.q(r3)
        L_0x0043:
            r2.setStartIcon((int) r3)
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = r1.getMessageType()
            r7.K(r8, r2)
            gk.mg r2 = r8.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f83715f
            java.lang.String r3 = r1.getContent()
            r2.setContentText((java.lang.String) r3)
            gk.mg r2 = r8.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f83715f
            android.widget.TextView r2 = r2.getContent()
            r3 = 2147483647(0x7fffffff, float:NaN)
            r2.setMaxLines(r3)
            gk.mg r2 = r8.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f83715f
            java.text.SimpleDateFormat r3 = r7.f74088h
            java.util.Date r4 = new java.util.Date
            java.lang.String r5 = r1.getRecvTime()
            long r5 = java.lang.Long.parseLong(r5)
            r4.<init>(r5)
            java.lang.String r3 = r3.format(r4)
            r2.setTitleText((java.lang.String) r3)
            boolean r2 = r1.isApproveLoading()
            r3 = 1
            if (r2 == 0) goto L_0x0099
            com.tplink.tpm5.component.network.message.bean.CenterMessage r2 = r0.centerMessage
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = r2.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CLIENT_ACCESS_EVENT
            if (r2 != r4) goto L_0x0099
            gk.mg r2 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r2 = r2.f83711b
            r2.setInProgress(r3)
            goto L_0x00a0
        L_0x0099:
            gk.mg r2 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r2 = r2.f83711b
            r2.O()
        L_0x00a0:
            boolean r2 = r1.isRejectLoading()
            if (r2 == 0) goto L_0x00b8
            com.tplink.tpm5.component.network.message.bean.CenterMessage r0 = r0.centerMessage
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r0.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CLIENT_ACCESS_EVENT
            if (r0 != r2) goto L_0x00b8
            gk.mg r0 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f83713d
            r0.setInProgress(r3)
            goto L_0x00bf
        L_0x00b8:
            gk.mg r0 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f83713d
            r0.O()
        L_0x00bf:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.EXTRA_TIME_EVENT
            if (r0 == r2) goto L_0x01be
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.WEBSITE_ACCESS_EVENT
            if (r0 == r2) goto L_0x01be
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.REQUEST_SCREEN_TIME
            if (r0 == r2) goto L_0x01be
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SKIP_TIME_CONTROL
            if (r0 == r2) goto L_0x01be
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.UNLOCK_TERMINAL
            if (r0 == r2) goto L_0x01be
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RELIEVE_APP_LIMIT
            if (r0 != r2) goto L_0x00f1
            goto L_0x01be
        L_0x00f1:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP
            r4 = 0
            r5 = 8
            if (r0 == r2) goto L_0x01a8
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE
            if (r0 == r2) goto L_0x01a8
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.LOW_CONNECTION
            if (r0 == r2) goto L_0x01a8
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL
            if (r0 != r2) goto L_0x0116
            goto L_0x01a8
        L_0x0116:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_CERTIFICATE_EXPIRED
            if (r0 == r2) goto L_0x0199
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_ONLINE_STATUS
            if (r0 != r2) goto L_0x0128
            goto L_0x0199
        L_0x0128:
            int r0 = r7.getItemCount()
            int r0 = r0 - r3
            if (r9 == r0) goto L_0x0147
            java.util.ArrayList<com.tplink.tpm5.component.network.message.bean.MessageListItem> r0 = r7.f74084d
            int r2 = r9 + 1
            java.lang.Object r0 = r0.get(r2)
            if (r0 == 0) goto L_0x0147
            java.util.ArrayList<com.tplink.tpm5.component.network.message.bean.MessageListItem> r0 = r7.f74084d
            java.lang.Object r0 = r0.get(r2)
            com.tplink.tpm5.component.network.message.bean.MessageListItem r0 = (com.tplink.tpm5.component.network.message.bean.MessageListItem) r0
            com.tplink.tpm5.component.network.message.bean.CenterMessage r0 = r0.centerMessage
            if (r0 == 0) goto L_0x0147
            r0 = r3
            goto L_0x0148
        L_0x0147:
            r0 = r4
        L_0x0148:
            gk.mg r2 = r8.I
            com.tplink.design.list.TPTwoLineItemView r2 = r2.f83715f
            r2.K(r0)
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r2 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CLIENT_ACCESS_EVENT
            if (r0 != r2) goto L_0x015b
            r7.F(r8, r1)
            goto L_0x0169
        L_0x015b:
            gk.mg r0 = r8.I
            androidx.constraintlayout.widget.Group r0 = r0.f83712c
            r0.setVisibility(r5)
            gk.mg r0 = r8.I
            android.widget.Button r0 = r0.f83716g
            r0.setVisibility(r5)
        L_0x0169:
            int r0 = r7.getItemCount()
            if (r9 >= r0) goto L_0x01c4
            if (r9 == 0) goto L_0x017e
            if (r9 <= 0) goto L_0x017c
            int r0 = r9 + -1
            int r0 = r7.getItemViewType(r0)
            if (r0 != 0) goto L_0x017c
            goto L_0x017e
        L_0x017c:
            r0 = r4
            goto L_0x017f
        L_0x017e:
            r0 = r3
        L_0x017f:
            int r2 = r7.getItemCount()
            int r2 = r2 - r3
            if (r9 == r2) goto L_0x0194
            int r2 = r7.getItemCount()
            int r2 = r2 - r3
            if (r9 >= r2) goto L_0x0195
            int r9 = r9 + r3
            int r9 = r7.getItemViewType(r9)
            if (r9 != 0) goto L_0x0195
        L_0x0194:
            r4 = r3
        L_0x0195:
            r7.E(r8, r0, r4)
            goto L_0x01c4
        L_0x0199:
            gk.mg r9 = r8.I
            androidx.constraintlayout.widget.Group r9 = r9.f83712c
            r9.setVisibility(r5)
            gk.mg r9 = r8.I
            android.widget.Button r9 = r9.f83716g
            r9.setVisibility(r5)
            goto L_0x01c1
        L_0x01a8:
            gk.mg r9 = r8.I
            androidx.constraintlayout.widget.Group r9 = r9.f83712c
            r9.setVisibility(r5)
            gk.mg r9 = r8.I
            android.widget.Button r9 = r9.f83716g
            r9.setVisibility(r4)
            gk.mg r9 = r8.I
            android.widget.Button r9 = r9.f83716g
            r9.setEnabled(r3)
            goto L_0x01c1
        L_0x01be:
            r7.I(r8, r1)
        L_0x01c1:
            r7.N(r8)
        L_0x01c4:
            gk.mg r9 = r8.I
            com.tplink.design.card.TPConstraintCardView r9 = r9.f83714e
            android.view.View$OnLongClickListener r0 = r7.f74086f
            r9.setOnLongClickListener(r0)
            gk.mg r9 = r8.I
            com.tplink.design.card.TPConstraintCardView r9 = r9.f83714e
            com.tplink.tpm5.component.network.message.adapter.a r0 = new com.tplink.tpm5.component.network.message.adapter.a
            r0.<init>(r7, r8)
            r9.setOnClickListener(r0)
            gk.mg r9 = r8.I
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f83715f
            android.view.View$OnLongClickListener r0 = r7.f74086f
            r9.setOnLongClickListener(r0)
            gk.mg r9 = r8.I
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f83715f
            com.tplink.tpm5.component.network.message.adapter.b r0 = new com.tplink.tpm5.component.network.message.adapter.b
            r0.<init>(r7, r8)
            r9.setOnClickListener(r0)
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r9 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE
            if (r9 != r0) goto L_0x0201
            gk.mg r9 = r8.I
            android.widget.Button r9 = r9.f83716g
            r0 = 2131953350(0x7f1306c6, float:1.9543169E38)
        L_0x01fd:
            r9.setText(r0)
            goto L_0x022a
        L_0x0201:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r9 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP
            if (r9 == r0) goto L_0x0222
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r9 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL
            if (r9 != r0) goto L_0x0212
            goto L_0x0222
        L_0x0212:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r9 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.LOW_CONNECTION
            if (r9 != r0) goto L_0x022a
            gk.mg r9 = r8.I
            android.widget.Button r9 = r9.f83716g
            r0 = 2131953355(0x7f1306cb, float:1.9543179E38)
            goto L_0x01fd
        L_0x0222:
            gk.mg r9 = r8.I
            android.widget.Button r9 = r9.f83716g
            r0 = 2131953347(0x7f1306c3, float:1.9543162E38)
            goto L_0x01fd
        L_0x022a:
            gk.mg r9 = r8.I
            android.widget.Button r9 = r9.f83716g
            com.tplink.tpm5.component.network.message.adapter.c r0 = new com.tplink.tpm5.component.network.message.adapter.c
            r0.<init>(r7, r8)
            r9.setOnClickListener(r0)
            gk.mg r9 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r9 = r9.f83711b
            com.tplink.tpm5.component.network.message.adapter.d r0 = new com.tplink.tpm5.component.network.message.adapter.d
            r0.<init>(r7, r8)
            r9.setOnClickListener(r0)
            gk.mg r9 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r9 = r9.f83713d
            com.tplink.tpm5.component.network.message.adapter.e r0 = new com.tplink.tpm5.component.network.message.adapter.e
            r0.<init>(r7, r8)
            r9.setOnClickListener(r0)
            gk.mg r9 = r8.I
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f83715f
            android.widget.ImageView r9 = r9.getStartIcon()
            android.view.ViewOverlay r9 = r9.getOverlay()
            r9.clear()
            android.content.Context r9 = r7.f74083c
            com.google.android.material.badge.BadgeDrawable r9 = com.google.android.material.badge.BadgeDrawable.d(r9)
            r0 = 8388693(0x800055, float:1.1755063E-38)
            r9.P(r0)
            android.content.Context r0 = r7.f74083c
            r2 = 1092616192(0x41200000, float:10.0)
            int r0 = com.tplink.libtputility.platform.a.b(r0, r2)
            r9.Z(r0)
            android.content.Context r0 = r7.f74083c
            int r0 = com.tplink.libtputility.platform.a.b(r0, r2)
            r9.f0(r0)
            android.content.Context r0 = r7.f74083c
            int r2 = nk.b.f(r0)
            int r0 = androidx.core.content.ContextCompat.getColor(r0, r2)
            r9.O(r0)
            gk.mg r0 = r8.I
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f83715f
            android.widget.ImageView r0 = r0.getStartIcon()
            com.tplink.tpm5.component.network.message.adapter.f r2 = new com.tplink.tpm5.component.network.message.adapter.f
            r2.<init>(r8, r9)
            r0.post(r2)
            boolean r0 = r1.isHasRead()
            r0 = r0 ^ r3
            r9.i0(r0)
            gk.mg r9 = r8.I
            android.widget.Button r9 = r9.f83716g
            r0 = 2
            r9.setImportantForAccessibility(r0)
            gk.mg r9 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r9 = r9.f83711b
            r9.setImportantForAccessibility(r0)
            gk.mg r9 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r9 = r9.f83713d
            r9.setImportantForAccessibility(r0)
            gk.mg r9 = r8.I
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f83715f
            android.widget.TextView r9 = r9.getTag()
            r9.setImportantForAccessibility(r0)
            gk.mg r9 = r8.I
            com.tplink.design.list.TPTwoLineItemView r9 = r9.f83715f
            r9.setImportantForAccessibility(r0)
            gk.mg r9 = r8.I
            com.tplink.design.card.TPConstraintCardView r9 = r9.f83714e
            com.tplink.design.util.accessibility.d r9 = com.tplink.design.util.accessibility.g.g(r9)
            com.tplink.design.util.accessibility.d r9 = r9.g()
            com.tplink.tpm5.component.network.message.adapter.g r0 = new com.tplink.tpm5.component.network.message.adapter.g
            r0.<init>(r8)
            com.tplink.design.util.accessibility.d r9 = r9.r(r0)
            com.tplink.tpm5.component.network.message.adapter.h r0 = new com.tplink.tpm5.component.network.message.adapter.h
            r0.<init>(r7, r8)
            com.tplink.design.util.accessibility.d r9 = r9.h(r0)
            gk.mg r0 = r8.I
            androidx.constraintlayout.widget.Group r0 = r0.f83712c
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0317
            gk.mg r0 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f83711b
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto L_0x0317
            gk.mg r0 = r8.I
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f83713d
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L_0x0317
            android.content.Context r0 = r7.f74083c
            r1 = 2131953234(0x7f130652, float:1.9542933E38)
            java.lang.String r0 = r0.getString(r1)
            com.tplink.tpm5.component.network.message.adapter.i r2 = new com.tplink.tpm5.component.network.message.adapter.i
            r2.<init>(r8)
            r9.q(r1, r0, r2)
        L_0x0317:
            android.content.Context r0 = r7.f74083c
            r1 = 2131953073(0x7f1305b1, float:1.9542607E38)
            java.lang.String r0 = r0.getString(r1)
            com.tplink.tpm5.component.network.message.adapter.j r2 = new com.tplink.tpm5.component.network.message.adapter.j
            r2.<init>(r7, r8)
            r9.q(r1, r0, r2)
        L_0x0328:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.adapter.k.q(com.tplink.tpm5.component.network.message.adapter.k$e, int):void");
    }

    private void r(f fVar, int i10) {
        fVar.I.f86910b.getTitle().setText(jk.a.i(this.f74083c, Long.parseLong(this.f74084d.get(i10).recvTime)));
        g.g(fVar.I.f86910b).m(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(e eVar, View view) {
        View view2;
        if (this.f74089i == null) {
            this.f74089i = new sb.c();
        }
        if (!this.f74089i.b(sb.d.b("com/tplink/tpm5/component/network/message/adapter/MessageListAdapter", "lambda$handleMessageViewHolder$0", new Object[]{view}))) {
            if (g.q(this.f74083c)) {
                if (eVar.I.f83712c.getVisibility() == 0) {
                    if (eVar.I.f83711b.isEnabled()) {
                        view2 = eVar.I.f83711b;
                    } else if (eVar.I.f83713d.isEnabled()) {
                        view2 = eVar.I.f83713d;
                    }
                    view2.performClick();
                    return;
                } else if (eVar.I.f83716g.getVisibility() == 0 && eVar.I.f83716g.isEnabled()) {
                    view2 = eVar.I.f83716g;
                    view2.performClick();
                    return;
                }
                view2 = eVar.I.f83715f;
                view2.performClick();
                return;
            }
            d dVar = this.f74085e;
            if (dVar != null) {
                dVar.onClick(eVar.I.f83714e);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(e eVar, View view) {
        d dVar;
        if (this.f74089i == null) {
            this.f74089i = new sb.c();
        }
        if (!this.f74089i.b(sb.d.b("com/tplink/tpm5/component/network/message/adapter/MessageListAdapter", "lambda$handleMessageViewHolder$1", new Object[]{view})) && (dVar = this.f74085e) != null) {
            dVar.onClick(eVar.I.f83715f);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(e eVar, View view) {
        d dVar;
        if (this.f74089i == null) {
            this.f74089i = new sb.c();
        }
        if (!this.f74089i.b(sb.d.b("com/tplink/tpm5/component/network/message/adapter/MessageListAdapter", "lambda$handleMessageViewHolder$2", new Object[]{view})) && (dVar = this.f74085e) != null) {
            dVar.c(eVar.I.f83714e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(e eVar, View view) {
        d dVar;
        if (this.f74089i == null) {
            this.f74089i = new sb.c();
        }
        if (!this.f74089i.b(sb.d.b("com/tplink/tpm5/component/network/message/adapter/MessageListAdapter", "lambda$handleMessageViewHolder$3", new Object[]{view})) && (dVar = this.f74085e) != null) {
            dVar.a(eVar.I.f83714e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(e eVar, View view) {
        d dVar;
        if (this.f74089i == null) {
            this.f74089i = new sb.c();
        }
        if (!this.f74089i.b(sb.d.b("com/tplink/tpm5/component/network/message/adapter/MessageListAdapter", "lambda$handleMessageViewHolder$4", new Object[]{view})) && (dVar = this.f74085e) != null) {
            dVar.b(eVar.I.f83714e);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void x(e eVar, BadgeDrawable badgeDrawable) {
        Rect rect = new Rect();
        eVar.I.f83715f.getStartIcon().getDrawingRect(rect);
        badgeDrawable.setBounds(rect);
        badgeDrawable.n0(eVar.I.f83715f.getStartIcon(), (FrameLayout) null);
        eVar.I.f83715f.getStartIcon().getOverlay().add(badgeDrawable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z(e eVar) {
        if (eVar.I.f83712c.getVisibility() == 0) {
            if (eVar.I.f83711b.isEnabled()) {
                return this.f74083c.getString(R.string.message_operation_default_hint, new Object[]{eVar.I.f83711b.getButtonText()});
            } else if (eVar.I.f83713d.isEnabled()) {
                return this.f74083c.getString(R.string.message_operation_default_hint, new Object[]{eVar.I.f83713d.getButtonText()});
            } else if (eVar.I.f83715f.getTag().getVisibility() != 0) {
                return "";
            } else {
                Context context = this.f74083c;
                return context.getString(R.string.message_operation_default_hint, new Object[]{context.getString(R.string.common_view_details)});
            }
        } else if (eVar.I.f83716g.getVisibility() == 0) {
            if (eVar.I.f83716g.isEnabled()) {
                return this.f74083c.getString(R.string.message_operation_default_hint, new Object[]{eVar.I.f83716g.getText()});
            } else if (eVar.I.f83715f.getTag().getVisibility() != 0) {
                return "";
            } else {
                Context context2 = this.f74083c;
                return context2.getString(R.string.message_operation_default_hint, new Object[]{context2.getString(R.string.common_view_details)});
            }
        } else if (eVar.I.f83715f.getTag().getVisibility() != 0) {
            return "";
        } else {
            Context context3 = this.f74083c;
            return context3.getString(R.string.message_operation_default_hint, new Object[]{context3.getString(R.string.common_view_details)});
        }
    }

    public void C(b bVar) {
        this.f74087g = bVar;
    }

    public void D(HashSet<String> hashSet) {
        this.f74081a.clear();
        this.f74081a.addAll(hashSet);
        notifyDataSetChanged();
    }

    public void G(View.OnLongClickListener onLongClickListener) {
        this.f74086f = onLongClickListener;
    }

    public void H(d dVar) {
        this.f74085e = dVar;
    }

    public void J(HashSet<String> hashSet) {
        this.f74082b.clear();
        this.f74082b.addAll(hashSet);
        notifyDataSetChanged();
    }

    public void L(MessageListItem messageListItem) {
        Iterator<MessageListItem> it2 = this.f74084d.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            MessageListItem next = it2.next();
            CenterMessage centerMessage = next.centerMessage;
            if (centerMessage == null || messageListItem.centerMessage == null || !Objects.equals(centerMessage.getMessageId(), messageListItem.centerMessage.getMessageId())) {
                i10++;
            } else {
                next.centerMessage.setHasRead(true);
                notifyItemChanged(i10);
                return;
            }
        }
    }

    public void M(ArrayList<MessageListItem> arrayList) {
        CenterMessage centerMessage;
        ArrayList<MessageListItem> arrayList2 = new ArrayList<>();
        Iterator<MessageListItem> it2 = arrayList.iterator();
        MessageListItem messageListItem = null;
        while (it2.hasNext()) {
            MessageListItem next = it2.next();
            if (messageListItem == null || !(next.centerMessage == null || (centerMessage = messageListItem.centerMessage) == null || Objects.equals(jk.a.e(this.f74083c, Long.parseLong(centerMessage.getRecvTime())), jk.a.e(this.f74083c, Long.parseLong(next.centerMessage.getRecvTime()))))) {
                arrayList2.add(new MessageListItem(next.centerMessage.getRecvTime(), (CenterMessage) null));
            }
            arrayList2.add(next);
            messageListItem = next;
        }
        td.a.e("updateMessageList", arrayList2.size() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + arrayList.size());
        this.f74084d = arrayList2;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        ArrayList<MessageListItem> arrayList = this.f74084d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public int getItemViewType(int i10) {
        ArrayList<MessageListItem> arrayList = this.f74084d;
        return (arrayList == null || arrayList.isEmpty() || this.f74084d.get(i10).centerMessage != null) ? 1 : 0;
    }

    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        if (getItemViewType(i10) != 0) {
            q((e) a0Var, i10);
        } else {
            r((f) a0Var, i10);
        }
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 != 1) {
            return new f(zh.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
        }
        e eVar = new e(mg.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
        eVar.I.f83715f.getContent().setTextSize(17.0f);
        eVar.I.f83715f.getTitle().setTextSize(14.0f);
        return eVar;
    }
}
