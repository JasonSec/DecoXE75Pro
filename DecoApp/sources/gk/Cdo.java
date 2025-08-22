package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

/* renamed from: gk.do  reason: invalid class name */
public final class Cdo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81390a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81391b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f81392c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f81393d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPListSectionView f81394e;

    private Cdo(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView) {
        this.f81390a = constraintLayout;
        this.f81391b = tPConstraintCardView;
        this.f81392c = tPTextField;
        this.f81393d = recyclerView;
        this.f81394e = tPListSectionView;
    }

    @NonNull
    public static Cdo a(@NonNull View view) {
        int i10 = R.id.input_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.input_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.input_edit;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.input_edit);
            if (tPTextField != null) {
                i10 = R.id.setting_item_list;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.setting_item_list);
                if (recyclerView != null) {
                    i10 = R.id.unit_subtitle;
                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.unit_subtitle);
                    if (tPListSectionView != null) {
                        return new Cdo((ConstraintLayout) view, tPConstraintCardView, tPTextField, recyclerView, tPListSectionView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static Cdo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static Cdo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_data_setting_input, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81390a;
    }
}
