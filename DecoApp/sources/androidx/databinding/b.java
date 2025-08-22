package androidx.databinding;

import androidx.databinding.k;

abstract class b extends a {

    class a extends k.a {
        a() {
        }

        public void f(k kVar, int i10) {
            b.this.notifyChange();
        }
    }

    public b() {
    }

    public b(k... kVarArr) {
        if (kVarArr != null && kVarArr.length != 0) {
            a aVar = new a();
            for (k addOnPropertyChangedCallback : kVarArr) {
                addOnPropertyChangedCallback.addOnPropertyChangedCallback(aVar);
            }
        }
    }
}
