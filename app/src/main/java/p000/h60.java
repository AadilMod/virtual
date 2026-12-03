package p000;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes.dex */
public final class h60 implements rh2 {

    /* JADX INFO: renamed from: a */
    public final l42 f4849a;

    /* JADX INFO: renamed from: b */
    public final Deflater f4850b;

    /* JADX INFO: renamed from: c */
    public boolean f4851c;

    public h60(l42 l42Var, Deflater deflater) {
        this.f4849a = l42Var;
        this.f4850b = deflater;
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: a */
    public final yq2 mo140a() {
        return this.f4849a.f7061a.mo140a();
    }

    @Override // p000.rh2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.f4850b;
        if (this.f4851c) {
            return;
        }
        deflater.finish();
        m3626f(false);
        th = null;
        try {
            deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f4849a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f4851c = true;
        if (th != null) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3626f(boolean z) throws IOException {
        de2 de2VarM7018G;
        int iDeflate;
        l42 l42Var = this.f4849a;
        C0802rj c0802rj = l42Var.f7062b;
        while (true) {
            de2VarM7018G = c0802rj.m7018G(1);
            byte[] bArr = de2VarM7018G.f2964a;
            int i = de2VarM7018G.f2966c;
            Deflater deflater = this.f4850b;
            if (z) {
                try {
                    iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (IllegalStateException e) {
                    throw new IOException("Deflater already closed", e);
                } catch (NullPointerException e2) {
                    throw new IOException("Deflater already closed", e2);
                }
            } else {
                iDeflate = deflater.deflate(bArr, i, 8192 - i);
            }
            if (iDeflate > 0) {
                de2VarM7018G.f2966c += iDeflate;
                c0802rj.f11564b += (long) iDeflate;
                l42Var.m4956f();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (de2VarM7018G.f2965b == de2VarM7018G.f2966c) {
            c0802rj.f11563a = de2VarM7018G.m2233a();
            fe2.m3052a(de2VarM7018G);
        }
    }

    @Override // p000.rh2, java.io.Flushable
    public final void flush() throws IOException {
        m3626f(true);
        this.f4849a.flush();
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: m */
    public final void mo142m(long j, C0802rj c0802rj) throws IOException {
        do0.m2308k(c0802rj.f11564b, 0L, j);
        while (true) {
            Deflater deflater = this.f4850b;
            if (j <= 0) {
                deflater.setInput(lt2.f7452d, 0, 0);
                return;
            }
            de2 de2Var = c0802rj.f11563a;
            de2Var.getClass();
            int iMin = (int) Math.min(j, de2Var.f2966c - de2Var.f2965b);
            deflater.setInput(de2Var.f2964a, de2Var.f2965b, iMin);
            m3626f(false);
            long j2 = iMin;
            c0802rj.f11564b -= j2;
            int i = de2Var.f2965b + iMin;
            de2Var.f2965b = i;
            if (i == de2Var.f2966c) {
                c0802rj.f11563a = de2Var.m2233a();
                fe2.m3052a(de2Var);
            }
            j -= j2;
        }
    }

    public final String toString() {
        return "DeflaterSink(" + this.f4849a + ')';
    }
}
