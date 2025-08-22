package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.text.TPTextView;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49362a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f49363b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f49364c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49365d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49366e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f49367f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f49368g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f49369h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f49370i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final PAGView f49371j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f49372k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextView f49373l;

    private l(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull PAGView pAGView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTextView tPTextView) {
        this.f49362a = constraintLayout;
        this.f49363b = barrier;
        this.f49364c = textView;
        this.f49365d = textView2;
        this.f49366e = textView3;
        this.f49367f = textView4;
        this.f49368g = textView5;
        this.f49369h = textView6;
        this.f49370i = textView7;
        this.f49371j = pAGView;
        this.f49372k = constraintLayout2;
        this.f49373l = tPTextView;
    }

    @NonNull
    public static l a(@NonNull View view) {
        int i10 = c.C0341c.last_week_days_barrier;
        Barrier barrier = (Barrier) d.a(view, i10);
        if (barrier != null) {
            i10 = c.C0341c.last_week_days_common_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0341c.last_week_days_times_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0341c.last_week_days_unit_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0341c.last_year_days_common_tv;
                        TextView textView4 = (TextView) d.a(view, i10);
                        if (textView4 != null) {
                            i10 = c.C0341c.last_year_days_times_tv;
                            TextView textView5 = (TextView) d.a(view, i10);
                            if (textView5 != null) {
                                i10 = c.C0341c.last_year_days_unit_tv;
                                TextView textView6 = (TextView) d.a(view, i10);
                                if (textView6 != null) {
                                    i10 = c.C0341c.no_antivirus_tv;
                                    TextView textView7 = (TextView) d.a(view, i10);
                                    if (textView7 != null) {
                                        i10 = c.C0341c.pag_anim;
                                        PAGView pAGView = (PAGView) d.a(view, i10);
                                        if (pAGView != null) {
                                            i10 = c.C0341c.protect_summary_cl;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                                            if (constraintLayout != null) {
                                                i10 = c.C0341c.protect_title_tv;
                                                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                                if (tPTextView != null) {
                                                    return new l((ConstraintLayout) view, barrier, textView, textView2, textView3, textView4, textView5, textView6, textView7, pAGView, constraintLayout, tPTextView);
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
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_security_summary_common, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49362a;
    }
}
