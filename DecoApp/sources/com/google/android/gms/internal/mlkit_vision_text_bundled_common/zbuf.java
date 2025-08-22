package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public class zbuf extends zbue implements zbvy {
    protected zbuf(zbug zbug) {
        super(zbug);
    }

    /* renamed from: zbc */
    public final zbug zbl() {
        zbuk zbj;
        if (!((zbug) this.zba).zbG()) {
            zbj = this.zba;
        } else {
            ((zbug) this.zba).zbb.zbh();
            zbj = super.zbl();
        }
        return (zbug) zbj;
    }

    /* access modifiers changed from: protected */
    public final void zbo() {
        super.zbo();
        if (((zbug) this.zba).zbb != zbtz.zbe()) {
            zbug zbug = (zbug) this.zba;
            zbug.zbb = zbug.zbb.clone();
        }
    }
}
