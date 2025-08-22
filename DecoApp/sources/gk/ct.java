package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ct implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81124a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final CheckBox f81125b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81126c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81127d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81128e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f81129f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f81130g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81131h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81132i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81133j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f81134k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final CheckBox f81135l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f81136m;

    private ct(@NonNull ConstraintLayout constraintLayout, @NonNull CheckBox checkBox, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Button button, @NonNull Group group, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPTextView tPTextView, @NonNull CheckBox checkBox2, @NonNull TextView textView5) {
        this.f81124a = constraintLayout;
        this.f81125b = checkBox;
        this.f81126c = tPConstraintCardView;
        this.f81127d = textView;
        this.f81128e = tPConstraintCardView2;
        this.f81129f = button;
        this.f81130g = group;
        this.f81131h = textView2;
        this.f81132i = textView3;
        this.f81133j = textView4;
        this.f81134k = tPTextView;
        this.f81135l = checkBox2;
        this.f81136m = textView5;
    }

    @NonNull
    public static ct a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.app_agreement;
        CheckBox checkBox = (CheckBox) d.a(view2, R.id.app_agreement);
        if (checkBox != null) {
            i10 = R.id.app_agreement_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.app_agreement_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.app_agreement_tv;
                TextView textView = (TextView) d.a(view2, R.id.app_agreement_tv);
                if (textView != null) {
                    i10 = R.id.app_experience_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.app_experience_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.confirm_btn;
                        Button button = (Button) d.a(view2, R.id.confirm_btn);
                        if (button != null) {
                            i10 = R.id.group_privacy;
                            Group group = (Group) d.a(view2, R.id.group_privacy);
                            if (group != null) {
                                i10 = R.id.ueip_policy_update_content1;
                                TextView textView2 = (TextView) d.a(view2, R.id.ueip_policy_update_content1);
                                if (textView2 != null) {
                                    i10 = R.id.ueip_policy_update_content2;
                                    TextView textView3 = (TextView) d.a(view2, R.id.ueip_policy_update_content2);
                                    if (textView3 != null) {
                                        i10 = R.id.ueip_policy_update_content3;
                                        TextView textView4 = (TextView) d.a(view2, R.id.ueip_policy_update_content3);
                                        if (textView4 != null) {
                                            i10 = R.id.ueip_policy_update_title;
                                            TPTextView tPTextView = (TPTextView) d.a(view2, R.id.ueip_policy_update_title);
                                            if (tPTextView != null) {
                                                i10 = R.id.user_experience;
                                                CheckBox checkBox2 = (CheckBox) d.a(view2, R.id.user_experience);
                                                if (checkBox2 != null) {
                                                    i10 = R.id.user_experience_tv;
                                                    TextView textView5 = (TextView) d.a(view2, R.id.user_experience_tv);
                                                    if (textView5 != null) {
                                                        return new ct((ConstraintLayout) view2, checkBox, tPConstraintCardView, textView, tPConstraintCardView2, button, group, textView2, textView3, textView4, tPTextView, checkBox2, textView5);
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
    public static ct c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ct d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_ueip_device_ga_update, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81124a;
    }
}
