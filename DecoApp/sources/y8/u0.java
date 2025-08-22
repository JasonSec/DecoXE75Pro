package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class u0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53255a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f53256b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewStub f53257c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53258d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f53259e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f53260f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ViewStub f53261g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ViewStub f53262h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f53263i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialToolbar f53264j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f53265k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final LinearLayout f53266l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ViewStub f53267m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ViewStub f53268n;

    private u0(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull ViewStub viewStub, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ViewStub viewStub2, @NonNull ViewStub viewStub3, @NonNull TextView textView3, @NonNull MaterialToolbar materialToolbar, @NonNull Button button, @NonNull LinearLayout linearLayout, @NonNull ViewStub viewStub4, @NonNull ViewStub viewStub5) {
        this.f53255a = constraintLayout;
        this.f53256b = appBarLayout;
        this.f53257c = viewStub;
        this.f53258d = textView;
        this.f53259e = imageView;
        this.f53260f = textView2;
        this.f53261g = viewStub2;
        this.f53262h = viewStub3;
        this.f53263i = textView3;
        this.f53264j = materialToolbar;
        this.f53265k = button;
        this.f53266l = linearLayout;
        this.f53267m = viewStub4;
        this.f53268n = viewStub5;
    }

    @NonNull
    public static u0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, i10);
        if (appBarLayout != null) {
            i10 = c.d.ble_connect_device;
            ViewStub viewStub = (ViewStub) d.a(view2, i10);
            if (viewStub != null) {
                i10 = c.d.contact_us_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.d.content_iv;
                    ImageView imageView = (ImageView) d.a(view2, i10);
                    if (imageView != null) {
                        i10 = c.d.link_text_button;
                        TextView textView2 = (TextView) d.a(view2, i10);
                        if (textView2 != null) {
                            i10 = c.d.need_update_deco_firmware;
                            ViewStub viewStub2 = (ViewStub) d.a(view2, i10);
                            if (viewStub2 != null) {
                                i10 = c.d.need_update_tapo_firmware;
                                ViewStub viewStub3 = (ViewStub) d.a(view2, i10);
                                if (viewStub3 != null) {
                                    i10 = c.d.title_text_view;
                                    TextView textView3 = (TextView) d.a(view2, i10);
                                    if (textView3 != null) {
                                        i10 = c.d.toolbar;
                                        MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view2, i10);
                                        if (materialToolbar != null) {
                                            i10 = c.d.try_again_btn;
                                            Button button = (Button) d.a(view2, i10);
                                            if (button != null) {
                                                i10 = c.d.view_stub_layout;
                                                LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
                                                if (linearLayout != null) {
                                                    i10 = c.d.wifi_connect_device;
                                                    ViewStub viewStub4 = (ViewStub) d.a(view2, i10);
                                                    if (viewStub4 != null) {
                                                        i10 = c.d.wifi_connect_unsupport;
                                                        ViewStub viewStub5 = (ViewStub) d.a(view2, i10);
                                                        if (viewStub5 != null) {
                                                            return new u0((ConstraintLayout) view2, appBarLayout, viewStub, textView, imageView, textView2, viewStub2, viewStub3, textView3, materialToolbar, button, linearLayout, viewStub4, viewStub5);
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
    public static u0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_unable_connect_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53255a;
    }
}
