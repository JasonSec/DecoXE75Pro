package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class m6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83650a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f83651b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83652c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f83653d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f83654e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f83655f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f83656g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f83657h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final FragmentContainerView f83658i;

    private m6(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPBlankView tPBlankView, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull Group group, @NonNull ConstraintLayout constraintLayout2, @NonNull FragmentContainerView fragmentContainerView) {
        this.f83650a = constraintLayout;
        this.f83651b = tPSingleLineItemView;
        this.f83652c = textView;
        this.f83653d = tPBlankView;
        this.f83654e = materialCardView;
        this.f83655f = recyclerView;
        this.f83656g = group;
        this.f83657h = constraintLayout2;
        this.f83658i = fragmentContainerView;
    }

    @NonNull
    public static m6 a(@NonNull View view) {
        int i10 = R.id.backup_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.backup_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.backup_tv;
            TextView textView = (TextView) d.a(view, R.id.backup_tv);
            if (textView != null) {
                i10 = R.id.component_blank_view;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.component_blank_view);
                if (tPBlankView != null) {
                    i10 = R.id.component_card;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.component_card);
                    if (materialCardView != null) {
                        i10 = R.id.component_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.component_rv);
                        if (recyclerView != null) {
                            i10 = R.id.config_backup_group;
                            Group group = (Group) d.a(view, R.id.config_backup_group);
                            if (group != null) {
                                i10 = R.id.device_cv;
                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.device_cv);
                                if (constraintLayout != null) {
                                    i10 = R.id.one_device_fv;
                                    FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.one_device_fv);
                                    if (fragmentContainerView != null) {
                                        return new m6((ConstraintLayout) view, tPSingleLineItemView, textView, tPBlankView, materialCardView, recyclerView, group, constraintLayout, fragmentContainerView);
                                    }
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
    public static m6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_system_scaffold, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83650a;
    }
}
