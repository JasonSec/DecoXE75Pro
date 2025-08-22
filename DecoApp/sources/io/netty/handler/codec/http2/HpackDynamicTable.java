package io.netty.handler.codec.http2;

final class HpackDynamicTable {
    private long capacity = -1;
    int head;
    HpackHeaderField[] hpackHeaderFields;
    private long size;
    int tail;

    HpackDynamicTable(long j10) {
        setCapacity(j10);
    }

    public void add(HpackHeaderField hpackHeaderField) {
        long j10;
        long size2 = (long) hpackHeaderField.size();
        if (size2 > this.capacity) {
            clear();
            return;
        }
        while (true) {
            long j11 = this.capacity;
            j10 = this.size;
            if (j11 - j10 >= size2) {
                break;
            }
            remove();
        }
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        int i10 = this.head;
        int i11 = i10 + 1;
        this.head = i11;
        hpackHeaderFieldArr[i10] = hpackHeaderField;
        this.size = j10 + size2;
        if (i11 == hpackHeaderFieldArr.length) {
            this.head = 0;
        }
    }

    public long capacity() {
        return this.capacity;
    }

    public void clear() {
        while (true) {
            int i10 = this.tail;
            if (i10 != this.head) {
                HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
                int i11 = i10 + 1;
                this.tail = i11;
                hpackHeaderFieldArr[i10] = null;
                if (i11 == hpackHeaderFieldArr.length) {
                    this.tail = 0;
                }
            } else {
                this.head = 0;
                this.tail = 0;
                this.size = 0;
                return;
            }
        }
    }

    public HpackHeaderField getEntry(int i10) {
        if (i10 <= 0 || i10 > length()) {
            throw new IndexOutOfBoundsException("Index " + i10 + " out of bounds for length " + length());
        }
        int i11 = this.head - i10;
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        return i11 < 0 ? hpackHeaderFieldArr[i11 + hpackHeaderFieldArr.length] : hpackHeaderFieldArr[i11];
    }

    public int length() {
        int i10 = this.head;
        int i11 = this.tail;
        return i10 < i11 ? (this.hpackHeaderFields.length - i11) + i10 : i10 - i11;
    }

    public HpackHeaderField remove() {
        HpackHeaderField hpackHeaderField = this.hpackHeaderFields[this.tail];
        if (hpackHeaderField == null) {
            return null;
        }
        this.size -= (long) hpackHeaderField.size();
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        int i10 = this.tail;
        int i11 = i10 + 1;
        this.tail = i11;
        hpackHeaderFieldArr[i10] = null;
        if (i11 == hpackHeaderFieldArr.length) {
            this.tail = 0;
        }
        return hpackHeaderField;
    }

    public void setCapacity(long j10) {
        int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i10 < 0 || j10 > 4294967295L) {
            throw new IllegalArgumentException("capacity is invalid: " + j10);
        } else if (this.capacity != j10) {
            this.capacity = j10;
            if (i10 == 0) {
                clear();
            } else {
                while (this.size > j10) {
                    remove();
                }
            }
            int i11 = (int) (j10 / 32);
            if (j10 % 32 != 0) {
                i11++;
            }
            HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
            if (hpackHeaderFieldArr == null || hpackHeaderFieldArr.length != i11) {
                HpackHeaderField[] hpackHeaderFieldArr2 = new HpackHeaderField[i11];
                int length = length();
                if (this.hpackHeaderFields != null) {
                    int i12 = this.tail;
                    for (int i13 = 0; i13 < length; i13++) {
                        HpackHeaderField[] hpackHeaderFieldArr3 = this.hpackHeaderFields;
                        int i14 = i12 + 1;
                        hpackHeaderFieldArr2[i13] = hpackHeaderFieldArr3[i12];
                        i12 = i14 == hpackHeaderFieldArr3.length ? 0 : i14;
                    }
                }
                this.tail = 0;
                this.head = 0 + length;
                this.hpackHeaderFields = hpackHeaderFieldArr2;
            }
        }
    }

    public long size() {
        return this.size;
    }
}
