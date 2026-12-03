package p000;

import android.app.Application;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public final class p51 implements c12 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10153a;

    /* JADX INFO: renamed from: b */
    public final o51 f10154b;

    public /* synthetic */ p51(o51 o51Var, int i) {
        this.f10153a = i;
        this.f10154b = o51Var;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f10153a;
        o51 o51Var = this.f10154b;
        switch (i) {
            case 0:
                m41 m41Var = (m41) o51Var.f8860c;
                ay0.m750c(m41Var);
                return m41Var;
            case 1:
                l41 l41Var = (l41) o51Var.f8859b;
                ay0.m750c(l41Var);
                return l41Var;
            default:
                LayoutInflater layoutInflater = (LayoutInflater) ((Application) o51Var.f8861d).getSystemService("layout_inflater");
                ay0.m750c(layoutInflater);
                return layoutInflater;
        }
    }
}
