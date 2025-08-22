package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class z0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86782a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f86783b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86784c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f86785d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86786e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f86787f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ek f86788g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f86789h;

    private z0(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull ek ekVar, @NonNull g gVar) {
        this.f86782a = constraintLayout;
        this.f86783b = constraintLayout2;
        this.f86784c = tPConstraintCardView;
        this.f86785d = imageView;
        this.f86786e = textView;
        this.f86787f = recyclerView;
        this.f86788g = ekVar;
        this.f86789h = gVar;
    }

    @NonNull
    public static z0 a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R.id.backup_tip_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.backup_tip_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.backup_tip_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.backup_tip_iv);
            if (imageView != null) {
                i10 = R.id.backup_tip_tv;
                TextView textView = (TextView) d.a(view, R.id.backup_tip_tv);
                if (textView != null) {
                    i10 = R.id.clients_apply_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.clients_apply_list_rv);
                    if (recyclerView != null) {
                        i10 = R.id.manager_tip_layout;
                        View a10 = d.a(view, R.id.manager_tip_layout);
                        if (a10 != null) {
                            ek a11 = ek.a(a10);
                            i10 = R.id.toolbar;
                            View a12 = d.a(view, R.id.toolbar);
                            if (a12 != null) {
                                return new z0(constraintLayout, constraintLayout, tPConstraintCardView, imageView, textView, recyclerView, a11, g.a(a12));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_access_control, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86782a;
    }
}
