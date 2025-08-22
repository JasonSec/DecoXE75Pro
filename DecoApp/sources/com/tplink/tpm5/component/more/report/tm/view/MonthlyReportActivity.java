package com.tplink.tpm5.component.more.report.tm.view;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import ci.g;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.account.accessibility.AccessibilityManager;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.datasetting.FlowUnitUtils;
import com.tplink.tpm5.component.more.report.tm.adapter.d;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.component.network.message.repository.bo.content.ClientSpendOnlineBeanV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.InternetHistoryBeanV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.MonthReportBeanV2;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import com.tplink.tpm5.util.extensions.b;
import gk.h4;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.Nullable;
import sb.c;

public class MonthlyReportActivity extends BaseActivity {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f64509b1 = "message_id";
    private final List<InternetHistoryBeanV2> Q = new ArrayList();
    private d S = null;
    private MonthReportBeanV2 W = null;
    private g X;
    private h4 Y;
    private c Z;

    private static int p2(EnumTMPClientType enumTMPClientType) {
        return b.q(enumTMPClientType != null ? enumTMPClientType.getName() : "");
    }

    private void q2() {
        TMPMessageBean e10 = this.X.e(getIntent().getStringExtra("message_id"));
        this.W = e10 == null ? null : e10.getMonthReportV1Bean();
    }

    private String r2(String str) {
        try {
            Date parse = new SimpleDateFormat("MM", Locale.getDefault()).parse(str);
            return parse != null ? new SimpleDateFormat("MMMM", Locale.getDefault()).format(parse) : "";
        } catch (ParseException e10) {
            e10.printStackTrace();
            return str;
        }
    }

    private SpannableString s2(int i10) {
        String str;
        String str2;
        String format;
        String str3 = "%s " + getString(R.string.speedtest_unit_hour);
        String str4 = "%s " + getString(R.string.common_hours);
        String str5 = "%s " + getString(R.string.common_unit_minute_title);
        String str6 = "%s " + getString(R.string.common_unit_minutes_title);
        float f10 = ((float) i10) / 60.0f;
        if (i10 > 0) {
            if (i10 == 1) {
                format = String.format(Locale.getDefault(), "%d", new Object[]{Integer.valueOf(i10)});
                str4 = str5;
            } else if (i10 < 60) {
                str = String.format(Locale.getDefault(), "%d", new Object[]{Integer.valueOf(i10)});
                str4 = str6;
                return com.tplink.tpm5.util.spannable.d.H().s(str4, str, "sans-serif-medium", (int) (AccessibilityManager.f58274a.g() * 14.0f), ContextCompat.getColor(this, nk.b.h(this)));
            } else if (i10 == 60) {
                str2 = String.format(Locale.getDefault(), "%d", new Object[]{Integer.valueOf((int) f10)});
            } else {
                format = String.format(Locale.getDefault(), "%.1f", new Object[]{Float.valueOf(f10)});
            }
            str = format;
            return com.tplink.tpm5.util.spannable.d.H().s(str4, str, "sans-serif-medium", (int) (AccessibilityManager.f58274a.g() * 14.0f), ContextCompat.getColor(this, nk.b.h(this)));
        }
        str3 = "%s";
        str2 = "0";
        str = str2;
        str4 = str3;
        return com.tplink.tpm5.util.spannable.d.H().s(str4, str, "sans-serif-medium", (int) (AccessibilityManager.f58274a.g() * 14.0f), ContextCompat.getColor(this, nk.b.h(this)));
    }

