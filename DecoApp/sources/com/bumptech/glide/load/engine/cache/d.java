package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.engine.cache.a;
import java.io.File;

public class d implements a.C0210a {

    /* renamed from: c  reason: collision with root package name */
    private final long f18837c;

    /* renamed from: d  reason: collision with root package name */
    private final c f18838d;

    class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f18839a;

        a(String str) {
            this.f18839a = str;
        }

        public File a() {
            return new File(this.f18839a);
        }
    }

    class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f18840a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f18841b;

        b(String str, String str2) {
            this.f18840a = str;
            this.f18841b = str2;
        }

        public File a() {
            return new File(this.f18840a, this.f18841b);
        }
    }

    public interface c {
        File a();
    }

    public d(c cVar, long j10) {
        this.f18837c = j10;
        this.f18838d = cVar;
    }

    public d(String str, long j10) {
        this((c) new a(str), j10);
    }

    public d(String str, String str2, long j10) {
        this((c) new b(str, str2), j10);
    }

    public a c() {
        File a10 = this.f18838d.a();
        if (a10 == null) {
            return null;
        }
        if (a10.isDirectory() || a10.mkdirs()) {
            return e.d(a10, this.f18837c);
        }
        return null;
    }
}
