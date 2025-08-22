package com.tplink.tpm5.component.network.message.viewmodel;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.n;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.nbu.bean.kidshield.KidShieldResult;
import com.tplink.nbu.bean.kidshield.ParentApprovalParams;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.firmware.repository.bo.LatestFirmwareBean;
import com.tplink.tpm5.component.more.firmware.repository.m;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.params.ClientAccessSetParams;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;
import com.tplink.tpm5.component.network.message.bean.MessageType;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2;
import com.tplink.tpm5.component.network.message.repository.p;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.IgnoreRequestParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.OwnerBonusParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.WhiteListParams;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareIgnoreRequestParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareOwnerBonusParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.params.HomeCareWhiteListParams;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.NbuKidShieldCloudRepository;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import io.netty.util.internal.StringUtil;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class k extends h {

    /* renamed from: e  reason: collision with root package name */
    private final p f74244e = ((p) t.a(this.f60585c, p.class));

    /* renamed from: f  reason: collision with root package name */
    private final u0 f74245f = ((u0) t.a(this.f60585c, u0.class));

    /* renamed from: g  reason: collision with root package name */
    private final n0 f74246g = ((n0) t.a(this.f60585c, n0.class));

    /* renamed from: h  reason: collision with root package name */
    private final k0 f74247h = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: i  reason: collision with root package name */
    private final r f74248i = ((r) t.a(this.f60585c, r.class));

    /* renamed from: j  reason: collision with root package name */
    private final com.tplink.tpm5.component.parentalcontrol.tm.repository.u0 f74249j = ((com.tplink.tpm5.component.parentalcontrol.tm.repository.u0) t.a(this.f60585c, com.tplink.tpm5.component.parentalcontrol.tm.repository.u0.class));

    /* renamed from: k  reason: collision with root package name */
    private final com.tplink.tpm5.component.smart.smartaction.automation.repository.r f74250k = ((com.tplink.tpm5.component.smart.smartaction.automation.repository.r) t.a(this.f60585c, com.tplink.tpm5.component.smart.smartaction.automation.repository.r.class));

    /* renamed from: l  reason: collision with root package name */
    private final m f74251l = ((m) t.a(this.f60585c, m.class));

    /* renamed from: m  reason: collision with root package name */
    private final NbuKidShieldCloudRepository f74252m = ((NbuKidShieldCloudRepository) c.a(this.f60585c.g(), NbuKidShieldCloudRepository.class));

    /* renamed from: n  reason: collision with root package name */
    private final n f74253n = ((n) c.a(this.f60585c.g(), NbuBillingIntegratedRepository.class));

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f74254o = new f0<>();

    /* renamed from: p  reason: collision with root package name */
    private final f0<Map<String, ArrayList<MessageListItem>>> f74255p = new f0<>();

    /* renamed from: q  reason: collision with root package name */
    private final SingleLiveEvent2<String> f74256q = new SingleLiveEvent2<>();

    /* renamed from: r  reason: collision with root package name */
    private final f0<Pair<String, Integer>> f74257r = new f0<>();

    /* renamed from: s  reason: collision with root package name */
    private final f0<Pair<String, String>> f74258s = new f0<>();

    /* renamed from: t  reason: collision with root package name */
    private List<MessageListItem> f74259t = null;

    /* renamed from: u  reason: collision with root package name */
    private b f74260u = null;

    /* renamed from: v  reason: collision with root package name */
    private final HashSet<String> f74261v = new HashSet<>();

    /* renamed from: w  reason: collision with root package name */
    private final HashSet<String> f74262w = new HashSet<>();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74263a;

        /* JADX WARNING: Can't wrap try/catch for region: R(68:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|(3:67|68|70)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(70:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|70) */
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType[] r0 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74263a = r0
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V2     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_WEEKLY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.WEBSITE_ACCESS_EVENT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.EXTRA_TIME_EVENT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.REQUEST_SCREEN_TIME     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RELIEVE_APP_LIMIT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SKIP_TIME_CONTROL     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.UNLOCK_TERMINAL     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_CERTIFICATE_EXPIRED     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.KIDS_ONLINE_STATUS     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CLIENT_ACCESS_EVENT     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.ABNORMAL_LOGIN     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x00cc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_CLIENT     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.TRIGGER_NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOADED     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.FIRMWARE_DOWNLOAD_FAILED     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x00fc }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_DATABASE_UPDATE     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0108 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_ALERT     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0114 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.PARENTAL_CTRL_INSIGHTS     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0120 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IOT_CLIENT_ALERT     // Catch:{ NoSuchFieldError -> 0x0120 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0120 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0120 }
            L_0x0120:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x012c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTOMATION_INFANT_LOOP     // Catch:{ NoSuchFieldError -> 0x012c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0138 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.COORDINATOR_RESET     // Catch:{ NoSuchFieldError -> 0x0138 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0138 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0138 }
            L_0x0138:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0144 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SECURITY_EVENTS     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0150 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.AUTO_UPDATE     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x015c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.BACKUP_ALERT     // Catch:{ NoSuchFieldError -> 0x015c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0168 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.USAGE_ALERT     // Catch:{ NoSuchFieldError -> 0x0168 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0168 }
                r2 = 30
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0168 }
            L_0x0168:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0174 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SUBSCRIPTION_EXPIRED     // Catch:{ NoSuchFieldError -> 0x0174 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0174 }
                r2 = 31
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0174 }
            L_0x0174:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0180 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CAMERA_SECURITY     // Catch:{ NoSuchFieldError -> 0x0180 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0180 }
                r2 = 32
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0180 }
            L_0x0180:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x018c }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.LOW_CONNECTION     // Catch:{ NoSuchFieldError -> 0x018c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018c }
                r2 = 33
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x018c }
            L_0x018c:
                int[] r0 = f74263a     // Catch:{ NoSuchFieldError -> 0x0198 }
                com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r1 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.IAC     // Catch:{ NoSuchFieldError -> 0x0198 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0198 }
                r2 = 34
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0198 }
            L_0x0198:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.viewmodel.k.a.<clinit>():void");
        }
    }

    public k(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    private String A(String str) {
        for (IotClientBean next : this.f74248i.K()) {
            if (next.getIot_client_id().equals(str)) {
                return next.getName();
            }
        }
        return "";
    }

    private String C(String str) {
        Application application;
        int i10;
        String string = getApplication().getString(R.string.m6_monthly_report_january);
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 49:
                if (str.equals(TerminalMeta.ANDROID)) {
                    c10 = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c10 = 1;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    c10 = 2;
                    break;
                }
                break;
            case 52:
                if (str.equals(TerminalMeta.IPAD)) {
                    c10 = 3;
                    break;
                }
                break;
            case 53:
                if (str.equals(zl.c.f98594b)) {
                    c10 = 4;
                    break;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    c10 = 5;
                    break;
                }
                break;
            case 55:
                if (str.equals("7")) {
                    c10 = 6;
                    break;
                }
                break;
            case 56:
                if (str.equals("8")) {
                    c10 = 7;
                    break;
                }
                break;
            case 57:
                if (str.equals("9")) {
                    c10 = 8;
                    break;
                }
                break;
            case 1537:
                if (str.equals("01")) {
                    c10 = 9;
                    break;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    c10 = 10;
                    break;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    c10 = 11;
                    break;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    c10 = 12;
                    break;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    c10 = 14;
                    break;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    c10 = 15;
                    break;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    c10 = 16;
                    break;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    c10 = 17;
                    break;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    c10 = 18;
                    break;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    c10 = 19;
                    break;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    c10 = 20;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 9:
                return getApplication().getString(R.string.m6_monthly_report_january);
            case 1:
            case 10:
                application = getApplication();
                i10 = R.string.m6_monthly_report_february;
                break;
            case 2:
            case 11:
                application = getApplication();
                i10 = R.string.m6_monthly_report_march;
                break;
            case 3:
            case 12:
                application = getApplication();
                i10 = R.string.m6_monthly_report_april;
                break;
            case 4:
            case 13:
                application = getApplication();
                i10 = R.string.m6_monthly_report_may;
                break;
            case 5:
            case 14:
                application = getApplication();
                i10 = R.string.m6_monthly_report_june;
                break;
            case 6:
            case 15:
                application = getApplication();
                i10 = R.string.m6_monthly_report_july;
                break;
            case 7:
            case 16:
                application = getApplication();
                i10 = R.string.m6_monthly_report_august;
                break;
            case 8:
            case 17:
                application = getApplication();
                i10 = R.string.m6_monthly_report_september;
                break;
            case 18:
                application = getApplication();
                i10 = R.string.m6_monthly_report_october;
                break;
            case 19:
                application = getApplication();
                i10 = R.string.m6_monthly_report_november;
                break;
            case 20:
                application = getApplication();
                i10 = R.string.m6_monthly_report_december;
                break;
            default:
                return string;
        }
        return application.getString(i10);
    }

    private void C0(String str, boolean z10) {
        Iterator<TMPMessageBean> it2 = this.f74244e.F().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TMPMessageBean next = it2.next();
            if (next.getMessageId().equals(str)) {
                if (next.getKidRequestContent() != null) {
                    next.getKidRequestContent().setProcessed(true);
                    next.getKidRequestContent().setApproved(z10);
                }
            }
        }
        this.f74244e.m0(false);
    }

    private void F0(String str) {
        for (TMPMessageBean tMPMessageBean : new ArrayList(this.f74244e.F())) {
            if (tMPMessageBean != null && Objects.equals(tMPMessageBean.getMessageId(), str)) {
                tMPMessageBean.setHasRead(true);
                return;
            }
        }
    }

    private void H0(Activity activity, String str) {
        x2.b bVar = new x2.b(activity);
        bVar.n(str).B(R.string.common_ok, (DialogInterface.OnClickListener) null);
        bVar.a().show();
    }

    private String K(EnumTMPMessageType enumTMPMessageType) {
        switch (a.f74263a[enumTMPMessageType.ordinal()]) {
            case 1:
            case 19:
            case 20:
            case 28:
                return MessageType.FIRMWARE_UPDATE;
            case 2:
                return "app_update";
            case 3:
            case 4:
            case 5:
                return "report";
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 23:
                return MessageType.PARENTAL_CONTROLS;
            case 15:
                return "Deco.RenewalFail";
            case 16:
                return "abnormalLogin";
            case 18:
            case 24:
            case 25:
            case 26:
                return MessageType.SMART_HOME;
            case 21:
            case 22:
            case 27:
                return "network_security";
            case 29:
                return "network";
            case 30:
                return MessageType.USAGE_ALERT;
            case 31:
                return "SUBSCRIPTION_EXPIRED";
            case 32:
                return "camera_security";
            case 33:
                return MessageType.LOW_CONNECTION;
            case 34:
                return "iac";
            default:
                return MessageType.NEW_DEVICE;
        }
    }

    private String M(String str, String str2) {
        String str3;
        Iterator<ClientBean> it2 = this.f74247h.d0().iterator();
        while (true) {
            if (!it2.hasNext()) {
                str3 = "";
                break;
            }
            ClientBean next = it2.next();
            if (next.getMac().equals(str2)) {
                str3 = next.getName();
                break;
            }
        }
        return (!TextUtils.isEmpty(str3) || TextUtils.isEmpty(str)) ? str3 : str;
    }

    private String P(String str) {
        for (OwnerBean next : this.f74249j.F0()) {
            if (next.getOwnerId().equals(str)) {
                return next.getName();
            }
        }
        return "";
    }

    private String Q(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("-");
        if (split.length != 2) {
            return "";
        }
        Calendar L = jk.a.L();
        L.set(Integer.parseInt(split[0].substring(0, 4)), Integer.parseInt(split[0].substring(4, 6)) - 1, Integer.parseInt(split[0].substring(6)));
        Calendar calendar = (Calendar) L.clone();
        L.set(Integer.parseInt(split[1].substring(0, 4)), Integer.parseInt(split[1].substring(4, 6)) - 1, Integer.parseInt(split[1].substring(6)));
        Calendar calendar2 = (Calendar) L.clone();
        int i10 = calendar.get(1);
        int i11 = calendar2.get(1);
        int i12 = jk.a.L().get(1);
        String string = context.getString(R.string.homecare_report_date_with_dash);
        if (i10 != i11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.getResources().getStringArray(R.array.month_short)[calendar.get(2)]);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(calendar.get(5));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(i12 - 1);
            return String.format(string, new Object[]{sb2.toString(), context.getResources().getStringArray(R.array.month_short)[calendar2.get(2)] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + calendar2.get(5) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i12});
        } else if (i10 == i12) {
            return String.format(string, new Object[]{context.getResources().getStringArray(R.array.month_short)[calendar.get(2)] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + calendar.get(5), context.getResources().getStringArray(R.array.month_short)[calendar2.get(2)] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + calendar2.get(5)});
        } else {
            return String.format(string, new Object[]{context.getResources().getStringArray(R.array.month_short)[calendar.get(2)] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + calendar.get(5), context.getResources().getStringArray(R.array.month_short)[calendar2.get(2)] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + calendar2.get(5) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + (i12 - 1)});
        }
    }

    private boolean X() {
        return this.f60585c.m1();
    }

    private boolean e0(String str, String str2) {
        List<LatestFirmwareBean> z10 = this.f74251l.z();
        if (z10 == null) {
            return true;
        }
        for (LatestFirmwareBean next : z10) {
            if (Objects.equals(str, next.getDeviceModel()) && (Objects.equals(str2, next.getVersion()) || !next.isNeedToUpgrade())) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Map h0(boolean z10, Context context) throws Exception {
        if (z10) {
            List<MessageListItem> o10 = o(context);
            this.f74259t = o10;
            if (o10.size() > 1) {
                Collections.sort(this.f74259t);
            }
        }
        return r(context);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(Throwable th2) throws Exception {
        this.f74255p.n(new HashMap());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0() throws Exception {
        this.f74254o.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(boolean z10, String str, b bVar) throws Exception {
        this.f74256q.n(null);
        (z10 ? this.f74261v : this.f74262w).add(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(boolean z10, EnumTMPMessageType enumTMPMessageType, Context context, Integer num, String str, String str2, KidShieldResult kidShieldResult) throws Exception {
        boolean z11;
        String str3;
        SingleLiveEvent2<String> singleLiveEvent2;
        String str4;
        SingleLiveEvent2<String> singleLiveEvent22;
        EnumTMPMessageType enumTMPMessageType2 = enumTMPMessageType;
        Context context2 = context;
        String str5 = str2;
        if (kidShieldResult.getCode() == -16017) {
            if (EnumTMPMessageType.REQUEST_SCREEN_TIME.equals(enumTMPMessageType2)) {
                singleLiveEvent22 = this.f74256q;
                str4 = context2.getString(R.string.kid_shield_request_screen_time_approve_tip, new Object[]{context2.getString(R.string.family_care_min_plural, new Object[]{num.toString()}), str});
            } else {
                singleLiveEvent22 = this.f74256q;
                str4 = context2.getString(R.string.kid_shield_unlock_device_approve_tip, new Object[]{str});
            }
            singleLiveEvent22.n(str4);
            z11 = true;
        } else if (kidShieldResult.getCode() == -16022) {
            this.f74256q.n(context2.getString(R.string.kid_shield_request_screen_time_reject_tip));
            z11 = false;
        } else {
            z11 = z10;
        }
        this.f74261v.remove(str5);
        this.f74262w.remove(str5);
        if (kidShieldResult.getCode() == 0) {
            if (Boolean.TRUE.equals(Boolean.valueOf(z11))) {
                if (EnumTMPMessageType.REQUEST_SCREEN_TIME.equals(enumTMPMessageType2)) {
                    singleLiveEvent2 = this.f74256q;
                    str3 = context2.getString(R.string.kid_shield_request_screen_time_approve_tip, new Object[]{context2.getString(R.string.family_care_min_plural, new Object[]{num.toString()}), str});
                } else {
                    singleLiveEvent2 = this.f74256q;
                    str3 = context2.getString(R.string.kid_shield_unlock_device_approve_tip, new Object[]{str});
                }
            } else if (Boolean.FALSE.equals(Boolean.valueOf(z11))) {
                singleLiveEvent2 = this.f74256q;
                str3 = context2.getString(R.string.kid_shield_request_screen_time_reject_tip);
            }
            singleLiveEvent2.n(str3);
        }
        C0(str5, z11);
        E0(Collections.singletonList(str2));
        this.f74254o.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(String str, Context context, Throwable th2) throws Exception {
        this.f74261v.remove(str);
        this.f74262w.remove(str);
        this.f74256q.n(context.getString(R.string.common_failed));
    }

    private ClientBean n(String str) {
        ArrayList<ClientBean> arrayList = new ArrayList<>(this.f74247h.d0());
        if (arrayList.size() != 0) {
            for (ClientBean clientBean : arrayList) {
                if (clientBean.getMac().equals(str)) {
                    return clientBean;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(String str, boolean z10, b bVar) throws Exception {
        this.f74244e.o0(xd.a.e(str), z10, true);
        this.f74257r.n(new Pair(str, 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(String str, boolean z10) throws Exception {
        this.f74257r.n(new Pair(str, Integer.valueOf(z10 ? 1 : 2)));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x03f6, code lost:
        if (r1.isHasRead() == false) goto L_0x04c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x03fe, code lost:
        if (r1.getMessageType() != com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP) goto L_0x0422;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0404, code lost:
        if (r1.getAppVersionContentV2() == null) goto L_0x0422;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0416, code lost:
        if (r1.getAppVersionContentV2().getVersionCode() <= com.tplink.tpm5.base.e.s().o()) goto L_0x0422;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0420, code lost:
        if (r1.getAppVersionContentV2().getVersionName() != null) goto L_0x04c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0426, code lost:
        if (r1.getMessageType() != r4) goto L_0x0444;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x042c, code lost:
        if (r1.getLatestFirmwareContentV2() == null) goto L_0x0444;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0442, code lost:
        if (e0(r1.getLatestFirmwareContentV2().getDeviceModel(), r1.getLatestFirmwareContentV2().getVersion()) != false) goto L_0x04c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x044a, code lost:
        if (r1.getMessageType() == com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.REQUEST_SCREEN_TIME) goto L_0x0464;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0452, code lost:
        if (r1.getMessageType() == com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SKIP_TIME_CONTROL) goto L_0x0464;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x045a, code lost:
        if (r1.getMessageType() == com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.UNLOCK_TERMINAL) goto L_0x0464;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0462, code lost:
        if (r1.getMessageType() != com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RELIEVE_APP_LIMIT) goto L_0x048c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x046c, code lost:
        if (r1.getKidRequestContent().isProcessed() != false) goto L_0x048c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0484, code lost:
        if ((jk.a.J(jk.a.L(), -1).getTimeInMillis() / 1000) >= (r1.getTimestamp() / 1000)) goto L_0x048c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x048a, code lost:
        if (r1.isHasRead() == false) goto L_0x04c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0492, code lost:
        if (r1.getMessageType() != com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CLIENT_ACCESS_EVENT) goto L_0x04a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0498, code lost:
        if (r1.getClientAccessContent() == null) goto L_0x04a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x04a2, code lost:
        if (r1.getClientAccessContent().isProcessed() == false) goto L_0x04c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x04aa, code lost:
        if (r1.getMessageType() != com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL) goto L_0x000f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x04b0, code lost:
        if (r1.getHomeShieldProContent() == null) goto L_0x000f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x04c0, code lost:
        if (r11.f74253n.Z(r1.getHomeShieldProContent().getProductGroup()) != false) goto L_0x000f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x04c6, code lost:
        if (r1.isClosed() != false) goto L_0x000f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x04c8, code lost:
        r13.add(new com.tplink.tpm5.component.network.message.bean.MessageListItem(r2.getRecvTime(), r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0144, code lost:
        r2.setContent(r3);
        r2.setEntryContent(r3);
        r3 = r1.getKidRequestContent().getProfileName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x021f, code lost:
        r2.setOwnerName(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0310, code lost:
        r3 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0311, code lost:
        r2.setContent(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0314, code lost:
        r2.setEntryContent(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x035b, code lost:
        if (r1.getMessageType() != com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.EXTRA_TIME_EVENT) goto L_0x037f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0365, code lost:
        if (r1.getExtraTimeCloudContent().isProcessed() != false) goto L_0x037f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x037d, code lost:
        if (jk.a.J(jk.a.L(), -1).getTimeInMillis() < java.lang.Long.parseLong(r2.getRecvTime())) goto L_0x04c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0385, code lost:
        if (r1.getMessageType() != com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.WEBSITE_ACCESS_EVENT) goto L_0x03a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x038f, code lost:
        if (r1.getWebsiteAccessCloudContent().isProcessed() != false) goto L_0x03a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x03a7, code lost:
        if (jk.a.J(jk.a.L(), -1).getTimeInMillis() < java.lang.Long.parseLong(r2.getRecvTime())) goto L_0x04c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x03af, code lost:
        if (r1.getMessageType() != com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_WEEKLY) goto L_0x03ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x03c8, code lost:
        if (jk.a.J(jk.a.L(), -7).getTimeInMillis() < java.lang.Long.parseLong(r2.getRecvTime())) goto L_0x03f2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x03d0, code lost:
        if (r1.getMessageType() == com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V2) goto L_0x03da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x03d8, code lost:
        if (r1.getMessageType() != com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1) goto L_0x03f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x03f0, code lost:
        if (jk.a.K(jk.a.L(), -1).getTimeInMillis() >= java.lang.Long.parseLong(r2.getRecvTime())) goto L_0x03f8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void p(android.content.Context r12, java.util.List<com.tplink.tpm5.component.network.message.bean.MessageListItem> r13) {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            com.tplink.tpm5.component.network.message.repository.p r1 = r11.f74244e
            java.util.List r1 = r1.F()
            r0.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x000f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x04d6
            java.lang.Object r1 = r0.next()
            com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean r1 = (com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean) r1
            if (r1 != 0) goto L_0x001e
            goto L_0x000f
        L_0x001e:
            com.tplink.tpm5.component.network.message.bean.CenterMessage r2 = new com.tplink.tpm5.component.network.message.bean.CenterMessage
            r2.<init>()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE
            r5 = 0
            r6 = 1
            if (r3 != r4) goto L_0x002f
            r3 = r6
            goto L_0x0030
        L_0x002f:
            r3 = r5
        L_0x0030:
            java.lang.String r7 = r1.getMessageId()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto L_0x0042
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r7 = r1.getMessageType()
            if (r7 == 0) goto L_0x0042
            r7 = r6
            goto L_0x0043
        L_0x0042:
            r7 = r5
        L_0x0043:
            if (r7 != 0) goto L_0x0048
            if (r3 != 0) goto L_0x0048
            goto L_0x000f
        L_0x0048:
            java.lang.String r3 = r1.getMessageId()
            r2.setMessageId(r3)
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            r2.setMessageType(r3)
            long r7 = r1.getTimestamp()
            java.lang.String r3 = r11.L(r7)
            r2.setRecvTime(r3)
            boolean r3 = r1.isHasRead()
            r2.setHasRead(r3)
            int[] r3 = com.tplink.tpm5.component.network.message.viewmodel.k.a.f74263a
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r7 = r1.getMessageType()
            int r7 = r7.ordinal()
            r3 = r3[r7]
            r7 = 2131955064(0x7f130d78, float:1.9546645E38)
            r8 = 2131955071(0x7f130d7f, float:1.954666E38)
            r9 = 2
            java.lang.String r10 = ""
            switch(r3) {
                case 1: goto L_0x0343;
                case 2: goto L_0x0318;
                case 3: goto L_0x02e5;
                case 4: goto L_0x02ba;
                case 5: goto L_0x028a;
                case 6: goto L_0x0224;
                case 7: goto L_0x01dd;
                case 8: goto L_0x018b;
                case 9: goto L_0x018b;
                case 10: goto L_0x0154;
                case 11: goto L_0x012b;
                case 12: goto L_0x0111;
                case 13: goto L_0x00f7;
                case 14: goto L_0x0094;
                case 15: goto L_0x0082;
                default: goto L_0x0080;
            }
        L_0x0080:
            goto L_0x0354
        L_0x0082:
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeShieldProContent r3 = r1.getHomeShieldProContent()
            if (r3 == 0) goto L_0x0354
            r3 = 2131955049(0x7f130d69, float:1.9546614E38)
            java.lang.String r3 = r12.getString(r3)
            r2.setContent(r3)
            goto L_0x0314
        L_0x0094:
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r3 = r1.getClientAccessContent()
            if (r3 == 0) goto L_0x0354
            java.lang.Object[] r3 = new java.lang.Object[r6]
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r6 = r1.getClientAccessContent()
            java.lang.String r6 = r6.getMac()
            r3[r5] = r6
            r5 = 2131952210(0x7f130252, float:1.9540856E38)
            java.lang.String r3 = r12.getString(r5, r3)
            r2.setContent(r3)
            r2.setEntryContent(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r3 = r1.getClientAccessContent()
            java.lang.String r3 = r3.getMac()
            r2.setMac(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r3 = r1.getClientAccessContent()
            java.lang.String r3 = r3.getClientType()
            r2.setClientType(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r3 = r1.getClientAccessContent()
            boolean r3 = r3.isProcessed()
            r2.setProcessed(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r3 = r1.getClientAccessContent()
            boolean r3 = r3.isApproved()
            r2.setApproved(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r3 = r1.getClientAccessContent()
            boolean r3 = r3.isApproveLoading()
            r2.setApproveLoading(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r3 = r1.getClientAccessContent()
            boolean r3 = r3.isRejectLoading()
            r2.setRejectLoading(r3)
            goto L_0x0354
        L_0x00f7:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r3 = r1.getKidRequestContent()
            if (r3 == 0) goto L_0x0354
            java.lang.Object[] r3 = new java.lang.Object[r6]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r6 = r1.getKidRequestContent()
            java.lang.String r6 = r6.getProfileName()
            r3[r5] = r6
            r5 = 2131954606(0x7f130bae, float:1.9545716E38)
            java.lang.String r3 = r12.getString(r5, r3)
            goto L_0x0144
        L_0x0111:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r3 = r1.getKidRequestContent()
            if (r3 == 0) goto L_0x0354
            java.lang.Object[] r3 = new java.lang.Object[r6]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r6 = r1.getKidRequestContent()
            java.lang.String r6 = r6.getProfileName()
            r3[r5] = r6
            r5 = 2131954504(0x7f130b48, float:1.954551E38)
            java.lang.String r3 = r12.getString(r5, r3)
            goto L_0x0144
        L_0x012b:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r3 = r1.getKidRequestContent()
            if (r3 == 0) goto L_0x0354
            java.lang.Object[] r3 = new java.lang.Object[r6]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r6 = r1.getKidRequestContent()
            java.lang.String r6 = r6.getProfileName()
            r3[r5] = r6
            r5 = 2131954664(0x7f130be8, float:1.9545834E38)
            java.lang.String r3 = r12.getString(r5, r3)
        L_0x0144:
            r2.setContent(r3)
            r2.setEntryContent(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r3 = r1.getKidRequestContent()
            java.lang.String r3 = r3.getProfileName()
            goto L_0x021f
        L_0x0154:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r3 = r1.getKidRequestContent()
            if (r3 == 0) goto L_0x0354
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r3 = r1.getKidRequestContent()
            java.lang.String r3 = r3.getTimeControlModule()
            java.lang.String r7 = "bedTime"
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L_0x016e
            r3 = 2131953859(0x7f1308c3, float:1.95442E38)
            goto L_0x0171
        L_0x016e:
            r3 = 2131953887(0x7f1308df, float:1.9544258E38)
        L_0x0171:
            java.lang.String r3 = r12.getString(r3)
            java.lang.Object[] r7 = new java.lang.Object[r9]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r1.getKidRequestContent()
            java.lang.String r8 = r8.getProfileName()
            r7[r5] = r8
            r7[r6] = r3
            r3 = 2131954638(0x7f130bce, float:1.954578E38)
            java.lang.String r3 = r12.getString(r3, r7)
            goto L_0x0144
        L_0x018b:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r3 = r1.getKidRequestContent()
            if (r3 == 0) goto L_0x0354
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r3 = r1.getKidRequestContent()
            java.lang.Integer r3 = r3.getAdjustTime()
            int r3 = r3.intValue()
            java.lang.Object[] r7 = new java.lang.Object[r9]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r1.getKidRequestContent()
            java.lang.String r8 = r8.getProfileName()
            r7[r5] = r8
            if (r3 != r6) goto L_0x01af
            r8 = 2131953818(0x7f13089a, float:1.9544118E38)
            goto L_0x01b2
        L_0x01af:
            r8 = 2131953819(0x7f13089b, float:1.954412E38)
        L_0x01b2:
            java.lang.Object[] r9 = new java.lang.Object[r6]
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            r9[r5] = r10
            java.lang.String r5 = r12.getString(r8, r9)
            r7[r6] = r5
            r5 = 2131954590(0x7f130b9e, float:1.9545684E38)
            java.lang.String r5 = r12.getString(r5, r7)
            r2.setContent(r5)
            r2.setEntryContent(r5)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r5 = r1.getKidRequestContent()
            java.lang.String r5 = r5.getProfileName()
            r2.setOwnerName(r5)
            r2.setExtraTime(r3)
            goto L_0x0354
        L_0x01dd:
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r3 = r1.getExtraTimeCloudContent()
            if (r3 == 0) goto L_0x0354
            java.lang.Object[] r3 = new java.lang.Object[r6]
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r7 = r1.getExtraTimeCloudContent()
            java.lang.String r7 = r7.getOwnerName()
            r3[r5] = r7
            r7 = 2131955044(0x7f130d64, float:1.9546604E38)
            java.lang.String r3 = r12.getString(r7, r3)
            r2.setContent(r3)
            java.lang.Object[] r3 = new java.lang.Object[r6]
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r6 = r1.getExtraTimeCloudContent()
            java.lang.String r6 = r6.getOwnerName()
            r3[r5] = r6
            java.lang.String r3 = r12.getString(r7, r3)
            r2.setEntryContent(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r3 = r1.getExtraTimeCloudContent()
            java.lang.String r3 = r3.getOwnerId()
            r2.setOwnerId(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r3 = r1.getExtraTimeCloudContent()
            java.lang.String r3 = r3.getOwnerName()
        L_0x021f:
            r2.setOwnerName(r3)
            goto L_0x0354
        L_0x0224:
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r3 = r1.getWebsiteAccessCloudContent()
            if (r3 == 0) goto L_0x0354
            java.lang.Object[] r3 = new java.lang.Object[r9]
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r7 = r1.getWebsiteAccessCloudContent()
            java.lang.String r7 = r7.getOwnerName()
            r3[r5] = r7
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r7 = r1.getWebsiteAccessCloudContent()
            java.lang.String r7 = r7.getWebsite()
            r3[r6] = r7
            r7 = 2131955045(0x7f130d65, float:1.9546606E38)
            java.lang.String r3 = r12.getString(r7, r3)
            r2.setContent(r3)
            java.lang.Object[] r3 = new java.lang.Object[r9]
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r8 = r1.getWebsiteAccessCloudContent()
            java.lang.String r8 = r8.getOwnerName()
            r3[r5] = r8
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r5 = r1.getWebsiteAccessCloudContent()
            java.lang.String r5 = r5.getWebsite()
            r3[r6] = r5
            java.lang.String r3 = r12.getString(r7, r3)
            r2.setEntryContent(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r3 = r1.getWebsiteAccessCloudContent()
            java.lang.String r3 = r3.getOwnerId()
            r2.setOwnerId(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r3 = r1.getWebsiteAccessCloudContent()
            java.lang.String r3 = r3.getOwnerName()
            r2.setOwnerName(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r3 = r1.getWebsiteAccessCloudContent()
            java.lang.String r3 = r3.getWebsite()
            r2.setWebsite(r3)
            goto L_0x0354
        L_0x028a:
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportWeeklyContent r3 = r1.getNewReportWeeklyContent()
            if (r3 == 0) goto L_0x0354
            java.lang.Object[] r3 = new java.lang.Object[r6]
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportWeeklyContent r6 = r1.getNewReportWeeklyContent()
            java.lang.String r6 = r6.getDateRange()
            java.lang.String r6 = r11.Q(r12, r6)
            r3[r5] = r6
            r5 = 2131955054(0x7f130d6e, float:1.9546625E38)
            java.lang.String r3 = r12.getString(r5, r3)
            r2.setContent(r3)
            r2.setEntryContent(r3)
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportWeeklyContent r3 = r1.getNewReportWeeklyContent()
            java.lang.String r3 = r3.getDateRange()
            r2.setReportWeeklyRange(r3)
            goto L_0x0354
        L_0x02ba:
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportContentV2 r3 = r1.getNewReportContentV2()
            if (r3 == 0) goto L_0x0310
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportContentV2 r3 = r1.getNewReportContentV2()
            java.lang.Object[] r9 = new java.lang.Object[r6]
            java.lang.String r10 = r3.getMonth()
            java.lang.String r10 = r11.C(r10)
            r9[r5] = r10
            java.lang.String r10 = r12.getString(r8, r9)
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r3 = r3.getMonth()
            java.lang.String r3 = r11.C(r3)
            r6[r5] = r3
            java.lang.String r3 = r12.getString(r7, r6)
            goto L_0x0311
        L_0x02e5:
            com.tplink.tpm5.component.network.message.repository.bo.content.MonthReportBeanV2 r3 = r1.getMonthReportV1Bean()
            if (r3 == 0) goto L_0x0310
            com.tplink.tpm5.component.network.message.repository.bo.content.MonthReportBeanV2 r3 = r1.getMonthReportV1Bean()
            java.lang.Object[] r9 = new java.lang.Object[r6]
            java.lang.String r10 = r3.getMonth()
            java.lang.String r10 = r11.C(r10)
            r9[r5] = r10
            java.lang.String r10 = r12.getString(r8, r9)
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r3 = r3.getMonth()
            java.lang.String r3 = r11.C(r3)
            r6[r5] = r3
            java.lang.String r3 = r12.getString(r7, r6)
            goto L_0x0311
        L_0x0310:
            r3 = r10
        L_0x0311:
            r2.setContent(r10)
        L_0x0314:
            r2.setEntryContent(r3)
            goto L_0x0354
        L_0x0318:
            com.tplink.tpm5.component.network.message.repository.bo.content.AppVersionContentV2 r3 = r1.getAppVersionContentV2()
            if (r3 == 0) goto L_0x033c
            java.lang.String r7 = r3.getVersionName()
            if (r7 != 0) goto L_0x032c
            r3 = 2131953578(0x7f1307aa, float:1.954363E38)
            java.lang.String r3 = r12.getString(r3)
            goto L_0x033b
        L_0x032c:
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r3 = r3.getVersionName()
            r6[r5] = r3
            r3 = 2131953574(0x7f1307a6, float:1.9543623E38)
            java.lang.String r3 = r12.getString(r3, r6)
        L_0x033b:
            r10 = r3
        L_0x033c:
            r2.setContent(r10)
            r2.setEntryContent(r10)
            goto L_0x0354
        L_0x0343:
            r3 = 2131954796(0x7f130c6c, float:1.9546101E38)
            java.lang.String r5 = r12.getString(r3)
            r2.setEntryContent(r5)
            java.lang.String r3 = r12.getString(r3)
            r2.setContent(r3)
        L_0x0354:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r5 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.EXTRA_TIME_EVENT
            r6 = -1
            if (r3 != r5) goto L_0x037f
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r3 = r1.getExtraTimeCloudContent()
            boolean r3 = r3.isProcessed()
            if (r3 != 0) goto L_0x037f
            java.util.Calendar r3 = jk.a.L()
            java.util.Calendar r3 = jk.a.J(r3, r6)
            long r7 = r3.getTimeInMillis()
            java.lang.String r3 = r2.getRecvTime()
            long r9 = java.lang.Long.parseLong(r3)
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 < 0) goto L_0x04c2
        L_0x037f:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r5 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.WEBSITE_ACCESS_EVENT
            if (r3 != r5) goto L_0x03a9
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r3 = r1.getWebsiteAccessCloudContent()
            boolean r3 = r3.isProcessed()
            if (r3 != 0) goto L_0x03a9
            java.util.Calendar r3 = jk.a.L()
            java.util.Calendar r3 = jk.a.J(r3, r6)
            long r7 = r3.getTimeInMillis()
            java.lang.String r3 = r2.getRecvTime()
            long r9 = java.lang.Long.parseLong(r3)
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 < 0) goto L_0x04c2
        L_0x03a9:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r5 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_WEEKLY
            if (r3 != r5) goto L_0x03ca
            java.util.Calendar r3 = jk.a.L()
            r5 = -7
            java.util.Calendar r3 = jk.a.J(r3, r5)
            long r7 = r3.getTimeInMillis()
            java.lang.String r3 = r2.getRecvTime()
            long r9 = java.lang.Long.parseLong(r3)
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 < 0) goto L_0x03f2
        L_0x03ca:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r5 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V2
            if (r3 == r5) goto L_0x03da
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r5 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_REPORT_V1
            if (r3 != r5) goto L_0x03f8
        L_0x03da:
            java.util.Calendar r3 = jk.a.L()
            java.util.Calendar r3 = jk.a.K(r3, r6)
            long r7 = r3.getTimeInMillis()
            java.lang.String r3 = r2.getRecvTime()
            long r9 = java.lang.Long.parseLong(r3)
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 >= 0) goto L_0x03f8
        L_0x03f2:
            boolean r3 = r1.isHasRead()
            if (r3 == 0) goto L_0x04c2
        L_0x03f8:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r5 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_APP
            if (r3 != r5) goto L_0x0422
            com.tplink.tpm5.component.network.message.repository.bo.content.AppVersionContentV2 r3 = r1.getAppVersionContentV2()
            if (r3 == 0) goto L_0x0422
            com.tplink.tpm5.component.network.message.repository.bo.content.AppVersionContentV2 r3 = r1.getAppVersionContentV2()
            int r3 = r3.getVersionCode()
            com.tplink.tpm5.base.e r5 = com.tplink.tpm5.base.e.s()
            int r5 = r5.o()
            if (r3 <= r5) goto L_0x0422
            com.tplink.tpm5.component.network.message.repository.bo.content.AppVersionContentV2 r3 = r1.getAppVersionContentV2()
            java.lang.String r3 = r3.getVersionName()
            if (r3 != 0) goto L_0x04c2
        L_0x0422:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            if (r3 != r4) goto L_0x0444
            com.tplink.tpm5.component.network.message.repository.bo.content.LatestFirmwareContentV2 r3 = r1.getLatestFirmwareContentV2()
            if (r3 == 0) goto L_0x0444
            com.tplink.tpm5.component.network.message.repository.bo.content.LatestFirmwareContentV2 r3 = r1.getLatestFirmwareContentV2()
            java.lang.String r3 = r3.getDeviceModel()
            com.tplink.tpm5.component.network.message.repository.bo.content.LatestFirmwareContentV2 r4 = r1.getLatestFirmwareContentV2()
            java.lang.String r4 = r4.getVersion()
            boolean r3 = r11.e0(r3, r4)
            if (r3 != 0) goto L_0x04c2
        L_0x0444:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.REQUEST_SCREEN_TIME
            if (r3 == r4) goto L_0x0464
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.SKIP_TIME_CONTROL
            if (r3 == r4) goto L_0x0464
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.UNLOCK_TERMINAL
            if (r3 == r4) goto L_0x0464
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RELIEVE_APP_LIMIT
            if (r3 != r4) goto L_0x048c
        L_0x0464:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r3 = r1.getKidRequestContent()
            boolean r3 = r3.isProcessed()
            if (r3 != 0) goto L_0x048c
            java.util.Calendar r3 = jk.a.L()
            java.util.Calendar r3 = jk.a.J(r3, r6)
            long r3 = r3.getTimeInMillis()
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r5
            long r7 = r1.getTimestamp()
            long r7 = r7 / r5
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 >= 0) goto L_0x048c
            boolean r3 = r1.isHasRead()
            if (r3 == 0) goto L_0x04c2
        L_0x048c:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.CLIENT_ACCESS_EVENT
            if (r3 != r4) goto L_0x04a4
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r3 = r1.getClientAccessContent()
            if (r3 == 0) goto L_0x04a4
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r3 = r1.getClientAccessContent()
            boolean r3 = r3.isProcessed()
            if (r3 == 0) goto L_0x04c2
        L_0x04a4:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r3 = r1.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.RENEWAL_FAIL
            if (r3 != r4) goto L_0x000f
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeShieldProContent r3 = r1.getHomeShieldProContent()
            if (r3 == 0) goto L_0x000f
            com.tplink.apps.network.cloud.nbu.repo.subscription.n r3 = r11.f74253n
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeShieldProContent r4 = r1.getHomeShieldProContent()
            java.lang.String r4 = r4.getProductGroup()
            boolean r3 = r3.Z(r4)
            if (r3 != 0) goto L_0x000f
        L_0x04c2:
            boolean r1 = r1.isClosed()
            if (r1 != 0) goto L_0x000f
            com.tplink.tpm5.component.network.message.bean.MessageListItem r1 = new com.tplink.tpm5.component.network.message.bean.MessageListItem
            java.lang.String r3 = r2.getRecvTime()
            r1.<init>((java.lang.String) r3, (com.tplink.tpm5.component.network.message.bean.CenterMessage) r2)
            r13.add(r1)
            goto L_0x000f
        L_0x04d6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.viewmodel.k.p(android.content.Context, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(String str, Throwable th2) throws Exception {
        this.f74257r.n(new Pair(str, 3));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x039d, code lost:
        if (android.text.TextUtils.isEmpty(r8) == false) goto L_0x08d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x04a7, code lost:
        r7.setContent(r1.getString(r8));
        r8 = r1.getString(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x04b2, code lost:
        r7.setEntryContent(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x05aa, code lost:
        r8 = r1.getString(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x0648, code lost:
        r7.setContent(r8);
        r7.setEntryContent(r8);
        r7.setOwnerName(r4.getKidRequestContent().getProfileName());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x0685, code lost:
        r7.setProcessed(r4.getKidRequestContent().isProcessed());
        r8 = r4.getKidRequestContent().isApproved();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x081d, code lost:
        r7.setApproved(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x08a8, code lost:
        r8 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x08a9, code lost:
        r7.setContent(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x08d1, code lost:
        r15 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x08d2, code lost:
        r7.setContent(r15);
        r7.setEntryContent(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x08e7, code lost:
        r7.setContent(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01cc, code lost:
        r7.setContent(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0280, code lost:
        r15 = r1.getString(r8);
     */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x0913  */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x091f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Map<java.lang.String, java.util.ArrayList<com.tplink.tpm5.component.network.message.bean.MessageListItem>> r(android.content.Context r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            java.util.HashMap r2 = new java.util.HashMap
            r3 = 16
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            com.tplink.tpm5.component.network.message.repository.p r5 = r0.f74244e
            java.util.List r5 = r5.F()
            r4.<init>(r5)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>(r3)
            boolean r3 = android.text.format.DateFormat.is24HourFormat(r18)
            java.text.SimpleDateFormat r6 = new java.text.SimpleDateFormat
            if (r3 == 0) goto L_0x0026
            java.lang.String r3 = "HH:mm:ss"
            goto L_0x0028
        L_0x0026:
            java.lang.String r3 = "hh:mm:ss"
        L_0x0028:
            java.util.Locale r7 = java.util.Locale.getDefault()
            r6.<init>(r3, r7)
            java.util.Iterator r3 = r4.iterator()
        L_0x0033:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x092d
            java.lang.Object r4 = r3.next()
            com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean r4 = (com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean) r4
            if (r4 != 0) goto L_0x0042
            goto L_0x0033
        L_0x0042:
            com.tplink.tpm5.component.network.message.bean.CenterMessage r7 = new com.tplink.tpm5.component.network.message.bean.CenterMessage
            r7.<init>()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r8 = r4.getMessageType()
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r9 = com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType.NEW_FIRMWARE
            r10 = 0
            r11 = 1
            if (r8 != r9) goto L_0x0053
            r8 = r11
            goto L_0x0054
        L_0x0053:
            r8 = r10
        L_0x0054:
            java.lang.String r9 = r4.getMessageId()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto L_0x0066
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r9 = r4.getMessageType()
            if (r9 == 0) goto L_0x0066
            r9 = r11
            goto L_0x0067
        L_0x0066:
            r9 = r10
        L_0x0067:
            if (r9 != 0) goto L_0x006c
            if (r8 != 0) goto L_0x006c
            goto L_0x0033
        L_0x006c:
            java.lang.String r8 = r4.getMessageId()
            r7.setMessageId(r8)
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r8 = r4.getMessageType()
            r7.setMessageType(r8)
            long r8 = r4.getTimestamp()
            java.lang.String r8 = r0.L(r8)
            r7.setRecvTime(r8)
            boolean r8 = r4.isHasRead()
            r7.setHasRead(r8)
            int[] r8 = com.tplink.tpm5.component.network.message.viewmodel.k.a.f74263a
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r9 = r4.getMessageType()
            int r9 = r9.ordinal()
            r8 = r8[r9]
            java.lang.String r9 = "custom"
            r12 = 2131955064(0x7f130d78, float:1.9546645E38)
            r13 = 2131955071(0x7f130d7f, float:1.954666E38)
            r14 = 2
            java.lang.String r15 = ""
            switch(r8) {
                case 1: goto L_0x08d9;
                case 2: goto L_0x08ae;
                case 3: goto L_0x087d;
                case 4: goto L_0x0852;
                case 5: goto L_0x0822;
                case 6: goto L_0x07a6;
                case 7: goto L_0x073e;
                case 8: goto L_0x06ea;
                case 9: goto L_0x06ea;
                case 10: goto L_0x069a;
                case 11: goto L_0x065b;
                case 12: goto L_0x062f;
                case 13: goto L_0x0615;
                case 14: goto L_0x05b0;
                case 15: goto L_0x05a1;
                case 16: goto L_0x055a;
                case 17: goto L_0x04ce;
                case 18: goto L_0x04b7;
                case 19: goto L_0x04a4;
                case 20: goto L_0x04a0;
                case 21: goto L_0x049c;
                case 22: goto L_0x0453;
                case 23: goto L_0x0411;
                case 24: goto L_0x03a1;
                case 25: goto L_0x02ea;
                case 26: goto L_0x02c0;
                case 27: goto L_0x0286;
                case 28: goto L_0x026d;
                case 29: goto L_0x021c;
                case 30: goto L_0x01d1;
                case 31: goto L_0x01b9;
                case 32: goto L_0x0117;
                case 33: goto L_0x00c4;
                case 34: goto L_0x00a8;
                default: goto L_0x00a6;
            }
        L_0x00a6:
            goto L_0x08ea
        L_0x00a8:
            com.tplink.tpm5.component.network.message.repository.bo.content.IacMessageContent r8 = r4.getIacMessageContent()
            if (r8 != 0) goto L_0x00af
            goto L_0x0033
        L_0x00af:
            com.tplink.tpm5.component.network.message.repository.bo.content.IacMessageContent r8 = r4.getIacMessageContent()
            java.lang.String r8 = r8.getContent()
            com.tplink.tpm5.component.network.message.repository.bo.content.IacMessageContent r9 = r4.getIacMessageContent()
            java.lang.String r9 = r9.getTaskId()
            r7.setTaskId(r9)
            goto L_0x01cc
        L_0x00c4:
            com.tplink.tpm5.component.network.message.repository.bo.content.LowConnectionContent r8 = r4.getLowConnectionContent()
            if (r8 == 0) goto L_0x08ea
            com.tplink.tpm5.component.network.message.repository.bo.content.LowConnectionContent r8 = r4.getLowConnectionContent()
            int r8 = r8.getDeviceNumber()
            if (r8 <= r11) goto L_0x00e5
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9[r10] = r8
            r8 = 2131954383(0x7f130acf, float:1.9545264E38)
            java.lang.String r8 = r1.getString(r8, r9)
            goto L_0x01cc
        L_0x00e5:
            if (r8 != r11) goto L_0x08ea
            com.tplink.tpm5.component.network.message.repository.bo.content.LowConnectionContent r8 = r4.getLowConnectionContent()
            java.lang.String r8 = r8.getNickname()
            boolean r9 = r9.equals(r8)
            if (r9 == 0) goto L_0x0106
            com.tplink.tpm5.component.network.message.repository.bo.content.LowConnectionContent r8 = r4.getLowConnectionContent()
            java.lang.String r8 = r8.getCustomNickname()
            java.lang.String r8 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType.getCustomNicknameWithoutMagic(r8)
            if (r8 != 0) goto L_0x0104
            goto L_0x010a
        L_0x0104:
            r15 = r8
            goto L_0x010a
        L_0x0106:
            java.lang.String r15 = vj.a.a(r1, r8)
        L_0x010a:
            java.lang.Object[] r8 = new java.lang.Object[r11]
            r8[r10] = r15
            r9 = 2131954400(0x7f130ae0, float:1.9545298E38)
            java.lang.String r8 = r1.getString(r9, r8)
            goto L_0x01cc
        L_0x0117:
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent r8 = r4.getCameraSecurityContent()
            if (r8 == 0) goto L_0x0033
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent r8 = r4.getCameraSecurityContent()
            java.util.List r8 = r8.getCameraList()
            if (r8 == 0) goto L_0x0033
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent r8 = r4.getCameraSecurityContent()
            java.util.List r8 = r8.getCameraList()
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L_0x0033
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent r8 = r4.getCameraSecurityContent()
            java.lang.String r8 = r8.getCameraStatus()
            if (r8 != 0) goto L_0x0141
            goto L_0x0033
        L_0x0141:
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent r8 = r4.getCameraSecurityContent()
            java.util.List r8 = r8.getCameraList()
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent r9 = r4.getCameraSecurityContent()
            java.lang.String r9 = r9.getCameraStatus()
            java.lang.String r12 = "blocked"
            boolean r9 = r12.equals(r9)
            if (r9 == 0) goto L_0x0189
            int r9 = r8.size()
            if (r9 != r11) goto L_0x0175
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.Object r8 = r8.get(r10)
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent$CameraNotifyContent r8 = (com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent.CameraNotifyContent) r8
            java.lang.String r8 = r8.getAlias()
            r9[r10] = r8
            r8 = 2131952513(0x7f130381, float:1.954147E38)
            java.lang.String r8 = r1.getString(r8, r9)
            goto L_0x01cc
        L_0x0175:
            java.lang.Object[] r9 = new java.lang.Object[r11]
            int r8 = r8.size()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9[r10] = r8
            r8 = 2131952495(0x7f13036f, float:1.9541434E38)
            java.lang.String r8 = r1.getString(r8, r9)
            goto L_0x01cc
        L_0x0189:
            int r9 = r8.size()
            if (r9 != r11) goto L_0x01a5
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.Object r8 = r8.get(r10)
            com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent$CameraNotifyContent r8 = (com.tplink.tpm5.component.network.message.repository.bo.content.CameraSecurityContent.CameraNotifyContent) r8
            java.lang.String r8 = r8.getAlias()
            r9[r10] = r8
            r8 = 2131952514(0x7f130382, float:1.9541473E38)
            java.lang.String r8 = r1.getString(r8, r9)
            goto L_0x01cc
        L_0x01a5:
            java.lang.Object[] r9 = new java.lang.Object[r11]
            int r8 = r8.size()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9[r10] = r8
            r8 = 2131952492(0x7f13036c, float:1.9541428E38)
            java.lang.String r8 = r1.getString(r8, r9)
            goto L_0x01cc
        L_0x01b9:
            java.lang.Object[] r8 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.SubscriptionMsgContent r9 = r4.getSubscriptionMsgBean()
            java.lang.String r9 = r9.getProductGroup()
            r8[r10] = r9
            r9 = 2131955051(0x7f130d6b, float:1.9546619E38)
            java.lang.String r8 = r1.getString(r9, r8)
        L_0x01cc:
            r7.setContent(r8)
            goto L_0x04b2
        L_0x01d1:
            com.tplink.tpm5.component.network.message.repository.bo.content.UsageAlertContent r8 = r4.getUsageAlertContent()
            if (r8 != 0) goto L_0x01d9
            goto L_0x0033
        L_0x01d9:
            java.lang.Object[] r8 = new java.lang.Object[r11]
            java.lang.Object[] r9 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.UsageAlertContent r12 = r4.getUsageAlertContent()
            int r12 = r12.getThreshold()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r9[r10] = r12
            r12 = 2131953215(0x7f13063f, float:1.9542895E38)
            java.lang.String r9 = r1.getString(r12, r9)
            r8[r10] = r9
            r9 = 2131951853(0x7f1300ed, float:1.9540132E38)
            java.lang.String r8 = r1.getString(r9, r8)
            r7.setContent(r8)
            java.lang.Object[] r8 = new java.lang.Object[r11]
            java.lang.Object[] r11 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.UsageAlertContent r13 = r4.getUsageAlertContent()
            int r13 = r13.getThreshold()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r11[r10] = r13
            java.lang.String r11 = r1.getString(r12, r11)
            r8[r10] = r11
            java.lang.String r8 = r1.getString(r9, r8)
            goto L_0x04b2
        L_0x021c:
            com.tplink.tpm5.component.network.message.repository.bo.content.BackupAlertContent r8 = r4.getBackupAlertContent()
            if (r8 != 0) goto L_0x0224
            goto L_0x0033
        L_0x0224:
            com.tplink.tpm5.component.network.message.repository.bo.content.BackupAlertContent r8 = r4.getBackupAlertContent()
            boolean r9 = r8.isBackupOnline()
            if (r9 == 0) goto L_0x0268
            com.tplink.tpm5.component.network.message.repository.bo.content.BackupAlertContent$EnumBackupType r9 = r8.getType()
            com.tplink.tpm5.component.network.message.repository.bo.content.BackupAlertContent$EnumBackupType r12 = com.tplink.tpm5.component.network.message.repository.bo.content.BackupAlertContent.EnumBackupType.HOTSPOT
            if (r9 != r12) goto L_0x023b
            r8 = 2131954335(0x7f130a9f, float:1.9545166E38)
            goto L_0x05aa
        L_0x023b:
            com.tplink.tpm5.component.network.message.repository.bo.content.BackupAlertContent$EnumBackupType r8 = r8.getType()
            com.tplink.tpm5.component.network.message.repository.bo.content.BackupAlertContent$EnumBackupType r9 = com.tplink.tpm5.component.network.message.repository.bo.content.BackupAlertContent.EnumBackupType.NR
            r12 = 2131952281(0x7f130299, float:1.9541E38)
            if (r8 != r9) goto L_0x0257
            java.lang.Object[] r8 = new java.lang.Object[r11]
            r9 = 2131953013(0x7f130575, float:1.9542485E38)
            java.lang.String r9 = r1.getString(r9)
            r8[r10] = r9
            java.lang.String r8 = r1.getString(r12, r8)
            goto L_0x01cc
        L_0x0257:
            java.lang.Object[] r8 = new java.lang.Object[r11]
            r9 = 2131953011(0x7f130573, float:1.954248E38)
            java.lang.String r9 = r1.getString(r9)
            r8[r10] = r9
            java.lang.String r8 = r1.getString(r12, r8)
            goto L_0x01cc
        L_0x0268:
            r8 = 2131952287(0x7f13029f, float:1.9541012E38)
            goto L_0x05aa
        L_0x026d:
            com.tplink.tpm5.component.network.message.repository.bo.content.AutoUpdateContent r8 = r4.getAutoUpdateContent()
            if (r8 == 0) goto L_0x08d2
            boolean r8 = r8.isSuccess()
            if (r8 == 0) goto L_0x027d
            r8 = 2131954087(0x7f1309a7, float:1.9544663E38)
            goto L_0x0280
        L_0x027d:
            r8 = 2131954081(0x7f1309a1, float:1.9544651E38)
        L_0x0280:
            java.lang.String r15 = r1.getString(r8)
            goto L_0x08d2
        L_0x0286:
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeCareCloudContent r8 = r4.getHomeCareCloudContent()
            if (r8 == 0) goto L_0x0033
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeCareCloudContent r8 = r4.getHomeCareCloudContent()
            java.lang.String r8 = r8.getAttackType()
            if (r8 != 0) goto L_0x0298
            goto L_0x0033
        L_0x0298:
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeCareCloudContent r8 = r4.getHomeCareCloudContent()
            java.lang.String r8 = r8.getAttackType()
            r7.setAttackType(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeCareCloudContent r8 = r4.getHomeCareCloudContent()
            java.lang.String r8 = r8.getAttackType()
            java.lang.String r8 = r0.y0(r1, r8)
            r7.setContent(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeCareCloudContent r8 = r4.getHomeCareCloudContent()
            java.lang.String r8 = r8.getAttackType()
            java.lang.String r8 = r0.y0(r1, r8)
            goto L_0x04b2
        L_0x02c0:
            com.tplink.tpm5.component.network.message.repository.bo.content.CoordinatorResetContentV2 r8 = r4.getCoordinatorResetContentV2()
            if (r8 == 0) goto L_0x08d2
            com.tplink.tpm5.component.network.message.repository.bo.content.CoordinatorResetContentV2 r8 = r4.getCoordinatorResetContentV2()
            java.lang.String r12 = r8.getNickname()
            boolean r9 = r12.equals(r9)
            if (r9 == 0) goto L_0x02d9
            java.lang.String r8 = r8.getCustomNickname()
            goto L_0x02dd
        L_0x02d9:
            java.lang.String r8 = r8.getNickname()
        L_0x02dd:
            java.lang.Object[] r9 = new java.lang.Object[r11]
            r9[r10] = r8
            r8 = 2131954836(0x7f130c94, float:1.9546182E38)
            java.lang.String r15 = r1.getString(r8, r9)
            goto L_0x08d2
        L_0x02ea:
            com.tplink.tpm5.component.network.message.repository.bo.content.AutoInfantLoopContentV2 r8 = r4.getAutoInfantLoopContentV2()
            if (r8 == 0) goto L_0x08d2
            com.tplink.tpm5.component.network.message.repository.bo.content.AutoInfantLoopContentV2 r8 = r4.getAutoInfantLoopContentV2()
            java.util.List r8 = r8.getExecutedTaskList()
            int r9 = r8.size()
            if (r9 <= 0) goto L_0x08d2
            int r9 = r8.size()
            if (r9 != r11) goto L_0x031b
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.Object r8 = r8.get(r10)
            com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2 r8 = (com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2) r8
            java.lang.String r8 = r8.getTaskName()
            r9[r10] = r8
            r8 = 2131954832(0x7f130c90, float:1.9546174E38)
            java.lang.String r8 = r1.getString(r8, r9)
            goto L_0x0399
        L_0x031b:
            int r9 = r8.size()
            r12 = 2131954834(0x7f130c92, float:1.9546178E38)
            if (r9 != r14) goto L_0x0343
            java.lang.Object[] r9 = new java.lang.Object[r14]
            java.lang.Object r13 = r8.get(r10)
            com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2 r13 = (com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2) r13
            java.lang.String r13 = r13.getTaskName()
            r9[r10] = r13
            java.lang.Object r8 = r8.get(r11)
            com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2 r8 = (com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2) r8
            java.lang.String r8 = r8.getTaskName()
            r9[r11] = r8
            java.lang.String r8 = r1.getString(r12, r9)
            goto L_0x0399
        L_0x0343:
            r8.size()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.Object r13 = r8.get(r10)
            com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2 r13 = (com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2) r13
            java.lang.String r13 = r13.getTaskName()
            r9.append(r13)
            r13 = r11
        L_0x0359:
            int r16 = r8.size()
            int r12 = r16 + -1
            if (r13 >= r12) goto L_0x0379
            java.lang.String r12 = ","
            r9.append(r12)
            java.lang.Object r12 = r8.get(r13)
            com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2 r12 = (com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2) r12
            java.lang.String r12 = r12.getTaskName()
            r9.append(r12)
            int r13 = r13 + 1
            r12 = 2131954834(0x7f130c92, float:1.9546178E38)
            goto L_0x0359
        L_0x0379:
            java.lang.Object[] r12 = new java.lang.Object[r14]
            java.lang.String r9 = r9.toString()
            r12[r10] = r9
            int r9 = r8.size()
            int r9 = r9 - r11
            java.lang.Object r8 = r8.get(r9)
            com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2 r8 = (com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2) r8
            java.lang.String r8 = r8.getTaskName()
            r12[r11] = r8
            r8 = 2131954834(0x7f130c92, float:1.9546178E38)
            java.lang.String r8 = r1.getString(r8, r12)
        L_0x0399:
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 != 0) goto L_0x08d2
            goto L_0x08d1
        L_0x03a1:
            com.tplink.tpm5.component.network.message.repository.bo.content.IotClientAlertContentV2 r8 = r4.getIotClientAlertContentV2()
            if (r8 == 0) goto L_0x08d2
            com.tplink.tpm5.component.network.message.repository.bo.content.IotClientAlertContentV2 r8 = r4.getIotClientAlertContentV2()
            java.lang.String r9 = r8.getIotClientId()
            java.lang.String r9 = r0.A(r9)
            boolean r12 = android.text.TextUtils.isEmpty(r9)
            if (r12 == 0) goto L_0x03bd
            java.lang.String r9 = r8.getName()
        L_0x03bd:
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r12 = r8.getAlertType()
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r13 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.LOW_BATTERY
            if (r12 != r13) goto L_0x03d2
            java.lang.Object[] r8 = new java.lang.Object[r11]
            r8[r10] = r9
            r9 = 2131954840(0x7f130c98, float:1.954619E38)
            java.lang.String r15 = r1.getString(r9, r8)
            goto L_0x08d2
        L_0x03d2:
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r12 = r8.getAlertType()
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r13 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.SMOKE
            if (r12 != r13) goto L_0x03e7
            java.lang.Object[] r8 = new java.lang.Object[r11]
            r8[r10] = r9
            r9 = 2131954841(0x7f130c99, float:1.9546193E38)
            java.lang.String r15 = r1.getString(r9, r8)
            goto L_0x08d2
        L_0x03e7:
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r12 = r8.getAlertType()
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r13 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.CO
            if (r12 != r13) goto L_0x03fc
            java.lang.Object[] r8 = new java.lang.Object[r11]
            r8[r10] = r9
            r9 = 2131954839(0x7f130c97, float:1.9546189E38)
            java.lang.String r15 = r1.getString(r9, r8)
            goto L_0x08d2
        L_0x03fc:
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r8 = r8.getAlertType()
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r12 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.WATER_LEAK
            if (r8 != r12) goto L_0x08d2
            java.lang.Object[] r8 = new java.lang.Object[r11]
            r8[r10] = r9
            r9 = 2131954842(0x7f130c9a, float:1.9546195E38)
            java.lang.String r15 = r1.getString(r9, r8)
            goto L_0x08d2
        L_0x0411:
            com.tplink.tpm5.component.network.message.repository.bo.content.OwnerInsightContentV2 r8 = r4.getOwnerInsightContentV2()
            if (r8 == 0) goto L_0x08d2
            com.tplink.tpm5.component.network.message.repository.bo.content.OwnerInsightContentV2 r8 = r4.getOwnerInsightContentV2()
            java.lang.String r9 = r8.getOwnerId()
            java.lang.String r9 = r0.P(r9)
            boolean r12 = android.text.TextUtils.isEmpty(r9)
            if (r12 == 0) goto L_0x042d
            java.lang.String r9 = r8.getOwnerName()
        L_0x042d:
            java.lang.Object[] r12 = new java.lang.Object[r14]
            r12[r10] = r9
            java.lang.String r9 = r8.getWebsite()
            r12[r11] = r9
            r9 = 2131955047(0x7f130d67, float:1.954661E38)
            java.lang.String r15 = r1.getString(r9, r12)
            java.lang.String r8 = r8.getOwnerId()
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 != 0) goto L_0x08d2
            com.tplink.tpm5.component.parentalcontrol.tm.repository.u0 r9 = r0.f74249j
            io.reactivex.z r9 = r9.I0(r8)
            r5.put(r8, r9)
            goto L_0x08d2
        L_0x0453:
            com.tplink.tpm5.component.network.message.repository.bo.content.SecurityAlertContentV2 r8 = r4.getSecurityAlertContentV2()
            if (r8 == 0) goto L_0x08d2
            com.tplink.tpm5.component.network.message.repository.bo.content.SecurityAlertContentV2 r8 = r4.getSecurityAlertContentV2()
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r9 = r8.getAlertType()
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r12 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.BLOCK
            if (r9 != r12) goto L_0x0476
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.String r8 = r8.getClient()
            r9[r10] = r8
            r8 = 2131954829(0x7f130c8d, float:1.9546168E38)
            java.lang.String r15 = r1.getString(r8, r9)
            goto L_0x08d2
        L_0x0476:
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r9 = r8.getAlertType()
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r12 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.PREVENT
            if (r9 != r12) goto L_0x0483
            r8 = 2131954831(0x7f130c8f, float:1.9546172E38)
            goto L_0x0280
        L_0x0483:
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r9 = r8.getAlertType()
            com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType r12 = com.tplink.tpm5.component.network.message.repository.bo.content.EnumIotAlertType.INFECTED_BLOCK
            if (r9 != r12) goto L_0x08d2
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.String r8 = r8.getClient()
            r9[r10] = r8
            r8 = 2131954830(0x7f130c8e, float:1.954617E38)
            java.lang.String r15 = r1.getString(r8, r9)
            goto L_0x08d2
        L_0x049c:
            r8 = 2131954801(0x7f130c71, float:1.9546111E38)
            goto L_0x04a7
        L_0x04a0:
            r8 = 2131955057(0x7f130d71, float:1.954663E38)
            goto L_0x04a7
        L_0x04a4:
            r8 = 2131955058(0x7f130d72, float:1.9546633E38)
        L_0x04a7:
            java.lang.String r9 = r1.getString(r8)
            r7.setContent(r9)
            java.lang.String r8 = r1.getString(r8)
        L_0x04b2:
            r7.setEntryContent(r8)
            goto L_0x08ea
        L_0x04b7:
            com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2 r8 = r4.getTriggerNotifyContentV2()
            if (r8 == 0) goto L_0x08d2
            com.tplink.tpm5.component.network.message.repository.bo.content.TriggerNotifyContentV2 r8 = r4.getTriggerNotifyContentV2()
            java.lang.String r9 = r8.getTaskId()
            r0.v(r9)
            java.lang.String r15 = r8.getCustomInformation()
            goto L_0x08d2
        L_0x04ce:
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r8 = r4.getNewClientContentV2()
            if (r8 != 0) goto L_0x04d6
            goto L_0x0033
        L_0x04d6:
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r8 = r4.getNewClientContentV2()
            java.lang.String r8 = r8.getMac()
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r8 = r0.n(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r9 = r4.getNewClientContentV2()
            java.lang.String r9 = r9.getClientName()
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r12 = r4.getNewClientContentV2()
            java.lang.String r12 = r12.getMac()
            java.lang.String r9 = r0.M(r9, r12)
            boolean r12 = android.text.TextUtils.isEmpty(r9)
            if (r12 == 0) goto L_0x051c
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r9 = new com.tplink.tpm5.component.network.client.repository.bo.ClientBean
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r12 = r4.getNewClientContentV2()
            java.lang.String r12 = r12.getClientName()
            if (r8 != 0) goto L_0x0509
            goto L_0x050d
        L_0x0509:
            java.lang.String r15 = r8.getClientType()
        L_0x050d:
            r9.<init>(r12, r15)
            android.app.Application r12 = r17.getApplication()
            android.content.Context r12 = r12.getApplicationContext()
            java.lang.String r9 = com.tplink.tpm5.util.extensions.b.n(r9, r12)
        L_0x051c:
            r7.setContent(r9)
            java.lang.Object[] r12 = new java.lang.Object[r14]
            r12[r10] = r9
            java.util.Date r9 = new java.util.Date
            long r13 = r4.getTimestamp()
            r9.<init>(r13)
            java.lang.String r9 = r6.format(r9)
            r12[r11] = r9
            r9 = 2131955046(0x7f130d66, float:1.9546608E38)
            java.lang.String r9 = r1.getString(r9, r12)
            r7.setEntryContent(r9)
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r9 = r4.getNewClientContentV2()
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType r9 = r9.getClientType()
            if (r9 == 0) goto L_0x0555
            com.tplink.tpm5.component.network.message.repository.bo.content.NewClientContentV2 r9 = r4.getNewClientContentV2()
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType r9 = r9.getClientType()
            java.lang.String r9 = r9.getName()
            r7.setClientType(r9)
        L_0x0555:
            r7.setFreshClient(r8)
            goto L_0x08ea
        L_0x055a:
            java.text.SimpleDateFormat r8 = new java.text.SimpleDateFormat
            boolean r9 = android.text.format.DateFormat.is24HourFormat(r18)
            if (r9 == 0) goto L_0x0565
            java.lang.String r9 = "HH:mm"
            goto L_0x0567
        L_0x0565:
            java.lang.String r9 = "hh:mm a"
        L_0x0567:
            java.util.Locale r12 = java.util.Locale.getDefault()
            r8.<init>(r9, r12)
            java.util.Date r9 = new java.util.Date
            com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent r12 = r4.getAbnormalLoginContent()
            long r12 = r12.getLoginTime()
            r9.<init>(r12)
            java.lang.String r8 = r8.format(r9)
            com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent r9 = r4.getAbnormalLoginContent()
            java.lang.String r9 = r9.getTerminalName()
            java.lang.Object[] r12 = new java.lang.Object[r14]
            boolean r13 = android.text.TextUtils.isEmpty(r9)
            if (r13 == 0) goto L_0x0590
            goto L_0x0591
        L_0x0590:
            r15 = r9
        L_0x0591:
            r12[r10] = r15
            r12[r11] = r8
            r8 = 2131959367(0x7f131e47, float:1.9555372E38)
            java.lang.String r8 = r1.getString(r8, r12)
            r7.setEntryContent(r8)
            goto L_0x08e7
        L_0x05a1:
            com.tplink.tpm5.component.network.message.repository.bo.content.HomeShieldProContent r8 = r4.getHomeShieldProContent()
            if (r8 == 0) goto L_0x08ea
            r8 = 2131955049(0x7f130d69, float:1.9546614E38)
        L_0x05aa:
            java.lang.String r8 = r1.getString(r8)
            goto L_0x01cc
        L_0x05b0:
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r8 = r4.getClientAccessContent()
            if (r8 != 0) goto L_0x05b8
            goto L_0x0033
        L_0x05b8:
            java.lang.Object[] r8 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r9 = r4.getClientAccessContent()
            java.lang.String r9 = r9.getMac()
            r8[r10] = r9
            r9 = 2131952210(0x7f130252, float:1.9540856E38)
            java.lang.String r8 = r1.getString(r9, r8)
            r7.setContent(r8)
            r7.setEntryContent(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r8 = r4.getClientAccessContent()
            java.lang.String r8 = r8.getMac()
            r7.setMac(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r8 = r4.getClientAccessContent()
            java.lang.String r8 = r8.getClientType()
            r7.setClientType(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r8 = r4.getClientAccessContent()
            boolean r8 = r8.isProcessed()
            r7.setProcessed(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r8 = r4.getClientAccessContent()
            boolean r8 = r8.isApproved()
            r7.setApproved(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r8 = r4.getClientAccessContent()
            boolean r8 = r8.isApproveLoading()
            r7.setApproveLoading(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent r8 = r4.getClientAccessContent()
            boolean r8 = r8.isRejectLoading()
            r7.setRejectLoading(r8)
            goto L_0x08ea
        L_0x0615:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            if (r8 == 0) goto L_0x08ea
            java.lang.Object[] r8 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r9 = r4.getKidRequestContent()
            java.lang.String r9 = r9.getProfileName()
            r8[r10] = r9
            r9 = 2131954606(0x7f130bae, float:1.9545716E38)
            java.lang.String r8 = r1.getString(r9, r8)
            goto L_0x0648
        L_0x062f:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            if (r8 == 0) goto L_0x08ea
            java.lang.Object[] r8 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r9 = r4.getKidRequestContent()
            java.lang.String r9 = r9.getProfileName()
            r8[r10] = r9
            r9 = 2131954504(0x7f130b48, float:1.954551E38)
            java.lang.String r8 = r1.getString(r9, r8)
        L_0x0648:
            r7.setContent(r8)
            r7.setEntryContent(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            java.lang.String r8 = r8.getProfileName()
            r7.setOwnerName(r8)
            goto L_0x08ea
        L_0x065b:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            if (r8 == 0) goto L_0x08ea
            java.lang.Object[] r8 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r9 = r4.getKidRequestContent()
            java.lang.String r9 = r9.getProfileName()
            r8[r10] = r9
            r9 = 2131954664(0x7f130be8, float:1.9545834E38)
            java.lang.String r8 = r1.getString(r9, r8)
            r7.setContent(r8)
            r7.setEntryContent(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            java.lang.String r8 = r8.getProfileName()
            r7.setOwnerName(r8)
        L_0x0685:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            boolean r8 = r8.isProcessed()
            r7.setProcessed(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            boolean r8 = r8.isApproved()
            goto L_0x081d
        L_0x069a:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            if (r8 != 0) goto L_0x06a2
            goto L_0x0033
        L_0x06a2:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            java.lang.String r9 = r8.getProfileName()
            java.lang.String r12 = "bedTime"
            java.lang.String r8 = r8.getTimeControlModule()
            boolean r8 = r12.equals(r8)
            if (r8 == 0) goto L_0x06ba
            r8 = 2131953859(0x7f1308c3, float:1.95442E38)
            goto L_0x06bd
        L_0x06ba:
            r8 = 2131953887(0x7f1308df, float:1.9544258E38)
        L_0x06bd:
            java.lang.String r8 = r1.getString(r8)
            r7.setOwnerName(r9)
            java.lang.Object[] r12 = new java.lang.Object[r14]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r13 = r4.getKidRequestContent()
            java.lang.String r13 = r13.getProfileName()
            r12[r10] = r13
            r12[r11] = r8
            r13 = 2131954638(0x7f130bce, float:1.954578E38)
            java.lang.String r12 = r1.getString(r13, r12)
            r7.setContent(r12)
            java.lang.Object[] r12 = new java.lang.Object[r14]
            r12[r10] = r9
            r12[r11] = r8
            java.lang.String r8 = r1.getString(r13, r12)
            r7.setEntryContent(r8)
            goto L_0x0685
        L_0x06ea:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            if (r8 != 0) goto L_0x06f2
            goto L_0x0033
        L_0x06f2:
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r8 = r4.getKidRequestContent()
            java.lang.Integer r8 = r8.getAdjustTime()
            int r8 = r8.intValue()
            java.lang.Object[] r9 = new java.lang.Object[r14]
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r12 = r4.getKidRequestContent()
            java.lang.String r12 = r12.getProfileName()
            r9[r10] = r12
            if (r8 != r11) goto L_0x0710
            r12 = 2131953818(0x7f13089a, float:1.9544118E38)
            goto L_0x0713
        L_0x0710:
            r12 = 2131953819(0x7f13089b, float:1.954412E38)
        L_0x0713:
            java.lang.Object[] r13 = new java.lang.Object[r11]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r8)
            r13[r10] = r14
            java.lang.String r10 = r1.getString(r12, r13)
            r9[r11] = r10
            r10 = 2131954590(0x7f130b9e, float:1.9545684E38)
            java.lang.String r9 = r1.getString(r10, r9)
            com.tplink.tpm5.component.network.message.repository.bo.content.KidRequestContent r10 = r4.getKidRequestContent()
            java.lang.String r10 = r10.getProfileName()
            r7.setOwnerName(r10)
            r7.setContent(r9)
            r7.setEntryContent(r9)
            r7.setExtraTime(r8)
            goto L_0x0685
        L_0x073e:
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r8 = r4.getExtraTimeCloudContent()
            if (r8 == 0) goto L_0x08ea
            java.lang.Object[] r8 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r9 = r4.getExtraTimeCloudContent()
            java.lang.String r9 = r9.getOwnerName()
            r8[r10] = r9
            r9 = 2131955044(0x7f130d64, float:1.9546604E38)
            java.lang.String r8 = r1.getString(r9, r8)
            r7.setContent(r8)
            java.lang.Object[] r8 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r11 = r4.getExtraTimeCloudContent()
            java.lang.String r11 = r11.getOwnerName()
            r8[r10] = r11
            java.lang.String r8 = r1.getString(r9, r8)
            r7.setEntryContent(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r8 = r4.getExtraTimeCloudContent()
            java.lang.String r8 = r8.getOwnerId()
            r7.setOwnerId(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r8 = r4.getExtraTimeCloudContent()
            java.lang.String r8 = r8.getOwnerName()
            r7.setOwnerName(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r8 = r4.getExtraTimeCloudContent()
            boolean r8 = r8.isProcessed()
            r7.setProcessed(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r8 = r4.getExtraTimeCloudContent()
            boolean r8 = r8.isApproved()
            r7.setApproved(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.ExtraTimeCloudContent r8 = r4.getExtraTimeCloudContent()
            int r8 = r8.getExtraTime()
            r7.setExtraTime(r8)
            goto L_0x08ea
        L_0x07a6:
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r8 = r4.getWebsiteAccessCloudContent()
            if (r8 == 0) goto L_0x08ea
            java.lang.Object[] r8 = new java.lang.Object[r14]
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r9 = r4.getWebsiteAccessCloudContent()
            java.lang.String r9 = r9.getOwnerName()
            r8[r10] = r9
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r9 = r4.getWebsiteAccessCloudContent()
            java.lang.String r9 = r9.getWebsite()
            r8[r11] = r9
            r9 = 2131955045(0x7f130d65, float:1.9546606E38)
            java.lang.String r8 = r1.getString(r9, r8)
            r7.setContent(r8)
            java.lang.Object[] r8 = new java.lang.Object[r14]
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r12 = r4.getWebsiteAccessCloudContent()
            java.lang.String r12 = r12.getOwnerName()
            r8[r10] = r12
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r10 = r4.getWebsiteAccessCloudContent()
            java.lang.String r10 = r10.getWebsite()
            r8[r11] = r10
            java.lang.String r8 = r1.getString(r9, r8)
            r7.setEntryContent(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r8 = r4.getWebsiteAccessCloudContent()
            java.lang.String r8 = r8.getOwnerId()
            r7.setOwnerId(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r8 = r4.getWebsiteAccessCloudContent()
            java.lang.String r8 = r8.getOwnerName()
            r7.setOwnerName(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r8 = r4.getWebsiteAccessCloudContent()
            java.lang.String r8 = r8.getWebsite()
            r7.setWebsite(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r8 = r4.getWebsiteAccessCloudContent()
            boolean r8 = r8.isProcessed()
            r7.setProcessed(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.WebsiteAccessCloudContent r8 = r4.getWebsiteAccessCloudContent()
            boolean r8 = r8.isApproved()
        L_0x081d:
            r7.setApproved(r8)
            goto L_0x08ea
        L_0x0822:
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportWeeklyContent r8 = r4.getNewReportWeeklyContent()
            if (r8 == 0) goto L_0x08ea
            java.lang.Object[] r8 = new java.lang.Object[r11]
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportWeeklyContent r9 = r4.getNewReportWeeklyContent()
            java.lang.String r9 = r9.getDateRange()
            java.lang.String r9 = r0.Q(r1, r9)
            r8[r10] = r9
            r9 = 2131955054(0x7f130d6e, float:1.9546625E38)
            java.lang.String r8 = r1.getString(r9, r8)
            r7.setContent(r8)
            r7.setEntryContent(r8)
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportWeeklyContent r8 = r4.getNewReportWeeklyContent()
            java.lang.String r8 = r8.getDateRange()
            r7.setReportWeeklyRange(r8)
            goto L_0x08ea
        L_0x0852:
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportContentV2 r8 = r4.getNewReportContentV2()
            if (r8 == 0) goto L_0x08a8
            com.tplink.tpm5.component.network.message.repository.bo.content.NewReportContentV2 r8 = r4.getNewReportContentV2()
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.String r14 = r8.getMonth()
            java.lang.String r14 = r0.C(r14)
            r9[r10] = r14
            java.lang.String r15 = r1.getString(r13, r9)
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.String r8 = r8.getMonth()
            java.lang.String r8 = r0.C(r8)
            r9[r10] = r8
            java.lang.String r8 = r1.getString(r12, r9)
            goto L_0x08a9
        L_0x087d:
            com.tplink.tpm5.component.network.message.repository.bo.content.MonthReportBeanV2 r8 = r4.getMonthReportV1Bean()
            if (r8 == 0) goto L_0x08a8
            com.tplink.tpm5.component.network.message.repository.bo.content.MonthReportBeanV2 r8 = r4.getMonthReportV1Bean()
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.String r14 = r8.getMonth()
            java.lang.String r14 = r0.C(r14)
            r9[r10] = r14
            java.lang.String r15 = r1.getString(r13, r9)
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.String r8 = r8.getMonth()
            java.lang.String r8 = r0.C(r8)
            r9[r10] = r8
            java.lang.String r8 = r1.getString(r12, r9)
            goto L_0x08a9
        L_0x08a8:
            r8 = r15
        L_0x08a9:
            r7.setContent(r15)
            goto L_0x04b2
        L_0x08ae:
            com.tplink.tpm5.component.network.message.repository.bo.content.AppVersionContentV2 r8 = r4.getAppVersionContentV2()
            if (r8 == 0) goto L_0x08d2
            java.lang.String r9 = r8.getVersionName()
            if (r9 != 0) goto L_0x08c2
            r8 = 2131953578(0x7f1307aa, float:1.954363E38)
            java.lang.String r8 = r1.getString(r8)
            goto L_0x08d1
        L_0x08c2:
            java.lang.Object[] r9 = new java.lang.Object[r11]
            java.lang.String r8 = r8.getVersionName()
            r9[r10] = r8
            r8 = 2131953574(0x7f1307a6, float:1.9543623E38)
            java.lang.String r8 = r1.getString(r8, r9)
        L_0x08d1:
            r15 = r8
        L_0x08d2:
            r7.setContent(r15)
            r7.setEntryContent(r15)
            goto L_0x08ea
        L_0x08d9:
            r8 = 2131954796(0x7f130c6c, float:1.9546101E38)
            java.lang.String r9 = r1.getString(r8)
            r7.setEntryContent(r9)
            java.lang.String r8 = r1.getString(r8)
        L_0x08e7:
            r7.setContent(r8)
        L_0x08ea:
            java.lang.String r8 = r7.getContent()
            if (r8 == 0) goto L_0x0033
            java.lang.String r8 = r7.getContent()
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L_0x08fc
            goto L_0x0033
        L_0x08fc:
            com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType r4 = r4.getMessageType()
            java.lang.String r4 = r0.K(r4)
            com.tplink.tpm5.component.network.message.bean.MessageListItem r8 = new com.tplink.tpm5.component.network.message.bean.MessageListItem
            java.lang.String r9 = r7.getRecvTime()
            r8.<init>((java.lang.String) r9, (com.tplink.tpm5.component.network.message.bean.CenterMessage) r7)
            boolean r7 = r2.containsKey(r4)
            if (r7 == 0) goto L_0x091f
            java.lang.Object r7 = r2.get(r4)
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            if (r7 == 0) goto L_0x0928
            r7.add(r8)
            goto L_0x0928
        L_0x091f:
            java.util.ArrayList r7 = new java.util.ArrayList
            java.util.List r8 = java.util.Collections.singletonList(r8)
            r7.<init>(r8)
        L_0x0928:
            r2.put(r4, r7)
            goto L_0x0033
        L_0x092d:
            java.util.Set r1 = r2.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0935:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x094b
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            java.util.Collections.sort(r3)
            goto L_0x0935
        L_0x094b:
            java.util.Collection r1 = r5.values()
            io.reactivex.z r1 = io.reactivex.z.mergeDelayError(r1)
            io.reactivex.h0 r3 = io.reactivex.schedulers.b.d()
            io.reactivex.z r1 = r1.subscribeOn(r3)
            r1.subscribe()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.viewmodel.k.r(android.content.Context):java.util.Map");
    }

    private String v(String str) {
        for (AutomationTaskBean next : this.f74250k.D()) {
            if (next.getTask_id().equals(str)) {
                return next.getTask_name();
            }
        }
        return "";
    }

    public static List<AutomationTaskBean> y(List<TriggerNotifyContentV2> list, List<AutomationTaskBean> list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list.size() > 0 && list2.size() > 0) {
            for (TriggerNotifyContentV2 next : list) {
                if (!arrayList2.contains(next.getTaskId())) {
                    arrayList2.add(next.getTaskId());
                    Iterator<AutomationTaskBean> it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        AutomationTaskBean next2 = it2.next();
                        if (next2.getTask_id().equals(next.getTaskId())) {
                            arrayList.add(next2);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private String y0(Context context, String str) {
        if (str == null || str.isEmpty()) {
            return context.getString(R.string.home_care_antivirus_resist_attack_empty_type);
        }
        return context.getString(R.string.home_care_antivirus_resist_attack, new Object[]{str});
    }

    public void A0(String str, int i10) {
        Iterator<TMPMessageBean> it2 = this.f74244e.F().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TMPMessageBean next = it2.next();
            if (next.getMessageId().equals(str)) {
                next.getExtraTimeCloudContent().setProcessed(true);
                next.getExtraTimeCloudContent().setApproved(true);
                next.getExtraTimeCloudContent().setExtraTime(i10);
                break;
            }
        }
        this.f74244e.m0(false);
    }

    public LiveData<String> B() {
        return this.f74256q;
    }

    public void B0() {
        this.f74255p.n(null);
    }

    public TMPMessageBean D(String str) {
        return this.f74244e.G(str);
    }

    public void D0(String str) {
        Iterator it2 = new ArrayList(this.f74244e.F()).iterator();
        while (true) {
            if (it2.hasNext()) {
                TMPMessageBean tMPMessageBean = (TMPMessageBean) it2.next();
                if (tMPMessageBean != null && Objects.equals(tMPMessageBean.getMessageId(), str)) {
                    tMPMessageBean.setClosed(true);
                    tMPMessageBean.setHasRead(true);
                    break;
                }
            } else {
                break;
            }
        }
        this.f74244e.m0(false);
    }

    public void E() {
        this.f74244e.H(true).doOnTerminate(new a(this)).subscribeOn(io.reactivex.schedulers.b.d()).observeOn(io.reactivex.android.schedulers.a.c()).subscribe();
    }

    public void E0(List<String> list) {
        for (String F0 : list) {
            F0(F0);
        }
        this.f74244e.m0(false);
    }

    public LiveData<Map<String, ArrayList<MessageListItem>>> F() {
        return this.f74255p;
    }

    public LiveData<List<TMPMessageBean>> G() {
        return this.f74244e.I();
    }

    public void G0(String str, boolean z10) {
        Iterator<TMPMessageBean> it2 = this.f74244e.F().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TMPMessageBean next = it2.next();
            if (next.getMessageId().equals(str)) {
                if (next.getWebsiteAccessCloudContent() != null) {
                    next.getWebsiteAccessCloudContent().setProcessed(true);
                    next.getWebsiteAccessCloudContent().setApproved(z10);
                }
            }
        }
        this.f74244e.m0(false);
    }

    public int H() {
        return this.f74244e.F().size();
    }

    public LiveData<Boolean> I() {
        return this.f74254o;
    }

    public void I0() {
        b bVar = this.f74260u;
        if (bVar != null) {
            bVar.dispose();
            this.f74260u = null;
        }
    }

    public LiveData<Pair<String, String>> J() {
        return this.f74258s;
    }

    public String L(long j10) {
        long j11;
        String valueOf = String.valueOf(j10);
        if (valueOf.length() == 10) {
            j11 = j10 * 1000;
        } else if (valueOf.length() == 13) {
            return valueOf;
        } else {
            if (valueOf.length() == 16) {
                j11 = j10 / 1000;
            } else if (valueOf.length() != 19) {
                return valueOf;
            } else {
                j11 = j10 / 1000000;
            }
        }
        return String.valueOf(j11);
    }

    public List<MessageListItem> N() {
        return this.f74259t;
    }

    public OwnerBean O(String str) {
        return this.f74249j.E0(str);
    }

    public HashSet<String> R() {
        return this.f74262w;
    }

    public IotClientBean S(String str) {
        return this.f74248i.B0(str);
    }

    public void T(String str) {
        sk.c.k().v("entry", a.C0470a.f59079a1, a.c.f59484z3);
        this.f74258s.n(new Pair(X() ? "tplink://modular.platform/feature/report/dpi_report" : "tplink://modular.platform/feature/report/avira_report", str));
    }

    public void U(Context context, String str, String str2, EnumTMPMessageType enumTMPMessageType, Integer num, boolean z10) {
        String str3 = str;
        ParentApprovalParams parentApprovalParams = new ParentApprovalParams();
        parentApprovalParams.setApplicationId(str);
        parentApprovalParams.setApproved(Boolean.valueOf(z10));
        boolean z11 = z10;
        Context context2 = context;
        this.f74252m.O2(parentApprovalParams).doOnSubscribe(new h(this, z11, str)).doOnNext(new i(this, z11, enumTMPMessageType, context, num, str2, str)).doOnError(new j(this, str, context)).subscribe();
    }

    public void V(String str, String str2) {
        (a0() ? this.f74246g.U0(new HomeCareIgnoreRequestParams(str, str2)) : this.f74245f.r1(new IgnoreRequestParams(str, str2))).J0();
    }

    public boolean W() {
        return this.f60585c.f1();
    }

    public boolean Y() {
        return this.f60585c.r1();
    }

    public boolean Z() {
        return this.f60585c.a4() || this.f60585c.c4() || this.f60585c.n1() || this.f60585c.o1();
    }

    public boolean a0() {
        return this.f60585c.e4() || this.f60585c.d4();
    }

    public boolean b0() {
        return this.f60585c.h4();
    }

    public boolean c0() {
        return this.f60585c.J5();
    }

    public boolean d0() {
        return this.f60585c.k6();
    }

    public boolean f0() {
        return this.f60585c.z7();
    }

    public boolean g0() {
        return this.f60585c.J6();
    }

    public void l(String str, String str2) {
        (a0() ? this.f74246g.U(new HomeCareWhiteListParams(str, new ArrayList(Collections.singletonList(str2)))) : this.f74245f.c0(new WhiteListParams(str, new ArrayList(Collections.singletonList(str2))))).J0();
    }

    public void m() {
        this.f74244e.w();
    }

    public List<MessageListItem> o(Context context) {
        ArrayList arrayList = new ArrayList();
        p(context, arrayList);
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        I0();
    }

    public void q(Context context, boolean z10) {
        I0();
        z subscribeOn = z.just(context).map(new b(this, z10)).subscribeOn(io.reactivex.schedulers.b.a());
        f0<Map<String, ArrayList<MessageListItem>>> f0Var = this.f74255p;
        Objects.requireNonNull(f0Var);
        this.f74260u = subscribeOn.subscribe(new c(f0Var), new d(this));
    }

    public void q0(List<AutomationTaskBean> list) {
        this.f74250k.Y(list).o(this.f74250k.C()).subscribe();
    }

    public void r0(List<String> list) {
        this.f74244e.k0(list);
        this.f74244e.m0(false);
    }

    public LiveData<Pair<String, Integer>> s() {
        return this.f74257r;
    }

    public void s0(List<String> list) {
        this.f74244e.k0(list);
        this.f74244e.m0(false);
    }

    public List<ClientBean> t() {
        return this.f74247h.d0();
    }

    public void t0(String str, int i10) {
        (a0() ? this.f74246g.i2(new HomeCareOwnerBonusParams(str, i10)) : this.f74245f.R2(new OwnerBonusParams(str, i10))).J0();
    }

    public HashSet<String> u() {
        return this.f74261v;
    }

    public void u0() {
        this.f74244e.n0();
    }

    public void v0(boolean z10, List<String> list) {
        ClientAccessSetParams clientAccessSetParams = new ClientAccessSetParams();
        clientAccessSetParams.setEnable(z10);
        clientAccessSetParams.setClientList(list);
        String str = list.get(0);
        this.f74247h.h2(clientAccessSetParams).R(new e(this, str, z10)).L0(new f(this, str, z10), new g(this, str));
    }

    public List<AutomationTaskBean> w() {
        return this.f74250k.D();
    }

    public void w0(String str) {
        this.f74244e.q0(str);
    }

    public void x() {
        this.f74247h.l0().subscribe();
        if (this.f60585c.m5()) {
            this.f74248i.a0().subscribe();
        }
    }

    public void x0() {
        for (TMPMessageBean hasRead : this.f74244e.F()) {
            hasRead.setHasRead(true);
        }
        this.f74244e.m0(false);
    }

    public IotClientBean z(String str, String str2) {
        return this.f74248i.W(str, str2);
    }

    public void z0(String str) {
        Iterator<TMPMessageBean> it2 = this.f74244e.F().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TMPMessageBean next = it2.next();
            if (next.getMessageId().equals(str)) {
                next.getExtraTimeCloudContent().setProcessed(true);
                next.getExtraTimeCloudContent().setApproved(false);
                break;
            }
        }
        this.f74244e.m0(false);
    }
}
