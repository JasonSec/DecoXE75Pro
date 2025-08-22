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
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class gh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82157a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f82158b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82159c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPCheckbox f82160d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82161e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f82162f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f82163g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f82164h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPCheckbox f82165i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f82166j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f82167k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f82168l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f82169m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f82170n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final MaterialDivider f82171o;

    private gh(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull TextView textView, @NonNull TPCheckbox tPCheckbox, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Group group, @NonNull TextView textView3, @NonNull TPCheckbox tPCheckbox2, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group2, @NonNull TextView textView5, @NonNull ImageView imageView, @NonNull MaterialDivider materialDivider2) {
        this.f82157a = constraintLayout;
        this.f82158b = materialDivider;
        this.f82159c = textView;
        this.f82160d = tPCheckbox;
        this.f82161e = textView2;
        this.f82162f = tPConstraintCardView;
        this.f82163g = group;
        this.f82164h = textView3;
        this.f82165i = tPCheckbox2;
        this.f82166j = textView4;
        this.f82167k = tPConstraintCardView2;
        this.f82168l = group2;
        this.f82169m = textView5;
        this.f82170n = imageView;
        this.f82171o = materialDivider2;
    }

    @NonNull
    public static gh a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.message_bottom_section;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.message_bottom_section);
        if (materialDivider != null) {
            i10 = R.id.message_date_tv;
            TextView textView = (TextView) d.a(view2, R.id.message_date_tv);
            if (textView != null) {
                i10 = R.id.message_in_cb;
                TPCheckbox tPCheckbox = (TPCheckbox) d.a(view2, R.id.message_in_cb);
                if (tPCheckbox != null) {
                    i10 = R.id.message_in_content;
                    TextView textView2 = (TextView) d.a(view2, R.id.message_in_content);
                    if (textView2 != null) {
                        i10 = R.id.message_in_cv;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.message_in_cv);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.message_in_group;
                            Group group = (Group) d.a(view2, R.id.message_in_group);
                            if (group != null) {
                                i10 = R.id.message_in_time_tv;
                                TextView textView3 = (TextView) d.a(view2, R.id.message_in_time_tv);
                                if (textView3 != null) {
                                    i10 = R.id.message_out_cb;
                                    TPCheckbox tPCheckbox2 = (TPCheckbox) d.a(view2, R.id.message_out_cb);
                                    if (tPCheckbox2 != null) {
                                        i10 = R.id.message_out_content;
                                        TextView textView4 = (TextView) d.a(view2, R.id.message_out_content);
                                        if (textView4 != null) {
                                            i10 = R.id.message_out_cv;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.message_out_cv);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = R.id.message_out_group;
                                                Group group2 = (Group) d.a(view2, R.id.message_out_group);
                                                if (group2 != null) {
                                                    i10 = R.id.message_out_time_tv;
                                                    TextView textView5 = (TextView) d.a(view2, R.id.message_out_time_tv);
                                                    if (textView5 != null) {
                                                        i10 = R.id.message_send_error_iv;
                                                        ImageView imageView = (ImageView) d.a(view2, R.id.message_send_error_iv);
                                                        if (imageView != null) {
                                                            i10 = R.id.message_top_section;
                                                            MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.message_top_section);
                                                            if (materialDivider2 != null) {
                                                                return new gh((ConstraintLayout) view2, materialDivider, textView, tPCheckbox, textView2, tPConstraintCardView, group, textView3, tPCheckbox2, textView4, tPConstraintCardView2, group2, textView5, imageView, materialDivider2);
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
    public static gh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_sms_v2_message, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82157a;
    }
}
