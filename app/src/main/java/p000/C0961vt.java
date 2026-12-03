package p000;

import android.os.Parcel;

/* JADX INFO: renamed from: vt */
/* JADX INFO: loaded from: classes.dex */
public class C0961vt extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13539a;

    public C0961vt(String str, Parcel parcel) {
        this.f13539a = 7;
        int iDataPosition = parcel.dataPosition();
        int iDataSize = parcel.dataSize();
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
        sb.append(str);
        sb.append(" Parcel: pos=");
        sb.append(iDataPosition);
        sb.append(" size=");
        sb.append(iDataSize);
        super(sb.toString());
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        switch (this.f13539a) {
            case 1:
                return "Chain of Causes for CompositeException In Order Received =>";
            default:
                return super.getMessage();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0961vt(int i, String str, Throwable th) {
        super(str, th);
        this.f13539a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0961vt(int i, Throwable th) {
        super(th);
        this.f13539a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0961vt(String str, int i) {
        super(str);
        this.f13539a = i;
    }

    public /* synthetic */ C0961vt(int i) {
        this.f13539a = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0961vt(String str, String str2) {
        super(li2.m5069j("error parsing regexp: ", str, ": `", str2, "`"));
        this.f13539a = 6;
    }
}
