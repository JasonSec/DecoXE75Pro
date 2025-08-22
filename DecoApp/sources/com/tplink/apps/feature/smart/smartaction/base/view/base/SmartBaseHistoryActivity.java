package com.tplink.apps.feature.smart.smartaction.base.view.base;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.w0;
import com.tplink.apps.data.smartaction.model.automation.AutomationShortCutErrorBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.adapter.SmartHistoryAdapter;
import com.tplink.apps.feature.smart.smartaction.base.bean.BaseHistoryBean;
import com.tplink.apps.feature.smart.smartaction.base.viewmodel.SmartClientViewModel;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import o9.b;
import org.jetbrains.annotations.Nullable;
import p9.c;

@AndroidEntryPoint
public abstract class SmartBaseHistoryActivity extends e<c> {
    private SmartHistoryAdapter S;
    private final List<b> W = new ArrayList();
    private TreeMap<Integer, List<BaseHistoryBean>> X;
    private MenuItem Y;
    private SmartClientViewModel Z;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f42522a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f42522a = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f42522a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r1 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseHistoryActivity.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(DialogInterface dialogInterface, int i10) {
        p2();
        q2();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int B2(BaseHistoryBean baseHistoryBean, BaseHistoryBean baseHistoryBean2) {
        return baseHistoryBean2.getTime() - baseHistoryBean.getTime();
    }

    private void D2(int i10) {
        View findViewById = findViewById(c.g.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    private void F2() {
        new x2.b(this).m(r2()).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).B(c.f.mp_iot_common_clear_all, new d0(this)).O();
    }

    private void H2(List<BaseHistoryBean> list) {
        Collections.sort(list, new f0());
    }

    private void o2(List<BaseHistoryBean> list) {
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setEnabled(true);
        }
        this.X.clear();
        w2(list);
        this.S.notifyDataSetChanged();
        ((p9.c) this.J).f51364b.setVisibility(8);
        ((p9.c) this.J).f51365c.setVisibility(0);
    }

    private void p2() {
        MenuItem menuItem = this.Y;
        if (menuItem != null) {
            menuItem.setEnabled(false);
        }
        this.X.clear();
        this.W.clear();
        this.S.notifyDataSetChanged();
        ((p9.c) this.J).f51364b.setVisibility(0);
        ((p9.c) this.J).f51365c.setVisibility(8);
    }

    private void w2(List<BaseHistoryBean> list) {
        for (BaseHistoryBean next : list) {
            int time = next.getTime() / 86400;
            if (this.X.containsKey(Integer.valueOf(time))) {
                this.X.get(Integer.valueOf(time)).add(next);
                H2(this.X.get(Integer.valueOf(time)));
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                this.X.put(Integer.valueOf(time), arrayList);
            }
        }
        this.W.clear();
        for (Map.Entry next2 : this.X.entrySet()) {
            if (next2.getValue() != null && !((List) next2.getValue()).isEmpty()) {
                this.W.add(new b(((Integer) next2.getKey()).intValue()));
                for (BaseHistoryBean baseHistoryBean : (List) next2.getValue()) {
                    boolean z10 = false;
                    boolean z11 = ((List) next2.getValue()).indexOf(baseHistoryBean) == 0;
                    if (((List) next2.getValue()).indexOf(baseHistoryBean) == ((List) next2.getValue()).size() - 1) {
                        z10 = true;
                    }
                    this.W.add(new b(baseHistoryBean, z11, z10));
                }
            }
        }
    }

    private void x2() {
        List<BaseHistoryBean> t22 = t2();
        if (t22 == null || t22.isEmpty()) {
            p2();
        } else {
            o2(t22);
        }
        s2();
    }

    private void y2() {
        D2(v2());
        ((p9.c) this.J).f51364b.setBlankLabel(u2());
        this.X = new TreeMap<>(new e0());
        SmartHistoryAdapter smartHistoryAdapter = new SmartHistoryAdapter(this.W);
        this.S = smartHistoryAdapter;
        ((p9.c) this.J).f51365c.setAdapter(smartHistoryAdapter);
    }

    public List<String> C2(List<AutomationShortCutErrorBean> list) {
        ArrayList arrayList = new ArrayList();
        if (!(list == null || list.size() == 0)) {
            for (AutomationShortCutErrorBean next : list) {
                if (!(next == null || next.getCategory() == null)) {
                    int i10 = a.f42522a[next.getCategory().ordinal()];
                    if (i10 != 1) {
                        arrayList.add(i10 != 2 ? this.Z.P(next) : this.Z.Q(next, this));
                    } else {
                        arrayList.add(0, getString(c.f.mp_iot_m6_automation_history_notification_client_name));
                    }
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public abstract void E2();

    /* access modifiers changed from: protected */
    public void G2() {
        TPSnackBar.u(getString(c.k.common_failed), ((p9.c) this.J).getRoot());
    }

    /* access modifiers changed from: protected */
    public void I2() {
        List<BaseHistoryBean> t22 = t2();
        if (t22 == null || t22.isEmpty()) {
            p2();
        } else {
            o2(t22);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Z = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        y2();
        E2();
        x2();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: n2 */
    public p9.c t1(@androidx.annotation.Nullable Bundle bundle) {
        return p9.c.c(getLayoutInflater());
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_clear, menu);
        MenuItem findItem = menu.findItem(c.g.common_clear);
        this.Y = findItem;
        findItem.setEnabled(!this.W.isEmpty());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == c.g.common_clear) {
            if (this.Z.M()) {
                onPageReadOnly(((p9.c) this.J).getRoot());
                return true;
            }
            F2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public abstract void q2();

    /* access modifiers changed from: protected */
    public abstract int r2();

    /* access modifiers changed from: protected */
    public abstract void s2();

    /* access modifiers changed from: protected */
    public abstract List<BaseHistoryBean> t2();

    /* access modifiers changed from: protected */
    public abstract int u2();

    /* access modifiers changed from: protected */
    public abstract int v2();
}
