package com.tplink.tpm5.component.parentalcontrol.tm.view.filter;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.adapter.h;
import com.tplink.tpm5.component.parentalcontrol.tm.bean.b;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.view.base.ParentControlTMBaseFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.d;
import gk.ld;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import sb.c;

public class ParentControlTMFilterContentFragment extends ParentControlTMBaseFragment<ld> {

    /* renamed from: o  reason: collision with root package name */
    private ld f75988o;

    /* renamed from: p  reason: collision with root package name */
    private d f75989p;

    /* renamed from: q  reason: collision with root package name */
    private final Map<EnumTMPParentalControlFilterLevel, List<b>> f75990q = new ConcurrentHashMap();

    /* renamed from: r  reason: collision with root package name */
    private final Map<EnumTMPParentalControlFilterLevel, List<b>> f75991r = new ConcurrentHashMap();

    /* renamed from: s  reason: collision with root package name */
    private final Map<EnumTMPParentalControlFilterLevel, List<b>> f75992s = new ConcurrentHashMap();

    /* renamed from: t  reason: collision with root package name */
    private final Map<EnumTMPParentalControlFilterLevel, List<b>> f75993t = new ConcurrentHashMap();

    /* renamed from: u  reason: collision with root package name */
    private h f75994u;

    /* renamed from: v  reason: collision with root package name */
    private h f75995v;

    /* renamed from: w  reason: collision with root package name */
    private final List<b> f75996w = new ArrayList();

    /* renamed from: x  reason: collision with root package name */
    private final List<b> f75997x = new ArrayList();

    /* renamed from: y  reason: collision with root package name */
    private EnumTMPParentalControlFilterLevel f75998y;

