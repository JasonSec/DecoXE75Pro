package org.bouncycastle.tsp.ers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class q {

    /* renamed from: b  reason: collision with root package name */
    private static final Comparator<byte[]> f102330b = new b();

    /* renamed from: a  reason: collision with root package name */
    private final LinkedList<byte[]> f102331a = new LinkedList<>();

    public void a(byte[] bArr) {
        if (this.f102331a.size() != 0 && f102330b.compare(bArr, this.f102331a.get(0)) >= 0) {
            int i10 = 1;
            while (i10 < this.f102331a.size() && f102330b.compare(this.f102331a.get(i10), bArr) <= 0) {
                i10++;
            }
            if (i10 == this.f102331a.size()) {
                this.f102331a.add(bArr);
            } else {
                this.f102331a.add(i10, bArr);
            }
        } else {
            this.f102331a.addFirst(bArr);
        }
    }

    public List<byte[]> b() {
        return new ArrayList(this.f102331a);
    }
}
