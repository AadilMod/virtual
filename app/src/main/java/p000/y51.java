package p000;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class y51 implements o20 {

    /* JADX INFO: renamed from: a */
    public final cw1 f14738a;

    public y51(cw1 cw1Var) {
        this.f14738a = cw1Var;
    }

    @Override // p000.o20
    /* JADX INFO: renamed from: a */
    public final Class mo4796a() {
        return InputStream.class;
    }

    @Override // p000.o20
    /* JADX INFO: renamed from: b */
    public final p20 mo4797b(Object obj) {
        return new ja2((InputStream) obj, this.f14738a);
    }
}
