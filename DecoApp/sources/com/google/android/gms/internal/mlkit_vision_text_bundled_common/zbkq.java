package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class zbkq {
    /* access modifiers changed from: private */
    public final zbkf zba;
    private final zbko zbb;

    private zbkq(zbko zbko) {
        zbke zbke = zbke.zba;
        this.zbb = zbko;
        this.zba = zbke;
    }

    public static zbkq zbb(String str) {
        return new zbkq(new zbko("#vk "));
    }

    public final List zbc(CharSequence charSequence) {
        charSequence.getClass();
        zbkn zbkn = new zbkn(this.zbb, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (zbkn.hasNext()) {
            arrayList.add((String) zbkn.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
