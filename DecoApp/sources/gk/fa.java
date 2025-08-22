package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class fa implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81845a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81846b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81847c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81848d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f81849e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81850f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f81851g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f81852h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81853i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPIndeterminateProgressButton f81854j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPUnderlineButton f81855k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f81856l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ViewPager2PageIndicator f81857m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f81858n;

    private fa(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ViewPager2 viewPager2, @NonNull TextView textView4, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull TextView textView5, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Group group, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull TextView textView6) {
        this.f81845a = constraintLayout;
        this.f81846b = textView;
        this.f81847c = textView2;
        this.f81848d = textView3;
        this.f81849e = viewPager2;
        this.f81850f = textView4;
        this.f81851g = imageView;
        this.f81852h = tPTextView;
        this.f81853i = textView5;
        this.f81854j = tPIndeterminateProgressButton;
        this.f81855k = tPUnderlineButton;
        this.f81856l = group;
        this.f81857m = viewPager2PageIndicator;
        this.f81858n = textView6;
    }

    @NonNull
    public static fa a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.avs_error_subtitle;
        TextView textView = (TextView) d.a(view2, R.id.avs_error_subtitle);
        if (textView != null) {
            i10 = R.id.avs_error_tip_1;
            TextView textView2 = (TextView) d.a(view2, R.id.avs_error_tip_1);
            if (textView2 != null) {
                i10 = R.id.avs_error_tip_2;
                TextView textView3 = (TextView) d.a(view2, R.id.avs_error_tip_2);
                if (textView3 != null) {
                    i10 = R.id.avs_example_page;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view2, R.id.avs_example_page);
                    if (viewPager2 != null) {
                        i10 = R.id.avs_login_tip;
                        TextView textView4 = (TextView) d.a(view2, R.id.avs_login_tip);
                        if (textView4 != null) {
                            i10 = R.id.avs_logo;
                            ImageView imageView = (ImageView) d.a(view2, R.id.avs_logo);
                            if (imageView != null) {
                                i10 = R.id.avs_welcome_text;
                                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.avs_welcome_text);
                                if (tPTextView != null) {
                                    i10 = R.id.avs_welcome_tip;
                                    TextView textView5 = (TextView) d.a(view2, R.id.avs_welcome_tip);
                                    if (textView5 != null) {
                                        i10 = R.id.btn_avs_enable;
                                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.btn_avs_enable);
                                        if (tPIndeterminateProgressButton != null) {
                                            i10 = R.id.btn_skip;
                                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.btn_skip);
                                            if (tPUnderlineButton != null) {
                                                i10 = R.id.error_group;
                                                Group group = (Group) d.a(view2, R.id.error_group);
                                                if (group != null) {
                                                    i10 = R.id.indicator;
                                                    ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view2, R.id.indicator);
                                                    if (viewPager2PageIndicator != null) {
                                                        i10 = R.id.note_avs_skill;
                                                        TextView textView6 = (TextView) d.a(view2, R.id.note_avs_skill);
                                                        if (textView6 != null) {
                                                            return new fa((ConstraintLayout) view2, textView, textView2, textView3, viewPager2, textView4, imageView, tPTextView, textView5, tPIndeterminateProgressButton, tPUnderlineButton, group, viewPager2PageIndicator, textView6);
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
    public static fa c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fa d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_alexa_setup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81845a;
    }
}
