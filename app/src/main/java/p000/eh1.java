package p000;

import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public class eh1 implements pe1, bn1, hf2, zi0, fo1, my2, sr1, wy1, pa3, yo3, to3, ro3 {

    /* JADX INFO: renamed from: b */
    public static eh1 f3499b;

    /* JADX INFO: renamed from: c */
    public static eh1 f3500c;

    /* JADX INFO: renamed from: d */
    public static eh1 f3501d;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3502a;

    public /* synthetic */ eh1(int i) {
        this.f3502a = i;
    }

    /* JADX INFO: renamed from: a */
    public static du1 m2720a(int i) {
        return new du1(new C0802rj(), Math.min(1048576, ((i + 8191) / 8192) * 8192));
    }

    @Override // p000.ro3
    /* JADX INFO: renamed from: b */
    public hg3 mo2721b(za3 za3Var) {
        switch (this.f3502a) {
            case 28:
                return cy0.m2070L(za3Var);
            default:
                return dy0.m2447F(za3Var);
        }
    }

    @Override // p000.yo3
    /* JADX INFO: renamed from: c */
    public Object mo1127c(ye3 ye3Var) {
        switch (this.f3502a) {
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                return ha3.m3671c((ni3) ye3Var);
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                ik3 ik3Var = (ik3) ye3Var;
                return new el3(((sa3) ik3Var.f5640j.f15249a).m7231b(), ik3Var.f5641k, ik3Var.f5639i.f7327b);
            case 23:
                return oa3.m5830c((fi3) ye3Var);
            case 24:
                return gl3.m3421c((ti3) ye3Var);
            default:
                ik3 ik3Var2 = (ik3) ye3Var;
                return new el3(((sa3) ik3Var2.f5640j.f15249a).m7231b(), ik3Var2.f5641k, ik3Var2.f5639i.f7327b);
        }
    }

    @Override // p000.bn1
    /* JADX INFO: renamed from: d */
    public String mo1116d(Object obj) {
        return (String) obj;
    }

    @Override // p000.zi0
    /* JADX INFO: renamed from: e */
    public Object mo2722e() {
        try {
            return new ec2(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e) {
            qm0.m6797h(e);
            return null;
        }
    }

    @Override // p000.sr1
    /* JADX INFO: renamed from: f */
    public zp1 mo2723f(e51 e51Var, zp1 zp1Var, boolean z) {
        return null;
    }

    @Override // p000.pa3
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ Object mo2257g(String str, Provider provider) {
        switch (this.f3502a) {
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            default:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    @Override // p000.hf2
    /* JADX INFO: renamed from: h */
    public boolean mo165h(Object obj) {
        ((wp1) obj).getClass();
        return true;
    }

    @Override // p000.hf2
    /* JADX INFO: renamed from: i */
    public int mo166i(Object obj) {
        ((wp1) obj).getClass();
        return 5;
    }

    @Override // p000.my2
    /* JADX INFO: renamed from: j */
    public void mo2258j(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // p000.to3
    /* JADX INFO: renamed from: k */
    public za3 mo2724k(hg3 hg3Var) throws GeneralSecurityException {
        pg3 pg3Var;
        switch (this.f3502a) {
            case 25:
                qj3 qj3Var = (qj3) hg3Var;
                pg3 pg3VarM8984y = yx0.m8984y(qj3Var.f11028b);
                o93 o93VarM6434u = p93.m6434u();
                String str = qj3Var.f11027a;
                o93VarM6434u.m5854c();
                p93.m6437y((p93) o93VarM6434u.f8956b, str);
                return za3.m9098b("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((p93) o93VarM6434u.m5853b()).m1022d(), pg3VarM8984y);
            default:
                vj3 vj3Var = (vj3) hg3Var;
                ii3 ii3Var = vj3Var.f13398a;
                if (ii3.f5593q == ii3Var) {
                    pg3Var = pg3.f10317c;
                } else {
                    if (ii3.f5594r != ii3Var) {
                        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ii3Var)));
                    }
                    pg3Var = pg3.f10319e;
                }
                return za3.m9098b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zx0.m9287I(vj3Var).m1022d(), pg3Var);
        }
    }

    @Override // p000.wy1
    /* JADX INFO: renamed from: l */
    public boolean mo2725l(Object obj) {
        ((zv2) obj).getClass();
        return true;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo2726m(CharSequence charSequence) {
        return false;
    }

    @Override // p000.my2
    /* JADX INFO: renamed from: n */
    public void mo2261n(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new uk2(if2Var.m4066j(Uri.class, ParcelFileDescriptor.class), 0);
    }

    @Override // p000.bn1
    /* JADX INFO: renamed from: y */
    public Object mo1117y(String str) {
        return str;
    }
}
