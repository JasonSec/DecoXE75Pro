package chip.platform;

public interface ServiceResolver {
    void publish(String str, String str2, String str3, int i10, String[] strArr, byte[][] bArr, String[] strArr2);

    void removeServices();

    void resolve(String str, String str2, long j10, long j11, ChipMdnsCallback chipMdnsCallback);
}
