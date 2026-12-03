package p000;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class s21 implements oi2 {

    /* JADX INFO: renamed from: a */
    public final m42 f11777a;

    /* JADX INFO: renamed from: b */
    public int f11778b;

    /* JADX INFO: renamed from: c */
    public byte f11779c;

    /* JADX INFO: renamed from: d */
    public int f11780d;

    /* JADX INFO: renamed from: e */
    public int f11781e;

    /* JADX INFO: renamed from: f */
    public short f11782f;

    public s21(m42 m42Var) {
        this.f11777a = m42Var;
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: a */
    public final yq2 mo1094a() {
        return this.f11777a.f7629a.mo1094a();
    }

    @Override // p000.oi2
    /* JADX INFO: renamed from: b */
    public final long mo1095b(long j, C0802rj c0802rj) throws IOException {
        int i;
        int i2;
        do {
            int i3 = this.f11781e;
            m42 m42Var = this.f11777a;
            if (i3 == 0) {
                m42Var.skip(this.f11782f);
                this.f11782f = (short) 0;
                if ((this.f11779c & 4) == 0) {
                    i = this.f11780d;
                    int iM8126a = w21.m8126a(m42Var);
                    this.f11781e = iM8126a;
                    this.f11778b = iM8126a;
                    byte b = (byte) (m42Var.readByte() & 255);
                    this.f11779c = (byte) (m42Var.readByte() & 255);
                    Logger logger = w21.f13700a;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(t21.m7410a(true, this.f11780d, this.f11778b, b, this.f11779c));
                    }
                    i2 = m42Var.readInt() & Integer.MAX_VALUE;
                    this.f11780d = i2;
                    if (b != 9) {
                        w21.m8128c("%s != TYPE_CONTINUATION", Byte.valueOf(b));
                        throw null;
                    }
                }
            } else {
                long jMo1095b = m42Var.mo1095b(Math.min(j, i3), c0802rj);
                if (jMo1095b != -1) {
                    this.f11781e -= (int) jMo1095b;
                    return jMo1095b;
                }
            }
            return -1L;
        } while (i2 == i);
        w21.m8128c("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
