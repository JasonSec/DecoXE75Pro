package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.ColorPresetView;
import com.tplink.tpm5.widget.seekbar.ColorSeekBar;
import t1.c;
import t1.d;

public final class wm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86218a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86219b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ColorSeekBar f86220c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ColorPresetView f86221d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ColorPresetView f86222e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ColorPresetView f86223f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ColorPresetView f86224g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ColorPresetView f86225h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ColorPresetView f86226i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ColorPresetView f86227j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ColorPresetView f86228k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ColorPresetView f86229l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ColorPresetView f86230m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ColorPresetView f86231n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ColorPresetView f86232o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextField f86233p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f86234q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTextField f86235r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPConstraintCardView f86236s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ConstraintLayout f86237t;

    private wm(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull ColorSeekBar colorSeekBar, @NonNull ColorPresetView colorPresetView, @NonNull ColorPresetView colorPresetView2, @NonNull ColorPresetView colorPresetView3, @NonNull ColorPresetView colorPresetView4, @NonNull ColorPresetView colorPresetView5, @NonNull ColorPresetView colorPresetView6, @NonNull ColorPresetView colorPresetView7, @NonNull ColorPresetView colorPresetView8, @NonNull ColorPresetView colorPresetView9, @NonNull ColorPresetView colorPresetView10, @NonNull ColorPresetView colorPresetView11, @NonNull ColorPresetView colorPresetView12, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ConstraintLayout constraintLayout) {
        this.f86218a = nestedScrollView;
        this.f86219b = button;
        this.f86220c = colorSeekBar;
        this.f86221d = colorPresetView;
        this.f86222e = colorPresetView2;
        this.f86223f = colorPresetView3;
        this.f86224g = colorPresetView4;
        this.f86225h = colorPresetView5;
        this.f86226i = colorPresetView6;
        this.f86227j = colorPresetView7;
        this.f86228k = colorPresetView8;
        this.f86229l = colorPresetView9;
        this.f86230m = colorPresetView10;
        this.f86231n = colorPresetView11;
        this.f86232o = colorPresetView12;
        this.f86233p = tPTextField;
        this.f86234q = tPConstraintCardView;
        this.f86235r = tPTextField2;
        this.f86236s = tPConstraintCardView2;
        this.f86237t = constraintLayout;
    }

    @NonNull
    public static wm a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.background_picture_btn;
        Button button = (Button) d.a(view2, R.id.background_picture_btn);
        if (button != null) {
            i10 = R.id.color_picker_seekbar;
            ColorSeekBar colorSeekBar = (ColorSeekBar) d.a(view2, R.id.color_picker_seekbar);
            if (colorSeekBar != null) {
                i10 = R.id.login_page_color_picker_black;
                ColorPresetView colorPresetView = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_black);
                if (colorPresetView != null) {
                    i10 = R.id.login_page_color_picker_blue;
                    ColorPresetView colorPresetView2 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_blue);
                    if (colorPresetView2 != null) {
                        i10 = R.id.login_page_color_picker_custom;
                        ColorPresetView colorPresetView3 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_custom);
                        if (colorPresetView3 != null) {
                            i10 = R.id.login_page_color_picker_green;
                            ColorPresetView colorPresetView4 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_green);
                            if (colorPresetView4 != null) {
                                i10 = R.id.login_page_color_picker_light_blue;
                                ColorPresetView colorPresetView5 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_light_blue);
                                if (colorPresetView5 != null) {
                                    i10 = R.id.login_page_color_picker_light_green;
                                    ColorPresetView colorPresetView6 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_light_green);
                                    if (colorPresetView6 != null) {
                                        i10 = R.id.login_page_color_picker_light_purple;
                                        ColorPresetView colorPresetView7 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_light_purple);
                                        if (colorPresetView7 != null) {
                                            i10 = R.id.login_page_color_picker_orange;
                                            ColorPresetView colorPresetView8 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_orange);
                                            if (colorPresetView8 != null) {
                                                i10 = R.id.login_page_color_picker_purple;
                                                ColorPresetView colorPresetView9 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_purple);
                                                if (colorPresetView9 != null) {
                                                    i10 = R.id.login_page_color_picker_red;
                                                    ColorPresetView colorPresetView10 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_red);
                                                    if (colorPresetView10 != null) {
                                                        i10 = R.id.login_page_color_picker_white;
                                                        ColorPresetView colorPresetView11 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_white);
                                                        if (colorPresetView11 != null) {
                                                            i10 = R.id.login_page_color_picker_yellow;
                                                            ColorPresetView colorPresetView12 = (ColorPresetView) d.a(view2, R.id.login_page_color_picker_yellow);
                                                            if (colorPresetView12 != null) {
                                                                i10 = R.id.login_page_login_btn_setting;
                                                                TPTextField tPTextField = (TPTextField) d.a(view2, R.id.login_page_login_btn_setting);
                                                                if (tPTextField != null) {
                                                                    i10 = R.id.login_page_login_btn_setting_cv;
                                                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.login_page_login_btn_setting_cv);
                                                                    if (tPConstraintCardView != null) {
                                                                        i10 = R.id.login_page_logo_content_setting;
                                                                        TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.login_page_logo_content_setting);
                                                                        if (tPTextField2 != null) {
                                                                            i10 = R.id.login_page_logo_content_setting_cv;
                                                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.login_page_logo_content_setting_cv);
                                                                            if (tPConstraintCardView2 != null) {
                                                                                i10 = R.id.setting_root_view;
                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.setting_root_view);
                                                                                if (constraintLayout != null) {
                                                                                    return new wm((NestedScrollView) view2, button, colorSeekBar, colorPresetView, colorPresetView2, colorPresetView3, colorPresetView4, colorPresetView5, colorPresetView6, colorPresetView7, colorPresetView8, colorPresetView9, colorPresetView10, colorPresetView11, colorPresetView12, tPTextField, tPConstraintCardView, tPTextField2, tPConstraintCardView2, constraintLayout);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_captive_portal_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86218a;
    }
}
