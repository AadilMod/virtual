package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: rh */
/* JADX INFO: loaded from: classes.dex */
public final class C0800rh extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0800rh> CREATOR = new m73(5);

    /* JADX INFO: renamed from: a */
    public final boolean f11510a;

    /* JADX INFO: renamed from: b */
    public final String f11511b;

    /* JADX INFO: renamed from: c */
    public final String f11512c;

    /* JADX INFO: renamed from: d */
    public final boolean f11513d;

    /* JADX INFO: renamed from: e */
    public final String f11514e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f11515f;

    /* JADX INFO: renamed from: m */
    public final boolean f11516m;

    public C0800rh(boolean z, String str, String str2, boolean z2, String str3, ArrayList arrayList, boolean z3) {
        boolean z4 = true;
        if (z2 && z3) {
            z4 = false;
        }
        do0.m2301d("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z4);
        this.f11510a = z;
        if (z) {
            do0.m2307j(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.f11511b = str;
        this.f11512c = str2;
        this.f11513d = z2;
        ArrayList arrayList2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2);
        }
        this.f11515f = arrayList2;
        this.f11514e = str3;
        this.f11516m = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0800rh)) {
            return false;
        }
        C0800rh c0800rh = (C0800rh) obj;
        return this.f11510a == c0800rh.f11510a && gf2.m3360n(this.f11511b, c0800rh.f11511b) && gf2.m3360n(this.f11512c, c0800rh.f11512c) && this.f11513d == c0800rh.f11513d && gf2.m3360n(this.f11514e, c0800rh.f11514e) && gf2.m3360n(this.f11515f, c0800rh.f11515f) && this.f11516m == c0800rh.f11516m;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f11510a), this.f11511b, this.f11512c, Boolean.valueOf(this.f11513d), this.f11514e, this.f11515f, Boolean.valueOf(this.f11516m)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f11510a ? 1 : 0);
        f40.m2904I(parcel, 2, this.f11511b, false);
        f40.m2904I(parcel, 3, this.f11512c, false);
        f40.m2915V(parcel, 4, 4);
        parcel.writeInt(this.f11513d ? 1 : 0);
        f40.m2904I(parcel, 5, this.f11514e, false);
        f40.m2905K(parcel, 6, this.f11515f);
        f40.m2915V(parcel, 7, 4);
        parcel.writeInt(this.f11516m ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
