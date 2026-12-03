package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: ec */
/* JADX INFO: loaded from: classes.dex */
public final class C0307ec implements oi2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3405a;

    /* JADX INFO: renamed from: b */
    public final Object f3406b;

    /* JADX INFO: renamed from: c */
    public final Object f3407c;

    public /* synthetic */ C0307ec(int i, Object obj, Object obj2) {
        this.f3405a = i;
        this.f3406b = obj;
        this.f3407c = obj2;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        switch (this.f3405a) {
            case 0:
                return (ii2) this.f3406b;
            default:
                return (yq2) this.f3407c;
        }
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    public final long mo1095b(long j, C0802rj c0802rj) {
        int i = this.f3405a;
        Object obj = this.f3406b;
        Object obj2 = this.f3407c;
        c0802rj.getClass();
        switch (i) {
            case 0:
                ii2 ii2Var = (ii2) obj;
                C0307ec c0307ec = (C0307ec) obj2;
                ii2Var.m3032h();
                try {
                    try {
                        long jMo1095b = c0307ec.mo1095b(j, c0802rj);
                        if (ii2Var.m3033i()) {
                            throw ii2Var.m4107k(null);
                        }
                        return jMo1095b;
                    } catch (IOException e) {
                        if (ii2Var.m3033i()) {
                            throw ii2Var.m4107k(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    ii2Var.m3033i();
                    throw th;
                }
            default:
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
                    return 0L;
                }
                try {
                    ((yq2) obj2).mo653f();
                    de2 de2VarM7018G = c0802rj.m7018G(1);
                    int i2 = ((InputStream) obj).read(de2VarM7018G.f2964a, de2VarM7018G.f2966c, (int) Math.min(j, 8192 - de2VarM7018G.f2966c));
                    if (i2 == -1) {
                        if (de2VarM7018G.f2965b == de2VarM7018G.f2966c) {
                            c0802rj.f11563a = de2VarM7018G.m2233a();
                            fe2.m3052a(de2VarM7018G);
                        }
                        return -1L;
                    }
                    de2VarM7018G.f2966c += i2;
                    long j2 = i2;
                    c0802rj.f11564b += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (s43.m7218a(e2)) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.f3405a;
        Object obj = this.f3406b;
        switch (i) {
            case 0:
                ii2 ii2Var = (ii2) obj;
                C0307ec c0307ec = (C0307ec) this.f3407c;
                ii2Var.m3032h();
                try {
                    try {
                        c0307ec.close();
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
                ((InputStream) obj).close();
                return;
        }
    }

    public final String toString() {
        switch (this.f3405a) {
            case 0:
                return "AsyncTimeout.source(" + ((C0307ec) this.f3407c) + ')';
            default:
                return "source(" + ((InputStream) this.f3406b) + ')';
        }
    }
}
