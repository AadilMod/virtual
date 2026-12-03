package p000;

/* JADX INFO: loaded from: classes.dex */
public final class pa2 {

    /* JADX INFO: renamed from: a */
    public final Object f10238a;

    /* JADX INFO: renamed from: b */
    public final v41 f10239b;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ra2 f10242e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ra2 f10243f;

    /* JADX INFO: renamed from: d */
    public se1 f10241d = new oe1(qe1.f10882g);

    /* JADX INFO: renamed from: c */
    public EnumC0254cw f10240c = EnumC0254cw.f2725a;

    public pa2(ra2 ra2Var, Object obj, ue1 ue1Var) {
        this.f10243f = ra2Var;
        this.f10242e = ra2Var;
        this.f10238a = obj;
        this.f10239b = ue1Var.mo1028b(new m01(this));
    }

    public final String toString() {
        return "Address = " + this.f10238a + ", state = " + this.f10240c + ", picker type: " + this.f10241d.getClass() + ", lb: " + this.f10239b;
    }
}
