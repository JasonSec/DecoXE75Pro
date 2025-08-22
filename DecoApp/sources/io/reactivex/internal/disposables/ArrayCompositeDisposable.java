package io.reactivex.internal.disposables;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ArrayCompositeDisposable extends AtomicReferenceArray<b> implements b {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeDisposable(int i10) {
        super(i10);
    }

    public void dispose() {
        b bVar;
        if (get(0) != DisposableHelper.DISPOSED) {
            int length = length();
            for (int i10 = 0; i10 < length; i10++) {
                b bVar2 = (b) get(i10);
                DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                if (!(bVar2 == disposableHelper || (bVar = (b) getAndSet(i10, disposableHelper)) == disposableHelper || bVar == null)) {
                    bVar.dispose();
                }
            }
        }
    }

    public boolean isDisposed() {
        return get(0) == DisposableHelper.DISPOSED;
    }

    public b replaceResource(int i10, b bVar) {
        b bVar2;
        do {
            bVar2 = (b) get(i10);
            if (bVar2 == DisposableHelper.DISPOSED) {
                bVar.dispose();
                return null;
            }
        } while (!compareAndSet(i10, bVar2, bVar));
        return bVar2;
    }

    public boolean setResource(int i10, b bVar) {
        b bVar2;
        do {
            bVar2 = (b) get(i10);
            if (bVar2 == DisposableHelper.DISPOSED) {
                bVar.dispose();
                return false;
            }
        } while (!compareAndSet(i10, bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.dispose();
        return true;
    }
}
