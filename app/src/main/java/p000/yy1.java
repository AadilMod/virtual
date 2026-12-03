package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class yy1 extends ya1 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15172a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f15173b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15174c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yy1(Context context, Object obj, int i) {
        super(0);
        this.f15172a = i;
        this.f15173b = context;
        this.f15174c = obj;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f15172a;
        Object obj = this.f15174c;
        Context context = this.f15173b;
        switch (i) {
            case 0:
                return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(((jb1) obj).f6107a.concat(".preferences_pb")));
            default:
                SharedPreferences sharedPreferences = context.getSharedPreferences((String) obj, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
        }
    }
}
