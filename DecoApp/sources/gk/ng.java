package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ng implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83914a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CheckBox f83915b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83916c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83917d;

    private ng(@NonNull ConstraintLayout constraintLayout, @NonNull CheckBox checkBox, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f83914a = constraintLayout;
        this.f83915b = checkBox;
        this.f83916c = textView;
        this.f83917d = textView2;
    }

    @NonNull
    public static ng a(@NonNull View view) {
        int i10 = R.id.date_cb;
        CheckBox checkBox = (CheckBox) d.a(view, R.id.date_cb);
        if (checkBox != null) {
            i10 = R.id.month_info_tv;
            TextView textView = (TextView) d.a(view, R.id.month_info_tv);
            if (textView != null) {
                i10 = R.id.week_info_tv;
                TextView textView2 = (TextView) d.a(view, R.id.week_info_tv);
                if (textView2 != null) {
                    return new ng((ConstraintLayout) view, checkBox, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ng c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ng d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_parent_control_horizon_date, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83914a;
    }
}
