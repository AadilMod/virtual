package p000;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: renamed from: u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0897u2 extends AbstractC0333f1 {
    public static final Parcelable.Creator<C0897u2> CREATOR = new ue3(7);

    /* JADX INFO: renamed from: a */
    public final int f12614a;

    /* JADX INFO: renamed from: b */
    public final int f12615b;

    /* JADX INFO: renamed from: c */
    public final String f12616c;

    /* JADX INFO: renamed from: d */
    public final Account f12617d;

    public C0897u2(int i, int i2, String str, Account account) {
        this.f12614a = i;
        this.f12615b = i2;
        this.f12616c = str;
        if (account != null || TextUtils.isEmpty(str)) {
            this.f12617d = account;
        } else {
            this.f12617d = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f12614a);
        f40.m2915V(parcel, 2, 4);
        parcel.writeInt(this.f12615b);
        f40.m2904I(parcel, 3, this.f12616c, false);
        f40.m2903H(parcel, 4, this.f12617d, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
