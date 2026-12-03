package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hp3 extends vf3 {
    public static final Parcelable.Creator<hp3> CREATOR = new in3(4);

    /* JADX INFO: renamed from: m */
    public static final HashMap f5131m;

    /* JADX INFO: renamed from: a */
    public final HashSet f5132a;

    /* JADX INFO: renamed from: b */
    public final int f5133b;

    /* JADX INFO: renamed from: c */
    public final zp3 f5134c;

    /* JADX INFO: renamed from: d */
    public final String f5135d;

    /* JADX INFO: renamed from: e */
    public final String f5136e;

    /* JADX INFO: renamed from: f */
    public final String f5137f;

    static {
        HashMap map = new HashMap();
        f5131m = map;
        map.put("authenticatorInfo", new ij0(11, false, 11, false, "authenticatorInfo", 2, zp3.class));
        map.put("signature", new ij0(7, false, 7, false, "signature", 3, null));
        map.put("package", new ij0(7, false, 7, false, "package", 4, null));
    }

    public hp3(HashSet hashSet, int i, zp3 zp3Var, String str, String str2, String str3) {
        this.f5132a = hashSet;
        this.f5133b = i;
        this.f5134c = zp3Var;
        this.f5135d = str;
        this.f5136e = str2;
        this.f5137f = str3;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map mo3041a() {
        return f5131m;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: b */
    public final Object mo3820b(ij0 ij0Var) {
        int i = ij0Var.f5615m;
        if (i == 1) {
            return Integer.valueOf(this.f5133b);
        }
        if (i == 2) {
            return this.f5134c;
        }
        if (i == 3) {
            return this.f5135d;
        }
        if (i == 4) {
            return this.f5136e;
        }
        C0933v1.m7860g(hl0.m3740e(i, "Unknown SafeParcelable id="));
        return null;
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: d */
    public final boolean mo3821d(ij0 ij0Var) {
        return this.f5132a.contains(Integer.valueOf(ij0Var.f5615m));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        HashSet hashSet = this.f5132a;
        if (hashSet.contains(1)) {
            f40.m2915V(parcel, 1, 4);
            parcel.writeInt(this.f5133b);
        }
        if (hashSet.contains(2)) {
            f40.m2903H(parcel, 2, this.f5134c, i, true);
        }
        if (hashSet.contains(3)) {
            f40.m2904I(parcel, 3, this.f5135d, true);
        }
        if (hashSet.contains(4)) {
            f40.m2904I(parcel, 4, this.f5136e, true);
        }
        if (hashSet.contains(5)) {
            f40.m2904I(parcel, 5, this.f5137f, true);
        }
        f40.m2926d0(parcel, iM2916W);
    }
}
