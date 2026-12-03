package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rw1 implements zw1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TaskCompletionSource f11706a;

    @Override // p000.zw1
    /* JADX INFO: renamed from: a */
    public final void mo7097a(Map map) {
        boolean zEquals = ((String) map.get("s")).equals("ok");
        TaskCompletionSource taskCompletionSource = this.f11706a;
        if (zEquals) {
            taskCompletionSource.setResult(map.get("d"));
        } else {
            taskCompletionSource.setException(new Exception((String) map.get("d")));
        }
    }
}
