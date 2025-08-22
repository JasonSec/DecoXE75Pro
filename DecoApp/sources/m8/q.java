package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.report.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f48771a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48772b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48773c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f48774d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48775e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48776f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f48777g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48778h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48779i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f48780j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f48781k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f48782l;

    private q(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TPTextView tPTextView, @NonNull Group group) {
        this.f48771a = tPConstraintCardView;
        this.f48772b = button;
        this.f48773c = textView;
        this.f48774d = constraintLayout;
        this.f48775e = textView2;
        this.f48776f = textView3;
        this.f48777g = constraintLayout2;
        this.f48778h = textView4;
        this.f48779i = textView5;
        this.f48780j = textView6;
        this.f48781k = tPTextView;
        this.f48782l = group;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i10 = c.e.btn_scan_now;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.e.network_security_no_scan_tip;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.network_security_optimization_card;
                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                if (constraintLayout != null) {
                    i10 = c.e.network_security_optimization_times_title;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.e.network_security_optimization_times_tv;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.e.network_security_scan_card;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view, i10);
                            if (constraintLayout2 != null) {
                                i10 = c.e.network_security_scan_times_title;
                                TextView textView4 = (TextView) d.a(view, i10);
                                if (textView4 != null) {
                                    i10 = c.e.network_security_scan_times_tv;
                                    TextView textView5 = (TextView) d.a(view, i10);
                                    if (textView5 != null) {
                                        i10 = c.e.network_security_scanned_tip;
                                        TextView textView6 = (TextView) d.a(view, i10);
                                        if (textView6 != null) {
                                            i10 = c.e.network_security_title;
                                            TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                            if (tPTextView != null) {
                                                i10 = c.e.no_scanned_group;
                                                Group group = (Group) d.a(view, i10);
                                                if (group != null) {
                                                    return new q((TPConstraintCardView) view, button, textView, constraintLayout, textView2, textView3, constraintLayout2, textView4, textView5, textView6, tPTextView, group);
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
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_home_care_avira_report_network_scan, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f48771a;
    }
}
