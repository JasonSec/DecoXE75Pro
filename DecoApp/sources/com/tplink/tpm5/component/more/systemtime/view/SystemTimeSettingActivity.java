package com.tplink.tpm5.component.more.systemtime.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.systemtime.bean.SystemTimezoneBean;
import com.tplink.tpm5.component.more.systemtime.repository.bo.SystemTimeBean;
import com.tplink.tpm5.component.more.systemtime.viewmodel.f;
import com.tplink.tpm5.util.spannable.d;
import gk.u;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;

public class SystemTimeSettingActivity extends BaseActivity {

    /* renamed from: i1  reason: collision with root package name */
    private static final String f65404i1 = "--:--";
    private SimpleDateFormat Q;
    private SimpleDateFormat S;
    private TimeZone W;
    private String X;
    private u Y;
    private f Z;

    /* renamed from: b1  reason: collision with root package name */
    private c f65405b1;

    private void s2() {
        Bundle bundle = new Bundle();
        SystemTimezoneBean.TimezoneInfo timezoneInfo = new SystemTimezoneBean.TimezoneInfo();
        timezoneInfo.setName(this.X);
        timezoneInfo.setTimezone((this.W.getRawOffset() / 1000) / 60);
        bundle.putSerializable(TimezoneSelectFragment.O2, timezoneInfo);
        TimezoneSelectFragment timezoneSelectFragment = new TimezoneSelectFragment();
        timezoneSelectFragment.setArguments(bundle);
        timezoneSelectFragment.show(B0(), TimezoneSelectFragment.class.getName());
    }

    /* access modifiers changed from: private */
    public void t2(Boolean bool) {
        int i10 = 4;
        if (bool == null) {
            this.Y.f85585e.setText(d.H().j(this, R.string.common_placeholder_format, f65404i1, 40));
            this.Y.f85584d.setVisibility(4);
            this.Y.f85586f.setContentText((int) R.string.common_select);
            this.Y.f85586f.setEnabled(false);
            this.Y.f85586f.getTitle().setEnabled(false);
            return;
        }
        this.Y.f85586f.setEnabled(bool.booleanValue());
        this.Y.f85586f.getTitle().setEnabled(bool.booleanValue());
        TextView textView = this.Y.f85584d;
        if (bool.booleanValue()) {
            i10 = 0;
        }
        textView.setVisibility(i10);
        if (!bool.booleanValue()) {
            b.D(getString(R.string.system_time_obtain_fail_tip), this.Y.getRoot());
        }
    }

    private void u2() {
        TextView textView;
        l2(R.string.advanced_system_time_title);
        int i10 = 8;
        if (this.Z.o()) {
            this.Y.f85586f.setEnabled(this.Z.n());
            this.Y.f85586f.getTitle().setEnabled(this.Z.n());
            this.Y.f85586f.getContent().setEnabled(this.Z.n());
            textView = this.Y.f85582b.getRoot();
            if (this.Z.n()) {
                i10 = 0;
            }
        } else {
            this.Y.f85586f.setEnabled(true);
            this.Y.f85586f.getTitle().setEnabled(true);
            this.Y.f85586f.getContent().setEnabled(true);
            textView = this.Y.f85582b.getRoot();
        }
        textView.setVisibility(i10);
        this.Y.f85586f.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        if (this.f65405b1 == null) {
            this.f65405b1 = new c();
        }
        if (!this.f65405b1.b(sb.d.b("com/tplink/tpm5/component/more/systemtime/view/SystemTimeSettingActivity", "lambda$initView$0", new Object[]{view}))) {
            if (!this.Z.o() || !this.Z.n()) {
                s2();
            } else {
                onPageReadOnly(this.Y.getRoot());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String w2(String str) {
        return g.s(this.Y.f85585e.getText().toString(), str);
    }

    private void x2() {
        this.Z.h();
    }

    /* access modifiers changed from: private */
    public void y2(k<SystemTimeBean> kVar) {
        SystemTimeBean c10;
        if (kVar != null && kVar.g() && kVar.i()) {
            b.D(getString(R.string.common_save_failed), this.Y.getRoot());
        } else if (kVar != null && kVar.c() != null && (c10 = kVar.c()) != null) {
            if (!(c10.getTime() == null || c10.getTimezone() == null)) {
                this.Q = new SimpleDateFormat("dd, yyyy", Locale.getDefault());
                this.S = PlatformUtils.h(this) ? new SimpleDateFormat("HH:mm", Locale.getDefault()) : new SimpleDateFormat("hh:mm", Locale.getDefault());
                TimeZone timeZone = TimeZone.getTimeZone(c10.getRealRegion());
                this.W = timeZone;
                this.Q.setTimeZone(timeZone);
                this.S.setTimeZone(this.W);
                z2(Long.valueOf(c10.getTime().longValue() * 1000));
            }
            if (c10.getRegion() != null) {
                String region = c10.getRegion();
                this.X = region;
                this.Y.f85586f.setContentText(region.substring(region.lastIndexOf(47) + 1));
            }
        }
    }

    /* access modifiers changed from: private */
    public void z2(Long l10) {
        int i10;
        d dVar;
        Timestamp timestamp = new Timestamp(l10.longValue());
        Calendar instance = Calendar.getInstance(this.W);
        instance.setTime(new Date(l10.longValue()));
        this.Y.f85584d.setText(getResources().getStringArray(R.array.family_care_weekday_short)[instance.get(7) - 1] + ", " + getResources().getStringArray(R.array.month_short)[instance.get(2)] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.Q.format(timestamp));
        if (PlatformUtils.h(this)) {
            this.Y.f85585e.setText(d.H().j(this, R.string.common_placeholder_format, this.S.format(timestamp), 40));
        } else {
            String format = this.S.format(timestamp);
            if (instance.get(11) < 12) {
                dVar = d.H();
                i10 = R.string.family_care_time_limit_am;
            } else {
                dVar = d.H();
                i10 = R.string.family_care_time_limit_pm;
            }
            this.Y.f85585e.setText(dVar.j(this, i10, format, 40));
        }
        g.g(this.Y.f85583c).r(new a(this, getResources().getStringArray(R.array.string_weekday_long)[instance.get(7) - 1] + ", " + getResources().getStringArray(R.array.month_long)[instance.get(2)] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.Q.format(timestamp)));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Z = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(f.class);
        u2();
        x2();
        this.Z.i().j(this, new c(this));
        this.Z.k().j(this, new d(this));
        this.Z.j().j(this, new e(this));
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        u c10 = u.c(getLayoutInflater());
        this.Y = c10;
        setContentView((View) c10.getRoot());
    }
}
