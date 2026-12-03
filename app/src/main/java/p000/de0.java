package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class de0 extends AbstractC0527kc {
    public static final Parcelable.Creator<de0> CREATOR = new ue3(19);

    /* JADX INFO: renamed from: a */
    public final String f2958a;

    /* JADX INFO: renamed from: b */
    public final String f2959b;

    /* JADX INFO: renamed from: c */
    public final String f2960c;

    /* JADX INFO: renamed from: d */
    public String f2961d;

    /* JADX INFO: renamed from: e */
    public boolean f2962e;

    public de0(String str, String str2, String str3, String str4, boolean z) {
        do0.m2304g(str);
        this.f2958a = str;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            pt1.m6581o("Cannot create an EmailAuthCredential without a password or emailLink.");
            throw null;
        }
        this.f2959b = str2;
        this.f2960c = str3;
        this.f2961d = str4;
        this.f2962e = z;
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: c */
    public final String mo1267c() {
        return "password";
    }

    @Override // p000.AbstractC0527kc
    /* JADX INFO: renamed from: d */
    public final AbstractC0527kc mo1268d() {
        return new de0(this.f2958a, this.f2959b, this.f2960c, this.f2961d, this.f2962e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2904I(parcel, 1, this.f2958a, false);
        f40.m2904I(parcel, 2, this.f2959b, false);
        f40.m2904I(parcel, 3, this.f2960c, false);
        f40.m2904I(parcel, 4, this.f2961d, false);
        boolean z = this.f2962e;
        f40.m2915V(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        f40.m2926d0(parcel, iM2916W);
    }
}
