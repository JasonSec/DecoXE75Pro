package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.security.homeshield.c;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49400a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f49401b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f49402c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49403d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49404e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f49405f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f49406g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f49407h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f49408i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Barrier f49409j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f49410k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f49411l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f49412m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f49413n;

    private o(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Group group, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull Group group2, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull Barrier barrier, @NonNull ConstraintLayout constraintLayout2, @NonNull Group group3, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f49400a = constraintLayout;
        this.f49401b = textView;
        this.f49402c = group;
        this.f49403d = textView2;
        this.f49404e = textView3;
        this.f49405f = group2;
        this.f49406g = textView4;
        this.f49407h = textView5;
        this.f49408i = textView6;
        this.f49409j = barrier;
        this.f49410k = constraintLayout2;
        this.f49411l = group3;
        this.f49412m = textView7;
        this.f49413n = textView8;
    }

    @NonNull
    public static o a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0341c.date_tv;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.C0341c.intrusion_prevention_group;
            Group group = (Group) d.a(view2, i10);
            if (group != null) {
                i10 = c.C0341c.intrusion_prevention_time_tv;
                TextView textView2 = (TextView) d.a(view2, i10);
                if (textView2 != null) {
                    i10 = c.C0341c.intrusion_prevention_tv;
                    TextView textView3 = (TextView) d.a(view2, i10);
                    if (textView3 != null) {
                        i10 = c.C0341c.iot_protection_group;
                        Group group2 = (Group) d.a(view2, i10);
                        if (group2 != null) {
                            i10 = c.C0341c.iot_protection_time_tv;
                            TextView textView4 = (TextView) d.a(view2, i10);
                            if (textView4 != null) {
                                i10 = c.C0341c.iot_protection_tv;
                                TextView textView5 = (TextView) d.a(view2, i10);
                                if (textView5 != null) {
                                    i10 = c.C0341c.no_records_tv;
                                    TextView textView6 = (TextView) d.a(view2, i10);
                                    if (textView6 != null) {
                                        i10 = c.C0341c.protection_barrier;
                                        Barrier barrier = (Barrier) d.a(view2, i10);
                                        if (barrier != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                            i10 = c.C0341c.web_protection_group;
                                            Group group3 = (Group) d.a(view2, i10);
                                            if (group3 != null) {
                                                i10 = c.C0341c.web_protection_time_tv;
                                                TextView textView7 = (TextView) d.a(view2, i10);
                                                if (textView7 != null) {
                                                    i10 = c.C0341c.web_protection_tv;
                                                    TextView textView8 = (TextView) d.a(view2, i10);
                                                    if (textView8 != null) {
                                                        return new o(constraintLayout, textView, group, textView2, textView3, group2, textView4, textView5, textView6, barrier, constraintLayout, group3, textView7, textView8);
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
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.layout_antivirus_bar_chart_marker_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49400a;
    }
}
