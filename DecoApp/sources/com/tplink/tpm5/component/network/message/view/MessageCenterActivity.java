package com.tplink.tpm5.component.network.message.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.report.view.HomeCareAviraReportActivity;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.network.message.adapter.c0;
import com.tplink.tpm5.component.network.message.adapter.v;
import com.tplink.tpm5.component.network.message.bean.CenterMessage;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;
import com.tplink.tpm5.component.network.message.bean.MessageType;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import com.tplink.tpm5.component.network.message.view.WebAccessFragment;
import com.tplink.tpm5.component.network.message.view.base.BaseMessageActivity;
import com.tplink.tpm5.component.network.message.viewmodel.k;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.IgnoreRequestParams;
import gk.f4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.d1;
import sb.d;
import z3.f;

public class MessageCenterActivity extends BaseMessageActivity<f4> {
    private v S = null;
    private c0 W = null;
    private Map<String, ArrayList<MessageListItem>> X = new HashMap();
    private sb.c Y;

    class a implements v.b {
        a() {
        }

        public void a(View view) {
            MessageCenterActivity.this.x3(view);
        }

        public void b(View view) {
            MessageCenterActivity.this.A3(view);
        }

        public void c(View view) {
            MessageCenterActivity.this.z3(view);
            p.t().H0(MessageCenterActivity.this.d3(((MessageListItem) view.getTag()).centerMessage.getMessageType()));
        }

        public void d(View view) {
            MessageCenterActivity.this.y3(view);
        }
    }

    class b implements WebAccessFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f74161a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f74162b;

        b(String str, String str2) {
            this.f74161a = str;
            this.f74162b = str2;
        }

        public void a(String str) {
            MessageCenterActivity.this.D3(this.f74161a, str, IgnoreRequestParams.RequestType.WEBSITE, this.f74162b);
            MessageCenterActivity.this.Q.G0(this.f74162b, false);
            MessageCenterActivity.this.H3();
        }

