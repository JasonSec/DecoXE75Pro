package com.bumptech.glide.signature;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.n;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public final class a implements c {

    /* renamed from: c  reason: collision with root package name */
    private final int f19801c;

    /* renamed from: d  reason: collision with root package name */
    private final c f19802d;

    private a(int i10, c cVar) {
        this.f19801c = i10;
        this.f19802d = cVar;
    }

    @NonNull
    public static c c(@NonNull Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    public void b(@NonNull MessageDigest messageDigest) {
        this.f19802d.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f19801c).array());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f19801c == aVar.f19801c && this.f19802d.equals(aVar.f19802d);
    }

    public int hashCode() {
        return n.q(this.f19802d, this.f19801c);
    }
}
