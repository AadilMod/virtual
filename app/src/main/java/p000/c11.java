package p000;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes.dex */
public final class c11 implements rh2 {

    /* JADX INFO: renamed from: a */
    public final l42 f1530a;

    /* JADX INFO: renamed from: b */
    public final Deflater f1531b;

    /* JADX INFO: renamed from: c */
    public final h60 f1532c;

    /* JADX INFO: renamed from: d */
    public boolean f1533d;

    /* JADX INFO: renamed from: e */
    public final CRC32 f1534e;

    public c11(l42 l42Var) {
        l42 l42Var2 = new l42(l42Var);
        this.f1530a = l42Var2;
        Deflater deflater = new Deflater(-1, true);
        this.f1531b = deflater;
        this.f1532c = new h60(l42Var2, deflater);
        this.f1534e = new CRC32();
        C0802rj c0802rj = l42Var2.f7062b;
        c0802rj.m7025N(8075);
        c0802rj.m7021J(8);
        c0802rj.m7021J(0);
        c0802rj.m7024M(0);
        c0802rj.m7021J(0);
        c0802rj.m7021J(0);
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: a */
    public final yq2 mo140a() {
        return this.f1530a.f7061a.mo140a();
    }

    @Override // p000.rh2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.f1531b;
        l42 l42Var = this.f1530a;
        if (this.f1533d) {
            return;
        }
        try {
            h60 h60Var = this.f1532c;
            h60Var.f4850b.finish();
            h60Var.m3626f(false);
            int value = (int) this.f1534e.getValue();
            boolean z = l42Var.f7063c;
            C0802rj c0802rj = l42Var.f7062b;
            if (z) {
                throw new IllegalStateException("closed");
            }
            c0802rj.m7024M(do0.m2292C(value));
            l42Var.m4956f();
            int bytesRead = (int) deflater.getBytesRead();
            if (l42Var.f7063c) {
                throw new IllegalStateException("closed");
            }
            c0802rj.m7024M(do0.m2292C(bytesRead));
            l42Var.m4956f();
            th = null;
            try {
                deflater.end();
            } catch (Throwable th) {
                if (th == null) {
                    th = th;
                }
            }
            try {
                l42Var.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.f1533d = true;
            if (th != null) {
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // p000.rh2, java.io.Flushable
    public final void flush() throws IOException {
        this.f1532c.flush();
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: m */
    public final void mo142m(long j, C0802rj c0802rj) throws IOException {
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
            return;
        }
        if (j == 0) {
            return;
        }
        de2 de2Var = c0802rj.f11563a;
        de2Var.getClass();
        long j2 = j;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, de2Var.f2966c - de2Var.f2965b);
            this.f1534e.update(de2Var.f2964a, de2Var.f2965b, iMin);
            j2 -= (long) iMin;
            de2Var = de2Var.f2969f;
            de2Var.getClass();
        }
        this.f1532c.mo142m(j, c0802rj);
    }
}
