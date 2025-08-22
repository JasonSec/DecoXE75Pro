package yg;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.dslstatus.repository.b;
import com.tplink.tpm5.component.more.dslstatus.repository.bo.result.DslStatusResult;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import xg.a;

public class f extends h {

    /* renamed from: k  reason: collision with root package name */
    private static final int f68426k = 30;

    /* renamed from: l  reason: collision with root package name */
    private static final int f68427l = 60;

    /* renamed from: e  reason: collision with root package name */
    private final b f68428e;

    /* renamed from: f  reason: collision with root package name */
    private final List<a> f68429f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final List<a> f68430g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final d0<List<a>> f68431h;

    /* renamed from: i  reason: collision with root package name */
    private final d0<List<a>> f68432i;

    /* renamed from: j  reason: collision with root package name */
    private io.reactivex.disposables.b f68433j;

    public f(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<a>> d0Var = new d0<>();
        this.f68431h = d0Var;
        d0<List<a>> d0Var2 = new d0<>();
        this.f68432i = d0Var2;
        this.f68433j = null;
        b bVar = (b) t.a(this.f60585c, b.class);
        this.f68428e = bVar;
        d0Var.r(bVar.f(), new d(this));
        d0Var2.r(bVar.f(), new d(this));
    }

    private String h(Integer num) {
        return (num == null || num.intValue() < 0) ? getApplication().getString(R.string.common_no_info) : Integer.toString(num.intValue());
    }

    private String i(String str) {
        return TextUtils.isEmpty(str) ? getApplication().getString(R.string.common_no_info) : str;
    }

    private String l(String str) {
        Application application;
        int i10;
        if (TextUtils.isEmpty(str)) {
            return getApplication().getString(R.string.common_no_info);
        }
        if ("connected".equals(str)) {
            application = getApplication();
            i10 = R.string.m6_automation_add_new_task_trigger_complete_connected;
        } else {
            application = getApplication();
            i10 = R.string.common_unconnected;
        }
        return application.getString(i10);
    }

    private String m(DslStatusResult.LineQualityBean.QualityBean qualityBean, boolean z10, int i10) {
        if (qualityBean == null) {
            return getApplication().getString(R.string.common_no_info);
        }
        return n(z10 ? qualityBean.getUpstream() : qualityBean.getDownstream(), i10);
    }

    private String n(Integer num, int i10) {
        if (num == null || num.intValue() < 0) {
            return getApplication().getString(R.string.common_no_info);
        }
        return getApplication().getString(i10, new Object[]{Integer.toString(num.intValue())});
    }

