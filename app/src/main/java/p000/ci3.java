package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class ci3 {

    /* JADX INFO: renamed from: a */
    public static final x83 f1710a = m1402c(16);

    /* JADX INFO: renamed from: b */
    public static final x83 f1711b = m1402c(32);

    /* JADX INFO: renamed from: c */
    public static final x83 f1712c;

    static {
        m1401b(16);
        m1401b(32);
        f1712c = m1400a(16, 16);
        m1400a(32, 32);
        w83 w83VarM8486u = x83.m8486u();
        xo3 xo3Var = fj3.f4008a;
        w83VarM8486u.m8194d("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        w83VarM8486u.m8196f(3);
        w83 w83VarM8486u2 = x83.m8486u();
        xo3 xo3Var2 = ok3.f9116a;
        w83VarM8486u2.m8194d("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        w83VarM8486u2.m8196f(3);
    }

    /* JADX INFO: renamed from: a */
    public static x83 m1400a(int i, int i2) {
        sq3 sq3VarM7580v = tq3.m7580v();
        uq3 uq3VarM8030v = vq3.m8030v();
        uq3VarM8030v.m5854c();
        ((vq3) uq3VarM8030v.f8956b).zzd = 16;
        vq3 vq3Var = (vq3) uq3VarM8030v.m5853b();
        sq3VarM7580v.m5854c();
        tq3.m7583z((tq3) sq3VarM7580v.f8956b, vq3Var);
        sq3VarM7580v.m5854c();
        ((tq3) sq3VarM7580v.f8956b).zzf = i;
        tq3 tq3Var = (tq3) sq3VarM7580v.m5853b();
        ns3 ns3VarM6335w = os3.m6335w();
        ps3 ps3VarM3987w = i83.m3987w();
        ps3VarM3987w.m5854c();
        i83.m3989y((i83) ps3VarM3987w.f8956b, ks3.SHA256);
        ps3VarM3987w.m5854c();
        ((i83) ps3VarM3987w.f8956b).zze = i2;
        i83 i83Var = (i83) ps3VarM3987w.m5853b();
        ns3VarM6335w.m5854c();
        os3.m6334B((os3) ns3VarM6335w.f8956b, i83Var);
        ns3VarM6335w.m5854c();
        ((os3) ns3VarM6335w.f8956b).zzf = 32;
        os3 os3Var = (os3) ns3VarM6335w.m5853b();
        oq3 oq3VarM6563u = pq3.m6563u();
        oq3VarM6563u.m5854c();
        pq3.m6565y((pq3) oq3VarM6563u.f8956b, tq3Var);
        oq3VarM6563u.m5854c();
        pq3.m6566z((pq3) oq3VarM6563u.f8956b, os3Var);
        pq3 pq3Var = (pq3) oq3VarM6563u.m5853b();
        w83 w83VarM8486u = x83.m8486u();
        w83VarM8486u.m8195e(pq3Var.m1022d());
        xo3 xo3Var = hi3.f4995a;
        w83VarM8486u.m8194d("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        w83VarM8486u.m8196f(3);
        return (x83) w83VarM8486u.m5853b();
    }

    /* JADX INFO: renamed from: b */
    public static void m1401b(int i) {
        yq3 yq3VarM9230v = zq3.m9230v();
        yq3VarM9230v.m5854c();
        ((zq3) yq3VarM9230v.f8956b).zzf = i;
        ar3 ar3VarM1159v = br3.m1159v();
        ar3VarM1159v.m5854c();
        ((br3) ar3VarM1159v.f8956b).zzd = 16;
        br3 br3Var = (br3) ar3VarM1159v.m5853b();
        yq3VarM9230v.m5854c();
        zq3.m9233z((zq3) yq3VarM9230v.f8956b, br3Var);
        zq3 zq3Var = (zq3) yq3VarM9230v.m5853b();
        w83 w83VarM8486u = x83.m8486u();
        w83VarM8486u.m8195e(zq3Var.m1022d());
        xo3 xo3Var = oi3.f9045a;
        w83VarM8486u.m8194d("type.googleapis.com/google.crypto.tink.AesEaxKey");
        w83VarM8486u.m8196f(3);
    }

    /* JADX INFO: renamed from: c */
    public static x83 m1402c(int i) {
        hr3 hr3VarM4196w = ir3.m4196w();
        hr3VarM4196w.m5854c();
        ((ir3) hr3VarM4196w.f8956b).zzd = i;
        ir3 ir3Var = (ir3) hr3VarM4196w.m5853b();
        w83 w83VarM8486u = x83.m8486u();
        w83VarM8486u.m8195e(ir3Var.m1022d());
        xo3 xo3Var = ri3.f11558a;
        w83VarM8486u.m8194d("type.googleapis.com/google.crypto.tink.AesGcmKey");
        w83VarM8486u.m8196f(3);
        return (x83) w83VarM8486u.m5853b();
    }
}
