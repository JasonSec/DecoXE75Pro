package com.tplink.tpm5.component.network.device.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import b.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.cpe.view.CpeProfileListFragment;
import com.tplink.tpm5.component.more.cpe.view.InternetSettingActivity;
import com.tplink.tpm5.component.more.datasetting.view.DataSettingActivity;
import com.tplink.tpm5.component.more.doh.view.DohActivity;
import com.tplink.tpm5.component.more.dslwan.view.DSLWanActivity;
import com.tplink.tpm5.component.more.location.view.LocationOptimizeActivity;
import com.tplink.tpm5.component.more.speednegotiation.view.SpeedNegotiationActivity;
import com.tplink.tpm5.component.more.wan.view.InternetConnectionActivity;
import com.tplink.tpm5.component.more.wan.view.InternetConnectionSettingActivity;
import com.tplink.tpm5.component.network.device.adapter.a0;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusBean;
import com.tplink.tpm5.component.network.device.bean.DeviceStatusMessage;
import com.tplink.tpm5.component.network.device.viewmodel.f1;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.tip.PlacementGuideContainerFragment;
import com.tplink.tpm5.util.spannable.d;
import gk.j9;
import gk.vq;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import nk.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;

public class DeviceStatusFragment extends BaseFragment<j9> implements View.OnClickListener {

    /* renamed from: u  reason: collision with root package name */
    public static final String f73444u = "device_status_data";

    /* renamed from: v  reason: collision with root package name */
    public static final String f73445v = "device_id";

    /* renamed from: w  reason: collision with root package name */
    public static final String f73446w = "internet_error_type";

    /* renamed from: x  reason: collision with root package name */
    public static final String f73447x = "wifi_schedule_status";

    /* renamed from: y  reason: collision with root package name */
    public static final String f73448y = "is_re_offline";

    /* renamed from: z  reason: collision with root package name */
    private static c f73449z;

    /* renamed from: l  reason: collision with root package name */
    private j9 f73450l;

    /* renamed from: m  reason: collision with root package name */
    private a0 f73451m;

    /* renamed from: n  reason: collision with root package name */
    private DeviceStatusBean f73452n;

    /* renamed from: o  reason: collision with root package name */
    private String f73453o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f73454p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f73455q;

    /* renamed from: r  reason: collision with root package name */
    private f1 f73456r;

    /* renamed from: s  reason: collision with root package name */
    private g<Intent> f73457s;

