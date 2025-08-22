package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbue;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuk;

public class zbue<MessageType extends zbuk<MessageType, BuilderType>, BuilderType extends zbue<MessageType, BuilderType>> extends zbsl<MessageType, BuilderType> {
    protected zbuk zba;
    private final zbuk zbb;

    protected zbue(MessageType messagetype) {
        this.zbb = messagetype;
        if (!messagetype.zbG()) {
            this.zba = messagetype.zbt();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static void zba(Object obj, Object obj2) {
        zbwg.zba().zbb(obj.getClass()).zbg(obj, obj2);
    }

    /* renamed from: zbg */
    public final zbue zbf() {
        zbue zbue = (zbue) this.zbb.zbb(5, (Object) null, (Object) null);
        zbue.zba = zbl();
        return zbue;
    }

    public final zbue zbh(zbuk zbuk) {
        if (!this.zbb.equals(zbuk)) {
            if (!this.zba.zbG()) {
                zbo();
            }
            zba(this.zba, zbuk);
        }
        return this;
    }

    /* renamed from: zbi */
    public final MessageType zbk() {
        MessageType zbj = zbl();
        if (zbj.zbp()) {
            return zbj;
        }
        throw new zbwz(zbj);
    }

    /* renamed from: zbj */
    public MessageType zbl() {
        if (!this.zba.zbG()) {
            return this.zba;
        }
        this.zba.zbB();
        return this.zba;
    }

    public final /* bridge */ /* synthetic */ zbvx zbm() {
        throw null;
    }

    /* access modifiers changed from: protected */
    public final void zbn() {
        if (!this.zba.zbG()) {
            zbo();
        }
    }

    /* access modifiers changed from: protected */
    public void zbo() {
        zbuk zbt = this.zbb.zbt();
        zba(zbt, this.zba);
        this.zba = zbt;
    }

    public final boolean zbp() {
        return zbuk.zbF(this.zba, false);
    }
}
