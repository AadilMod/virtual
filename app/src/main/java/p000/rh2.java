package p000;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes.dex */
public interface rh2 extends Closeable, Flushable {
    /* JADX INFO: renamed from: a */
    yq2 mo140a();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    /* JADX INFO: renamed from: m */
    void mo142m(long j, C0802rj c0802rj);
}
