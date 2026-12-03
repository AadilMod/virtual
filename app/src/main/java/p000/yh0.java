package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class yh0 extends uh0 {
    public yh0(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f12800a.mark(Integer.MAX_VALUE);
        } else {
            pt1.m6581o("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8863g(long j) throws IOException {
        int i = this.f12802c;
        if (i > j) {
            this.f12802c = 0;
            this.f12800a.reset();
        } else {
            j -= (long) i;
        }
        m7712f((int) j);
    }

    public yh0(byte[] bArr) {
        super(bArr);
        this.f12800a.mark(Integer.MAX_VALUE);
    }
}
