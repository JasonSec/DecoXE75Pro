package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template;

import android.graphics.BitmapFactory;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.onboarding.template.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.lu;
import kotlin.d1;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sb.c;
import sb.d;

public class i extends a<MeshGuideTipViewModel> {

    /* renamed from: b  reason: collision with root package name */
    private int f76905b = 1;

    /* renamed from: c  reason: collision with root package name */
    private final lu f76906c;

    /* renamed from: d  reason: collision with root package name */
    private c f76907d;

    public i(View view) {
        super(view);
        this.f76906c = lu.a(view);
    }

    private void j(MeshGuideTipViewModel meshGuideTipViewModel, PAGView pAGView) {
        int i10 = this.f76905b;
        if (i10 > 1) {
            this.f76905b = i10 - 1;
            u(meshGuideTipViewModel, pAGView);
        }
    }

    private void k(MeshGuideTipViewModel meshGuideTipViewModel, PAGView pAGView) {
        int i10 = this.f76905b;
        if (i10 < 3) {
            this.f76905b = i10 + 1;
            u(meshGuideTipViewModel, pAGView);
        }
    }

    private void l(MeshGuideTipViewModel meshGuideTipViewModel, PAGView pAGView) {
        g.g(this.f76906c.f83608b).r(new d(this)).j(new e(this, meshGuideTipViewModel, pAGView)).c(new f(this, meshGuideTipViewModel, pAGView)).s();
        if (g.q(this.f76906c.f83608b.getContext())) {
            this.f76906c.f83610d.setClickable(false);
            this.f76906c.f83609c.setClickable(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(MeshGuideTipViewModel meshGuideTipViewModel, PAGView pAGView, View view) {
        if (this.f76907d == null) {
            this.f76907d = new c();
        }
        if (!this.f76907d.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/installguide/template/MeshGuideTipViewDelegate", "lambda$bindViewModel$0", new Object[]{view}))) {
            j(meshGuideTipViewModel, pAGView);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(MeshGuideTipViewModel meshGuideTipViewModel, PAGView pAGView, View view) {
        if (this.f76907d == null) {
            this.f76907d = new c();
        }
        if (!this.f76907d.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/installguide/template/MeshGuideTipViewDelegate", "lambda$bindViewModel$1", new Object[]{view}))) {
            k(meshGuideTipViewModel, pAGView);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o() {
        return this.f76906c.f83611e.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 p(MeshGuideTipViewModel meshGuideTipViewModel, PAGView pAGView) {
        j(meshGuideTipViewModel, pAGView);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 q(MeshGuideTipViewModel meshGuideTipViewModel, PAGView pAGView) {
        k(meshGuideTipViewModel, pAGView);
        return null;
    }

    private void r(int i10, String str, @NonNull PAGView pAGView) {
        PAGFile R = ExtensionsKt.R(this.f75307a.getContext(), str);
        R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(this.f75307a.getContext().getResources(), i10)));
        R.replaceImage(1, PAGImage.FromBitmap(BitmapFactory.decodeResource(this.f75307a.getContext().getResources(), i10)));
        pAGView.freeCache();
        pAGView.setComposition(R);
        pAGView.setRepeatCount(1);
        pAGView.play();
    }

    private void s(@NonNull ImageView imageView, boolean z10) {
        imageView.setAlpha(z10 ? 1.0f : 0.5f);
        imageView.setEnabled(z10);
    }

    private void t(@NonNull MeshGuideTipViewModel meshGuideTipViewModel) {
        RelativeLayout relativeLayout;
        int i10;
        if (meshGuideTipViewModel.b() <= 0 || meshGuideTipViewModel.c() == null || meshGuideTipViewModel.c().isEmpty()) {
            relativeLayout = this.f76906c.f83612f;
            i10 = 8;
        } else {
            relativeLayout = this.f76906c.f83612f;
            i10 = 0;
        }
        relativeLayout.setVisibility(i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void u(com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuideTipViewModel r5, org.libpag.PAGView r6) {
        /*
            r4 = this;
            int r0 = r4.f76905b
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0038
            r3 = 2
            if (r0 == r3) goto L_0x0026
            r3 = 3
            if (r0 == r3) goto L_0x000d
            goto L_0x0064
        L_0x000d:
            gk.lu r0 = r4.f76906c
            android.widget.TextView r0 = r0.f83611e
            r3 = 2131959074(0x7f131d22, float:1.9554778E38)
            r0.setText(r3)
            gk.lu r0 = r4.f76906c
            android.widget.ImageView r0 = r0.f83609c
            r4.s(r0, r2)
            gk.lu r0 = r4.f76906c
            android.widget.ImageView r0 = r0.f83610d
            r4.s(r0, r1)
            goto L_0x0050
        L_0x0026:
            gk.lu r0 = r4.f76906c
            android.widget.TextView r0 = r0.f83611e
            r1 = 2131959076(0x7f131d24, float:1.9554782E38)
            r0.setText(r1)
            gk.lu r0 = r4.f76906c
            android.widget.ImageView r0 = r0.f83609c
            r4.s(r0, r2)
            goto L_0x0049
        L_0x0038:
            gk.lu r0 = r4.f76906c
            android.widget.TextView r0 = r0.f83611e
            r3 = 2131959073(0x7f131d21, float:1.9554776E38)
            r0.setText(r3)
            gk.lu r0 = r4.f76906c
            android.widget.ImageView r0 = r0.f83609c
            r4.s(r0, r1)
        L_0x0049:
            gk.lu r0 = r4.f76906c
            android.widget.ImageView r0 = r0.f83610d
            r4.s(r0, r2)
        L_0x0050:
            int r0 = r5.b()
            java.util.List r5 = r5.c()
            int r1 = r4.f76905b
            int r1 = r1 - r2
            java.lang.Object r5 = r5.get(r1)
            java.lang.String r5 = (java.lang.String) r5
            r4.r(r0, r5, r6)
        L_0x0064:
            gk.lu r5 = r4.f76906c
            com.tplink.design.card.TPConstraintCardView r5 = r5.f83608b
            android.content.Context r5 = r5.getContext()
            boolean r5 = com.tplink.design.util.accessibility.g.q(r5)
            if (r5 == 0) goto L_0x007f
            gk.lu r5 = r4.f76906c
            com.tplink.design.card.TPConstraintCardView r6 = r5.f83608b
            android.widget.TextView r5 = r5.f83611e
            java.lang.CharSequence r5 = r5.getText()
            r6.announceForAccessibility(r5)
        L_0x007f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.i.u(com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuideTipViewModel, org.libpag.PAGView):void");
    }

    /* renamed from: i */
    public void b(@NonNull MeshGuideTipViewModel meshGuideTipViewModel) {
        t(meshGuideTipViewModel);
        PAGView pAGView = new PAGView(this.f75307a.getContext());
        pAGView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f76906c.f83612f.addView(pAGView);
        this.f76906c.f83609c.setOnClickListener(new g(this, meshGuideTipViewModel, pAGView));
        this.f76906c.f83610d.setOnClickListener(new h(this, meshGuideTipViewModel, pAGView));
        u(meshGuideTipViewModel, pAGView);
        l(meshGuideTipViewModel, pAGView);
    }
}
