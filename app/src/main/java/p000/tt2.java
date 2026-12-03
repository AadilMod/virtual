package p000;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class tt2 {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal f12528d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public final int f12529a;

    /* JADX INFO: renamed from: b */
    public final if2 f12530b;

    /* JADX INFO: renamed from: c */
    public volatile int f12531c = 0;

    public tt2(if2 if2Var, int i) {
        this.f12530b = if2Var;
        this.f12529a = i;
    }

    /* JADX INFO: renamed from: a */
    public final int m7593a(int i) {
        jn1 jn1VarM7594b = m7594b();
        int iM627b = jn1VarM7594b.m627b(16);
        if (iM627b == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) jn1VarM7594b.f949d;
        int i2 = iM627b + jn1VarM7594b.f946a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    /* JADX INFO: renamed from: b */
    public final jn1 m7594b() {
        ThreadLocal threadLocal = f12528d;
        jn1 jn1Var = (jn1) threadLocal.get();
        if (jn1Var == null) {
            jn1Var = new jn1(2);
            threadLocal.set(jn1Var);
        }
        kn1 kn1Var = (kn1) this.f12530b.f5506b;
        int iM627b = kn1Var.m627b(6);
        if (iM627b != 0) {
            int i = iM627b + kn1Var.f946a;
            int i2 = (this.f12529a * 4) + ((ByteBuffer) kn1Var.f949d).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) kn1Var.f949d).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) kn1Var.f949d;
            jn1Var.f949d = byteBuffer;
            if (byteBuffer != null) {
                jn1Var.f946a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                jn1Var.f947b = i4;
                jn1Var.f948c = ((ByteBuffer) jn1Var.f949d).getShort(i4);
                return jn1Var;
            }
            jn1Var.f946a = 0;
            jn1Var.f947b = 0;
            jn1Var.f948c = 0;
        }
        return jn1Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        jn1 jn1VarM7594b = m7594b();
        int iM627b = jn1VarM7594b.m627b(4);
        sb.append(Integer.toHexString(iM627b != 0 ? ((ByteBuffer) jn1VarM7594b.f949d).getInt(iM627b + jn1VarM7594b.f946a) : 0));
        sb.append(", codepoints:");
        jn1 jn1VarM7594b2 = m7594b();
        int iM627b2 = jn1VarM7594b2.m627b(16);
        if (iM627b2 != 0) {
            int i2 = iM627b2 + jn1VarM7594b2.f946a;
            i = ((ByteBuffer) jn1VarM7594b2.f949d).getInt(((ByteBuffer) jn1VarM7594b2.f949d).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(m7593a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
