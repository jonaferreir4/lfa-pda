import java.util.Stack;
import pda.automata.IPDA;
import pda.automata.IState;
import pda.automata.ITransition;

public class PDAImpl implements IPDA {
    protected IState q; 
    protected final Stack<Character> pilha = new Stack<>(); 
    protected boolean log = false; 

    public PDAImpl(IState q) {
        this.q = q;
        // O marcador de fundo '#' é adicionado no início
        pilha.add('#');
    }

    @Override
    public boolean run(String w) {
        // Inicia a busca recursiva a partir do índice 0 da string e do estado inicial
        return recursiveRun(w, 0, this.q, this.pilha);
    }

    /**
     * Método auxiliar recursivo para processar o não-determinismo do PDA.
     */
    private boolean recursiveRun(String w, int index, IState currentState, Stack<Character> currentStack) {
        // Se a string terminou e o estado atual é final, a cadeia é aceita
        if (index == w.length() && currentState.isFinal()) {
            return true;
        }

        // Obtém o símbolo do topo da pilha (se houver)
        Character top = currentStack.isEmpty() ? null : currentStack.peek();

        // 1. TENTAR TRANSIÇÕES COM CONSUMO DE CARACTERE (Match)
        if (index < w.length()) {
            char currentChar = w.charAt(index);
            // Busca transições que casam com o caractere atual e o topo da pilha
            for (ITransition t : currentState.transitions(currentChar, top)) {
                if (processTransition(w, index + 1, t, currentStack)) return true;
            }
        }

        // 2. TENTAR TRANSIÇÕES VAZIAS (Epsilon / Lambda / Null)
        // Estas transições ocorrem sem avançar o índice da string lida
        for (ITransition t : currentState.transitions(null, top)) {
            if (processTransition(w, index, t, currentStack)) return true;
        }

        return false;
    }

    /**
     * Realiza as operações de POP e PUSH na pilha e segue para o próximo passo.
     */
    @SuppressWarnings("unchecked")
	private boolean processTransition(String w, int nextIndex, ITransition t, Stack<Character> currentStack) {
        // Criamos um clone da pilha para cada ramo da recursão (essencial para o não-determinismo)
        Stack<Character> nextStack = (Stack<Character>) currentStack.clone();
        
        // Se a transição exige desempilhar (pop)
        if (t.getEdge().getPop() != null) {
            if (!nextStack.isEmpty()) nextStack.pop();
        }
        
        // Se a transição exige empilhar (push)
        if (t.getEdge().getPush() != null) {
            nextStack.push(t.getEdge().getPush());
        }

        // Chamada recursiva para o próximo estado
        return recursiveRun(w, nextIndex, t.getState(), nextStack);
    }

    @Override
    public void makeLog() {
        this.log = true; // Ativa o log de execução conforme sugerido
    }
}