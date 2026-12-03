package p000;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class th0 extends MediaDataSource {

    /* JADX INFO: renamed from: a */
    public long f12383a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yh0 f12384b;

    public th0(yh0 yh0Var) {
        this.f12384b = yh0Var;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        yh0 yh0Var = this.f12384b;
        DataInputStream dataInputStream = yh0Var.f12800a;
        if (i2 == 0) {
            return 0;
        }
        if (j >= 0) {
            try {
                long j2 = this.f12383a;
                if (j2 != j) {
                    if (j2 < 0 || j < j2 + ((long) dataInputStream.available())) {
                        yh0Var.m8863g(j);
                        this.f12383a = j;
                    }
                }
                if (i2 > dataInputStream.available()) {
                    i2 = dataInputStream.available();
                }
                int i3 = yh0Var.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.f12383a += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.f12383a = -1L;
            return -1;
        }
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
