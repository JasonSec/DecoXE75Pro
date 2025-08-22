package com.tplink.tpm5.component.network.message.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import com.tplink.apps.feature.report.view.HomeCareAviraReportActivity;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.network.message.adapter.k;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import com.tplink.tpm5.component.network.message.view.WebAccessFragment;
import com.tplink.tpm5.component.network.message.view.base.BaseMessageActivity;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.params.IgnoreRequestParams;
import gk.g4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.d1;

public class MessageListActivity extends BaseMessageActivity<g4> {
    private k S = null;
    private String W;
    private Map<String, ArrayList<MessageListItem>> X = new HashMap();

    class a implements k.d {
        a() {
        }

        public void a(View view) {
            MessageListActivity.this.k3(view);
        }

        public void b(View view) {
            MessageListActivity.this.m3(view);
        }

        public void c(View view) {
            MessageListActivity.this.l3(view);
        }

        public void onClick(View view) {
            MessageListActivity.this.l3(view);
        }
    }

    class b implements WebAccessFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f74166a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f74167b;

        b(String str, String str2) {
            this.f74166a = str;
            this.f74167b = str2;
        }

        public void a(String str) {
            MessageListActivity.this.p3(this.f74166a, str, IgnoreRequestParams.RequestType.WEBSITE, this.f74167b);
            MessageListActivity.this.Q.G0(this.f74167b, false);
            MessageListActivity.this.t3();
        }

