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
import androidx.constraintlayout.widget.Group;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85253a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85254b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f85255c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85256d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f85257e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f85258f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f85259g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f85260h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85261i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f85262j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f85263k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f85264l;

    private sb(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull Group group, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f85253a = constraintLayout;
        this.f85254b = button;
        this.f85255c = imageView;
        this.f85256d = textView;
        this.f85257e = imageView2;
        this.f85258f = group;
        this.f85259g = tPUnderlineButton;
        this.f85260h = textView2;
        this.f85261i = textView3;
        this.f85262j = textView4;
        this.f85263k = tPTextView;
        this.f85264l = gVar;
    }

    @NonNull
    public static sb a(@NonNull View view) {
        int i10 = R.id.btn_done;
        Button button = (Button) d.a(view, R.id.btn_done);
        if (button != null) {
            i10 = R.id.center_image;
            ImageView imageView = (ImageView) d.a(view, R.id.center_image);
            if (imageView != null) {
                i10 = R.id.content_tv;
                TextView textView = (TextView) d.a(view, R.id.content_tv);
                if (textView != null) {
                    i10 = R.id.device_image;
                    ImageView imageView2 = (ImageView) d.a(view, R.id.device_image);
                    if (imageView2 != null) {
                        i10 = R.id.group_multi_text;
                        Group group = (Group) d.a(view, R.id.group_multi_text);
                        if (group != null) {
                            i10 = R.id.placement_guide_link_tv;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.placement_guide_link_tv);
                            if (tPUnderlineButton != null) {
                                i10 = R.id.text_multi_1;
                                TextView textView2 = (TextView) d.a(view, R.id.text_multi_1);
                                if (textView2 != null) {
                                    i10 = R.id.text_multi_2;
                                    TextView textView3 = (TextView) d.a(view, R.id.text_multi_2);
                                    if (textView3 != null) {
                                        i10 = R.id.text_multi_3;
                                        TextView textView4 = (TextView) d.a(view, R.id.text_multi_3);
                                        if (textView4 != null) {
                                            i10 = R.id.title_tv;
                                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                                            if (tPTextView != null) {
                                                i10 = R.id.toolbar;
                                                View a10 = d.a(view, R.id.toolbar);
                                                if (a10 != null) {
                                                    return new sb((ConstraintLayout) view, button, imageView, textView, imageView2, group, tPUnderlineButton, textView2, textView3, textView4, tPTextView, g.a(a10));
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
    public static sb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_plug_in_suit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85253a;
    }
}
