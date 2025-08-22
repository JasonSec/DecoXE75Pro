package com.tplink.apps.feature.ecomode.advanced.viewmodel;

import android.content.Context;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.ecomode.advanced.model.PowerModeBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.ecomode.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0002J\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0002J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002J$\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0014\u0010\u0018\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\tJ\u0016\u0010\u001b\u001a\u00020\u00052\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tR\"\u0010\"\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00104\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\"\u0010:\u001a\u0002058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u00106\u001a\u0004\b7\u00108\"\u0004\b6\u00109¨\u0006?"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/viewmodel/PowerPeriodViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "t", "index", "Lkotlin/d1;", "j", "", "selectTimes", "", "", "k", "v", "", "w", "Landroid/content/Context;", "context", "", "m", "r", "source", "q", "u", "h", "customTime", "i", "editOffTime", "g", "c", "I", "l", "()I", "x", "(I)V", "dataSource", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "d", "Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "o", "()Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;", "z", "(Lcom/tplink/apps/data/ecomode/advanced/model/PowerModeBean;)V", "powerModeBean", "e", "[Z", "p", "()[Z", "A", "([Z)V", "f", "n", "y", "lastSelectTimes", "", "B", "s", "()B", "(B)V", "syncWeek", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class PowerPeriodViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private int f30878c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private PowerModeBean f30879d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private boolean[] f30880e = new boolean[48];
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private boolean[] f30881f = new boolean[48];

    /* renamed from: g  reason: collision with root package name */
    private byte f30882g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public PowerPeriodViewModel(@NotNull m0 m0Var) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
    }

    private final int t() {
        int i10 = this.f30878c;
        if (i10 != 32) {
            switch (i10) {
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                    return c.h.mp_ad_eco_mode_v2_period_select_tip_custom;
            }
        }
        return c.h.mp_ad_eco_mode_v2_period_select_tip_everyday;
    }

    public final void A(@NotNull boolean[] zArr) {
        f0.p(zArr, "<set-?>");
        this.f30880e = zArr;
    }

    public final void B(byte b10) {
        this.f30882g = b10;
    }

    public final void g(@Nullable List<Short> list) {
        Collection collection = list;
        if (!(collection == null || collection.isEmpty())) {
            for (int i10 = 0; i10 < 6; i10++) {
                for (int i11 = 0; i11 < 8; i11++) {
                    int i12 = (i10 * 8) + i11;
                    this.f30880e[i12] = ((list.get(i10).shortValue() >> i11) & 1) == 1;
                    this.f30881f[i12] = this.f30880e[i12];
                }
            }
        }
    }

    public final void h(int i10) {
        List<List<Short>> customTime;
        PowerModeBean powerModeBean = this.f30879d;
        List<List<Short>> list = null;
        if ((powerModeBean != null ? powerModeBean.getCustomTime() : null) != null) {
            PowerModeBean powerModeBean2 = this.f30879d;
            boolean z10 = false;
            if (!(powerModeBean2 == null || (customTime = powerModeBean2.getCustomTime()) == null || !(!customTime.isEmpty()))) {
                z10 = true;
            }
            if (z10) {
                PowerModeBean powerModeBean3 = this.f30879d;
                if (powerModeBean3 != null) {
                    list = powerModeBean3.getCustomTime();
                }
                f0.m(list);
                g(list.get(i10));
            }
        }
    }

    public final void i(int i10, @Nullable List<? extends List<Short>> list) {
        Collection collection = list;
        if (!(collection == null || collection.isEmpty())) {
            g((List) list.get(i10));
        }
    }

    public final void j(int i10) {
        PowerModeBean powerModeBean = this.f30879d;
        if (powerModeBean != null) {
            powerModeBean.setCustomTime(i10, k(this.f30880e));
        }
    }

    @NotNull
    public final List<Short> k(@NotNull boolean[] zArr) {
        f0.p(zArr, "selectTimes");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 6; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < 8; i12++) {
                i11 += (zArr[(i10 * 8) + i12] ? 1 : 0) << i12;
            }
            arrayList.add(Short.valueOf((short) i11));
        }
        return arrayList;
    }

    public final int l() {
        return this.f30878c;
    }

    @NotNull
    public final String m(@NotNull Context context) {
        String str;
        String str2;
        f0.p(context, "context");
        switch (this.f30878c) {
            case 33:
            case 34:
                str = context.getString(c.h.mp_ad_eco_mode_period_select_tip_weekday);
                str2 = "context.getString(\n     …tip_weekday\n            )";
                break;
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
                str = context.getString(c.h.mp_ad_eco_mode_period_select_tip_custom);
                str2 = "context.getString(\n     …_tip_custom\n            )";
                break;
            default:
                String string = context.getString(c.h.mp_ad_eco_mode_period_select_tip_everyday);
                f0.o(string, "context.getString(R.stri…riod_select_tip_everyday)");
                return string;
        }
        f0.o(str, str2);
        return str;
    }

    @NotNull
    public final boolean[] n() {
        return this.f30881f;
    }

    @Nullable
    public final PowerModeBean o() {
        return this.f30879d;
    }

    @NotNull
    public final boolean[] p() {
        return this.f30880e;
    }

    @NotNull
    public final String q(@NotNull Context context, int i10) {
        String str;
        String str2;
        f0.p(context, "context");
        switch (i10) {
            case 32:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_everyday);
                str = "context.getString(\n     …od_everyday\n            )";
                break;
            case 33:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_day, new Object[]{context.getString(c.k.parent_control_time_control_workday)});
                str = "context.getString(\n     …ol_workday)\n            )";
                break;
            case 34:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_day, new Object[]{context.getString(c.h.mp_ad_eco_mode_Weekends)});
                str = "context.getString(\n     …e_Weekends)\n            )";
                break;
            case 35:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_day, new Object[]{context.getString(c.k.parent_control_time_control_monday)});
                str = "context.getString(\n     …rol_monday)\n            )";
                break;
            case 36:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_day, new Object[]{context.getString(c.k.parent_control_time_control_tuesday)});
                str = "context.getString(\n     …ol_tuesday)\n            )";
                break;
            case 37:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_day, new Object[]{context.getString(c.k.parent_control_time_control_wednesday)});
                str = "context.getString(\n     …_wednesday)\n            )";
                break;
            case 38:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_day, new Object[]{context.getString(c.k.parent_control_time_control_thursday)});
                str = "context.getString(\n     …l_thursday)\n            )";
                break;
            case 39:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_day, new Object[]{context.getString(c.k.parent_control_time_control_friday)});
                str = "context.getString(\n     …rol_friday)\n            )";
                break;
            case 40:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_day, new Object[]{context.getString(c.k.parent_control_time_control_saturday)});
                str = "context.getString(\n     …l_saturday)\n            )";
                break;
            case 41:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_day, new Object[]{context.getString(c.k.parent_control_time_control_sunday)});
                str = "context.getString(\n     …rol_sunday)\n            )";
                break;
            default:
                str2 = context.getString(c.h.mp_ad_eco_mode_period_everyday);
                str = "context.getString(R.stri…eco_mode_period_everyday)";
                break;
        }
        f0.o(str2, str);
        return str2;
    }

    @NotNull
    public final String r(@NotNull Context context) {
        String str;
        String str2;
        f0.p(context, "context");
        int i10 = this.f30878c;
        if (i10 == 33) {
            str = context.getString(c.h.mp_ad_eco_mode_v2_period_day, new Object[]{context.getString(c.k.parent_control_time_control_workday)});
            str2 = "context.getString(\n     …ol_workday)\n            )";
        } else if (i10 != 34) {
            str = context.getString(t());
            str2 = "{\n                contex…g(getTip())\n            }";
        } else {
            str = context.getString(c.h.mp_ad_eco_mode_v2_period_day, new Object[]{context.getString(c.h.mp_ad_family_care_time_mode_weekends)});
            str2 = "{\n                contex…          )\n            }";
        }
        f0.o(str, str2);
        return str;
    }

    public final byte s() {
        return this.f30882g;
    }

    @NotNull
    public final String u(@NotNull Context context, int i10) {
        String str;
        String str2;
        f0.p(context, "context");
        switch (i10) {
            case 32:
                str2 = context.getString(c.h.mp_ad_every_day);
                str = "context.getString(\n     …d_every_day\n            )";
                break;
            case 33:
                str2 = context.getString(c.k.parent_control_time_control_workday);
                str = "context.getString(\n     …rol_workday\n            )";
                break;
            case 34:
                str2 = context.getString(c.h.mp_ad_eco_mode_Weekends);
                str = "context.getString(\n     …de_Weekends\n            )";
                break;
            case 35:
                str2 = context.getString(c.k.parent_control_time_control_monday);
                str = "context.getString(\n     …trol_monday\n            )";
                break;
            case 36:
                str2 = context.getString(c.k.parent_control_time_control_tuesday);
                str = "context.getString(\n     …rol_tuesday\n            )";
                break;
            case 37:
                str2 = context.getString(c.k.parent_control_time_control_wednesday);
                str = "context.getString(\n     …l_wednesday\n            )";
                break;
            case 38:
                str2 = context.getString(c.k.parent_control_time_control_thursday);
                str = "context.getString(\n     …ol_thursday\n            )";
                break;
            case 39:
                str2 = context.getString(c.k.parent_control_time_control_friday);
                str = "context.getString(\n     …trol_friday\n            )";
                break;
            case 40:
                str2 = context.getString(c.k.parent_control_time_control_saturday);
                str = "context.getString(\n     …ol_saturday\n            )";
                break;
            case 41:
                str2 = context.getString(c.k.parent_control_time_control_sunday);
                str = "context.getString(\n     …trol_sunday\n            )";
                break;
            default:
                str2 = context.getString(c.h.mp_ad_every_day);
                str = "context.getString(R.string.mp_ad_every_day)";
                break;
        }
        f0.o(str2, str);
        return str2;
    }

    public final void v() {
        int i10;
        switch (this.f30878c) {
            case 32:
                PowerModeBean powerModeBean = this.f30879d;
                if (powerModeBean != null) {
                    powerModeBean.setDailyTime(k(this.f30880e));
                    break;
                }
                break;
            case 33:
                PowerModeBean powerModeBean2 = this.f30879d;
                if (powerModeBean2 != null) {
                    powerModeBean2.setWorkdayTime(k(this.f30880e));
                    break;
                }
                break;
            case 34:
                PowerModeBean powerModeBean3 = this.f30879d;
                if (powerModeBean3 != null) {
                    powerModeBean3.setWeekendTime(k(this.f30880e));
                    break;
                }
                break;
            case 35:
                j(1);
                break;
            case 36:
                i10 = 2;
                break;
            case 37:
                i10 = 3;
                break;
            case 38:
                i10 = 4;
                break;
            case 39:
                i10 = 5;
                break;
            case 40:
                i10 = 6;
                break;
            case 41:
                j(0);
                break;
        }
        j(i10);
        if (this.f30882g != 0) {
            for (int i11 = 0; i11 < 7; i11++) {
                if (((this.f30882g >> i11) & 1) == 1) {
                    j(6 - i11);
                }
            }
        }
    }

    public final boolean w() {
        int length = this.f30880e.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f30880e[i10] != this.f30881f[i10]) {
                return true;
            }
        }
        return false;
    }

    public final void x(int i10) {
        this.f30878c = i10;
    }

    public final void y(@NotNull boolean[] zArr) {
        f0.p(zArr, "<set-?>");
        this.f30881f = zArr;
    }

    public final void z(@Nullable PowerModeBean powerModeBean) {
        this.f30879d = powerModeBean;
    }
}
