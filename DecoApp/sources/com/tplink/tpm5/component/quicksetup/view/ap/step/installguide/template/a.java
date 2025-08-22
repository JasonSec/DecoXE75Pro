package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template;

import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.quicksetup.adapter.w;
import gk.ku;

public class a extends com.tplink.tpm5.component.onboarding.template.a<MeshGuideContentViewModel> {

    /* renamed from: b  reason: collision with root package name */
    private final ku f76888b;

    public a(View view) {
        super(view);
        this.f76888b = ku.a(view);
    }

    private void e(@NonNull MeshGuideContentViewModel meshGuideContentViewModel) {
        if (meshGuideContentViewModel.c() > 0) {
            this.f76888b.f83305b.setVisibility(0);
            this.f76888b.f83305b.setImageResource(meshGuideContentViewModel.c());
            return;
        }
        this.f76888b.f83305b.setVisibility(8);
    }

    private void f(@NonNull MeshGuideContentViewModel meshGuideContentViewModel) {
        if (meshGuideContentViewModel.f() > 0) {
            this.f76888b.f83306c.setVisibility(0);
            this.f76888b.f83306c.setImageResource(meshGuideContentViewModel.f());
            if (meshGuideContentViewModel.d() > 0) {
                this.f76888b.f83306c.setAnimation(AnimationUtils.loadAnimation(this.f76888b.f83306c.getContext(), meshGuideContentViewModel.d()));
                return;
            }
            return;
        }
        this.f76888b.f83306c.setVisibility(8);
    }

    private void g(@NonNull MeshGuideContentViewModel meshGuideContentViewModel) {
        if (meshGuideContentViewModel.i() > 0) {
            this.f76888b.f83308e.setVisibility(0);
            this.f76888b.f83308e.setAdapter(new w(meshGuideContentViewModel.k(), meshGuideContentViewModel.i(), this.f75307a.getContext()));
            this.f76888b.f83307d.setVisibility(0);
            ku kuVar = this.f76888b;
            kuVar.f83307d.setViewPager(kuVar.f83308e);
            return;
        }
        this.f76888b.f83308e.setVisibility(8);
        this.f76888b.f83307d.setVisibility(8);
    }

    /* renamed from: d */
    public void b(@NonNull MeshGuideContentViewModel meshGuideContentViewModel) {
        e(meshGuideContentViewModel);
        f(meshGuideContentViewModel);
        g(meshGuideContentViewModel);
    }
}
