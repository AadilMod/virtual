package p000;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class v71 extends AbstractC0694on {

    /* JADX INFO: renamed from: q */
    public j71 f13193q;

    @Override // p000.AbstractC0694on
    /* JADX INFO: renamed from: j */
    public final void mo6259j(int i, String str) {
        j71 j71Var = this.f13193q;
        Level levelM6510E = C0731pn.m6510E(i);
        if (C0918un.f12893c.isLoggable(levelM6510E)) {
            C0918un.m7778a(j71Var, levelM6510E, str);
        }
    }

    @Override // p000.AbstractC0694on
    /* JADX INFO: renamed from: k */
    public final void mo6260k(int i, String str, Object... objArr) {
        j71 j71Var = this.f13193q;
        Level levelM6510E = C0731pn.m6510E(i);
        if (C0918un.f12893c.isLoggable(levelM6510E)) {
            C0918un.m7778a(j71Var, levelM6510E, MessageFormat.format(str, objArr));
        }
    }
}
