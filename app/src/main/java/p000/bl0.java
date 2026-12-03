package p000;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class bl0 implements oi2 {

    /* JADX INFO: renamed from: a */
    public final aa1 f1330a;

    /* JADX INFO: renamed from: b */
    public long f1331b;

    /* JADX INFO: renamed from: c */
    public boolean f1332c;

    public bl0(aa1 aa1Var, long j) {
        this.f1330a = aa1Var;
        this.f1331b = j;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        return yq2.f15087d;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    public final long mo1095b(long j, C0802rj c0802rj) {
        long j2;
        long j3;
        int i;
        c0802rj.getClass();
        if (this.f1332c) {
            C0933v1.m7860g("closed");
            return 0L;
        }
        aa1 aa1Var = this.f1330a;
        long j4 = this.f1331b;
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                de2 de2VarM7018G = c0802rj.m7018G(1);
                byte[] bArr = de2VarM7018G.f2964a;
                int i2 = de2VarM7018G.f2966c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i2);
                synchronized (aa1Var) {
                    bArr.getClass();
                    aa1Var.f149d.seek(j6);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i3 = aa1Var.f149d.read(bArr, i2, iMin - i);
                            if (i3 != -1) {
                                i += i3;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (de2VarM7018G.f2965b == de2VarM7018G.f2966c) {
                        c0802rj.f11563a = de2VarM7018G.m2233a();
                        fe2.m3052a(de2VarM7018G);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    de2VarM7018G.f2966c += i;
                    long j7 = i;
                    j6 += j7;
                    c0802rj.f11564b += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.f1331b += j3;
        }
        return j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        aa1 aa1Var = this.f1330a;
        if (this.f1332c) {
            return;
        }
        this.f1332c = true;
        ReentrantLock reentrantLock = aa1Var.f148c;
        reentrantLock.lock();
        try {
            int i = aa1Var.f147b - 1;
            aa1Var.f147b = i;
            if (i == 0 && aa1Var.f146a) {
                reentrantLock.unlock();
                synchronized (aa1Var) {
                    aa1Var.f149d.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
