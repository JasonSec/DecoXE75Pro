package com.tplink.tpm5.component.more.systemtime.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.systemtime.bean.SystemTimezoneBean;
import com.tplink.tpm5.component.more.systemtime.repository.bo.SystemTimeBean;
import com.tplink.tpm5.component.more.systemtime.viewmodel.f;
import gk.us;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import li.d;
import ub.b;

public class TimezoneSelectFragment extends BaseMvvmModalSheet<us> {
    public static final String O2 = "selected_timezone";
    /* access modifiers changed from: private */
    public final List<SystemTimezoneBean.TimezoneInfo> V1 = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: b2  reason: collision with root package name */
    public SystemTimezoneBean.TimezoneInfo f65406b2;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public d f65407i2;

    /* renamed from: v2  reason: collision with root package name */
    private ub.b<SystemTimezoneBean.TimezoneInfo> f65408v2;

    /* renamed from: w2  reason: collision with root package name */
    private f f65409w2;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f65410x2 = false;

    /* renamed from: y2  reason: collision with root package name */
    private final Runnable f65411y2 = new a();

    class a implements Runnable {
        a() {
        }

        public void run() {
            ((us) TimezoneSelectFragment.this.Y).f85810c.setLoading(false);
            ((us) TimezoneSelectFragment.this.Y).f85810c.setVisibility(8);
            TimezoneSelectFragment.this.f65407i2.q(TimezoneSelectFragment.this.V1, TimezoneSelectFragment.this.f65406b2);
            ((us) TimezoneSelectFragment.this.Y).f85809b.scrollToPosition(TimezoneSelectFragment.this.f65407i2.i());
        }
    }

    class b implements b.a<SystemTimezoneBean.TimezoneInfo> {
        b() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(CompoundButton compoundButton, boolean z10, boolean z11) {
            SystemTimezoneBean.TimezoneInfo unused = TimezoneSelectFragment.this.f65406b2 = (SystemTimezoneBean.TimezoneInfo) compoundButton.getTag();
            TimezoneSelectFragment.this.f65407i2.r(TimezoneSelectFragment.this.f65406b2);
            TimezoneSelectFragment.this.h2(Boolean.TRUE);
            ((us) TimezoneSelectFragment.this.Y).f85809b.scrollToPosition(TimezoneSelectFragment.this.V1.indexOf(TimezoneSelectFragment.this.f65406b2));
            f0 u10 = TimezoneSelectFragment.this.getChildFragmentManager().u();
            Fragment s02 = TimezoneSelectFragment.this.getChildFragmentManager().s0(TPSearchBar.f46655w3);
            Objects.requireNonNull(s02);
            u10.B(s02).q();
        }

        public int c(int i10) {
            return R.layout.item_search_default;
        }

