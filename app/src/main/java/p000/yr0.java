package p000;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class yr0 implements oi2 {

    /* JADX INFO: renamed from: a */
    public final oi2 f15099a;

    public yr0(oi2 oi2Var) {
        oi2Var.getClass();
        this.f15099a = oi2Var;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        return this.f15099a.mo1094a();
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    public long mo1095b(long j, C0802rj c0802rj) {
        c0802rj.getClass();
        return this.f15099a.mo1095b(j, c0802rj);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f15099a.close();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f15099a + ')';
    }
}
