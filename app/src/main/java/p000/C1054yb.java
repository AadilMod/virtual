package p000;

import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: yb */
/* JADX INFO: loaded from: classes.dex */
public final class C1054yb implements Closeable {

    /* JADX INFO: renamed from: a */
    public final v21 f14820a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0013ac f14821b;

    public C1054yb(C0013ac c0013ac, v21 v21Var) {
        this.f14821b = c0013ac;
        this.f14820a = v21Var;
    }

    /* JADX INFO: renamed from: A */
    public final void m8792A(int i, long j) {
        v21 v21Var = this.f14820a;
        synchronized (v21Var) {
            if (v21Var.f13122e) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j);
            }
            v21Var.m7873f(i, 4, (byte) 8, (byte) 0);
            v21Var.f13118a.writeInt((int) j);
            v21Var.f13118a.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f14820a.close();
    }

    /* JADX INFO: renamed from: f */
    public final void m8793f(C0955vn c0955vn) {
        this.f14821b.f171r++;
        v21 v21Var = this.f14820a;
        synchronized (v21Var) {
            if (v21Var.f13122e) {
                throw new IOException("closed");
            }
            int i = v21Var.f13121d;
            if ((c0955vn.f13456b & 32) != 0) {
                i = c0955vn.f13457c[5];
            }
            v21Var.f13121d = i;
            v21Var.m7873f(0, 0, (byte) 4, (byte) 1);
            v21Var.f13118a.flush();
        }
    }

    public final void flush() {
        v21 v21Var = this.f14820a;
        synchronized (v21Var) {
            if (v21Var.f13122e) {
                throw new IOException("closed");
            }
            v21Var.f13118a.flush();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8794g() {
        v21 v21Var = this.f14820a;
        synchronized (v21Var) {
            try {
                if (v21Var.f13122e) {
                    throw new IOException("closed");
                }
                Logger logger = w21.f13700a;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(">> CONNECTION " + w21.f13701b.mo1438s());
                }
                v21Var.f13118a.write(w21.f13701b.mo1431F());
                v21Var.f13118a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m8795w(ng0 ng0Var, byte[] bArr) {
        v21 v21Var = this.f14820a;
        synchronized (v21Var) {
            try {
                if (v21Var.f13122e) {
                    throw new IOException("closed");
                }
                if (ng0Var.f8458a == -1) {
                    Locale locale = Locale.US;
                    throw new IllegalArgumentException("errorCode.httpCode == -1");
                }
                v21Var.m7873f(0, bArr.length + 8, (byte) 7, (byte) 0);
                v21Var.f13118a.writeInt(0);
                v21Var.f13118a.writeInt(ng0Var.f8458a);
                if (bArr.length > 0) {
                    v21Var.f13118a.write(bArr);
                }
                v21Var.f13118a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m8796x(int i, int i2, boolean z) {
        if (z) {
            this.f14821b.f171r++;
        }
        v21 v21Var = this.f14820a;
        synchronized (v21Var) {
            if (v21Var.f13122e) {
                throw new IOException("closed");
            }
            v21Var.m7873f(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            v21Var.f13118a.writeInt(i);
            v21Var.f13118a.writeInt(i2);
            v21Var.f13118a.flush();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m8797y(int i, ng0 ng0Var) {
        this.f14821b.f171r++;
        v21 v21Var = this.f14820a;
        synchronized (v21Var) {
            if (v21Var.f13122e) {
                throw new IOException("closed");
            }
            if (ng0Var.f8458a == -1) {
                throw new IllegalArgumentException();
            }
            v21Var.m7873f(i, 4, (byte) 3, (byte) 0);
            v21Var.f13118a.writeInt(ng0Var.f8458a);
            v21Var.f13118a.flush();
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m8798z(C0955vn c0955vn) {
        int i;
        v21 v21Var = this.f14820a;
        synchronized (v21Var) {
            try {
                if (v21Var.f13122e) {
                    throw new IOException("closed");
                }
                int i2 = 0;
                v21Var.m7873f(0, Integer.bitCount(c0955vn.f13456b) * 6, (byte) 4, (byte) 0);
                while (i2 < 10) {
                    if (c0955vn.m8015g(i2)) {
                        if (i2 == 4) {
                            i = 3;
                        } else {
                            i = i2 == 7 ? 4 : i2;
                        }
                        v21Var.f13118a.writeShort(i);
                        v21Var.f13118a.writeInt(c0955vn.f13457c[i2]);
                    }
                    i2++;
                }
                v21Var.f13118a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
