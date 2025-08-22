package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53100a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f53101b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f53102c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53103d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f53104e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f53105f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f53106g;

    private o(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button, @NonNull g gVar) {
        this.f53100a = constraintLayout;
        this.f53101b = textView;
        this.f53102c = recyclerView;
        this.f53103d = textView2;
        this.f53104e = tPUnderlineButton;
        this.f53105f = button;
        this.f53106g = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.o a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_added_content
            android.view.View r1 = t1.d.a(r10, r0)
            r4 = r1
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_added_list_rv
            android.view.View r1 = t1.d.a(r10, r0)
            r5 = r1
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            if (r5 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_added_title
            android.view.View r1 = t1.d.a(r10, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.link_text_button
            android.view.View r1 = t1.d.a(r10, r0)
            r7 = r1
            com.tplink.design.button.TPUnderlineButton r7 = (com.tplink.design.button.TPUnderlineButton) r7
            if (r7 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.save_btn
            android.view.View r1 = t1.d.a(r10, r0)
            r8 = r1
            android.widget.Button r8 = (android.widget.Button) r8
            if (r8 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x004d
            a7.g r9 = a7.g.a(r1)
            y8.o r0 = new y8.o
            r3 = r10
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r0
        L_0x004d:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y8.o.a(android.view.View):y8.o");
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_added_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53100a;
    }
}
