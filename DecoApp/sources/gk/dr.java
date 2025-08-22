package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81408a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81409b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final xl f81410c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81411d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final xl f81412e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81413f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81414g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81415h;

    private dr(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull xl xlVar, @NonNull TextView textView, @NonNull xl xlVar2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f81408a = constraintLayout;
        this.f81409b = button;
        this.f81410c = xlVar;
        this.f81411d = textView;
        this.f81412e = xlVar2;
        this.f81413f = textView2;
        this.f81414g = textView3;
        this.f81415h = textView4;
    }

    @NonNull
    public static dr a(@NonNull View view) {
        int i10 = R.id.done_btn;
        Button button = (Button) d.a(view, R.id.done_btn);
        if (button != null) {
            i10 = R.id.weekdays_cv;
            View a10 = d.a(view, R.id.weekdays_cv);
            if (a10 != null) {
                xl a11 = xl.a(a10);
                i10 = R.id.weekdays_tv;
                TextView textView = (TextView) d.a(view, R.id.weekdays_tv);
                if (textView != null) {
                    i10 = R.id.weekends_cv;
                    View a12 = d.a(view, R.id.weekends_cv);
                    if (a12 != null) {
                        xl a13 = xl.a(a12);
                        i10 = R.id.weekends_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.weekends_tv);
                        if (textView2 != null) {
                            i10 = R.id.workday_edit_tips;
                            TextView textView3 = (TextView) d.a(view, R.id.workday_edit_tips);
                            if (textView3 != null) {
                                i10 = R.id.workday_title_tv;
                                TextView textView4 = (TextView) d.a(view, R.id.workday_title_tv);
                                if (textView4 != null) {
                                    return new dr((ConstraintLayout) view, button, a11, textView, a13, textView2, textView3, textView4);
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
    public static dr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_parent_control_tm_workday_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81408a;
    }
}
