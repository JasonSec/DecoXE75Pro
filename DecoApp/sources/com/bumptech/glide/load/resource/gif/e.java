package com.bumptech.glide.load.resource.gif;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.o;
import com.bumptech.glide.load.resource.drawable.h;

public class e extends h<c> implements o {
    public e(c cVar) {
        super(cVar);
    }

    public int a() {
        return ((c) this.f19439a).m();
    }

    public void b() {
        ((c) this.f19439a).h().prepareToDraw();
    }

    public void c() {
        ((c) this.f19439a).stop();
        ((c) this.f19439a).p();
    }

    @NonNull
    public Class<c> d() {
        return c.class;
    }
}
