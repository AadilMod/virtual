package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n20 extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public Iterator f8139a;

    /* JADX INFO: renamed from: b */
    public gg2 f8140b;

    /* JADX INFO: renamed from: c */
    public Object f8141c;

    /* JADX INFO: renamed from: d */
    public int f8142d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f8143e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List f8144f;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ArrayList f8145m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n20(List list, ArrayList arrayList, InterfaceC0659nx interfaceC0659nx) {
        super(2, interfaceC0659nx);
        this.f8144f = list;
        this.f8145m = arrayList;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        n20 n20Var = new n20(this.f8144f, this.f8145m, interfaceC0659nx);
        n20Var.f8143e = obj;
        return n20Var;
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        return ((n20) create(obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2.f4218a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX WARN: Code duplicated, block: B:16:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    /* JADX WARN: Code duplicated, block: B:23:0x0092  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC0422hg
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            int r0 = r11.f8142d
            r1 = 2
            r2 = 1
            r3 = 0
            iy r4 = p000.EnumC0475iy.f5865a
            if (r0 == 0) goto L2e
            if (r0 == r2) goto L1d
            if (r0 != r1) goto L17
            java.util.Iterator r0 = r11.f8139a
            java.lang.Object r5 = r11.f8143e
            java.util.List r5 = (java.util.List) r5
            p000.iw2.m4236H(r12)
            goto L3b
        L17:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0933v1.m7860g(r11)
            return r3
        L1d:
            java.lang.Object r0 = r11.f8141c
            gg2 r5 = r11.f8140b
            java.util.Iterator r6 = r11.f8139a
            java.lang.Object r7 = r11.f8143e
            java.util.List r7 = (java.util.List) r7
            p000.iw2.m4236H(r12)
            r10 = r7
            r7 = r5
            r5 = r10
            goto L5d
        L2e:
            p000.iw2.m4236H(r12)
            java.lang.Object r12 = r11.f8143e
            java.util.List r0 = r11.f8144f
            java.util.Iterator r0 = r0.iterator()
            java.util.ArrayList r5 = r11.f8145m
        L3b:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L94
            java.lang.Object r6 = r0.next()
            gg2 r6 = (p000.gg2) r6
            r11.f8143e = r5
            r11.f8139a = r0
            r11.f8140b = r6
            r11.f8141c = r12
            r11.f8142d = r2
            java.lang.Object r7 = r6.m3384a(r12, r11)
            if (r7 != r4) goto L58
            goto L8f
        L58:
            r10 = r0
            r0 = r12
            r12 = r7
            r7 = r6
            r6 = r10
        L5d:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L92
            m20 r12 = new m20
            r8 = 0
            r12.<init>(r7, r3, r8)
            r5.add(r12)
            r11.f8143e = r5
            r11.f8139a = r6
            r11.f8140b = r3
            r11.f8141c = r3
            r11.f8142d = r1
            hg2 r12 = r7.f4506b
            lg2 r8 = new lg2
            io2 r9 = r7.f4509e
            java.lang.Object r9 = r9.m4182a()
            android.content.SharedPreferences r9 = (android.content.SharedPreferences) r9
            java.util.Set r7 = r7.f4510f
            r8.<init>(r9, r7)
            java.lang.Object r12 = r12.mo2179a(r8, r0, r11)
            if (r12 != r4) goto L90
        L8f:
            return r4
        L90:
            r0 = r6
            goto L3b
        L92:
            r12 = r0
            goto L90
        L94:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.n20.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
