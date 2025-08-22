package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ph implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f84450a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84451b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84452c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84453d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84454e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84455f;

    private ph(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f84450a = tPConstraintCardView;
        this.f84451b = textView;
        this.f84452c = textView2;
        this.f84453d = textView3;
        this.f84454e = textView4;
        this.f84455f = textView5;
    }

    @NonNull
    public static ph a(@NonNull View view) {
        int i10 = R.id.isp_name_tv;
        TextView textView = (TextView) d.a(view, R.id.isp_name_tv);
        if (textView != null) {
            i10 = R.id.telephone_number_isp_name_title;
            TextView textView2 = (TextView) d.a(view, R.id.telephone_number_isp_name_title);
            if (textView2 != null) {
                i10 = R.id.telephone_number_isp_status_title_tv;
                TextView textView3 = (TextView) d.a(view, R.id.telephone_number_isp_status_title_tv);
                if (textView3 != null) {
                    i10 = R.id.telephone_number_isp_status_tv;
                    TextView textView4 = (TextView) d.a(view, R.id.telephone_number_isp_status_tv);
                    if (textView4 != null) {
                        i10 = R.id.telephone_number_tv;
                        TextView textView5 = (TextView) d.a(view, R.id.telephone_number_tv);
                        if (textView5 != null) {
                            return new ph((TPConstraintCardView) view, textView, textView2, textView3, textView4, textView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ph c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ph d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_telephone_number, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f84450a;
    }
}
