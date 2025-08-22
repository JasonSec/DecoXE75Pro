package junit.extensions;

import junit.framework.Test;
import junit.framework.g;

public class b extends c {

    /* renamed from: b  reason: collision with root package name */
    private int f92168b;

    public b(Test test, int i10) {
        super(test);
        if (i10 >= 0) {
            this.f92168b = i10;
            return;
        }
        throw new IllegalArgumentException("Repetition count must be >= 0");
    }

    public int countTestCases() {
        return super.countTestCases() * this.f92168b;
    }

    public void run(g gVar) {
        for (int i10 = 0; i10 < this.f92168b && !gVar.n(); i10++) {
            super.run(gVar);
        }
    }

    public String toString() {
        return super.toString() + "(repeated)";
    }
}
