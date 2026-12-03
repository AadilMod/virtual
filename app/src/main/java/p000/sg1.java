package p000;

import android.content.res.AssetFileDescriptor;
import android.graphics.Path;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class sg1 implements sn1, ng2, pe1, xz1, b00, fo1, SuccessContinuation, pa3, ep3, yo3, zn3, to3 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ sg1 f11960b = new sg1(18);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11961a;

    public /* synthetic */ sg1(int i) {
        this.f11961a = i;
    }

    /* JADX INFO: renamed from: a */
    public static Path m7285a(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    /* JADX INFO: renamed from: l */
    public static final CharSequence m7286l(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: b */
    public void mo2754b(Object obj) {
        ((ExecutorService) ((Executor) obj)).shutdown();
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public Object mo1127c(ye3 ye3Var) throws GeneralSecurityException {
        switch (this.f11961a) {
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                mk3 mk3Var = (mk3) ye3Var;
                sa3 sa3Var = mk3Var.f7893k;
                z42 z42Var = mk3Var.f7892j;
                try {
                    yk3.m8876c();
                    return new fl3(((sa3) z42Var.f15249a).m7231b(), sa3Var.m7231b(), yk3.m8876c().getProvider());
                } catch (GeneralSecurityException unused) {
                    return new ia3(2, ((sa3) z42Var.f15249a).m7231b(), sa3Var.m7231b());
                }
            case 23:
                ry0 ry0Var = ((fo3) ye3Var).f4083i;
                if (((mg3) ry0Var.f11744d) != mg3.f7773d) {
                    mg3 mg3Var = mg3.f7774e;
                }
                return new ia3((ve3) xn3.f14524d.m8617a(ve3.class, (String) ry0Var.f11742b).m2339a((hd3) ry0Var.f11743c), f40.m2914U((pg3) ry0Var.f11745e, (Integer) ry0Var.f11746f).m7231b());
            case 24:
                qi3 qi3Var = (qi3) ye3Var;
                return new ia3(((sa3) qi3Var.f10995j.f15249a).m7231b(), qi3Var.f10996k);
            default:
                tj3 tj3Var = (tj3) ye3Var;
                do3 do3Var = nj3.f8508a;
                vj3 vj3Var = tj3Var.f12420i;
                String str = vj3Var.f13399b;
                di3 di3Var = vj3Var.f13401d;
                sf3.m7277a(str);
                pn3 pn3VarM6829a = qn3.m6829a(str);
                byte[] bArr = lj3.f7309d;
                try {
                    byte[] bArrM8696z = xx0.m8696z(di3Var, do0.f3088n);
                    md3 md3Var = md3.f7734a;
                    int i = dd3.f2952a;
                    return new ia3(new lj3(x83.m8489x(bArrM8696z, md3.f7734a), pn3VarM6829a), tj3Var.f12421j.m7231b());
                } catch (vd3 e) {
                    throw new GeneralSecurityException(e);
                }
        }
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: e */
    public Object mo5624e() {
        return Executors.newCachedThreadPool(x01.m8425d("grpc-okhttp-%d"));
    }

    @Override // p000.zn3
    /* JADX INFO: renamed from: f */
    public ye3 mo2256f(ry0 ry0Var) throws GeneralSecurityException {
        gf3 gf3Var;
        int i = this.f11961a;
        pg3 pg3Var = pg3.f10319e;
        pg3 pg3Var2 = pg3.f10317c;
        switch (i) {
            case 26:
                if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    pt1.m6581o("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    hd3 hd3Var = (hd3) ry0Var.f11743c;
                    md3 md3Var = md3.f7734a;
                    int i2 = dd3.f2952a;
                    n93 n93VarM5579w = n93.m5579w(hd3Var, md3.f7734a);
                    if (n93VarM5579w.m5581u() != 0) {
                        throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got ".concat(String.valueOf(n93VarM5579w)));
                    }
                    String strM6438x = n93VarM5579w.m5582x().m6438x();
                    pg3 pg3Var3 = (pg3) ry0Var.f11745e;
                    if (pg3Var3 == pg3Var2) {
                        gf3Var = gf3.f4479o;
                    } else {
                        if (pg3Var3 != pg3Var) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var3)));
                        }
                        gf3Var = gf3.f4480p;
                    }
                    return oj3.m5883P(new qj3(strM6438x, gf3Var), (Integer) ry0Var.f11746f);
                } catch (vd3 e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
                }
            default:
                if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    pt1.m6581o("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    hd3 hd3Var2 = (hd3) ry0Var.f11743c;
                    md3 md3Var2 = md3.f7734a;
                    int i3 = dd3.f2952a;
                    r93 r93VarM6930w = r93.m6930w(hd3Var2, md3.f7734a);
                    if (r93VarM6930w.m6932u() != 0) {
                        throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got ".concat(String.valueOf(r93VarM6930w)));
                    }
                    t93 t93VarM6933x = r93VarM6930w.m6933x();
                    pg3 pg3Var4 = (pg3) ry0Var.f11745e;
                    if (pg3Var4 == pg3Var2) {
                        pg3Var = pg3Var2;
                    } else if (pg3Var4 != pg3Var) {
                        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var4)));
                    }
                    return tj3.m7547P(zx0.m9286H(t93VarM6933x, pg3Var), (Integer) ry0Var.f11746f);
                } catch (vd3 e2) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e2);
                }
        }
    }

    @Override // p000.pa3
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ Object mo2257g(String str, Provider provider) {
        return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
    }

    @Override // p000.ep3
    /* JADX INFO: renamed from: h */
    public Object mo2787h(sy2 sy2Var, bp3 bp3Var) throws GeneralSecurityException {
        sa3 sa3VarM3116O;
        if (!jp3.m4562a(sy2Var)) {
            xv2.m8669l("keyset doesn't contain a valid primary key");
            return null;
        }
        r20 r20Var = new r20(2);
        for (int i = 0; i < ((List) sy2Var.f12165c).size(); i++) {
            mf3 mf3VarM7376B = sy2Var.m7376B(i);
            if (mf3VarM7376B.f7758b == gf3.f4473c) {
                ye3 ye3Var = mf3VarM7376B.f7757a;
                if (ye3Var instanceof bi3) {
                    sa3VarM3116O = ((bi3) ye3Var).mo1065O();
                } else {
                    if (!(ye3Var instanceof fo3)) {
                        throw new GeneralSecurityException(hl0.m3743h("Cannot get output prefix for key of class ", ye3Var.getClass().getName(), " with parameters ", String.valueOf(ye3Var.mo1801I())));
                    }
                    sa3VarM3116O = ((fo3) ye3Var).m3116O();
                }
                r20Var.m6888a(sa3VarM3116O, new cl3((ve3) bp3Var.m1148a(mf3VarM7376B), mf3VarM7376B.f7759c));
            }
        }
        sy2Var.m7397y();
        return new ia3(new cl3((ve3) bp3Var.m1148a(sy2Var.m7378D()), sy2Var.m7378D().f7759c), r20Var.m6889b());
    }

    @Override // p000.b00
    /* JADX INFO: renamed from: i */
    public void mo815i(Object obj) {
        ((C1105zp) obj).getClass();
    }

    @Override // p000.to3
    /* JADX INFO: renamed from: k */
    public za3 mo2724k(hg3 hg3Var) {
        switch (this.f11961a) {
            case 28:
                return cy0.m2068J((ki3) hg3Var);
            default:
                return dy0.m2443B((pi3) hg3Var);
        }
    }

    @Override // p000.xz1
    /* JADX INFO: renamed from: m */
    public void mo2260m(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
    }

    @Override // p000.b00
    public /* bridge */ /* synthetic */ void onResult(Object obj) {
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        switch (this.f11961a) {
            case 11:
                return new uk2(if2Var.m4066j(Uri.class, AssetFileDescriptor.class), 0);
            default:
                return new uv2(if2Var.m4066j(ly0.class, InputStream.class));
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i = va2.f13229h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? Tasks.forResult(bundle) : Tasks.forResult(null);
    }
}
