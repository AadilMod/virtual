package p000;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: jj */
/* JADX INFO: loaded from: classes.dex */
public final class C0497jj implements tr1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6217a;

    /* JADX INFO: renamed from: b */
    public int f6218b;

    /* JADX INFO: renamed from: c */
    public boolean f6219c;

    /* JADX INFO: renamed from: d */
    public Object f6220d;

    /* JADX INFO: renamed from: e */
    public Object f6221e;

    public C0497jj(p22 p22Var) {
        this.f6217a = 1;
        this.f6220d = new if2(p22Var);
        this.f6221e = p22Var.f10097e;
        throw new IllegalArgumentException("Cannot get limit if limit has not been set");
    }

    /* JADX INFO: renamed from: a */
    public f63 m4487a() {
        do0.m2301d("execute parameter required", ((w62) this.f6220d) != null);
        return new f63(this, (rj0[]) this.f6221e, this.f6219c, this.f6218b);
    }

    /* JADX INFO: renamed from: c */
    public void m4488c(int i) {
        switch (this.f6217a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f6221e;
                WeakReference weakReference = bottomSheetBehavior.f2024Y;
                if (weakReference != null && weakReference.get() != null) {
                    this.f6218b = i;
                    if (!this.f6219c) {
                        ((View) bottomSheetBehavior.f2024Y.get()).postOnAnimation((RunnableC0479j1) this.f6220d);
                        this.f6219c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f6221e;
                WeakReference weakReference2 = sideSheetBehavior.f2147p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f6218b = i;
                    if (!this.f6219c) {
                        ((View) sideSheetBehavior.f2147p.get()).postOnAnimation((kg2) this.f6220d);
                        this.f6219c = true;
                    }
                    break;
                }
                break;
        }
    }

    @Override // p000.tr1
    public e51 getIndex() {
        return (e51) this.f6221e;
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: i */
    public C0777qv mo4065i() {
        return (C0777qv) ((if2) this.f6220d).f5506b;
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: k */
    public i51 mo4068k(i51 i51Var, i51 i51Var2, C0844so c0844so) {
        i51 i51Var3;
        Iterator it;
        zp1 zp1Var;
        zp1 zp1Var2;
        int i;
        e51 e51Var = (e51) this.f6221e;
        if2 if2Var = (if2) this.f6220d;
        rr1 rr1Var = i51Var2.f5391a;
        if (rr1Var.mo1773j() || rr1Var.isEmpty()) {
            i51Var3 = new i51(jf0.f6169e, e51Var);
        } else {
            i51Var3 = new i51(i51Var2.f5391a.mo1770g(jf0.f6169e), i51Var2.f5393c, i51Var2.f5392b);
            if (this.f6219c) {
                i51Var2.m3972a();
                it = Objects.equals(i51Var2.f5392b, i51.f5390d) ? rr1Var.mo1779p() : new C0078bp(i51Var2.f5392b.f2849a.mo909p(), 1);
                zp1Var = (zp1) if2Var.f5509e;
                zp1Var2 = (zp1) if2Var.f5508d;
                i = -1;
            } else {
                it = i51Var2.iterator();
                zp1Var = (zp1) if2Var.f5508d;
                zp1Var2 = (zp1) if2Var.f5509e;
                i = 1;
            }
            boolean z = false;
            int i2 = 0;
            while (it.hasNext()) {
                zp1 zp1Var3 = (zp1) it.next();
                if (!z && e51Var.compare(zp1Var, zp1Var3) * i <= 0) {
                    z = true;
                }
                if (!z || i2 >= this.f6218b || e51Var.compare(zp1Var3, zp1Var2) * i > 0) {
                    i51Var3 = i51Var3.m3973q(zp1Var3.f15691a, jf0.f6169e);
                } else {
                    i2++;
                }
            }
        }
        ((C0777qv) if2Var.f5506b).mo4068k(i51Var, i51Var3, c0844so);
        return i51Var3;
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: m */
    public boolean mo4072m() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    @Override // p000.tr1
    /* JADX INFO: renamed from: q */
    public i51 mo4078q(i51 i51Var, C1067yo c1067yo, rr1 rr1Var, iw1 iw1Var, sr1 sr1Var, C0844so c0844so) {
        zp1 zp1Var;
        int iCompare;
        int i = this.f6218b;
        if2 if2Var = (if2) this.f6220d;
        rr1 rr1Var2 = !if2Var.m4049Y(new zp1(c1067yo, rr1Var)) ? jf0.f6169e : rr1Var;
        rr1 rr1Var3 = i51Var.f5391a;
        if (!rr1Var3.mo1768e(c1067yo).equals(rr1Var2)) {
            if (rr1Var3.mo1774k() < i) {
                return ((C0777qv) if2Var.f5506b).mo4078q(i51Var, c1067yo, rr1Var2, iw1Var, sr1Var, c0844so);
            }
            rr1 rr1Var4 = rr1Var2;
            e51 e51Var = (e51) this.f6221e;
            boolean z = this.f6219c;
            mb1.m5311s(rr1Var3.mo1774k() == i);
            zp1 zp1Var2 = new zp1(c1067yo, rr1Var4);
            if (z) {
                if (rr1Var3 instanceof C0247cp) {
                    i51Var.m3972a();
                    if (Objects.equals(i51Var.f5392b, i51.f5390d)) {
                        C1067yo c1067yo2 = (C1067yo) ((C0247cp) rr1Var3).f2518a.mo912t();
                        zp1Var = new zp1(c1067yo2, rr1Var3.mo1768e(c1067yo2));
                    } else {
                        zp1Var = (zp1) i51Var.f5392b.f2849a.mo912t();
                    }
                } else {
                    zp1Var = null;
                }
            } else if (rr1Var3 instanceof C0247cp) {
                i51Var.m3972a();
                if (Objects.equals(i51Var.f5392b, i51.f5390d)) {
                    C1067yo c1067yo3 = (C1067yo) ((C0247cp) rr1Var3).f2518a.mo911s();
                    zp1Var = new zp1(c1067yo3, rr1Var3.mo1768e(c1067yo3));
                } else {
                    zp1Var = (zp1) i51Var.f5392b.f2849a.mo911s();
                }
            } else {
                zp1Var = null;
            }
            boolean zM4049Y = if2Var.m4049Y(zp1Var2);
            if (rr1Var3.mo1775l(c1067yo)) {
                rr1 rr1VarMo1768e = rr1Var3.mo1768e(c1067yo);
                zp1 zp1VarMo2723f = sr1Var.mo2723f(e51Var, zp1Var, z);
                while (zp1VarMo2723f != null) {
                    C1067yo c1067yo4 = zp1VarMo2723f.f15691a;
                    if (!c1067yo4.equals(c1067yo) && !rr1Var3.mo1775l(c1067yo4)) {
                        break;
                    }
                    zp1VarMo2723f = sr1Var.mo2723f(e51Var, zp1VarMo2723f, z);
                }
                if (zp1VarMo2723f == null) {
                    iCompare = 1;
                } else {
                    iCompare = z ? e51Var.compare(zp1Var2, zp1VarMo2723f) : e51Var.compare(zp1VarMo2723f, zp1Var2);
                }
                if (zM4049Y && !rr1Var4.isEmpty() && iCompare >= 0) {
                    if (c0844so != null) {
                        c0844so.m7336a(new C0112cn(4, i51.m3971d(rr1Var4), c1067yo, i51.m3971d(rr1VarMo1768e)));
                    }
                    return i51Var.m3973q(c1067yo, rr1Var4);
                }
                if (c0844so != null) {
                    c0844so.m7336a(new C0112cn(1, i51.m3971d(rr1VarMo1768e), c1067yo, null));
                }
                i51 i51VarM3973q = i51Var.m3973q(c1067yo, jf0.f6169e);
                if (zp1VarMo2723f == null) {
                    return i51VarM3973q;
                }
                rr1 rr1Var5 = zp1VarMo2723f.f15692b;
                C1067yo c1067yo5 = zp1VarMo2723f.f15691a;
                if (!if2Var.m4049Y(zp1VarMo2723f)) {
                    return i51VarM3973q;
                }
                if (c0844so != null) {
                    c0844so.m7336a(new C0112cn(2, i51.m3971d(rr1Var5), c1067yo5, null));
                }
                return i51VarM3973q.m3973q(c1067yo5, rr1Var5);
            }
            if (!rr1Var4.isEmpty() && zM4049Y) {
                if ((z ? e51Var.compare(zp1Var2, zp1Var) : e51Var.compare(zp1Var, zp1Var2)) >= 0) {
                    if (c0844so != null) {
                        c0844so.m7336a(new C0112cn(1, i51.m3971d(zp1Var.f15692b), zp1Var.f15691a, null));
                        c0844so.m7336a(new C0112cn(2, i51.m3971d(rr1Var4), c1067yo, null));
                    }
                    return i51Var.m3973q(c1067yo, rr1Var4).m3973q(zp1Var.f15691a, jf0.f6169e);
                }
            }
        }
        return i51Var;
    }

    public /* synthetic */ C0497jj() {
        this.f6217a = 3;
    }

    public C0497jj(SideSheetBehavior sideSheetBehavior) {
        this.f6217a = 2;
        this.f6221e = sideSheetBehavior;
        this.f6220d = new kg2(this, 1);
    }

    public C0497jj(BottomSheetBehavior bottomSheetBehavior) {
        this.f6217a = 0;
        this.f6221e = bottomSheetBehavior;
        this.f6220d = new RunnableC0479j1(this, 4);
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: b */
    public i51 mo4052b(i51 i51Var, rr1 rr1Var) {
        return i51Var;
    }
}
