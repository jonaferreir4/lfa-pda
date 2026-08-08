public class AppMain { // PDA = (Q, Σ, δ, {qi}, F)

	public static void main(String[] args) throws Exception {
	    //Test.teste_y_x("00001111");
	    //Test.reverso("1001001001");
	    // Test.calc("a*a+(a+a)");
		// String entrada1 = "w=eqt(a){eqt(a){}}";
        // Test.enquanto(entrada1);

		String entrada2 = "W=eqt(a){eqt(a){eqt(a){}}}";
        Test.enquanto(entrada2);
		
	}
}