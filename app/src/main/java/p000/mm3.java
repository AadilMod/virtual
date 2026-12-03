package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class mm3 {

    /* JADX INFO: renamed from: a */
    public static final x83 f7926a;

    static {
        byte[] bArr = new byte[0];
        x83 x83Var = ci3.f1710a;
        ur3 ur3Var = ur3.UNCOMPRESSED;
        f7926a = m5385a(ur3Var, x83Var, 3, bArr);
        m5385a(ur3.COMPRESSED, x83Var, 5, bArr);
        m5385a(ur3Var, ci3.f1712c, 3, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static x83 m5385a(ur3 ur3Var, x83 x83Var, int i, byte[] bArr) {
        xr3 xr3VarM8936u = yr3.m8936u();
        fs3 fs3VarM3508u = gs3.m3508u();
        fs3VarM3508u.m5854c();
        gs3.m3510z((gs3) fs3VarM3508u.f8956b, hs3.NIST_P256);
        fs3VarM3508u.m5854c();
        gs3.m3506A((gs3) fs3VarM3508u.f8956b, ks3.SHA256);
        gd3 gd3VarM3685y = hd3.m3685y(bArr, 0, 0);
        fs3VarM3508u.m5854c();
        gs3.m3507B((gs3) fs3VarM3508u.f8956b, gd3VarM3685y);
        gs3 gs3Var = (gs3) fs3VarM3508u.m5853b();
        vr3 vr3VarM8318u = wr3.m8318u();
        vr3VarM8318u.m5854c();
        wr3.m8320x((wr3) vr3VarM8318u.f8956b, x83Var);
        wr3 wr3Var = (wr3) vr3VarM8318u.m5853b();
        zr3 zr3VarM660w = as3.m660w();
        zr3VarM660w.m5854c();
        as3.m659B((as3) zr3VarM660w.f8956b, gs3Var);
        zr3VarM660w.m5854c();
        as3.m662z((as3) zr3VarM660w.f8956b, wr3Var);
        zr3VarM660w.m5854c();
        as3.m658A((as3) zr3VarM660w.f8956b, ur3Var);
        as3 as3Var = (as3) zr3VarM660w.m5853b();
        xr3VarM8936u.m5854c();
        yr3.m8938x((yr3) xr3VarM8936u.f8956b, as3Var);
        yr3 yr3Var = (yr3) xr3VarM8936u.m5853b();
        w83 w83VarM8486u = x83.m8486u();
        xo3 xo3Var = rl3.f11590a;
        w83VarM8486u.m8194d("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        w83VarM8486u.m8196f(i);
        w83VarM8486u.m8195e(yr3Var.m1022d());
        return (x83) w83VarM8486u.m5853b();
    }
}
