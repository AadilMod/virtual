package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l50 implements cc1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7075a;

    /* JADX INFO: renamed from: b */
    public final Object f7076b;

    /* JADX INFO: renamed from: c */
    public final Object f7077c;

    public l50(gc1 gc1Var) {
        this.f7075a = 3;
        this.f7076b = gc1Var;
        C0957vp c0957vp = C0957vp.f13487c;
        Class<?> cls = gc1Var.getClass();
        C0883tp c0883tp = (C0883tp) c0957vp.f13488a.get(cls);
        this.f7077c = c0883tp == null ? c0957vp.m8023a(cls, null) : c0883tp;
    }

    @Override // p000.cc1
    /* JADX INFO: renamed from: f */
    public final void mo1375f(hc1 hc1Var, vb1 vb1Var) {
        int i = this.f7075a;
        Object obj = this.f7076b;
        Object obj2 = this.f7077c;
        switch (i) {
            case 0:
                ke0 ke0Var = (ke0) obj;
                switch (k50.f6571a[vb1Var.ordinal()]) {
                    case 1:
                    case 2:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    case 3:
                        (Build.VERSION.SDK_INT >= 28 ? AbstractC0620mv.m5472a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new me0(0), 500L);
                        ke0Var.f6751a.m4450f(ke0Var);
                        break;
                    case 7:
                        pt1.m6581o("ON_ANY must not been send by anybody");
                        break;
                    default:
                        p41.m6402a();
                        break;
                }
                cc1 cc1Var = (cc1) obj2;
                if (cc1Var != null) {
                    cc1Var.mo1375f(hc1Var, vb1Var);
                }
                break;
            case 1:
                if (vb1Var == vb1.ON_START) {
                    ((jc1) obj).m4450f(this);
                    ((ev1) obj2).m2827K();
                }
                break;
            case 2:
                hu1 hu1Var = (hu1) obj;
                int i2 = lu1.f7460a[vb1Var.ordinal()];
                if (i2 == 1) {
                    hu1Var.m3884b(true);
                    break;
                } else if (i2 == 2) {
                    hu1Var.m3884b(false);
                    break;
                } else if (i2 == 3) {
                    hu1Var.m3883a();
                    ((jc1) obj2).m4450f(this);
                    break;
                }
                break;
            default:
                gc1 gc1Var = (gc1) obj;
                HashMap map = ((C0883tp) obj2).f12472a;
                C0883tp.m7577a((List) map.get(vb1Var), hc1Var, vb1Var, gc1Var);
                C0883tp.m7577a((List) map.get(vb1.ON_ANY), hc1Var, vb1Var, gc1Var);
                break;
        }
    }

    public /* synthetic */ l50(int i, Object obj, Object obj2) {
        this.f7075a = i;
        this.f7076b = obj;
        this.f7077c = obj2;
    }

    public l50(hu1 hu1Var, mu1 mu1Var, jc1 jc1Var) {
        this.f7075a = 2;
        this.f7076b = hu1Var;
        this.f7077c = jc1Var;
    }
}