        public void b(String str) {
            MessageCenterActivity.this.Q.l(this.f74161a, str);
            MessageCenterActivity.this.Q.G0(this.f74162b, true);
            MessageCenterActivity.this.H3();
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74164a;

        /* JADX WARNING: Can't wrap try/catch for region: R(66:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|(3:65|66|68)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(68:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|68) */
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType[] r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74164a = r0
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.ABNORMAL_LOGIN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOADED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOAD_FAILED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTO_UPDATE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V2     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_WEEKLY     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.TRIGGER_NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IOT_CLIENT_ALERT     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTOMATION_INFANT_LOOP     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.COORDINATOR_RESET     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_DATABASE_UPDATE     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_ALERT     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_EVENTS     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.PARENTAL_CTRL_INSIGHTS     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.EXTRA_TIME_EVENT     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.WEBSITE_ACCESS_EVENT     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.REQUEST_SCREEN_TIME     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SKIP_TIME_CONTROL     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.UNLOCK_TERMINAL     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RELIEVE_APP_LIMIT     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_CERTIFICATE_EXPIRED     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_ONLINE_STATUS     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.BACKUP_ALERT     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.USAGE_ALERT     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SUBSCRIPTION_EXPIRED     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x015c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CAMERA_SECURITY     // Catch:{ NoSuchFieldError -> 0x015c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.LOW_CONNECTION     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IAC     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r0 = f74164a     // Catch:{ NoSuchFieldError -> 0x018c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_CLIENT     // Catch:{ NoSuchFieldError -> 0x018c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.view.MessageCenterActivity.c.<clinit>():void");
        }
    }

    private void B3(MessageListItem messageListItem) {
        new x2.b(this).n(getString(R.string.m6_message_delete_messages_hint)).r(R.string.common_cancel, new c()).B(R.string.common_delete, new j(this, messageListItem)).O();
    }

    private void C3(String str, String str2, String str3) {
        ExtraTimeFragment A3 = ExtraTimeFragment.A3(str2);
        A3.show(B0(), ExtraTimeFragment.class.getName());
        A3.B3(new k(this, str, str3));
    }

    private void E3(CharSequence charSequence) {
        TPSnackBar.p(((f4) this.J).getRoot(), charSequence, new l());
    }

    private void F3(String str, String str2, String str3, String str4) {
        WebAccessFragment C3 = WebAccessFragment.C3(str2, str3);
        C3.show(B0(), WebAccessFragment.class.getName());
        C3.E3(new b(str, str4));
    }

    private void G3() {
        this.Q.G().j(this, new o(this));
        this.Q.I().j(this, new p(this));
        this.Q.s().j(this, new q(this));
        this.Q.F().j(this, new r(this));
        this.Q.B().j(this, new d(this));
        this.Q.J().j(this, new e(this));
    }

    /* access modifiers changed from: private */
    public void H3() {
        if (this.Q.H() > 0) {
            this.Q.q(this, true);
            return;
        }
        ((f4) this.J).f81791g.p0(false);
        ((f4) this.J).f81790f.setVisibility(8);
        ((f4) this.J).f81786b.setVisibility(8);
        ((f4) this.J).f81787c.setVisibility(8);
        ((f4) this.J).f81789e.setVisibility(0);
        ((f4) this.J).f81789e.setLoading(false);
    }

    private void I3(ArrayList<ArrayList<MessageListItem>> arrayList, List<MessageListItem> list) {
        if (list == null || list.isEmpty()) {
            ((f4) this.J).f81790f.setVisibility(8);
        } else {
            this.S.G(list);
            ((f4) this.J).f81790f.setVisibility(0);
        }
        if (arrayList == null || arrayList.isEmpty()) {
            ((f4) this.J).f81786b.setVisibility(8);
            ((f4) this.J).f81787c.setVisibility(8);
            ((f4) this.J).f81789e.setVisibility(0);
            ((f4) this.J).f81791g.p0(false);
            return;
        }
        ((f4) this.J).f81791g.p0(true);
        ((f4) this.J).f81786b.setVisibility(0);
        ((f4) this.J).f81787c.setVisibility(0);
        ((f4) this.J).f81789e.setVisibility(8);
        this.W.x(arrayList);
    }

    private void Y2(String str, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.Q.v0(z10, arrayList);
    }

    private AnimationSet a3(int i10, int i11, int i12) {
        AnimationSet animationSet = new AnimationSet(true);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (float) i10, (float) i11);
        translateAnimation.setDuration((long) i12);
        translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.addAnimation(translateAnimation);
        animationSet.setFillAfter(true);
        return animationSet;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
        r7 = r7.centerMessage;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b3(com.tplink.tpm5.component.network.message.bean.MessageListItem r7) {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r7 == 0) goto L_0x0019
            com.tplink.tpm5.component.network.message.bean.CenterMessage r7 = r7.centerMessage
            if (r7 == 0) goto L_0x0019
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r7 = r7.getMessageType()
            java.lang.String r7 = r6.d3(r7)
            goto L_0x001a
        L_0x0019:
            r7 = 0
        L_0x001a:
            if (r7 == 0) goto L_0x005c
            java.util.Map<java.lang.String, java.util.ArrayList<com.tplink.tpm5.component.network.message.bean.MessageListItem>> r2 = r6.X
            boolean r2 = r2.containsKey(r7)
            if (r2 == 0) goto L_0x005c
            java.util.Map<java.lang.String, java.util.ArrayList<com.tplink.tpm5.component.network.message.bean.MessageListItem>> r2 = r6.X
            java.lang.Object r2 = r2.get(r7)
            if (r2 == 0) goto L_0x005c
            java.util.Map<java.lang.String, java.util.ArrayList<com.tplink.tpm5.component.network.message.bean.MessageListItem>> r2 = r6.X
            java.lang.Object r2 = r2.get(r7)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0038:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x005c
            java.lang.Object r3 = r2.next()
            com.tplink.tpm5.component.network.message.bean.MessageListItem r3 = (com.tplink.tpm5.component.network.message.bean.MessageListItem) r3
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1
            com.tplink.tpm5.component.network.message.bean.CenterMessage r5 = r3.centerMessage
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r5 = r5.getMessageType()
            com.tplink.tpm5.component.network.message.bean.CenterMessage r3 = r3.centerMessage
            java.lang.String r3 = r3.getMessageId()
            if (r4 != r5) goto L_0x0058
            r1.add(r3)
            goto L_0x0038
        L_0x0058:
            r0.add(r3)
            goto L_0x0038
        L_0x005c:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x0067
            com.tplink.tpm5.component.network.message.viewmodel.k r2 = r6.Q
            r2.r0(r0)
        L_0x0067:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L_0x0072
            com.tplink.tpm5.component.network.message.viewmodel.k r0 = r6.Q
            r0.s0(r1)
        L_0x0072:
            java.util.Map<java.lang.String, java.util.ArrayList<com.tplink.tpm5.component.network.message.bean.MessageListItem>> r0 = r6.X
            r0.remove(r7)
            com.tplink.tpm5.component.network.message.adapter.c0 r7 = r6.W
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.Map<java.lang.String, java.util.ArrayList<com.tplink.tpm5.component.network.message.bean.MessageListItem>> r1 = r6.X
            java.util.Collection r1 = r1.values()
            r0.<init>(r1)
            r7.x(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.view.MessageCenterActivity.b3(com.tplink.tpm5.component.network.message.bean.MessageListItem):void");
    }

    private void c3() {
        this.Q.x();
        this.Q.B0();
        H3();
        w3();
    }

    /* access modifiers changed from: private */
    public String d3(EnumTMPMessageType enumTMPMessageType) {
        switch (c.f74164a[enumTMPMessageType.ordinal()]) {
            case 1:
                return "abnormalLogin";
            case 2:
            case 3:
            case 4:
            case 5:
                return MessageType.FIRMWARE_UPDATE;
            case 6:
                return "app_update";
            case 7:
            case 8:
            case 9:
                return "report";
            case 10:
            case 11:
            case 12:
            case 13:
                return MessageType.SMART_HOME;
            case 14:
            case 15:
            case 16:
                return "network_security";
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                return MessageType.PARENTAL_CONTROLS;
            case 26:
                return "network";
            case 27:
                return MessageType.USAGE_ALERT;
            case 28:
                return "SUBSCRIPTION_EXPIRED";
            case 29:
                return "camera_security";
            case 30:
                return MessageType.LOW_CONNECTION;
            case 31:
                return "iac";
            case 32:
                return "Deco.RenewalFail";
            default:
                return MessageType.NEW_DEVICE;
        }
    }

    private void e3() {
        l2(R.string.message_center_title);
    }

    private void f3() {
        c0 c0Var = new c0(this, new ArrayList());
        this.W = c0Var;
        c0Var.setHasStableIds(true);
        ((f4) this.J).f81786b.setAdapter(this.W);
        this.W.v(new g(this));
        this.W.w(new h(this));
        v vVar = new v(this, new ArrayList());
        this.S = vVar;
        vVar.setHasStableIds(true);
        this.S.E(new a());
        ((f4) this.J).f81790f.setAdapter(this.S);
        ((f4) this.J).f81791g.P(new i(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        MessageListItem messageListItem;
        if (this.Y == null) {
            this.Y = new sb.c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/network/message/view/MessageCenterActivity", "lambda$initView$0", new Object[]{view})) && (messageListItem = (MessageListItem) view.getTag()) != null) {
            Intent intent = new Intent(this, MessageListActivity.class);
            String d32 = d3(messageListItem.centerMessage.getMessageType());
            intent.putExtra("messageType", d32);
            startActivity(intent);
            p.t().H0(d32);
            if (!messageListItem.centerMessage.isHasRead()) {
                this.W.s(messageListItem);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean h3(View view) {
        B3((MessageListItem) view.getTag());
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(f fVar) {
        w3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(MessageListItem messageListItem, DialogInterface dialogInterface, int i10) {
        b3(messageListItem);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(String str, String str2, int i10) {
        this.Q.t0(str, i10);
        this.Q.A0(str2, i10);
        H3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(String str, String str2, boolean z10, String str3, DialogInterface dialogInterface, int i10) {
        this.Q.V(str, str2);
        k kVar = this.Q;
        if (z10) {
            kVar.G0(str3, false);
        } else {
            kVar.z0(str3);
        }
        H3();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 o3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(0);
        aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_surface));
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 p3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(Pair pair) {
        if (pair != null) {
            H3();
            String string = ((Integer) pair.second).intValue() == 1 ? getString(R.string.client_approved_to_join_this_network, new Object[]{pair.first}) : ((Integer) pair.second).intValue() == 2 ? getString(R.string.client_rejected_to_join_this_network, new Object[]{pair.first}) : ((Integer) pair.second).intValue() == 3 ? getString(R.string.common_save_failed) : null;
            if (string != null) {
                TPSnackBar.p(((f4) this.J).getRoot(), string, new f());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(Map map) {
        if (map == null) {
            ((f4) this.J).f81789e.setLoading(true);
            return;
        }
        ((f4) this.J).f81789e.setLoading(false);
        this.X = map;
        I3(new ArrayList(this.X.values()), this.Q.N());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(String str) {
        this.S.D(this.Q.u());
        this.S.F(this.Q.R());
        if (str != null) {
            E3(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(Pair pair) {
        Bundle bundle = new Bundle();
        bundle.putString(HomeCareAviraReportActivity.f38816b1, (String) pair.second);
        R1((String) pair.first, bundle);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(List list) {
        H3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(Boolean bool) {
        ((f4) this.J).f81791g.w();
        H3();
    }

    private void w3() {
        this.Q.E();
    }

    /* access modifiers changed from: package-private */
    public void A3(View view) {
        String ownerId;
        String ownerName;
        String messageId;
        String str;
        MessageListItem messageListItem = (MessageListItem) view.getTag();
        if (EnumTMPMessageType.WEBSITE_ACCESS_EVENT == messageListItem.centerMessage.getMessageType()) {
            if (this.Q.Z()) {
                ownerId = messageListItem.centerMessage.getOwnerId();
                ownerName = messageListItem.centerMessage.getOwnerName();
                messageId = messageListItem.centerMessage.getMessageId();
                str = IgnoreRequestParams.RequestType.WEBSITE;
            }
            onPageReadOnly(((f4) this.J).getRoot());
            return;
        }
        if (EnumTMPMessageType.EXTRA_TIME_EVENT == messageListItem.centerMessage.getMessageType()) {
            if (this.Q.Z()) {
                ownerId = messageListItem.centerMessage.getOwnerId();
                ownerName = messageListItem.centerMessage.getOwnerName();
                messageId = messageListItem.centerMessage.getMessageId();
                str = IgnoreRequestParams.RequestType.ONLINE_TIME;
            }
        } else if (EnumTMPMessageType.REQUEST_SCREEN_TIME == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.SKIP_TIME_CONTROL == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.UNLOCK_TERMINAL == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.RELIEVE_APP_LIMIT == messageListItem.centerMessage.getMessageType()) {
            if (this.Q.c0()) {
                this.Q.U(this, messageListItem.centerMessage.getMessageId(), messageListItem.centerMessage.getOwnerName(), messageListItem.centerMessage.getMessageType(), Integer.valueOf(messageListItem.centerMessage.getExtraTime()), false);
                return;
            }
        } else if (EnumTMPMessageType.CLIENT_ACCESS_EVENT == messageListItem.centerMessage.getMessageType()) {
            Y2(messageListItem.centerMessage.getMac(), false);
            return;
        } else {
            return;
        }
        onPageReadOnly(((f4) this.J).getRoot());
        return;
        D3(ownerId, ownerName, str, messageId);
    }

    /* access modifiers changed from: package-private */
    public void D3(String str, String str2, String str3, String str4) {
        String str5;
        boolean equals = IgnoreRequestParams.RequestType.WEBSITE.equals(str3);
        x2.b bVar = new x2.b(this);
        Object[] objArr = new Object[2];
        if (equals) {
            objArr[0] = str2;
            objArr[1] = str2;
            str5 = getString(R.string.home_care_refuse_website_request_today_content, objArr);
        } else {
            objArr[0] = str2;
            objArr[1] = str2;
            str5 = getString(R.string.home_care_refuse_extra_time_request_today_content, objArr);
        }
        bVar.n(str5).r(R.string.common_cancel, new m()).B(R.string.decline_all_requests, new n(this, str, str3, equals, str4)).O();
    }

    /* access modifiers changed from: protected */
    /* renamed from: Z2 */
    public f4 t1(@Nullable Bundle bundle) {
        return f4.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        super.e2(bundle);
        e3();
        f3();
        c3();
        G3();
        p.t().J0();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        k kVar = this.Q;
        if (kVar != null) {
            kVar.u0();
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        H3();
    }

    /* access modifiers changed from: package-private */
    public void x3(View view) {
        MessageListItem messageListItem = (MessageListItem) view.getTag();
        if (EnumTMPMessageType.WEBSITE_ACCESS_EVENT == messageListItem.centerMessage.getMessageType()) {
            if (this.Q.Z()) {
                F3(messageListItem.centerMessage.getOwnerId(), messageListItem.centerMessage.getOwnerName(), messageListItem.centerMessage.getWebsite(), messageListItem.centerMessage.getMessageId());
                return;
            }
        } else if (EnumTMPMessageType.EXTRA_TIME_EVENT == messageListItem.centerMessage.getMessageType()) {
            if (this.Q.Z()) {
                C3(messageListItem.centerMessage.getOwnerId(), messageListItem.centerMessage.getOwnerName(), messageListItem.centerMessage.getMessageId());
                return;
            }
        } else if (EnumTMPMessageType.REQUEST_SCREEN_TIME == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.SKIP_TIME_CONTROL == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.UNLOCK_TERMINAL == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.RELIEVE_APP_LIMIT == messageListItem.centerMessage.getMessageType()) {
            if (this.Q.c0()) {
                this.Q.U(this, messageListItem.centerMessage.getMessageId(), messageListItem.centerMessage.getOwnerName(), messageListItem.centerMessage.getMessageType(), Integer.valueOf(messageListItem.centerMessage.getExtraTime()), true);
                return;
            }
        } else if (EnumTMPMessageType.CLIENT_ACCESS_EVENT == messageListItem.centerMessage.getMessageType()) {
            Y2(messageListItem.centerMessage.getMac(), true);
            return;
        } else {
            return;
        }
        onPageReadOnly(((f4) this.J).getRoot());
    }

    /* access modifiers changed from: package-private */
    public void y3(View view) {
        CenterMessage centerMessage;
        MessageListItem messageListItem = (MessageListItem) view.getTag();
        if (!(messageListItem == null || (centerMessage = messageListItem.centerMessage) == null)) {
            this.Q.D0(centerMessage.getMessageId());
        }
        H3();
    }

    /* access modifiers changed from: package-private */
    public void z3(View view) {
        CenterMessage centerMessage;
        MessageListItem messageListItem = (MessageListItem) view.getTag();
        if (!(messageListItem == null || (centerMessage = messageListItem.centerMessage) == null)) {
            this.Q.E0(Collections.singletonList(centerMessage.getMessageId()));
            if (EnumTMPMessageType.RENEWAL_FAIL.equals(messageListItem.centerMessage.getMessageType())) {
                this.Q.D0(messageListItem.centerMessage.getMessageId());
            }
        }
        y2(messageListItem);
        H3();
    }
}
