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
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class e0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81473a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81474b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81475c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f81476d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f81477e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f81478f;

    private e0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull g gVar) {
        this.f81473a = constraintLayout;
        this.f81474b = tPConstraintCardView;
        this.f81475c = textView;
        this.f81476d = recyclerView;
        this.f81477e = tPSingleLineItemView;
        this.f81478f = gVar;
    }

    @NonNull
    public static e0 a(@NonNull View view) {
        int i10 = R.id.backup_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.backup_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.backup_disable_hint;
            TextView textView = (TextView) d.a(view, R.id.backup_disable_hint);
            if (textView != null) {
                i10 = R.id.backup_feature_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.backup_feature_rv);
                if (recyclerView != null) {
                    i10 = R.id.backup_sw;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.backup_sw);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            return new e0((ConstraintLayout) view, tPConstraintCardView, textView, recyclerView, tPSingleLineItemView, g.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_backup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81473a;
    }
}
