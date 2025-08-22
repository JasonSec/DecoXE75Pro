package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.apps.data.parentalcontrols.athome.model.n;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.InsightsActivityHistoryAdapter;
import com.tplink.apps.feature.parentalcontrols.athome.bean.h;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileInsightsViewModel;
import com.tplink.design.extentions.f;
import com.tplink.libtputility.platform.a;
import dagger.hilt.android.AndroidEntryPoint;
import g8.g1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import pb.b;
import sb.c;

@AndroidEntryPoint
public class ParentControlHistoryActivity extends h4<g1, AtHomeProfileInsightsViewModel> {
    private final LinkedHashMap<String, List<n>> Z = new LinkedHashMap<>();

    /* renamed from: b1  reason: collision with root package name */
    private final List<h> f36778b1 = new ArrayList();

    /* renamed from: i1  reason: collision with root package name */
    private InsightsActivityHistoryAdapter f36779i1;

    /* renamed from: v1  reason: collision with root package name */
    private MenuItem f36780v1;

    /* renamed from: x1  reason: collision with root package name */
    private c f36781x1;

    private void B2() {
        MenuItem menuItem = this.f36780v1;
        if (menuItem != null) {
            menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
        }
        this.f36779i1.p(false);
        ((AtHomeProfileInsightsViewModel) this.M).A5(this.P);
    }

    /* access modifiers changed from: private */
    public void C2(Boolean bool) {
        MenuItem menuItem = this.f36780v1;
        if (menuItem != null) {
            menuItem.setActionView((View) null);
        }
        com.tplink.design.dialog.b.d();
        if (bool == null || !bool.booleanValue()) {
            M2(true);
            this.f36779i1.p(true);
            d.w(getString(c.k.common_failed), ((g1) this.J).getRoot());
            return;
        }
        M2(false);
        finish();
    }

    private List<String> D2(String str) {
        List<String> arrayList = new ArrayList<>();
        if (this.Q.x0() != null) {
            arrayList = this.Q.x0();
            if (arrayList.contains(str)) {
                arrayList.remove(str);
                return arrayList;
            }
        }
        arrayList.add(str);
        return arrayList;
    }

