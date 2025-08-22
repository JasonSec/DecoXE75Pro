package io.netty.handler.codec;

import io.netty.util.AsciiString;
import io.netty.util.internal.PlatformDependent;
import java.text.ParseException;
import java.util.Date;
import ok.a;

public class CharSequenceValueConverter implements ValueConverter<CharSequence> {
    public static final CharSequenceValueConverter INSTANCE = new CharSequenceValueConverter();
    private static final AsciiString TRUE_ASCII = new AsciiString((CharSequence) a.f87262g);

    public CharSequence convertBoolean(boolean z10) {
        return String.valueOf(z10);
    }

    public CharSequence convertByte(byte b10) {
        return String.valueOf(b10);
    }

    public CharSequence convertChar(char c10) {
        return String.valueOf(c10);
    }

    public CharSequence convertDouble(double d10) {
        return String.valueOf(d10);
    }

    public CharSequence convertFloat(float f10) {
        return String.valueOf(f10);
    }

    public CharSequence convertInt(int i10) {
        return String.valueOf(i10);
    }

    public CharSequence convertLong(long j10) {
        return String.valueOf(j10);
    }

    public CharSequence convertObject(Object obj) {
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public CharSequence convertShort(short s10) {
        return String.valueOf(s10);
    }

    public CharSequence convertTimeMillis(long j10) {
        return DateFormatter.format(new Date(j10));
    }

    public boolean convertToBoolean(CharSequence charSequence) {
        return AsciiString.contentEqualsIgnoreCase(charSequence, TRUE_ASCII);
    }

    public byte convertToByte(CharSequence charSequence) {
        return (!(charSequence instanceof AsciiString) || charSequence.length() != 1) ? Byte.parseByte(charSequence.toString()) : ((AsciiString) charSequence).byteAt(0);
    }

    public char convertToChar(CharSequence charSequence) {
        return charSequence.charAt(0);
    }

    public double convertToDouble(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseDouble() : Double.parseDouble(charSequence.toString());
    }

    public float convertToFloat(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseFloat() : Float.parseFloat(charSequence.toString());
    }

    public int convertToInt(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseInt() : Integer.parseInt(charSequence.toString());
    }

    public long convertToLong(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseLong() : Long.parseLong(charSequence.toString());
    }

    public short convertToShort(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseShort() : Short.parseShort(charSequence.toString());
    }

    public long convertToTimeMillis(CharSequence charSequence) {
        Date parseHttpDate = DateFormatter.parseHttpDate(charSequence);
        if (parseHttpDate != null) {
            return parseHttpDate.getTime();
        }
        PlatformDependent.throwException(new ParseException("header can't be parsed into a Date: " + charSequence, 0));
        return 0;
    }
}
