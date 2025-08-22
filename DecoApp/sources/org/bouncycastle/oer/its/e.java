package org.bouncycastle.oer.its;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final f f100643a;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private f f100644a;

        public e a() {
            return new e(this.f100644a);
        }

        public a b(f fVar) {
            this.f100644a = fVar;
            return this;
        }
    }

    public e(f fVar) {
        this.f100643a = fVar;
    }

    public static a a() {
        return new a();
    }

    public static e c(Object obj) {
        return obj instanceof e ? (e) obj : new a().b(f.K(obj)).a();
    }

    public f b() {
        return this.f100643a;
    }
}
