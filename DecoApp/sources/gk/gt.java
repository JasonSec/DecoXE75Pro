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

public final class gt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82229a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f82230b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82231c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82232d;

    private gt(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView) {
        this.f82229a = constraintLayout;
        this.f82230b = recyclerView;
        this.f82231c = tPConstraintCardView;
        this.f82232d = textView;
    }

    @NonNull
    public static gt a(@NonNull View view) {
        int i10 = R.id.setting_item_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.setting_item_list);
        if (recyclerView != null) {
            i10 = R.id.setting_item_list_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.setting_item_list_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.voice_greeting_unit_illusion_tv;
                TextView textView = (TextView) d.a(view, R.id.voice_greeting_unit_illusion_tv);
                if (textView != null) {
                    return new gt((ConstraintLayout) view, recyclerView, tPConstraintCardView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_voice_mail_greeting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82229a;
    }
}
