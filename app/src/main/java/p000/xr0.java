package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class xr0 implements rh2 {

    /* JADX INFO: renamed from: a */
    public final rh2 f14571a;

    public xr0(rh2 rh2Var) {
        rh2Var.getClass();
        this.f14571a = rh2Var;
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: a */
    public final yq2 mo140a() {
        return this.f14571a.mo140a();
    }

    @Override // p000.rh2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14571a.close();
    }

    @Override // p000.rh2, java.io.Flushable
    public void flush() {
        this.f14571a.flush();
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: m */
    public void mo142m(long j, C0802rj c0802rj) {
        this.f14571a.mo142m(j, c0802rj);
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f14571a + ')';
    }
}
