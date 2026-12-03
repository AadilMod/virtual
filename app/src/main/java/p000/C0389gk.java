package p000;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: gk */
/* JADX INFO: loaded from: classes.dex */
public final class C0389gk implements m82 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4552a;

    /* JADX INFO: renamed from: b */
    public final ic0 f4553b;

    public /* synthetic */ C0389gk(ic0 ic0Var, int i) {
        this.f4552a = i;
        this.f4553b = ic0Var;
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: a */
    public final j82 mo3083a(Object obj, int i, int i2, xu1 xu1Var) {
        switch (this.f4552a) {
            case 0:
                ic0 ic0Var = this.f4553b;
                return ic0Var.m4004a(new o51((ByteBuffer) obj, ic0Var.f5471d, ic0Var.f5470c, 28), i, i2, xu1Var, ic0.f5466j);
            default:
                ic0 ic0Var2 = this.f4553b;
                return ic0Var2.m4004a(new s31((ParcelFileDescriptor) obj, ic0Var2.f5471d, ic0Var2.f5470c), i, i2, xu1Var, ic0.f5466j);
        }
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: b */
    public final boolean mo3084b(Object obj, xu1 xu1Var) {
        switch (this.f4552a) {
            case 0:
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
        }
    }
}
