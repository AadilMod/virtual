package p000;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class q51 implements oi2 {

    /* JADX INFO: renamed from: a */
    public final m42 f10697a;

    /* JADX INFO: renamed from: b */
    public final Inflater f10698b;

    /* JADX INFO: renamed from: c */
    public int f10699c;

    /* JADX INFO: renamed from: d */
    public boolean f10700d;

    public q51(m42 m42Var, Inflater inflater) {
        this.f10697a = m42Var;
        this.f10698b = inflater;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        return this.f10697a.f7629a.mo1094a();
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    public final long mo1095b(long j, C0802rj c0802rj) throws IOException {
        long j2;
        c0802rj.getClass();
        while (j >= 0) {
            if (this.f10700d) {
                C0933v1.m7860g("closed");
                return 0L;
            }
            m42 m42Var = this.f10697a;
            Inflater inflater = this.f10698b;
            if (j == 0) {
                j2 = 0;
            } else {
                try {
                    de2 de2VarM7018G = c0802rj.m7018G(1);
                    int iMin = (int) Math.min(j, 8192 - de2VarM7018G.f2966c);
                    if (inflater.needsInput() && !m42Var.mo5222j()) {
                        de2 de2Var = m42Var.f7630b.f11563a;
                        de2Var.getClass();
                        int i = de2Var.f2966c;
                        int i2 = de2Var.f2965b;
                        int i3 = i - i2;
                        this.f10699c = i3;
                        inflater.setInput(de2Var.f2964a, i2, i3);
                    }
                    int iInflate = inflater.inflate(de2VarM7018G.f2964a, de2VarM7018G.f2966c, iMin);
                    int i4 = this.f10699c;
                    if (i4 != 0) {
                        int remaining = i4 - inflater.getRemaining();
                        this.f10699c -= remaining;
                        m42Var.skip(remaining);
                    }
                    if (iInflate > 0) {
                        de2VarM7018G.f2966c += iInflate;
                        j2 = iInflate;
                        c0802rj.f11564b += j2;
                    } else {
                        if (de2VarM7018G.f2965b == de2VarM7018G.f2966c) {
                            c0802rj.f11563a = de2VarM7018G.m2233a();
                            fe2.m3052a(de2VarM7018G);
                        }
                        j2 = 0;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            if (j2 > 0) {
                return j2;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (m42Var.mo5222j()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f10700d) {
            return;
        }
        this.f10698b.end();
        this.f10700d = true;
        this.f10697a.close();
    }
}
