package gk;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f86609a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86610b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f86611c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f86612d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f86613e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ek f86614f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FragmentContainerView f86615g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f86616h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f86617i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final h f86618j;

    private y7(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull Button button, @NonNull NestedScrollView nestedScrollView, @NonNull ek ekVar, @NonNull FragmentContainerView fragmentContainerView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull h hVar) {
        this.f86609a = coordinatorLayout;
        this.f86610b = textView;
        this.f86611c = imageView;
        this.f86612d = button;
        this.f86613e = nestedScrollView;
        this.f86614f = ekVar;
        this.f86615g = fragmentContainerView;
        this.f86616h = textView2;
        this.f86617i = textView3;
        this.f86618j = hVar;
    }

    @NonNull
    public static y7 a(@NonNull View view) {
        int i10 = R.id.guide_description;
        TextView textView = (TextView) d.a(view, R.id.guide_description);
        if (textView != null) {
            i10 = R.id.guide_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.guide_iv);
            if (imageView != null) {
                i10 = R.id.guide_turn_on_bt;
                Button button = (Button) d.a(view, R.id.guide_turn_on_bt);
                if (button != null) {
                    i10 = R.id.guide_view;
                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.guide_view);
                    if (nestedScrollView != null) {
                        i10 = R.id.manager_tip_layout;
                        View a10 = d.a(view, R.id.manager_tip_layout);
                        if (a10 != null) {
                            ek a11 = ek.a(a10);
                            i10 = R.id.wireless_content;
                            FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.wireless_content);
                            if (fragmentContainerView != null) {
                                i10 = R.id.wireless_guest_eco_action_tv;
                                TextView textView2 = (TextView) d.a(view, R.id.wireless_guest_eco_action_tv);
                                if (textView2 != null) {
                                    i10 = R.id.wireless_guest_off_tip_tv;
                                    TextView textView3 = (TextView) d.a(view, R.id.wireless_guest_off_tip_tv);
                                    if (textView3 != null) {
                                        i10 = R.id.wireless_toolbar;
                                        View a12 = d.a(view, R.id.wireless_toolbar);
                                        if (a12 != null) {
                                            return new y7((CoordinatorLayout) view, textView, imageView, button, nestedScrollView, a11, fragmentContainerView, textView2, textView3, h.a(a12));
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
    public static y7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_guest_home, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f86609a;
    }
}
