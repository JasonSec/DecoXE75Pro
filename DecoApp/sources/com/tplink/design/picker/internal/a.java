package com.tplink.design.picker.internal;

import android.os.Handler;

final class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    float f46573a = 2.14748365E9f;

    /* renamed from: b  reason: collision with root package name */
    final float f46574b;

    /* renamed from: c  reason: collision with root package name */
    final TPLoopView f46575c;

    a(TPLoopView tPLoopView, float f10) {
        this.f46575c = tPLoopView;
        this.f46574b = f10;
    }

    public final void run() {
        Handler handler;
        int i10;
        float f10;
        if (this.f46573a == 2.14748365E9f) {
            if (Math.abs(this.f46574b) <= 2000.0f) {
                f10 = this.f46574b;
            } else if (this.f46574b > 0.0f) {
                this.f46573a = 2000.0f;
            } else {
                f10 = -2000.0f;
            }
            this.f46573a = f10;
        }
        if (Math.abs(this.f46573a) < 0.0f || Math.abs(this.f46573a) > 20.0f) {
            TPLoopView tPLoopView = this.f46575c;
            int i11 = tPLoopView.f46565u - ((int) ((this.f46573a * 10.0f) / 1000.0f));
            tPLoopView.f46565u = i11;
            if (!tPLoopView.f46562r) {
                float f11 = tPLoopView.f46561q * ((float) tPLoopView.f46557m);
                int i12 = tPLoopView.f46566v;
                if (i11 <= ((int) (((float) (-i12)) * f11))) {
                    this.f46573a = 40.0f;
                    tPLoopView.f46565u = (int) (((float) (-i12)) * f11);
                } else {
                    TPLoopView tPLoopView2 = this.f46575c;
                    if (i11 >= ((int) (((float) ((tPLoopView.f46555k.size() - 1) - tPLoopView2.f46566v)) * f11))) {
                        tPLoopView2.f46565u = (int) (((float) ((tPLoopView2.f46555k.size() - 1) - this.f46575c.f46566v)) * f11);
                        this.f46573a = -40.0f;
                    }
                }
            }
            float f12 = this.f46573a;
            this.f46573a = f12 < 0.0f ? f12 + 20.0f : f12 - 20.0f;
            handler = this.f46575c.f46547c;
            i10 = 1000;
        } else {
            this.f46575c.a();
            handler = this.f46575c.f46547c;
            i10 = 2000;
        }
        handler.sendEmptyMessage(i10);
    }
}
