package p000;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: dc */
/* JADX INFO: loaded from: classes.dex */
public final class C0271dc implements rh2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2916a;

    /* JADX INFO: renamed from: b */
    public final Object f2917b;

    /* JADX INFO: renamed from: c */
    public final Object f2918c;

    public /* synthetic */ C0271dc(int i, Object obj, Object obj2) {
        this.f2916a = i;
        this.f2917b = obj;
        this.f2918c = obj2;
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: a */
    public final yq2 mo140a() {
        switch (this.f2916a) {
            case 0:
                return (ii2) this.f2917b;
            default:
                return (yq2) this.f2918c;
        }
    }

    @Override // p000.rh2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.f2916a;
        Object obj = this.f2917b;
        switch (i) {
            case 0:
                ii2 ii2Var = (ii2) obj;
                C0271dc c0271dc = (C0271dc) this.f2918c;
                ii2Var.m3032h();
                try {
                    try {
                        c0271dc.close();
                        if (ii2Var.m3033i()) {
                            throw ii2Var.m4107k(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!ii2Var.m3033i()) {
                            throw e;
                        }
                        throw ii2Var.m4107k(e);
                    }
                } catch (Throwable th) {
                    ii2Var.m3033i();
                    throw th;
                }
            default:
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // p000.rh2, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.f2916a;
        Object obj = this.f2917b;
        switch (i) {
            case 0:
                ii2 ii2Var = (ii2) obj;
                C0271dc c0271dc = (C0271dc) this.f2918c;
                ii2Var.m3032h();
                try {
                    try {
                        c0271dc.flush();
                        if (ii2Var.m3033i()) {
                            throw ii2Var.m4107k(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!ii2Var.m3033i()) {
                            throw e;
                        }
                        throw ii2Var.m4107k(e);
                    }
                } catch (Throwable th) {
                    ii2Var.m3033i();
                    throw th;
                }
            default:
                ((OutputStream) obj).flush();
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009a A[LOOP:1: B:12:0x0064->B:25:0x009a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x009c A[SYNTHETIC] */
    @Override // p000.rh2
    /* JADX INFO: renamed from: m */
    public final void mo142m(long j, C0802rj c0802rj) {
        long j2;
        ii2 ii2Var;
        int i = this.f2916a;
        Object obj = this.f2917b;
        Object obj2 = this.f2918c;
        switch (i) {
            case 0:
                do0.m2308k(c0802rj.f11564b, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    de2 de2Var = c0802rj.f11563a;
                    de2Var.getClass();
                    j2 = 0;
                    try {
                        try {
                            while (j2 < 65536) {
                                j2 += (long) (de2Var.f2966c - de2Var.f2965b);
                                if (j2 >= j3) {
                                    j2 = j3;
                                    ii2Var = (ii2) obj;
                                    C0271dc c0271dc = (C0271dc) obj2;
                                    ii2Var.m3032h();
                                    c0271dc.mo142m(j2, c0802rj);
                                    if (!ii2Var.m3033i()) {
                                        throw ii2Var.m4107k(null);
                                    }
                                } else {
                                    de2Var = de2Var.f2969f;
                                    de2Var.getClass();
                                }
                            }
                            c0271dc.mo142m(j2, c0802rj);
                            if (!ii2Var.m3033i()) {
                                throw ii2Var.m4107k(null);
                            }
                        } catch (IOException e) {
                            if (!ii2Var.m3033i()) {
                                throw e;
                            }
                            throw ii2Var.m4107k(e);
                        }
                    } catch (Throwable th) {
                        ii2Var.m3033i();
                        throw th;
                    }
                    ii2Var = (ii2) obj;
                    C0271dc c0271dc2 = (C0271dc) obj2;
                    ii2Var.m3032h();
                }
                return;
            default:
                do0.m2308k(c0802rj.f11564b, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ((yq2) obj2).mo653f();
                    de2 de2Var2 = c0802rj.f11563a;
                    de2Var2.getClass();
                    int iMin = (int) Math.min(j4, de2Var2.f2966c - de2Var2.f2965b);
                    ((OutputStream) obj).write(de2Var2.f2964a, de2Var2.f2965b, iMin);
                    int i2 = de2Var2.f2965b + iMin;
                    de2Var2.f2965b = i2;
                    long j5 = iMin;
                    j4 -= j5;
                    c0802rj.f11564b -= j5;
                    if (i2 == de2Var2.f2966c) {
                        c0802rj.f11563a = de2Var2.m2233a();
                        fe2.m3052a(de2Var2);
                    }
                }
                return;
        }
    }

    public final String toString() {
        switch (this.f2916a) {
            case 0:
                return "AsyncTimeout.sink(" + ((C0271dc) this.f2918c) + ')';
            default:
                return "sink(" + ((OutputStream) this.f2917b) + ')';
        }
    }
}
