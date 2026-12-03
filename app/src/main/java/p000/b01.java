package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b01 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1072a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1073b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f1074c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1075d;

    public /* synthetic */ b01(Object obj, int i, int i2, Object obj2) {
        this.f1072a = i2;
        this.f1073b = obj;
        this.f1074c = i;
        this.f1075d = obj2;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f1072a;
        int i2 = 1;
        int i3 = 0;
        fu2 fu2Var = fu2.f4218a;
        Object obj = this.f1075d;
        int i4 = this.f1074c;
        Object obj2 = this.f1073b;
        switch (i) {
            case 0:
                i01 i01Var = (i01) obj2;
                List<String> list = ((h01) obj).f4771f;
                if (list.size() == 1) {
                    i01Var.m3919X("person_remove", "Remove account?", list.get(0) + " will be signed out of slot " + i4 + ".", new b01(i01Var, i4, i2, list));
                } else {
                    ks0 ks0VarM3840Q = i01Var.m3840Q();
                    String strM5066g = li2.m5066g("Choose the account to sign out of slot ", i4, ".");
                    ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(list, 10));
                    for (String str : list) {
                        arrayList.add(new C0829s9(str, new d01(i01Var, i4, str, i3)));
                    }
                    ae0.m158j(ks0VarM3840Q, "person_remove", "Remove which account?", strM5066g, null, null, null, "Cancel", arrayList, null, null, 15728);
                }
                break;
            case 1:
                i01 i01Var2 = (i01) obj2;
                i01Var2.m3918W("Signing out...", new d01(i01Var2, i4, (String) ((List) obj).get(0), i2));
                break;
            default:
                Http2Connection http2Connection = (Http2Connection) obj2;
                ErrorCode errorCode = (ErrorCode) obj;
                Settings settings = Http2Connection.f9676F;
                try {
                    http2Connection.f9679C.m6155A(i4, errorCode);
                } catch (IOException e) {
                    ErrorCode errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    http2Connection.m6129f(errorCode2, errorCode2, e);
                }
                break;
        }
        return fu2Var;
    }
}
