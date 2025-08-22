package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85619a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f85620b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final dk f85621c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f85622d;

    private u3(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull dk dkVar, @NonNull g gVar) {
        this.f85619a = constraintLayout;
        this.f85620b = ekVar;
        this.f85621c = dkVar;
        this.f85622d = gVar;
    }

    @NonNull
    public static u3 a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            View a12 = d.a(view, R.id.schedule_detail_ll);
            if (a12 != null) {
                dk a13 = dk.a(a12);
                View a14 = d.a(view, R.id.toolbar);
                if (a14 != null) {
                    return new u3((ConstraintLayout) view, a11, a13, g.a(a14));
                }
                i10 = R.id.toolbar;
            } else {
                i10 = R.id.schedule_detail_ll;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_led_schedule_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85619a;
    }
}
