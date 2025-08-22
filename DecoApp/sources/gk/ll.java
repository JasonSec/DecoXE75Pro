package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ll implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83531a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f83532b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCheckbox f83533c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPCheckbox f83534d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPCheckbox f83535e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPCheckbox f83536f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPCheckbox f83537g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPCheckbox f83538h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPCheckbox f83539i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextView f83540j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f83541k;

    private ll(@NonNull ConstraintLayout constraintLayout, @NonNull TPListSectionView tPListSectionView, @NonNull TPCheckbox tPCheckbox, @NonNull TPCheckbox tPCheckbox2, @NonNull TPCheckbox tPCheckbox3, @NonNull TPCheckbox tPCheckbox4, @NonNull TPCheckbox tPCheckbox5, @NonNull TPCheckbox tPCheckbox6, @NonNull TPCheckbox tPCheckbox7, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2) {
        this.f83531a = constraintLayout;
        this.f83532b = tPListSectionView;
        this.f83533c = tPCheckbox;
        this.f83534d = tPCheckbox2;
        this.f83535e = tPCheckbox3;
        this.f83536f = tPCheckbox4;
        this.f83537g = tPCheckbox5;
        this.f83538h = tPCheckbox6;
        this.f83539i = tPCheckbox7;
        this.f83540j = tPTextView;
        this.f83541k = tPTextView2;
    }

    @NonNull
    public static ll a(@NonNull View view) {
        int i10 = R.id.set_weekday_tv;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.set_weekday_tv);
        if (tPListSectionView != null) {
            i10 = R.id.weekday_edit_friday_cb;
            TPCheckbox tPCheckbox = (TPCheckbox) d.a(view, R.id.weekday_edit_friday_cb);
            if (tPCheckbox != null) {
                i10 = R.id.weekday_edit_monday_cb;
                TPCheckbox tPCheckbox2 = (TPCheckbox) d.a(view, R.id.weekday_edit_monday_cb);
                if (tPCheckbox2 != null) {
                    i10 = R.id.weekday_edit_saturday_cb;
                    TPCheckbox tPCheckbox3 = (TPCheckbox) d.a(view, R.id.weekday_edit_saturday_cb);
                    if (tPCheckbox3 != null) {
                        i10 = R.id.weekday_edit_sunday_cb;
                        TPCheckbox tPCheckbox4 = (TPCheckbox) d.a(view, R.id.weekday_edit_sunday_cb);
                        if (tPCheckbox4 != null) {
                            i10 = R.id.weekday_edit_thursday_cb;
                            TPCheckbox tPCheckbox5 = (TPCheckbox) d.a(view, R.id.weekday_edit_thursday_cb);
                            if (tPCheckbox5 != null) {
                                i10 = R.id.weekday_edit_tuesday_cb;
                                TPCheckbox tPCheckbox6 = (TPCheckbox) d.a(view, R.id.weekday_edit_tuesday_cb);
                                if (tPCheckbox6 != null) {
                                    i10 = R.id.weekday_edit_wednesday_cb;
                                    TPCheckbox tPCheckbox7 = (TPCheckbox) d.a(view, R.id.weekday_edit_wednesday_cb);
                                    if (tPCheckbox7 != null) {
                                        i10 = R.id.weekday_edit_weekdays_tv;
                                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.weekday_edit_weekdays_tv);
                                        if (tPTextView != null) {
                                            i10 = R.id.weekday_edit_weekend_tv;
                                            TPTextView tPTextView2 = (TPTextView) d.a(view, R.id.weekday_edit_weekend_tv);
                                            if (tPTextView2 != null) {
                                                return new ll((ConstraintLayout) view, tPListSectionView, tPCheckbox, tPCheckbox2, tPCheckbox3, tPCheckbox4, tPCheckbox5, tPCheckbox6, tPCheckbox7, tPTextView, tPTextView2);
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
    public static ll c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ll d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_voip_dnd_workday_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83531a;
    }
}
