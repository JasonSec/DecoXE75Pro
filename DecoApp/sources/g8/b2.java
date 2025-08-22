package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class b2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47168a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f47169b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f47170c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47171d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPCheckbox f47172e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPCheckbox f47173f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPCheckbox f47174g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPCheckbox f47175h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPCheckbox f47176i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f47177j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f47178k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPCheckbox f47179l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPCheckbox f47180m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextView f47181n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextView f47182o;

    private b2(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull Button button, @NonNull TextView textView, @NonNull TPCheckbox tPCheckbox, @NonNull TPCheckbox tPCheckbox2, @NonNull TPCheckbox tPCheckbox3, @NonNull TPCheckbox tPCheckbox4, @NonNull TPCheckbox tPCheckbox5, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TPCheckbox tPCheckbox6, @NonNull TPCheckbox tPCheckbox7, @NonNull TPTextView tPTextView2, @NonNull TPTextView tPTextView3) {
        this.f47168a = constraintLayout;
        this.f47169b = barrier;
        this.f47170c = button;
        this.f47171d = textView;
        this.f47172e = tPCheckbox;
        this.f47173f = tPCheckbox2;
        this.f47174g = tPCheckbox3;
        this.f47175h = tPCheckbox4;
        this.f47176i = tPCheckbox5;
        this.f47177j = textView2;
        this.f47178k = tPTextView;
        this.f47179l = tPCheckbox6;
        this.f47180m = tPCheckbox7;
        this.f47181n = tPTextView2;
        this.f47182o = tPTextView3;
    }

    @NonNull
    public static b2 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.barrier;
        Barrier barrier = (Barrier) d.a(view2, i10);
        if (barrier != null) {
            i10 = c.d.done_btn;
            Button button = (Button) d.a(view2, i10);
            if (button != null) {
                i10 = c.d.sync_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.d.workday_edit_friday_cb;
                    TPCheckbox tPCheckbox = (TPCheckbox) d.a(view2, i10);
                    if (tPCheckbox != null) {
                        i10 = c.d.workday_edit_monday_cb;
                        TPCheckbox tPCheckbox2 = (TPCheckbox) d.a(view2, i10);
                        if (tPCheckbox2 != null) {
                            i10 = c.d.workday_edit_saturday_cb;
                            TPCheckbox tPCheckbox3 = (TPCheckbox) d.a(view2, i10);
                            if (tPCheckbox3 != null) {
                                i10 = c.d.workday_edit_sunday_cb;
                                TPCheckbox tPCheckbox4 = (TPCheckbox) d.a(view2, i10);
                                if (tPCheckbox4 != null) {
                                    i10 = c.d.workday_edit_thursday_cb;
                                    TPCheckbox tPCheckbox5 = (TPCheckbox) d.a(view2, i10);
                                    if (tPCheckbox5 != null) {
                                        i10 = c.d.workday_edit_tips;
                                        TextView textView2 = (TextView) d.a(view2, i10);
                                        if (textView2 != null) {
                                            i10 = c.d.workday_edit_title;
                                            TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                            if (tPTextView != null) {
                                                i10 = c.d.workday_edit_tuesday_cb;
                                                TPCheckbox tPCheckbox6 = (TPCheckbox) d.a(view2, i10);
                                                if (tPCheckbox6 != null) {
                                                    i10 = c.d.workday_edit_wednesday_cb;
                                                    TPCheckbox tPCheckbox7 = (TPCheckbox) d.a(view2, i10);
                                                    if (tPCheckbox7 != null) {
                                                        i10 = c.d.workday_edit_weekdays_tv;
                                                        TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                                        if (tPTextView2 != null) {
                                                            i10 = c.d.workday_edit_weekend_tv;
                                                            TPTextView tPTextView3 = (TPTextView) d.a(view2, i10);
                                                            if (tPTextView3 != null) {
                                                                return new b2((ConstraintLayout) view2, barrier, button, textView, tPCheckbox, tPCheckbox2, tPCheckbox3, tPCheckbox4, tPCheckbox5, textView2, tPTextView, tPCheckbox6, tPCheckbox7, tPTextView2, tPTextView3);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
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
    public static b2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_workday_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47168a;
    }
}
