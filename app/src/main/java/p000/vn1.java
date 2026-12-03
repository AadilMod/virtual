package p000;

import android.os.Bundle;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class vn1 {

    /* JADX INFO: renamed from: h */
    public static final HashMap f13466h;

    /* JADX INFO: renamed from: i */
    public static final HashMap f13467i;

    /* JADX INFO: renamed from: a */
    public final ij1 f13468a;

    /* JADX INFO: renamed from: b */
    public final hm0 f13469b;

    /* JADX INFO: renamed from: c */
    public final mn0 f13470c;

    /* JADX INFO: renamed from: d */
    public final no2 f13471d;

    /* JADX INFO: renamed from: e */
    public final j12 f13472e;

    /* JADX INFO: renamed from: f */
    public final t80 f13473f;

    /* JADX INFO: renamed from: g */
    public final Executor f13474g;

    static {
        HashMap map = new HashMap();
        f13466h = map;
        HashMap map2 = new HashMap();
        f13467i = map2;
        map.put(fn0.f4063a, f72.UNSPECIFIED_RENDER_ERROR);
        map.put(fn0.f4064b, f72.IMAGE_FETCH_ERROR);
        map.put(fn0.f4065c, f72.IMAGE_DISPLAY_ERROR);
        map.put(fn0.f4066d, f72.IMAGE_UNSUPPORTED_FORMAT);
        map2.put(en0.f3577b, da0.AUTO);
        map2.put(en0.f3578c, da0.CLICK);
        map2.put(en0.f3579d, da0.SWIPE);
        map2.put(en0.f3576a, da0.UNKNOWN_DISMISS_TYPE);
    }

    public vn1(ij1 ij1Var, j12 j12Var, hm0 hm0Var, mn0 mn0Var, no2 no2Var, t80 t80Var, Executor executor) {
        this.f13468a = ij1Var;
        this.f13472e = j12Var;
        this.f13469b = hm0Var;
        this.f13470c = mn0Var;
        this.f13471d = no2Var;
        this.f13473f = t80Var;
        this.f13474g = executor;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8019b(C1045y2 c1045y2) {
        String str;
        return (c1045y2 == null || (str = c1045y2.f14686a) == null || str.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final C0729pl m8020a(l41 l41Var, String str) {
        C0729pl c0729plM6782B = C0767ql.m6782B();
        c0729plM6782B.m3527d();
        C0767ql.m6788y((C0767ql) c0729plM6782B.f4710b);
        hm0 hm0Var = this.f13469b;
        hm0Var.m3763b();
        vn0 vn0Var = hm0Var.f5068c;
        String str2 = vn0Var.f13462e;
        c0729plM6782B.m3527d();
        C0767ql.m6787x((C0767ql) c0729plM6782B.f4710b, str2);
        String str3 = l41Var.f7060b.f14482b;
        c0729plM6782B.m3527d();
        C0767ql.m6789z((C0767ql) c0729plM6782B.f4710b, str3);
        C0652nq c0652nqM6560v = C0734pq.m6560v();
        hm0Var.m3763b();
        String str4 = vn0Var.f13459b;
        c0652nqM6560v.m3527d();
        C0734pq.m6558t((C0734pq) c0652nqM6560v.f4710b, str4);
        c0652nqM6560v.m3527d();
        C0734pq.m6559u((C0734pq) c0652nqM6560v.f4710b, str);
        c0729plM6782B.m3527d();
        C0767ql.m6781A((C0767ql) c0729plM6782B.f4710b, (C0734pq) c0652nqM6560v.m3525b());
        this.f13471d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c0729plM6782B.m3527d();
        C0767ql.m6783t((C0767ql) c0729plM6782B.f4710b, jCurrentTimeMillis);
        return c0729plM6782B;
    }

    /* JADX INFO: renamed from: c */
    public final void m8021c(l41 l41Var, String str, boolean z) {
        C1027xl c1027xl = l41Var.f7060b;
        String str2 = c1027xl.f14482b;
        String str3 = c1027xl.f14483c;
        Bundle bundle = new Bundle();
        bundle.putString("_nmid", str2);
        bundle.putString("_nmn", str3);
        try {
            this.f13471d.getClass();
            bundle.putInt("_ndt", (int) (System.currentTimeMillis() / 1000));
        } catch (NumberFormatException e) {
            zx0.m9302s("Error while parsing use_device_time in FIAM event: " + e.getMessage());
        }
        bundle.toString();
        zx0.m9300q();
        j12 j12Var = this.f13472e;
        if (j12Var == null) {
            zx0.m9302s("Unable to log event: analytics library is missing");
            return;
        }
        j12Var.m4330a();
        if (z) {
            j12Var.m4332c();
        }
    }
}
