package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.report.c;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48690a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final o f48691b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final p f48692c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final q f48693d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final r f48694e;

    private d(@NonNull NestedScrollView nestedScrollView, @NonNull o oVar, @NonNull p pVar, @NonNull q qVar, @NonNull r rVar) {
        this.f48690a = nestedScrollView;
        this.f48691b = oVar;
        this.f48692c = pVar;
        this.f48693d = qVar;
        this.f48694e = rVar;
    }

    @NonNull
    public static d a(@NonNull View view) {
        int i10 = c.e.connected_card;
        View a10 = t1.d.a(view, i10);
        if (a10 != null) {
            o a11 = o.a(a10);
            i10 = c.e.network_protection_card;
            View a12 = t1.d.a(view, i10);
            if (a12 != null) {
                p a13 = p.a(a12);
                i10 = c.e.network_scan_card;
                View a14 = t1.d.a(view, i10);
                if (a14 != null) {
                    q a15 = q.a(a14);
                    i10 = c.e.new_device_card;
                    View a16 = t1.d.a(view, i10);
                    if (a16 != null) {
                        return new d((NestedScrollView) view, a11, a13, a15, r.a(a16));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.fragment_home_care_report_antivirus, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48690a;
    }
}
