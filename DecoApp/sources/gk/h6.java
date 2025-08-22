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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class h6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82334a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82335b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f82336c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f82337d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f82338e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPLoadingIndicator f82339f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f82340g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f82341h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f82342i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPLoadingIndicator f82343j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f82344k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPBlankView f82345l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final RecyclerView f82346m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPRefreshLayout f82347n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final g f82348o;

    private h6(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPTextField tPTextField, @NonNull Button button, @NonNull Group group, @NonNull TPLoadingIndicator tPLoadingIndicator2, @NonNull ImageView imageView, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull g gVar) {
        this.f82334a = constraintLayout;
        this.f82335b = textView;
        this.f82336c = constraintLayout2;
        this.f82337d = constraintLayout3;
        this.f82338e = tPUnderlineButton;
        this.f82339f = tPLoadingIndicator;
        this.f82340g = tPTextField;
        this.f82341h = button;
        this.f82342i = group;
        this.f82343j = tPLoadingIndicator2;
        this.f82344k = imageView;
        this.f82345l = tPBlankView;
        this.f82346m = recyclerView;
        this.f82347n = tPRefreshLayout;
        this.f82348o = gVar;
    }

    @NonNull
    public static h6 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.bottom_delete_right_tv;
        TextView textView = (TextView) d.a(view2, R.id.bottom_delete_right_tv);
        if (textView != null) {
            i10 = R.id.bottom_message_edit_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.bottom_message_edit_cl);
            if (constraintLayout != null) {
                i10 = R.id.bottom_operation_cl;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.bottom_operation_cl);
                if (constraintLayout2 != null) {
                    i10 = R.id.bottom_select_all_tv;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.bottom_select_all_tv);
                    if (tPUnderlineButton != null) {
                        i10 = R.id.header;
                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.header);
                        if (tPLoadingIndicator != null) {
                            i10 = R.id.message_et;
                            TPTextField tPTextField = (TPTextField) d.a(view2, R.id.message_et);
                            if (tPTextField != null) {
                                i10 = R.id.message_send_button;
                                Button button = (Button) d.a(view2, R.id.message_send_button);
                                if (button != null) {
                                    i10 = R.id.message_send_group;
                                    Group group = (Group) d.a(view2, R.id.message_send_group);
                                    if (group != null) {
                                        i10 = R.id.message_send_indicator;
                                        TPLoadingIndicator tPLoadingIndicator2 = (TPLoadingIndicator) d.a(view2, R.id.message_send_indicator);
                                        if (tPLoadingIndicator2 != null) {
                                            i10 = R.id.message_send_indicator_bg_iv;
                                            ImageView imageView = (ImageView) d.a(view2, R.id.message_send_indicator_bg_iv);
                                            if (imageView != null) {
                                                i10 = R.id.sms_empty_tv;
                                                TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.sms_empty_tv);
                                                if (tPBlankView != null) {
                                                    i10 = R.id.sms_list_rv;
                                                    RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.sms_list_rv);
                                                    if (recyclerView != null) {
                                                        i10 = R.id.swipe_refresh_layout;
                                                        TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view2, R.id.swipe_refresh_layout);
                                                        if (tPRefreshLayout != null) {
                                                            i10 = R.id.toolbar;
                                                            View a10 = d.a(view2, R.id.toolbar);
                                                            if (a10 != null) {
                                                                return new h6((ConstraintLayout) view2, textView, constraintLayout, constraintLayout2, tPUnderlineButton, tPLoadingIndicator, tPTextField, button, group, tPLoadingIndicator2, imageView, tPBlankView, recyclerView, tPRefreshLayout, g.a(a10));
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
    public static h6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_sms_v2_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82334a;
    }
}
