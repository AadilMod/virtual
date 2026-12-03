package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class gg2 {

    /* JADX INFO: renamed from: a */
    public final c30 f4505a;

    /* JADX INFO: renamed from: b */
    public final hg2 f4506b;

    /* JADX INFO: renamed from: c */
    public final Context f4507c;

    /* JADX INFO: renamed from: d */
    public final String f4508d;

    /* JADX INFO: renamed from: e */
    public final io2 f4509e;

    /* JADX INFO: renamed from: f */
    public final Set f4510f;

    public gg2(Context context, String str, Set set, c30 c30Var, hg2 hg2Var) {
        context.getClass();
        set.getClass();
        yy1 yy1Var = new yy1(context, str, 1);
        this.f4505a = c30Var;
        this.f4506b = hg2Var;
        this.f4507c = context;
        this.f4508d = str;
        this.f4509e = new io2(yy1Var);
        this.f4510f = set == jg2.f6178a ? null : new LinkedHashSet(set);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m3384a(Object obj, AbstractC0704ox abstractC0704ox) {
        fg2 fg2Var;
        if (abstractC0704ox instanceof fg2) {
            fg2Var = (fg2) abstractC0704ox;
            int i = fg2Var.f3946d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fg2Var.f3946d = i - Integer.MIN_VALUE;
            } else {
                fg2Var = new fg2(this, abstractC0704ox);
            }
        } else {
            fg2Var = new fg2(this, abstractC0704ox);
        }
        Object objInvoke = fg2Var.f3944b;
        int i2 = fg2Var.f3946d;
        boolean z = true;
        if (i2 == 0) {
            iw2.m4236H(objInvoke);
            fg2Var.f3943a = this;
            fg2Var.f3946d = 1;
            objInvoke = this.f4505a.invoke(obj, fg2Var);
            EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
            if (objInvoke == enumC0475iy) {
                return enumC0475iy;
            }
        } else {
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = fg2Var.f3943a;
            iw2.m4236H(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Boolean.FALSE;
        }
        Set set = this.f4510f;
        io2 io2Var = this.f4509e;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) io2Var.m4182a()).getAll();
            all.getClass();
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            SharedPreferences sharedPreferences = (SharedPreferences) io2Var.m4182a();
            if (set.isEmpty()) {
                z = false;
            } else {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
