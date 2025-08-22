package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class zk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86916a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ng f86917b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ng f86918c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ng f86919d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ng f86920e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ng f86921f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ng f86922g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ng f86923h;

    private zk(@NonNull ConstraintLayout constraintLayout, @NonNull ng ngVar, @NonNull ng ngVar2, @NonNull ng ngVar3, @NonNull ng ngVar4, @NonNull ng ngVar5, @NonNull ng ngVar6, @NonNull ng ngVar7) {
        this.f86916a = constraintLayout;
        this.f86917b = ngVar;
        this.f86918c = ngVar2;
        this.f86919d = ngVar3;
        this.f86920e = ngVar4;
        this.f86921f = ngVar5;
        this.f86922g = ngVar6;
        this.f86923h = ngVar7;
    }

    @NonNull
    public static zk a(@NonNull View view) {
        int i10 = R.id.date_1;
        View a10 = d.a(view, R.id.date_1);
        if (a10 != null) {
            ng a11 = ng.a(a10);
            i10 = R.id.date_2;
            View a12 = d.a(view, R.id.date_2);
            if (a12 != null) {
                ng a13 = ng.a(a12);
                i10 = R.id.date_3;
                View a14 = d.a(view, R.id.date_3);
                if (a14 != null) {
                    ng a15 = ng.a(a14);
                    i10 = R.id.date_4;
                    View a16 = d.a(view, R.id.date_4);
                    if (a16 != null) {
                        ng a17 = ng.a(a16);
                        i10 = R.id.date_5;
                        View a18 = d.a(view, R.id.date_5);
                        if (a18 != null) {
                            ng a19 = ng.a(a18);
                            i10 = R.id.date_6;
                            View a20 = d.a(view, R.id.date_6);
                            if (a20 != null) {
                                ng a21 = ng.a(a20);
                                i10 = R.id.date_7;
                                View a22 = d.a(view, R.id.date_7);
                                if (a22 != null) {
                                    return new zk((ConstraintLayout) view, a11, a13, a15, a17, a19, a21, ng.a(a22));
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
    public static zk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_parent_control_horizon_date, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86916a;
    }
}
