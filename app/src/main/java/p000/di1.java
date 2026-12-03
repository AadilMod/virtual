package p000;

import android.content.Intent;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class di1 implements xz1, he2, en1, fo1, my2, rz2, Continuation, pa3, af3, yo3, bo3, zn3 {

    /* JADX INFO: renamed from: b */
    public static di1 f3009b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ di1 f3010c = new di1(17);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3011a;

    public /* synthetic */ di1(int i) {
        this.f3011a = i;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m2247i(hw1 hw1Var) {
        hw1 hw1Var2 = r82.f11405e;
        C0110cl c0110clM1424D = hw1Var.f5263a;
        int iM1426y = C0110cl.m1426y(c0110clM1424D, AbstractC0088c.f1506a);
        if (iM1426y == -1) {
            iM1426y = C0110cl.m1426y(hw1Var.f5263a, AbstractC0088c.f1507b);
        }
        if (iM1426y != -1) {
            c0110clM1424D = C0110cl.m1424D(c0110clM1424D, iM1426y + 1, 0, 2);
        } else if (hw1Var.m3906d() != null && c0110clM1424D.mo1437q() == 2) {
            c0110clM1424D = C0110cl.f1730d;
        }
        return !il2.m4148B(c0110clM1424D.m1432G(), ".class", true);
    }

    /* JADX INFO: renamed from: k */
    public static final void m2248k(int i, long j) {
        if (i < 0 || i >= 1000000000) {
            C0933v1.m7864k(hl0.m3740e(i, "Timestamp nanoseconds out of range: "));
        } else if (-62135596800L > j || j >= 253402300800L) {
            C0933v1.m7864k(ky2.m4902c("Timestamp seconds out of range: ", j));
        }
    }

    /* JADX INFO: renamed from: o */
    public static C1045y2 m2249o(nm1 nm1Var, pm1 pm1Var) {
        up2 up2Var;
        C0097c8 c0097c8M2250p = m2250p(nm1Var);
        if (!pm1Var.equals(pm1.m6506u())) {
            String strM6507t = !TextUtils.isEmpty(pm1Var.m6507t()) ? pm1Var.m6507t() : null;
            if (pm1Var.m6509w()) {
                um1 um1VarM6508v = pm1Var.m6508v();
                String strM7773v = !TextUtils.isEmpty(um1VarM6508v.m7773v()) ? um1VarM6508v.m7773v() : null;
                String strM7772u = !TextUtils.isEmpty(um1VarM6508v.m7772u()) ? um1VarM6508v.m7772u() : null;
                if (TextUtils.isEmpty(strM7772u)) {
                    pt1.m6581o("Text model must have a color");
                    return null;
                }
                up2Var = new up2(strM7773v, strM7772u);
            } else {
                up2Var = null;
            }
            if (TextUtils.isEmpty(strM6507t)) {
                pt1.m6581o("Button model must have a color");
                return null;
            }
            if (up2Var == null) {
                pt1.m6581o("Button model must have text");
                return null;
            }
            c0097c8M2250p.f1600c = new C0109ck(up2Var, strM6507t);
        }
        return new C1045y2((String) c0097c8M2250p.f1599b, (C0109ck) c0097c8M2250p.f1600c);
    }

    /* JADX INFO: renamed from: p */
    public static C0097c8 m2250p(nm1 nm1Var) {
        C0097c8 c0097c8 = new C0097c8(2, false);
        if (!TextUtils.isEmpty(nm1Var.m5648t())) {
            String strM5648t = nm1Var.m5648t();
            if (!TextUtils.isEmpty(strM5648t)) {
                c0097c8.f1599b = strM5648t;
            }
        }
        return c0097c8;
    }

    /* JADX INFO: renamed from: q */
    public static up2 m2251q(um1 um1Var) {
        String strM7772u = !TextUtils.isEmpty(um1Var.m7772u()) ? um1Var.m7772u() : null;
        String strM7773v = !TextUtils.isEmpty(um1Var.m7773v()) ? um1Var.m7773v() : null;
        if (!TextUtils.isEmpty(strM7772u)) {
            return new up2(strM7773v, strM7772u);
        }
        pt1.m6581o("Text model must have a color");
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static hw1 m2252r(String str) {
        str.getClass();
        C0110cl c0110cl = AbstractC0088c.f1506a;
        C0802rj c0802rj = new C0802rj();
        c0802rj.m7028Q(str);
        return AbstractC0088c.m1274d(c0802rj, false);
    }

    @Override // p000.rz2
    /* JADX INFO: renamed from: a */
    public oz2 mo1891a(Class cls) {
        return v41.m7888h(cls);
    }

    @Override // p000.rz2
    /* JADX INFO: renamed from: b */
    public oz2 mo2253b(Class cls, jp1 jp1Var) {
        return mo1891a(cls);
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public ry0 mo1127c(ye3 ye3Var) throws GeneralSecurityException {
        pg3 pg3Var;
        switch (this.f3011a) {
            case 25:
                oj3 oj3Var = (oj3) ye3Var;
                m93 m93VarM5578v = n93.m5578v();
                o93 o93VarM6434u = p93.m6434u();
                String str = oj3Var.f9104i.f11027a;
                o93VarM6434u.m5854c();
                p93.m6437y((p93) o93VarM6434u.f8956b, str);
                p93 p93Var = (p93) o93VarM6434u.m5853b();
                m93VarM5578v.m5854c();
                n93.m5580y((n93) m93VarM5578v.f8956b, p93Var);
                return ry0.m7144j("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((n93) m93VarM5578v.m5853b()).m1022d(), mg3.f7776m, yx0.m8984y(oj3Var.f9104i.f11028b), oj3Var.f9106k);
            default:
                tj3 tj3Var = (tj3) ye3Var;
                q93 q93VarM6929v = r93.m6929v();
                t93 t93VarM9287I = zx0.m9287I(tj3Var.f12420i);
                q93VarM6929v.m5854c();
                r93.m6931y((r93) q93VarM6929v.f8956b, t93VarM9287I);
                gd3 gd3VarM1022d = ((r93) q93VarM6929v.m5853b()).m1022d();
                mg3 mg3Var = mg3.f7776m;
                ii3 ii3Var = tj3Var.f12420i.f13398a;
                if (ii3.f5593q == ii3Var) {
                    pg3Var = pg3.f10317c;
                } else {
                    if (ii3.f5594r != ii3Var) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ii3Var)));
                    }
                    pg3Var = pg3.f10319e;
                }
                return ry0.m7144j("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", gd3VarM1022d, mg3Var, pg3Var, tj3Var.f12422k);
        }
    }

    @Override // p000.en1
    /* JADX INFO: renamed from: d */
    public byte[] mo2254d(Object obj) {
        return ((ak2) obj).f312a.f15588b;
    }

    @Override // p000.rz2
    /* JADX INFO: renamed from: e */
    public oz2 mo2255e(C0845sp c0845sp, jp1 jp1Var) {
        return mo2253b(dy0.m2458i(c0845sp), jp1Var);
    }

    @Override // p000.zn3
    /* JADX INFO: renamed from: f */
    public ye3 mo2256f(ry0 ry0Var) {
        switch (this.f3011a) {
            case 28:
                return cy0.m2069K(ry0Var);
            default:
                return dy0.m2445D(ry0Var);
        }
    }

    @Override // p000.pa3
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ Object mo2257g(String str, Provider provider) {
        return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
    }

    @Override // p000.af3
    /* JADX INFO: renamed from: h */
    public Object mo182h(sy2 sy2Var, Class cls) {
        throw null;
    }

    @Override // p000.my2
    /* JADX INFO: renamed from: j */
    public void mo2258j(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new ly2((ByteBuffer) obj));
    }

    @Override // p000.en1
    /* JADX INFO: renamed from: l */
    public Object mo2259l(byte[] bArr) {
        int i;
        byte b;
        char c = 0;
        if (bArr.length == 1 && bArr[0] == 48) {
            return ak2.f300e;
        }
        int length = bArr.length;
        if (length != 1) {
            if (length == 2 && (b = bArr[0]) >= 48 && b <= 57) {
                i = (b - 48) * 10;
                c = 1;
            }
            return ak2.f302g.m242h("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
        }
        i = 0;
        byte b2 = bArr[c];
        if (b2 >= 48 && b2 <= 57) {
            int i2 = (b2 - 48) + i;
            List list = ak2.f299d;
            if (i2 < list.size()) {
                return (ak2) list.get(i2);
            }
        }
        return ak2.f302g.m242h("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
    }

    @Override // p000.my2
    /* JADX INFO: renamed from: n */
    public void mo2261n(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(new ly2((ByteBuffer) obj));
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new uk2(if2Var.m4066j(ly0.class, InputStream.class), 1);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new C0922ur(intent);
        }
        return null;
    }

    @Override // p000.af3
    public Object zzb(Class cls) {
        if (cls.equals(rg3.class)) {
            return cls.cast(do0.f3087m);
        }
        if (!cls.equals(vg3.class) || ((AtomicBoolean) hl3.f5060a.f1076a).get()) {
            return null;
        }
        return cls.cast(new vg3(0));
    }

    @Override // p000.xz1
    /* JADX INFO: renamed from: m */
    public void mo2260m(int i, Object obj) {
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public Object mo1127c(ye3 ye3Var) throws GeneralSecurityException {
        switch (this.f3011a) {
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                return oa3.m5830c((fi3) ye3Var);
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                ti3 ti3Var = (ti3) ye3Var;
                if (xk1.m8579O(1)) {
                    return gl3.m3421c(ti3Var);
                }
                xv2.m8669l("Cannot use AesGcmSiv in FIPS mode");
                return null;
            case 23:
                return ha3.m3671c((ni3) ye3Var);
            case 24:
                oj3 oj3Var = (oj3) ye3Var;
                xo3 xo3Var = kj3.f6809a;
                qj3 qj3Var = oj3Var.f9104i;
                sf3.m7277a(qj3Var.f11027a);
                return new ia3(qn3.m6829a(qj3Var.f11027a), oj3Var.f9105j.m7231b());
            default:
                mk3 mk3Var = (mk3) ye3Var;
                sa3 sa3Var = mk3Var.f7893k;
                z42 z42Var = mk3Var.f7892j;
                xo3 xo3Var2 = ok3.f9116a;
                try {
                    yk3.m8876c();
                    return new fl3(((sa3) z42Var.f15249a).m7231b(), sa3Var.m7231b(), yk3.m8876c().getProvider());
                } catch (GeneralSecurityException unused) {
                    return new ia3(2, ((sa3) z42Var.f15249a).m7231b(), sa3Var.m7231b());
                }
        }
    }
}
