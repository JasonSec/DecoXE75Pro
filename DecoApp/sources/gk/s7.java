package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class s7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85221a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85222b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f85223c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85224d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85225e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f85226f;

    private s7(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull g gVar) {
        this.f85221a = constraintLayout;
        this.f85222b = tPConstraintCardView;
        this.f85223c = recyclerView;
        this.f85224d = textView;
        this.f85225e = textView2;
        this.f85226f = gVar;
    }

    @NonNull
    public static s7 a(@NonNull View view) {
        int i10 = R.id.band_select_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.band_select_ccv);
        if (tPConstraintCardView != null) {
            i10 = R.id.band_select_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.band_select_rv);
            if (recyclerView != null) {
                i10 = R.id.band_tip;
                TextView textView = (TextView) d.a(view, R.id.band_tip);
                if (textView != null) {
                    i10 = R.id.band_tip_2;
                    TextView textView2 = (TextView) d.a(view, R.id.band_tip_2);
                    if (textView2 != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            return new s7((ConstraintLayout) view, tPConstraintCardView, recyclerView, textView, textView2, g.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_bands, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85221a;
    }
}
