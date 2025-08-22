package io.netty.channel.nio;

import java.nio.channels.SelectionKey;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

final class SelectedSelectionKeySet extends AbstractSet<SelectionKey> {
    SelectionKey[] keys = new SelectionKey[1024];
    int size;

    SelectedSelectionKeySet() {
    }

    private void increaseCapacity() {
        SelectionKey[] selectionKeyArr = this.keys;
        SelectionKey[] selectionKeyArr2 = new SelectionKey[(selectionKeyArr.length << 1)];
        System.arraycopy(selectionKeyArr, 0, selectionKeyArr2, 0, this.size);
        this.keys = selectionKeyArr2;
    }

    public boolean add(SelectionKey selectionKey) {
        if (selectionKey == null) {
            return false;
        }
        if (this.size == this.keys.length) {
            increaseCapacity();
        }
        SelectionKey[] selectionKeyArr = this.keys;
        int i10 = this.size;
        this.size = i10 + 1;
        selectionKeyArr[i10] = selectionKey;
        return true;
    }

    public boolean contains(Object obj) {
        SelectionKey[] selectionKeyArr = this.keys;
        int i10 = this.size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (selectionKeyArr[i11].equals(obj)) {
                return true;
            }
        }
        return false;
    }

    public Iterator<SelectionKey> iterator() {
        return new Iterator<SelectionKey>() {
            private int idx;

            public boolean hasNext() {
                return this.idx < SelectedSelectionKeySet.this.size;
            }

            public SelectionKey next() {
                if (hasNext()) {
                    SelectionKey[] selectionKeyArr = SelectedSelectionKeySet.this.keys;
                    int i10 = this.idx;
                    this.idx = i10 + 1;
                    return selectionKeyArr[i10];
                }
                throw new NoSuchElementException();
            }

            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    public boolean remove(Object obj) {
        return false;
    }

    /* access modifiers changed from: package-private */
    public void reset() {
        reset(0);
    }

    /* access modifiers changed from: package-private */
    public void reset(int i10) {
        Arrays.fill(this.keys, i10, this.size, (Object) null);
        this.size = 0;
    }

    public int size() {
        return this.size;
    }
}
