package p000;

import android.view.LayoutInflater;

/* JADX INFO: renamed from: dg */
/* JADX INFO: loaded from: classes.dex */
public final class C0275dg implements c12 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2987a;

    /* JADX INFO: renamed from: b */
    public final c12 f2988b;

    /* JADX INFO: renamed from: c */
    public final c12 f2989c;

    /* JADX INFO: renamed from: d */
    public final c12 f2990d;

    public /* synthetic */ C0275dg(c12 c12Var, c12 c12Var2, c12 c12Var3, int i) {
        this.f2987a = i;
        this.f2988b = c12Var;
        this.f2989c = c12Var2;
        this.f2990d = c12Var3;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f2987a;
        c12 c12Var = this.f2990d;
        c12 c12Var2 = this.f2989c;
        c12 c12Var3 = this.f2988b;
        switch (i) {
            case 0:
                return new C0105cg((m41) c12Var3.get(), (LayoutInflater) c12Var2.get(), (l41) c12Var.get());
            case 1:
                C0611mm c0611mm = new C0611mm((m41) c12Var3.get(), (LayoutInflater) c12Var2.get(), (l41) c12Var.get());
                c0611mm.f7915n = new ViewTreeObserverOnGlobalLayoutListenerC0451i8(c0611mm, 2);
                return c0611mm;
            case 2:
                zn1 zn1Var = new zn1((m41) c12Var3.get(), (LayoutInflater) c12Var2.get(), (l41) c12Var.get());
                zn1Var.f15665m = new ViewTreeObserverOnGlobalLayoutListenerC0451i8(zn1Var, 4);
                return zn1Var;
            default:
                return new m31((m41) c12Var3.get(), (LayoutInflater) c12Var2.get(), (l41) ((p51) c12Var).get());
        }
    }
}
