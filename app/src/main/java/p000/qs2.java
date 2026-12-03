package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class qs2 extends ps2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0942va f11120a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ rs2 f11121b;

    public qs2(rs2 rs2Var, C0942va c0942va) {
        this.f11121b = rs2Var;
        this.f11120a = c0942va;
    }

    @Override // p000.ns2
    /* JADX INFO: renamed from: d */
    public final void mo1406d(os2 os2Var) {
        ((ArrayList) this.f11120a.get(this.f11121b.f11664b)).remove(os2Var);
        os2Var.mo6331y(this);
    }
}
