package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class nf0 implements x22 {

    /* JADX INFO: renamed from: a */
    public static final nf0 f8432a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ nf0[] f8433b;

    static {
        nf0 nf0Var = new nf0("INSTANCE", 0);
        f8432a = nf0Var;
        f8433b = new nf0[]{nf0Var};
    }

    /* JADX INFO: renamed from: a */
    public static void m5619a(xq0 xq0Var) {
        xq0Var.mo1796g(f8432a);
        xq0Var.mo1794a();
    }

    /* JADX INFO: renamed from: c */
    public static void m5620c(Throwable th, xq0 xq0Var) {
        xq0Var.mo1796g(f8432a);
        xq0Var.onError(th);
    }

    public static nf0 valueOf(String str) {
        return (nf0) Enum.valueOf(nf0.class, str);
    }

    public static nf0[] values() {
        return (nf0[]) f8433b.clone();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        rm2.m7060q(j);
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return true;
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p000.dh2
    public final Object poll() {
        return null;
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public final int mo2989q(int i) {
        return 2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "EmptySubscription";
    }

    @Override // p000.lm2
    public final void cancel() {
    }

    @Override // p000.dh2
    public final void clear() {
    }
}
