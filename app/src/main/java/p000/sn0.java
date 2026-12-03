package p000;

import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sn0 implements SuccessContinuation, Continuation, vy1, OnFailureListener, OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12061a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f12062b;

    public /* synthetic */ sn0(ry0 ry0Var, String str) {
        this.f12061a = 3;
        this.f12062b = str;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        x03.m8434b(this.f12062b, task);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        int i = this.f12061a;
        String str = this.f12062b;
        switch (i) {
            case 5:
                exc.getClass();
                Pattern patternCompile = Pattern.compile("[^a-zA-Z0-9-_.~%]");
                patternCompile.getClass();
                str.getClass();
                String strReplaceAll = patternCompile.matcher(str).replaceAll("_");
                strReplaceAll.getClass();
                String strM3742g = hl0.m3742g("Could not subscribe to game topic '", strReplaceAll, "'");
                File file = C0661nz.f8742a;
                File file2 = C0661nz.f8742a;
                if (file2 != null) {
                    C0661nz.m5721S(file2, "PUSH", strM3742g, exc);
                    break;
                }
                break;
            case 6:
                exc.getClass();
                String str2 = "Could not subscribe to topic '" + str + "'";
                File file3 = C0661nz.f8742a;
                File file4 = C0661nz.f8742a;
                if (file4 != null) {
                    C0661nz.m5721S(file4, "PUSH", str2, exc);
                    break;
                }
                break;
            case 7:
                exc.getClass();
                Pattern patternCompile2 = Pattern.compile("[^a-zA-Z0-9-_.~%]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(str).replaceAll("_");
                strReplaceAll2.getClass();
                String strM3742g2 = hl0.m3742g("Could not leave game topic '", strReplaceAll2, "'");
                File file5 = C0661nz.f8742a;
                File file6 = C0661nz.f8742a;
                if (file6 != null) {
                    C0661nz.m5721S(file6, "PUSH", strM3742g2, exc);
                    break;
                }
                break;
            default:
                exc.getClass();
                String str3 = "Could not leave topic '" + str + "'";
                File file7 = C0661nz.f8742a;
                File file8 = C0661nz.f8742a;
                if (file8 != null) {
                    C0661nz.m5721S(file8, "PUSH", str3, exc);
                    break;
                }
                break;
        }
    }

    @Override // p000.vy1
    public boolean test(Object obj) {
        C0023am c0023am = (C0023am) obj;
        String str = this.f12062b;
        if (str.equals("ON_FOREGROUND") && c0023am.m283w()) {
            return true;
        }
        for (C0287dt c0287dt : c0023am.m286z()) {
            if (c0287dt.m2386u().toString().equals(str) || c0287dt.m2385t().m9249u().equals(str)) {
                zx0.m9300q();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws ExecutionException {
        int i = this.f12061a;
        String str = this.f12062b;
        switch (i) {
            case 2:
                if (!task.isSuccessful()) {
                    throw new ExecutionException(task.getException());
                }
                String str2 = (String) task.getResult();
                if (TextUtils.isEmpty(str2) || !str2.endsWith(str)) {
                    throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
                }
                return str;
            default:
                return !task.isSuccessful() ? Tasks.forException(ry0.m7143c(task)) : Tasks.forResult(new Pair((String) task.getResult(), str));
        }
    }

    public /* synthetic */ sn0(String str, int i) {
        this.f12061a = i;
        this.f12062b = str;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        int i = this.f12061a;
        String str = this.f12062b;
        yr2 yr2Var = (yr2) obj;
        switch (i) {
            case 0:
                yr2Var.getClass();
                Task taskM8931c = yr2Var.m8931c(new vr2("S", str));
                yr2Var.m8933e();
                return taskM8931c;
            default:
                yr2Var.getClass();
                Task taskM8931c2 = yr2Var.m8931c(new vr2("U", str));
                yr2Var.m8933e();
                return taskM8931c2;
        }
    }
}
