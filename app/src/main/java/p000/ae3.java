package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ae3 implements fe3 {

    /* JADX INFO: renamed from: a */
    public final bd3 f226a;

    public ae3(bd3 bd3Var) {
        this.f226a = bd3Var;
    }

    @Override // p000.fe3
    /* JADX INFO: renamed from: a */
    public final void mo175a(Object obj, byte[] bArr, int i, int i2, C0379ga c0379ga) {
        qd3 qd3Var = (qd3) obj;
        if (qd3Var.zzc == ke3.f6753f) {
            qd3Var.zzc = ke3.m4738b();
        }
        throw li2.m5064e(obj);
    }

    @Override // p000.fe3
    /* JADX INFO: renamed from: b */
    public final void mo176b(Object obj, C0250cs c0250cs, md3 md3Var) {
        w11.m8124F(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.fe3
    /* JADX INFO: renamed from: c */
    public final boolean mo177c(qd3 qd3Var, qd3 qd3Var2) {
        return qd3Var.zzc.equals(qd3Var2.zzc);
    }

    @Override // p000.fe3
    /* JADX INFO: renamed from: d */
    public final int mo178d(qd3 qd3Var) {
        return qd3Var.zzc.hashCode();
    }

    @Override // p000.fe3
    /* JADX INFO: renamed from: e */
    public final void mo179e(Object obj, wz1 wz1Var) {
        throw li2.m5064e(obj);
    }

    @Override // p000.fe3
    /* JADX INFO: renamed from: f */
    public final int mo180f(qd3 qd3Var) {
        ke3 ke3Var = qd3Var.zzc;
        int i = ke3Var.f6757d;
        if (i != -1) {
            return i;
        }
        int iM5062c = 0;
        for (int i2 = 0; i2 < ke3Var.f6754a; i2++) {
            int i3 = ke3Var.f6755b[i2] >>> 3;
            hd3 hd3Var = (hd3) ke3Var.f6756c[i2];
            int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
            int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
            int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i3) * 9;
            int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
            int iMo2674q = hd3Var.mo2674q();
            int i4 = (352 - iNumberOfLeadingZeros) >>> 6;
            iM5062c += ((352 - iNumberOfLeadingZeros4) >>> 6) + (li2.m5062c(iMo2674q, 9, 352) >>> 6) + iMo2674q + ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + i4 + i4;
        }
        ke3Var.f6757d = iM5062c;
        return iM5062c;
    }

    @Override // p000.fe3
    public final qd3 zze() {
        bd3 bd3Var = this.f226a;
        if (bd3Var instanceof qd3) {
            return ((qd3) bd3Var).m6740s();
        }
        od3 od3Var = (od3) ((qd3) bd3Var).mo136p(5);
        boolean zM6738m = od3Var.f8956b.m6738m();
        qd3 qd3Var = od3Var.f8956b;
        if (!zM6738m) {
            return qd3Var;
        }
        qd3Var.getClass();
        be3.f1256b.m1030a(qd3Var.getClass()).zzf(qd3Var);
        qd3Var.m6736j();
        return od3Var.f8956b;
    }

    @Override // p000.fe3
    public final void zzf(Object obj) {
        ke3 ke3Var = ((qd3) obj).zzc;
        if (ke3Var.f6758e) {
            ke3Var.f6758e = false;
        }
        throw li2.m5064e(obj);
    }

    @Override // p000.fe3
    public final void zzg(Object obj, Object obj2) {
        f40.m2940n0(obj, obj2);
    }

    @Override // p000.fe3
    public final boolean zzl(Object obj) {
        throw li2.m5064e(obj);
    }
}