    private void t2() {
        TextView textView;
        int spendOnlineTime;
        if (this.W.getSpendOnlineTopList().isEmpty()) {
            this.Y.f82326s.setVisibility(8);
        } else if (this.W.getSpendOnlineTopList().size() == 1) {
            this.Y.f82328u.getRoot().setVisibility(8);
            this.Y.f82329v.getRoot().setVisibility(8);
            this.Y.f82321n.setText(R.string.message_monthly_spent_online_title);
            ClientSpendOnlineBeanV2 clientSpendOnlineBeanV2 = this.W.getSpendOnlineTopList().get(0);
            this.Y.f82327t.f85518c.setImageResource(p2(clientSpendOnlineBeanV2.getClientType()));
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(clientSpendOnlineBeanV2.getOwnerName()) && !clientSpendOnlineBeanV2.getOwnerName().equalsIgnoreCase("unknown")) {
                sb2.append(clientSpendOnlineBeanV2.getDisplayOwnerName());
                sb2.append("'s ");
            }
            sb2.append(clientSpendOnlineBeanV2.getClientName());
            this.Y.f82327t.f85519d.setText(sb2.toString());
            this.Y.f82327t.f85520e.setText(s2(clientSpendOnlineBeanV2.getSpendOnlineTime()));
        } else {
            if (this.W.getSpendOnlineTopList().size() == 2) {
                this.Y.f82329v.getRoot().setVisibility(8);
                this.Y.f82321n.setText(R.string.message_monthly_spent_online_title);
                ClientSpendOnlineBeanV2 clientSpendOnlineBeanV22 = this.W.getSpendOnlineTopList().get(0);
                ClientSpendOnlineBeanV2 clientSpendOnlineBeanV23 = this.W.getSpendOnlineTopList().get(1);
                this.Y.f82327t.f85518c.setImageResource(p2(clientSpendOnlineBeanV22.getClientType()));
                StringBuilder sb3 = new StringBuilder();
                if (!TextUtils.isEmpty(clientSpendOnlineBeanV22.getOwnerName()) && !clientSpendOnlineBeanV22.getOwnerName().equalsIgnoreCase("unknown")) {
                    sb3.append(clientSpendOnlineBeanV22.getDisplayOwnerName());
                    sb3.append("'s ");
                }
                sb3.append(clientSpendOnlineBeanV22.getClientName());
                this.Y.f82327t.f85519d.setText(sb3.toString());
                this.Y.f82327t.f85520e.setText(s2(clientSpendOnlineBeanV22.getSpendOnlineTime()));
                this.Y.f82328u.f85518c.setImageResource(p2(clientSpendOnlineBeanV23.getClientType()));
                StringBuilder sb4 = new StringBuilder();
                if (!TextUtils.isEmpty(clientSpendOnlineBeanV23.getOwnerName()) && !clientSpendOnlineBeanV23.getOwnerName().equalsIgnoreCase("unknown")) {
                    sb4.append(clientSpendOnlineBeanV23.getDisplayOwnerName());
                    sb4.append("'s ");
                }
                sb4.append(clientSpendOnlineBeanV23.getClientName());
                this.Y.f82328u.f85519d.setText(sb4.toString());
                textView = this.Y.f82328u.f85520e;
                spendOnlineTime = clientSpendOnlineBeanV23.getSpendOnlineTime();
            } else {
                this.Y.f82321n.setText(R.string.message_monthly_spent_online_top_three_title);
                ClientSpendOnlineBeanV2 clientSpendOnlineBeanV24 = this.W.getSpendOnlineTopList().get(0);
                ClientSpendOnlineBeanV2 clientSpendOnlineBeanV25 = this.W.getSpendOnlineTopList().get(1);
                ClientSpendOnlineBeanV2 clientSpendOnlineBeanV26 = this.W.getSpendOnlineTopList().get(2);
                this.Y.f82327t.f85518c.setImageResource(p2(clientSpendOnlineBeanV24.getClientType()));
                StringBuilder sb5 = new StringBuilder();
                if (!TextUtils.isEmpty(clientSpendOnlineBeanV24.getOwnerName()) && !clientSpendOnlineBeanV24.getOwnerName().equalsIgnoreCase("unknown")) {
                    sb5.append(clientSpendOnlineBeanV24.getDisplayOwnerName());
                    sb5.append("'s ");
                }
                sb5.append(clientSpendOnlineBeanV24.getClientName());
                this.Y.f82327t.f85519d.setText(sb5.toString());
                this.Y.f82327t.f85520e.setText(s2(clientSpendOnlineBeanV24.getSpendOnlineTime()));
                this.Y.f82328u.f85518c.setImageResource(p2(clientSpendOnlineBeanV25.getClientType()));
                StringBuilder sb6 = new StringBuilder();
                if (!TextUtils.isEmpty(clientSpendOnlineBeanV25.getOwnerName()) && !clientSpendOnlineBeanV25.getOwnerName().equalsIgnoreCase("unknown")) {
                    sb6.append(clientSpendOnlineBeanV25.getDisplayOwnerName());
                    sb6.append("'s ");
                }
                sb6.append(clientSpendOnlineBeanV25.getClientName());
                this.Y.f82328u.f85519d.setText(sb6.toString());
                this.Y.f82328u.f85520e.setText(s2(clientSpendOnlineBeanV25.getSpendOnlineTime()));
                this.Y.f82329v.f85518c.setImageResource(p2(clientSpendOnlineBeanV26.getClientType()));
                StringBuilder sb7 = new StringBuilder();
                if (!TextUtils.isEmpty(clientSpendOnlineBeanV26.getOwnerName()) && !clientSpendOnlineBeanV26.getOwnerName().equalsIgnoreCase("unknown")) {
                    sb7.append(clientSpendOnlineBeanV26.getDisplayOwnerName());
                    sb7.append("'s ");
                }
                sb7.append(clientSpendOnlineBeanV26.getClientName());
                this.Y.f82329v.f85519d.setText(sb7.toString());
                textView = this.Y.f82329v.f85520e;
                spendOnlineTime = clientSpendOnlineBeanV26.getSpendOnlineTime();
            }
            textView.setText(s2(spendOnlineTime));
        }
    }

    private void u2() {
        List<InternetHistoryBeanV2> internet_history = this.W.getInternet_history();
        if (internet_history == null || internet_history.isEmpty()) {
            this.Y.f82314g.setVisibility(8);
            return;
        }
        for (InternetHistoryBeanV2 next : internet_history) {
            if (next.getMostVisitedAppWebsiteList() != null && !next.getMostVisitedAppWebsiteList().isEmpty()) {
                this.Q.add(next);
            }
        }
        this.S.m(this.Q);
    }

    private void v2() {
        int highestSpeed = this.W.getHighestSpeed();
        int newConnectedDevicesCount = this.W.getNewConnectedDevicesCount();
        int attacksBlockedCount = this.W.getAttacksBlockedCount();
        if (highestSpeed > 0) {
            this.Y.f82323p.setText(FlowUnitUtils.n((double) highestSpeed));
            this.Y.f82324q.setText(FlowUnitUtils.m((long) highestSpeed));
        } else {
            this.Y.f82323p.setText("0");
            this.Y.f82324q.setVisibility(8);
        }
        this.Y.f82319l.setText(String.valueOf(newConnectedDevicesCount));
        this.Y.f82313f.setText(String.valueOf(attacksBlockedCount));
    }

    private void w2() {
        l2(R.string.message_monthly_report_title);
        d dVar = new d();
        this.S = dVar;
        dVar.o(new b(this));
        this.Y.f82314g.setAdapter(this.S);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/report/tm/view/MonthlyReportActivity", "lambda$initView$1", new Object[]{view}))) {
            a.p(this, String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{(String) view.getTag()}));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            this.S.n(true);
        }
    }

    private void z2() {
        if (this.W != null) {
            this.Y.f82317j.setVisibility(8);
            this.Y.f82320m.setVisibility(0);
            this.Y.f82316i.setVisibility(0);
            this.Y.f82326s.setVisibility(0);
            this.Y.f82311d.setVisibility(0);
            this.Y.f82314g.setVisibility(0);
            TCAccountBean c10 = this.X.c();
            String nickName = c10.getNickName();
            if (TextUtils.isEmpty(nickName)) {
                nickName = c10.getUserName();
            }
            if (TextUtils.isEmpty(nickName)) {
                nickName = c10.getCloudUserName();
            }
            this.Y.f82320m.setText(String.format(getString(R.string.message_monthly_username_title), new Object[]{nickName}));
            MonthReportBeanV2 monthReportBeanV2 = this.W;
            if (monthReportBeanV2 != null) {
                if (monthReportBeanV2.getHighestSpeed() <= 0) {
                    this.Y.f82322o.setVisibility(8);
                    this.Y.f82323p.setVisibility(8);
                    this.Y.f82324q.setVisibility(8);
                    this.Y.f82309b.setVisibility(8);
                }
                if (this.W.getNewConnectedDevicesCount() <= 0) {
                    this.Y.f82318k.setVisibility(8);
                    this.Y.f82319l.setVisibility(8);
                    this.Y.f82309b.setVisibility(8);
                }
                if (this.W.getAttacksBlockedCount() <= 0) {
                    this.Y.f82312e.setVisibility(8);
                    this.Y.f82313f.setVisibility(8);
                    this.Y.f82310c.setVisibility(8);
                }
                t2();
                String r22 = r2(this.W.getMonth());
                String year = this.W.getYear();
                this.Y.f82316i.setText(String.format(getString(R.string.message_monthly_detail_content), new Object[]{r22, year}));
                v2();
                u2();
            }
            this.P.a(this.Y.f82325r, IAMPageId.PAGE_SD_REPORT);
            return;
        }
        this.Y.f82325r.setVisibility(8);
        this.Y.f82317j.setVisibility(0);
        this.Y.f82320m.setVisibility(8);
        this.Y.f82316i.setVisibility(8);
        this.Y.f82326s.setVisibility(8);
        this.Y.f82311d.setVisibility(8);
        this.Y.f82314g.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.X = (g) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(g.class);
        q2();
        z2();
        this.X.d().j(this, new a(this));
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        h4 c10 = h4.c(getLayoutInflater());
        this.Y = c10;
        setContentView((View) c10.getRoot());
        w2();
    }
}
