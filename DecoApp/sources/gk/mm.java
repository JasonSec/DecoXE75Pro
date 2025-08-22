package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83767a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f83768b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83769c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83770d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f83771e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83772f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f83773g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83774h;

    private mm(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView) {
        this.f83767a = constraintLayout;
        this.f83768b = tPIndeterminateProgressButton;
        this.f83769c = imageView;
        this.f83770d = tPConstraintCardView;
        this.f83771e = recyclerView;
        this.f83772f = tPConstraintCardView2;
        this.f83773g = tPListSectionView;
        this.f83774h = textView;
    }

    @NonNull
    public static mm a(@NonNull View view) {
        int i10 = R.id.confirm_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.confirm_btn);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.port_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.port_iv);
            if (imageView != null) {
                i10 = R.id.port_list_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.port_list_cv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.port_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.port_list_rv);
                    if (recyclerView != null) {
                        i10 = R.id.select_port_cv;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.select_port_cv);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.select_port_section;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.select_port_section);
                            if (tPListSectionView != null) {
                                i10 = R.id.select_port_tip;
                                TextView textView = (TextView) d.a(view, R.id.select_port_tip);
                                if (textView != null) {
                                    return new mm((ConstraintLayout) view, tPIndeterminateProgressButton, imageView, tPConstraintCardView, recyclerView, tPConstraintCardView2, tPListSectionView, textView);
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
    public static mm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_bridge_port_switch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83767a;
    }
}
