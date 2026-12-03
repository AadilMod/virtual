package p000;

import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class xa3 implements fc3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14312a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sy2 f14313b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ z42 f14314c;

    public xa3(z42 z42Var, sy2 sy2Var, int i) {
        this.f14312a = i;
        switch (i) {
            case 1:
                this.f14313b = sy2Var;
                this.f14314c = z42Var;
                break;
            case 2:
                this.f14313b = sy2Var;
                Objects.requireNonNull(z42Var);
                this.f14314c = z42Var;
                break;
            case 3:
                this.f14313b = sy2Var;
                Objects.requireNonNull(z42Var);
                this.f14314c = z42Var;
                break;
            default:
                this.f14313b = sy2Var;
                Objects.requireNonNull(z42Var);
                this.f14314c = z42Var;
                break;
        }
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: l */
    public final void mo821l(cc3 cc3Var) {
        switch (this.f14312a) {
            case 0:
                xc3 xc3Var = (xc3) cc3Var;
                boolean zIsEmpty = TextUtils.isEmpty(xc3Var.f14347e);
                sy2 sy2Var = this.f14313b;
                if (!zIsEmpty) {
                    sy2Var.mo6939c(new sy2(xc3Var.f14347e, xc3Var.f14346d, (wh3) null));
                } else {
                    this.f14314c.m9067r(new pc3(xc3Var.f14344b, xc3Var.f14343a, Long.valueOf(xc3Var.f14345c)), null, null, Boolean.FALSE, null, sy2Var, this);
                }
                break;
            case 1:
                lc3 lc3Var = (lc3) cc3Var;
                boolean zIsEmpty2 = TextUtils.isEmpty(lc3Var.f7186f);
                sy2 sy2Var2 = this.f14313b;
                if (!zIsEmpty2) {
                    sy2Var2.mo6939c(new sy2(lc3Var.f7186f, lc3Var.f7185e, (wh3) null));
                } else {
                    this.f14314c.m9067r(new pc3(lc3Var.f7182b, lc3Var.f7181a, Long.valueOf(lc3Var.f7184d)), null, null, Boolean.valueOf(lc3Var.f7183c), null, sy2Var2, this);
                }
                break;
            case 2:
                zc3 zc3Var = (zc3) cc3Var;
                this.f14314c.m9067r(new pc3(zc3Var.f15390b, zc3Var.f15389a, Long.valueOf(zc3Var.f15391c)), null, null, Boolean.valueOf(zc3Var.f15392d), null, this.f14313b, this);
                break;
            default:
                wc3 wc3Var = (wc3) cc3Var;
                boolean zIsEmpty3 = TextUtils.isEmpty(wc3Var.f13837v);
                sy2 sy2Var3 = this.f14313b;
                if (!zIsEmpty3) {
                    sy2Var3.mo6939c(new sy2(wc3Var.f13837v, wc3Var.f13836u, wc3Var.m8232a()));
                } else {
                    z42.m9060x(this.f14314c, wc3Var, sy2Var3, this);
                }
                break;
        }
    }

    @Override // p000.fc3
    public final void zza(String str) {
        int i = this.f14312a;
        sy2 sy2Var = this.f14313b;
        switch (i) {
            case 0:
                sy2Var.zzh(mb1.m5288F(str));
                break;
            case 1:
                sy2Var.zzh(mb1.m5288F(str));
                break;
            case 2:
                sy2Var.zzh(mb1.m5288F(str));
                break;
            default:
                sy2Var.zzh(mb1.m5288F(str));
                break;
        }
    }
}
