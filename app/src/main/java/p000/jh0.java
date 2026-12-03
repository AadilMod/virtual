package p000;

import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class jh0 implements Closeable {

    /* JADX INFO: renamed from: d */
    public static final Logger f6180d = Logger.getLogger(wt1.class.getName());

    /* JADX INFO: renamed from: a */
    public final wt1 f6181a;

    /* JADX INFO: renamed from: b */
    public final C1054yb f6182b;

    /* JADX INFO: renamed from: c */
    public final te0 f6183c;

    public jh0(wt1 wt1Var, C1054yb c1054yb) {
        Level level = Level.FINE;
        this.f6183c = new te0(29);
        this.f6181a = wt1Var;
        this.f6182b = c1054yb;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f6182b.close();
        } catch (IOException e) {
            f6180d.log(e.getClass().equals(IOException.class) ? Level.FINE : Level.INFO, "Failed closing connection", (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4477f(boolean z, int i, C0802rj c0802rj, int i2) {
        te0 te0Var = this.f6183c;
        c0802rj.getClass();
        te0Var.m7507H(2, i, c0802rj, i2, z);
        try {
            v21 v21Var = this.f6182b.f14820a;
            synchronized (v21Var) {
                if (v21Var.f13122e) {
                    throw new IOException("closed");
                }
                v21Var.m7873f(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
                if (i2 > 0) {
                    v21Var.f13118a.mo142m(i2, c0802rj);
                }
            }
        } catch (IOException e) {
            this.f6181a.m8340o(e);
        }
    }

    public final void flush() {
        try {
            this.f6182b.flush();
        } catch (IOException e) {
            this.f6181a.m8340o(e);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4478g(ng0 ng0Var, byte[] bArr) {
        C1054yb c1054yb = this.f6182b;
        C0110cl c0110cl = C0110cl.f1730d;
        this.f6183c.m7508I(2, 0, ng0Var, po2.m6536H(bArr));
        try {
            c1054yb.m8795w(ng0Var, bArr);
            c1054yb.flush();
        } catch (IOException e) {
            this.f6181a.m8340o(e);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m4479w(int i, int i2, boolean z) {
        te0 te0Var = this.f6183c;
        if (z) {
            long j = (4294967295L & ((long) i2)) | (((long) i) << 32);
            if (te0Var.m7506G()) {
                ((Logger) te0Var.f12359b).log((Level) te0Var.f12360c, "OUTBOUND PING: ack=true bytes=" + j);
            }
        } else {
            te0Var.m7509J(2, (4294967295L & ((long) i2)) | (((long) i) << 32));
        }
        try {
            this.f6182b.m8796x(i, i2, z);
        } catch (IOException e) {
            this.f6181a.m8340o(e);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m4480x(int i, ng0 ng0Var) {
        this.f6183c.m7510K(2, i, ng0Var);
        try {
            this.f6182b.m8797y(i, ng0Var);
        } catch (IOException e) {
            this.f6181a.m8340o(e);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m4481y(int i, long j) {
        this.f6183c.m7512M(2, i, j);
        try {
            this.f6182b.m8792A(i, j);
        } catch (IOException e) {
            this.f6181a.m8340o(e);
        }
    }
}
