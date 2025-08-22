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
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85609a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f85610b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f85611c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f85612d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85613e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f85614f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f85615g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f85616h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ek f85617i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f85618j;

    private u2(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView2, @NonNull ek ekVar, @NonNull g gVar) {
        this.f85609a = constraintLayout;
        this.f85610b = tPUnderlineButton;
        this.f85611c = tPBlankView;
        this.f85612d = recyclerView;
        this.f85613e = textView;
        this.f85614f = tPSingleLineItemView;
        this.f85615g = tPConstraintCardView;
        this.f85616h = textView2;
        this.f85617i = ekVar;
        this.f85618j = gVar;
    }

    @NonNull
    public static u2 a(@NonNull View view) {
        int i10 = R.id.easy_mesh_agent_tip;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.easy_mesh_agent_tip);
        if (tPUnderlineButton != null) {
            i10 = R.id.easy_mesh_device_empty_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.easy_mesh_device_empty_view);
            if (tPBlankView != null) {
                i10 = R.id.easy_mesh_device_list_view;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.easy_mesh_device_list_view);
                if (recyclerView != null) {
                    i10 = R.id.easy_mesh_device_title;
                    TextView textView = (TextView) d.a(view, R.id.easy_mesh_device_title);
                    if (textView != null) {
                        i10 = R.id.easy_mesh_status;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.easy_mesh_status);
                        if (tPSingleLineItemView != null) {
                            i10 = R.id.easy_mesh_status_card;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.easy_mesh_status_card);
                            if (tPConstraintCardView != null) {
                                i10 = R.id.easy_mesh_tip;
                                TextView textView2 = (TextView) d.a(view, R.id.easy_mesh_tip);
                                if (textView2 != null) {
                                    i10 = R.id.manager_tip_layout;
                                    View a10 = d.a(view, R.id.manager_tip_layout);
                                    if (a10 != null) {
                                        ek a11 = ek.a(a10);
                                        i10 = R.id.toolbar;
                                        View a12 = d.a(view, R.id.toolbar);
                                        if (a12 != null) {
                                            return new u2((ConstraintLayout) view, tPUnderlineButton, tPBlankView, recyclerView, textView, tPSingleLineItemView, tPConstraintCardView, textView2, a11, g.a(a12));
                                        }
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
    public static u2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_easy_mesh, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85609a;
    }
}