        /* renamed from: f */
        public void b(SystemTimezoneBean.TimezoneInfo timezoneInfo, ub.c cVar, int i10, int i11) {
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) cVar.T(R.id.region);
            int timezone = timezoneInfo.getTimezone() / 60;
            int timezone2 = timezoneInfo.getTimezone() % 60;
            String format = String.format(Locale.US, "%+03d:%02d", new Object[]{Integer.valueOf(timezone), Integer.valueOf(timezone2)});
            tPSingleLineItemView.getTitle().setText(TimezoneSelectFragment.this.getResources().getString(R.string.advanced_system_timezone_name, new Object[]{format, timezoneInfo.getName()}));
            tPSingleLineItemView.getActionRadio().setTag(timezoneInfo);
            cVar.f13134a.setTag(timezoneInfo);
            tPSingleLineItemView.getActionRadio().setOnUserCheckedChangeListener(new n(this));
            TimezoneSelectFragment.this.V3(tPSingleLineItemView, timezone, timezone2, timezoneInfo.getName());
        }
    }

    class c implements TPMaterialSearchView.f {
        c() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            return true;
        }
    }

    /* access modifiers changed from: private */
    public void K3(List<SystemTimezoneBean.TimezoneInfo> list) {
        if (list != null) {
            this.V1.clear();
            this.V1.addAll(list);
            Collections.sort(this.V1, new f());
            ((us) this.Y).f85809b.postDelayed(this.f65411y2, 200);
        }
    }

    /* access modifiers changed from: private */
    public void M3(@NonNull String str) {
        List arrayList;
        ub.b<SystemTimezoneBean.TimezoneInfo> bVar;
        if (str.isEmpty()) {
            bVar = this.f65408v2;
            arrayList = this.V1;
        } else {
            arrayList = new ArrayList();
            for (SystemTimezoneBean.TimezoneInfo next : this.V1) {
                String format = String.format(Locale.US, "%+03d:%02d", new Object[]{Integer.valueOf(next.getTimezone() / 60), Integer.valueOf(next.getTimezone() % 60)});
                if (next.getName().toLowerCase().contains(str.toLowerCase()) || format.toLowerCase().contains(str.toLowerCase())) {
                    arrayList.add(next);
                }
            }
            bVar = this.f65408v2;
        }
        bVar.l(arrayList);
    }

    private void N3() {
        SystemTimezoneBean.TimezoneInfo timezoneInfo;
        if (getArguments() != null && (timezoneInfo = (SystemTimezoneBean.TimezoneInfo) getArguments().getSerializable(O2)) != null) {
            this.f65410x2 = true;
            this.f65406b2 = timezoneInfo;
        }
    }

    private void O3() {
        d dVar = new d(new ArrayList(), this.f65406b2);
        this.f65407i2 = dVar;
        dVar.setHasStableIds(true);
        ((us) this.Y).f85809b.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((us) this.Y).f85809b.setAdapter(this.f65407i2);
        this.f65407i2.p(new j(this));
        U3();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int P3(SystemTimezoneBean.TimezoneInfo timezoneInfo, SystemTimezoneBean.TimezoneInfo timezoneInfo2) {
        return timezoneInfo.getTimezone() != timezoneInfo2.getTimezone() ? timezoneInfo.getTimezone() - timezoneInfo2.getTimezone() : timezoneInfo.getName().compareTo(timezoneInfo2.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(TPModalBottomSheet tPModalBottomSheet) {
        this.f65409w2.v(this.f65406b2);
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(SystemTimezoneBean.TimezoneInfo timezoneInfo) {
        h2(Boolean.TRUE);
        this.f65406b2 = timezoneInfo;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(View view, SystemTimezoneBean.TimezoneInfo timezoneInfo) {
        this.f65406b2 = timezoneInfo;
        this.f65407i2.r(timezoneInfo);
        h2(Boolean.TRUE);
        ((us) this.Y).f85809b.scrollToPosition(this.V1.indexOf(timezoneInfo));
        f0 u10 = getChildFragmentManager().u();
        Fragment s02 = getChildFragmentManager().s0(TPSearchBar.f46655w3);
        Objects.requireNonNull(s02);
        u10.B(s02).q();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String T3(int i10, Context context, int i11, String str) {
        String s10 = g.s(String.valueOf(Math.abs(i10)), context.getString(Math.abs(i10) > 1 ? R.string.common_hours : R.string.speedtest_unit_hour));
        String s11 = g.s(String.valueOf(i11), context.getString(i11 > 1 ? R.string.common_minutes : R.string.common_minute));
        if (i11 > 0) {
            s10 = context.getString(R.string.parent_control_time_control_and, new Object[]{s10, s11});
        }
        return g.t(new String[]{"UTC", context.getString(i10 > 0 ? R.string.more_system_time_time_zone_item_plus_label : R.string.more_system_time_time_zone_item_minus_label), s10, str}, Boolean.TRUE);
    }

    private void U3() {
        ub.b<SystemTimezoneBean.TimezoneInfo> bVar = new ub.b<>(this.V1, new b());
        this.f65408v2 = bVar;
        bVar.k(new g(this));
        ((us) this.Y).f85811d.setTextChangeListener(new h(this));
        ((us) this.Y).f85811d.setOnQueryTextListener(new c());
        ((us) this.Y).f85811d.setManager(getChildFragmentManager());
        ((us) this.Y).f85811d.setSearchViewAdapter(this.f65408v2);
    }

    /* access modifiers changed from: private */
    public void V3(@NonNull TPSingleLineItemView tPSingleLineItemView, int i10, int i11, String str) {
        g.g(tPSingleLineItemView).r(new m(i10, tPSingleLineItemView.getContext(), i11, str));
    }

    private void W3() {
        if (this.f65406b2 == null) {
            this.f65409w2.h();
        }
        this.f65409w2.i().j(getViewLifecycleOwner(), new k(this));
        this.f65409w2.m().j(getViewLifecycleOwner(), new l(this));
    }

    /* access modifiers changed from: private */
    public void X3(k<SystemTimeBean> kVar) {
        SystemTimeBean c10;
        if (kVar != null && kVar.c() != null && (c10 = kVar.c()) != null && !this.f65410x2) {
            if (this.f65406b2 == null) {
                this.f65406b2 = new SystemTimezoneBean.TimezoneInfo();
            }
            this.f65406b2.setName(c10.getRegion());
            this.f65406b2.setTimezone(c10.getTimezone().intValue());
            this.f65407i2.r(this.f65406b2);
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.advanced_system_timezone));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        V1(new i(this));
        S1(Integer.valueOf(R.layout.sheet_system_timezone));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: L3 */
    public us G2(@NonNull View view, @Nullable Bundle bundle) {
        return us.a(view);
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        ((us) this.Y).f85809b.removeCallbacks(this.f65411y2);
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f65409w2 = (f) new w0((a1) this, (w0.b) new i((Fragment) this)).a(f.class);
        N3();
        O3();
        W3();
    }
}
