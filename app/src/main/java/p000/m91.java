package p000;

/* JADX INFO: loaded from: classes.dex */
public final class m91 extends d92 implements ju0 {

    /* JADX INFO: renamed from: b */
    public ur1 f7660b;

    /* JADX INFO: renamed from: c */
    public C0956vo f7661c;

    /* JADX INFO: renamed from: d */
    public int f7662d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f7663e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ q91 f7664f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m91(InterfaceC0659nx interfaceC0659nx, q91 q91Var) {
        super(interfaceC0659nx);
        this.f7664f = q91Var;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        m91 m91Var = new m91(interfaceC0659nx, this.f7664f);
        m91Var.f7663e = obj;
        return m91Var;
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        return ((m91) create((re2) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2.f4218a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005f -> B:25:0x0071). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.AbstractC0422hg
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.f7662d
            r1 = 2
            r2 = 1
            iy r3 = p000.EnumC0475iy.f5865a
            if (r0 == 0) goto L23
            if (r0 == r2) goto L1f
            if (r0 != r1) goto L18
            vo r0 = r5.f7661c
            ur1 r2 = r5.f7660b
            java.lang.Object r4 = r5.f7663e
            re2 r4 = (p000.re2) r4
            p000.iw2.m4236H(r6)
            goto L71
        L18:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0933v1.m7860g(r5)
            r5 = 0
            return r5
        L1f:
            p000.iw2.m4236H(r6)
            goto L76
        L23:
            p000.iw2.m4236H(r6)
            java.lang.Object r6 = r5.f7663e
            re2 r6 = (p000.re2) r6
            q91 r0 = r5.f7664f
            java.lang.Object r0 = r0.m6716w()
            boolean r4 = r0 instanceof p000.C0956vo
            if (r4 == 0) goto L3e
            vo r0 = (p000.C0956vo) r0
            wo r0 = r0.f13479n
            r5.f7662d = r2
            r6.m6981d(r0, r5)
            return r3
        L3e:
            boolean r2 = r0 instanceof p000.y41
            if (r2 == 0) goto L76
            y41 r0 = (p000.y41) r0
            ur1 r0 = r0.mo1031b()
            if (r0 == 0) goto L76
            java.lang.Object r2 = r0.m3696j()
            r2.getClass()
            hf1 r2 = (p000.hf1) r2
            r4 = r2
            r2 = r0
            r0 = r4
            r4 = r6
        L57:
            boolean r6 = r0.equals(r2)
            if (r6 != 0) goto L76
            boolean r6 = r0 instanceof p000.C0956vo
            if (r6 == 0) goto L71
            vo r0 = (p000.C0956vo) r0
            wo r6 = r0.f13479n
            r5.f7663e = r4
            r5.f7660b = r2
            r5.f7661c = r0
            r5.f7662d = r1
            r4.m6981d(r6, r5)
            return r3
        L71:
            hf1 r0 = r0.m3697k()
            goto L57
        L76:
            fu2 r5 = p000.fu2.f4218a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.m91.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