    /* renamed from: z  reason: collision with root package name */
    private c f75999z;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f76000a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel[] r0 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f76000a = r0
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.TYKE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f76000a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.PRE_TEEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f76000a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.TEEN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f76000a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel r1 = com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel.ADULT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.tm.view.filter.ParentControlTMFilterContentFragment.a.<clinit>():void");
        }
    }

    private List<String> I1() {
        List<b> list = this.f75990q.get(this.f75998y);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            for (b bVar : list) {
                if (bVar.g()) {
                    arrayList2.add(bVar.c());
                }
            }
        }
        for (b next : this.f75996w) {
            if (!arrayList2.contains(next.c())) {
                arrayList.add(next.c());
            }
        }
        return arrayList;
    }

    private String J1(int i10, int i11) {
        return "(" + getString(R.string.homecare_report_date_with_dash, Integer.toString(i10), Integer.toString(i11)) + ")";
    }

    private String K1(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
        int i10 = a.f76000a[enumTMPParentalControlFilterLevel.ordinal()];
        if (i10 == 1) {
            return getString(R.string.parent_control_tm_filter_level, "0 " + getString(R.string.led_off_time_to) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + 7);
        } else if (i10 == 2) {
            return getString(R.string.parent_control_tm_filter_level, "8 " + getString(R.string.led_off_time_to) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + 12);
        } else if (i10 != 3) {
            return getString(R.string.parent_control_tm_filter_level, "18+");
        } else {
            return getString(R.string.parent_control_tm_filter_level, "13 " + getString(R.string.led_off_time_to) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + 17);
        }
    }

    private void L1(b bVar, boolean z10) {
        List<b> list;
        if (z10) {
            this.f75997x.remove(bVar);
            bVar.m(true);
            list = this.f75996w;
        } else {
            this.f75996w.remove(bVar);
            bVar.m(false);
            list = this.f75997x;
        }
        list.add(bVar);
        this.f75994u.u(this.f75996w, true);
        this.f75995v.u(this.f75997x, false);
        p1();
    }

    private boolean M1() {
        return this.f75989p.t(this.f75914l.getOwnerId(), this.f75998y, I1());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f75999z == null) {
            this.f75999z = new c();
        }
        if (!this.f75999z.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/filter/ParentControlTMFilterContentFragment", "lambda$initView$0", new Object[]{view}))) {
            U1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(View view) {
        if (this.f75999z == null) {
            this.f75999z = new c();
        }
        if (!this.f75999z.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/filter/ParentControlTMFilterContentFragment", "lambda$initView$1", new Object[]{view}))) {
            L1((b) view.getTag(), false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        if (this.f75999z == null) {
            this.f75999z = new c();
        }
        if (!this.f75999z.b(sb.d.b("com/tplink/tpm5/component/parentalcontrol/tm/view/filter/ParentControlTMFilterContentFragment", "lambda$initView$2", new Object[]{view}))) {
            L1((b) view.getTag(), true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(Map map) {
        if (map != null && this.f75991r.isEmpty() && this.f75992s.isEmpty() && this.f75993t.isEmpty() && this.f75990q.isEmpty()) {
            Map map2 = (Map) map.get(d.f76207g);
            if (map2 != null) {
                this.f75991r.putAll(map2);
            }
            Map map3 = (Map) map.get(d.f76208h);
            if (map3 != null) {
                this.f75992s.putAll(map3);
            }
            Map map4 = (Map) map.get(d.f76209i);
            if (map4 != null) {
                this.f75993t.putAll(map4);
            }
            Map map5 = (Map) map.get(d.f76210j);
            if (map5 != null) {
                this.f75990q.putAll(map5);
            }
            OwnerBean ownerBean = this.f75914l;
            if (!(ownerBean == null || ownerBean.getFilterLevelDetailBean() == null)) {
                this.f75989p.p(this.f75998y, this.f75991r, this.f75992s, this.f75914l.getFilterLevelDetailBean().getCategoryList());
            }
            W1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(Boolean bool) {
        if (bool != null) {
            com.tplink.design.dialog.b.d();
            if (bool.booleanValue()) {
                q1();
                return;
            }
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(R.string.common_failed_to_save_changes, getString(R.string.parent_control_filtered_content_title)), ((ld) this.f21616j).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(DialogInterface dialogInterface, int i10) {
        this.f75998y = i10 == 0 ? EnumTMPParentalControlFilterLevel.TYKE : i10 == 1 ? EnumTMPParentalControlFilterLevel.PRE_TEEN : i10 == 2 ? EnumTMPParentalControlFilterLevel.TEEN : EnumTMPParentalControlFilterLevel.ADULT;
        this.f75988o.f83488f.setTitleText(this.f75989p.n(this.f75998y));
        this.f75988o.f83488f.setContentText(this.f75989p.h(this.f75998y));
        this.f75988o.f83488f.getContent().setContentDescription(K1(this.f75998y));
        W1();
    }

    public static ParentControlTMFilterContentFragment T1(OwnerBean ownerBean) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ParentControlTMProfileSettingFragment.M4, ownerBean);
        ParentControlTMFilterContentFragment parentControlTMFilterContentFragment = new ParentControlTMFilterContentFragment();
        parentControlTMFilterContentFragment.setArguments(bundle);
        return parentControlTMFilterContentFragment;
    }

    private void U1() {
        new x2.b(requireContext()).d(true).l(new String[]{getString(R.string.parent_control_tm_filter_level_tyke, J1(0, 7)), getString(R.string.parent_control_tm_filter_level_pre_teen, J1(8, 12)), getString(R.string.parent_control_tm_filter_level_teen, J1(13, 17)), getString(R.string.common_placeholder_within_blank, getString(R.string.parent_control_filter_item_adult), "(18+)")}, new k(this)).O();
    }

    private void V1(EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel) {
        if (this.f75992s.get(enumTMPParentalControlFilterLevel) != null) {
            ArrayList arrayList = new ArrayList(this.f75992s.get(enumTMPParentalControlFilterLevel));
            this.f75995v.u(arrayList, false);
            this.f75997x.clear();
            this.f75997x.addAll(arrayList);
        }
    }

    private void W1() {
        ArrayList arrayList = new ArrayList();
        if (this.f75990q.get(this.f75998y) != null) {
            arrayList.addAll(this.f75990q.get(this.f75998y));
        }
        if (this.f75991r.get(this.f75998y) != null) {
            arrayList.addAll(this.f75991r.get(this.f75998y));
        }
        this.f75996w.clear();
        this.f75996w.addAll(arrayList);
        this.f75994u.u(arrayList, true);
        V1(this.f75998y);
        p1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: H1 */
    public ld q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ld d10 = ld.d(layoutInflater, viewGroup, false);
        this.f75988o = d10;
        d10.f83489g.f22382d.setTitle((int) R.string.parent_control_filtered_content_title);
        setHasOptionsMenu(true);
        j1(this.f75988o.f83489g.f22382d);
        return this.f75988o;
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f75916n;
        if (menuItem != null && this.f75989p != null) {
            menuItem.setEnabled(M1());
        }
    }

    /* access modifiers changed from: protected */
    public int s1() {
        return R.menu.mp_menu_save;
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return R.id.common_save;
    }

    /* access modifiers changed from: protected */
    public void u1() {
        if (M1()) {
            A1();
        } else {
            q1();
        }
    }

    /* access modifiers changed from: protected */
    public void v1() {
        if (M1()) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            this.f75914l.setFilterLevel(this.f75998y);
            this.f75914l.getFilterLevelDetailBean().setCategoryList(I1());
            this.f75989p.x(this.f75914l);
            return;
        }
        q1();
    }

    /* access modifiers changed from: protected */
    public void w1() {
    }

    /* access modifiers changed from: protected */
    public void x1() {
        EnumTMPParentalControlFilterLevel filterLevel = this.f75914l.getFilterLevel() == null ? EnumTMPParentalControlFilterLevel.ADULT : this.f75914l.getFilterLevel();
        this.f75998y = filterLevel;
        this.f75988o.f83488f.setTitleText(this.f75989p.n(filterLevel));
        this.f75988o.f83488f.setContentText(this.f75989p.h(this.f75998y));
        this.f75994u = new h();
        this.f75995v = new h();
        this.f75988o.f83486d.setAdapter(this.f75994u);
        this.f75988o.f83491i.setAdapter(this.f75995v);
        this.f75988o.f83488f.setOnClickListener(new l(this));
        this.f75994u.v(new m(this));
        this.f75995v.v(new n(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
        d dVar = (d) new w0((a1) this, (w0.b) new i((Fragment) this)).a(d.class);
        this.f75989p = dVar;
        dVar.l().j(getViewLifecycleOwner(), new o(this));
        this.f75989p.m().j(getViewLifecycleOwner(), new p(this));
    }
}