    /* renamed from: t  reason: collision with root package name */
    private c f73458t;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f73459a;

        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|(3:27|28|30)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(30:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|30) */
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
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType[] r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f73459a = r0
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.DSL_TRAINING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WEAK     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOW_CONNECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOOP     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_WELL     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_UNPLUGGED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_PIN_LOCK     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_PUK_LOCK     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_BLOCKED     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_NO_SIGNAL     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_NO_SERVICE     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.SIM_ERROR     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x009c }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.CPE_DATA_DISABLE     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f73459a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.INTERNET_MASTER_UNKNOWN     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceStatusFragment.a.<clinit>():void");
        }
    }

    private void A1() {
        if (this.f73456r.k2()) {
            O0(InternetSettingActivity.class);
        }
    }

    private void B1() {
        if (this.f73456r.m2()) {
            O0(DataSettingActivity.class);
        }
    }

    private void C1() {
        Intent intent = new Intent(getActivity(), DohActivity.class);
        intent.putExtra(DohActivity.f62573i1, true);
        startActivity(intent);
    }

    private void D1() {
        if (this.f73456r.u2()) {
            O0(DSLWanActivity.class);
        }
    }

    private void E1() {
        if (!this.f73456r.E2()) {
            if (this.f73456r.F2()) {
                O0(InternetConnectionActivity.class);
                return;
            }
            this.f73457s.b(new Intent(getContext(), InternetConnectionSettingActivity.class));
        }
    }

    private void F1() {
        Intent intent = new Intent(getContext(), MainActivity.class);
        intent.addFlags(67108864);
        startActivity(intent);
    }

    private void G1() {
        O0(InternetConnectionActivity.class);
    }

    private void H1() {
        if (this.f73456r.K0() != null && this.f73456r.K0().getDeviceModel() != null) {
            PlacementGuideContainerFragment.v3(this.f73456r.K0().getDeviceModel()).show(getChildFragmentManager(), PlacementGuideContainerFragment.class.getName());
        }
    }

    private void I1() {
        O0(LocationOptimizeActivity.class);
    }

    private void J1() {
        if (this.f73456r.N2()) {
            G1();
        } else if (this.f73456r.t2()) {
            D1();
        } else {
            E1();
        }
    }

    private void K1(EnumDeviceInternetErrorType enumDeviceInternetErrorType) {
        int i10 = 8;
        switch (a.f73459a[enumDeviceInternetErrorType.ordinal()]) {
            case 1:
                W1(0);
                break;
            case 2:
            case 3:
            case 4:
                W1(0);
                DeviceStatusBean deviceStatusBean = this.f73452n;
                if (!(deviceStatusBean == null || deviceStatusBean.getStatusTitle() == -1)) {
                    V1(0);
                    return;
                }
            case 5:
                V1(8);
                W1(8);
                return;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                W1(0);
                return;
            case 13:
                this.f73450l.f82883b.setDefaultText((int) R.string.cpe_data_turn_on);
                return;
            default:
                X1();
                if (!this.f73454p) {
                    i10 = 0;
                }
                V1(i10);
                if (this.f73456r.K0() != null) {
                    String deviceNickname = this.f73456r.K0().getDeviceNickname();
                    String str = "\n\n" + getString(R.string.trouble_shooting_do_the_following);
                    d H = d.H();
                    Context context = getContext();
                    if (deviceNickname == null) {
                        deviceNickname = "";
                    }
                    Y1(H.n(context, R.string.trouble_shooting_main_deco_something_wrong, deviceNickname, "sans-serif-medium", str, true, b.t(this), b.w(this), (d.s) null));
                    return;
                }
                return;
        }
        V1(8);
    }

    private void L1() {
        com.tplink.design.util.accessibility.g.g(this.f73450l.f82888g).m(true);
        if (getArguments() != null) {
            this.f73452n = (DeviceStatusBean) getArguments().getSerializable(f73444u);
            String str = (String) getArguments().getSerializable("device_id");
            this.f73453o = str;
            this.f73456r.A4(str);
            this.f73454p = getArguments().getBoolean("wifi_schedule_status");
            EnumDeviceInternetErrorType fromString = EnumDeviceInternetErrorType.fromString(getArguments().getString(f73446w));
            this.f73455q = getArguments().getBoolean(f73448y, false);
            if (fromString != null) {
                K1(fromString);
            } else {
                V1(8);
            }
        }
        this.f73450l.f82883b.O();
        this.f73450l.f82883b.setOnClickListener(this);
        this.f73450l.f82885d.setOnClickListener(this);
        this.f73450l.f82889h.setOnClickListener(this);
        DeviceStatusBean deviceStatusBean = this.f73452n;
        if (deviceStatusBean != null) {
            if (deviceStatusBean.getStatusTitle() != -1) {
                this.f73450l.f82888g.setText(this.f73452n.getStatusTitle());
                this.f73450l.f82888g.setVisibility(0);
            } else {
                this.f73450l.f82888g.setVisibility(8);
            }
            if (this.f73452n.getStatusCommentList() != null && !this.f73452n.getStatusCommentList().isEmpty()) {
                List<Integer> statusCommentList = this.f73452n.getStatusCommentList();
                this.f73450l.f82886e.setText(getString(R.string.common_wrap_placeholder, getString(statusCommentList.get(0).intValue()), getString(statusCommentList.get(1).intValue())));
            } else if (this.f73452n.getStatusComment() != -1) {
                this.f73450l.f82886e.setText(this.f73452n.getStatusComment());
            } else {
                this.f73450l.f82886e.setText((CharSequence) null);
                this.f73450l.f82886e.setVisibility(8);
            }
            this.f73450l.f82886e.setVisibility(0);
        }
        this.f73450l.f82887f.setLayoutManager(new LinearLayoutManager(getContext()));
        ArrayList arrayList = new ArrayList();
        DeviceStatusBean deviceStatusBean2 = this.f73452n;
        if (!(deviceStatusBean2 == null || deviceStatusBean2.getStatusMessages() == null)) {
            arrayList.addAll(this.f73452n.getStatusMessages());
        }
        a0 a0Var = new a0(getContext(), arrayList);
        this.f73451m = a0Var;
        this.f73450l.f82887f.setAdapter(a0Var);
        this.f73457s = y1();
        this.f73451m.l(new v5(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(ActivityResult activityResult) {
        if (activityResult.c() == 8193) {
            F1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        DeviceStatusMessage deviceStatusMessage;
        if (this.f73458t == null) {
            this.f73458t = new c();
        }
        if (!this.f73458t.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceStatusFragment", "lambda$initView$0", new Object[]{view})) && (deviceStatusMessage = (DeviceStatusMessage) view.getTag()) != null) {
            switch (deviceStatusMessage.getClickEvent()) {
                case 1:
                    FeedBackWebActivity.g4(getActivity());
                    return;
                case 2:
                case 3:
                case 4:
                case 7:
                case 8:
                case 9:
                    J1();
                    return;
                case 5:
                    startActivity(new Intent(getContext(), DeviceSetGatewayActivity.class));
                    return;
                case 10:
                    D1();
                    return;
                case 11:
                    A1();
                    return;
                case 12:
                    B1();
                    return;
                case 13:
                    Z1();
                    return;
                case 14:
                    O0(SpeedNegotiationActivity.class);
                    return;
                case 15:
                    a2();
                    return;
                case 16:
                    z1();
                    return;
                case 17:
                    b2();
                    return;
                case 18:
                    I1();
                    return;
                case 19:
                    C1();
                    return;
                default:
                    return;
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void O1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (f73449z == null) {
            f73449z = new c();
        }
        if (!f73449z.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceStatusFragment", "lambda$showNodeConnectionOptimizeBottomSheet$4", new Object[]{view}))) {
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        H1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f73458t == null) {
            this.f73458t = new c();
        }
        if (!this.f73458t.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceStatusFragment", "lambda$showNodeConnectionOptimizeBottomSheet$6", new Object[]{view}))) {
            this.f73456r.o4();
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(TPModalBottomSheet tPModalBottomSheet, View view) {
        vq a10 = vq.a(view);
        a10.f86017b.setOnClickListener(new o5(tPModalBottomSheet));
        a10.f86023h.setText(d.H().p(requireContext(), R.string.internet_unstable_connection_optimize_tip_2, getString(R.string.smart_iot_placement_guide), true, b.s(requireContext()), b.v(requireContext()), new p5(this)));
        a10.f86023h.setMovementMethod(d.H().I());
        a10.f86018c.setOnClickListener(new q5(this, tPModalBottomSheet));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(DialogInterface dialogInterface, int i10) {
        sk.c.k().u(a.b.f59274e, a.C0470a.D);
        this.f73456r.e4(this.f73453o);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(k kVar) {
        if (!kVar.h()) {
            this.f73450l.f82883b.O();
        }
        if (kVar.g()) {
            TPSnackBar.p(this.f73450l.getRoot(), getString(R.string.device_detail_refresh_failed), (l<? super TPSnackBar.a, d1>) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(Boolean bool) {
        if (bool == null) {
            this.f73450l.f82883b.setInProgress(true);
        } else if (!bool.booleanValue()) {
            this.f73450l.f82883b.O();
        }
    }

    private void Z1() {
        if (this.f73456r.K0() == null || !this.f73456r.K0().isMasterDevice()) {
            FeedBackWebActivity.g4(getActivity());
        } else {
            new ContactUsTipsFragment().show(getParentFragmentManager(), ContactUsTipsFragment.class.getName());
        }
    }

    private void a2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).h(false).A(R.drawable.mp_svg_nav_info).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_node_connection_optimize_tip).g(new u5(this)).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    private void b2() {
        new x2.b(requireContext()).m(R.string.dashboard_reboot_tip).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_reboot, new w5(this)).O();
    }

    private g<Intent> y1() {
        return registerForActivityResult(new b.n(), new t5(this));
    }

    private void z1() {
        new CpeProfileListFragment().show(getChildFragmentManager(), CpeProfileListFragment.class.getName());
    }

    public void V1(int i10) {
        this.f73450l.f82883b.setVisibility(i10);
        this.f73450l.f82885d.setVisibility(i10);
    }

    public void W1(int i10) {
        this.f73450l.f82887f.setVisibility(i10);
    }

    public void X1() {
        if (this.f73454p) {
            this.f73450l.f82889h.setVisibility(0);
            V1(8);
            return;
        }
        this.f73450l.f82889h.setVisibility(8);
    }

    public void Y1(SpannableString spannableString) {
        this.f73450l.f82886e.setText(spannableString);
        this.f73450l.f82886e.setClickable(true);
        this.f73450l.f82886e.setMovementMethod(d.H().I());
    }

    /* access modifiers changed from: protected */
    public void c2() {
        this.f73456r.S0().j(getViewLifecycleOwner(), new r5(this));
        if (this.f73456r.x2()) {
            this.f73450l.f82883b.setInProgress(true);
        }
        this.f73456r.D1().j(getViewLifecycleOwner(), new s5(this));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f73456r = (f1) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(f1.class);
        L1();
        this.f73451m.notifyDataSetChanged();
        c2();
    }

    public void onClick(View view) {
        if (this.f73458t == null) {
            this.f73458t = new c();
        }
        if (!this.f73458t.b(sb.d.b("com/tplink/tpm5/component/network/device/view/DeviceStatusFragment", "onClick", new Object[]{view}))) {
            int id2 = view.getId();
            if (id2 == R.id.check_again_btn) {
                if (EnumDeviceInternetErrorType.CPE_DATA_DISABLE.equals(EnumDeviceInternetErrorType.fromString(getArguments().getString(f73446w)))) {
                    this.f73456r.n4(true);
                } else {
                    this.f73456r.h4();
                }
            } else if (id2 == R.id.more_help_btn) {
                if (this.f73452n != null) {
                    Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
                    intent.putExtra("url", this.f73455q ? "https://www.tp-link.com/en/support/faq/1898/?app=deco" : "https://www.tp-link.com/en/support/faq/2428/?app=deco");
                    startActivity(intent);
                }
            } else if (id2 == R.id.wifi_schedule_turnoff_btn) {
                T0("tplink://modular.platform/feature/more/ecomode/general");
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: x1 */
    public j9 q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable @androidx.annotation.Nullable ViewGroup viewGroup, @Nullable @androidx.annotation.Nullable Bundle bundle) {
        j9 d10 = j9.d(layoutInflater, viewGroup, false);
        this.f73450l = d10;
        return d10;
    }
}
