package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template;

import android.graphics.BitmapFactory;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public class c extends com.tplink.tpm5.component.onboarding.template.a<MeshGuidePageViewModel> {

    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f76890a;

        a(TextView textView) {
            this.f76890a = textView;
        }

        public void onGlobalLayout() {
            this.f76890a.requestFocus();
            this.f76890a.sendAccessibilityEvent(8);
            this.f76890a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    public c(View view) {
        super(view);
    }

    private void A(MeshGuidePageViewModel meshGuidePageViewModel) {
        ImageView imageView = (ImageView) this.f75307a.findViewById(R.id.navigate_end_image_view);
        if (imageView != null) {
            imageView.setVisibility(meshGuidePageViewModel.T() == 0 ? 0 : 8);
        }
    }

    private void B(MeshGuidePageViewModel meshGuidePageViewModel) {
        ImageView imageView = (ImageView) this.f75307a.findViewById(R.id.navigate_back_image_view);
        if (imageView != null) {
            imageView.setVisibility(meshGuidePageViewModel.V() == 0 ? 0 : 8);
        }
    }

    private void g(MeshGuidePageViewModel meshGuidePageViewModel) {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.bottom_link_text);
        if (textView != null) {
            if (meshGuidePageViewModel.b() > 0) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.b());
                return;
            }
            textView.setVisibility(8);
        }
    }

    private void h(@NonNull MeshGuidePageViewModel meshGuidePageViewModel) {
        View view;
        if (meshGuidePageViewModel.f() > 0) {
            ViewStub viewStub = (ViewStub) this.f75307a.findViewById(R.id.content_view_stub);
            if (viewStub != null) {
                viewStub.setLayoutResource(meshGuidePageViewModel.f());
                view = viewStub.inflate();
            } else {
                view = null;
            }
            if (view != null) {
                view.setVisibility(0);
                if (meshGuidePageViewModel.d() != null) {
                    new a(view).b(meshGuidePageViewModel.d());
                }
            }
        }
    }

    private void i(MeshGuidePageViewModel meshGuidePageViewModel) {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.tv_guide_sub_content);
        if (textView != null) {
            if (meshGuidePageViewModel.c() > 0) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.c());
                return;
            }
            textView.setVisibility(8);
        }
    }

    private void j(MeshGuidePageViewModel meshGuidePageViewModel) {
        View view;
        ViewStub viewStub = (ViewStub) this.f75307a.findViewById(R.id.floor_tip_view_stub);
        if (viewStub == null || meshGuidePageViewModel.i() <= 0) {
            view = null;
        } else {
            viewStub.setLayoutResource(R.layout.view_stub_onboarding_guide_floor);
            view = viewStub.inflate();
        }
        if (view != null) {
            view.setVisibility(0);
            if (meshGuidePageViewModel.w() != null) {
                new i(view).b(meshGuidePageViewModel.w());
            }
        }
    }

    private void k(MeshGuidePageViewModel meshGuidePageViewModel) {
        ViewStub viewStub = (ViewStub) this.f75307a.findViewById(R.id.led_guide_view_stub);
        if (viewStub != null && meshGuidePageViewModel.k() > 0) {
            viewStub.setLayoutResource(meshGuidePageViewModel.k());
            viewStub.inflate();
        }
    }

    private void l(MeshGuidePageViewModel meshGuidePageViewModel) {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.link_text_button);
        if (textView != null) {
            if (meshGuidePageViewModel.m() > 0) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.m());
                return;
            }
            textView.setVisibility(8);
        }
    }

    private void m(@NonNull MeshGuidePageViewModel meshGuidePageViewModel) {
        PAGView pAGView = (PAGView) this.f75307a.findViewById(R.id.pag_view);
        MeshGuidePagViewModel n10 = meshGuidePageViewModel.n();
        if (pAGView != null && n10 != null && this.f75307a.getResources() != null) {
            PAGFile Load = PAGFile.Load(this.f75307a.getResources().getAssets(), n10.f());
            if (n10.d() > 0) {
                Load.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(this.f75307a.getResources(), n10.d())));
            }
            pAGView.setComposition(Load);
            pAGView.setRepeatCount(0);
            pAGView.play();
            pAGView.setVisibility(0);
        }
    }

    private void n(MeshGuidePageViewModel meshGuidePageViewModel) {
        ImageButton imageButton = (ImageButton) this.f75307a.findViewById(R.id.primary_button);
        Button button = (Button) this.f75307a.findViewById(R.id.next_button);
        if (imageButton != null && button != null) {
            int i10 = 0;
            if (meshGuidePageViewModel.o() > 0) {
                button.setText(meshGuidePageViewModel.o());
                button.setVisibility(0);
                imageButton.setVisibility(8);
                return;
            }
            button.setVisibility(8);
            if (meshGuidePageViewModel.o() < 0) {
                i10 = 8;
            }
            imageButton.setVisibility(i10);
        }
    }

    private void o() {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.link_text_button);
        if (textView != null) {
            g.g(textView).g();
        }
        TextView textView2 = (TextView) this.f75307a.findViewById(R.id.single_line_text);
        if (textView2 != null) {
            g.g(textView2).g();
        }
        TextView textView3 = (TextView) this.f75307a.findViewById(R.id.bottom_link_text);
        if (textView3 != null) {
            g.g(textView3).g();
        }
        TextView textView4 = (TextView) this.f75307a.findViewById(R.id.tv_guide_title);
        if (textView4 != null && g.q(this.f75307a.getContext())) {
            textView4.getViewTreeObserver().addOnGlobalLayoutListener(new a(textView4));
        }
    }

    private void p(MeshGuidePageViewModel meshGuidePageViewModel) {
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) this.f75307a.findViewById(R.id.single_line_view);
        TextView textView = (TextView) this.f75307a.findViewById(R.id.single_line_text);
        if (tPConstraintCardView != null && textView != null) {
            if (meshGuidePageViewModel.s() > 0) {
                tPConstraintCardView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.s());
                return;
            }
            tPConstraintCardView.setVisibility(8);
        }
    }

    private void q(MeshGuidePageViewModel meshGuidePageViewModel) {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.help_tips_first);
        if (textView != null) {
            if (meshGuidePageViewModel.t() > 0) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.t());
                return;
            }
            textView.setVisibility(8);
        }
    }

    private void r(MeshGuidePageViewModel meshGuidePageViewModel) {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.help_tips_third);
        if (textView != null) {
            if (meshGuidePageViewModel.u() > 0) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.u());
                return;
            }
            textView.setVisibility(8);
        }
    }

    private void s(MeshGuidePageViewModel meshGuidePageViewModel) {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.help_tips_second);
        if (textView != null) {
            if (meshGuidePageViewModel.v() > 0) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.v());
                return;
            }
            textView.setVisibility(8);
        }
    }

    private void t(MeshGuidePageViewModel meshGuidePageViewModel) {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.tv_guide_tip);
        if (textView != null) {
            if (meshGuidePageViewModel.G() > 0) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.G());
            }
            if (meshGuidePageViewModel.E() != null) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.E());
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                g.g(textView).g().r(new b(textView));
            }
            if (meshGuidePageViewModel.G() <= 0 && meshGuidePageViewModel.E() == null) {
                textView.setVisibility(8);
            }
        }
    }

    private void u(MeshGuidePageViewModel meshGuidePageViewModel) {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.tv_guide_tip_2);
        if (textView != null) {
            if (meshGuidePageViewModel.H() > 0) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.H());
                return;
            }
            textView.setVisibility(8);
        }
    }

    private void v(MeshGuidePageViewModel meshGuidePageViewModel) {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.tv_guide_title);
        if (textView != null) {
            if (meshGuidePageViewModel.J() > 0) {
                textView.setVisibility(0);
                textView.setText(meshGuidePageViewModel.J());
                return;
            }
            textView.setVisibility(4);
        }
    }

    private void w(MeshGuidePageViewModel meshGuidePageViewModel) {
        ImageView imageView = (ImageView) this.f75307a.findViewById(R.id.navigate_back_image_view);
        if (imageView != null && meshGuidePageViewModel.K() > 0) {
            imageView.setContentDescription(imageView.getContext().getString(meshGuidePageViewModel.K()));
        }
    }

    private void x(MeshGuidePageViewModel meshGuidePageViewModel) {
        ImageView imageView = (ImageView) this.f75307a.findViewById(R.id.navigate_back_image_view);
        if (imageView != null && meshGuidePageViewModel.L() > 0) {
            imageView.setImageResource(meshGuidePageViewModel.L());
        }
    }

    private void y(MeshGuidePageViewModel meshGuidePageViewModel) {
        ImageView imageView = (ImageView) this.f75307a.findViewById(R.id.navigate_end_image_view);
        if (imageView != null && meshGuidePageViewModel.Q() > 0) {
            imageView.setContentDescription(imageView.getContext().getString(meshGuidePageViewModel.Q()));
        }
    }

    private void z(MeshGuidePageViewModel meshGuidePageViewModel) {
        ImageView imageView = (ImageView) this.f75307a.findViewById(R.id.navigate_end_image_view);
        if (imageView != null && meshGuidePageViewModel.S() > 0) {
            imageView.setImageResource(meshGuidePageViewModel.S());
        }
    }

    public void c() {
        TextView textView = (TextView) this.f75307a.findViewById(R.id.tv_guide_title);
        if (textView != null) {
            g.b(textView);
        }
    }

    /* renamed from: e */
    public void b(@NonNull MeshGuidePageViewModel meshGuidePageViewModel) {
        B(meshGuidePageViewModel);
        x(meshGuidePageViewModel);
        w(meshGuidePageViewModel);
        A(meshGuidePageViewModel);
        z(meshGuidePageViewModel);
        y(meshGuidePageViewModel);
        v(meshGuidePageViewModel);
        i(meshGuidePageViewModel);
        t(meshGuidePageViewModel);
        u(meshGuidePageViewModel);
        q(meshGuidePageViewModel);
        s(meshGuidePageViewModel);
        r(meshGuidePageViewModel);
        k(meshGuidePageViewModel);
        l(meshGuidePageViewModel);
        p(meshGuidePageViewModel);
        h(meshGuidePageViewModel);
        m(meshGuidePageViewModel);
        j(meshGuidePageViewModel);
        g(meshGuidePageViewModel);
        n(meshGuidePageViewModel);
        o();
        c();
    }
}
