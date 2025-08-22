package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51524a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CheckBox f51525b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CheckBox f51526c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final CheckBox f51527d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final CheckBox f51528e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final CheckBox f51529f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final CheckBox f51530g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final CheckBox f51531h;

    private t(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull CheckBox checkBox, @NonNull CheckBox checkBox2, @NonNull CheckBox checkBox3, @NonNull CheckBox checkBox4, @NonNull CheckBox checkBox5, @NonNull CheckBox checkBox6, @NonNull CheckBox checkBox7) {
        this.f51524a = tPConstraintCardView;
        this.f51525b = checkBox;
        this.f51526c = checkBox2;
        this.f51527d = checkBox3;
        this.f51528e = checkBox4;
        this.f51529f = checkBox5;
        this.f51530g = checkBox6;
        this.f51531h = checkBox7;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.C0358c.workday_edit_friday_cb;
        CheckBox checkBox = (CheckBox) d.a(view, i10);
        if (checkBox != null) {
            i10 = c.C0358c.workday_edit_monday_cb;
            CheckBox checkBox2 = (CheckBox) d.a(view, i10);
            if (checkBox2 != null) {
                i10 = c.C0358c.workday_edit_saturday_cb;
                CheckBox checkBox3 = (CheckBox) d.a(view, i10);
                if (checkBox3 != null) {
                    i10 = c.C0358c.workday_edit_sunday_cb;
                    CheckBox checkBox4 = (CheckBox) d.a(view, i10);
                    if (checkBox4 != null) {
                        i10 = c.C0358c.workday_edit_thursday_cb;
                        CheckBox checkBox5 = (CheckBox) d.a(view, i10);
                        if (checkBox5 != null) {
                            i10 = c.C0358c.workday_edit_tuesday_cb;
                            CheckBox checkBox6 = (CheckBox) d.a(view, i10);
                            if (checkBox6 != null) {
                                i10 = c.C0358c.workday_edit_wednesday_cb;
                                CheckBox checkBox7 = (CheckBox) d.a(view, i10);
                                if (checkBox7 != null) {
                                    return new t((TPConstraintCardView) view, checkBox, checkBox2, checkBox3, checkBox4, checkBox5, checkBox6, checkBox7);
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
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_layout_work_day_check, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51524a;
    }
}
