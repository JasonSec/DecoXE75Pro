package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.StandardCharsets;

public class y extends Utf8 {

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<a> f11320b = new x(new w());

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final CharsetEncoder f11321a = StandardCharsets.UTF_8.newEncoder();

        /* renamed from: b  reason: collision with root package name */
        final CharsetDecoder f11322b = StandardCharsets.UTF_8.newDecoder();

        /* renamed from: c  reason: collision with root package name */
        CharSequence f11323c = null;

        /* renamed from: d  reason: collision with root package name */
        ByteBuffer f11324d = null;

        a() {
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ a g() {
        return new a();
    }

    public String a(ByteBuffer byteBuffer, int i10, int i11) {
        CharsetDecoder charsetDecoder = f11320b.get().f11322b;
        charsetDecoder.reset();
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position(i10);
        duplicate.limit(i10 + i11);
        try {
            return charsetDecoder.decode(duplicate).toString();
        } catch (CharacterCodingException e10) {
            throw new IllegalArgumentException("Bad encoding", e10);
        }
    }

    public void b(CharSequence charSequence, ByteBuffer byteBuffer) {
        a aVar = f11320b.get();
        if (aVar.f11323c != charSequence) {
            c(charSequence);
        }
        byteBuffer.put(aVar.f11324d);
    }

    public int c(CharSequence charSequence) {
        a aVar = f11320b.get();
        int length = (int) (((float) charSequence.length()) * aVar.f11321a.maxBytesPerChar());
        ByteBuffer byteBuffer = aVar.f11324d;
        if (byteBuffer == null || byteBuffer.capacity() < length) {
            aVar.f11324d = ByteBuffer.allocate(Math.max(128, length));
        }
        aVar.f11324d.clear();
        aVar.f11323c = charSequence;
        CoderResult encode = aVar.f11321a.encode(charSequence instanceof CharBuffer ? (CharBuffer) charSequence : CharBuffer.wrap(charSequence), aVar.f11324d, true);
        if (encode.isError()) {
            try {
                encode.throwException();
            } catch (CharacterCodingException e10) {
                throw new IllegalArgumentException("bad character encoding", e10);
            }
        }
        aVar.f11324d.flip();
        return aVar.f11324d.remaining();
    }
}
