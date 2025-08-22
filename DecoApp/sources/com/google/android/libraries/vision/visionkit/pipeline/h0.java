package com.google.android.libraries.vision.visionkit.pipeline;

import android.annotation.SuppressLint;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbcq;
import java.util.HashMap;
import java.util.Map;

public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f16131a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f16132b = new HashMap();

    @SuppressLint({"UseSparseArrays"})
    public h0(int i10) {
        this.f16131a = i10;
    }

    public final synchronized void a(long j10) {
        this.f16132b.remove(Long.valueOf(j10));
    }

    public final synchronized boolean b(Object obj, long j10) {
        if (this.f16132b.size() == this.f16131a) {
            zbcq zbcq = zbcq.zba;
            zbcq.zbc(this, "Buffer is full. Drop frame " + j10, new Object[0]);
            return false;
        }
        this.f16132b.put(Long.valueOf(j10), obj);
        return true;
    }
}
