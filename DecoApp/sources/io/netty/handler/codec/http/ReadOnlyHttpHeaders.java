package io.netty.handler.codec.http;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.util.AsciiString;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class ReadOnlyHttpHeaders extends HttpHeaders {
    /* access modifiers changed from: private */
    public final CharSequence[] nameValuePairs;

    private final class ReadOnlyIterator implements Map.Entry<CharSequence, CharSequence>, Iterator<Map.Entry<CharSequence, CharSequence>> {
        private CharSequence key;
        private int nextNameIndex;
        private CharSequence value;

        private ReadOnlyIterator() {
        }

        public CharSequence getKey() {
            return this.key;
        }

        public CharSequence getValue() {
            return this.value;
        }

        public boolean hasNext() {
            return this.nextNameIndex != ReadOnlyHttpHeaders.this.nameValuePairs.length;
        }

        public Map.Entry<CharSequence, CharSequence> next() {
            if (hasNext()) {
                this.key = ReadOnlyHttpHeaders.this.nameValuePairs[this.nextNameIndex];
                CharSequence[] access$200 = ReadOnlyHttpHeaders.this.nameValuePairs;
                int i10 = this.nextNameIndex;
                this.value = access$200[i10 + 1];
                this.nextNameIndex = i10 + 2;
                return this;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("read only");
        }

        public CharSequence setValue(CharSequence charSequence) {
            throw new UnsupportedOperationException("read only");
        }

        public String toString() {
            return this.key.toString() + '=' + this.value.toString();
        }
    }

    private final class ReadOnlyStringIterator implements Map.Entry<String, String>, Iterator<Map.Entry<String, String>> {
        private String key;
        private int nextNameIndex;
        private String value;

        private ReadOnlyStringIterator() {
        }

        public String getKey() {
            return this.key;
        }

        public String getValue() {
            return this.value;
        }

        public boolean hasNext() {
            return this.nextNameIndex != ReadOnlyHttpHeaders.this.nameValuePairs.length;
        }

        public Map.Entry<String, String> next() {
            if (hasNext()) {
                this.key = ReadOnlyHttpHeaders.this.nameValuePairs[this.nextNameIndex].toString();
                this.value = ReadOnlyHttpHeaders.this.nameValuePairs[this.nextNameIndex + 1].toString();
                this.nextNameIndex += 2;
                return this;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("read only");
        }

        public String setValue(String str) {
            throw new UnsupportedOperationException("read only");
        }

        public String toString() {
            return this.key + '=' + this.value;
        }
    }

    private final class ReadOnlyStringValueIterator implements Iterator<String> {
        private final CharSequence name;
        private final int nameHash;
        private int nextNameIndex = findNextValue();

        ReadOnlyStringValueIterator(CharSequence charSequence) {
            this.name = charSequence;
            this.nameHash = AsciiString.hashCode(charSequence);
        }

        private int findNextValue() {
            for (int i10 = this.nextNameIndex; i10 < ReadOnlyHttpHeaders.this.nameValuePairs.length; i10 += 2) {
                CharSequence charSequence = ReadOnlyHttpHeaders.this.nameValuePairs[i10];
                if (this.nameHash == AsciiString.hashCode(charSequence) && AsciiString.contentEqualsIgnoreCase(this.name, charSequence)) {
                    return i10;
                }
            }
            return -1;
        }

        public boolean hasNext() {
            return this.nextNameIndex != -1;
        }

        public String next() {
            if (hasNext()) {
                String charSequence = ReadOnlyHttpHeaders.this.nameValuePairs[this.nextNameIndex + 1].toString();
                this.nextNameIndex = findNextValue();
                return charSequence;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("read only");
        }
    }

    private final class ReadOnlyValueIterator implements Iterator<CharSequence> {
        private final CharSequence name;
        private final int nameHash;
        private int nextNameIndex = findNextValue();

        ReadOnlyValueIterator(CharSequence charSequence) {
            this.name = charSequence;
            this.nameHash = AsciiString.hashCode(charSequence);
        }

        private int findNextValue() {
            for (int i10 = this.nextNameIndex; i10 < ReadOnlyHttpHeaders.this.nameValuePairs.length; i10 += 2) {
                CharSequence charSequence = ReadOnlyHttpHeaders.this.nameValuePairs[i10];
                if (this.nameHash == AsciiString.hashCode(charSequence) && AsciiString.contentEqualsIgnoreCase(this.name, charSequence)) {
                    return i10;
                }
            }
            return -1;
        }

        public boolean hasNext() {
            return this.nextNameIndex != -1;
        }

        public CharSequence next() {
            if (hasNext()) {
                CharSequence charSequence = ReadOnlyHttpHeaders.this.nameValuePairs[this.nextNameIndex + 1];
                this.nextNameIndex = findNextValue();
                return charSequence;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("read only");
        }
    }

    public ReadOnlyHttpHeaders(boolean z10, CharSequence... charSequenceArr) {
        if ((charSequenceArr.length & 1) == 0) {
            if (z10) {
                validateHeaders(charSequenceArr);
            }
            this.nameValuePairs = charSequenceArr;
            return;
        }
        throw newInvalidArraySizeException();
    }

    private CharSequence get0(CharSequence charSequence) {
        int hashCode = AsciiString.hashCode(charSequence);
        int i10 = 0;
        while (true) {
            CharSequence[] charSequenceArr = this.nameValuePairs;
            if (i10 >= charSequenceArr.length) {
                return null;
            }
            CharSequence charSequence2 = charSequenceArr[i10];
            if (AsciiString.hashCode(charSequence2) == hashCode && AsciiString.contentEqualsIgnoreCase(charSequence2, charSequence)) {
                return this.nameValuePairs[i10 + 1];
            }
            i10 += 2;
        }
    }

    private static IllegalArgumentException newInvalidArraySizeException() {
        return new IllegalArgumentException("nameValuePairs must be arrays of [name, value] pairs");
    }

    private static void validateHeaders(CharSequence... charSequenceArr) {
        for (int i10 = 0; i10 < charSequenceArr.length; i10 += 2) {
            DefaultHttpHeadersFactory.headersFactory().getNameValidator().validateName(charSequenceArr[i10]);
        }
    }

    public HttpHeaders add(String str, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public HttpHeaders add(String str, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    public HttpHeaders addInt(CharSequence charSequence, int i10) {
        throw new UnsupportedOperationException("read only");
    }

    public HttpHeaders addShort(CharSequence charSequence, short s10) {
        throw new UnsupportedOperationException("read only");
    }

    public HttpHeaders clear() {
        throw new UnsupportedOperationException("read only");
    }

    public boolean contains(String str) {
        return get0(str) != null;
    }

    public boolean contains(String str, String str2, boolean z10) {
        return containsValue(str, str2, z10);
    }

    public boolean containsValue(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        if (!z10) {
            int i10 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.nameValuePairs;
                if (i10 >= charSequenceArr.length) {
                    break;
                } else if (AsciiString.contentEqualsIgnoreCase(charSequenceArr[i10], charSequence) && AsciiString.contentEquals(this.nameValuePairs[i10 + 1], charSequence2)) {
                    return true;
                } else {
                    i10 += 2;
                }
            }
        } else {
            int i11 = 0;
            while (true) {
                CharSequence[] charSequenceArr2 = this.nameValuePairs;
                if (i11 >= charSequenceArr2.length) {
                    break;
                } else if (AsciiString.contentEqualsIgnoreCase(charSequenceArr2[i11], charSequence) && AsciiString.contentEqualsIgnoreCase(this.nameValuePairs[i11 + 1], charSequence2)) {
                    return true;
                } else {
                    i11 += 2;
                }
            }
        }
        return false;
    }

    public List<Map.Entry<String, String>> entries() {
        if (isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(size());
        for (int i10 = 0; i10 < this.nameValuePairs.length; i10 += 2) {
            arrayList.add(new AbstractMap.SimpleImmutableEntry(this.nameValuePairs[i10].toString(), this.nameValuePairs[i10 + 1].toString()));
        }
        return arrayList;
    }

    public String get(String str) {
        CharSequence r12 = get0(str);
        if (r12 == null) {
            return null;
        }
        return r12.toString();
    }

    public List<String> getAll(String str) {
        if (isEmpty()) {
            return Collections.emptyList();
        }
        int hashCode = AsciiString.hashCode(str);
        ArrayList arrayList = new ArrayList(4);
        int i10 = 0;
        while (true) {
            CharSequence[] charSequenceArr = this.nameValuePairs;
            if (i10 >= charSequenceArr.length) {
                return arrayList;
            }
            CharSequence charSequence = charSequenceArr[i10];
            if (AsciiString.hashCode(charSequence) == hashCode && AsciiString.contentEqualsIgnoreCase(charSequence, str)) {
                arrayList.add(this.nameValuePairs[i10 + 1].toString());
            }
            i10 += 2;
        }
    }

    public int getInt(CharSequence charSequence, int i10) {
        CharSequence r12 = get0(charSequence);
        return r12 == null ? i10 : CharSequenceValueConverter.INSTANCE.convertToInt(r12);
    }

    public Integer getInt(CharSequence charSequence) {
        CharSequence r22 = get0(charSequence);
        if (r22 == null) {
            return null;
        }
        return Integer.valueOf(CharSequenceValueConverter.INSTANCE.convertToInt(r22));
    }

    public Short getShort(CharSequence charSequence) {
        CharSequence r22 = get0(charSequence);
        if (r22 == null) {
            return null;
        }
        return Short.valueOf(CharSequenceValueConverter.INSTANCE.convertToShort(r22));
    }

    public short getShort(CharSequence charSequence, short s10) {
        CharSequence r12 = get0(charSequence);
        return r12 == null ? s10 : CharSequenceValueConverter.INSTANCE.convertToShort(r12);
    }

    public long getTimeMillis(CharSequence charSequence, long j10) {
        CharSequence r12 = get0(charSequence);
        return r12 == null ? j10 : CharSequenceValueConverter.INSTANCE.convertToTimeMillis(r12);
    }

    public Long getTimeMillis(CharSequence charSequence) {
        CharSequence r32 = get0(charSequence);
        if (r32 == null) {
            return null;
        }
        return Long.valueOf(CharSequenceValueConverter.INSTANCE.convertToTimeMillis(r32));
    }

    public boolean isEmpty() {
        return this.nameValuePairs.length == 0;
    }

    public Iterator<Map.Entry<String, String>> iterator() {
        return new ReadOnlyStringIterator();
    }

    public Iterator<Map.Entry<CharSequence, CharSequence>> iteratorCharSequence() {
        return new ReadOnlyIterator();
    }

    public Set<String> names() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(size());
        int i10 = 0;
        while (true) {
            CharSequence[] charSequenceArr = this.nameValuePairs;
            if (i10 >= charSequenceArr.length) {
                return linkedHashSet;
            }
            linkedHashSet.add(charSequenceArr[i10].toString());
            i10 += 2;
        }
    }

    public HttpHeaders remove(String str) {
        throw new UnsupportedOperationException("read only");
    }

    public HttpHeaders set(String str, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    public HttpHeaders set(String str, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    public HttpHeaders setInt(CharSequence charSequence, int i10) {
        throw new UnsupportedOperationException("read only");
    }

    public HttpHeaders setShort(CharSequence charSequence, short s10) {
        throw new UnsupportedOperationException("read only");
    }

    public int size() {
        return this.nameValuePairs.length >>> 1;
    }

    public Iterator<CharSequence> valueCharSequenceIterator(CharSequence charSequence) {
        return new ReadOnlyValueIterator(charSequence);
    }

    public Iterator<String> valueStringIterator(CharSequence charSequence) {
        return new ReadOnlyStringValueIterator(charSequence);
    }
}
