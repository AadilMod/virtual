package p000;

/* JADX INFO: loaded from: classes.dex */
public final class oy1 extends ny1 {

    /* JADX INFO: renamed from: c */
    public final Object f10022c;

    public oy1(int i) {
        super(i);
        this.f10022c = new Object();
    }

    @Override // p000.ny1, p000.my1
    /* JADX INFO: renamed from: c */
    public final boolean mo5507c(Object obj) {
        boolean zMo5507c;
        obj.getClass();
        synchronized (this.f10022c) {
            zMo5507c = super.mo5507c(obj);
        }
        return zMo5507c;
    }

    @Override // p000.ny1, p000.my1
    /* JADX INFO: renamed from: f */
    public final Object mo5508f() {
        Object objMo5508f;
        synchronized (this.f10022c) {
            objMo5508f = super.mo5508f();
        }
        return objMo5508f;
    }
}
