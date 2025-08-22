package io.netty.channel;

import io.netty.util.ReferenceCounted;
import java.io.IOException;
import java.nio.channels.WritableByteChannel;

public interface FileRegion extends ReferenceCounted {
    long count();

    long position();

    FileRegion retain();

    FileRegion retain(int i10);

    FileRegion touch();

    FileRegion touch(Object obj);

    long transferTo(WritableByteChannel writableByteChannel, long j10) throws IOException;

    @Deprecated
    long transfered();

    long transferred();
}
