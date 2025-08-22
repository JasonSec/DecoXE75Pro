package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class b2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66269a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f66270b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f66271c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66272d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f66273e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialButton f66274f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f66275g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f66276h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f66277i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f66278j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialToolbar f66279k;

    private b2(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull MaterialButton materialButton, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull MaterialToolbar materialToolbar) {
        this.f66269a = constraintLayout;
        this.f66270b = group;
        this.f66271c = tPUnderlineButton;
        this.f66272d = textView;
        this.f66273e = linearLayout;
        this.f66274f = materialButton;
        this.f66275g = textView2;
        this.f66276h = imageView;
        this.f66277i = textView3;
        this.f66278j = textView4;
        this.f66279k = materialToolbar;
    }

    @NonNull
    public static b2 a(@NonNull View view) {
        int i10 = c.i.has_wifi_ly;
        Group group = (Group) d.a(view, i10);
        if (group != null) {
            i10 = c.i.next_btn;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
            if (tPUnderlineButton != null) {
                i10 = c.i.no_wifi_content_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.i.no_wifi_ly;
                    LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
                    if (linearLayout != null) {
                        i10 = c.i.permission_btn;
                        MaterialButton materialButton = (MaterialButton) d.a(view, i10);
                        if (materialButton != null) {
                            i10 = c.i.permission_content_tv;
                            TextView textView2 = (TextView) d.a(view, i10);
                            if (textView2 != null) {
                                i10 = c.i.permission_icon_iv;
                                ImageView imageView = (ImageView) d.a(view, i10);
                                if (imageView != null) {
                                    i10 = c.i.permission_title_tv;
                                    TextView textView3 = (TextView) d.a(view, i10);
                                    if (textView3 != null) {
                                        i10 = c.i.problem_btn;
                                        TextView textView4 = (TextView) d.a(view, i10);
                                        if (textView4 != null) {
                                            i10 = c.i.toolbar;
                                            MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                                            if (materialToolbar != null) {
                                                return new b2((ConstraintLayout) view, group, tPUnderlineButton, textView, linearLayout, materialButton, textView2, imageView, textView3, textView4, materialToolbar);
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
    public static b2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_wifi_interfer_permission_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66269a;
    }
}