    private String o(Integer num) {
        if (num == null || num.intValue() < 0) {
            return getApplication().getString(R.string.common_no_info);
        }
        StringBuilder sb2 = new StringBuilder();
        int intValue = num.intValue() / 1440;
        int intValue2 = num.intValue() / 60;
        int intValue3 = num.intValue() % 60;
        if (intValue > 0) {
            sb2.append(getApplication().getString(intValue == 1 ? R.string.home_care_day_unit : R.string.home_care_days_unit, new Object[]{Integer.toString(intValue)}));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        if (intValue2 > 0) {
            sb2.append(intValue2 == 1 ? Integer.valueOf(R.string.common_hour) : getApplication().getString(R.string.family_care_hour_plural, new Object[]{Integer.toString(intValue2)}));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        if (intValue3 > 0) {
            sb2.append(intValue3);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(getApplication().getString(intValue2 == 1 ? R.string.common_minute : R.string.common_minutes));
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        if (TextUtils.isEmpty(sb2.toString())) {
            sb2.append(getApplication().getString(R.string.family_care_min_plural, new Object[]{Integer.toString(0)}));
        }
        return sb2.toString();
    }

    private void p(DslStatusResult.DslStatusBean dslStatusBean) {
        this.f68429f.add(new a(R.string.advanced_dsl_setting_dsl_modulation, i(dslStatusBean.getModulationType())));
        this.f68429f.add(new a(R.string.dsl_status_uptime, o(dslStatusBean.getUptime())));
        if (dslStatusBean.getLineCoding() != null) {
            this.f68429f.add(new a(R.string.dsl_status_line_coding, i(dslStatusBean.getLineCoding())));
        }
        this.f68429f.add(new a(R.string.dsl_status_line_status, l(dslStatusBean.getLineStatus())));
        if (dslStatusBean.getCuts() != null) {
            this.f68429f.add(new a(R.string.dsl_status_number_of_cuts, h(dslStatusBean.getCuts())));
        }
        if (dslStatusBean.getLinkState() != null) {
            this.f68429f.add(new a(R.string.dsl_status_link_power_state, i(dslStatusBean.getLinkState())));
        }
        if (dslStatusBean.getAnnexType() != null) {
            this.f68429f.add(new a(R.string.advanced_dsl_setting_annex_type, i(dslStatusBean.getAnnexType())));
        }
    }

    /* access modifiers changed from: private */
    public void q(DslStatusResult dslStatusResult) {
        if (dslStatusResult != null) {
            this.f68429f.clear();
            this.f68430g.clear();
            if (dslStatusResult.getDslStatus() != null) {
                p(dslStatusResult.getDslStatus());
            }
            if (dslStatusResult.getLineQuality() != null) {
                r(dslStatusResult.getLineQuality());
            }
            this.f68431h.q(this.f68429f);
            this.f68432i.q(this.f68430g);
        }
    }

    private void r(DslStatusResult.LineQualityBean lineQualityBean) {
        this.f68430g.add(new a(R.string.dsl_status_cur_rate, m(lineQualityBean.getCurRate(), true, R.string.common_unit_kbps), m(lineQualityBean.getCurRate(), false, R.string.common_unit_kbps)));
        this.f68430g.add(new a(R.string.dsl_status_max_rate, m(lineQualityBean.getMaxRate(), true, R.string.common_unit_kbps), m(lineQualityBean.getMaxRate(), false, R.string.common_unit_kbps)));
        this.f68430g.add(new a(R.string.dsl_status_snr_margin, m(lineQualityBean.getSnrMargin(), true, R.string.common_unit_db), m(lineQualityBean.getSnrMargin(), false, R.string.common_unit_db)));
        this.f68430g.add(new a(R.string.dsl_status_attenuation, m(lineQualityBean.getAttenuation(), true, R.string.common_unit_db), m(lineQualityBean.getAttenuation(), false, R.string.common_unit_db)));
        if (lineQualityBean.getPower() != null) {
            this.f68430g.add(new a(R.string.dsl_status_power, m(lineQualityBean.getPower(), true, R.string.common_unit_dbm), m(lineQualityBean.getPower(), false, R.string.common_unit_dbm)));
        }
        if (lineQualityBean.getErrors() != null) {
            this.f68430g.add(new a(R.string.dsl_status_errors, m(lineQualityBean.getErrors(), true, R.string.common_unit_pkts), m(lineQualityBean.getErrors(), false, R.string.common_unit_pkts)));
        }
        if (lineQualityBean.getCrcErrors() != null) {
            this.f68430g.add(new a(R.string.dsl_status_crc_errors, n(lineQualityBean.getCrcErrors(), R.string.common_unit_pkts)));
        }
        if (lineQualityBean.getDmtFrameBytes() != null) {
            this.f68430g.add(new a(R.string.dsl_status_dmt_frame_bytes, n(lineQualityBean.getDmtFrameBytes(), R.string.common_unit_bytes)));
        }
        if (lineQualityBean.getRsCodeBytes() != null) {
            this.f68430g.add(new a(R.string.dsl_status_rs_code_bytes, n(lineQualityBean.getRsCodeBytes(), R.string.common_unit_bytes)));
        }
        if (lineQualityBean.getDmtRsSize() != null) {
            this.f68430g.add(new a(R.string.dsl_status_dmt_rs_size, h(lineQualityBean.getDmtRsSize())));
        }
        if (lineQualityBean.getInterleaveDepth() != null) {
            this.f68430g.add(new a(R.string.dsl_status_interlever_depth, h(lineQualityBean.getInterleaveDepth())));
        }
        if (lineQualityBean.getDelay() != null) {
            this.f68430g.add(new a(R.string.dsl_status_delay, n(lineQualityBean.getDelay(), R.string.common_unit_ms)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 s(Long l10) throws Exception {
        return this.f68428e.g();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 t(int i10, long j10, Throwable th2) throws Exception {
        return ta.a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay(((long) i10) - j10, TimeUnit.SECONDS);
    }

    private void w(long j10) {
        y();
        int i10 = this.f60585c.G() ? 60 : 30;
        this.f68433j = z.timer(j10, TimeUnit.SECONDS).flatMap(new a(this)).retryWhen(new b(i10, j10)).repeatWhen(new c(i10, j10)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public LiveData<List<a>> j() {
        return this.f68431h;
    }

    public LiveData<List<a>> k() {
        return this.f68432i;
    }

    public void x() {
        w(0);
    }

    public void y() {
        io.reactivex.disposables.b bVar = this.f68433j;
        if (bVar != null) {
            bVar.dispose();
            this.f68433j = null;
        }
    }
}
