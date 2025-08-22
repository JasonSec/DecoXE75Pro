package chip.platform;

public interface ServiceBrowser {
    void browse(String str, long j10, long j11, ChipMdnsCallback chipMdnsCallback);
}