        public void b(String str) {
            MessageListActivity.this.Q.l(this.f74166a, str);
            MessageListActivity.this.Q.G0(this.f74167b, true);
            MessageListActivity.this.t3();
        }
    }

    private void T2(String str, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.Q.v0(z10, arrayList);
    }

    private void V2(MessageListItem messageListItem) {
        if (messageListItem != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (EnumTMPMessageType.NEW_REPORT_V1 == messageListItem.centerMessage.getMessageType()) {
                arrayList2.add(messageListItem.centerMessage.getMessageId());
            } else {
                arrayList.add(messageListItem.centerMessage.getMessageId());
            }
            if (!arrayList.isEmpty()) {
                this.Q.r0(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                this.Q.s0(arrayList2);
            }
            ArrayList arrayList3 = this.X.get(this.W);
            arrayList3.remove(messageListItem);
            u3(arrayList3);
        }
    }

    private void W2() {
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("messageType");
            this.W = stringExtra;
            l2(X2(stringExtra));
            this.Q.B0();
            t3();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int X2(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -1981252875: goto L_0x00a0;
                case -1808932303: goto L_0x0096;
                case -1806217835: goto L_0x008c;
                case -934521548: goto L_0x0081;
                case -290017821: goto L_0x0076;
                case 104011: goto L_0x006b;
                case 124165914: goto L_0x0060;
                case 303390165: goto L_0x0056;
                case 641967053: goto L_0x004c;
                case 953529696: goto L_0x0042;
                case 1091043329: goto L_0x0037;
                case 1233513790: goto L_0x002b;
                case 1337476263: goto L_0x0020;
                case 1519883433: goto L_0x0014;
                case 1843485230: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x00ab
        L_0x0009:
            java.lang.String r0 = "network"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 7
            goto L_0x00ac
        L_0x0014:
            java.lang.String r0 = "low_connection"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 11
            goto L_0x00ac
        L_0x0020:
            java.lang.String r0 = "app_update"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 3
            goto L_0x00ac
        L_0x002b:
            java.lang.String r0 = "usage_alert"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 8
            goto L_0x00ac
        L_0x0037:
            java.lang.String r0 = "abnormalLogin"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 0
            goto L_0x00ac
        L_0x0042:
            java.lang.String r0 = "parental_controls"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 5
            goto L_0x00ac
        L_0x004c:
            java.lang.String r0 = "firmware_update"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 4
            goto L_0x00ac
        L_0x0056:
            java.lang.String r0 = "new_device"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 1
            goto L_0x00ac
        L_0x0060:
            java.lang.String r0 = "camera_security"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 10
            goto L_0x00ac
        L_0x006b:
            java.lang.String r0 = "iac"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 12
            goto L_0x00ac
        L_0x0076:
            java.lang.String r0 = "SUBSCRIPTION_EXPIRED"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 9
            goto L_0x00ac
        L_0x0081:
            java.lang.String r0 = "report"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 14
            goto L_0x00ac
        L_0x008c:
            java.lang.String r0 = "smart_home"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 2
            goto L_0x00ac
        L_0x0096:
            java.lang.String r0 = "network_security"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 6
            goto L_0x00ac
        L_0x00a0:
            java.lang.String r0 = "Deco.RenewalFail"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x00ab
            r2 = 13
            goto L_0x00ac
        L_0x00ab:
            r2 = -1
        L_0x00ac:
            switch(r2) {
                case 0: goto L_0x00e7;
                case 1: goto L_0x00e3;
                case 2: goto L_0x00df;
                case 3: goto L_0x00db;
                case 4: goto L_0x00d7;
                case 5: goto L_0x00d3;
                case 6: goto L_0x00cf;
                case 7: goto L_0x00cb;
                case 8: goto L_0x00c7;
                case 9: goto L_0x00c3;
                case 10: goto L_0x00bf;
                case 11: goto L_0x00bb;
                case 12: goto L_0x00b7;
                case 13: goto L_0x00b3;
                default: goto L_0x00af;
            }
        L_0x00af:
            r2 = 2131953352(0x7f1306c8, float:1.9543173E38)
            return r2
        L_0x00b3:
            r2 = 2131955050(0x7f130d6a, float:1.9546617E38)
            return r2
        L_0x00b7:
            r2 = 2131953099(0x7f1305cb, float:1.954266E38)
            return r2
        L_0x00bb:
            r2 = 2131954399(0x7f130adf, float:1.9545296E38)
            return r2
        L_0x00bf:
            r2 = 2131952531(0x7f130393, float:1.9541507E38)
            return r2
        L_0x00c3:
            r2 = 2131955052(0x7f130d6c, float:1.954662E38)
            return r2
        L_0x00c7:
            r2 = 2131953542(0x7f130786, float:1.9543558E38)
            return r2
        L_0x00cb:
            r2 = 2131952280(0x7f130298, float:1.9540998E38)
            return r2
        L_0x00cf:
            r2 = 2131954200(0x7f130a18, float:1.9544893E38)
            return r2
        L_0x00d3:
            r2 = 2131954878(0x7f130cbe, float:1.9546268E38)
            return r2
        L_0x00d7:
            r2 = 2131954124(0x7f1309cc, float:1.9544738E38)
            return r2
        L_0x00db:
            r2 = 2131953026(0x7f130582, float:1.9542511E38)
            return r2
        L_0x00df:
            r2 = 2131954237(0x7f130a3d, float:1.9544968E38)
            return r2
        L_0x00e3:
            r2 = 2131954795(0x7f130c6b, float:1.95461E38)
            return r2
        L_0x00e7:
            r2 = 2131959366(0x7f131e46, float:1.955537E38)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.message.view.MessageListActivity.X2(java.lang.String):int");
    }

    private void Y2() {
        this.Q.q(this, false);
        k kVar = new k(this, new ArrayList());
        this.S = kVar;
        kVar.setHasStableIds(true);
        this.S.G(new z(this));
        this.S.H(new a());
        this.S.C(new a0(this));
        ((g4) this.J).f82018c.setAdapter(this.S);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        MessageListItem messageListItem = (MessageListItem) view.getTag();
        if (messageListItem != null) {
            V2(messageListItem);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(MessageListItem messageListItem, AdapterView adapterView, View view, int i10, long j10) {
        V2(messageListItem);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(String str, String str2, int i10) {
        this.Q.t0(str, i10);
        this.Q.A0(str2, i10);
        t3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(String str, String str2, String str3, DialogInterface dialogInterface, int i10) {
        this.Q.V(str, str2);
        if (IgnoreRequestParams.RequestType.WEBSITE.equals(str2)) {
            this.Q.G0(str3, false);
        } else {
            this.Q.z0(str3);
        }
        t3();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 e3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(0);
        aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_surface));
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(String str) {
        this.S.D(this.Q.u());
        this.S.J(this.Q.R());
        if (str != null) {
            q3(str);
            t3();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 g3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h3(Pair pair) {
        if (pair != null) {
            t3();
            String string = ((Integer) pair.second).intValue() == 1 ? getString(R.string.client_approved_to_join_this_network, new Object[]{pair.first}) : ((Integer) pair.second).intValue() == 2 ? getString(R.string.client_rejected_to_join_this_network, new Object[]{pair.first}) : ((Integer) pair.second).intValue() == 3 ? getString(R.string.common_save_failed) : null;
            if (string != null) {
                TPSnackBar.p(((g4) this.J).getRoot(), string, new s());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i3(Map map) {
        ArrayList arrayList;
        if (map == null) {
            arrayList = null;
        } else {
            this.X = map;
            arrayList = (ArrayList) map.get(this.W);
        }
        u3(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(Pair pair) {
        Bundle bundle = new Bundle();
        bundle.putString(HomeCareAviraReportActivity.f38816b1, (String) pair.second);
        R1((String) pair.first, bundle);
    }

    /* access modifiers changed from: private */
    public boolean n3(View view) {
        MessageListItem messageListItem = (MessageListItem) view.getTag();
        if (messageListItem == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_delete, 0));
        new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).o(new v(this, messageListItem)).l(d0.f9815c).s();
        return true;
    }

    private void o3(String str, String str2, String str3) {
        ExtraTimeFragment A3 = ExtraTimeFragment.A3(str2);
        A3.show(B0(), ExtraTimeFragment.class.getName());
        A3.B3(new b0(this, str, str3));
    }

    private void q3(CharSequence charSequence) {
        TPSnackBar.p(((g4) this.J).getRoot(), charSequence, new y());
    }

    private void r3(String str, String str2, String str3, String str4) {
        WebAccessFragment C3 = WebAccessFragment.C3(str2, str3);
        C3.show(B0(), WebAccessFragment.class.getName());
        C3.E3(new b(str, str4));
    }

    private void s3() {
        this.Q.B().j(this, new c0(this));
        this.Q.s().j(this, new d0(this));
        this.Q.F().j(this, new t(this));
        this.Q.J().j(this, new u(this));
    }

    /* access modifiers changed from: private */
    public void t3() {
        this.Q.q(this, false);
    }

    private void u3(ArrayList<MessageListItem> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            ((g4) this.J).f82018c.setVisibility(8);
            ((g4) this.J).f82017b.setVisibility(0);
            return;
        }
        ((g4) this.J).f82017b.setVisibility(8);
        ((g4) this.J).f82018c.setVisibility(0);
        this.S.M(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<MessageListItem> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().centerMessage.getMessageId());
        }
        this.Q.E0(arrayList2);
    }

    /* access modifiers changed from: protected */
    /* renamed from: U2 */
    public g4 t1(@Nullable Bundle bundle) {
        return g4.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        super.e2(bundle);
        Y2();
        W2();
        s3();
    }

    /* access modifiers changed from: package-private */
    public void k3(View view) {
        MessageListItem messageListItem = (MessageListItem) view.getTag();
        this.S.L(messageListItem);
        if (EnumTMPMessageType.WEBSITE_ACCESS_EVENT == messageListItem.centerMessage.getMessageType()) {
            r3(messageListItem.centerMessage.getOwnerId(), messageListItem.centerMessage.getOwnerName(), messageListItem.centerMessage.getWebsite(), messageListItem.centerMessage.getMessageId());
        } else if (EnumTMPMessageType.EXTRA_TIME_EVENT == messageListItem.centerMessage.getMessageType()) {
            o3(messageListItem.centerMessage.getOwnerId(), messageListItem.centerMessage.getOwnerName(), messageListItem.centerMessage.getMessageId());
        } else if (EnumTMPMessageType.REQUEST_SCREEN_TIME == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.SKIP_TIME_CONTROL == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.UNLOCK_TERMINAL == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.RELIEVE_APP_LIMIT == messageListItem.centerMessage.getMessageType()) {
            this.Q.U(this, messageListItem.centerMessage.getMessageId(), messageListItem.centerMessage.getOwnerName(), messageListItem.centerMessage.getMessageType(), Integer.valueOf(messageListItem.centerMessage.getExtraTime()), true);
        } else if (EnumTMPMessageType.CLIENT_ACCESS_EVENT == messageListItem.centerMessage.getMessageType()) {
            T2(messageListItem.centerMessage.getMac(), true);
        }
    }

    /* access modifiers changed from: package-private */
    public void l3(View view) {
        MessageListItem messageListItem = (MessageListItem) view.getTag();
        this.S.L(messageListItem);
        y2(messageListItem);
        p.t().I0(this.W);
    }

    /* access modifiers changed from: package-private */
    public void m3(View view) {
        String ownerId;
        String ownerName;
        String messageId;
        String str;
        MessageListItem messageListItem = (MessageListItem) view.getTag();
        this.S.L(messageListItem);
        if (EnumTMPMessageType.WEBSITE_ACCESS_EVENT == messageListItem.centerMessage.getMessageType()) {
            ownerId = messageListItem.centerMessage.getOwnerId();
            ownerName = messageListItem.centerMessage.getOwnerName();
            messageId = messageListItem.centerMessage.getMessageId();
            str = IgnoreRequestParams.RequestType.WEBSITE;
        } else if (EnumTMPMessageType.EXTRA_TIME_EVENT == messageListItem.centerMessage.getMessageType()) {
            ownerId = messageListItem.centerMessage.getOwnerId();
            ownerName = messageListItem.centerMessage.getOwnerName();
            messageId = messageListItem.centerMessage.getMessageId();
            str = IgnoreRequestParams.RequestType.ONLINE_TIME;
        } else if (EnumTMPMessageType.REQUEST_SCREEN_TIME == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.SKIP_TIME_CONTROL == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.UNLOCK_TERMINAL == messageListItem.centerMessage.getMessageType() || EnumTMPMessageType.RELIEVE_APP_LIMIT == messageListItem.centerMessage.getMessageType()) {
            this.Q.U(this, messageListItem.centerMessage.getMessageId(), messageListItem.centerMessage.getOwnerName(), messageListItem.centerMessage.getMessageType(), Integer.valueOf(messageListItem.centerMessage.getExtraTime()), false);
            return;
        } else if (EnumTMPMessageType.CLIENT_ACCESS_EVENT == messageListItem.centerMessage.getMessageType()) {
            T2(messageListItem.centerMessage.getMac(), false);
            return;
        } else {
            return;
        }
        p3(ownerId, ownerName, str, messageId);
    }

    /* access modifiers changed from: package-private */
    public void p3(String str, String str2, String str3, String str4) {
        new x2.b(this).n(getString(R.string.home_care_refuse_request_today_content, new Object[]{str2, str2})).r(R.string.common_cancel, new w()).B(R.string.decline_all_requests, new x(this, str, str3, str4)).O();
    }
}
