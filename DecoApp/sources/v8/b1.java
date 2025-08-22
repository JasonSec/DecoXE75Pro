package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class b1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f52130a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CheckBox f52131b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final CheckBox f52132c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final CheckBox f52133d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final CheckBox f52134e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final CheckBox f52135f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final CheckBox f52136g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final CheckBox f52137h;

    private b1(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull CheckBox checkBox, @NonNull CheckBox checkBox2, @NonNull CheckBox checkBox3, @NonNull CheckBox checkBox4, @NonNull CheckBox checkBox5, @NonNull CheckBox checkBox6, @NonNull CheckBox checkBox7) {
        this.f52130a = tPConstraintCardView;
        this.f52131b = checkBox;
        this.f52132c = checkBox2;
        this.f52133d = checkBox3;
        this.f52134e = checkBox4;
        this.f52135f = checkBox5;
        this.f52136g = checkBox6;
        this.f52137h = checkBox7;
    }

    @NonNull
    public static b1 a(@NonNull View view) {
        int i10 = c.e.workday_edit_friday_cb;
        CheckBox checkBox = (CheckBox) d.a(view, i10);
        if (checkBox != null) {
            i10 = c.e.workday_edit_monday_cb;
            CheckBox checkBox2 = (CheckBox) d.a(view, i10);
            if (checkBox2 != null) {
                i10 = c.e.workday_edit_saturday_cb;
                CheckBox checkBox3 = (CheckBox) d.a(view, i10);
                if (checkBox3 != null) {
                    i10 = c.e.workday_edit_sunday_cb;
                    CheckBox checkBox4 = (CheckBox) d.a(view, i10);
                    if (checkBox4 != null) {
                        i10 = c.e.workday_edit_thursday_cb;
                        CheckBox checkBox5 = (CheckBox) d.a(view, i10);
                        if (checkBox5 != null) {
                            i10 = c.e.workday_edit_tuesday_cb;
                            CheckBox checkBox6 = (CheckBox) d.a(view, i10);
                            if (checkBox6 != null) {
                                i10 = c.e.workday_edit_wednesday_cb;
                                CheckBox checkBox7 = (CheckBox) d.a(view, i10);
                                if (checkBox7 != null) {
                                    return new b1((TPConstraintCardView) view, checkBox, checkBox2, checkBox3, checkBox4, checkBox5, checkBox6, checkBox7);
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
    public static b1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_work_day_check, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f52130a;
    }
}
