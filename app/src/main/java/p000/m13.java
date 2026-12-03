package p000;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class m13 {

    /* JADX INFO: renamed from: a */
    public final LinkedBlockingQueue f7584a;

    /* JADX INFO: renamed from: b */
    public final Random f7585b = new Random();

    /* JADX INFO: renamed from: c */
    public volatile boolean f7586c = false;

    /* JADX INFO: renamed from: d */
    public boolean f7587d = false;

    /* JADX INFO: renamed from: e */
    public final j13 f7588e;

    /* JADX INFO: renamed from: f */
    public WritableByteChannel f7589f;

    /* JADX INFO: renamed from: g */
    public final Thread f7590g;

    public m13(j13 j13Var, int i) {
        Thread threadNewThread = j13.f5937n.newThread(new pm2(this, 5));
        this.f7590g = threadNewThread;
        j13.f5938o.getClass();
        threadNewThread.setName("TubeSockWriter-" + i);
        this.f7588e = j13Var;
        this.f7584a = new LinkedBlockingQueue();
    }

    /* JADX INFO: renamed from: a */
    public final ByteBuffer m5207a(byte b, byte[] bArr) {
        int length = bArr.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + (length < 126 ? 6 : length <= 65535 ? 8 : 14));
        byteBufferAllocate.put((byte) (b | (-128)));
        if (length < 126) {
            byteBufferAllocate.put((byte) (length | 128));
        } else if (length <= 65535) {
            byteBufferAllocate.put((byte) -2);
            byteBufferAllocate.putShort((short) length);
        } else {
            byteBufferAllocate.put((byte) -1);
            byteBufferAllocate.putInt(0);
            byteBufferAllocate.putInt(length);
        }
        byte[] bArr2 = new byte[4];
        this.f7585b.nextBytes(bArr2);
        byteBufferAllocate.put(bArr2);
        for (int i = 0; i < bArr.length; i++) {
            byteBufferAllocate.put((byte) (bArr[i] ^ bArr2[i % 4]));
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m5208b(byte b, byte[] bArr) {
        try {
            ByteBuffer byteBufferM5207a = m5207a(b, bArr);
            if (this.f7586c && (this.f7587d || b != 8)) {
                throw new k13("Shouldn't be sending");
            }
            if (b == 8) {
                this.f7587d = true;
            }
            this.f7584a.add(byteBufferM5207a);
        } catch (Throwable th) {
            throw th;
        }
    }
}
