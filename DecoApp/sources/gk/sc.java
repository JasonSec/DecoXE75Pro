package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class sc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f85265a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85266b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f85267c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f85268d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f85269e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f85270f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSearchBar f85271g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f85272h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final e8 f85273i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f85274j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f85275k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f85276l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f85277m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f85278n;

    private sc(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull RecyclerView recyclerView, @NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView2, @NonNull TPSearchBar tPSearchBar, @NonNull RecyclerView recyclerView3, @NonNull e8 e8Var, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f85265a = immersiveCoordinatorLayout;
        this.f85266b = tPConstraintCardView;
        this.f85267c = tPUnderlineButton;
        this.f85268d = recyclerView;
        this.f85269e = nestedScrollView;
        this.f85270f = recyclerView2;
        this.f85271g = tPSearchBar;
        this.f85272h = recyclerView3;
        this.f85273i = e8Var;
        this.f85274j = button;
        this.f85275k = tPConstraintCardView2;
        this.f85276l = imageView;
        this.f85277m = textView;
        this.f85278n = textView2;
    }

    @NonNull
    public static sc a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.banner_container_fl;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.banner_container_fl);
        if (tPConstraintCardView != null) {
            i10 = R.id.bottom_tip;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.bottom_tip);
            if (tPUnderlineButton != null) {
                i10 = R.id.device_settings_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.device_settings_rv);
                if (recyclerView != null) {
                    i10 = R.id.more_nsv;
                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.more_nsv);
                    if (nestedScrollView != null) {
                        i10 = R.id.network_settings_rv;
                        RecyclerView recyclerView2 = (RecyclerView) d.a(view2, R.id.network_settings_rv);
                        if (recyclerView2 != null) {
                            i10 = R.id.search_bar;
                            TPSearchBar tPSearchBar = (TPSearchBar) d.a(view2, R.id.search_bar);
                            if (tPSearchBar != null) {
                                i10 = R.id.tools_rv;
                                RecyclerView recyclerView3 = (RecyclerView) d.a(view2, R.id.tools_rv);
                                if (recyclerView3 != null) {
                                    i10 = R.id.top_bar;
                                    View a10 = d.a(view2, R.id.top_bar);
                                    if (a10 != null) {
                                        e8 a11 = e8.a(a10);
                                        i10 = R.id.vpn_client_guide_btn;
                                        Button button = (Button) d.a(view2, R.id.vpn_client_guide_btn);
                                        if (button != null) {
                                            i10 = R.id.vpn_client_guide_card;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.vpn_client_guide_card);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = R.id.vpn_client_guide_close_iv;
                                                ImageView imageView = (ImageView) d.a(view2, R.id.vpn_client_guide_close_iv);
                                                if (imageView != null) {
                                                    i10 = R.id.vpn_client_guide_tip_tv;
                                                    TextView textView = (TextView) d.a(view2, R.id.vpn_client_guide_tip_tv);
                                                    if (textView != null) {
                                                        i10 = R.id.vpn_client_guide_title_tv;
                                                        TextView textView2 = (TextView) d.a(view2, R.id.vpn_client_guide_title_tv);
                                                        if (textView2 != null) {
                                                            return new sc((ImmersiveCoordinatorLayout) view2, tPConstraintCardView, tPUnderlineButton, recyclerView, nestedScrollView, recyclerView2, tPSearchBar, recyclerView3, a11, button, tPConstraintCardView2, imageView, textView, textView2);
                                                        }
                                                    }
                                                }
                                            }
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
    public static sc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_more_scaffold, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f85265a;
    }
}
