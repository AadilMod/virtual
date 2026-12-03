package p000;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ii3 implements bc3 {

    /* JADX INFO: renamed from: c */
    public static final ii3 f5585c;

    /* JADX INFO: renamed from: d */
    public static final ii3 f5586d;

    /* JADX INFO: renamed from: e */
    public static final ii3 f5587e;

    /* JADX INFO: renamed from: f */
    public static final ii3 f5588f;

    /* JADX INFO: renamed from: m */
    public static final ii3 f5589m;

    /* JADX INFO: renamed from: n */
    public static final ii3 f5590n;

    /* JADX INFO: renamed from: o */
    public static final ii3 f5591o;

    /* JADX INFO: renamed from: p */
    public static final ii3 f5592p;

    /* JADX INFO: renamed from: q */
    public static final ii3 f5593q;

    /* JADX INFO: renamed from: r */
    public static final ii3 f5594r;

    /* JADX INFO: renamed from: s */
    public static final ii3 f5595s;

    /* JADX INFO: renamed from: t */
    public static final ii3 f5596t;

    /* JADX INFO: renamed from: u */
    public static final ii3 f5597u;

    /* JADX INFO: renamed from: v */
    public static final ii3 f5598v;

    /* JADX INFO: renamed from: w */
    public static final ii3 f5599w;

    /* JADX INFO: renamed from: x */
    public static final ii3 f5600x;

    /* JADX INFO: renamed from: y */
    public static final ii3 f5601y;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5602a;

    /* JADX INFO: renamed from: b */
    public final String f5603b;

    static {
        int i = 0;
        f5585c = new ii3("SHA1", i);
        f5586d = new ii3("SHA224", i);
        f5587e = new ii3("SHA256", i);
        f5588f = new ii3("SHA384", i);
        f5589m = new ii3("SHA512", i);
        int i2 = 1;
        f5590n = new ii3("TINK", i2);
        f5591o = new ii3("CRUNCHY", i2);
        f5592p = new ii3("NO_PREFIX", i2);
        int i3 = 2;
        f5593q = new ii3("TINK", i3);
        f5594r = new ii3("NO_PREFIX", i3);
        int i4 = 3;
        f5595s = new ii3("TINK", i4);
        f5596t = new ii3("CRUNCHY", i4);
        f5597u = new ii3("NO_PREFIX", i4);
        int i5 = 4;
        f5598v = new ii3("TINK", i5);
        f5599w = new ii3("CRUNCHY", i5);
        f5600x = new ii3("LEGACY", i5);
        f5601y = new ii3("NO_PREFIX", i5);
    }

    public ii3(String str) {
        this.f5602a = 6;
        do0.m2304g(str);
        this.f5603b = str;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m4108a() throws GeneralSecurityException {
        String str = this.f5603b;
        int iHashCode = str.hashCode();
        if (iHashCode != 984523022) {
            if (iHashCode != 984524074) {
                if (iHashCode == 984525777 && str.equals("HmacSha512")) {
                    return dn3.f3073h;
                }
            } else if (str.equals("HmacSha384")) {
                return dn3.f3072g;
            }
        } else if (str.equals("HmacSha256")) {
            return dn3.f3071f;
        }
        xv2.m8669l("Could not determine HPKE KDF ID");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m4109b(int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ja2 ja2Var = ja2.f6092o;
        List list = Collections.EMPTY_LIST;
        String str = this.f5603b;
        Mac mac = (Mac) ja2Var.m4424E(str);
        if (i > mac.getMacLength() * 255) {
            xv2.m8669l("size too large");
            return null;
        }
        byte[] bArr3 = new byte[i];
        mac.init(new SecretKeySpec(bArr, str));
        byte[] bArrDoFinal = new byte[0];
        int i2 = 1;
        int i3 = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update(bArr2);
            mac.update((byte) i2);
            bArrDoFinal = mac.doFinal();
            int length = bArrDoFinal.length;
            int i4 = i3 + length;
            if (i4 >= i) {
                System.arraycopy(bArrDoFinal, 0, bArr3, i3, i - i3);
                return bArr3;
            }
            System.arraycopy(bArrDoFinal, 0, bArr3, i3, length);
            i2++;
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: c */
    public byte[] m4110c(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        ja2 ja2Var = ja2.f6092o;
        List list = Collections.EMPTY_LIST;
        String str = this.f5603b;
        Mac mac = (Mac) ja2Var.m4424E(str);
        if (bArr2 == null || bArr2.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr2, str));
        }
        return mac.doFinal(bArr);
    }

    public String toString() {
        int i = this.f5602a;
        String str = this.f5603b;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return str;
            default:
                return super.toString();
        }
    }

    @Override // p000.bc3
    public String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("idToken", this.f5603b);
        return jSONObject.toString();
    }

    public /* synthetic */ ii3(String str, int i) {
        this.f5602a = i;
        this.f5603b = str;
    }
}
