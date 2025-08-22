package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.checkbox.TPCheckbox;
import t1.c;
import t1.d;

public final class j1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f47340a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPCheckbox f47341b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCheckbox f47342c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPCheckbox f47343d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPCheckbox f47344e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPCheckbox f47345f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPCheckbox f47346g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPCheckbox f47347h;

    private j1(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPCheckbox tPCheckbox, @NonNull TPCheckbox tPCheckbox2, @NonNull TPCheckbox tPCheckbox3, @NonNull TPCheckbox tPCheckbox4, @NonNull TPCheckbox tPCheckbox5, @NonNull TPCheckbox tPCheckbox6, @NonNull TPCheckbox tPCheckbox7) {
        this.f47340a = tPConstraintCardView;
        this.f47341b = tPCheckbox;
        this.f47342c = tPCheckbox2;
        this.f47343d = tPCheckbox3;
        this.f47344e = tPCheckbox4;
        this.f47345f = tPCheckbox5;
        this.f47346g = tPCheckbox6;
        this.f47347h = tPCheckbox7;
    }

    @NonNull
    public static j1 a(@NonNull View view) {
        int i10 = c.d.homecare_workday_edit_friday_cb;
        TPCheckbox tPCheckbox = (TPCheckbox) d.a(view, i10);
        if (tPCheckbox != null) {
            i10 = c.d.homecare_workday_edit_monday_cb;
            TPCheckbox tPCheckbox2 = (TPCheckbox) d.a(view, i10);
            if (tPCheckbox2 != null) {
                i10 = c.d.homecare_workday_edit_saturday_cb;
                TPCheckbox tPCheckbox3 = (TPCheckbox) d.a(view, i10);
                if (tPCheckbox3 != null) {
                    i10 = c.d.homecare_workday_edit_sunday_cb;
                    TPCheckbox tPCheckbox4 = (TPCheckbox) d.a(view, i10);
                    if (tPCheckbox4 != null) {
                        i10 = c.d.homecare_workday_edit_thursday_cb;
                        TPCheckbox tPCheckbox5 = (TPCheckbox) d.a(view, i10);
                        if (tPCheckbox5 != null) {
                            i10 = c.d.homecare_workday_edit_tuesday_cb;
                            TPCheckbox tPCheckbox6 = (TPCheckbox) d.a(view, i10);
                            if (tPCheckbox6 != null) {
                                i10 = c.d.homecare_workday_edit_wednesday_cb;
                                TPCheckbox tPCheckbox7 = (TPCheckbox) d.a(view, i10);
                                if (tPCheckbox7 != null) {
                                    return new j1((TPConstraintCardView) view, tPCheckbox, tPCheckbox2, tPCheckbox3, tPCheckbox4, tPCheckbox5, tPCheckbox6, tPCheckbox7);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.mp_hs_layout_work_day_check, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f47340a;
    }
}
