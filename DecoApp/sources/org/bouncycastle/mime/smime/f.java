package org.bouncycastle.mime.smime;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.mime.a;
import org.bouncycastle.mime.e;
import org.bouncycastle.mime.i;
import org.bouncycastle.mime.j;
import org.bouncycastle.mime.l;
import org.bouncycastle.operator.p;

public class f implements l {

    /* renamed from: a  reason: collision with root package name */
    private final String f100503a;

    /* renamed from: b  reason: collision with root package name */
    private final p f100504b;

    public f(String str, p pVar) {
        this.f100503a = str;
        this.f100504b = pVar;
    }

    public i a(InputStream inputStream) throws IOException {
        return new a((j) new d(this.f100503a, this.f100504b), g.a(inputStream));
    }

    public i b(e eVar, InputStream inputStream) throws IOException {
        return new a(new d(this.f100503a, this.f100504b), eVar, g.a(inputStream));
    }
}
