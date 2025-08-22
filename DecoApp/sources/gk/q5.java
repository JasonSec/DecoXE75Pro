package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPWaveBallProgressIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84636a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f84637b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f84638c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84639d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPWaveBallProgressIndicator f84640e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84641f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f84642g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f84643h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f84644i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPUnderlineButton f84645j;

    private q5(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull Group group2, @NonNull TextView textView, @NonNull TPWaveBallProgressIndicator tPWaveBallProgressIndicator, @NonNull TextView textView2, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f84636a = constraintLayout;
        this.f84637b = group;
        this.f84638c = group2;
        this.f84639d = textView;
        this.f84640e = tPWaveBallProgressIndicator;
        this.f84641f = textView2;
        this.f84642g = button;
        this.f84643h = tPConstraintCardView;
        this.f84644i = recyclerView;
        this.f84645j = tPUnderlineButton;
    }

    @NonNull
    public static q5 a(@NonNull View view) {
        int i10 = R.id.group_reboot;
        Group group = (Group) d.a(view, R.id.group_reboot);
        if (group != null) {
            i10 = R.id.group_rebooting;
            Group group2 = (Group) d.a(view, R.id.group_rebooting);
            if (group2 != null) {
                i10 = R.id.reboot_note_tv;
                TextView textView = (TextView) d.a(view, R.id.reboot_note_tv);
                if (textView != null) {
                    i10 = R.id.reboot_progress;
                    TPWaveBallProgressIndicator tPWaveBallProgressIndicator = (TPWaveBallProgressIndicator) d.a(view, R.id.reboot_progress);
                    if (tPWaveBallProgressIndicator != null) {
                        i10 = R.id.reboot_tips_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.reboot_tips_tv);
                        if (textView2 != null) {
                            i10 = R.id.select_deco_btn;
                            Button button = (Button) d.a(view, R.id.select_deco_btn);
                            if (button != null) {
                                i10 = R.id.select_deco_card;
                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.select_deco_card);
                                if (tPConstraintCardView != null) {
                                    i10 = R.id.select_deco_rv;
                                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.select_deco_rv);
                                    if (recyclerView != null) {
                                        i10 = R.id.select_deco_tv;
                                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.select_deco_tv);
                                        if (tPUnderlineButton != null) {
                                            return new q5((ConstraintLayout) view, group, group2, textView, tPWaveBallProgressIndicator, textView2, button, tPConstraintCardView, recyclerView, tPUnderlineButton);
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
    public static q5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_reboot_device_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84636a;
    }
}
