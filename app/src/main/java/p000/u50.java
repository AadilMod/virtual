package p000;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class u50 implements oi2 {

    /* JADX INFO: renamed from: a */
    public final InputStream f12649a;

    /* JADX INFO: renamed from: b */
    public final ii2 f12650b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ if2 f12651c;

    public u50(if2 if2Var) {
        this.f12651c = if2Var;
        Socket socket = (Socket) if2Var.f5506b;
        this.f12649a = socket.getInputStream();
        this.f12650b = new ii2(socket);
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        return this.f12650b;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    public final long mo1095b(long j, C0802rj c0802rj) throws IOException {
        c0802rj.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            C0933v1.m7864k(ky2.m4902c("byteCount < 0: ", j));
            return 0L;
        }
        ii2 ii2Var = this.f12650b;
        ii2Var.mo653f();
        de2 de2VarM7018G = c0802rj.m7018G(1);
        int iMin = (int) Math.min(j, 8192 - de2VarM7018G.f2966c);
        try {
            ii2Var.m3032h();
            try {
                try {
                    int i = this.f12649a.read(de2VarM7018G.f2964a, de2VarM7018G.f2966c, iMin);
                    if (ii2Var.m3033i()) {
                        throw ii2Var.m4107k(null);
                    }
                    if (i != -1) {
                        de2VarM7018G.f2966c += i;
                        long j2 = i;
                        c0802rj.f11564b += j2;
                        return j2;
                    }
                    if (de2VarM7018G.f2965b != de2VarM7018G.f2966c) {
                        return -1L;
                    }
                    c0802rj.f11563a = de2VarM7018G.m2233a();
                    fe2.m3052a(de2VarM7018G);
                    return -1L;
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
        } catch (AssertionError e2) {
            if (s43.m7218a(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        if2 if2Var = this.f12651c;
        ii2 ii2Var = this.f12650b;
        ii2Var.m3032h();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) if2Var.f5507c;
                Socket socket = (Socket) if2Var.f5506b;
                atomicInteger.getClass();
                while (true) {
                    int i2 = atomicInteger.get();
                    if ((i2 & 2) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 2;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i == 0) {
                    ii2Var.m3033i();
                    return;
                }
                if (i == 3) {
                    socket.close();
                } else if (socket.isClosed() || socket.isInputShutdown()) {
                    ii2Var.m3033i();
                    return;
                } else {
                    try {
                        socket.shutdownInput();
                    } catch (UnsupportedOperationException unused) {
                        this.f12649a.close();
                    }
                }
                if (ii2Var.m3033i()) {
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
    }

    public final String toString() {
        return "source(" + ((Socket) this.f12651c.f5506b) + ')';
    }
}
