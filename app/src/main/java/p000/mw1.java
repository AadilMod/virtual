package p000;

/* JADX INFO: loaded from: classes.dex */
public final class mw1 implements oi2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1099zj f8073a;

    /* JADX INFO: renamed from: b */
    public final C0802rj f8074b;

    /* JADX INFO: renamed from: c */
    public de2 f8075c;

    /* JADX INFO: renamed from: d */
    public int f8076d;

    /* JADX INFO: renamed from: e */
    public boolean f8077e;

    /* JADX INFO: renamed from: f */
    public long f8078f;

    public mw1(InterfaceC1099zj interfaceC1099zj) {
        this.f8073a = interfaceC1099zj;
        C0802rj c0802rjMo5221i = interfaceC1099zj.mo5221i();
        this.f8074b = c0802rjMo5221i;
        de2 de2Var = c0802rjMo5221i.f11563a;
        this.f8075c = de2Var;
        this.f8076d = de2Var != null ? de2Var.f2965b : -1;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        return this.f8073a.mo1094a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.f2965b) goto L15;
     */
    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo1095b(long j, C0802rj c0802rj) {
        de2 de2Var;
        c0802rj.getClass();
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
            return 0L;
        }
        if (this.f8077e) {
            C0933v1.m7860g("closed");
            return 0L;
        }
        de2 de2Var2 = this.f8075c;
        C0802rj c0802rj2 = this.f8074b;
        if (de2Var2 != null) {
            de2 de2Var3 = c0802rj2.f11563a;
            if (de2Var2 == de2Var3) {
                int i = this.f8076d;
                de2Var3.getClass();
            }
            C0933v1.m7860g("Peek source is invalid because upstream source was used");
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        if (!this.f8073a.mo5216d(this.f8078f + 1)) {
            return -1L;
        }
        if (this.f8075c == null && (de2Var = c0802rj2.f11563a) != null) {
            this.f8075c = de2Var;
            this.f8076d = de2Var.f2965b;
        }
        long jMin = Math.min(j, c0802rj2.f11564b - this.f8078f);
        this.f8074b.m7032w(c0802rj, this.f8078f, jMin);
        this.f8078f += jMin;
        return jMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f8077e = true;
    }
}