    /* access modifiers changed from: private */
    public void E2(com.tplink.apps.data.parentalcontrols.athome.model.h hVar) {
        this.Z.clear();
        if (hVar == null || hVar.e() == null || hVar.e().isEmpty()) {
            ((g1) this.J).f47285b.setLoading(false);
            ((g1) this.J).f47285b.setVisibility(0);
            ((g1) this.J).f47286c.setVisibility(8);
            return;
        }
        ((g1) this.J).f47285b.setVisibility(8);
        ((g1) this.J).f47286c.setVisibility(0);
        P2(hVar.e());
        for (n next : hVar.e()) {
            String s10 = d.s(this, next.e().longValue());
            if (this.Z.containsKey(s10)) {
                this.Z.get(s10).add(next);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                this.Z.put(s10, arrayList);
            }
        }
        this.f36778b1.clear();
        for (Map.Entry next2 : this.Z.entrySet()) {
            if (next2.getValue() != null && !((List) next2.getValue()).isEmpty()) {
                this.f36778b1.add(new h((String) next2.getKey()));
                for (n nVar : (List) next2.getValue()) {
                    this.f36778b1.add(new h(nVar, ((List) next2.getValue()).indexOf(nVar) == 0, ((List) next2.getValue()).indexOf(nVar) == ((List) next2.getValue()).size() - 1));
                }
            }
        }
        this.f36779i1.o(this.Q.x0());
        this.f36779i1.notifyDataSetChanged();
        M2(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.f36781x1 == null) {
            this.f36781x1 = new sb.c();
        }
        if (!this.f36781x1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/ParentControlHistoryActivity", "lambda$initContentView$0", new Object[]{view}))) {
            O2((String) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(DialogInterface dialogInterface, int i10) {
        B2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(String str, androidx.appcompat.app.c cVar, View view) {
        if (this.f36781x1 == null) {
            this.f36781x1 = new sb.c();
        }
        if (!this.f36781x1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/ParentControlHistoryActivity", "lambda$showEditUrlDialog$2", new Object[]{view}))) {
            a.p(this, String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(String str, androidx.appcompat.app.c cVar, View view) {
        if (this.f36781x1 == null) {
            this.f36781x1 = new sb.c();
        }
        if (!this.f36781x1.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/insights/ParentControlHistoryActivity", "lambda$showEditUrlDialog$3", new Object[]{view}))) {
            if (!TextUtils.isEmpty(this.Q.g0()) && !TextUtils.isEmpty(str)) {
                com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(this.P);
                aVar.c1(D2(str));
                ((AtHomeProfileInsightsViewModel) this.M).n(aVar);
            }
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
            cVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(String str, androidx.appcompat.app.c cVar) {
        TextView textView = (TextView) cVar.findViewById(c.g.dlg_take_photo);
        TextView textView2 = (TextView) cVar.findViewById(c.g.dlg_chose_album);
        if (textView != null && textView2 != null) {
            textView.setText(getString(c.h.m6_monthly_report_search_title));
            textView2.setText(c.k.common_block);
            if (this.Q.x0() != null && this.Q.x0().contains(str)) {
                textView2.setText(c.h.mp_hs_unblock);
                textView2.setVisibility(((AtHomeProfileInsightsViewModel) this.M).F0() ? 0 : 8);
            }
            textView.setOnClickListener(new p4(this, str, cVar));
            textView2.setOnClickListener(new q4(this, str, cVar));
        }
    }

    private void M2(boolean z10) {
        MenuItem menuItem = this.f36780v1;
        if (menuItem != null) {
            menuItem.setVisible(z10);
        }
    }

    private void N2() {
        new x2.b(this, b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.h.mp_hs_parent_control_clear_all_insight).B(c.h.common_clear_all, new i4(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void O2(String str) {
        f.o(new x2.b(this).n(str).d(true).L(c.h.mp_dialog_avatar_change), new n4(this, str));
    }

    private void P2(List<n> list) {
        Collections.sort(list, new o4());
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: A2 */
    public g1 t1(@Nullable Bundle bundle) {
        return g1.c(getLayoutInflater());
    }

    /* access modifiers changed from: protected */
    public void F2(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            com.tplink.apps.data.parentalcontrols.athome.model.a c02 = ((AtHomeProfileInsightsViewModel) this.M).c0(this.P);
            this.Q = c02;
            this.f36779i1.o(c02.x0());
            com.tplink.design.dialog.b.u(this, Integer.valueOf(c.k.common_succeeded), (CharSequence) null);
            return;
        }
        com.tplink.design.dialog.b.k(this, Integer.valueOf(c.k.common_failed), (CharSequence) null);
    }

    /* access modifiers changed from: protected */
    public Class<AtHomeProfileInsightsViewModel> j2() {
        return AtHomeProfileInsightsViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void l2() {
        ((g1) this.J).f47287d.f22378b.setTitle(c.k.common_history);
        InsightsActivityHistoryAdapter insightsActivityHistoryAdapter = new InsightsActivityHistoryAdapter(this.f36778b1);
        this.f36779i1 = insightsActivityHistoryAdapter;
        ((g1) this.J).f47286c.setAdapter(insightsActivityHistoryAdapter);
        ((g1) this.J).f47286c.setVisibility(8);
        ((g1) this.J).f47285b.setLoading(true);
        this.f36779i1.q(new m4(this));
    }

    /* access modifiers changed from: protected */
    public void n2() {
        ((AtHomeProfileInsightsViewModel) this.M).B4(this.P);
        ((AtHomeProfileInsightsViewModel) this.M).C4().j(this, new j4(this));
        ((AtHomeProfileInsightsViewModel) this.M).S4().j(this, new k4(this));
        ((AtHomeProfileInsightsViewModel) this.M).a0().j(this, new l4(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.f.mp_hs_menu_history_clear, menu);
        this.f36780v1 = menu.findItem(c.d.menu_clear);
        M2(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == c.d.menu_clear) {
            N2();
            return true;
        } else if (itemId != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            onBackPressed();
            return true;
        }
    }
}
