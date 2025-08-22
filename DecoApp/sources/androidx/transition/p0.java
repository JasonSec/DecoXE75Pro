package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kl.a;

public class p0 {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f14718a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public View f14719b;

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<Transition> f14720c = new ArrayList<>();

    @Deprecated
    public p0() {
    }

    public p0(@NonNull View view) {
        this.f14719b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.f14719b == p0Var.f14719b && this.f14718a.equals(p0Var.f14718a);
    }

    public int hashCode() {
        return (this.f14719b.hashCode() * 31) + this.f14718a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f14719b + "\n") + "    values:";
        for (String next : this.f14718a.keySet()) {
            str = str + "    " + next + a.f87086c + this.f14718a.get(next) + "\n";
        }
        return str;
    }
}
