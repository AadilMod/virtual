package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class hr0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5149a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f5150b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f5151c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f5152d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f5153e;

    public /* synthetic */ hr0(String str, Context context, Object obj, int i, int i2) {
        this.f5149a = i2;
        this.f5150b = str;
        this.f5151c = context;
        this.f5153e = obj;
        this.f5152d = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f5149a;
        int i2 = this.f5152d;
        Object obj = this.f5153e;
        Context context = this.f5151c;
        String str = this.f5150b;
        switch (i) {
            case 0:
                Object[] objArr = {(er0) obj};
                ArrayList arrayList = new ArrayList(1);
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
                return kr0.m4854b(str, context, Collections.unmodifiableList(arrayList), i2);
            default:
                try {
                    return kr0.m4854b(str, context, (ArrayList) obj, i2);
                } catch (Throwable unused) {
                    return new jr0(-3);
                }
        }
    }
}
