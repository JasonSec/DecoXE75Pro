package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f86462a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPCheckbox f86463b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCheckbox f86464c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPCheckbox f86465d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPCheckbox f86466e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPCheckbox f86467f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPCheckbox f86468g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPCheckbox f86469h;

    private xl(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPCheckbox tPCheckbox, @NonNull TPCheckbox tPCheckbox2, @NonNull TPCheckbox tPCheckbox3, @NonNull TPCheckbox tPCheckbox4, @NonNull TPCheckbox tPCheckbox5, @NonNull TPCheckbox tPCheckbox6, @NonNull TPCheckbox tPCheckbox7) {
        this.f86462a = tPConstraintCardView;
        this.f86463b = tPCheckbox;
        this.f86464c = tPCheckbox2;
        this.f86465d = tPCheckbox3;
        this.f86466e = tPCheckbox4;
        this.f86467f = tPCheckbox5;
        this.f86468g = tPCheckbox6;
        this.f86469h = tPCheckbox7;
    }

    @NonNull
    public static xl a(@NonNull View view) {
        int i10 = R.id.workday_edit_friday_cb;
        TPCheckbox tPCheckbox = (TPCheckbox) d.a(view, R.id.workday_edit_friday_cb);
        if (tPCheckbox != null) {
            i10 = R.id.workday_edit_monday_cb;
            TPCheckbox tPCheckbox2 = (TPCheckbox) d.a(view, R.id.workday_edit_monday_cb);
            if (tPCheckbox2 != null) {
                i10 = R.id.workday_edit_saturday_cb;
                TPCheckbox tPCheckbox3 = (TPCheckbox) d.a(view, R.id.workday_edit_saturday_cb);
                if (tPCheckbox3 != null) {
                    i10 = R.id.workday_edit_sunday_cb;
                    TPCheckbox tPCheckbox4 = (TPCheckbox) d.a(view, R.id.workday_edit_sunday_cb);
                    if (tPCheckbox4 != null) {
                        i10 = R.id.workday_edit_thursday_cb;
                        TPCheckbox tPCheckbox5 = (TPCheckbox) d.a(view, R.id.workday_edit_thursday_cb);
                        if (tPCheckbox5 != null) {
                            i10 = R.id.workday_edit_tuesday_cb;
                            TPCheckbox tPCheckbox6 = (TPCheckbox) d.a(view, R.id.workday_edit_tuesday_cb);
                            if (tPCheckbox6 != null) {
                                i10 = R.id.workday_edit_wednesday_cb;
                                TPCheckbox tPCheckbox7 = (TPCheckbox) d.a(view, R.id.workday_edit_wednesday_cb);
                                if (tPCheckbox7 != null) {
                                    return new xl((TPConstraintCardView) view, tPCheckbox, tPCheckbox2, tPCheckbox3, tPCheckbox4, tPCheckbox5, tPCheckbox6, tPCheckbox7);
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
    public static xl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_work_day_check, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f86462a;
    }
}
