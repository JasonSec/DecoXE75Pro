package gk;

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

public final class ls implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83592a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f83593b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83594c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83595d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83596e;

    private ls(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView) {
        this.f83592a = constraintLayout;
        this.f83593b = constraintLayout2;
        this.f83594c = recyclerView;
        this.f83595d = tPConstraintCardView;
        this.f83596e = textView;
    }

    @NonNull
    public static ls a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R.id.device_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.device_list_rv);
        if (recyclerView != null) {
            i10 = R.id.set_backup_deco_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.set_backup_deco_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.set_backup_deco_note;
                TextView textView = (TextView) d.a(view, R.id.set_backup_deco_note);
                if (textView != null) {
                    return new ls(constraintLayout, constraintLayout, recyclerView, tPConstraintCardView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ls c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ls d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_set_backup_deco, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83592a;
    }
}
