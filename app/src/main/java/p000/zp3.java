package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zp3 extends vf3 {
    public static final Parcelable.Creator<zp3> CREATOR = new in3(8);

    /* JADX INFO: renamed from: n */
    public static final HashMap f15694n;

    /* JADX INFO: renamed from: a */
    public final HashSet f15695a;

    /* JADX INFO: renamed from: b */
    public final int f15696b;

    /* JADX INFO: renamed from: c */
    public final String f15697c;

    /* JADX INFO: renamed from: d */
    public final int f15698d;

    /* JADX INFO: renamed from: e */
    public final byte[] f15699e;

    /* JADX INFO: renamed from: f */
    public final PendingIntent f15700f;

    /* JADX INFO: renamed from: m */
    public final u80 f15701m;

    static {
        HashMap map = new HashMap();
        f15694n = map;
        map.put("accountType", new ij0(7, false, 7, false, "accountType", 2, null));
        map.put("status", new ij0(0, false, 0, false, "status", 3, null));
        map.put("transferBytes", new ij0(8, false, 8, false, "transferBytes", 4, null));
    }

    public zp3(HashSet hashSet, int i, String str, int i2, byte[] bArr, PendingIntent pendingIntent, u80 u80Var) {
        this.f15695a = hashSet;
        this.f15696b = i;
        this.f15697c = str;
        this.f15698d = i2;
        this.f15699e = bArr;
        this.f15700f = pendingIntent;
        this.f15701m = u80Var;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map mo3041a() {
        return f15694n;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: b */
    public final Object mo3820b(ij0 ij0Var) {
        int i = ij0Var.f5615m;
        if (i == 1) {
            return Integer.valueOf(this.f15696b);
        }
        if (i == 2) {
            return this.f15697c;
        }
        if (i == 3) {
            return Integer.valueOf(this.f15698d);
        }
        if (i == 4) {
            return this.f15699e;
        }
        C0933v1.m7860g(hl0.m3740e(i, "Unknown SafeParcelable id="));
        return null;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: d */
    public final boolean mo3821d(ij0 ij0Var) {
        return this.f15695a.contains(Integer.valueOf(ij0Var.f5615m));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        HashSet hashSet = this.f15695a;
        if (hashSet.contains(1)) {
            f40.m2915V(parcel, 1, 4);
            parcel.writeInt(this.f15696b);
        }
        if (hashSet.contains(2)) {
            f40.m2904I(parcel, 2, this.f15697c, true);
        }
        if (hashSet.contains(3)) {
            f40.m2915V(parcel, 3, 4);
            parcel.writeInt(this.f15698d);
        }
        if (hashSet.contains(4)) {
            f40.m2900A(parcel, 4, this.f15699e, true);
        }
        if (hashSet.contains(5)) {
            f40.m2903H(parcel, 5, this.f15700f, i, true);
        }
        if (hashSet.contains(6)) {
            f40.m2903H(parcel, 6, this.f15701m, i, true);
        }
        f40.m2926d0(parcel, iM2916W);
    }
}
