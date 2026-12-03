package p000;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: renamed from: pn */
/* JADX INFO: loaded from: classes.dex */
public final class C0731pn extends AbstractC0694on {

    /* JADX INFO: renamed from: q */
    public final C0918un f10389q;

    /* JADX INFO: renamed from: r */
    public final vq2 f10390r;

    public C0731pn(C0918un c0918un, vq2 vq2Var) {
        this.f10389q = c0918un;
        wx0.m8388l(vq2Var, "time");
        this.f10390r = vq2Var;
    }

    /* JADX INFO: renamed from: E */
    public static Level m6510E(int i) {
        int iM5079t = li2.m5079t(i);
        if (iM5079t != 1) {
            return (iM5079t == 2 || iM5079t == 3) ? Level.FINE : Level.FINEST;
        }
        return Level.FINER;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m6511D(int i) {
        if (i == 1) {
            return false;
        }
        synchronized (this.f10389q.f12894a) {
        }
        return false;
    }

    @Override // p000.AbstractC0694on
    /* JADX INFO: renamed from: j */
    public final void mo6259j(int i, String str) {
        c71 c71Var;
        C0918un c0918un = this.f10389q;
        j71 j71Var = c0918un.f12895b;
        Level levelM6510E = m6510E(i);
        if (C0918un.f12893c.isLoggable(levelM6510E)) {
            C0918un.m7778a(j71Var, levelM6510E, str);
        }
        if (!m6511D(i) || i == 1) {
            return;
        }
        int iM5079t = li2.m5079t(i);
        if (iM5079t != 2) {
            c71Var = iM5079t != 3 ? c71.f1587a : c71.f1589c;
        } else {
            c71Var = c71.f1588b;
        }
        c71 c71Var2 = c71Var;
        long jMo7987p = this.f10390r.mo7987p();
        wx0.m8388l(str, "description");
        new d71(str, c71Var2, jMo7987p, null);
        synchronized (c0918un.f12894a) {
        }
    }

    @Override // p000.AbstractC0694on
    /* JADX INFO: renamed from: k */
    public final void mo6260k(int i, String str, Object... objArr) {
        mo6259j(i, (m6511D(i) || C0918un.f12893c.isLoggable(m6510E(i))) ? MessageFormat.format(str, objArr) : null);
    }
}
