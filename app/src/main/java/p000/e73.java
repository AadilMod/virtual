package p000;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes.dex */
public final class e73 extends AbstractC0333f1 {
    public static final Parcelable.Creator<e73> CREATOR = new a72(28);

    /* JADX INFO: renamed from: a */
    public final int f3373a;

    /* JADX INFO: renamed from: b */
    public final Account f3374b;

    /* JADX INFO: renamed from: c */
    public final int f3375c;

    /* JADX INFO: renamed from: d */
    public final GoogleSignInAccount f3376d;

    public e73(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.f3373a = i;
        this.f3374b = account;
        this.f3375c = i2;
        this.f3376d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f3373a);
        f40.m2903H(parcel, 2, this.f3374b, i, false);
        f40.m2915V(parcel, 3, 4);
        parcel.writeInt(this.f3375c);
        f40.m2903H(parcel, 4, this.f3376d, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
