package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class r0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84885a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84886b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f84887c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f84888d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f84889e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f84890f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FloatingActionButton f84891g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f84892h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f84893i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Layer f84894j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Group f84895k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f84896l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f84897m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f84898n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f84899o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPSingleLineItemView f84900p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ConstraintLayout f84901q;

    private r0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Layer layer, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull FloatingActionButton floatingActionButton, @NonNull ConstraintLayout constraintLayout2, @NonNull Button button2, @NonNull Layer layer2, @NonNull Group group2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull ConstraintLayout constraintLayout3) {
        this.f84885a = constraintLayout;
        this.f84886b = button;
        this.f84887c = layer;
        this.f84888d = group;
        this.f84889e = tPConstraintCardView;
        this.f84890f = imageView;
        this.f84891g = floatingActionButton;
        this.f84892h = constraintLayout2;
        this.f84893i = button2;
        this.f84894j = layer2;
        this.f84895k = group2;
        this.f84896l = tPConstraintCardView2;
        this.f84897m = tPSingleLineItemView;
        this.f84898n = textView;
        this.f84899o = imageView2;
        this.f84900p = tPSingleLineItemView2;
        this.f84901q = constraintLayout3;
    }

    @NonNull
    public static r0 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.login_page_add_terms;
        Button button = (Button) d.a(view2, R.id.login_page_add_terms);
        if (button != null) {
            i10 = R.id.login_page_add_terms_box;
            Layer layer = (Layer) d.a(view2, R.id.login_page_add_terms_box);
            if (layer != null) {
                i10 = R.id.login_page_add_terms_group;
                Group group = (Group) d.a(view2, R.id.login_page_add_terms_group);
                if (group != null) {
                    i10 = R.id.login_page_background_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.login_page_background_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.login_page_background_iv;
                        ImageView imageView = (ImageView) d.a(view2, R.id.login_page_background_iv);
                        if (imageView != null) {
                            i10 = R.id.login_page_background_setting_btn;
                            FloatingActionButton floatingActionButton = (FloatingActionButton) d.a(view2, R.id.login_page_background_setting_btn);
                            if (floatingActionButton != null) {
                                i10 = R.id.login_page_detail_group;
                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.login_page_detail_group);
                                if (constraintLayout != null) {
                                    i10 = R.id.login_page_login_btn;
                                    Button button2 = (Button) d.a(view2, R.id.login_page_login_btn);
                                    if (button2 != null) {
                                        i10 = R.id.login_page_login_btn_box;
                                        Layer layer2 = (Layer) d.a(view2, R.id.login_page_login_btn_box);
                                        if (layer2 != null) {
                                            i10 = R.id.login_page_login_btn_group;
                                            Group group2 = (Group) d.a(view2, R.id.login_page_login_btn_group);
                                            if (group2 != null) {
                                                i10 = R.id.login_page_login_card;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.login_page_login_card);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.login_page_login_passwd_tl;
                                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.login_page_login_passwd_tl);
                                                    if (tPSingleLineItemView != null) {
                                                        i10 = R.id.login_page_logo_content_tv;
                                                        TextView textView = (TextView) d.a(view2, R.id.login_page_logo_content_tv);
                                                        if (textView != null) {
                                                            i10 = R.id.login_page_logo_iv;
                                                            ImageView imageView2 = (ImageView) d.a(view2, R.id.login_page_logo_iv);
                                                            if (imageView2 != null) {
                                                                i10 = R.id.login_page_terms;
                                                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.login_page_terms);
                                                                if (tPSingleLineItemView2 != null) {
                                                                    i10 = R.id.root_scroll_view;
                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.root_scroll_view);
                                                                    if (constraintLayout2 != null) {
                                                                        return new r0((ConstraintLayout) view2, button, layer, group, tPConstraintCardView, imageView, floatingActionButton, constraintLayout, button2, layer2, group2, tPConstraintCardView2, tPSingleLineItemView, textView, imageView2, tPSingleLineItemView2, constraintLayout2);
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
    public static r0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_captive_portal_login_page, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84885a;
    }
}
