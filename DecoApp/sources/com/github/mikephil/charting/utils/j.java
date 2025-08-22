package com.github.mikephil.charting.utils;

public class j extends i {
    public j(l lVar) {
        super(lVar);
    }

    public void p(boolean z10) {
        this.f20859b.reset();
        if (!z10) {
            this.f20859b.postTranslate(this.f20860c.P(), this.f20860c.n() - this.f20860c.O());
            return;
        }
        this.f20859b.setTranslate(-(this.f20860c.o() - this.f20860c.Q()), this.f20860c.n() - this.f20860c.O());
        this.f20859b.postScale(-1.0f, 1.0f);
    }
}
