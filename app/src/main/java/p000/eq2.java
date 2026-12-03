package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class eq2 extends AbstractC0588m {
    public static final Parcelable.Creator<eq2> CREATOR = new C0551l(9);

    /* JADX INFO: renamed from: c */
    public CharSequence f3622c;

    /* JADX INFO: renamed from: d */
    public boolean f3623d;

    public eq2(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f3622c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f3623d = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f3622c) + "}";
    }

    @Override // p000.AbstractC0588m, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        TextUtils.writeToParcel(this.f3622c, parcel, i);
        parcel.writeInt(this.f3623d ? 1 : 0);
    }
}
