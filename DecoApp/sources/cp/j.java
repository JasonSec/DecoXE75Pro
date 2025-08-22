package cp;

import java.security.spec.KeySpec;

public class j implements KeySpec {

    /* renamed from: a  reason: collision with root package name */
    private short[][] f98675a;

    /* renamed from: b  reason: collision with root package name */
    private short[][] f98676b;

    /* renamed from: c  reason: collision with root package name */
    private short[] f98677c;

    /* renamed from: d  reason: collision with root package name */
    private int f98678d;

    public j(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f98678d = i10;
        this.f98675a = sArr;
        this.f98676b = sArr2;
        this.f98677c = sArr3;
    }

    public short[][] a() {
        return this.f98675a;
    }

    public short[] b() {
        return this.f98677c;
    }

    public short[][] c() {
        return this.f98676b;
    }

    public int d() {
        return this.f98678d;
    }
}
