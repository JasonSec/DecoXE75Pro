package com.tplink.apps.feature.smart.onboarding.view.template;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.apps.design.view.flow.template.b;
import com.tplink.design.text.TPTextViewDrawable;
import y8.k1;

public class a extends b<IoTPageResetTipViewModel> {

    /* renamed from: b  reason: collision with root package name */
    private k1 f41792b;

    public a(View view) {
        super(view);
        b(view);
    }

    private void e(IoTPageResetTipViewModel ioTPageResetTipViewModel) {
        ImageView imageView;
        int i10;
        if (this.f41792b != null) {
            if (ioTPageResetTipViewModel.n() > 0) {
                this.f41792b.f53007b.setImageResource(ioTPageResetTipViewModel.n());
                imageView = this.f41792b.f53007b;
                i10 = 0;
            } else {
                imageView = this.f41792b.f53007b;
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    private void f(IoTPageResetTipViewModel ioTPageResetTipViewModel) {
        TextView textView;
        int i10;
        if (this.f41792b != null) {
            if (ioTPageResetTipViewModel.o() > 0) {
                this.f41792b.f53008c.setText(ioTPageResetTipViewModel.o());
                textView = this.f41792b.f53008c;
                i10 = 0;
            } else {
                textView = this.f41792b.f53008c;
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
    }

    private void g(IoTPageResetTipViewModel ioTPageResetTipViewModel) {
        TPTextViewDrawable tPTextViewDrawable;
        int i10;
        if (this.f41792b != null) {
            if (ioTPageResetTipViewModel.p() > 0) {
                this.f41792b.f53009d.setText(ioTPageResetTipViewModel.p());
                tPTextViewDrawable = this.f41792b.f53009d;
                i10 = 0;
            } else {
                tPTextViewDrawable = this.f41792b.f53009d;
                i10 = 8;
            }
            tPTextViewDrawable.setVisibility(i10);
        }
    }

    private void h(IoTPageResetTipViewModel ioTPageResetTipViewModel) {
        TPTextViewDrawable tPTextViewDrawable;
        int i10;
        if (this.f41792b != null) {
            if (ioTPageResetTipViewModel.s() > 0) {
                this.f41792b.f53010e.setText(ioTPageResetTipViewModel.s());
                tPTextViewDrawable = this.f41792b.f53010e;
                i10 = 0;
            } else {
                tPTextViewDrawable = this.f41792b.f53010e;
                i10 = 8;
            }
            tPTextViewDrawable.setVisibility(i10);
        }
    }

    private void i(IoTPageResetTipViewModel ioTPageResetTipViewModel) {
        TextView textView;
        int i10;
        if (this.f41792b != null) {
            if (ioTPageResetTipViewModel.u() > 0) {
                this.f41792b.f53011f.setText(ioTPageResetTipViewModel.u());
                textView = this.f41792b.f53011f;
                i10 = 0;
            } else {
                textView = this.f41792b.f53011f;
                i10 = 8;
            }
            textView.setVisibility(i10);
        }
    }

    private void j(IoTPageResetTipViewModel ioTPageResetTipViewModel) {
        TPTextViewDrawable tPTextViewDrawable;
        int i10;
        if (this.f41792b != null) {
            if (ioTPageResetTipViewModel.v() > 0) {
                this.f41792b.f53012g.setText(ioTPageResetTipViewModel.v());
                tPTextViewDrawable = this.f41792b.f53012g;
                i10 = 0;
            } else {
                tPTextViewDrawable = this.f41792b.f53012g;
                i10 = 8;
            }
            tPTextViewDrawable.setVisibility(i10);
        }
    }

    private void k(IoTPageResetTipViewModel ioTPageResetTipViewModel) {
        TPTextViewDrawable tPTextViewDrawable;
        int i10;
        if (this.f41792b != null) {
            if (ioTPageResetTipViewModel.w() > 0) {
                this.f41792b.f53013h.setText(ioTPageResetTipViewModel.w());
                tPTextViewDrawable = this.f41792b.f53013h;
                i10 = 0;
            } else {
                tPTextViewDrawable = this.f41792b.f53013h;
                i10 = 8;
            }
            tPTextViewDrawable.setVisibility(i10);
        }
    }

    public void b(View view) {
        this.f41792b = k1.a(view);
    }

    /* renamed from: d */
    public void c(@NonNull IoTPageResetTipViewModel ioTPageResetTipViewModel) {
        e(ioTPageResetTipViewModel);
        f(ioTPageResetTipViewModel);
        g(ioTPageResetTipViewModel);
        j(ioTPageResetTipViewModel);
        k(ioTPageResetTipViewModel);
        h(ioTPageResetTipViewModel);
        i(ioTPageResetTipViewModel);
    }
}
