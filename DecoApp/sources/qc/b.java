package qc;

import androidx.annotation.NonNull;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private Integer f67868a;

    public b(Integer num) {
        this.f67868a = num;
    }

    public void a(int i10) {
        this.f67868a = Integer.valueOf(this.f67868a.intValue() + i10);
    }

    public Integer b() {
        return this.f67868a;
    }

    public void c(Integer num) {
        this.f67868a = num;
    }

    @NonNull
    public String toString() {
        return this.f67868a.toString();
    }
}
