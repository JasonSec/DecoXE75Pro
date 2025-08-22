package org.bouncycastle.crypto.util;

import dp.c;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.SecureRandom;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.asn1.z;
import org.bouncycastle.crypto.n;
import org.bouncycastle.util.g;

public class JournaledAlgorithm implements g, Serializable {
    private transient b algID;
    private transient JournalingSecureRandom journaling;

    public JournaledAlgorithm(b bVar, JournalingSecureRandom journalingSecureRandom) {
        if (bVar == null) {
            throw new NullPointerException("AlgorithmIdentifier passed to JournaledAlgorithm is null");
        } else if (journalingSecureRandom != null) {
            this.journaling = journalingSecureRandom;
            this.algID = bVar;
        } else {
            throw new NullPointerException("JournalingSecureRandom passed to JournaledAlgorithm is null");
        }
    }

    public JournaledAlgorithm(byte[] bArr) {
        this(bArr, n.f());
    }

    public JournaledAlgorithm(byte[] bArr, SecureRandom secureRandom) {
        if (bArr == null) {
            throw new NullPointerException("encoding passed to JournaledAlgorithm is null");
        } else if (secureRandom != null) {
            initFromEncoding(bArr, secureRandom);
        } else {
            throw new NullPointerException("random passed to JournaledAlgorithm is null");
        }
    }

    public static JournaledAlgorithm getState(File file, SecureRandom secureRandom) throws IOException, ClassNotFoundException {
        if (file != null) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                return new JournaledAlgorithm(c.e(bufferedInputStream), secureRandom);
            } finally {
                bufferedInputStream.close();
            }
        } else {
            throw new NullPointerException("File for loading is null in JournaledAlgorithm");
        }
    }

    public static JournaledAlgorithm getState(InputStream inputStream, SecureRandom secureRandom) throws IOException, ClassNotFoundException {
        if (inputStream != null) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                return new JournaledAlgorithm(c.e(bufferedInputStream), secureRandom);
            } finally {
                bufferedInputStream.close();
            }
        } else {
            throw new NullPointerException("stream for loading is null in JournaledAlgorithm");
        }
    }

    private void initFromEncoding(byte[] bArr, SecureRandom secureRandom) {
        f0 a02 = f0.a0(bArr);
        this.algID = b.K(a02.c0(0));
        this.journaling = new JournalingSecureRandom(z.Z(a02.c0(1)).b0(), secureRandom);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        initFromEncoding((byte[]) objectInputStream.readObject(), n.f());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public b getAlgorithmIdentifier() {
        return this.algID;
    }

    public byte[] getEncoded() throws IOException {
        i iVar = new i();
        iVar.a(this.algID);
        iVar.a(new f2(this.journaling.getFullTranscript()));
        return new j2(iVar).getEncoded();
    }

    public JournalingSecureRandom getJournalingSecureRandom() {
        return this.journaling;
    }

    public void storeState(File file) throws IOException {
        if (file != null) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                storeState((OutputStream) fileOutputStream);
            } finally {
                fileOutputStream.close();
            }
        } else {
            throw new NullPointerException("file for storage is null in JournaledAlgorithm");
        }
    }

    public void storeState(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            outputStream.write(getEncoded());
            return;
        }
        throw new NullPointerException("output stream for storage is null in JournaledAlgorithm");
    }
}
