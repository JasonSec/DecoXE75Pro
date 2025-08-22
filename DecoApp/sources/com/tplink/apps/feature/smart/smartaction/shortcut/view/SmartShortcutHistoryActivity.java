package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import androidx.lifecycle.w0;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryListBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.smartaction.base.bean.BaseHistoryBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.shortcut.viewmodel.SmartShortcutViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;

@AndroidEntryPoint
public class SmartShortcutHistoryActivity extends a {

    /* renamed from: i1  reason: collision with root package name */
    private SmartShortcutViewModel f42730i1;

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(ShortcutHistoryListBean shortcutHistoryListBean) {
        if (shortcutHistoryListBean != null) {
            I2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            G2();
        }
    }

    private BaseHistoryBean N2(ShortcutHistoryBean shortcutHistoryBean) {
        BaseHistoryBean baseHistoryBean = new BaseHistoryBean();
        if (shortcutHistoryBean != null) {
            baseHistoryBean.setHistory_id(shortcutHistoryBean.getHistory_id());
            baseHistoryBean.setName(O2(shortcutHistoryBean));
            baseHistoryBean.setTime(shortcutHistoryBean.getScene_time());
            baseHistoryBean.setIs_success(shortcutHistoryBean.is_success());
            baseHistoryBean.setError_list(C2(shortcutHistoryBean.getError_list()));
        }
        return baseHistoryBean;
    }

    private String O2(ShortcutHistoryBean shortcutHistoryBean) {
        List<ShortcutSceneBean> x10 = this.f42730i1.x();
        if (shortcutHistoryBean.getScene_id() == null) {
            return shortcutHistoryBean.getScene_name();
        }
        if (x10 != null && !x10.isEmpty()) {
            for (ShortcutSceneBean next : x10) {
                if (next != null && next.getScene_id() != null && next.getScene_id().equals(shortcutHistoryBean.getScene_id())) {
                    return next.getScene_name();
                }
            }
        }
        return shortcutHistoryBean.getScene_name();
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return "ScreenShortcutHistory";
    }

    /* access modifiers changed from: protected */
    public void E2() {
        SmartShortcutViewModel smartShortcutViewModel = (SmartShortcutViewModel) new w0(this).a(SmartShortcutViewModel.class);
        this.f42730i1 = smartShortcutViewModel;
        smartShortcutViewModel.A().j(this, new f(this));
        this.f42730i1.E().j(this, new g(this));
    }

    /* access modifiers changed from: protected */
    public void q2() {
        this.f42730i1.b0(true, (List<ShortcutHistoryBean>) null);
    }

    /* access modifiers changed from: protected */
    public int r2() {
        return c.f.mp_iot_smart_shortcut_clear_history_message;
    }

    /* access modifiers changed from: protected */
    public void s2() {
        this.f42730i1.y();
    }

    /* access modifiers changed from: protected */
    public List<BaseHistoryBean> t2() {
        ArrayList arrayList = new ArrayList();
        List<ShortcutHistoryBean> z10 = this.f42730i1.z();
        if (z10 != null && !z10.isEmpty()) {
            for (ShortcutHistoryBean next : z10) {
                if (next != null) {
                    arrayList.add(N2(next));
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public int u2() {
        return c.f.mp_iot_m6_shortcut_history_empty;
    }

    /* access modifiers changed from: protected */
    public int v2() {
        return c.k.common_history;
    }
}
