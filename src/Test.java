import pda.automata.IPDA;
import pda.automata.IState;
import pda.automata.lib.PDA;

public class Test {
	public static void calc(String w) throws Exception {
		
		
        IState q0 = new State("q0");
        IState q1 = new State("q1");
        IState q2 = new State("q2");
        IState qf = new State("qf");

        IState qa = new State("qa");
        IState qb = new State("qb");
        IState qi = new State("qi");
        IState qj = new State("qj");
        IState qm = new State("qm");
        IState qn = new State("qn");
        
        qf.setFinal();

        q0.addTransition(q1, null, null, '$');
        q1.addTransition(q2, null, null, 'E');
        
        q2.addTransition(qa, null, 'E', 'E');
        qa.addTransition(qb, null, null, '+');
        qb.addTransition(q2, null, null, 'T');


        q2.addTransition(q2, null, 'E', 'T');

        q2.addTransition(qi, null, 'T', 'E');
        qi.addTransition(qj, null, null, '*');
        qj.addTransition(q2, null, null, 'F');

        q2.addTransition(q2, null, 'T', 'F');

        q2.addTransition(q2, null, 'F', 'a');

        q2.addTransition(qm, null, 'F', ')');
        qm.addTransition(qn, null, null, 'E');
        qn.addTransition(q2, null, null, '(');

        q2.addTransition(q2, 'a', 'a', null);
        q2.addTransition(q2, '+', '+', null);
        q2.addTransition(q2, '*', '*', null);
        q2.addTransition(q2, '(', '(', null);
        q2.addTransition(q2, ')', ')', null);


        q2.addTransition(qf, null, '$', null);

        IPDA pda = new PDA(q0);
        pda.makeLog();
        Util.checkout(pda.run(w),w);
	}
    
	public static void reverso(String w) throws Exception {
		/*
		 * L = { ww^R | w in Î£^*={0,1}}
		*/
		IState q1 = new State("q1");
		IState q2 = new State("q2");
		IState q3 = new State("q3");
		IState q4 = new State("q4");
		q1.setFinal(); 
		q4.setFinal();
		
		q1.addTransition(q2, null, null, '$');
		
		q2.addTransition(q2, '0', null, '0');
		q2.addTransition(q2, '1', null, '1');
		q2.addTransition(q3, null, null, null);
		
		q3.addTransition(q3, '0', '0', null);
		q3.addTransition(q3, '1', '1', null);
		
		q3.addTransition(q4, null, '$', null);
		
	
		IPDA pda = new PDA(q1);
		pda.makeLog();
		Util.checkout(pda.run(w),w);
		System.out.println("*****************************");
	}
    public static void teste_y_x(String w) throws Exception {
        System.out.println("{ w in Σ^* | w é um número binario multiplo de 3}");
        IState q0 = new State("q0");
        IState q1 = new State("q1");
        IState q2 = new State("q2");
        q0.setFinal();

        q0.addTransition(q0, '0', null, null);
        q0.addTransition(q1, '1', null, null);
        q1.addTransition(q0, '1', null, null);
        q1.addTransition(q2, '0', null, null);
        q2.addTransition(q2, '1', null, null);
        q2.addTransition(q1, '0', null, null);

        IPDA pda = new PDA(q0);
        boolean b = pda.run(w);
        Util.checkout(b, w);
    }

    public static void enquanto(String w) throws Exception {
    IState q0 = new State("q0"); 
    IState q1 = new State("q1"); 
    IState q2 = new State("q2"); 
    IState qf = new State("qf"); 
    qf.setFinal();

    IState s1 = new State("s1"); IState s2 = new State("s2");
    IState w1 = new State("w1"); IState w2 = new State("w2");
    IState w3 = new State("w3"); IState w4 = new State("w4");
    IState w5 = new State("w5"); IState w6 = new State("w6");
    IState w7 = new State("w7"); IState w8 = new State("w8");


    q0.addTransition(q1, null, null, '$');
    q1.addTransition(q2, null, null, 'S');

    q2.addTransition(s1, null, 'S', 'W');
    s1.addTransition(s2, null, null, '=');
    s2.addTransition(q2, null, null, 'w'); 
    s2.addTransition(q2, null, null, 'W'); 

    q2.addTransition(w1, null, 'W', '}');
    w1.addTransition(w2, null, null, 'B');
    w2.addTransition(w3, null, null, '{');
    w3.addTransition(w4, null, null, ')');
    w4.addTransition(w5, null, null, 'a');
    w5.addTransition(w6, null, null, '(');
    w6.addTransition(w7, null, null, 't');
    w7.addTransition(w8, null, null, 'q');
    w8.addTransition(q2, null, null, 'e');

    q2.addTransition(q2, null, 'B', 'W');
    q2.addTransition(q2, null, 'B', null);

    char[] terminais = {'w', 'W', '=', 'e', 'q', 't', '(', 'a', ')', '{', '}'};
    for (char t : terminais) {
        q2.addTransition(q2, t, t, null);
    }

    q2.addTransition(qf, null, '$', null);

    IPDA pda = new PDA(q0); 
    pda.makeLog();
    Util.checkout(pda.run(w), w);
}
}
