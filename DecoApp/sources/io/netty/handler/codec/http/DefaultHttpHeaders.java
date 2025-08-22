package io.netty.handler.codec.http;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.handler.codec.DateFormatter;
import io.netty.handler.codec.DefaultHeaders;
import io.netty.handler.codec.DefaultHeadersImpl;
import io.netty.handler.codec.HeadersUtils;
import io.netty.handler.codec.ValueConverter;
import io.netty.util.AsciiString;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DefaultHttpHeaders extends HttpHeaders {
    private final DefaultHeaders<CharSequence, CharSequence, ?> headers;

    private static class HeaderValueConverter extends CharSequenceValueConverter {
        static final HeaderValueConverter INSTANCE = new HeaderValueConverter();

        private HeaderValueConverter() {
        }

        public CharSequence convertObject(Object obj) {
            Date time;
            if (obj instanceof CharSequence) {
                return (CharSequence) obj;
            }
            if (obj instanceof Date) {
                time = (Date) obj;
            } else if (!(obj instanceof Calendar)) {
                return obj.toString();
            } else {
                time = ((Calendar) obj).getTime();
            }
            return DateFormatter.format(time);
        }
    }

    public DefaultHttpHeaders() {
        this(nameValidator(true), valueValidator(true));
    }

    protected DefaultHttpHeaders(DefaultHeaders.NameValidator<CharSequence> nameValidator, DefaultHeaders.ValueValidator<CharSequence> valueValidator) {
        this(nameValidator, valueValidator, 16);
    }

    protected DefaultHttpHeaders(DefaultHeaders.NameValidator<CharSequence> nameValidator, DefaultHeaders.ValueValidator<CharSequence> valueValidator, int i10) {
        this((DefaultHeaders<CharSequence, CharSequence, ?>) new DefaultHeadersImpl(AsciiString.CASE_INSENSITIVE_HASHER, HeaderValueConverter.INSTANCE, nameValidator, i10, valueValidator));
    }

    protected DefaultHttpHeaders(DefaultHeaders<CharSequence, CharSequence, ?> defaultHeaders) {
        this.headers = defaultHeaders;
    }

    @Deprecated
    public DefaultHttpHeaders(boolean z10) {
        this(nameValidator(z10), valueValidator(z10));
    }

    protected DefaultHttpHeaders(boolean z10, DefaultHeaders.NameValidator<CharSequence> nameValidator) {
        this(nameValidator, valueValidator(z10));
    }

    static DefaultHeaders.NameValidator<CharSequence> nameValidator(boolean z10) {
        return (z10 ? DefaultHttpHeadersFactory.headersFactory() : DefaultHttpHeadersFactory.headersFactory().withNameValidation(false)).getNameValidator();
    }

    static ValueConverter<CharSequence> valueConverter() {
        return HeaderValueConverter.INSTANCE;
    }

    static DefaultHeaders.ValueValidator<CharSequence> valueValidator(boolean z10) {
        return (z10 ? DefaultHttpHeadersFactory.headersFactory() : DefaultHttpHeadersFactory.headersFactory().withValidation(false)).getValueValidator();
    }

    public HttpHeaders add(HttpHeaders httpHeaders) {
        if (!(httpHeaders instanceof DefaultHttpHeaders)) {
            return super.add(httpHeaders);
        }
        this.headers.add(((DefaultHttpHeaders) httpHeaders).headers);
        return this;
    }

    public HttpHeaders add(CharSequence charSequence, Iterable<?> iterable) {
        this.headers.addObject(charSequence, iterable);
        return this;
    }

    public HttpHeaders add(CharSequence charSequence, Object obj) {
        this.headers.addObject(charSequence, obj);
        return this;
    }

    public HttpHeaders add(String str, Iterable<?> iterable) {
        this.headers.addObject(str, iterable);
        return this;
    }

    public HttpHeaders add(String str, Object obj) {
        this.headers.addObject(str, obj);
        return this;
    }

    public HttpHeaders addInt(CharSequence charSequence, int i10) {
        this.headers.addInt(charSequence, i10);
        return this;
    }

    public HttpHeaders addShort(CharSequence charSequence, short s10) {
        this.headers.addShort(charSequence, s10);
        return this;
    }

    public HttpHeaders clear() {
        this.headers.clear();
        return this;
    }

    public boolean contains(CharSequence charSequence) {
        return this.headers.contains(charSequence);
    }

    public boolean contains(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        return this.headers.contains(charSequence, charSequence2, z10 ? AsciiString.CASE_INSENSITIVE_HASHER : AsciiString.CASE_SENSITIVE_HASHER);
    }

    public boolean contains(String str) {
        return contains((CharSequence) str);
    }

    public boolean contains(String str, String str2, boolean z10) {
        return contains((CharSequence) str, (CharSequence) str2, z10);
    }

    public HttpHeaders copy() {
        return new DefaultHttpHeaders(this.headers.copy());
    }

    public List<Map.Entry<String, String>> entries() {
        if (isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.headers.size());
        Iterator<Map.Entry<String, String>> it2 = iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next());
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof DefaultHttpHeaders) && this.headers.equals(((DefaultHttpHeaders) obj).headers, AsciiString.CASE_SENSITIVE_HASHER);
    }

    public String get(CharSequence charSequence) {
        return HeadersUtils.getAsString(this.headers, charSequence);
    }

    public String get(String str) {
        return get((CharSequence) str);
    }

    public List<String> getAll(CharSequence charSequence) {
        return HeadersUtils.getAllAsString(this.headers, charSequence);
    }

    public List<String> getAll(String str) {
        return getAll((CharSequence) str);
    }

    public int getInt(CharSequence charSequence, int i10) {
        return this.headers.getInt(charSequence, i10);
    }

    public Integer getInt(CharSequence charSequence) {
        return this.headers.getInt(charSequence);
    }

    public Short getShort(CharSequence charSequence) {
        return this.headers.getShort(charSequence);
    }

    public short getShort(CharSequence charSequence, short s10) {
        return this.headers.getShort(charSequence, s10);
    }

    public long getTimeMillis(CharSequence charSequence, long j10) {
        return this.headers.getTimeMillis(charSequence, j10);
    }

    public Long getTimeMillis(CharSequence charSequence) {
        return this.headers.getTimeMillis(charSequence);
    }

    public int hashCode() {
        return this.headers.hashCode(AsciiString.CASE_SENSITIVE_HASHER);
    }

    public boolean isEmpty() {
        return this.headers.isEmpty();
    }

    @Deprecated
    public Iterator<Map.Entry<String, String>> iterator() {
        return HeadersUtils.iteratorAsString(this.headers);
    }

    public Iterator<Map.Entry<CharSequence, CharSequence>> iteratorCharSequence() {
        return this.headers.iterator();
    }

    public Set<String> names() {
        return HeadersUtils.namesAsString(this.headers);
    }

    public HttpHeaders remove(CharSequence charSequence) {
        this.headers.remove(charSequence);
        return this;
    }

    public HttpHeaders remove(String str) {
        this.headers.remove(str);
        return this;
    }

    public HttpHeaders set(HttpHeaders httpHeaders) {
        if (!(httpHeaders instanceof DefaultHttpHeaders)) {
            return super.set(httpHeaders);
        }
        this.headers.set(((DefaultHttpHeaders) httpHeaders).headers);
        return this;
    }

    public HttpHeaders set(CharSequence charSequence, Iterable<?> iterable) {
        this.headers.setObject(charSequence, iterable);
        return this;
    }

    public HttpHeaders set(CharSequence charSequence, Object obj) {
        this.headers.setObject(charSequence, obj);
        return this;
    }

    public HttpHeaders set(String str, Iterable<?> iterable) {
        this.headers.setObject(str, iterable);
        return this;
    }

    public HttpHeaders set(String str, Object obj) {
        this.headers.setObject(str, obj);
        return this;
    }

    public HttpHeaders setInt(CharSequence charSequence, int i10) {
        this.headers.setInt(charSequence, i10);
        return this;
    }

    public HttpHeaders setShort(CharSequence charSequence, short s10) {
        this.headers.setShort(charSequence, s10);
        return this;
    }

    public int size() {
        return this.headers.size();
    }

    public Iterator<CharSequence> valueCharSequenceIterator(CharSequence charSequence) {
        return this.headers.valueIterator(charSequence);
    }

    public Iterator<String> valueStringIterator(CharSequence charSequence) {
        final Iterator<CharSequence> valueCharSequenceIterator = valueCharSequenceIterator(charSequence);
        return new Iterator<String>() {
            public boolean hasNext() {
                return valueCharSequenceIterator.hasNext();
            }

            public String next() {
                return ((CharSequence) valueCharSequenceIterator.next()).toString();
            }

            public void remove() {
                valueCharSequenceIterator.remove();
            }
        };
    }
}
