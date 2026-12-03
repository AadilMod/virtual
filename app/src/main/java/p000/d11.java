package p000;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class d11 implements oi2 {

    /* JADX INFO: renamed from: a */
    public byte f2812a;

    /* JADX INFO: renamed from: b */
    public final m42 f2813b;

    /* JADX INFO: renamed from: c */
    public final Inflater f2814c;

    /* JADX INFO: renamed from: d */
    public final q51 f2815d;

    /* JADX INFO: renamed from: e */
    public final CRC32 f2816e;

    public d11(InterfaceC1099zj interfaceC1099zj) {
        interfaceC1099zj.getClass();
        m42 m42Var = new m42(interfaceC1099zj);
        this.f2813b = m42Var;
        Inflater inflater = new Inflater(true);
        this.f2814c = inflater;
        this.f2815d = new q51(m42Var, inflater);
        this.f2816e = new CRC32();
    }

    /* JADX INFO: renamed from: f */
    public static void m2152f(int i, int i2, String str) throws IOException {
        if (i2 == i) {
            return;
        }
        throw new IOException(str + ": actual 0x" + al2.m265T(8, do0.m2294G(i2)) + " != expected 0x" + al2.m265T(8, do0.m2294G(i)));
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        return this.f2813b.f7629a.mo1094a();
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    public final long mo1095b(long j, C0802rj c0802rj) throws IOException {
        d11 d11Var = this;
        c0802rj.getClass();
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b = d11Var.f2812a;
        CRC32 crc32 = d11Var.f2816e;
        m42 m42Var = d11Var.f2813b;
        if (b == 0) {
            m42Var.mo5226q(10L);
            C0802rj c0802rj2 = m42Var.f7630b;
            byte bM7033x = c0802rj2.m7033x(3L);
            boolean z = ((bM7033x >> 1) & 1) == 1;
            if (z) {
                d11Var.m2153g(c0802rj2, 0L, 10L);
            }
            m2152f(8075, m42Var.readShort(), "ID1ID2");
            m42Var.skip(8L);
            if (((bM7033x >> 2) & 1) == 1) {
                m42Var.mo5226q(2L);
                if (z) {
                    m2153g(c0802rj2, 0L, 2L);
                }
                long jM7013B = c0802rj2.m7013B() & 65535;
                m42Var.mo5226q(jM7013B);
                if (z) {
                    m2153g(c0802rj2, 0L, jM7013B);
                }
                m42Var.skip(jM7013B);
            }
            if (((bM7033x >> 3) & 1) == 1) {
                long jM5218f = m42Var.m5218f((byte) 0, 0L, Long.MAX_VALUE);
                if (jM5218f == -1) {
                    throw new EOFException();
                }
                if (z) {
                    m2153g(c0802rj2, 0L, jM5218f + 1);
                }
                m42Var.skip(jM5218f + 1);
            }
            if (((bM7033x >> 4) & 1) == 1) {
                long jM5218f2 = m42Var.m5218f((byte) 0, 0L, Long.MAX_VALUE);
                if (jM5218f2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    d11Var = this;
                    d11Var.m2153g(c0802rj2, 0L, jM5218f2 + 1);
                } else {
                    d11Var = this;
                }
                m42Var.skip(jM5218f2 + 1);
            } else {
                d11Var = this;
            }
            if (z) {
                m2152f(m42Var.m5231x(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            d11Var.f2812a = (byte) 1;
        }
        if (d11Var.f2812a == 1) {
            long j2 = c0802rj.f11564b;
            long jMo1095b = d11Var.f2815d.mo1095b(j, c0802rj);
            if (jMo1095b != -1) {
                d11Var.m2153g(c0802rj, j2, jMo1095b);
                return jMo1095b;
            }
            d11Var.f2812a = (byte) 2;
        }
        if (d11Var.f2812a == 2) {
            m2152f(m42Var.m5219g(), (int) crc32.getValue(), "CRC");
            m2152f(m42Var.m5219g(), (int) d11Var.f2814c.getBytesWritten(), "ISIZE");
            d11Var.f2812a = (byte) 3;
            if (!m42Var.mo5222j()) {
                qm0.m6795e("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f2815d.close();
    }

    /* JADX INFO: renamed from: g */
    public final void m2153g(C0802rj c0802rj, long j, long j2) {
        de2 de2Var = c0802rj.f11563a;
        de2Var.getClass();
        while (true) {
            int i = de2Var.f2966c;
            int i2 = de2Var.f2965b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            de2Var = de2Var.f2969f;
            de2Var.getClass();
        }
        while (j2 > 0) {
            int i3 = (int) (((long) de2Var.f2965b) + j);
            int iMin = (int) Math.min(de2Var.f2966c - i3, j2);
            this.f2816e.update(de2Var.f2964a, i3, iMin);
            j2 -= (long) iMin;
            de2Var = de2Var.f2969f;
            de2Var.getClass();
            j = 0;
        }
    }
}
