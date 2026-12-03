package p000;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class l42 implements InterfaceC1062yj {

    /* JADX INFO: renamed from: a */
    public final rh2 f7061a;

    /* JADX INFO: renamed from: b */
    public final C0802rj f7062b;

    /* JADX INFO: renamed from: c */
    public boolean f7063c;

    public l42(rh2 rh2Var) {
        rh2Var.getClass();
        this.f7061a = rh2Var;
        this.f7062b = new C0802rj();
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: a */
    public final yq2 mo140a() {
        return this.f7061a.mo140a();
    }

    @Override // p000.InterfaceC1062yj
    /* JADX INFO: renamed from: c */
    public final InterfaceC1062yj mo4955c(long j) {
        if (this.f7063c) {
            C0933v1.m7860g("closed");
            return null;
        }
        this.f7062b.m7023L(j);
        m4956f();
        return this;
    }

    @Override // p000.rh2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        rh2 rh2Var = this.f7061a;
        if (this.f7063c) {
            return;
        }
        C0802rj c0802rj = this.f7062b;
        long j = c0802rj.f11564b;
        if (j > 0) {
            rh2Var.mo142m(j, c0802rj);
        }
        th = null;
        try {
            rh2Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f7063c = true;
        if (th != null) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC1062yj m4956f() {
        if (this.f7063c) {
            C0933v1.m7860g("closed");
            return null;
        }
        C0802rj c0802rj = this.f7062b;
        long jM7031g = c0802rj.m7031g();
        if (jM7031g > 0) {
            this.f7061a.mo142m(jM7031g, c0802rj);
        }
        return this;
    }

    @Override // p000.InterfaceC1062yj, p000.rh2, java.io.Flushable
    public final void flush() {
        if (this.f7063c) {
            C0933v1.m7860g("closed");
            return;
        }
        C0802rj c0802rj = this.f7062b;
        long j = c0802rj.f11564b;
        rh2 rh2Var = this.f7061a;
        if (j > 0) {
            rh2Var.mo142m(j, c0802rj);
        }
        rh2Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f7063c;
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: m */
    public final void mo142m(long j, C0802rj c0802rj) {
        c0802rj.getClass();
        if (this.f7063c) {
            C0933v1.m7860g("closed");
        } else {
            this.f7062b.mo142m(j, c0802rj);
            m4956f();
        }
    }

    @Override // p000.InterfaceC1062yj
    /* JADX INFO: renamed from: p */
    public final InterfaceC1062yj mo4957p(C0110cl c0110cl) {
        c0110cl.getClass();
        if (this.f7063c) {
            C0933v1.m7860g("closed");
            return null;
        }
        this.f7062b.m7019H(c0110cl);
        m4956f();
        return this;
    }

    @Override // p000.InterfaceC1062yj
    /* JADX INFO: renamed from: r */
    public final InterfaceC1062yj mo4958r(String str) {
        str.getClass();
        if (this.f7063c) {
            C0933v1.m7860g("closed");
            return null;
        }
        this.f7062b.m7028Q(str);
        m4956f();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.f7061a + ')';
    }

    @Override // p000.InterfaceC1062yj
    public final InterfaceC1062yj write(byte[] bArr) {
        bArr.getClass();
        if (this.f7063c) {
            C0933v1.m7860g("closed");
            return null;
        }
        this.f7062b.write(bArr, 0, bArr.length);
        m4956f();
        return this;
    }

    @Override // p000.InterfaceC1062yj
    public final InterfaceC1062yj writeByte(int i) {
        if (this.f7063c) {
            C0933v1.m7860g("closed");
            return null;
        }
        this.f7062b.m7021J(i);
        m4956f();
        return this;
    }

    @Override // p000.InterfaceC1062yj
    public final InterfaceC1062yj writeInt(int i) {
        if (this.f7063c) {
            C0933v1.m7860g("closed");
            return null;
        }
        this.f7062b.m7024M(i);
        m4956f();
        return this;
    }

    @Override // p000.InterfaceC1062yj
    public final InterfaceC1062yj writeShort(int i) {
        if (this.f7063c) {
            C0933v1.m7860g("closed");
            return null;
        }
        this.f7062b.m7025N(i);
        m4956f();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.f7063c) {
            int iWrite = this.f7062b.write(byteBuffer);
            m4956f();
            return iWrite;
        }
        C0933v1.m7860g("closed");
        return 0;
    }
}
