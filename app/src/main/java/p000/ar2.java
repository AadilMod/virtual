package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ar2 extends td2 implements Runnable {

    /* JADX INFO: renamed from: m */
    public final long f945m;

    public ar2(long j, AbstractC0704ox abstractC0704ox) {
        super(abstractC0704ox, abstractC0704ox.getContext());
        this.f945m = j;
    }

    @Override // p000.q91
    /* JADX INFO: renamed from: E */
    public final String mo611E() {
        return super.mo611E() + "(timeMillis=" + this.f945m + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        ye3.m8844l(this.f12167e);
        m6704i(new zq2("Timed out waiting for " + this.f945m + " ms", this));
    }
}
