package framework;

/**
 * Interfaces dos Componentes de Software (Visão de Caixa-Preta)
 * Fornecem o desacoplamento necessário para o ambiente do ecossistema.
 */
interface IValidadorHorario { 
    void validarFormato(String horario); 
}

interface INotificacao { 
    void enviarConfirmacao(String clienteId); 
}

interface IDisponibilidade { 
    void verificarAgendaGeral(); 
}

/**
 * Implementações Concretas Padrão dos Componentes do Framework
 */
class CValidadorHorario implements IValidadorHorario {
    public void validarFormato(String horario) { 
        System.out.println("Componente CValidadorHorario -> Validando padrão cronológico: " + horario); 
    }
}

class CNotificacao implements INotificacao {
    public void enviarConfirmacao(String clienteId) { 
        System.out.println("Componente CNotificacao -> Disparando alertas para o cliente ID: " + clienteId); 
    }
}

class CDisponibilidade implements IDisponibilidade {
    public void verificarAgendaGeral() { 
        System.out.println("Componente CDisponibilidade -> Varrendo slots e grades livres no sistema."); 
    }
}

/**
 * Classe Abstrata Controladora da Arquitetura (Visão de Caixa-Branca)
 * Implementa o Padrão de Projeto Template Method com os pontos de customização.
 */
public abstract class FrameworkAgendamentoWeb {
    // Declaração e composição das interfaces dos componentes
    public IValidadorHorario validadorHorario = new CValidadorHorario();
    public INotificacao ComponenteNotificacao = new CNotificacao();
    public IDisponibilidade ComponenteDisponibilidade = new CDisponibilidade();

    // --- PONTOS DE ADAPTAÇÃO DE CÓDIGO (HOTSPOTS) ---
    protected abstract boolean verificarRestricoesCliente(String clienteId);
    protected abstract double calcularValorReserva(double valorBase);

    // --- O TEMPLATE METHOD ---
    // Define a ordem rígida de execução do algoritmo. Não pode ser sobrescrito.
    public final void processarAgendamento(String clienteId, String horario, double valorBase) {
        System.out.println("[Framework] Iniciando rotina automatizada de agendamento...");
        
        // Passo 1: Componente executa validação de formato
        this.validadorHorario.validarFormato(horario);
        
        // Passo 2: Componente checa a grade geral de horários
        this.ComponenteDisponibilidade.verificarAgendaGeral();
        
        // Passo 3: Invocação do Hotspot 1 (Regra customizada pela aplicação)
        if (!verificarRestricoesCliente(clienteId)) {
            System.out.println("[Framework] Processo abortado: Cliente possui restrições ativas.");
            return;
        }
        
        // Passo 4: Invocação do Hotspot 2 (Cálculo financeiro customizado pela aplicação)
        double valorFinal = calcularValorReserva(valorBase);
        System.out.println("[Framework] Valor total calculado e consolidado: R$ " + valorFinal);
        
        // Passo 5: Componente padrão realiza os disparos de sucesso
        this.ComponenteNotificacao.enviarConfirmacao(clienteId);
        
        System.out.println("[Framework] Operação finalizada com sucesso!\n");
    }
}