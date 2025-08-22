package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class r4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84923a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84924b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84925c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84926d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84927e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84928f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f84929g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f84930h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f84931i;

    private r4(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView, @NonNull TextView textView5, @NonNull g gVar) {
        this.f84923a = constraintLayout;
        this.f84924b = button;
        this.f84925c = textView;
        this.f84926d = textView2;
        this.f84927e = textView3;
        this.f84928f = textView4;
        this.f84929g = imageView;
        this.f84930h = textView5;
        this.f84931i = gVar;
    }

    @NonNull
    public static r4 a(@NonNull View view) {
        int i10 = R.id.notification_btn;
        Button button = (Button) d.a(view, R.id.notification_btn);
        if (button != null) {
            i10 = R.id.notification_code_tv;
            TextView textView = (TextView) d.a(view, R.id.notification_code_tv);
            if (textView != null) {
                i10 = R.id.notification_description;
                TextView textView2 = (TextView) d.a(view, R.id.notification_description);
                if (textView2 != null) {
                    i10 = R.id.notification_hint_tv1;
                    TextView textView3 = (TextView) d.a(view, R.id.notification_hint_tv1);
                    if (textView3 != null) {
                        i10 = R.id.notification_hint_tv2;
                        TextView textView4 = (TextView) d.a(view, R.id.notification_hint_tv2);
                        if (textView4 != null) {
                            i10 = R.id.notification_iv;
                            ImageView imageView = (ImageView) d.a(view, R.id.notification_iv);
                            if (imageView != null) {
                                i10 = R.id.notification_title;
                                TextView textView5 = (TextView) d.a(view, R.id.notification_title);
                                if (textView5 != null) {
                                    i10 = R.id.toolbar;
                                    View a10 = d.a(view, R.id.toolbar);
                                    if (a10 != null) {
                                        return new r4((ConstraintLayout) view, button, textView, textView2, textView3, textView4, imageView, textView5, g.a(a10));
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
    public static r4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_notification_code, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84923a;
    }
}
