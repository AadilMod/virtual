package p000;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class gk3 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final ByteArrayInputStream f4558a;

    /* JADX INFO: renamed from: b */
    public fk3 f4559b;

    /* JADX INFO: renamed from: c */
    public final byte[] f4560c = new byte[8];

    /* JADX INFO: renamed from: d */
    public final C0462ik f4561d = new C0462ik(1);

    public gk3(ByteArrayInputStream byteArrayInputStream) {
        this.f4558a = byteArrayInputStream;
    }

    /* JADX INFO: renamed from: A */
    public final void m3405A() {
        m3412x();
        byte b = this.f4559b.f4019b;
        if (b != 31) {
            return;
        }
        C0933v1.m7860g(hl0.m3740e(b, "expected definite length but found "));
    }

    /* JADX INFO: renamed from: B */
    public final void m3406B(byte b) {
        m3412x();
        byte b2 = this.f4559b.f4018a;
        if (b2 == b) {
            return;
        }
        C0933v1.m7860g(li2.m5065f("expected major type ", (b >> 5) & 7, (b2 >> 5) & 7, " but found "));
    }

    /* JADX INFO: renamed from: C */
    public final void m3407C(byte[] bArr, int i) throws IOException {
        int i2 = 0;
        while (i2 != i) {
            int i3 = this.f4558a.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        this.f4559b = null;
    }

    /* JADX INFO: renamed from: D */
    public final byte[] m3408D() {
        m3405A();
        long jM3414z = m3414z();
        if (jM3414z < 0 || jM3414z > 2147483647L) {
            throw new UnsupportedOperationException("the maximum supported byte/text string length is 2147483647 bytes");
        }
        if (this.f4558a.available() < jM3414z) {
            throw new EOFException();
        }
        int i = (int) jM3414z;
        byte[] bArr = new byte[i];
        m3407C(bArr, i);
        return bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f4558a.close();
        this.f4561d.m4130b();
    }

    /* JADX INFO: renamed from: f */
    public final long m3409f() {
        m3406B((byte) -128);
        m3405A();
        long jM3414z = m3414z();
        if (jM3414z < 0) {
            throw new UnsupportedOperationException("the maximum supported array length is 9223372036854775807");
        }
        if (jM3414z > 0) {
            this.f4561d.f5629a.push(Long.valueOf(jM3414z));
        }
        return jM3414z;
    }

    /* JADX INFO: renamed from: g */
    public final long m3410g() {
        boolean z;
        m3412x();
        byte b = this.f4559b.f4018a;
        if (b == 0) {
            z = true;
        } else {
            if (b != 32) {
                C0933v1.m7860g(hl0.m3740e((b >> 5) & 7, "expected major type 0 or 1 but found "));
                return 0L;
            }
            z = false;
        }
        long jM3414z = m3414z();
        if (jM3414z >= 0) {
            return z ? jM3414z : ~jM3414z;
        }
        throw new UnsupportedOperationException("the maximum supported unsigned/negative integer is 9223372036854775807");
    }

    /* JADX INFO: renamed from: w */
    public final long m3411w() {
        m3406B((byte) -96);
        m3405A();
        long jM3414z = m3414z();
        if (jM3414z < 0 || jM3414z > 4611686018427387903L) {
            throw new UnsupportedOperationException("the maximum supported map length is 4611686018427387903L");
        }
        if (jM3414z > 0) {
            this.f4561d.f5629a.push(Long.valueOf(jM3414z + jM3414z));
        }
        return jM3414z;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        if (r0 != (-2)) goto L42;
     */
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fk3 m3412x() {
        long jM4132d;
        if (this.f4559b == null) {
            int i = this.f4558a.read();
            C0462ik c0462ik = this.f4561d;
            if (i == -1) {
                c0462ik.m4130b();
                return null;
            }
            fk3 fk3Var = new fk3(i);
            this.f4559b = fk3Var;
            long j = -2;
            byte b = fk3Var.f4018a;
            if (b == -128 || b == -96 || b == -64) {
                jM4132d = c0462ik.m4132d();
                if (jM4132d != -1) {
                    j = jM4132d;
                }
                qm0.m6795e(ky2.m4902c("expected non-string scope but found ", j));
                return null;
            }
            if (b != -32) {
                if (b != 0 && b != 32) {
                    if (b == 64) {
                        c0462ik.m4131c(-1L);
                    } else {
                        if (b != 96) {
                            C0933v1.m7860g(hl0.m3740e((b >> 5) & 7, "invalid major type: "));
                            return null;
                        }
                        c0462ik.m4131c(-2L);
                    }
                }
                long jM4132d2 = c0462ik.m4132d();
                ArrayDeque arrayDeque = c0462ik.f5629a;
                if (jM4132d2 == 1) {
                    arrayDeque.pop();
                } else if (jM4132d2 > 1) {
                    arrayDeque.pop();
                    arrayDeque.push(Long.valueOf(jM4132d2 - 1));
                } else if (jM4132d2 == -4) {
                    arrayDeque.pop();
                    arrayDeque.push(-5L);
                } else if (jM4132d2 == -5) {
                    arrayDeque.pop();
                    arrayDeque.push(-4L);
                }
            } else if (fk3Var.f4019b == 31) {
                long jM4132d3 = c0462ik.m4132d();
                if (jM4132d3 >= 0) {
                    qm0.m6795e(ky2.m4902c("expected indefinite length scope but found ", jM4132d3));
                    return null;
                }
                if (jM4132d3 == -5) {
                    qm0.m6795e("expected a value for dangling key in indefinite-length map");
                    return null;
                }
                c0462ik.f5629a.pop();
            }
            jM4132d = c0462ik.m4132d();
            if (jM4132d != -1) {
                j = jM4132d;
            }
            qm0.m6795e(ky2.m4902c("expected non-string scope but found ", j));
            return null;
        }
        return this.f4559b;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m3413y() {
        m3406B((byte) -32);
        if (this.f4559b.f4019b > 24) {
            C0933v1.m7860g("expected simple value");
            return false;
        }
        int iM3414z = (int) m3414z();
        if (iM3414z == 20) {
            return false;
        }
        if (iM3414z == 21) {
            return true;
        }
        C0933v1.m7860g("expected FALSE or TRUE");
        return false;
    }

    /* JADX INFO: renamed from: z */
    public final long m3414z() throws IOException {
        fk3 fk3Var = this.f4559b;
        byte b = fk3Var.f4019b;
        if (b < 24) {
            long j = b;
            this.f4559b = null;
            return j;
        }
        if (b == 24) {
            int i = this.f4558a.read();
            if (i == -1) {
                throw new EOFException();
            }
            this.f4559b = null;
            return ((long) i) & 255;
        }
        byte[] bArr = this.f4560c;
        if (b == 25) {
            m3407C(bArr, 2);
            return ((((long) bArr[0]) & 255) << 8) | (((long) bArr[1]) & 255);
        }
        if (b == 26) {
            m3407C(bArr, 4);
            return ((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16) | ((((long) bArr[2]) & 255) << 8) | (((long) bArr[3]) & 255);
        }
        if (b != 27) {
            qm0.m6795e(li2.m5065f("invalid additional information ", b, (fk3Var.f4018a >> 5) & 7, " for major type "));
            return 0L;
        }
        m3407C(bArr, 8);
        long j2 = bArr[0];
        long j3 = bArr[1];
        long j4 = bArr[2];
        long j5 = bArr[3];
        return (((long) bArr[7]) & 255) | ((j3 & 255) << 48) | ((j2 & 255) << 56) | ((j4 & 255) << 40) | ((j5 & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8);
    }
}
